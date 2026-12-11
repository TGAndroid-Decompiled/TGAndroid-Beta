package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class yif {
    public final byte a;
    public final iz6 b;

    public yif(iz6 iz6Var, byte b) {
        this.a = b;
        this.b = iz6Var;
    }

    public final void a(wl9 wl9Var) {
        byte b = this.a;
        iz6 iz6Var = this.b;
        nqd nqdVar = (nqd) wl9Var;
        switch (b) {
            case 0:
                Status a = nqdVar.a();
                int i = a.a;
                if (i != 0) {
                    dk6 dk6Var = iz6Var.a;
                    String str = a.b;
                    Log.w(dk6Var.a, dk6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                iz6Var.l = null;
                if (!iz6Var.h.isEmpty()) {
                    vg9 vg9Var = iz6Var.i;
                    gz3 gz3Var = iz6Var.j;
                    vg9Var.removeCallbacks(gz3Var);
                    vg9Var.postDelayed(gz3Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = nqdVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    dk6 dk6Var2 = iz6Var.a;
                    String str2 = a2.b;
                    Log.w(dk6Var2.a, dk6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                iz6Var.k = null;
                if (!iz6Var.h.isEmpty()) {
                    vg9 vg9Var2 = iz6Var.i;
                    gz3 gz3Var2 = iz6Var.j;
                    vg9Var2.removeCallbacks(gz3Var2);
                    vg9Var2.postDelayed(gz3Var2, 500L);
                    return;
                }
                return;
        }
    }
}
