package defpackage;

import android.util.Pair;
public abstract class zye {
    public static final vye a = new Object();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = pjf.a;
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
        if (obj == qp6.h) {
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

    public final int d(int i, wye wyeVar, yye yyeVar, int i2, boolean z) {
        int i3 = f(i, wyeVar, false).c;
        if (m(i3, yyeVar, 0L).n == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return m(e, yyeVar, 0L).m;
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
                    une.a();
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
            if (obj instanceof zye) {
                zye zyeVar = (zye) obj;
                if (zyeVar.o() == o() && zyeVar.h() == h()) {
                    yye yyeVar = new yye();
                    wye wyeVar = new wye();
                    yye yyeVar2 = new yye();
                    wye wyeVar2 = new wye();
                    int i = 0;
                    while (true) {
                        if (i < o()) {
                            if (!m(i, yyeVar, 0L).equals(zyeVar.m(i, yyeVar2, 0L))) {
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 < h()) {
                                    if (!f(i2, wyeVar, true).equals(zyeVar.f(i2, wyeVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int a2 = a(true);
                                    if (a2 == zyeVar.a(true) && (c2 = c(true)) == zyeVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == zyeVar.e(a2, 0, true)) {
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

    public wye f(int i, wye wyeVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = qp6.h;
        } else {
            num = null;
            obj = null;
        }
        ha haVar = ha.c;
        wyeVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return wyeVar;
    }

    public wye g(Object obj, wye wyeVar) {
        return f(b(obj), wyeVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        yye yyeVar = new yye();
        wye wyeVar = new wye();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, yyeVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, wyeVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(yye yyeVar, wye wyeVar, int i, long j) {
        Pair j2 = j(yyeVar, wyeVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(yye yyeVar, wye wyeVar, int i, long j, long j2) {
        a7i.j(i, o());
        m(i, yyeVar, j2);
        if (j == -9223372036854775807L) {
            j = yyeVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = yyeVar.m;
        f(i2, wyeVar, false);
        while (i2 < yyeVar.n && wyeVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, wyeVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, wyeVar, true);
        long j3 = j - wyeVar.e;
        long j4 = wyeVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = wyeVar.b;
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
                    une.a();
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
        return qp6.h;
    }

    public yye m(int i, yye yyeVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, yye yyeVar) {
        m(i, yyeVar, 0L);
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
