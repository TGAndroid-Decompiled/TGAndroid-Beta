package defpackage;

import java.io.File;
public final class x0f implements ax7 {
    public final String a;
    public final ex7 b;
    public final dc7 c;

    public x0f(String str, ex7 ex7Var, dc7 dc7Var, id2 id2Var) {
        this.a = str;
        this.b = ex7Var;
        this.c = dc7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        ex7 ex7Var = this.b;
        int i3 = ex7.a2;
        ex7Var.n(this, i3);
        ex7Var.n(this, ex7.b2);
        dc7 dc7Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                a1f.D(dc7Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        a1f.r(dc7Var);
    }
}
