package defpackage;

import android.content.DialogInterface;
public final class yh3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final yk3 b;

    public yh3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.W3();
                return;
            case 1:
                if (yk3Var.Y3 != null) {
                    yk3Var.getMessagesController().v4(0L, yk3Var.Y3);
                    yk3Var.Y3 = null;
                    yk3Var.f5();
                    return;
                }
                return;
            case 2:
                yk3Var.z3(true);
                return;
            default:
                yk3Var.z3(true);
                return;
        }
    }
}
