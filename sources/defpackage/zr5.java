package defpackage;

import java.util.regex.Pattern;
public abstract class zr5 {
    public on6 a;
    public hl6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        on6 on6Var = this.a;
        on6Var.g = this.d;
        String c = on6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public hl6 b() {
        String a = a(ua0.e);
        if (a != null) {
            String m = ls2.m(1, 1, a);
            ho5 ho5Var = new ho5("mailto:".concat(m), null, (byte) 1);
            ho5Var.b(new nob(m));
            return ho5Var;
        }
        String a2 = a(ua0.f);
        if (a2 == null) {
            return null;
        }
        String m2 = ls2.m(1, 1, a2);
        ho5 ho5Var2 = new ho5(m2, null, (byte) 1);
        ho5Var2.b(new nob(m2));
        return ho5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        on6 on6Var = this.a;
        on6Var.g = this.d;
        on6Var.c(on6.k);
        this.d = this.a.g;
    }

    public final nob e(String str) {
        this.a.getClass();
        return new nob(str);
    }
}
