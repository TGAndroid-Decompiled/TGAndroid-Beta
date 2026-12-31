package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
public final class ygg implements Handler.Callback {
    public final m59 a;
    public final od9 n;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public volatile boolean e = false;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean h = false;
    public final Object r = new Object();

    public ygg(Looper looper, m59 m59Var) {
        this.a = m59Var;
        this.n = new od9(looper, this);
    }

    public final void a(d55 d55Var) {
        z6i.h(d55Var);
        synchronized (this.r) {
            ArrayList arrayList = this.d;
            if (arrayList.contains(d55Var)) {
                String valueOf = String.valueOf(d55Var);
                StringBuilder sb = new StringBuilder(valueOf.length() + 67);
                sb.append("registerConnectionFailedListener(): listener ");
                sb.append(valueOf);
                sb.append(" is already registered");
                Log.w("GmsClientEvents", sb.toString());
            } else {
                arrayList.add(d55Var);
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            c55 c55Var = (c55) message.obj;
            synchronized (this.r) {
                if (this.e && this.a.K() && this.b.contains(c55Var)) {
                    c55Var.onConnected(null);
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
