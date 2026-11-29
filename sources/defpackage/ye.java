package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class ye implements js7, f99, z96, tu2 {
    public final byte a;
    public final int b;

    public ye(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        zi8 zi8Var = (zi8) obj;
        switch (b) {
            case 6:
                zi8Var.e0(i);
                return;
            case 7:
                zi8Var.K(i);
                return;
            case 8:
                zi8Var.n0(i);
                return;
            default:
                zi8Var.I0(i);
                return;
        }
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        int i2 = this.b;
        switch (b) {
            case 0:
                if (i == i2) {
                    return "—";
                }
                return String.format("%02d", Integer.valueOf(i));
            default:
                if (i == 0) {
                    return nd6.M0(2131748253, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return nd6.D0().z0().format(epochMilli) + ", " + nd6.D0().v0().format(epochMilli);
                }
                return nd6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        mi8 mi8Var = (mi8) obj;
        switch (b) {
            case 3:
                mi8Var.g(i);
                return;
            default:
                mi8Var.d(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
