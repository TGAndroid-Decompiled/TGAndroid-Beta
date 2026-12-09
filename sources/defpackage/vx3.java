package defpackage;

import android.webkit.JavascriptInterface;
public final class vx3 {
    public final wx3 a;

    public vx3(wx3 wx3Var) {
        this.a = wx3Var;
    }

    @JavascriptInterface
    public void postEvent(String str, String str2) {
        if ("loaded".equals(str)) {
            bm.f3(new ux3(this, (byte) 0));
        }
    }
}
