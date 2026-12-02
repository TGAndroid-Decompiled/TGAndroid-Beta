package defpackage;

import android.webkit.JavascriptInterface;
public final class z5d {
    public final a6d a;

    public z5d(a6d a6dVar) {
        this.a = a6dVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        ol.d3(new qzc(this, str, (byte) 15));
    }
}
