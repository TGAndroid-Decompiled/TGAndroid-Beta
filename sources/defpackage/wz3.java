package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.TimerTask;
public final class wz3 extends TimerTask {
    public final byte a;
    public final Object b;

    public wz3(Object obj, byte b) {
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
                bm.f3(new vy3(this, (byte) 4));
                return;
            case 1:
                if (((mm6) obj).O != null) {
                    bm.f3(new f86(this, (byte) 13));
                    return;
                }
                return;
            case 2:
                bm.f3(new i38(this, (byte) 8));
                return;
            case 3:
                try {
                    Socket socket = ((de9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                g07 g07Var = (g07) obj;
                ArrayDeque arrayDeque = g07Var.h;
                if (!arrayDeque.isEmpty() && g07Var.k == null && g07Var.b != 0) {
                    ui9 ui9Var = g07Var.c;
                    int[] e = ef1.e(arrayDeque);
                    ui9Var.getClass();
                    j7f.e("Must be called from the main thread.");
                    if (!ui9Var.w()) {
                        basePendingResult = ui9.t();
                    } else {
                        ipd ipdVar = new ipd(ui9Var, e);
                        ui9.x(ipdVar);
                        basePendingResult = ipdVar;
                    }
                    g07Var.k = basePendingResult;
                    basePendingResult.i(new alf(g07Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
