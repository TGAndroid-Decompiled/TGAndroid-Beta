package defpackage;
public final class zo8 extends cne {
    public static final Object j = new Object();
    public final nz6 e;
    public final boolean f;
    public final boolean g;
    public final hz6 h;
    public final long i;

    public zo8(ap8 ap8Var) {
        hz6 hz6Var;
        this.e = ap8Var.u();
        this.f = ap8Var.c0();
        this.g = ap8Var.u0();
        if (ap8Var.P0()) {
            hz6Var = hz6.f;
        } else {
            hz6Var = null;
        }
        this.h = hz6Var;
        this.i = t7f.X(ap8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final zme f(int i, zme zmeVar, boolean z) {
        fa faVar = fa.c;
        Object obj = j;
        zmeVar.h(obj, obj, 0, this.i, 0L, false);
        return zmeVar;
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
    public final bne m(int i, bne bneVar, long j2) {
        bneVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        bneVar.j = false;
        return bneVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
