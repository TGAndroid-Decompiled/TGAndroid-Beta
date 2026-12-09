package defpackage;
public final class zd4 extends y1 {
    public final yd4 a;
    public String b;
    public final StringBuilder c;

    public zd4(char c, int i, int i2) {
        ?? vo6Var = new vo6();
        this.a = vo6Var;
        this.c = new StringBuilder();
        vo6Var.g = c;
        vo6Var.h = i;
        vo6Var.i = i2;
    }

    @Override
    public final void a(CharSequence charSequence) {
        if (this.b == null) {
            this.b = charSequence.toString();
            return;
        }
        StringBuilder sb = this.c;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override
    public final void d() {
        String a = e74.a(this.b.trim());
        yd4 yd4Var = this.a;
        yd4Var.j = a;
        yd4Var.k = this.c.toString();
    }

    @Override
    public final ql0 e() {
        return this.a;
    }

    @Override
    public final qm2 h(xr3 xr3Var) {
        int i = xr3Var.e;
        int i2 = xr3Var.b;
        String str = xr3Var.a;
        int i3 = xr3Var.g;
        yd4 yd4Var = this.a;
        if (i3 < 4) {
            char c = yd4Var.g;
            int i4 = yd4Var.h;
            int b = w4f.b(c, str, i, str.length()) - i;
            if (b >= i4 && w4f.c(i + b, str.length(), str) == str.length()) {
                return new qm2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = yd4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return qm2.a(i2);
    }
}
