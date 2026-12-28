package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class xf implements sy7, mn0, ve9, we6, nv2 {
    public final byte a;
    public final int b;

    public xf(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        int i = this.b;
        ap8 ap8Var = (ap8) obj;
        switch (b) {
            case 7:
                ap8Var.e0(i);
                return;
            case 8:
                ap8Var.K(i);
                return;
            case 9:
                ap8Var.n0(i);
                return;
            default:
                ap8Var.I0(i);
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
                    return ki6.M0(2131748170, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return ki6.D0().z0().format(epochMilli) + ", " + ki6.D0().v0().format(epochMilli);
                }
                return ki6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final int e(wie wieVar, boolean z) {
        float f;
        if (crh.e(262144)) {
            f = 0.85f;
        } else {
            f = 0.8f;
        }
        return ksg.n(f, aje.u0(this.b, wieVar), aje.u0(aje.X5, wieVar));
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        no8 no8Var = (no8) obj;
        switch (b) {
            case 4:
                no8Var.g(i);
                return;
            default:
                no8Var.c(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
