package defpackage;

import android.content.DialogInterface;
public final class xi3 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final xl3 b;

    public xi3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                xl3Var.X3();
                return;
            case 1:
                if (xl3Var.Y3 != null) {
                    xl3Var.getMessagesController().w4(0L, xl3Var.Y3);
                    xl3Var.Y3 = null;
                    xl3Var.g5();
                    return;
                }
                return;
            case 2:
                xl3Var.z3(true);
                return;
            default:
                xl3Var.z3(true);
                return;
        }
    }
}
