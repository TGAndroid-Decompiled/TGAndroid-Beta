package defpackage;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.ui.LaunchActivity;
public final class zng implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public zng(uj0 uj0Var, mv2 mv2Var, lv2 lv2Var) {
        this.a = (byte) 15;
        this.b = uj0Var;
        this.c = mv2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        m9i m9iVar = (m9i) this.b;
        synchronized (m9iVar) {
            if (iBinder == null) {
                m9iVar.b("Null service connection");
                return;
            }
            try {
                m9iVar.c = new uyh(iBinder);
                m9iVar.a = (byte) 2;
                ((ScheduledExecutorService) m9iVar.f.c).execute(new uoh(m9iVar, (byte) 1));
            } catch (RemoteException e) {
                m9iVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        m9i m9iVar = (m9i) this.b;
        int i = ((edi) this.c).a;
        synchronized (m9iVar) {
            SparseArray sparseArray = m9iVar.e;
            edi ediVar = (edi) sparseArray.get(i);
            if (ediVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                ediVar.c(new Exception("Timed out waiting for response", null));
                m9iVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zng.c():void");
    }

    @Override
    public final void run() {
        Throwable d;
        boolean z;
        Object[] objArr = null;
        boolean z2 = false;
        int i = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                p68 p68Var = (p68) this.c;
                dpg dpgVar = (dpg) this.b;
                if ((dpgVar instanceof gmg) && (d = ((gmg) dpgVar).d()) != null) {
                    p68Var.c(d);
                    return;
                }
                try {
                    if (!dpgVar.isDone()) {
                        throw new IllegalStateException(u3i.a("Future was expected to be done: %s", dpgVar));
                    }
                    while (true) {
                        try {
                            Object obj = dpgVar.get();
                            if (objArr != null) {
                                Thread.currentThread().interrupt();
                            }
                            Integer num = (Integer) obj;
                            int intValue = num.intValue();
                            rkg rkgVar = (rkg) p68Var.e;
                            if (intValue > 0) {
                                byte b = p68Var.b;
                                fk0 a = wlg.a(num.intValue(), "Billing override value was set by a license tester.");
                                rkgVar.E(93, b, a);
                                ((ov2) p68Var.c).accept(a);
                                return;
                            }
                            ((Runnable) p68Var.d).run();
                            return;
                        } catch (InterruptedException unused) {
                            objArr = 1;
                        } catch (Throwable th) {
                            if (objArr != null) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                } catch (ExecutionException e) {
                    p68Var.c(e.getCause());
                    return;
                } catch (Throwable th2) {
                    p68Var.c(th2);
                    return;
                }
                break;
            case 1:
                ((p9) this.b).a = this.c;
                return;
            case 2:
                Object obj2 = this.c;
                Object obj3 = this.b;
                try {
                    Method method = q9.d;
                    if (method != null) {
                        method.invoke(obj3, obj2, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        q9.e.invoke(obj3, obj2, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e2) {
                    if (e2.getClass() == RuntimeException.class && e2.getMessage() != null && e2.getMessage().startsWith("Unable to stop")) {
                        throw e2;
                    }
                    return;
                } catch (Throwable th3) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th3);
                    return;
                }
            case 3:
                ((ur) ((x6b) this.b).b).l((Typeface) this.c);
                return;
            case 4:
                qc2 qc2Var = (qc2) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    qc2Var.B((oe3) obj4);
                }
                arrayList.clear();
                qc2Var.v.remove(arrayList);
                return;
            case 5:
                ((lc1) this.b).C((zk5) this.c);
                return;
            case 6:
                hb6 hb6Var = (hb6) this.c;
                kz2 kz2Var = hb6Var.d;
                while (true) {
                    try {
                        ((Runnable) this.b).run();
                    } catch (Throwable th4) {
                        veh.a(z54.a, th4);
                    }
                    Runnable i3 = hb6Var.i();
                    if (i3 != null) {
                        this.b = i3;
                        i++;
                        if (i >= 16 && kz2Var.e(hb6Var)) {
                            kz2Var.d(hb6Var, this);
                            return;
                        }
                    } else {
                        return;
                    }
                }
                break;
            case 7:
                zy zyVar = (zy) this.c;
                Object obj5 = this.b;
                boolean z3 = zyVar.c.get();
                h6g h6gVar = zyVar.e;
                if (z3) {
                    if (h6gVar.h == zyVar) {
                        SystemClock.uptimeMillis();
                        h6gVar.h = null;
                        h6gVar.a();
                    }
                } else if (h6gVar.g != zyVar) {
                    if (h6gVar.h == zyVar) {
                        SystemClock.uptimeMillis();
                        h6gVar.h = null;
                        h6gVar.a();
                    }
                } else if (!h6gVar.c) {
                    SystemClock.uptimeMillis();
                    h6gVar.g = null;
                    nh6 nh6Var = h6gVar.a;
                    if (nh6Var != null) {
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            nh6Var.i(obj5);
                        } else {
                            nh6Var.g(obj5);
                        }
                    }
                }
                zyVar.b = 3;
                return;
            case 8:
                ((lc1) this.c).C((v84) this.b);
                return;
            case 9:
                try {
                    c();
                    return;
                } catch (Error e3) {
                    synchronized (((tga) this.c).b) {
                        ((tga) this.c).c = 1;
                        throw e3;
                    }
                }
            case 10:
                tl9 tl9Var = (tl9) this.c;
                try {
                    ((tl9) this.b).get();
                    tl9Var.k(null);
                    return;
                } catch (Exception e4) {
                    tl9Var.l(e4);
                    return;
                }
            case 11:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                bu buVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((ut) buVar.values()).iterator();
                while (it.hasNext()) {
                    ((se6) it.next()).cancel(false);
                }
                buVar.clear();
                shortcutInfoCompatSaverImpl.h((tl9) this.b);
                return;
            case 12:
                if (!(((tl9) this.b).a instanceof u3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((tl9) this.b).k(null);
                        return;
                    } catch (Exception e5) {
                        ((tl9) this.b).l(e5);
                        return;
                    }
                }
                return;
            case 13:
                ue6 ue6Var = (ue6) this.c;
                te6 te6Var = ((ve6) this.b).b;
                if (te6Var != null) {
                    ue6Var.q(te6Var.a);
                    return;
                }
                return;
            case 14:
                uj0 uj0Var = (uj0) this.b;
                fk0 fk0Var = (fk0) this.c;
                ck0 ck0Var = (ck0) uj0Var.f.c;
                ek0 ek0Var = uj0Var.f;
                if (ck0Var != null) {
                    ((ck0) ek0Var.c).m(fk0Var, null, null);
                    return;
                } else {
                    djg.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 15:
                fk0 fk0Var2 = wlg.i;
                ((uj0) this.b).x(24, 4, fk0Var2);
                ((mv2) this.c).b(fk0Var2);
                return;
            case 16:
                fk0 fk0Var3 = wlg.i;
                ((uj0) this.b).x(24, 9, fk0Var3);
                xgg xggVar = khg.b;
                ((v69) this.c).a(fk0Var3, tjg.e);
                return;
            case 17:
                ((ueg) this.b).V((i27) this.c);
                return;
            case 18:
                ghg ghgVar = ((ygg) this.b).c;
                el6 el6Var = ghg.H;
                String str = ((l7g) this.c).a;
                if (!gf1.d(str, ghgVar.v)) {
                    ghgVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                ghg.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(ghgVar.o));
                uji ujiVar = ghgVar.E;
                if (ujiVar != null && (z || ghgVar.o)) {
                    ujiVar.d();
                }
                ghgVar.o = false;
                return;
            case 19:
                a();
                return;
            case 20:
                b();
                return;
            case 21:
                WearAuthListenerService wearAuthListenerService = ((p7g) this.c).c;
                l7h l7hVar = (l7h) this.b;
                String str2 = l7hVar.b;
                String str3 = l7hVar.d;
                byte[] bArr = l7hVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e6) {
                        tg4.e("wear-auth: failed to pop LaunchActivity", e6);
                    }
                }
                nm.h3(new ocf(str2, str3, bArr, (byte) 21));
                return;
            case 22:
                sm4 sm4Var = (sm4) this.b;
                AtomicReference atomicReference = (AtomicReference) sm4Var.e;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) == null) {
                    z2 = true;
                }
                dvh.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    sm4Var.T();
                    return;
                } catch (Throwable th5) {
                    try {
                        atomicReference.set(null);
                        sm4Var.T();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            default:
                zeg zegVar = (zeg) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((p7g) this.c).c;
                zegVar.b(wearAuthListenerService2);
                zegVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                y7g y7gVar = new y7g(zng.class.getSimpleName(), (byte) 4);
                ck9 ck9Var = new ck9((byte) 22, false);
                ((ck9) y7gVar.d).c = ck9Var;
                y7gVar.d = ck9Var;
                ck9Var.b = (p68) obj;
                return y7gVar.toString();
            case 9:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((tga) obj).c;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                str = "null";
                            } else {
                                str = "RUNNING";
                            }
                        } else {
                            str = "QUEUED";
                        }
                    } else {
                        str = "QUEUING";
                    }
                } else {
                    str = "IDLE";
                }
                sb.append(str);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public zng(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public zng(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public zng(tga tgaVar) {
        this.a = (byte) 9;
        this.c = tgaVar;
    }
}
