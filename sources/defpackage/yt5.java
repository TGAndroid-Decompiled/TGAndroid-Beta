package defpackage;

import java.util.regex.Pattern;
public abstract class yt5 {
    public qp6 a;
    public jn6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        qp6 qp6Var = this.a;
        qp6Var.g = this.d;
        String c = qp6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public jn6 b() {
        String a = a(sb0.e);
        if (a != null) {
            String m = zt2.m(1, 1, a);
            gq5 gq5Var = new gq5("mailto:".concat(m), null, (byte) 1);
            gq5Var.b(new bsb(m));
            return gq5Var;
        }
        String a2 = a(sb0.f);
        if (a2 == null) {
            return null;
        }
        String m2 = zt2.m(1, 1, a2);
        gq5 gq5Var2 = new gq5(m2, null, (byte) 1);
        gq5Var2.b(new bsb(m2));
        return gq5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        qp6 qp6Var = this.a;
        qp6Var.g = this.d;
        qp6Var.c(qp6.k);
        this.d = this.a.g;
    }

    public final bsb e(String str) {
        this.a.getClass();
        return new bsb(str);
    }
}
