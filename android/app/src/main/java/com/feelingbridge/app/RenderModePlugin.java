package com.feelingbridge.app;

import android.view.View;
import android.webkit.WebView;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "RenderMode")
public class RenderModePlugin extends Plugin {

    private WebView webView;
    private boolean softwareRenderingEnabled = false;

    @Override
    public void load() {
        webView = bridge.getWebView();

        if (webView != null) {
            webView.setLayerType(View.LAYER_TYPE_NONE, null);
        }
    }

    @PluginMethod
    public void setSoftwareRendering(PluginCall call) {
        boolean enabled = call.getBoolean("enabled", false);
        softwareRenderingEnabled = enabled;

        if (webView != null) {
            webView.post(() -> webView.setLayerType(enabled ? View.LAYER_TYPE_SOFTWARE : View.LAYER_TYPE_NONE, null));
        }

        JSObject result = new JSObject();
        result.put("enabled", softwareRenderingEnabled);
        call.resolve(result);
    }

    @PluginMethod
    public void getStatus(PluginCall call) {
        JSObject result = new JSObject();
        result.put("enabled", softwareRenderingEnabled);
        call.resolve(result);
    }
}
