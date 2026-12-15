package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
public final class zed {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final igd b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final qgd i;
    public xha m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final mgd k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            zed zedVar = zed.this;
            int i = 0;
            zedVar.b.b("reportBinderDeath", new Object[0]);
            if (zedVar.j.get() == null) {
                zedVar.b.b("%s : Binder has died.", zedVar.c);
                ArrayList arrayList = zedVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((kgd) obj).a(new RemoteException(String.valueOf(zedVar.c).concat(" : Binder has died.")));
                }
                zedVar.d.clear();
                synchronized (zedVar.f) {
                    zedVar.e();
                }
                return;
            }
            pfc.e();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public zed(Context context, igd igdVar, String str, Intent intent, qgd qgdVar) {
        this.a = context;
        this.b = igdVar;
        this.c = str;
        this.h = intent;
        this.i = qgdVar;
    }

    public static void b(zed zedVar, kgd kgdVar) {
        IInterface iInterface = zedVar.n;
        igd igdVar = zedVar.b;
        ArrayList arrayList = zedVar.d;
        int i = 0;
        if (iInterface == null && !zedVar.g) {
            igdVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(kgdVar);
            xha xhaVar = new xha(zedVar, (byte) 1);
            zedVar.m = xhaVar;
            zedVar.g = true;
            if (!zedVar.a.bindService(zedVar.h, xhaVar, 1)) {
                igdVar.b("Failed to bind to the service.", new Object[0]);
                zedVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((kgd) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (zedVar.g) {
            igdVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(kgdVar);
        } else {
            kgdVar.run();
        }
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = o;
        synchronized (hashMap) {
            if (!hashMap.containsKey(this.c)) {
                HandlerThread handlerThread = new HandlerThread(this.c, 10);
                handlerThread.start();
                hashMap.put(this.c, new Handler(handlerThread.getLooper()));
            }
            handler = (Handler) hashMap.get(this.c);
        }
        return handler;
    }

    public final void c(kgd kgdVar, TaskCompletionSource taskCompletionSource) {
        a().post(new ogd(this, kgdVar.c(), taskCompletionSource, kgdVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new yed(this, (byte) 1));
    }

    public final void e() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
