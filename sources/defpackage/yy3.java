package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class yy3 extends TimerTask {
    public final byte a;
    public final Object b;

    public yy3(Object obj, byte b) {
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
                ol.d3(new xx3(this, (byte) 4));
                return;
            case 1:
                if (((tj6) obj).O != null) {
                    ol.d3(new pc6(this, (byte) 10));
                    return;
                }
                return;
            case 2:
                ol.d3(new nf7(this, (byte) 29));
                return;
            case 3:
                try {
                    Socket socket = ((ka9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                xx6 xx6Var = (xx6) obj;
                ArrayDeque arrayDeque = xx6Var.h;
                if (!arrayDeque.isEmpty() && xx6Var.k == null && xx6Var.b != 0) {
                    ef9 ef9Var = xx6Var.c;
                    int[] e = qe1.e(arrayDeque);
                    ef9Var.getClass();
                    u2f.e("Must be called from the main thread.");
                    if (!ef9Var.w()) {
                        basePendingResult = ef9.t();
                    } else {
                        zkd zkdVar = new zkd(ef9Var, e);
                        ef9.x(zkdVar);
                        basePendingResult = zkdVar;
                    }
                    xx6Var.k = basePendingResult;
                    basePendingResult.i(new sgf(xx6Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
