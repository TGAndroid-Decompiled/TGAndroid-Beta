package defpackage;

import android.content.DialogInterface;
public final class za6 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final c6b c;
    public final Object d;

    public za6(c6b c6bVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = c6bVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        c6b c6bVar = this.c;
        switch (b) {
            case 0:
                rb6 rb6Var = (rb6) c6bVar;
                if (rb6Var.F1 == ((fb6) obj)) {
                    rb6Var.F1 = null;
                }
                rb6Var.l0(false);
                rb6Var.z0(i);
                return;
            default:
                sd8 sd8Var = (sd8) c6bVar;
                sd8Var.U1 = null;
                if (((boolean[]) obj)[0]) {
                    sd8Var.s0(false);
                }
                sd8Var.L0(i);
                return;
        }
    }
}
