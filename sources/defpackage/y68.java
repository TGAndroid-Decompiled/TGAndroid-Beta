package defpackage;

import android.content.DialogInterface;
public final class y68 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final q78 b;

    public y68(q78 q78Var, byte b) {
        this.a = b;
        this.b = q78Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        q78 q78Var = this.b;
        switch (b) {
            case 0:
                q78Var.s0(false);
                return;
            default:
                q78Var.s0(false);
                return;
        }
    }
}
