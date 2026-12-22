// Pattern verified against https://developers.google.com/admob/unity/interstitial (InterstitialAd.Load/Show/Destroy, OnAdFullScreenContentClosed)
using GoogleMobileAds.Api;
using UnityEngine;

public class InterstitialManager : MonoBehaviour
{
    [SerializeField] string adUnitId = "ca-app-pub-3940256099942544/1033173712"; // TEST id: replace in production
    [SerializeField] float minSecondsBetweenAds = 60f;
    InterstitialAd _ad; float _lastShown = -999f;

    void Start() { MobileAds.Initialize(_ => Load()); }

    void Load()
    {
        _ad?.Destroy(); _ad = null;
        InterstitialAd.Load(adUnitId, new AdRequest(), (ad, error) =>
        {
            if (error != null || ad == null) { Debug.LogWarning("Interstitial load failed: " + error?.GetMessage()); return; } // no retry loop: next TryShow miss is harmless
            _ad = ad;
            _ad.OnAdFullScreenContentClosed += Load; // keep the next ad ready
            _ad.OnAdFullScreenContentFailed += _ => Load();
        });
    }

    // Call at natural transitions only (level complete), never on a tap target.
    public bool TryShow()
    {
        if (_ad == null || !_ad.CanShowAd() || Time.unscaledTime - _lastShown < minSecondsBetweenAds) return false;
        _lastShown = Time.unscaledTime; _ad.Show(); return true;
    }
    void OnDestroy() { _ad?.Destroy(); }
}
