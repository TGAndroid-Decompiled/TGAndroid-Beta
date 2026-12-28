package defpackage;
public final class x16 extends x1 {
    public final w16 a = new wp6();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public x16(int i) {
        this.c = i;
    }

    @Override
    public final void a(CharSequence charSequence) {
        StringBuilder sb = this.b;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override
    public final void d() {
        this.a.g = this.b.toString();
    }

    @Override
    public final im0 e() {
        return this.a;
    }

    @Override
    public final km2 h(bt3 bt3Var) {
        int i;
        int i2 = bt3Var.e;
        String str = bt3Var.a;
        int length = str.length();
        if (bt3Var.g < 4) {
            int i3 = i2;
            while (true) {
                if (i3 < length) {
                    if ('$' != str.charAt(i3)) {
                        i = i3 - i2;
                        break;
                    }
                    i3++;
                } else {
                    i = length - i2;
                    break;
                }
            }
            int i4 = this.c;
            if (i == i4 && juh.b(' ', str, i2 + i4, length) == length) {
                return new km2(-1, -1, true);
            }
        }
        return km2.a(bt3Var.b);
    }
}
