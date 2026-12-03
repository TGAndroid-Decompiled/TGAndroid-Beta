package defpackage;

import android.webkit.JavascriptInterface;
public final class y5d {
    public final z5d a;

    public y5d(z5d z5dVar) {
        this.a = z5dVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        ol.d3(new pzc(this, str, (byte) 15));
    }
}
