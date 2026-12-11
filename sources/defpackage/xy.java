package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
public final class xy implements Runnable {
    public final byte a;
    public final gz b;

    public xy(gz gzVar, byte b) {
        this.a = b;
        this.b = gzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gz gzVar = this.b;
        switch (b) {
            case 0:
                gzVar.b.invalidate();
                k22 k22Var = gzVar.d;
                if (k22Var != null) {
                    k22Var.invalidate();
                    return;
                }
                return;
            case 1:
                gzVar.r();
                return;
            case 2:
                gzVar.U = false;
                if (!gzVar.N) {
                    gzVar.r();
                    return;
                }
                return;
            case 3:
                if (!gzVar.N) {
                    if (gzVar.b0 >= 0 && gzVar.T.g > 0) {
                        gzVar.u();
                        return;
                    } else {
                        gzVar.f();
                        return;
                    }
                }
                return;
            default:
                DecelerateInterpolator decelerateInterpolator = gz.q0;
                dz dzVar = gzVar.b;
                if (gzVar.b0 >= 0 && dzVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) dzVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(dzVar.getWindowToken(), 0, new bz(gzVar, gzVar.c0)) && !gzVar.d0) {
                            xy xyVar = gzVar.e0;
                            am.r(xyVar);
                            am.g3(xyVar, 2500L);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }
}
