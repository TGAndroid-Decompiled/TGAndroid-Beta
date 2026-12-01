package defpackage;

import java.io.File;
public final class w7c implements kr7 {
    public final String a;
    public final or7 b;
    public final z77 c;

    public w7c(String str, or7 or7Var, z77 z77Var, sc2 sc2Var) {
        this.a = str;
        this.b = or7Var;
        this.c = z77Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (!this.a.equals(objArr[0])) {
            return;
        }
        or7 or7Var = this.b;
        int i3 = or7.Y1;
        or7Var.n(this, i3);
        or7Var.n(this, or7.Z1);
        z77 z77Var = this.c;
        if (i == i3 && objArr.length > 1) {
            Object obj = objArr[1];
            if (obj instanceof File) {
                z7c.D(z77Var, ((File) obj).getAbsolutePath());
                return;
            }
        }
        z7c.r(z77Var);
    }
}
