package defpackage;

import android.app.Application;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class yw4 implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public yw4(ej0 ej0Var, dw2 dw2Var, cw2 cw2Var) {
        this.a = (byte) 17;
        this.b = ej0Var;
        this.c = dw2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        fnf fnfVar = (fnf) this.b;
        synchronized (fnfVar) {
            if (iBinder == null) {
                fnfVar.b("Null service connection");
                return;
            }
            try {
                fnfVar.c = new ugc(iBinder);
                fnfVar.a = (byte) 2;
                ((ScheduledExecutorService) fnfVar.f.c).execute(new n2f(fnfVar, (byte) 1));
            } catch (RemoteException e) {
                fnfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        fnf fnfVar = (fnf) this.b;
        int i = ((yqf) this.c).a;
        synchronized (fnfVar) {
            SparseArray sparseArray = fnfVar.e;
            yqf yqfVar = (yqf) sparseArray.get(i);
            if (yqfVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                yqfVar.c(new Exception("Timed out waiting for response", null));
                fnfVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yw4.c():void");
    }

    @Override
    public final void run() {
        l87 l87Var;
        boolean z;
        boolean z2 = true;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                xw4 xw4Var = (xw4) this.c;
                qe6 qe6Var = (qe6) this.b;
                if (qe6Var instanceof u2) {
                    u2 u2Var = (u2) qe6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        xw4Var.l(th);
                        return;
                    }
                }
                try {
                    xw4Var.onSuccess(rye.a(qe6Var));
                    return;
                } catch (ExecutionException e) {
                    xw4Var.l(e.getCause());
                    return;
                } catch (Throwable th2) {
                    xw4Var.l(th2);
                    return;
                }
            case 1:
                b9 b9Var = (b9) this.b;
                e9 e9Var = (e9) this.c;
                n87 n87Var = e9Var.c;
                if (n87Var != null && (l87Var = n87Var.e) != null) {
                    l87Var.R1(n87Var);
                }
                View view = (View) e9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!b9Var.b()) {
                        if (b9Var.e != null) {
                            b9Var.d(0, 0, false, false);
                        }
                    }
                    e9Var.J = b9Var;
                }
                e9Var.L = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((r9) this.c);
                return;
            case 3:
                wk0 wk0Var = ((lk0) this.c).m0;
                i4e i4eVar = wk0Var.c;
                i4e i4eVar2 = i4eVar;
                if (i4eVar == null) {
                    ?? obj2 = new Object();
                    wk0Var.c = obj2;
                    i4eVar2 = obj2;
                }
                i4eVar2.c((qk0) this.b);
                return;
            case 4:
                gw1 gw1Var = ((ru1) this.c).b;
                if (this == gw1Var.b6) {
                    gw1Var.rb((CharSequence) this.b, false);
                    gw1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                dvb dvbVar = (dvb) this.b;
                boolean z3 = dvbVar.d.h;
                dvbVar.setChecked(!z3);
                ji2 ji2Var = ((fi2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = ji2Var.E;
                tL_chatBannedRights.send_media = z3;
                tL_chatBannedRights.send_gifs = z3;
                tL_chatBannedRights.send_inline = z3;
                tL_chatBannedRights.send_games = z3;
                tL_chatBannedRights.send_photos = z3;
                tL_chatBannedRights.send_videos = z3;
                tL_chatBannedRights.send_stickers = z3;
                tL_chatBannedRights.send_audios = z3;
                tL_chatBannedRights.send_docs = z3;
                tL_chatBannedRights.send_voices = z3;
                tL_chatBannedRights.send_roundvideos = z3;
                tL_chatBannedRights.embed_links = z3;
                tL_chatBannedRights.send_polls = z3;
                tL_chatBannedRights.send_reactions = z3;
                bm.Y3(ji2Var.c);
                di2 B0 = ji2Var.B0();
                ji2Var.G0();
                ji2Var.E0(B0);
                return;
            case 6:
                ve3 ve3Var = (ve3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    te3 te3Var = (te3) obj3;
                    ve3Var.B(te3Var);
                    ve3Var.x.add(te3Var);
                }
                arrayList.clear();
                ve3Var.v.remove(arrayList);
                return;
            case 7:
                ((e41) this.b).j();
                ((vy3) this.c).F = null;
                return;
            case 8:
                x06 x06Var = (x06) this.b;
                hh9 hh9Var = x06Var.e;
                b16 b16Var = (b16) this.c;
                RecyclerView recyclerView = b16Var.I;
                if (recyclerView != null && recyclerView.H && !x06Var.w && hh9Var.b() != -1) {
                    qg9 itemAnimator = b16Var.I.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = b16Var.G;
                        int size2 = arrayList2.size();
                        while (i < size2) {
                            if (((x06) arrayList2.get(i)).x) {
                                i++;
                            }
                        }
                        b16Var.y.r(hh9Var);
                        return;
                    }
                    b16Var.I.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((ug2) arrayList3.get(i2)).a != null) {
                        ((ug2) arrayList3.get(i2)).a.m(0);
                    }
                }
                bm.f3(new qo6(this, arrayList3, (byte) 13));
                return;
            case 10:
                ((wr4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((qha) this.c).b) {
                        ((qha) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                pm9 pm9Var = (pm9) this.c;
                try {
                    ((pm9) this.b).get();
                    pm9Var.k(null);
                    return;
                } catch (Exception e3) {
                    pm9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                pt ptVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((jt) ptVar.values()).iterator();
                while (it.hasNext()) {
                    ((qe6) it.next()).cancel(false);
                }
                ptVar.clear();
                shortcutInfoCompatSaverImpl.h((pm9) this.b);
                return;
            case 14:
                if (!(((pm9) this.b).a instanceof u3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((pm9) this.b).k(null);
                        return;
                    } catch (Exception e4) {
                        ((pm9) this.b).l(e4);
                        return;
                    }
                }
                return;
            case 15:
                se6 se6Var = (se6) this.c;
                re6 re6Var = ((te6) this.b).b;
                if (re6Var != null) {
                    se6Var.b(re6Var.a);
                    return;
                }
                return;
            case 16:
                ej0 ej0Var = (ej0) this.b;
                qj0 qj0Var = (qj0) this.c;
                mj0 mj0Var = (mj0) ej0Var.f.c;
                pj0 pj0Var = ej0Var.f;
                if (mj0Var != null) {
                    ((mj0) pj0Var.c).m(qj0Var, null, null);
                    return;
                } else {
                    swd.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                qj0 qj0Var2 = mzd.i;
                ((ej0) this.b).y(24, 4, qj0Var2);
                ((dw2) this.c).d(qj0Var2);
                return;
            case 18:
                qj0 qj0Var3 = mzd.i;
                ((ej0) this.b).y(24, 9, qj0Var3);
                oud oudVar = avd.b;
                ((o79) this.c).a(qj0Var3, ixd.e);
                return;
            case 19:
                ((msd) this.b).V((j27) this.c);
                return;
            case 20:
                wud wudVar = ((pud) this.b).c;
                el6 el6Var = wud.H;
                String str = ((xkd) this.c).a;
                if (!ef1.d(str, wudVar.v)) {
                    wudVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                wud.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(wudVar.o));
                oxf oxfVar = wudVar.E;
                if (oxfVar != null && (z || wudVar.o)) {
                    oxfVar.d();
                }
                wudVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((bld) this.c).c;
                cle cleVar = (cle) this.b;
                String str2 = cleVar.b;
                String str3 = cleVar.d;
                byte[] bArr = cleVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        cg4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                bm.f3(new f0d(str2, str3, bArr, (byte) 11));
                return;
            case 24:
                wl4 wl4Var = (wl4) this.b;
                AtomicReference atomicReference = (AtomicReference) wl4Var.d;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                    z2 = false;
                }
                n7f.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    wl4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        wl4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                rsd rsdVar = (rsd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((bld) this.c).c;
                rsdVar.b(wearAuthListenerService2);
                rsdVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                lp3 lp3Var = new lp3(yw4.class.getSimpleName(), (byte) 24);
                yt4 yt4Var = new yt4((byte) 11, false);
                ((yt4) lp3Var.d).c = yt4Var;
                lp3Var.d = yt4Var;
                yt4Var.b = (xw4) obj;
                return lp3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((qha) obj).c;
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

    public yw4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public yw4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public yw4(qha qhaVar) {
        this.a = (byte) 11;
        this.c = qhaVar;
    }

    public yw4(b16 b16Var, x06 x06Var, int i) {
        this.a = (byte) 8;
        this.c = b16Var;
        this.b = x06Var;
    }
}
