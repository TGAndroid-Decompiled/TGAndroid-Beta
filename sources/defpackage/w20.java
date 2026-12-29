package defpackage;

import android.view.View;
import org.telegram.messenger.MediaController;
public final class w20 implements m7, sg9 {
    public final byte a;
    public final j40 b;

    public w20(j40 j40Var, byte b) {
        this.a = b;
        this.b = j40Var;
    }

    @Override
    public final boolean f(int i, View view) {
        if (view instanceof k40) {
            j40 j40Var = this.b;
            if (!j40Var.E0()) {
                k40 k40Var = (k40) view;
                j40Var.N0(k40Var, k40Var.getMessageObject());
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void h(int i) {
        byte b = this.a;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = j40.S2;
                    if (i < 6) {
                        MediaController.x().k0(true, fArr[i]);
                        j40Var.R0(true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i != 1 && i != 2) {
                    if (i == 4) {
                        if (apa.O0 == 1) {
                            apa.F(0);
                        } else {
                            apa.F(1);
                        }
                    } else if (apa.O0 == 2) {
                        apa.F(0);
                    } else {
                        apa.F(2);
                    }
                } else {
                    boolean z = apa.K0;
                    if ((z && i == 1) || (apa.J0 && i == 2)) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(i);
                    }
                    j40Var.s1.f();
                    if (z != apa.K0) {
                        j40Var.q1.I0();
                        j40Var.I0(false);
                    }
                }
                j40Var.T0();
                return;
            default:
                j40Var.F0(i);
                return;
        }
    }
}
