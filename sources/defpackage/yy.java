package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
public final class yy implements Runnable {
    public final byte a;
    public final iz b;

    public yy(iz izVar, byte b) {
        this.a = b;
        this.b = izVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iz izVar = this.b;
        switch (b) {
            case 0:
                izVar.b.invalidate();
                o22 o22Var = izVar.d;
                if (o22Var != null) {
                    o22Var.invalidate();
                    return;
                }
                return;
            case 1:
                izVar.q();
                return;
            case 2:
                izVar.U = false;
                if (!izVar.N) {
                    izVar.q();
                    return;
                }
                return;
            case 3:
                if (!izVar.N) {
                    if (izVar.b0 >= 0 && izVar.T.g > 0) {
                        izVar.u();
                        return;
                    } else {
                        izVar.f();
                        return;
                    }
                }
                return;
            default:
                DecelerateInterpolator decelerateInterpolator = iz.q0;
                fz fzVar = izVar.b;
                if (izVar.b0 >= 0 && fzVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) fzVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(fzVar.getWindowToken(), 0, new dz(izVar, izVar.c0)) && !izVar.d0) {
                            yy yyVar = izVar.e0;
                            bm.r(yyVar);
                            bm.g3(yyVar, 2500L);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }
}
