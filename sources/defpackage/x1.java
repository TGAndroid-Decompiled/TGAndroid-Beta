package defpackage;
public abstract class x1 {
    public boolean b(en0 en0Var) {
        return this instanceof in0;
    }

    public boolean c() {
        return this instanceof qld;
    }

    public abstract en0 e();

    public boolean f() {
        return this instanceof in0;
    }

    public zo2 h(cw3 cw3Var) {
        char charAt;
        int i = cw3Var.e;
        String str = cw3Var.a;
        if (cw3Var.g < 4 && i < str.length() && str.charAt(i) == '>') {
            int i2 = cw3Var.c + cw3Var.g;
            int i3 = i2 + 1;
            String str2 = cw3Var.a;
            int i4 = i + 1;
            if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
                i3 = i2 + 2;
            }
            return new zo2(-1, i3, false);
        }
        return null;
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(z16 z16Var) {
    }
}
