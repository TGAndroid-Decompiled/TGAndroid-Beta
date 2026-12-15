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
public final class vw4 implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public vw4(ej0 ej0Var, dw2 dw2Var, cw2 cw2Var) {
        this.a = (byte) 17;
        this.b = ej0Var;
        this.c = dw2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        bnf bnfVar = (bnf) this.b;
        synchronized (bnfVar) {
            if (iBinder == null) {
                bnfVar.b("Null service connection");
                return;
            }
            try {
                bnfVar.c = new qgc(iBinder);
                bnfVar.a = (byte) 2;
                ((ScheduledExecutorService) bnfVar.f.c).execute(new j2f(bnfVar, (byte) 1));
            } catch (RemoteException e) {
                bnfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        bnf bnfVar = (bnf) this.b;
        int i = ((uqf) this.c).a;
        synchronized (bnfVar) {
            SparseArray sparseArray = bnfVar.e;
            uqf uqfVar = (uqf) sparseArray.get(i);
            if (uqfVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                uqfVar.c(new Exception("Timed out waiting for response", null));
                bnfVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vw4.c():void");
    }

    @Override
    public final void run() {
        i87 i87Var;
        boolean z;
        boolean z2 = true;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                uw4 uw4Var = (uw4) this.c;
                ne6 ne6Var = (ne6) this.b;
                if (ne6Var instanceof u2) {
                    u2 u2Var = (u2) ne6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        uw4Var.l(th);
                        return;
                    }
                }
                try {
                    uw4Var.onSuccess(nye.a(ne6Var));
                    return;
                } catch (ExecutionException e) {
                    uw4Var.l(e.getCause());
                    return;
                } catch (Throwable th2) {
                    uw4Var.l(th2);
                    return;
                }
            case 1:
                b9 b9Var = (b9) this.b;
                e9 e9Var = (e9) this.c;
                k87 k87Var = e9Var.c;
                if (k87Var != null && (i87Var = k87Var.e) != null) {
                    i87Var.R1(k87Var);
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
                e4e e4eVar = wk0Var.c;
                e4e e4eVar2 = e4eVar;
                if (e4eVar == null) {
                    ?? obj2 = new Object();
                    wk0Var.c = obj2;
                    e4eVar2 = obj2;
                }
                e4eVar2.c((qk0) this.b);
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
                zub zubVar = (zub) this.b;
                boolean z3 = zubVar.d.h;
                zubVar.setChecked(!z3);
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
                ((uy3) this.c).F = null;
                return;
            case 8:
                u06 u06Var = (u06) this.b;
                eh9 eh9Var = u06Var.e;
                y06 y06Var = (y06) this.c;
                RecyclerView recyclerView = y06Var.I;
                if (recyclerView != null && recyclerView.H && !u06Var.w && eh9Var.b() != -1) {
                    ng9 itemAnimator = y06Var.I.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = y06Var.G;
                        int size2 = arrayList2.size();
                        while (i < size2) {
                            if (((u06) arrayList2.get(i)).x) {
                                i++;
                            }
                        }
                        y06Var.y.r(eh9Var);
                        return;
                    }
                    y06Var.I.post(this);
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
                bm.f3(new no6(this, arrayList3, (byte) 13));
                return;
            case 10:
                ((vr4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((nha) this.c).b) {
                        ((nha) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                mm9 mm9Var = (mm9) this.c;
                try {
                    ((mm9) this.b).get();
                    mm9Var.k(null);
                    return;
                } catch (Exception e3) {
                    mm9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                pt ptVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((jt) ptVar.values()).iterator();
                while (it.hasNext()) {
                    ((ne6) it.next()).cancel(false);
                }
                ptVar.clear();
                shortcutInfoCompatSaverImpl.h((mm9) this.b);
                return;
            case 14:
                if (!(((mm9) this.b).a instanceof u3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((mm9) this.b).k(null);
                        return;
                    } catch (Exception e4) {
                        ((mm9) this.b).l(e4);
                        return;
                    }
                }
                return;
            case 15:
                pe6 pe6Var = (pe6) this.c;
                oe6 oe6Var = ((qe6) this.b).b;
                if (oe6Var != null) {
                    pe6Var.b(oe6Var.a);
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
                    owd.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                qj0 qj0Var2 = izd.i;
                ((ej0) this.b).y(24, 4, qj0Var2);
                ((dw2) this.c).d(qj0Var2);
                return;
            case 18:
                qj0 qj0Var3 = izd.i;
                ((ej0) this.b).y(24, 9, qj0Var3);
                kud kudVar = wud.b;
                ((l79) this.c).a(qj0Var3, exd.e);
                return;
            case 19:
                ((isd) this.b).V((g27) this.c);
                return;
            case 20:
                sud sudVar = ((lud) this.b).c;
                bl6 bl6Var = sud.H;
                String str = ((tkd) this.c).a;
                if (!ef1.d(str, sudVar.v)) {
                    sudVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                sud.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(sudVar.o));
                kxf kxfVar = sudVar.E;
                if (kxfVar != null && (z || sudVar.o)) {
                    kxfVar.d();
                }
                sudVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((xkd) this.c).c;
                yke ykeVar = (yke) this.b;
                String str2 = ykeVar.b;
                String str3 = ykeVar.d;
                byte[] bArr = ykeVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        bg4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                bm.f3(new b0d(str2, str3, bArr, (byte) 11));
                return;
            case 24:
                vl4 vl4Var = (vl4) this.b;
                AtomicReference atomicReference = (AtomicReference) vl4Var.d;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                    z2 = false;
                }
                j7f.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    vl4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        vl4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                nsd nsdVar = (nsd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((xkd) this.c).c;
                nsdVar.b(wearAuthListenerService2);
                nsdVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                lp3 lp3Var = new lp3(vw4.class.getSimpleName(), (byte) 24);
                xt4 xt4Var = new xt4((byte) 11, false);
                ((xt4) lp3Var.d).c = xt4Var;
                lp3Var.d = xt4Var;
                xt4Var.b = (uw4) obj;
                return lp3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((nha) obj).c;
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

    public vw4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public vw4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public vw4(nha nhaVar) {
        this.a = (byte) 11;
        this.c = nhaVar;
    }

    public vw4(y06 y06Var, u06 u06Var, int i) {
        this.a = (byte) 8;
        this.c = y06Var;
        this.b = u06Var;
    }
}
