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
public final class xed {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final ggd b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final ogd i;
    public wha m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final kgd k = new IBinder.DeathRecipient() {
        @Override
        public final void binderDied() {
            xed xedVar = xed.this;
            int i = 0;
            xedVar.b.b("reportBinderDeath", new Object[0]);
            if (xedVar.j.get() == null) {
                xedVar.b.b("%s : Binder has died.", xedVar.c);
                ArrayList arrayList = xedVar.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((igd) obj).a(new RemoteException(String.valueOf(xedVar.c).concat(" : Binder has died.")));
                }
                xedVar.d.clear();
                synchronized (xedVar.f) {
                    xedVar.e();
                }
                return;
            }
            nfc.e();
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    public xed(Context context, ggd ggdVar, String str, Intent intent, ogd ogdVar) {
        this.a = context;
        this.b = ggdVar;
        this.c = str;
        this.h = intent;
        this.i = ogdVar;
    }

    public static void b(xed xedVar, igd igdVar) {
        IInterface iInterface = xedVar.n;
        ggd ggdVar = xedVar.b;
        ArrayList arrayList = xedVar.d;
        int i = 0;
        if (iInterface == null && !xedVar.g) {
            ggdVar.b("Initiate binding to the service.", new Object[0]);
            arrayList.add(igdVar);
            wha whaVar = new wha(xedVar, (byte) 1);
            xedVar.m = whaVar;
            xedVar.g = true;
            if (!xedVar.a.bindService(xedVar.h, whaVar, 1)) {
                ggdVar.b("Failed to bind to the service.", new Object[0]);
                xedVar.g = false;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((igd) obj).a(new RuntimeException("Failed to bind to the service."));
                }
                arrayList.clear();
            }
        } else if (xedVar.g) {
            ggdVar.b("Waiting to bind to the service.", new Object[0]);
            arrayList.add(igdVar);
        } else {
            igdVar.run();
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

    public final void c(igd igdVar, TaskCompletionSource taskCompletionSource) {
        a().post(new mgd(this, igdVar.c(), taskCompletionSource, igdVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new wed(this, (byte) 1));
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
