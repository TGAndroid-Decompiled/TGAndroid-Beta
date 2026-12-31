package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class xqe {
    public final sa4[] a;
    public final boolean b;
    public final char c;

    public xqe(sa4[] sa4VarArr, boolean z, int i) {
        this.a = sa4VarArr;
        boolean z2 = false;
        if (sa4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static wqe b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(w45 w45Var, TaskCompletionSource taskCompletionSource);
}
