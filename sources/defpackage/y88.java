package defpackage;

import android.content.Context;
public final class y88 implements kyc {
    public final byte a;
    public final Context b;
    public final int c;
    public final h8c d;
    public final x88 e;

    public y88(Context context, int i, h8c h8cVar, x88 x88Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = h8cVar;
        this.e = x88Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        x88 x88Var = this.e;
        switch (b) {
            case 0:
                d61 j = x88Var.j();
                z98.v(this.b, this.c, this.d, j, (String) obj, null);
                return;
            default:
                d61 j2 = x88Var.j();
                z98.v(this.b, this.c, this.d, j2, (String) obj, null);
                return;
        }
    }
}
