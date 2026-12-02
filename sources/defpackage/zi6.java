package defpackage;

import android.widget.FrameLayout;
public final class zi6 implements Runnable {
    public final byte a;
    public final fj6 b;

    public zi6(fj6 fj6Var, byte b) {
        this.a = b;
        this.b = fj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        fj6 fj6Var = this.b;
        switch (b) {
            case 0:
                fj6Var.o();
                return;
            case 1:
                fj6Var.postDelayed(new zi6(fj6Var, (byte) 2), 150L);
                zi6 zi6Var = fj6Var.T;
                fj6Var.removeCallbacks(zi6Var);
                fj6Var.postDelayed(zi6Var, 3000L);
                fj6Var.S = true;
                return;
            case 2:
                dj6 dj6Var = fj6Var.a;
                dj6Var.e = false;
                dj6Var.f[0].requestFocus();
                while (true) {
                    em2[] em2VarArr = dj6Var.f;
                    if (i < em2VarArr.length) {
                        em2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                fj6Var.postDelayed(new zi6(fj6Var, (byte) 5), 150L);
                return;
            case 4:
                ej6 ej6Var = fj6Var.R;
                fj6Var.S = false;
                int i3 = 0;
                while (true) {
                    em2[] em2VarArr2 = fj6Var.a.f;
                    if (i3 < em2VarArr2.length) {
                        em2VarArr2[i3].B(0.0f);
                        i3++;
                    } else if (ej6Var.getCurrentView() != fj6Var.e) {
                        ej6Var.showNext();
                        FrameLayout frameLayout = fj6Var.h;
                        if (fj6Var.f.getVisibility() != 0 && fj6Var.a0.G != 3 && !fj6Var.Q) {
                            z = true;
                        }
                        ol.U3(frameLayout, z, 1.0f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 5:
                dj6 dj6Var2 = fj6Var.a;
                dj6Var2.e = false;
                dj6Var2.f[0].requestFocus();
                while (true) {
                    em2[] em2VarArr3 = dj6Var2.f;
                    if (i2 < em2VarArr3.length) {
                        em2VarArr3[i2].B(0.0f);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 6:
                fj6Var.p(true);
                return;
            case 7:
                fj6Var.q();
                return;
            default:
                o79 o79Var = fj6Var.x;
                o79Var.getAnimatedDrawable().I(0, false, false);
                o79Var.d();
                dj6 dj6Var3 = fj6Var.a;
                if (dj6Var3 != null && dj6Var3.f != null) {
                    dj6Var3.setText("");
                    dj6Var3.f[0].requestFocus();
                    return;
                }
                return;
        }
    }
}
