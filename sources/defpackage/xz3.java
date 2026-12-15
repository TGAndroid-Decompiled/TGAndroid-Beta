package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class xz3 extends TimerTask {
    public final byte a;
    public final Object b;

    public xz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        BasePendingResult basePendingResult;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.f3(new wy3(this, (byte) 4));
                return;
            case 1:
                if (((nm6) obj).O != null) {
                    bm.f3(new g86(this, (byte) 13));
                    return;
                }
                return;
            case 2:
                bm.f3(new j38(this, (byte) 8));
                return;
            case 3:
                try {
                    Socket socket = ((ee9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                h07 h07Var = (h07) obj;
                ArrayDeque arrayDeque = h07Var.h;
                if (!arrayDeque.isEmpty() && h07Var.k == null && h07Var.b != 0) {
                    vi9 vi9Var = h07Var.c;
                    int[] e = ef1.e(arrayDeque);
                    vi9Var.getClass();
                    l7f.e("Must be called from the main thread.");
                    if (!vi9Var.w()) {
                        basePendingResult = vi9.t();
                    } else {
                        kpd kpdVar = new kpd(vi9Var, e);
                        vi9.x(kpdVar);
                        basePendingResult = kpdVar;
                    }
                    h07Var.k = basePendingResult;
                    basePendingResult.i(new clf(h07Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
