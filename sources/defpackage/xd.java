package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class xd implements ku7, eb9, fb6, ru2 {
    public final byte a;
    public final int b;

    public xd(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        cl8 cl8Var = (cl8) obj;
        switch (b) {
            case 6:
                cl8Var.e0(i);
                return;
            case 7:
                cl8Var.K(i);
                return;
            case 8:
                cl8Var.n0(i);
                return;
            default:
                cl8Var.I0(i);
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
                    return ve6.M0(2131748277, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return ve6.D0().z0().format(epochMilli) + ", " + ve6.D0().v0().format(epochMilli);
                }
                return ve6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        pk8 pk8Var = (pk8) obj;
        switch (b) {
            case 3:
                pk8Var.g(i);
                return;
            default:
                pk8Var.f(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
