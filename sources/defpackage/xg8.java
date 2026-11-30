package defpackage;

import android.webkit.JavascriptInterface;
public final class xg8 {
    public final vf8 a;

    public xg8(vf8 vf8Var) {
        this.a = vf8Var;
    }

    @JavascriptInterface
    public void onPlayerError(String str) {
        hl.d3(new yg7(this, Integer.parseInt(str), (byte) 7));
    }

    @JavascriptInterface
    public void onPlayerLoaded() {
        hl.d3(new vg8(this, (byte) 0));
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
        vf8 vf8Var = this.a;
        vf8Var.I = i * 1000;
        String str = vf8Var.s;
        if (str != null) {
            vf8Var.g(str);
            vf8Var.s = null;
        }
    }

    @JavascriptInterface
    public void onPlayerStateChange(String str) {
        boolean z;
        int i;
        int parseInt = Integer.parseInt(str);
        vf8 vf8Var = this.a;
        boolean z2 = vf8Var.H;
        boolean z3 = false;
        if (parseInt != 1 && parseInt != 3) {
            z = false;
        } else {
            z = true;
        }
        vf8Var.H = z;
        vf8Var.a(z2);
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
        if (i == 3 && vf8Var.h.getVisibility() != 4) {
            hl.e3(new vg8(this, (byte) 1), 300L);
        }
        hl.d3(new cu6(this, z3, i, (byte) 1));
    }
}
