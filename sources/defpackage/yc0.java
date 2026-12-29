package defpackage;

import java.util.Locale;
public final class yc0 {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    public yc0(int i, int i2, int i3, int i4, String str) {
        this.a = i;
        this.e = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static String a(int i, int i2, int i3, boolean z) {
        String str;
        StringBuilder m = mob.m(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str2 = lbf.a;
        Locale locale = Locale.US;
        m.append(String.format(locale, "%02d", objArr));
        if (z) {
            str = "H";
        } else {
            str = "M";
        }
        m.append(str);
        m.append(".");
        m.append(String.format(locale, "%02d", Integer.valueOf(i3)));
        return m.toString();
    }

    public static yc0 b(byte[] bArr) {
        int i;
        int f;
        int f2;
        int i2;
        int i3;
        try {
            pf1 pf1Var = new pf1(bArr.length, bArr);
            pf1Var.m();
            int f3 = pf1Var.f(7);
            if (f3 != 1) {
                tgg.g("Av1Config", "Unsupported av1C version: " + f3);
                return null;
            }
            int f4 = pf1Var.f(3);
            int f5 = pf1Var.f(5);
            boolean e = pf1Var.e();
            boolean e2 = pf1Var.e();
            boolean e3 = pf1Var.e();
            if (e2) {
                if (e3) {
                    i3 = 12;
                } else {
                    i3 = 10;
                }
                i = i3;
            } else {
                i = 8;
            }
            pf1Var.n(13);
            String a = a(f4, f5, i, e);
            if (pf1Var.b() <= 0) {
                return new yc0(i, a);
            }
            pf1Var.m();
            int f6 = pf1Var.f(4);
            if (f6 != 1) {
                tgg.f("Av1Config", "Unsupported obu_type: " + f6);
                return new yc0(i, a);
            } else if (pf1Var.e()) {
                tgg.f("Av1Config", "Unsupported obu_extension_flag");
                return new yc0(i, a);
            } else {
                boolean e4 = pf1Var.e();
                pf1Var.m();
                if (e4 && pf1Var.f(8) > 127) {
                    tgg.f("Av1Config", "Excessive obu_size");
                    return new yc0(i, a);
                }
                int f7 = pf1Var.f(3);
                pf1Var.m();
                if (pf1Var.e()) {
                    tgg.f("Av1Config", "Unsupported reduced_still_picture_header");
                    return new yc0(i, a);
                } else if (pf1Var.e()) {
                    tgg.f("Av1Config", "Unsupported timing_info_present_flag");
                    return new yc0(i, a);
                } else if (pf1Var.e()) {
                    tgg.f("Av1Config", "Unsupported initial_display_delay_present_flag");
                    return new yc0(i, a);
                } else {
                    int f8 = pf1Var.f(5);
                    boolean z = false;
                    for (int i4 = 0; i4 <= f8; i4++) {
                        pf1Var.n(12);
                        if (pf1Var.f(5) > 7) {
                            pf1Var.m();
                        }
                    }
                    int f9 = pf1Var.f(4);
                    int f10 = pf1Var.f(4);
                    pf1Var.n(f9 + 1);
                    pf1Var.n(f10 + 1);
                    if (pf1Var.e()) {
                        pf1Var.n(7);
                    }
                    pf1Var.n(7);
                    boolean e5 = pf1Var.e();
                    if (e5) {
                        pf1Var.n(2);
                    }
                    if (pf1Var.e()) {
                        f = 2;
                    } else {
                        f = pf1Var.f(1);
                    }
                    if (f > 0 && !pf1Var.e()) {
                        pf1Var.n(1);
                    }
                    if (e5) {
                        pf1Var.n(3);
                    }
                    pf1Var.n(3);
                    boolean e6 = pf1Var.e();
                    if (f7 == 2 && e6) {
                        pf1Var.m();
                    }
                    if (f7 != 1 && pf1Var.e()) {
                        z = true;
                    }
                    if (!pf1Var.e()) {
                        return new yc0(i, a);
                    }
                    int f11 = pf1Var.f(8);
                    int f12 = pf1Var.f(8);
                    int f13 = pf1Var.f(8);
                    if (!z && f11 == 1 && f12 == 13 && f13 == 0) {
                        f2 = 1;
                    } else {
                        f2 = pf1Var.f(1);
                    }
                    int i5 = xn2.i(f11);
                    if (f2 == 1) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    return new yc0(i, i5, i2, xn2.j(f12), a);
                }
            }
        } catch (RuntimeException e7) {
            throw u88.a("Error parsing AV1 config", e7);
        }
    }

    public yc0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
