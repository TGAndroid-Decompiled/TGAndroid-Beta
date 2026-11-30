package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class xj3 implements Runnable {
    public final byte a;
    public final zj3 b;

    public xj3(zj3 zj3Var, byte b) {
        this.a = b;
        this.b = zj3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        zj3 zj3Var = this.b;
        switch (b) {
            case 0:
                gk3 gk3Var = zj3Var.u0;
                Context context = zj3Var.getContext();
                i = ((e) gk3Var).currentAccount;
                gk3Var.showDialog(new s66(3, i, null, context, gk3Var));
                return;
            default:
                gk3 gk3Var2 = zj3Var.u0;
                zi3 zi3Var = gk3Var2.N0;
                if (zi3Var != null) {
                    zi3Var.dismiss();
                    gk3Var2.N0 = null;
                    return;
                }
                return;
        }
    }
}
