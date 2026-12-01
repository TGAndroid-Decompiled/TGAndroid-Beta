package defpackage;

import java.util.regex.Pattern;
public abstract class ws5 {
    public mo6 a;
    public fm6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        mo6 mo6Var = this.a;
        mo6Var.g = this.d;
        String c = mo6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public fm6 b() {
        String a = a(eb0.e);
        if (a != null) {
            String m = et2.m(1, 1, a);
            ep5 ep5Var = new ep5("mailto:".concat(m), null, (byte) 1);
            ep5Var.b(new tpb(m));
            return ep5Var;
        }
        String a2 = a(eb0.f);
        if (a2 == null) {
            return null;
        }
        String m2 = et2.m(1, 1, a2);
        ep5 ep5Var2 = new ep5(m2, null, (byte) 1);
        ep5Var2.b(new tpb(m2));
        return ep5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        mo6 mo6Var = this.a;
        mo6Var.g = this.d;
        mo6Var.c(mo6.k);
        this.d = this.a.g;
    }

    public final tpb e(String str) {
        this.a.getClass();
        return new tpb(str);
    }
}
