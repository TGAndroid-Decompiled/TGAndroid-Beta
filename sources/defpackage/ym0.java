package defpackage;
public final class ym0 implements wm0 {
    public final byte a;
    public final ayb b;

    public ym0(ayb aybVar, byte b) {
        this.a = b;
        this.b = aybVar;
    }

    @Override
    public final int m(ayb aybVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        ayb aybVar2 = this.b;
        switch (b) {
            case 0:
                if (!s4e.d(glc.t0, aybVar2)) {
                    return hp2.o(eyb.u0(eyb.De, aybVar), 255);
                }
                if (ze6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return eyb.p1(f, eyb.u0(eyb.De, aybVar));
            case 1:
                if (!s4e.d(glc.t0, aybVar2)) {
                    if (z) {
                        i = eyb.m8;
                    } else {
                        i = eyb.Ne;
                    }
                    return hp2.o(eyb.u0(i, aybVar), 255);
                }
                if (ze6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return eyb.p1(f2, eyb.u0(eyb.Ne, aybVar));
            default:
                if (!s4e.d(glc.t0, aybVar2)) {
                    if (z) {
                        i2 = eyb.m8;
                    } else {
                        i2 = eyb.Ne;
                    }
                    return hp2.o(eyb.u0(i2, aybVar), 255);
                }
                if (ze6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return eyb.p1(f3, eyb.u0(eyb.Ne, aybVar));
        }
    }
}
