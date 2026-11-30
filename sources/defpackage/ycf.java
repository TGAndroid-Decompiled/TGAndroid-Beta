package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class ycf {
    public final byte a;
    public final fv6 b;

    public ycf(fv6 fv6Var, byte b) {
        this.a = b;
        this.b = fv6Var;
    }

    public final void a(sg9 sg9Var) {
        byte b = this.a;
        fv6 fv6Var = this.b;
        lkd lkdVar = (lkd) sg9Var;
        switch (b) {
            case 0:
                Status a = lkdVar.a();
                int i = a.a;
                if (i != 0) {
                    mf6 mf6Var = fv6Var.a;
                    Log.w(mf6Var.a, mf6Var.d(a2f.d("Error fetching queue item ids, statusCode=", i, ", statusMessage=", a.b), new Object[0]));
                }
                fv6Var.l = null;
                if (!fv6Var.h.isEmpty()) {
                    jb9 jb9Var = fv6Var.i;
                    ex3 ex3Var = fv6Var.j;
                    jb9Var.removeCallbacks(ex3Var);
                    jb9Var.postDelayed(ex3Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = lkdVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    mf6 mf6Var2 = fv6Var.a;
                    Log.w(mf6Var2.a, mf6Var2.d(a2f.d("Error fetching queue items, statusCode=", i2, ", statusMessage=", a2.b), new Object[0]));
                }
                fv6Var.k = null;
                if (!fv6Var.h.isEmpty()) {
                    jb9 jb9Var2 = fv6Var.i;
                    ex3 ex3Var2 = fv6Var.j;
                    jb9Var2.removeCallbacks(ex3Var2);
                    jb9Var2.postDelayed(ex3Var2, 500L);
                    return;
                }
                return;
        }
    }
}
