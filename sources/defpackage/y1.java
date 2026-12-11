package defpackage;
public abstract class y1 {
    public boolean b(rl0 rl0Var) {
        return this instanceof vl0;
    }

    public boolean c() {
        return this instanceof kqb;
    }

    public abstract rl0 e();

    public boolean f() {
        return this instanceof vl0;
    }

    public qm2 h(vr3 vr3Var) {
        char charAt;
        int i = vr3Var.e;
        String str = vr3Var.a;
        if (vr3Var.g < 4 && i < str.length() && str.charAt(i) == '>') {
            int i2 = vr3Var.c + vr3Var.g;
            int i3 = i2 + 1;
            String str2 = vr3Var.a;
            int i4 = i + 1;
            if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
                i3 = i2 + 2;
            }
            return new qm2(-1, i3, false);
        }
        return null;
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(fv5 fv5Var) {
    }
}
