package defpackage;

import android.content.DialogInterface;
public final class yi6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final dj6 b;

    public yi6(dj6 dj6Var, byte b) {
        this.a = b;
        this.b = dj6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                dj6Var.v0.finishFragment();
                return;
            default:
                dj6Var.v0.finishFragment();
                return;
        }
    }
}
