package defpackage;

import android.content.DialogInterface;
public final class xy9 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final kz9 b;

    public xy9(kz9 kz9Var, byte b) {
        this.a = b;
        this.b = kz9Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        kz9 kz9Var = this.b;
        switch (b) {
            case 0:
                kz9Var.dismiss();
                return;
            default:
                kz9Var.N0 = null;
                return;
        }
    }
}
