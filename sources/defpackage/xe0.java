package defpackage;

import java.util.regex.Pattern;
public final class xe0 extends pt5 {
    public static final Pattern e = ep6.m;

    @Override
    public final xm6 b() {
        int i = this.d + 1;
        this.d = i;
        ep6 ep6Var = this.a;
        ep6Var.g = i;
        if (ep6Var.d() == '\n') {
            s44 s44Var = new s44((byte) 1);
            this.d++;
            return s44Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                nqb nqbVar = new nqb(str2.substring(i3, i3 + 1));
                this.d++;
                return nqbVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
