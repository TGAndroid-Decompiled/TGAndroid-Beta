package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class yee {
    public final sc4[] a;
    public final boolean b;
    public final char c;

    public yee(sc4[] sc4VarArr, boolean z, int i) {
        this.a = sc4VarArr;
        boolean z2 = false;
        if (sc4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static xee b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(p75 p75Var, TaskCompletionSource taskCompletionSource);
}
