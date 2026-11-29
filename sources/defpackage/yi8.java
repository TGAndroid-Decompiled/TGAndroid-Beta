package defpackage;
public final class yi8 extends cvb {
    public static final Object j = new Object();
    public final dv6 e;
    public final boolean f;
    public final boolean g;
    public final xu6 h;
    public final long i;

    public yi8(zi8 zi8Var) {
        xu6 xu6Var;
        this.e = zi8Var.u();
        this.f = zi8Var.c0();
        this.g = zi8Var.u0();
        if (zi8Var.P0()) {
            xu6Var = xu6.f;
        } else {
            xu6Var = null;
        }
        this.h = xu6Var;
        this.i = ifc.T(zi8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final zub f(int i, zub zubVar, boolean z) {
        ea eaVar = ea.c;
        Object obj = j;
        zubVar.h(obj, obj, 0, this.i, 0L, false);
        return zubVar;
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
    public final bvb m(int i, bvb bvbVar, long j2) {
        bvbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        bvbVar.j = false;
        return bvbVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
