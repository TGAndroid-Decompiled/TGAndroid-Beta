package defpackage;
public final class ym0 implements wm0 {
    public final byte a;
    public final rxb b;

    public ym0(rxb rxbVar, byte b) {
        this.a = b;
        this.b = rxbVar;
    }

    @Override
    public final int m(rxb rxbVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        rxb rxbVar2 = this.b;
        switch (b) {
            case 0:
                if (!g4e.d(wkc.t0, rxbVar2)) {
                    return hp2.o(vxb.u0(vxb.De, rxbVar), 255);
                }
                if (we6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return vxb.p1(f, vxb.u0(vxb.De, rxbVar));
            case 1:
                if (!g4e.d(wkc.t0, rxbVar2)) {
                    if (z) {
                        i = vxb.m8;
                    } else {
                        i = vxb.Ne;
                    }
                    return hp2.o(vxb.u0(i, rxbVar), 255);
                }
                if (we6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return vxb.p1(f2, vxb.u0(vxb.Ne, rxbVar));
            default:
                if (!g4e.d(wkc.t0, rxbVar2)) {
                    if (z) {
                        i2 = vxb.m8;
                    } else {
                        i2 = vxb.Ne;
                    }
                    return hp2.o(vxb.u0(i2, rxbVar), 255);
                }
                if (we6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return vxb.p1(f3, vxb.u0(vxb.Ne, rxbVar));
        }
    }
}
