package org.faalam.wordgarden;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;

public final class GardenActivity extends Activity {
    private WebView game;

    @Override public void onCreate(Bundle savedState) {
        super.onCreate(savedState);
        FrameLayout container = new FrameLayout(this);
        container.setBackgroundColor(0xff173e35);
        if (android.os.Build.VERSION.SDK_INT >= 35) {
            container.setOnApplyWindowInsetsListener((view, insets) -> {
                android.graphics.Insets bars = insets.getInsets(
                    android.view.WindowInsets.Type.systemBars() |
                    android.view.WindowInsets.Type.displayCutout());
                view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
                return insets;
            });
        }
        game = new WebView(this);
        game.getSettings().setJavaScriptEnabled(true);
        game.getSettings().setDomStorageEnabled(true);
        game.getSettings().setAllowFileAccess(false);
        game.getSettings().setAllowContentAccess(false);
        game.getSettings().setBlockNetworkLoads(true);
        game.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return !allowedPage(url);
            }
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return !allowedPage(request.getUrl().toString());
            }
        });
        container.addView(game);
        setContentView(container);
        game.loadUrl("file:///android_asset/index.html");
    }

    private boolean allowedPage(String url) {
        return url.equals("file:///android_asset/index.html") ||
               url.equals("file:///android_asset/privacy.html");
    }
}
