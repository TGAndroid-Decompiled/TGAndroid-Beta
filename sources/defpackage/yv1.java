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
        fp5 fp5Var;
        fp5 fp5Var2;
        byte b = this.a;
        ew1 ew1Var = this.b;
        switch (b) {
            case 0:
                ew1Var.e = new SparseIntArray();
                gw1 gw1Var = ew1Var.G;
                j87 j87Var = (j87) gw1Var.getThemedDrawable("drawableMsgOut");
                ew1Var.t = j87Var;
                fp5Var = ((e) gw1Var).parentLayout;
                j87Var.J = fp5Var.getMessageDrawableOutStart();
                j87 j87Var2 = (j87) gw1Var.getThemedDrawable("drawableMsgOutMedia");
                ew1Var.u = j87Var2;
                fp5Var2 = ((e) gw1Var).parentLayout;
                j87Var2.J = fp5Var2.getMessageDrawableOutMediaStart();
                ew1Var.t.K = 0.0f;
                ew1Var.u.K = 0.0f;
                gw1Var.ed();
                ew1Var.u(0.0f);
                return;
            default:
                ew1Var.t.J = null;
                ew1Var.u.J = null;
                ew1Var.e = null;
                ew1Var.u(1.0f);
                return;
        }
    }
}
