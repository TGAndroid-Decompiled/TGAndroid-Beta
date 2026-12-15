package defpackage;
public final class ym0 implements wm0 {
    public final byte a;
    public final cyb b;

    public ym0(cyb cybVar, byte b) {
        this.a = b;
        this.b = cybVar;
    }

    @Override
    public final int m(cyb cybVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        cyb cybVar2 = this.b;
        switch (b) {
            case 0:
                if (!u4e.d(ilc.t0, cybVar2)) {
                    return hp2.o(gyb.u0(gyb.De, cybVar), 255);
                }
                if (bf6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return gyb.p1(f, gyb.u0(gyb.De, cybVar));
            case 1:
                if (!u4e.d(ilc.t0, cybVar2)) {
                    if (z) {
                        i = gyb.m8;
                    } else {
                        i = gyb.Ne;
                    }
                    return hp2.o(gyb.u0(i, cybVar), 255);
                }
                if (bf6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return gyb.p1(f2, gyb.u0(gyb.Ne, cybVar));
            default:
                if (!u4e.d(ilc.t0, cybVar2)) {
                    if (z) {
                        i2 = gyb.m8;
                    } else {
                        i2 = gyb.Ne;
                    }
                    return hp2.o(gyb.u0(i2, cybVar), 255);
                }
                if (bf6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return gyb.p1(f3, gyb.u0(gyb.Ne, cybVar));
        }
    }
}
