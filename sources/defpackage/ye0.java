package defpackage;

import java.util.regex.Pattern;
public final class ye0 extends yt5 {
    public static final Pattern e = qp6.m;

    @Override
    public final jn6 b() {
        int i = this.d + 1;
        this.d = i;
        qp6 qp6Var = this.a;
        qp6Var.g = i;
        if (qp6Var.d() == '\n') {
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
                bsb bsbVar = new bsb(str2.substring(i3, i3 + 1));
                this.d++;
                return bsbVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
