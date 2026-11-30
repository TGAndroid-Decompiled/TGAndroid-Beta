package defpackage;
public final class vv5 extends y1 {
    public final uv5 a = new dk6();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public vv5(int i) {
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
    public final hk0 e() {
        return this.a;
    }

    @Override
    public final zk2 h(wp3 wp3Var) {
        int i;
        int i2 = wp3Var.e;
        String str = wp3Var.a;
        int length = str.length();
        if (wp3Var.g < 4) {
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
            if (i == i4 && eye.b(' ', str, i2 + i4, length) == length) {
                return new zk2(-1, -1, true);
            }
        }
        return zk2.a(wp3Var.b);
    }
}
