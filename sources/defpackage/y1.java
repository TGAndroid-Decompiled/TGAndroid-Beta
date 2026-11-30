package defpackage;
public abstract class y1 {
    public boolean b(hk0 hk0Var) {
        return this instanceof lk0;
    }

    public boolean c() {
        return this instanceof qkb;
    }

    public abstract hk0 e();

    public boolean f() {
        return this instanceof lk0;
    }

    public zk2 h(wp3 wp3Var) {
        char charAt;
        int i = wp3Var.e;
        String str = wp3Var.a;
        if (wp3Var.g < 4 && i < str.length() && str.charAt(i) == '>') {
            int i2 = wp3Var.c + wp3Var.g;
            int i3 = i2 + 1;
            String str2 = wp3Var.a;
            int i4 = i + 1;
            if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
                i3 = i2 + 2;
            }
            return new zk2(-1, i3, false);
        }
        return null;
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(sq5 sq5Var) {
    }
}
