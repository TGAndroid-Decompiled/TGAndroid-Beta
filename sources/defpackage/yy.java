package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
public final class yy implements Runnable {
    public final byte a;
    public final hz b;

    public yy(hz hzVar, byte b) {
        this.a = b;
        this.b = hzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hz hzVar = this.b;
        switch (b) {
            case 0:
                hzVar.b.invalidate();
                k22 k22Var = hzVar.d;
                if (k22Var != null) {
                    k22Var.invalidate();
                    return;
                }
                return;
            case 1:
                hzVar.q();
                return;
            case 2:
                hzVar.U = false;
                if (!hzVar.N) {
                    hzVar.q();
                    return;
                }
                return;
            case 3:
                if (!hzVar.N) {
                    if (hzVar.b0 >= 0 && hzVar.T.g > 0) {
                        hzVar.t();
                        return;
                    } else {
                        hzVar.f();
                        return;
                    }
                }
                return;
            default:
                DecelerateInterpolator decelerateInterpolator = hz.q0;
                ez ezVar = hzVar.b;
                if (hzVar.b0 >= 0 && ezVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) ezVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(ezVar.getWindowToken(), 0, new cz(hzVar, hzVar.c0)) && !hzVar.d0) {
                            yy yyVar = hzVar.e0;
                            bm.r(yyVar);
                            bm.g3(yyVar, 2500L);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }
}
