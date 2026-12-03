package defpackage;

import android.widget.FrameLayout;
public final class yi6 implements Runnable {
    public final byte a;
    public final ej6 b;

    public yi6(ej6 ej6Var, byte b) {
        this.a = b;
        this.b = ej6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        ej6 ej6Var = this.b;
        switch (b) {
            case 0:
                ej6Var.o();
                return;
            case 1:
                ej6Var.postDelayed(new yi6(ej6Var, (byte) 2), 150L);
                yi6 yi6Var = ej6Var.T;
                ej6Var.removeCallbacks(yi6Var);
                ej6Var.postDelayed(yi6Var, 3000L);
                ej6Var.S = true;
                return;
            case 2:
                cj6 cj6Var = ej6Var.a;
                cj6Var.e = false;
                cj6Var.f[0].requestFocus();
                while (true) {
                    em2[] em2VarArr = cj6Var.f;
                    if (i < em2VarArr.length) {
                        em2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                ej6Var.postDelayed(new yi6(ej6Var, (byte) 5), 150L);
                return;
            case 4:
                dj6 dj6Var = ej6Var.R;
                ej6Var.S = false;
                int i3 = 0;
                while (true) {
                    em2[] em2VarArr2 = ej6Var.a.f;
                    if (i3 < em2VarArr2.length) {
                        em2VarArr2[i3].B(0.0f);
                        i3++;
                    } else if (dj6Var.getCurrentView() != ej6Var.e) {
                        dj6Var.showNext();
                        FrameLayout frameLayout = ej6Var.h;
                        if (ej6Var.f.getVisibility() != 0 && ej6Var.a0.G != 3 && !ej6Var.Q) {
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
                cj6 cj6Var2 = ej6Var.a;
                cj6Var2.e = false;
                cj6Var2.f[0].requestFocus();
                while (true) {
                    em2[] em2VarArr3 = cj6Var2.f;
                    if (i2 < em2VarArr3.length) {
                        em2VarArr3[i2].B(0.0f);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 6:
                ej6Var.p(true);
                return;
            case 7:
                ej6Var.q();
                return;
            default:
                n79 n79Var = ej6Var.x;
                n79Var.getAnimatedDrawable().J(0, false, false);
                n79Var.d();
                cj6 cj6Var3 = ej6Var.a;
                if (cj6Var3 != null && cj6Var3.f != null) {
                    cj6Var3.setText("");
                    cj6Var3.f[0].requestFocus();
                    return;
                }
                return;
        }
    }
}
