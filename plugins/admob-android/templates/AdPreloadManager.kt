// Verified against https://developers.google.com/admob/android/next-gen/ad-preloading (Dec 2026).
// Imports: let the IDE resolve under com.google.android.libraries.ads.mobile.sdk.* (preloader packages not captured in docs text).
import android.app.Activity
import android.content.Context
import com.google.android.libraries.ads.mobile.sdk.MobileAds
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object AdPreloadManager {
    private val scope = CoroutineScope(Dispatchers.IO)
    private var lastShownMs = 0L
    private const val MIN_INTERVAL_MS = 60_000L // frequency cap: tune via A/B

    fun init(context: Context, appId: String, interstitialUnit: String) {
        scope.launch { // SDK init MUST be off the main thread (ANR)
            MobileAds.initialize(context, InitializationConfig.Builder(appId).build()) { }
            val request = AdRequest.Builder(interstitialUnit).build()
            // Call start() once per preload config. Keep buffer at SDK default / <= 2.
            InterstitialAdPreloader.start(interstitialUnit, PreloadConfiguration(request))
        }
    }

    /** Call at a natural transition (level end, screen change). Never on a tap target. */
    fun maybeShow(activity: Activity, interstitialUnit: String) {
        val now = System.currentTimeMillis()
        if (now - lastShownMs < MIN_INTERVAL_MS) return
        val ad = InterstitialAdPreloader.pollAd(interstitialUnit) ?: return // do not store the ad
        ad.adEventCallback = object : InterstitialAdEventCallback {
            override fun onAdDismissedFullScreenContent() { /* resume game/UI */ }
        }
        lastShownMs = now
        ad.show(activity)
    }
}
