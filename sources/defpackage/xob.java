package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class xob {
    public final ga4[] a;
    public final boolean b;
    public final char c;

    public xob(ga4[] ga4VarArr, boolean z, int i) {
        this.a = ga4VarArr;
        boolean z2 = false;
        if (ga4VarArr != null && z) {
            z2 = true;
        }
        this.b = z2;
        this.c = i;
    }

    public static wob b() {
        ?? obj = new Object();
        obj.b = true;
        obj.d = (char) 0;
        return obj;
    }

    public abstract void c(s25 s25Var, TaskCompletionSource taskCompletionSource);
}
