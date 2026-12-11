package defpackage;
public final class ym0 implements wm0 {
    public final byte a;
    public final ewb b;

    public ym0(ewb ewbVar, byte b) {
        this.a = b;
        this.b = ewbVar;
    }

    @Override
    public final int m(ewb ewbVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        ewb ewbVar2 = this.b;
        switch (b) {
            case 0:
                if (!o2e.d(djc.t0, ewbVar2)) {
                    return vo2.o(jwb.w0(jwb.Je, ewbVar), 255);
                }
                if (ae6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return jwb.r1(f, jwb.w0(jwb.Je, ewbVar));
            case 1:
                if (!o2e.d(djc.t0, ewbVar2)) {
                    if (z) {
                        i = jwb.s8;
                    } else {
                        i = jwb.Te;
                    }
                    return vo2.o(jwb.w0(i, ewbVar), 255);
                }
                if (ae6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return jwb.r1(f2, jwb.w0(jwb.Te, ewbVar));
            default:
                if (!o2e.d(djc.t0, ewbVar2)) {
                    if (z) {
                        i2 = jwb.s8;
                    } else {
                        i2 = jwb.Te;
                    }
                    return vo2.o(jwb.w0(i2, ewbVar), 255);
                }
                if (ae6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return jwb.r1(f3, jwb.w0(jwb.Te, ewbVar));
        }
    }
}
