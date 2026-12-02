package defpackage;

import android.content.Context;
public final class vx7 implements qic {
    public final byte a;
    public final Context b;
    public final int c;
    public final stb d;
    public final kx7 e;
    public final Boolean f;

    public vx7(Context context, int i, stb stbVar, kx7 kx7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = stbVar;
        this.e = kx7Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kx7 kx7Var = this.e;
        switch (b) {
            case 0:
                b41 j = kx7Var.j();
                gy7.t(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                b41 j2 = kx7Var.j();
                gy7.t(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                b41 j3 = kx7Var.j();
                gy7.t(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                b41 j4 = kx7Var.j();
                gy7.t(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
