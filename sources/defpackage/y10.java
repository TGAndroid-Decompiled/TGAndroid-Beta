package defpackage;

import android.view.View;
import org.telegram.messenger.MediaController;
public final class y10 implements o7, sd9 {
    public final byte a;
    public final l30 b;

    public y10(l30 l30Var, byte b) {
        this.a = b;
        this.b = l30Var;
    }

    @Override
    public final boolean d(int i, View view) {
        if (view instanceof m30) {
            l30 l30Var = this.b;
            if (!l30Var.D0()) {
                m30 m30Var = (m30) view;
                l30Var.M0(m30Var, m30Var.getMessageObject());
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void g(int i) {
        byte b = this.a;
        l30 l30Var = this.b;
        switch (b) {
            case 0:
                if (i >= 0) {
                    float[] fArr = l30.P2;
                    if (i < 6) {
                        MediaController.z().o0(true, fArr[i]);
                        l30Var.Q0(true);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i != 1 && i != 2) {
                    if (i == 4) {
                        if (fma.N0 == 1) {
                            fma.D(0);
                        } else {
                            fma.D(1);
                        }
                    } else if (fma.N0 == 2) {
                        fma.D(0);
                    } else {
                        fma.D(2);
                    }
                } else {
                    boolean z = fma.J0;
                    if ((z && i == 1) || (fma.I0 && i == 2)) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(i);
                    }
                    l30Var.p1.f();
                    if (z != fma.J0) {
                        l30Var.n1.G0();
                        l30Var.H0(false);
                    }
                }
                l30Var.S0();
                return;
            default:
                l30Var.E0(i);
                return;
        }
    }
}
