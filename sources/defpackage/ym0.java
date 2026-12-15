package defpackage;
public final class ym0 implements wm0 {
    public final byte a;
    public final yxb b;

    public ym0(yxb yxbVar, byte b) {
        this.a = b;
        this.b = yxbVar;
    }

    @Override
    public final int m(yxb yxbVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        yxb yxbVar2 = this.b;
        switch (b) {
            case 0:
                if (!q4e.d(dlc.t0, yxbVar2)) {
                    return hp2.o(cyb.u0(cyb.De, yxbVar), 255);
                }
                if (ye6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return cyb.p1(f, cyb.u0(cyb.De, yxbVar));
            case 1:
                if (!q4e.d(dlc.t0, yxbVar2)) {
                    if (z) {
                        i = cyb.m8;
                    } else {
                        i = cyb.Ne;
                    }
                    return hp2.o(cyb.u0(i, yxbVar), 255);
                }
                if (ye6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return cyb.p1(f2, cyb.u0(cyb.Ne, yxbVar));
            default:
                if (!q4e.d(dlc.t0, yxbVar2)) {
                    if (z) {
                        i2 = cyb.m8;
                    } else {
                        i2 = cyb.Ne;
                    }
                    return hp2.o(cyb.u0(i2, yxbVar), 255);
                }
                if (ye6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return cyb.p1(f3, cyb.u0(cyb.Ne, yxbVar));
        }
    }
}
