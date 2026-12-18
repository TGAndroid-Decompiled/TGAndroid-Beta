package defpackage;

import android.content.DialogInterface;
public final class z76 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final d86 b;
    public final boolean c;

    public z76(d86 d86Var, boolean z, byte b) {
        this.a = b;
        this.b = d86Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        d86 d86Var = this.b;
        switch (b) {
            case 0:
                d86.y0(d86Var.getContext(), d86Var.m1, d86Var.r1, z);
                return;
            default:
                d86.y0(d86Var.getContext(), d86Var.m1, d86Var.r1, z);
                return;
        }
    }
}
