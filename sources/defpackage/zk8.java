package defpackage;
public final class zk8 extends zwb {
    public static final Object j = new Object();
    public final iw6 e;
    public final boolean f;
    public final boolean g;
    public final cw6 h;
    public final long i;

    public zk8(al8 al8Var) {
        cw6 cw6Var;
        this.e = al8Var.u();
        this.f = al8Var.c0();
        this.g = al8Var.u0();
        if (al8Var.P0()) {
            cw6Var = cw6.f;
        } else {
            cw6Var = null;
        }
        this.h = cw6Var;
        this.i = ghc.T(al8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final wwb f(int i, wwb wwbVar, boolean z) {
        da daVar = da.c;
        Object obj = j;
        wwbVar.h(obj, obj, 0, this.i, 0L, false);
        return wwbVar;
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
    public final ywb m(int i, ywb ywbVar, long j2) {
        ywbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        ywbVar.j = false;
        return ywbVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
