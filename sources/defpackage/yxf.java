package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayDeque;
public final class yxf {
    public final byte a;
    public final f67 b;

    public yxf(f67 f67Var, byte b) {
        this.a = b;
        this.b = f67Var;
    }

    public final void a(vv9 vv9Var) {
        byte b = this.a;
        f67 f67Var = this.b;
        o5e o5eVar = (o5e) vv9Var;
        switch (b) {
            case 0:
                Status a = o5eVar.a();
                int i = a.a;
                if (i != 0) {
                    sr6 sr6Var = (sr6) f67Var.b;
                    String str = a.b;
                    Log.w(sr6Var.a, sr6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                f67Var.l = null;
                if (!((ArrayDeque) f67Var.h).isEmpty()) {
                    rq9 rq9Var = (rq9) f67Var.i;
                    z34 z34Var = (z34) f67Var.j;
                    rq9Var.removeCallbacks(z34Var);
                    rq9Var.postDelayed(z34Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = o5eVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    sr6 sr6Var2 = (sr6) f67Var.b;
                    String str2 = a2.b;
                    Log.w(sr6Var2.a, sr6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                f67Var.k = null;
                if (!((ArrayDeque) f67Var.h).isEmpty()) {
                    rq9 rq9Var2 = (rq9) f67Var.i;
                    z34 z34Var2 = (z34) f67Var.j;
                    rq9Var2.removeCallbacks(z34Var2);
                    rq9Var2.postDelayed(z34Var2, 500L);
                    return;
                }
                return;
        }
    }
}
