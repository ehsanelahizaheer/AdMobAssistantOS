// Verified: NativeAdRequest.Builder(adUnitId, listOf(NativeAd.NativeAdType.NATIVE)), NativeAdLoader.load, NativeAdLoaderCallback
// Source: https://developers.google.com/admob/android/next-gen/native
class NativeAdHelper(private val adUnitId: String) {
    private var nativeAd: NativeAd? = null
    fun load(onReady: (NativeAd) -> Unit) {
        val request = NativeAdRequest.Builder(adUnitId, listOf(NativeAd.NativeAdType.NATIVE)).build()
        NativeAdLoader.load(request, object : NativeAdLoaderCallback {
            override fun onNativeAdLoaded(nativeAd: NativeAd) { this@NativeAdHelper.nativeAd = nativeAd; onReady(nativeAd) }
            override fun onAdFailedToLoad(adError: LoadAdError) { android.util.Log.w("NativeAdHelper", "load failed: ${adError.message}") }
        })
    }
    fun destroy() { nativeAd?.destroy(); nativeAd = null } // avoid memory leaks; reload after 1h
}
// Media view: fixed size >= 120x120dp, aspect ratio left at ANY (confirm option names in docs "Set advanced features").
