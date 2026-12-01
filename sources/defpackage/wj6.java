package defpackage;

import android.content.DialogInterface;
public final class wj6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final bk6 b;

    public wj6(bk6 bk6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                bk6Var.v0.finishFragment();
                return;
            default:
                bk6Var.v0.finishFragment();
                return;
        }
    }
}
