package defpackage;

import android.content.DialogInterface;
public final class yv9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final nw9 b;

    public yv9(nw9 nw9Var, byte b) {
        this.a = b;
        this.b = nw9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        nw9 nw9Var = this.b;
        switch (b) {
            case 0:
                nw9Var.K0 = null;
                return;
            default:
                nw9Var.dismiss();
                return;
        }
    }
}
