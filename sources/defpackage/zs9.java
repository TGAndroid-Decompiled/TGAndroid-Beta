package defpackage;

import android.content.DialogInterface;
public final class zs9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ot9 b;

    public zs9(ot9 ot9Var, byte b) {
        this.a = b;
        this.b = ot9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ot9 ot9Var = this.b;
        switch (b) {
            case 0:
                ot9Var.K0 = null;
                return;
            default:
                ot9Var.dismiss();
                return;
        }
    }
}
