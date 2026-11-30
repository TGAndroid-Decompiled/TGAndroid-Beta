package defpackage;
public abstract class y1 {
    public boolean b(hk0 hk0Var) {
        return this instanceof lk0;
    }

    public boolean c() {
        return this instanceof ylb;
    }

    public abstract hk0 e();

    public boolean f() {
        return this instanceof lk0;
    }

    public al2 h(zp3 zp3Var) {
        char charAt;
        int i = zp3Var.e;
        String str = zp3Var.a;
        if (zp3Var.g < 4 && i < str.length() && str.charAt(i) == '>') {
            int i2 = zp3Var.c + zp3Var.g;
            int i3 = i2 + 1;
            String str2 = zp3Var.a;
            int i4 = i + 1;
            if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
                i3 = i2 + 2;
            }
            return new al2(-1, i3, false);
        }
        return null;
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(wr5 wr5Var) {
    }
}
