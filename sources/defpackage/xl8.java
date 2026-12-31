package defpackage;
public final class xl8 extends zye {
    public static final Object j = new Object();
    public final ww6 e;
    public final boolean f;
    public final boolean g;
    public final rw6 h;
    public final long i;

    public xl8(yl8 yl8Var) {
        rw6 rw6Var;
        this.e = yl8Var.u();
        this.f = yl8Var.c0();
        this.g = yl8Var.u0();
        if (yl8Var.P0()) {
            rw6Var = rw6.f;
        } else {
            rw6Var = null;
        }
        this.h = rw6Var;
        this.i = pjf.X(yl8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final wye f(int i, wye wyeVar, boolean z) {
        ha haVar = ha.c;
        Object obj = j;
        wyeVar.h(obj, obj, 0, this.i, 0L, false);
        return wyeVar;
    }

    @Override
    public final int h() {
        return 1;
    }

    @Override
    public final Object l(int i) {
        return j;
    }

    @Override
    public final yye m(int i, yye yyeVar, long j2) {
        yyeVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        yyeVar.j = false;
        return yyeVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
