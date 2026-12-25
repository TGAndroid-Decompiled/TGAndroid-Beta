package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class x34 extends TimerTask {
    public final byte a;
    public final Object b;

    public x34(Object obj, byte b) {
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
                cn.g3(new b24(this, (byte) 8));
                return;
            case 1:
                if (((ct6) obj).R != null) {
                    cn.g3(new q46(this, (byte) 21));
                    return;
                }
                return;
            case 2:
                cn.g3(new p18(this, (byte) 18));
                return;
            case 3:
                try {
                    Socket socket = ((vl9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                q57 q57Var = (q57) obj;
                ArrayDeque arrayDeque = (ArrayDeque) q57Var.h;
                if (!arrayDeque.isEmpty() && ((BasePendingResult) q57Var.k) == null && q57Var.a != 0) {
                    lq9 lq9Var = (lq9) q57Var.c;
                    int[] e = tg1.e(arrayDeque);
                    lq9Var.getClass();
                    rjf.e("Must be called from the main thread.");
                    if (!lq9Var.w()) {
                        basePendingResult = lq9.t();
                    } else {
                        z0e z0eVar = new z0e(lq9Var, e);
                        lq9.x(z0eVar);
                        basePendingResult = z0eVar;
                    }
                    q57Var.k = basePendingResult;
                    basePendingResult.i(new pwf(q57Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
