package defpackage;

import android.util.Pair;
public abstract class zwb {
    public static final vwb a = new Object();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = ghc.a;
        b = "0";
        c = "1";
        d = "2";
    }

    public int a(boolean z) {
        if (p()) {
            return -1;
        }
        return 0;
    }

    public int b(Object obj) {
        if (obj == po6.h) {
            return 0;
        }
        return -1;
    }

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, wwb wwbVar, ywb ywbVar, int i2, boolean z) {
        int i3 = f(i, wwbVar, false).c;
        if (m(i3, ywbVar, 0L).n == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return m(e, ywbVar, 0L).m;
        }
        return i + 1;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == c(z)) {
                        return a(z);
                    }
                } else {
                    nmb.c();
                    return 0;
                }
            } else {
                return i;
            }
        } else if (i == c(z)) {
            return -1;
        }
        return i + 1;
    }

    public final boolean equals(Object obj) {
        int c2;
        if (this != obj) {
            if (obj instanceof zwb) {
                zwb zwbVar = (zwb) obj;
                if (zwbVar.o() == o() && zwbVar.h() == h()) {
                    ywb ywbVar = new ywb();
                    wwb wwbVar = new wwb();
                    ywb ywbVar2 = new ywb();
                    wwb wwbVar2 = new wwb();
                    int i = 0;
                    while (true) {
                        if (i < o()) {
                            if (!m(i, ywbVar, 0L).equals(zwbVar.m(i, ywbVar2, 0L))) {
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 < h()) {
                                    if (!f(i2, wwbVar, true).equals(zwbVar.f(i2, wwbVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int a2 = a(true);
                                    if (a2 == zwbVar.a(true) && (c2 = c(true)) == zwbVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == zwbVar.e(a2, 0, true)) {
                                                a2 = e;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public wwb f(int i, wwb wwbVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = po6.h;
        } else {
            num = null;
            obj = null;
        }
        da daVar = da.c;
        wwbVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return wwbVar;
    }

    public wwb g(Object obj, wwb wwbVar) {
        return f(b(obj), wwbVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        ywb ywbVar = new ywb();
        wwb wwbVar = new wwb();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, ywbVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, wwbVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(ywb ywbVar, wwb wwbVar, int i, long j) {
        Pair j2 = j(ywbVar, wwbVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(ywb ywbVar, wwb wwbVar, int i, long j, long j2) {
        u1f.j(i, o());
        m(i, ywbVar, j2);
        if (j == -9223372036854775807L) {
            j = ywbVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = ywbVar.m;
        f(i2, wwbVar, false);
        while (i2 < ywbVar.n && wwbVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, wwbVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, wwbVar, true);
        long j3 = j - wwbVar.e;
        long j4 = wwbVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = wwbVar.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == a(z)) {
                        return c(z);
                    }
                } else {
                    nmb.c();
                    return 0;
                }
            } else {
                return i;
            }
        } else if (i == a(z)) {
            return -1;
        }
        return i - 1;
    }

    public Object l(int i) {
        return po6.h;
    }

    public ywb m(int i, ywb ywbVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, ywb ywbVar) {
        m(i, ywbVar, 0L);
    }

    public int o() {
        return 1;
    }

    public final boolean p() {
        if (o() == 0) {
            return true;
        }
        return false;
    }
}
