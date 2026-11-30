package defpackage;
public final class xj8 extends xvb {
    public static final Object j = new Object();
    public final lv6 e;
    public final boolean f;
    public final boolean g;
    public final fv6 h;
    public final long i;

    public xj8(yj8 yj8Var) {
        fv6 fv6Var;
        this.e = yj8Var.u();
        this.f = yj8Var.c0();
        this.g = yj8Var.u0();
        if (yj8Var.P0()) {
            fv6Var = fv6.f;
        } else {
            fv6Var = null;
        }
        this.h = fv6Var;
        this.i = egc.T(yj8Var.z());
    }

    @Override
    public final int b(Object obj) {
        if (j != obj) {
            return -1;
        }
        return 0;
    }

    @Override
    public final uvb f(int i, uvb uvbVar, boolean z) {
        ea eaVar = ea.c;
        Object obj = j;
        uvbVar.h(obj, obj, 0, this.i, 0L, false);
        return uvbVar;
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
    public final wvb m(int i, wvb wvbVar, long j2) {
        wvbVar.b(j, this.e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f, this.g, this.h, 0L, this.i, 0, 0, 0L);
        wvbVar.j = false;
        return wvbVar;
    }

    @Override
    public final int o() {
        return 1;
    }
}
