package defpackage;

import j$.time.LocalDate;
import j$.time.ZoneOffset;
public final class xf implements yz7, mn0, ng9, af6, ov2 {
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
        sq8 sq8Var = (sq8) obj;
        switch (b) {
            case 7:
                sq8Var.e0(i);
                return;
            case 8:
                sq8Var.K(i);
                return;
            case 9:
                sq8Var.n0(i);
                return;
            default:
                sq8Var.I0(i);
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
                    return fj6.M0(2131748137, null);
                }
                LocalDate plusDays = LocalDate.now().plusDays(i);
                int year = plusDays.getYear();
                long epochMilli = plusDays.atStartOfDay().toInstant(ZoneOffset.UTC).toEpochMilli();
                if (year == i2) {
                    return fj6.D0().z0().format(epochMilli) + ", " + fj6.D0().v0().format(epochMilli);
                }
                return fj6.D0().x0().format(epochMilli);
        }
    }

    @Override
    public final int e(ule uleVar, boolean z) {
        float f;
        if (tuh.e(262144)) {
            f = 0.85f;
        } else {
            f = 0.8f;
        }
        return awg.n(f, yle.u0(this.b, uleVar), yle.u0(yle.X5, uleVar));
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        int i = this.b;
        fq8 fq8Var = (fq8) obj;
        switch (b) {
            case 4:
                fq8Var.g(i);
                return;
            default:
                fq8Var.c(i);
                return;
        }
    }

    @Override
    public final int run() {
        return this.b;
    }
}
