package defpackage;
public abstract class x1 {
    public boolean b(cm0 cm0Var) {
        return this instanceof gm0;
    }

    public boolean c() {
        return this instanceof hpe;
    }

    public abstract cm0 e();

    public boolean f() {
        return this instanceof gm0;
    }

    public yk2 h(mr3 mr3Var) {
        char charAt;
        int i = mr3Var.e;
        String str = mr3Var.a;
        if (mr3Var.g < 4 && i < str.length() && str.charAt(i) == '>') {
            int i2 = mr3Var.c + mr3Var.g;
            int i3 = i2 + 1;
            String str2 = mr3Var.a;
            int i4 = i + 1;
            if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
                i3 = i2 + 2;
            }
            return new yk2(-1, i3, false);
        }
        return null;
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(bt5 bt5Var) {
    }
}
