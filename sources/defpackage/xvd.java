package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class xvd implements Handler.Callback {
    public final nc5 a;
    public final rq9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public xvd(Looper looper, nc5 nc5Var) {
        this.a = nc5Var;
        this.n = new rq9(looper, this);
    }

    public final void a(fc5 fc5Var) {
        zkf.h(fc5Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(fc5Var)) {
                String valueOf = String.valueOf(fc5Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(fc5Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            ec5 ec5Var = (ec5) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.a() && this.b.contains(ec5Var)) {
                    ec5Var.onConnected(null);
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
