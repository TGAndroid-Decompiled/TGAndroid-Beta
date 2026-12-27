package defpackage;

import android.content.DialogInterface;
public final class yt6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final cu6 b;

    public yt6(cu6 cu6Var, byte b) {
        this.a = b;
        this.b = cu6Var;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        cu6 cu6Var = this.b;
        switch (b) {
            case 0:
                cu6Var.y0.finishFragment();
                return;
            case 1:
                cu6Var.y0.finishFragment();
                return;
            case 2:
                cu6Var.y0.finishFragment();
                return;
            default:
                cu6Var.y0.finishFragment();
                return;
        }
    }
}
