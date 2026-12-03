package defpackage;

import java.util.regex.Pattern;
public final class ye0 extends rt5 {
    public static final Pattern e = gp6.m;

    @Override
    public final zm6 b() {
        int i = this.d + 1;
        this.d = i;
        gp6 gp6Var = this.a;
        gp6Var.g = i;
        if (gp6Var.d() == '\n') {
            t44 t44Var = new t44((byte) 1);
            this.d++;
            return t44Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                oqb oqbVar = new oqb(str2.substring(i3, i3 + 1));
                this.d++;
                return oqbVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
