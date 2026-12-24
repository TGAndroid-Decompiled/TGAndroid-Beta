package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class x29 {
    public final TLRPC.TL_premiumSubscriptionOption a;
    public int b;
    public long c;
    public long d;
    public long e;
    public b69 f;
    public a69 g;
    public int h;

    public x29(TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption) {
        this.a = tL_premiumSubscriptionOption;
    }

    public final void a() {
        b69 b69Var = this.f;
        if (b69Var != null && this.g == null) {
            ArrayList arrayList = b69Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                a69 a69Var = (a69) obj;
                String str = ((z59) ((ArrayList) a69Var.b.b).get(0)).d;
                int i2 = this.a.months;
                if (i2 == 12) {
                    if (str.equals("P1Y")) {
                        this.g = a69Var;
                        return;
                    }
                } else {
                    Locale locale = Locale.ROOT;
                    if (str.equals("P" + i2 + "M")) {
                        this.g = a69Var;
                        return;
                    }
                }
            }
        }
    }

    public final String b() {
        boolean b = g41.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (!b && tL_premiumSubscriptionOption.store_product != null) {
            if (this.f != null) {
                a();
                a69 a69Var = this.g;
                if (a69Var == null) {
                    return "";
                }
                return ((z59) ((ArrayList) a69Var.b.b).get(0)).c;
            }
            return "";
        }
        return tL_premiumSubscriptionOption.currency;
    }

    public final int c() {
        if (this.b == 0) {
            if (h() == 0) {
                return 0;
            }
            if (this.e != 0) {
                int i = (int) ((1.0d - (i() / this.e)) * 100.0d);
                this.b = i;
                if (i == 0) {
                    this.b = -1;
                }
            }
        }
        return this.b;
    }

    public final String d() {
        if (!g41.b() && this.a.store_product != null) {
            if (this.f == null) {
                return "";
            }
            yk0.h();
            return yk0.f(b(), 6, g(), false);
        }
        return yk0.h().e(g(), b());
    }

    public final String e() {
        if (!g41.b() && this.a.store_product != null) {
            if (this.f == null) {
                return "";
            }
            yk0.h();
            return yk0.f(b(), 6, h(), false);
        }
        return yk0.h().e(h(), b());
    }

    public final String f() {
        if (!g41.b() && this.a.store_product != null) {
            if (this.f == null) {
                return "";
            }
            yk0.h();
            return yk0.f(b(), 6, i(), false);
        }
        return yk0.h().e(i(), b());
    }

    public final long g() {
        boolean b = g41.b();
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = this.a;
        if (!b && tL_premiumSubscriptionOption.store_product != null) {
            if (this.f != null) {
                a();
                a69 a69Var = this.g;
                if (a69Var == null) {
                    return 0L;
                }
                return ((z59) ((ArrayList) a69Var.b.b).get(0)).b;
            }
            return 0L;
        }
        return tL_premiumSubscriptionOption.amount;
    }

    public final long h() {
        if (this.c == 0) {
            long g = g();
            if (g != 0) {
                this.c = g / this.a.months;
            }
        }
        return this.c;
    }

    public final long i() {
        if (this.d == 0) {
            long g = g();
            if (g != 0) {
                this.d = (long) ((g / this.a.months) * 12.0d);
            }
        }
        return this.d;
    }
}
