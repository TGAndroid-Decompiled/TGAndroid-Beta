package defpackage;
public final class zi4 extends x1 {
    public final yi4 a;
    public String b;
    public final StringBuilder c;

    public zi4(char c, int i, int i2) {
        ?? ew6Var = new ew6();
        this.a = ew6Var;
        this.c = new StringBuilder();
        ew6Var.g = c;
        ew6Var.h = i;
        ew6Var.i = i2;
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
        String a = qb4.a(this.b.trim());
        yi4 yi4Var = this.a;
        yi4Var.j = a;
        yi4Var.k = this.c.toString();
    }

    @Override
    public final en0 e() {
        return this.a;
    }

    @Override
    public final zo2 h(cw3 cw3Var) {
        int i = cw3Var.e;
        int i2 = cw3Var.b;
        String str = cw3Var.a;
        int i3 = cw3Var.g;
        yi4 yi4Var = this.a;
        if (i3 < 4) {
            char c = yi4Var.g;
            int i4 = yi4Var.h;
            int b = j3h.b(c, str, i, str.length()) - i;
            if (b >= i4 && j3h.c(i + b, str.length(), str) == str.length()) {
                return new zo2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = yi4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return zo2.a(i2);
    }
}
