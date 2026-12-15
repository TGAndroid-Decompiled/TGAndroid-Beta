package defpackage;

import android.content.DialogInterface;
public final class w48 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final o58 b;

    public w48(o58 o58Var, byte b) {
        this.a = b;
        this.b = o58Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                o58Var.s0(false);
                return;
            default:
                o58Var.s0(false);
                return;
        }
    }
}
