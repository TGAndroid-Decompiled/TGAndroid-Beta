package defpackage;

import android.content.Context;
public final class w78 implements yvc {
    public final byte a;
    public final Context b;
    public final int c;
    public final f6c d;
    public final i78 e;
    public final Boolean f;

    public w78(Context context, int i, f6c f6cVar, i78 i78Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = f6cVar;
        this.e = i78Var;
        this.f = bool;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        i78 i78Var = this.e;
        switch (b) {
            case 0:
                d51 j = i78Var.j();
                j88.v(this.b, this.c, this.d, j, (String) obj, this.f);
                return;
            case 1:
                d51 j2 = i78Var.j();
                j88.v(this.b, this.c, this.d, j2, (String) obj, this.f);
                return;
            case 2:
                d51 j3 = i78Var.j();
                j88.v(this.b, this.c, this.d, j3, (String) obj, this.f);
                return;
            default:
                d51 j4 = i78Var.j();
                j88.v(this.b, this.c, this.d, j4, (String) obj, this.f);
                return;
        }
    }
}
