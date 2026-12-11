package defpackage;
public final class wl7 {
    public final fm7 a;
    public final int b;
    public final int c;
    public final int d;
    public final wo3 e;

    public wl7(wo3 wo3Var, fm7 fm7Var, int i, int i2, int i3) {
        this.e = wo3Var;
        this.a = fm7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        fm7 fm7Var = this.a;
        fm7 fm7Var2 = fm7.BYTE;
        int i = this.d;
        if (fm7Var == fm7Var2) {
            hl4 hl4Var = (hl4) this.e.c;
            int i2 = this.b;
            return ((String) hl4Var.b).substring(i2, i + i2).getBytes(((hv3) hl4Var.c).a[this.c].charset()).length;
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        fm7 fm7Var = this.a;
        sb.append(fm7Var);
        sb.append('(');
        hl4 hl4Var = (hl4) this.e.c;
        if (fm7Var == fm7.ECI) {
            sb.append(((hv3) hl4Var.c).a[this.c].charset().displayName());
        } else {
            int i = this.d;
            int i2 = this.b;
            String substring = ((String) hl4Var.b).substring(i2, i + i2);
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
