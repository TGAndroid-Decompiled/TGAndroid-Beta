package defpackage;

import android.content.Context;
public final class vw7 implements vhc {
    public final byte a;
    public final Context b;
    public final int c;
    public final atb d;
    public final uw7 e;

    public vw7(Context context, int i, atb atbVar, uw7 uw7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = atbVar;
        this.e = uw7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        uw7 uw7Var = this.e;
        switch (b) {
            case 0:
                p31 j = uw7Var.j();
                qx7.t(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                p31 j2 = uw7Var.j();
                qx7.t(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
