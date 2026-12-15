package defpackage;

import java.io.File;
public final class xcc implements nv7 {
    public final String a;
    public final rv7 b;
    public final ab7 c;

    public xcc(String str, rv7 rv7Var, ab7 ab7Var, sd2 sd2Var) {
        this.a = str;
        this.b = rv7Var;
        this.c = ab7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        rv7 rv7Var = this.b;
        int i3 = rv7.a2;
        rv7Var.n(this, i3);
        rv7Var.n(this, rv7.b2);
        ab7 ab7Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                adc.D(ab7Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        adc.r(ab7Var);
    }
}
