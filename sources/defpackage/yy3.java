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
                if (((uj6) obj).O != null) {
                    ol.d3(new qc6(this, (byte) 10));
                    return;
                }
                return;
            case 2:
                ol.d3(new of7(this, (byte) 29));
                return;
            case 3:
                try {
                    Socket socket = ((la9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                yx6 yx6Var = (yx6) obj;
                ArrayDeque arrayDeque = yx6Var.h;
                if (!arrayDeque.isEmpty() && yx6Var.k == null && yx6Var.b != 0) {
                    ff9 ff9Var = yx6Var.c;
                    int[] e = qe1.e(arrayDeque);
                    ff9Var.getClass();
                    v2f.e("Must be called from the main thread.");
                    if (!ff9Var.w()) {
                        basePendingResult = ff9.t();
                    } else {
                        ald aldVar = new ald(ff9Var, e);
                        ff9.x(aldVar);
                        basePendingResult = aldVar;
                    }
                    yx6Var.k = basePendingResult;
                    basePendingResult.i(new tgf(yx6Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
