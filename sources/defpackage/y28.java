package defpackage;

import android.content.Context;
public final class y28 implements cqc {
    public final byte a;
    public final Context b;
    public final int c;
    public final k0c d;
    public final k28 e;
    public final Boolean f;

    public y28(Context context, int i, k0c k0cVar, k28 k28Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = k0cVar;
        this.e = k28Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        k28 k28Var = this.e;
        switch (b) {
            case 0:
                j41 j = k28Var.j();
                l38.v(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                j41 j2 = k28Var.j();
                l38.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                j41 j3 = k28Var.j();
                l38.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                j41 j4 = k28Var.j();
                l38.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
