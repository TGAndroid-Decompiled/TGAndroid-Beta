package defpackage;
public abstract class x1 {
    public boolean b(in0 in0Var) {
        return this instanceof mn0;
    }

    public boolean c() {
        return this instanceof l2c;
    }

    public abstract in0 e();

    public boolean f() {
        return this instanceof mn0;
    }

    public hp2 h(iw3 iw3Var) {
        char charAt;
        int i = iw3Var.e;
        String str = iw3Var.a;
        if (iw3Var.g < 4 && i < str.length() && str.charAt(i) == '>') {
            int i2 = iw3Var.c + iw3Var.g;
            int i3 = i2 + 1;
            String str2 = iw3Var.a;
            int i4 = i + 1;
            if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
                i3 = i2 + 2;
            }
            return new hp2(-1, i3, false);
        }
        return null;
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(h26 h26Var) {
    }
}
