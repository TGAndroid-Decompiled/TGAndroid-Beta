package defpackage;

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class yv1 implements Runnable {
    public final byte a;
    public final ew1 b;

    public yv1(ew1 ew1Var, byte b) {
        this.a = b;
        this.b = ew1Var;
    }

    @Override
    public final void run() {
        fr5 fr5Var;
        fr5 fr5Var2;
        byte b = this.a;
        ew1 ew1Var = this.b;
        switch (b) {
            case 0:
                ew1Var.e = new SparseIntArray();
                gw1 gw1Var = ew1Var.z;
                z97 z97Var = (z97) gw1Var.getThemedDrawable("drawableMsgOut");
                ew1Var.m = z97Var;
                fr5Var = ((e) gw1Var).parentLayout;
                z97Var.J = fr5Var.getMessageDrawableOutStart();
                z97 z97Var2 = (z97) gw1Var.getThemedDrawable("drawableMsgOutMedia");
                ew1Var.n = z97Var2;
                fr5Var2 = ((e) gw1Var).parentLayout;
                z97Var2.J = fr5Var2.getMessageDrawableOutMediaStart();
                ew1Var.m.K = 0.0f;
                ew1Var.n.K = 0.0f;
                gw1Var.dd();
                ew1Var.u(0.0f);
                return;
            default:
                ew1Var.m.J = null;
                ew1Var.n.J = null;
                ew1Var.e = null;
                ew1Var.u(1.0f);
                return;
        }
    }
}
