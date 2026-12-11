package defpackage;
public final class yn6 extends fs4 {
    public final byte f;

    public yn6(j0c j0cVar, byte b) {
        super(j0cVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                j0c j0cVar = this.e;
                int e = j0cVar.e(i, i2, z);
                if (e == -1) {
                    return j0cVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final g0c f(int i, g0c g0cVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, g0cVar, z);
                g0cVar.f = true;
                return g0cVar;
            default:
                return super.f(i, g0cVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                j0c j0cVar = this.e;
                int k = j0cVar.k(i, i2, z);
                if (k == -1) {
                    return j0cVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final i0c m(int i, i0c i0cVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, i0cVar, j);
                i0cVar.j = true;
                return i0cVar;
            default:
                return super.m(i, i0cVar, j);
        }
    }
}
