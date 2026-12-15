package defpackage;
public abstract class y1 {
    public boolean b(rl0 rl0Var) {
        return this instanceof vl0;
    }

    public boolean c() {
        return this instanceof csb;
    }

    public abstract rl0 e();

    public boolean f() {
        return this instanceof vl0;
    }

    public cn2 h(ls3 ls3Var) {
        char charAt;
        int i = ls3Var.e;
        String str = ls3Var.a;
        if (ls3Var.g < 4 && i < str.length() && str.charAt(i) == '>') {
            int i2 = ls3Var.c + ls3Var.g;
            int i3 = i2 + 1;
            String str2 = ls3Var.a;
            int i4 = i + 1;
            if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
                i3 = i2 + 2;
            }
            return new cn2(-1, i3, false);
        }
        return null;
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(cw5 cw5Var) {
    }
}
