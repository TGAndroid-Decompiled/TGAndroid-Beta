package defpackage;

import android.content.DialogInterface;
public final class z86 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final d96 b;
    public final boolean c;

    public z86(d96 d96Var, boolean z, byte b) {
        this.a = b;
        this.b = d96Var;
        this.c = z;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        boolean z = this.c;
        d96 d96Var = this.b;
        switch (b) {
            case 0:
                d96.A0(d96Var.getContext(), d96Var.m1, d96Var.r1, z);
                return;
            default:
                d96.A0(d96Var.getContext(), d96Var.m1, d96Var.r1, z);
                return;
        }
    }
}
