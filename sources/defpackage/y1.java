package defpackage;
public abstract class y1 {
    public boolean b(hl0 hl0Var) {
        return this instanceof ll0;
    }

    public boolean c() {
        return this instanceof blb;
    }

    public abstract hl0 e();

    public boolean f() {
        return this instanceof ll0;
    }

    public xl2 h(tq3 tq3Var) {
        char charAt;
        int i = tq3Var.e;
        String str = tq3Var.a;
        if (tq3Var.g < 4 && i < str.length() && str.charAt(i) == '>') {
            int i2 = tq3Var.c + tq3Var.g;
            int i3 = i2 + 1;
            String str2 = tq3Var.a;
            int i4 = i + 1;
            if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
                i3 = i2 + 2;
            }
            return new xl2(-1, i3, false);
        }
        return null;
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(or5 or5Var) {
    }
}
