package defpackage;

import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class yp3 implements Runnable {
    public final byte a;
    public final zp3 b;

    public yp3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                gq3 gq3Var = zp3Var.i0;
                Context context = zp3Var.getContext();
                i = ((e) gq3Var).currentAccount;
                gq3Var.showDialog(new rh6(3, i, null, context, gq3Var));
                return;
            default:
                gq3 gq3Var2 = zp3Var.i0;
                ap3 ap3Var = gq3Var2.Q0;
                if (ap3Var != null) {
                    ap3Var.dismiss();
                    gq3Var2.Q0 = null;
                    return;
                }
                return;
        }
    }
}
