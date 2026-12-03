package defpackage;

import android.content.DialogInterface;
public final class zv9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final ow9 b;

    public zv9(ow9 ow9Var, byte b) {
        this.a = b;
        this.b = ow9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ow9 ow9Var = this.b;
        switch (b) {
            case 0:
                ow9Var.K0 = null;
                return;
            default:
                ow9Var.dismiss();
                return;
        }
    }
}
