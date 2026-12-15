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
                if (((pm6) obj).O != null) {
                    bm.f3(new g76(this, (byte) 14));
                    return;
                }
                return;
            case 2:
                bm.f3(new j28(this, (byte) 9));
                return;
            case 3:
                try {
                    Socket socket = ((ge9) obj).a.a.g;
                    if (socket != null) {
                        socket.close();
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                j07 j07Var = (j07) obj;
                ArrayDeque arrayDeque = j07Var.h;
                if (!arrayDeque.isEmpty() && j07Var.k == null && j07Var.b != 0) {
                    xi9 xi9Var = j07Var.c;
                    int[] e = ef1.e(arrayDeque);
                    xi9Var.getClass();
                    n7f.e("Must be called from the main thread.");
                    if (!xi9Var.w()) {
                        basePendingResult = xi9.t();
                    } else {
                        mpd mpdVar = new mpd(xi9Var, e);
                        xi9.x(mpdVar);
                        basePendingResult = mpdVar;
                    }
                    j07Var.k = basePendingResult;
                    basePendingResult.i(new elf(j07Var, (byte) 1));
                    arrayDeque.clear();
                    return;
                }
                return;
        }
    }
}
