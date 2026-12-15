package com.kingsmove.riftbound;
import android.app.Activity; import android.os.Bundle; import android.view.*; import android.webkit.*;
public class MainActivity extends Activity {
  WebView w;
  @Override protected void onCreate(Bundle b){ super.onCreate(b);
    getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    w=new WebView(this); WebSettings s=w.getSettings();
    s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setDatabaseEnabled(true);
    s.setAllowFileAccess(true); s.setMediaPlaybackRequiresUserGesture(false);
    w.setWebChromeClient(new WebChromeClient()); w.setWebViewClient(new WebViewClient());
    setContentView(w); hide(); w.loadUrl("file:///android_asset/index.html"); }
  void hide(){ getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY|View.SYSTEM_UI_FLAG_LAYOUT_STABLE|View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN|View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION); }
  @Override public void onWindowFocusChanged(boolean f){ super.onWindowFocusChanged(f); if(f) hide(); }
  @Override protected void onPause(){ super.onPause(); w.onPause(); }
  @Override protected void onResume(){ super.onResume(); w.onResume(); }
  @Override public void onBackPressed(){ if(w.canGoBack()) w.goBack(); else super.onBackPressed(); }
}
