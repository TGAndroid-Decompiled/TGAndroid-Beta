package defpackage;
public final class yd4 extends y1 {
    public final xd4 a;
    public String b;
    public final StringBuilder c;

    public yd4(char c, int i, int i2) {
        ?? uo6Var = new uo6();
        this.a = uo6Var;
        this.c = new StringBuilder();
        uo6Var.g = c;
        uo6Var.h = i;
        uo6Var.i = i2;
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
        String a = d74.a(this.b.trim());
        xd4 xd4Var = this.a;
        xd4Var.j = a;
        xd4Var.k = this.c.toString();
    }

    @Override
    public final rl0 e() {
        return this.a;
    }

    @Override
    public final qm2 h(vr3 vr3Var) {
        int i = vr3Var.e;
        int i2 = vr3Var.b;
        String str = vr3Var.a;
        int i3 = vr3Var.g;
        xd4 xd4Var = this.a;
        if (i3 < 4) {
            char c = xd4Var.g;
            int i4 = xd4Var.h;
            int b = n4f.b(c, str, i, str.length()) - i;
            if (b >= i4 && n4f.c(i + b, str.length(), str) == str.length()) {
                return new qm2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = xd4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return qm2.a(i2);
    }
}
