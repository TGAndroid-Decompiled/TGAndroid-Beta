package defpackage;
public abstract class x1 {
    public boolean b(hn0 hn0Var) {
        return this instanceof ln0;
    }

    public boolean c() {
        return this instanceof f1c;
    }

    public abstract hn0 e();

    public boolean f() {
        return this instanceof ln0;
    }

    public fp2 h(gw3 gw3Var) {
        char charAt;
        int i = gw3Var.e;
        String str = gw3Var.a;
        if (gw3Var.g < 4 && i < str.length() && str.charAt(i) == '>') {
            int i2 = gw3Var.c + gw3Var.g;
            int i3 = i2 + 1;
            String str2 = gw3Var.a;
            int i4 = i + 1;
            if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
                i3 = i2 + 2;
            }
            return new fp2(-1, i3, false);
        }
        return null;
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(d26 d26Var) {
    }
}
