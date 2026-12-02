package defpackage;

import android.util.Pair;
public abstract class xxb {
    public static final txb a = new Object();
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = hic.a;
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
        if (obj == jp6.h) {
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

    public final int d(int i, uxb uxbVar, wxb wxbVar, int i2, boolean z) {
        int i3 = f(i, uxbVar, false).c;
        if (m(i3, wxbVar, 0L).n == i) {
            int e = e(i3, i2, z);
            if (e == -1) {
                return -1;
            }
            return m(e, wxbVar, 0L).m;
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
                    knb.c();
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
            if (obj instanceof xxb) {
                xxb xxbVar = (xxb) obj;
                if (xxbVar.o() == o() && xxbVar.h() == h()) {
                    wxb wxbVar = new wxb();
                    uxb uxbVar = new uxb();
                    wxb wxbVar2 = new wxb();
                    uxb uxbVar2 = new uxb();
                    int i = 0;
                    while (true) {
                        if (i < o()) {
                            if (!m(i, wxbVar, 0L).equals(xxbVar.m(i, wxbVar2, 0L))) {
                                break;
                            }
                            i++;
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 < h()) {
                                    if (!f(i2, uxbVar, true).equals(xxbVar.f(i2, uxbVar2, true))) {
                                        break;
                                    }
                                    i2++;
                                } else {
                                    int a2 = a(true);
                                    if (a2 == xxbVar.a(true) && (c2 = c(true)) == xxbVar.c(true)) {
                                        while (a2 != c2) {
                                            int e = e(a2, 0, true);
                                            if (e == xxbVar.e(a2, 0, true)) {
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

    public uxb f(int i, uxb uxbVar, boolean z) {
        Integer num;
        Object obj;
        if (z) {
            num = 0;
            obj = jp6.h;
        } else {
            num = null;
            obj = null;
        }
        ea eaVar = ea.c;
        uxbVar.h(num, obj, 0, -9223372036854775807L, 0L, true);
        return uxbVar;
    }

    public uxb g(Object obj, uxb uxbVar) {
        return f(b(obj), uxbVar, true);
    }

    public int h() {
        return 1;
    }

    public final int hashCode() {
        int i;
        wxb wxbVar = new wxb();
        uxb uxbVar = new uxb();
        int o = o() + 217;
        int i2 = 0;
        while (true) {
            i = o * 31;
            if (i2 >= o()) {
                break;
            }
            o = i + m(i2, wxbVar, 0L).hashCode();
            i2++;
        }
        int h = h() + i;
        for (int i3 = 0; i3 < h(); i3++) {
            h = (h * 31) + f(i3, uxbVar, true).hashCode();
        }
        int a2 = a(true);
        while (a2 != -1) {
            h = (h * 31) + a2;
            a2 = e(a2, 0, true);
        }
        return h;
    }

    public final Pair i(wxb wxbVar, uxb uxbVar, int i, long j) {
        Pair j2 = j(wxbVar, uxbVar, i, j, 0L);
        j2.getClass();
        return j2;
    }

    public final Pair j(wxb wxbVar, uxb uxbVar, int i, long j, long j2) {
        w2f.j(i, o());
        m(i, wxbVar, j2);
        if (j == -9223372036854775807L) {
            j = wxbVar.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = wxbVar.m;
        f(i2, uxbVar, false);
        while (i2 < wxbVar.n && uxbVar.e != j) {
            int i3 = i2 + 1;
            if (f(i3, uxbVar, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, uxbVar, true);
        long j3 = j - uxbVar.e;
        long j4 = uxbVar.d;
        if (j4 != -9223372036854775807L) {
            j3 = Math.min(j3, j4 - 1);
        }
        long max = Math.max(0L, j3);
        Object obj = uxbVar.b;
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
                    knb.c();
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
        return jp6.h;
    }

    public wxb m(int i, wxb wxbVar, long j) {
        throw new IndexOutOfBoundsException();
    }

    public final void n(int i, wxb wxbVar) {
        m(i, wxbVar, 0L);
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
