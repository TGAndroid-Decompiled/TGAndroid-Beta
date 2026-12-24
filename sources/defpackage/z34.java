package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class z34 extends TimerTask {
    public final byte a;
    public final Object b;

    public z34(Object obj, byte b) {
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
                cn.g3(new j24(this, (byte) 7));
                return;
            case 1:
                if (((ft6) obj).R != null) {
                    cn.g3(new u46(this, (byte) 19));
                    return;
                }
                return;
            case 2:
                cn.g3(new x28(this, (byte) 16));
                return;
            case 3:
                try {
                    Socket socket = ((vm9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                f67 f67Var = (f67) obj;
                ArrayDeque arrayDeque = (ArrayDeque) f67Var.h;
                if (!arrayDeque.isEmpty() && ((BasePendingResult) f67Var.k) == null && f67Var.a != 0) {
                    lr9 lr9Var = (lr9) f67Var.c;
                    int[] e = vg1.e(arrayDeque);
                    lr9Var.getClass();
                    zkf.e("Must be called from the main thread.");
                    if (!lr9Var.w()) {
                        basePendingResult = lr9.t();
                    } else {
                        i2e i2eVar = new i2e(lr9Var, e);
                        lr9.x(i2eVar);
                        basePendingResult = i2eVar;
                    }
                    f67Var.k = basePendingResult;
                    basePendingResult.i(new yxf(f67Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
