package defpackage;
public final class zn6 extends hs4 {
    public final byte f;

    public zn6(o0c o0cVar, byte b) {
        super(o0cVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                o0c o0cVar = this.e;
                int e = o0cVar.e(i, i2, z);
                if (e == -1) {
                    return o0cVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final l0c f(int i, l0c l0cVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, l0cVar, z);
                l0cVar.f = true;
                return l0cVar;
            default:
                return super.f(i, l0cVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                o0c o0cVar = this.e;
                int k = o0cVar.k(i, i2, z);
                if (k == -1) {
                    return o0cVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final n0c m(int i, n0c n0cVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, n0cVar, j);
                n0cVar.j = true;
                return n0cVar;
            default:
                return super.m(i, n0cVar, j);
        }
    }
}
