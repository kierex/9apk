package com.vernieesgana.jqmcollapsible;

import android.app.Activity;
import android.webkit.JavascriptInterface;

public class AppInterface {
    private final Activity activity;

    AppInterface(Activity activity) {
        this.activity = activity;
    }

    @JavascriptInterface
    public void exitApp() {
        activity.finish();
    }
}
