package defpackage;
public final class xm7 {
    public final gn7 a;
    public final int b;
    public final int c;
    public final int d;
    public final lp3 e;

    public xm7(lp3 lp3Var, gn7 gn7Var, int i, int i2, int i3) {
        this.e = lp3Var;
        this.a = gn7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        gn7 gn7Var = this.a;
        gn7 gn7Var2 = gn7.BYTE;
        int i = this.d;
        if (gn7Var == gn7Var2) {
            wl4 wl4Var = (wl4) this.e.d;
            int i2 = this.b;
            return ((String) wl4Var.b).substring(i2, i + i2).getBytes(((yv3) wl4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        gn7 gn7Var = this.a;
        sb.append(gn7Var);
        sb.append('(');
        wl4 wl4Var = (wl4) this.e.d;
        if (gn7Var == gn7.ECI) {
            sb.append(((yv3) wl4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) wl4Var.b).substring(i2, i + i2);
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = 0; i3 < substring.length(); i3++) {
                if (substring.charAt(i3) >= ' ' && substring.charAt(i3) <= '~') {
                    sb2.append(substring.charAt(i3));
                } else {
                    sb2.append('.');
                }
            }
            sb.append(sb2.toString());
        }
        sb.append(')');
        return sb.toString();
    }
}
