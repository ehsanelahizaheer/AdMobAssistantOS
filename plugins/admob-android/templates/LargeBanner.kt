// Verified API names: AdSize.getLargeAnchoredAdaptiveBannerAdSize, BannerAdRequest.Builder, AdView.loadAd, AdLoadCallback<BannerAd>
// Source: https://developers.google.com/admob/android/next-gen/banner (open beta format per Google deck)
fun loadLargeAnchoredBanner(adView: AdView, activity: Activity, adUnitId: String, widthDp: Int) {
    val adSize = AdSize.getLargeAnchoredAdaptiveBannerAdSize(activity, widthDp)
    val request = BannerAdRequest.Builder(adUnitId, adSize).build()
    adView.loadAd(request, object : AdLoadCallback<BannerAd> {
        override fun onAdLoaded(ad: BannerAd) { android.util.Log.d("LargeBanner", "loaded") }
        override fun onAdFailedToLoad(adError: LoadAdError) { android.util.Log.w("LargeBanner", "load failed: ${adError.message}"); adView.visibility = android.view.View.GONE }
    })
}
// Layout rule: container height = wrap_content inside a ConstraintLayout slot; keep >= 16dp clear of buttons/inputs.
