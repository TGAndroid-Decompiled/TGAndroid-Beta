package defpackage;
public final class xm0 implements vm0 {
    public final byte a;
    public final iwb b;

    public xm0(iwb iwbVar, byte b) {
        this.a = b;
        this.b = iwbVar;
    }

    @Override
    public final int l(iwb iwbVar, boolean z) {
        float f;
        float f2;
        int i;
        float f3;
        int i2;
        byte b = this.a;
        iwb iwbVar2 = this.b;
        switch (b) {
            case 0:
                if (!v2e.d(njc.t0, iwbVar2)) {
                    return vo2.o(nwb.w0(nwb.Je, iwbVar), 255);
                }
                if (be6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.76f;
                }
                return nwb.r1(f, nwb.w0(nwb.Je, iwbVar));
            case 1:
                if (!v2e.d(njc.t0, iwbVar2)) {
                    if (z) {
                        i = nwb.s8;
                    } else {
                        i = nwb.Te;
                    }
                    return vo2.o(nwb.w0(i, iwbVar), 255);
                }
                if (be6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return nwb.r1(f2, nwb.w0(nwb.Te, iwbVar));
            default:
                if (!v2e.d(njc.t0, iwbVar2)) {
                    if (z) {
                        i2 = nwb.s8;
                    } else {
                        i2 = nwb.Te;
                    }
                    return vo2.o(nwb.w0(i2, iwbVar), 255);
                }
                if (be6.e(262144)) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.76f;
                }
                return nwb.r1(f3, nwb.w0(nwb.Te, iwbVar));
        }
    }
}
