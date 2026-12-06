package defpackage;

import android.content.DialogInterface;
public final class y28 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final q38 b;

    public y28(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                q38Var.s0(false);
                return;
            default:
                q38Var.s0(false);
                return;
        }
    }
}
