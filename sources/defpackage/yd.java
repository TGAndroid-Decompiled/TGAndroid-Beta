package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class yd implements gt7, ca9, ha6, xt2 {
    public final byte a;
    public final int b;

    public yd(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        yj8 yj8Var = (yj8) obj;
        switch (b) {
            case 6:
                yj8Var.e0(i);
                return;
            case 7:
                yj8Var.K(i);
                return;
            case 8:
                yj8Var.n0(i);
                return;
            default:
                yj8Var.I0(i);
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
                    return xd6.M0(2131748277, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return xd6.D0().z0().format(epochMilli) + ", " + xd6.D0().v0().format(epochMilli);
                }
                return xd6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        lj8 lj8Var = (lj8) obj;
        switch (b) {
            case 3:
                lj8Var.g(i);
                return;
            default:
                lj8Var.d(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
