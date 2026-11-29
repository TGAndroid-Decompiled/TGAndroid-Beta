package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class ymb {
    public final da4[] a;
    public final boolean b;
    public final char c;

    public ymb(da4[] da4VarArr, boolean z, int i) {
        this.a = da4VarArr;
        boolean z2 = false;
        if (da4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static xmb b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(w15 w15Var, TaskCompletionSource taskCompletionSource);
}
