package defpackage;
public final class wm0 implements um0 {
    public final byte a;
    public final k0c b;

    public wm0(k0c k0cVar, byte b) {
        this.a = b;
        this.b = k0cVar;
    }

    @Override
    public final int m(k0c k0cVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        k0c k0cVar2 = this.b;
        switch (b) {
            case 0:
                if (!v7e.d(znc.t0, k0cVar2)) {
                    return fp2.p(p0c.u0(p0c.De, k0cVar), 255);
                }
                if (nf6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return p0c.p1(f, p0c.u0(p0c.De, k0cVar));
            case 1:
                if (!v7e.d(znc.t0, k0cVar2)) {
                    if (z) {
                        i = p0c.m8;
                    } else {
                        i = p0c.Ne;
                    }
                    return fp2.p(p0c.u0(i, k0cVar), 255);
                }
                if (nf6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return p0c.p1(f2, p0c.u0(p0c.Ne, k0cVar));
            default:
                if (!v7e.d(znc.t0, k0cVar2)) {
                    if (z) {
                        i2 = p0c.m8;
                    } else {
                        i2 = p0c.Ne;
                    }
                    return p0c.E(fp2.p(p0c.u0(i2, k0cVar), 255), k0cVar);
                }
                if (nf6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return p0c.E(p0c.p1(f3, p0c.u0(p0c.Ne, k0cVar)), k0cVar);
        }
    }
}
