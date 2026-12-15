package defpackage;
public final class zo6 extends vs4 {
    public final byte f;

    public zo6(l2c l2cVar, byte b) {
        super(l2cVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                l2c l2cVar = this.e;
                int e = l2cVar.e(i, i2, z);
                if (e == -1) {
                    return l2cVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final i2c f(int i, i2c i2cVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, i2cVar, z);
                i2cVar.f = true;
                return i2cVar;
            default:
                return super.f(i, i2cVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                l2c l2cVar = this.e;
                int k = l2cVar.k(i, i2, z);
                if (k == -1) {
                    return l2cVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final k2c m(int i, k2c k2cVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, k2cVar, j);
                k2cVar.j = true;
                return k2cVar;
            default:
                return super.m(i, k2cVar, j);
        }
    }
}
