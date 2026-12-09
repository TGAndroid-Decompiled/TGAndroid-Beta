package defpackage;

import android.content.DialogInterface;
public final class w36 implements DialogInterface.OnDismissListener {
    public final byte a;
    public final int b;
    public final iva c;
    public final Object d;

    public w36(iva ivaVar, Object obj, int i, byte b) {
        this.a = b;
        this.c = ivaVar;
        this.d = obj;
        this.b = i;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.d;
        iva ivaVar = this.c;
        switch (b) {
            case 0:
                o46 o46Var = (o46) ivaVar;
                if (o46Var.A1 == ((b46) obj)) {
                    o46Var.A1 = null;
                }
                o46Var.k0(false);
                o46Var.y0(i);
                return;
            default:
                y48 y48Var = (y48) ivaVar;
                y48Var.O1 = null;
                if (((boolean[]) obj)[0]) {
                    y48Var.s0(false);
                }
                y48Var.L0(i);
                return;
        }
    }
}
