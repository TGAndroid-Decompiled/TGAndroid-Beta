package defpackage;
public abstract class y1 {
    public boolean b(fl0 fl0Var) {
        return this instanceof jl0;
    }

    public boolean c() {
        return this instanceof kpb;
    }

    public abstract fl0 e();

    public boolean f() {
        return this instanceof jl0;
    }

    public hm2 h(pr3 pr3Var) {
        char charAt;
        int i = pr3Var.e;
        String str = pr3Var.a;
        if (pr3Var.g < 4 && i < str.length() && str.charAt(i) == '>') {
            int i2 = pr3Var.c + pr3Var.g;
            int i3 = i2 + 1;
            String str2 = pr3Var.a;
            int i4 = i + 1;
            if (i4 < str2.length() && ((charAt = str2.charAt(i4)) == '\t' || charAt == ' ')) {
                i3 = i2 + 2;
            }
            return new hm2(-1, i3, false);
        }
        return null;
    }

    public void d() {
    }

    public void a(CharSequence charSequence) {
    }

    public void g(vt5 vt5Var) {
    }
}
