package defpackage;
public final class wm7 {
    public final fn7 a;
    public final int b;
    public final int c;
    public final int d;
    public final lp3 e;

    public wm7(lp3 lp3Var, fn7 fn7Var, int i, int i2, int i3) {
        this.e = lp3Var;
        this.a = fn7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        fn7 fn7Var = this.a;
        fn7 fn7Var2 = fn7.BYTE;
        int i = this.d;
        if (fn7Var == fn7Var2) {
            vl4 vl4Var = (vl4) this.e.d;
            int i2 = this.b;
            return ((String) vl4Var.b).substring(i2, i + i2).getBytes(((xv3) vl4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        fn7 fn7Var = this.a;
        sb.append(fn7Var);
        sb.append('(');
        vl4 vl4Var = (vl4) this.e.d;
        if (fn7Var == fn7.ECI) {
            sb.append(((xv3) vl4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) vl4Var.b).substring(i2, i + i2);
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
