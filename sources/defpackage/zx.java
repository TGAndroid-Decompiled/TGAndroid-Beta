package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
public final class zx implements Runnable {
    public final byte a;
    public final jy b;

    public zx(jy jyVar, byte b) {
        this.a = b;
        this.b = jyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jy jyVar = this.b;
        switch (b) {
            case 0:
                jyVar.b.invalidate();
                s12 s12Var = jyVar.d;
                if (s12Var != null) {
                    s12Var.invalidate();
                    return;
                }
                return;
            case 1:
                jyVar.q();
                return;
            case 2:
                jyVar.U = false;
                if (!jyVar.N) {
                    jyVar.q();
                    return;
                }
                return;
            case 3:
                if (!jyVar.N) {
                    if (jyVar.b0 >= 0 && jyVar.T.g > 0) {
                        jyVar.t();
                        return;
                    } else {
                        jyVar.f();
                        return;
                    }
                }
                return;
            default:
                DecelerateInterpolator decelerateInterpolator = jy.q0;
                gy gyVar = jyVar.b;
                if (jyVar.b0 >= 0 && gyVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) gyVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(gyVar.getWindowToken(), 0, new ey(jyVar, jyVar.c0)) && !jyVar.d0) {
                            zx zxVar = jyVar.e0;
                            gl.r(zxVar);
                            gl.e3(zxVar, 2500L);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }
}
