package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class zf implements rv7, gn0, cb9, mb6, zt2 {
    public final byte a;
    public final int b;

    public zf(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        yl8 yl8Var = (yl8) obj;
        switch (b) {
            case 7:
                yl8Var.e0(i);
                return;
            case 8:
                yl8Var.K(i);
                return;
            case 9:
                yl8Var.n0(i);
                return;
            default:
                yl8Var.I0(i);
                return;
        }
    }

    @Override
    public final String b(int i) {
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
                    return rf6.M0(2131748137, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return rf6.D0().z0().format(epochMilli) + ", " + rf6.D0().v0().format(epochMilli);
                }
                return rf6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final int e(wue wueVar, boolean z) {
        float f;
        if (a3i.e(262144)) {
            f = 0.85f;
        } else {
            f = 0.8f;
        }
        return u3h.n(f, ave.u0(this.b, wueVar), ave.u0(ave.X5, wueVar));
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        ll8 ll8Var = (ll8) obj;
        switch (b) {
            case 4:
                ll8Var.g(i);
                return;
            default:
                ll8Var.d(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
