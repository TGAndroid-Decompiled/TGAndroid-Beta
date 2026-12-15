package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class xid implements Handler.Callback {
    public final nx8 a;
    public final di9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public xid(Looper looper, nx8 nx8Var) {
        this.a = nx8Var;
        this.n = new di9(looper, this);
    }

    public final void a(j65 j65Var) {
        n7f.h(j65Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(j65Var)) {
                String valueOf = String.valueOf(j65Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(j65Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            i65 i65Var = (i65) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.P() && this.b.contains(i65Var)) {
                    i65Var.onConnected(null);
                }
            }
            return true;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 34);
        sb.append("Don't know how to handle message: ");
        sb.append(i);
        Log.wtf("GmsClientEvents", sb.toString(), new Exception());
        return false;
    }
}
