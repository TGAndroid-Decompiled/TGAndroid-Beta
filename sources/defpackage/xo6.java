package defpackage;
public final class xo6 extends vs4 {
    public final byte f;

    public xo6(j2c j2cVar, byte b) {
        super(j2cVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                j2c j2cVar = this.e;
                int e = j2cVar.e(i, i2, z);
                if (e == -1) {
                    return j2cVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final g2c f(int i, g2c g2cVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, g2cVar, z);
                g2cVar.f = true;
                return g2cVar;
            default:
                return super.f(i, g2cVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                j2c j2cVar = this.e;
                int k = j2cVar.k(i, i2, z);
                if (k == -1) {
                    return j2cVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final i2c m(int i, i2c i2cVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, i2cVar, j);
                i2cVar.j = true;
                return i2cVar;
            default:
                return super.m(i, i2cVar, j);
        }
    }
}
