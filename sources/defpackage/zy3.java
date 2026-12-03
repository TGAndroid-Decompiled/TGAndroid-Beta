package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class zy3 extends TimerTask {
    public final byte a;
    public final Object b;

    public zy3(Object obj, byte b) {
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
                pl.e3(new yx3(this, (byte) 4));
                return;
            case 1:
                if (((vj6) obj).O != null) {
                    pl.e3(new rc6(this, (byte) 10));
                    return;
                }
                return;
            case 2:
                pl.e3(new pf7(this, (byte) 29));
                return;
            case 3:
                try {
                    Socket socket = ((ma9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                zx6 zx6Var = (zx6) obj;
                ArrayDeque arrayDeque = zx6Var.h;
                if (!arrayDeque.isEmpty() && zx6Var.k == null && zx6Var.b != 0) {
                    ff9 ff9Var = zx6Var.c;
                    int[] e = re1.e(arrayDeque);
                    ff9Var.getClass();
                    u2f.e("Must be called from the main thread.");
                    if (!ff9Var.w()) {
                        basePendingResult = ff9.t();
                    } else {
                        zkd zkdVar = new zkd(ff9Var, e);
                        ff9.x(zkdVar);
                        basePendingResult = zkdVar;
                    }
                    zx6Var.k = basePendingResult;
                    basePendingResult.i(new sgf(zx6Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
