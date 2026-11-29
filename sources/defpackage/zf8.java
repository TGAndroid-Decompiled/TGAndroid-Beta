package defpackage;

import android.webkit.JavascriptInterface;
public final class zf8 {
    public final xe8 a;

    public zf8(xe8 xe8Var) {
        this.a = xe8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        hm.c3(new rg7(this, Integer.parseInt(str), (byte) 7));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        hm.c3(new xf8(this, (byte) 0));
    }

    @JavascriptInterface
    public void onPlayerNotifyBufferedPosition(float f) {
        this.a.K = f;
    }

    @JavascriptInterface
    public void onPlayerNotifyCurrentPosition(int i) {
        this.a.J = i * 1000;
    }

    @JavascriptInterface
    public void onPlayerNotifyDuration(int i) {
        xe8 xe8Var = this.a;
        xe8Var.I = i * 1000;
        String str = xe8Var.s;
        if (str != null) {
            xe8Var.g(str);
            xe8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        boolean z;
        int i;
        int parseInt = Integer.parseInt(str);
        xe8 xe8Var = this.a;
        boolean z2 = xe8Var.H;
        boolean z3 = false;
        if (parseInt != 1 && parseInt != 3) {
            z = false;
        } else {
            z = true;
        }
        xe8Var.H = z;
        xe8Var.a(z2);
        if (parseInt != 0) {
            if (parseInt != 1) {
                i = 2;
                if (parseInt != 2) {
                    if (parseInt != 3) {
                        i = 1;
                    }
                } else {
                    i = 3;
                }
            } else {
                i = 3;
            }
            z3 = true;
        } else {
            i = 4;
        }
        if (i == 3 && xe8Var.h.getVisibility() != 4) {
            hm.d3(new xf8(this, (byte) 1), 300L);
        }
        hm.c3(new ut6(this, z3, i, (byte) 1));
    }
}
