package defpackage;

import android.content.Context;
public final class zy7 implements yjf {
    public final byte a;
    public final Context b;
    public final int c;
    public final wue d;
    public final ly7 e;
    public final Boolean f;

    public zy7(Context context, int i, wue wueVar, ly7 ly7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = wueVar;
        this.e = ly7Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ly7 ly7Var = this.e;
        switch (b) {
            case 0:
                j41 j = ly7Var.j();
                mz7.w(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                j41 j2 = ly7Var.j();
                mz7.w(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                j41 j3 = ly7Var.j();
                mz7.w(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                j41 j4 = ly7Var.j();
                mz7.w(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
