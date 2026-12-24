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
                bm.g3(new nz3(this, (byte) 2));
                return;
            case 1:
                if (((cn6) obj).O != null) {
                    bm.g3(new v86(this, (byte) 13));
                    return;
                }
                return;
            case 2:
                bm.g3(new a58(this, (byte) 8));
                return;
            case 3:
                try {
                    Socket socket = ((bg9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                l17 l17Var = (l17) obj;
                ArrayDeque arrayDeque = l17Var.h;
                if (!arrayDeque.isEmpty() && l17Var.k == null && l17Var.b != 0) {
                    sk9 sk9Var = l17Var.c;
                    int[] e = af1.e(arrayDeque);
                    sk9Var.getClass();
                    saf.e("Must be called from the main thread.");
                    if (!sk9Var.w()) {
                        basePendingResult = sk9.t();
                    } else {
                        usd usdVar = new usd(sk9Var, e);
                        sk9.x(usdVar);
                        basePendingResult = usdVar;
                    }
                    l17Var.k = basePendingResult;
                    basePendingResult.i(new nof(l17Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
