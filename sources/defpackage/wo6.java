package defpackage;
public final class wo6 extends us4 {
    public final byte f;

    public wo6(h2c h2cVar, byte b) {
        super(h2cVar);
        this.f = b;
    }

    @Override
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                h2c h2cVar = this.e;
                int e = h2cVar.e(i, i2, z);
                if (e == -1) {
                    return h2cVar.a(z);
                }
                return e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override
    public final e2c f(int i, e2c e2cVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, e2cVar, z);
                e2cVar.f = true;
                return e2cVar;
            default:
                return super.f(i, e2cVar, z);
        }
    }

    @Override
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                h2c h2cVar = this.e;
                int k = h2cVar.k(i, i2, z);
                if (k == -1) {
                    return h2cVar.c(z);
                }
                return k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override
    public final g2c m(int i, g2c g2cVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, g2cVar, j);
                g2cVar.j = true;
                return g2cVar;
            default:
                return super.m(i, g2cVar, j);
        }
    }
}
