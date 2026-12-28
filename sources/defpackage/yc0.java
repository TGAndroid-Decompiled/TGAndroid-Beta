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
        StringBuilder m = emb.m(i, "av01.", ".");
        Object[] objArr = {Integer.valueOf(i2)};
        String str2 = t7f.a;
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
            of1 of1Var = new of1(bArr.length, bArr);
            of1Var.m();
            int f3 = of1Var.f(7);
            if (f3 != 1) {
                cdg.g("Av1Config", "Unsupported av1C version: " + f3);
                return null;
            }
            int f4 = of1Var.f(3);
            int f5 = of1Var.f(5);
            boolean e = of1Var.e();
            boolean e2 = of1Var.e();
            boolean e3 = of1Var.e();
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
            of1Var.n(13);
            String a = a(f4, f5, i, e);
            if (of1Var.b() <= 0) {
                return new yc0(i, a);
            }
            of1Var.m();
            int f6 = of1Var.f(4);
            if (f6 != 1) {
                cdg.f("Av1Config", "Unsupported obu_type: " + f6);
                return new yc0(i, a);
            } else if (of1Var.e()) {
                cdg.f("Av1Config", "Unsupported obu_extension_flag");
                return new yc0(i, a);
            } else {
                boolean e4 = of1Var.e();
                of1Var.m();
                if (e4 && of1Var.f(8) > 127) {
                    cdg.f("Av1Config", "Excessive obu_size");
                    return new yc0(i, a);
                }
                int f7 = of1Var.f(3);
                of1Var.m();
                if (of1Var.e()) {
                    cdg.f("Av1Config", "Unsupported reduced_still_picture_header");
                    return new yc0(i, a);
                } else if (of1Var.e()) {
                    cdg.f("Av1Config", "Unsupported timing_info_present_flag");
                    return new yc0(i, a);
                } else if (of1Var.e()) {
                    cdg.f("Av1Config", "Unsupported initial_display_delay_present_flag");
                    return new yc0(i, a);
                } else {
                    int f8 = of1Var.f(5);
                    boolean z = false;
                    for (int i4 = 0; i4 <= f8; i4++) {
                        of1Var.n(12);
                        if (of1Var.f(5) > 7) {
                            of1Var.m();
                        }
                    }
                    int f9 = of1Var.f(4);
                    int f10 = of1Var.f(4);
                    of1Var.n(f9 + 1);
                    of1Var.n(f10 + 1);
                    if (of1Var.e()) {
                        of1Var.n(7);
                    }
                    of1Var.n(7);
                    boolean e5 = of1Var.e();
                    if (e5) {
                        of1Var.n(2);
                    }
                    if (of1Var.e()) {
                        f = 2;
                    } else {
                        f = of1Var.f(1);
                    }
                    if (f > 0 && !of1Var.e()) {
                        of1Var.n(1);
                    }
                    if (e5) {
                        of1Var.n(3);
                    }
                    of1Var.n(3);
                    boolean e6 = of1Var.e();
                    if (f7 == 2 && e6) {
                        of1Var.m();
                    }
                    if (f7 != 1 && of1Var.e()) {
                        z = true;
                    }
                    if (!of1Var.e()) {
                        return new yc0(i, a);
                    }
                    int f11 = of1Var.f(8);
                    int f12 = of1Var.f(8);
                    int f13 = of1Var.f(8);
                    if (!z && f11 == 1 && f12 == 13 && f13 == 0) {
                        f2 = 1;
                    } else {
                        f2 = of1Var.f(1);
                    }
                    int i5 = wn2.i(f11);
                    if (f2 == 1) {
                        i2 = 1;
                    } else {
                        i2 = 2;
                    }
                    return new yc0(i, i5, i2, wn2.j(f12), a);
                }
            }
        } catch (RuntimeException e7) {
            throw c78.a("Error parsing AV1 config", e7);
        }
    }

    public yc0(int i, String str) {
        this(i, -1, -1, -1, str);
    }
}
