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
public final class wcd {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final fed b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final ned i;
    public lga m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final jed k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            wcd wcdVar = wcd.this;
            int i = 0;
            wcdVar.b.b("reportBinderDeath", new Object[0]);
            if (wcdVar.j.get() == null) {
                wcdVar.b.b("%s : Binder has died.", wcdVar.c);
                ArrayList arrayList = wcdVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((hed) obj).a(new RemoteException(String.valueOf(wcdVar.c).concat(" : Binder has died.")));
                }
                wcdVar.d.clear();
                synchronized (wcdVar.f) {
                    wcdVar.e();
                }
                return;
            }
            odc.d();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public wcd(Context context, fed fedVar, String str, Intent intent, ned nedVar) {
        this.a = context;
        this.b = fedVar;
        this.c = str;
        this.h = intent;
        this.i = nedVar;
    }

    public static void b(wcd wcdVar, hed hedVar) {
        IInterface iInterface = wcdVar.n;
        fed fedVar = wcdVar.b;
        ArrayList arrayList = wcdVar.d;
        int i = 0;
        if (iInterface == null && !wcdVar.g) {
            fedVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(hedVar);
            lga lgaVar = new lga(wcdVar, (byte) 1);
            wcdVar.m = lgaVar;
            wcdVar.g = true;
            if (!wcdVar.a.bindService(wcdVar.h, lgaVar, 1)) {
                fedVar.b("Failed to bind to the service.", new Object[0]);
                wcdVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((hed) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (wcdVar.g) {
            fedVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(hedVar);
        } else {
            hedVar.run();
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

    public final void c(hed hedVar, TaskCompletionSource taskCompletionSource) {
        a().post(new led(this, hedVar.c(), taskCompletionSource, hedVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new vcd(this, (byte) 1));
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
