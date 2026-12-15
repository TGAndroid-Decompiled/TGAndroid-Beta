package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class ytb {
    public final xb4[] a;
    public final boolean b;
    public final char c;

    public ytb(xb4[] xb4VarArr, boolean z, int i) {
        this.a = xb4VarArr;
        boolean z2 = false;
        if (xb4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static xtb b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(y55 y55Var, TaskCompletionSource taskCompletionSource);
}
