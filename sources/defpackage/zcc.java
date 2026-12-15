package defpackage;

import java.io.File;
public final class zcc implements ov7 {
    public final String a;
    public final sv7 b;
    public final bb7 c;

    public zcc(String str, sv7 sv7Var, bb7 bb7Var, sd2 sd2Var) {
        this.a = str;
        this.b = sv7Var;
        this.c = bb7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        sv7 sv7Var = this.b;
        int i3 = sv7.a2;
        sv7Var.n(this, i3);
        sv7Var.n(this, sv7.b2);
        bb7 bb7Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                cdc.D(bb7Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        cdc.r(bb7Var);
    }
}
