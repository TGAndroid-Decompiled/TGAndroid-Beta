package defpackage;

import android.util.SparseIntArray;
import org.telegram.ui.ActionBar.e;
public final class zv1 implements Runnable {
    public final byte a;
    public final fw1 b;

    public zv1(fw1 fw1Var, byte b) {
        this.a = b;
        this.b = fw1Var;
    }

    @Override
    public final void run() {
        iq5 iq5Var;
        iq5 iq5Var2;
        byte b = this.a;
        fw1 fw1Var = this.b;
        switch (b) {
            case 0:
                fw1Var.e = new SparseIntArray();
                hw1 hw1Var = fw1Var.G;
                b97 b97Var = (b97) hw1Var.getThemedDrawable("drawableMsgOut");
                fw1Var.t = b97Var;
                iq5Var = ((e) hw1Var).parentLayout;
                b97Var.J = iq5Var.getMessageDrawableOutStart();
                b97 b97Var2 = (b97) hw1Var.getThemedDrawable("drawableMsgOutMedia");
                fw1Var.u = b97Var2;
                iq5Var2 = ((e) hw1Var).parentLayout;
                b97Var2.J = iq5Var2.getMessageDrawableOutMediaStart();
                fw1Var.t.K = 0.0f;
                fw1Var.u.K = 0.0f;
                hw1Var.fd();
                fw1Var.u(0.0f);
                return;
            default:
                fw1Var.t.J = null;
                fw1Var.u.J = null;
                fw1Var.e = null;
                fw1Var.u(1.0f);
                return;
        }
    }
}
