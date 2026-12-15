package defpackage;

import android.content.DialogInterface;
public final class z48 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final r58 b;

    public z48(r58 r58Var, byte b) {
        this.a = b;
        this.b = r58Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        r58 r58Var = this.b;
        switch (b) {
            case 0:
                r58Var.s0(false);
                return;
            default:
                r58Var.s0(false);
                return;
        }
    }
}
