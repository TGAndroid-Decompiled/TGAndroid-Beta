package defpackage;

import android.widget.FrameLayout;
public final class xg6 implements Runnable {
    public final byte a;
    public final dh6 b;

    public xg6(dh6 dh6Var, byte b) {
        this.a = b;
        this.b = dh6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 0;
        r4 = false;
        r4 = false;
        boolean z = false;
        dh6 dh6Var = this.b;
        switch (b) {
            case 0:
                dh6Var.o();
                return;
            case 1:
                dh6Var.postDelayed(new xg6(dh6Var, (byte) 2), 150L);
                xg6 xg6Var = dh6Var.T;
                dh6Var.removeCallbacks(xg6Var);
                dh6Var.postDelayed(xg6Var, 3000L);
                dh6Var.S = true;
                return;
            case 2:
                bh6 bh6Var = dh6Var.a;
                bh6Var.e = false;
                bh6Var.f[0].requestFocus();
                while (true) {
                    vl2[] vl2VarArr = bh6Var.f;
                    if (i < vl2VarArr.length) {
                        vl2VarArr[i].A(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 3:
                dh6Var.postDelayed(new xg6(dh6Var, (byte) 5), 150L);
                return;
            case 4:
                ch6 ch6Var = dh6Var.R;
                dh6Var.S = false;
                int i3 = 0;
                while (true) {
                    vl2[] vl2VarArr2 = dh6Var.a.f;
                    if (i3 < vl2VarArr2.length) {
                        vl2VarArr2[i3].A(0.0f);
                        i3++;
                    } else if (ch6Var.getCurrentView() != dh6Var.e) {
                        ch6Var.showNext();
                        FrameLayout frameLayout = dh6Var.h;
                        if (dh6Var.f.getVisibility() != 0 && dh6Var.a0.G != 3 && !dh6Var.Q) {
                            z = true;
                        }
                        hm.T3(frameLayout, z, 1.0f, true, true);
                        return;
                    } else {
                        return;
                    }
                }
                break;
            case 5:
                bh6 bh6Var2 = dh6Var.a;
                bh6Var2.e = false;
                bh6Var2.f[0].requestFocus();
                while (true) {
                    vl2[] vl2VarArr3 = bh6Var2.f;
                    if (i2 < vl2VarArr3.length) {
                        vl2VarArr3[i2].A(0.0f);
                        i2++;
                    } else {
                        return;
                    }
                }
            case 6:
                dh6Var.p(true);
                return;
            case 7:
                dh6Var.q();
                return;
            default:
                t49 t49Var = dh6Var.x;
                t49Var.getAnimatedDrawable().I(0, false, false);
                t49Var.d();
                bh6 bh6Var3 = dh6Var.a;
                if (bh6Var3 != null && bh6Var3.f != null) {
                    bh6Var3.setText("");
                    bh6Var3.f[0].requestFocus();
                    return;
                }
                return;
        }
    }
}
