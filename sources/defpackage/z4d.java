package defpackage;

import android.webkit.JavascriptInterface;
public final class z4d {
    public final a5d a;

    public z4d(a5d a5dVar) {
        this.a = a5dVar;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        gl.d3(new xzc(this, str, (byte) 14));
    }
}
