package defpackage;
public abstract class xaa {
    public final by7 a;
    public final int b;
    public final qt7 c;
    public boolean d;

    public xaa(ix4 ix4Var, by7 by7Var) {
        this.a = by7Var;
        this.c = ix4Var.m;
        this.b = kqf.b(ix4Var.t);
    }

    public static String i(ix4 ix4Var, b16 b16Var) {
        String str = ix4Var.t;
        tq2 tq2Var = ix4Var.L;
        str.getClass();
        boolean m = zt7.m(str);
        ?? u06Var = new u06(4);
        u06Var.f(str);
        if (m) {
            u06Var.c("video/hevc");
            u06Var.c("video/avc");
        }
        u06Var.g(b16Var);
        b16 c = u06Var.h().c();
        for (int i = 0; i < c.size(); i++) {
            String str2 = (String) c.get(i);
            if (b16Var.contains(str2)) {
                if (m && tq2.h(tq2Var)) {
                    if (!qa4.f(str2, tq2Var).isEmpty()) {
                        return str2;
                    }
                } else if (!qa4.e(str2).isEmpty()) {
                    return str2;
                }
            }
        }
        return null;
    }

    public abstract uh5 j(q14 q14Var, ix4 ix4Var, int i);

    public abstract bf3 k();

    public abstract ix4 l();

    public abstract boolean m();

    public boolean n() {
        return false;
    }

    public abstract void p();

    public void o() {
    }
}
