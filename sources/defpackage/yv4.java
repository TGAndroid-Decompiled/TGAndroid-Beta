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
public final class yv4 implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public yv4(ti0 ti0Var, jv2 jv2Var, iv2 iv2Var) {
        this.a = (byte) 17;
        this.b = ti0Var;
        this.c = jv2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        ikf ikfVar = (ikf) this.b;
        synchronized (ikfVar) {
            if (iBinder == null) {
                ikfVar.b("Null service connection");
                return;
            }
            try {
                ikfVar.c = new dkb(iBinder);
                ikfVar.a = (byte) 2;
                ((ScheduledExecutorService) ikfVar.f.c).execute(new rze(ikfVar, (byte) 1));
            } catch (RemoteException e) {
                ikfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        ikf ikfVar = (ikf) this.b;
        int i = ((aof) this.c).a;
        synchronized (ikfVar) {
            SparseArray sparseArray = ikfVar.e;
            aof aofVar = (aof) sparseArray.get(i);
            if (aofVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                aofVar.c(new Exception("Timed out waiting for response", null));
                ikfVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yv4.c():void");
    }

    @Override
    public final void run() {
        m67 m67Var;
        boolean z;
        boolean z2 = true;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                xv4 xv4Var = (xv4) this.c;
                gc6 gc6Var = (gc6) this.b;
                if (gc6Var instanceof u2) {
                    u2 u2Var = (u2) gc6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        xv4Var.j(th);
                        return;
                    }
                }
                try {
                    xv4Var.onSuccess(tve.a(gc6Var));
                    return;
                } catch (ExecutionException e) {
                    xv4Var.j(e.getCause());
                    return;
                } catch (Throwable th2) {
                    xv4Var.j(th2);
                    return;
                }
            case 1:
                z8 z8Var = (z8) this.b;
                c9 c9Var = (c9) this.c;
                o67 o67Var = c9Var.c;
                if (o67Var != null && (m67Var = o67Var.e) != null) {
                    m67Var.R1(o67Var);
                }
                View view = (View) c9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!z8Var.b()) {
                        if (z8Var.e != null) {
                            z8Var.d(0, 0, false, false);
                        }
                    }
                    c9Var.J = z8Var;
                }
                c9Var.L = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((p9) this.c);
                return;
            case 3:
                lk0 lk0Var = ((ak0) this.c).m0;
                l1e l1eVar = lk0Var.c;
                l1e l1eVar2 = l1eVar;
                if (l1eVar == null) {
                    ?? obj2 = new Object();
                    lk0Var.c = obj2;
                    l1eVar2 = obj2;
                }
                l1eVar2.c((fk0) this.b);
                return;
            case 4:
                bw1 bw1Var = ((mu1) this.c).b;
                if (this == bw1Var.b6) {
                    bw1Var.ub((CharSequence) this.b, false);
                    bw1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                gsb gsbVar = (gsb) this.b;
                boolean z3 = gsbVar.d.h;
                gsbVar.setChecked(!z3);
                rh2 rh2Var = ((nh2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = rh2Var.E;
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
                pl.X3(rh2Var.c);
                lh2 A0 = rh2Var.A0();
                rh2Var.F0();
                rh2Var.D0(A0);
                return;
            case 6:
                yd3 yd3Var = (yd3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    wd3 wd3Var = (wd3) obj3;
                    yd3Var.B(wd3Var);
                    yd3Var.x.add(wd3Var);
                }
                arrayList.clear();
                yd3Var.v.remove(arrayList);
                return;
            case 7:
                ((u31) this.b).j();
                ((yx3) this.c).F = null;
                return;
            case 8:
                py5 py5Var = (py5) this.b;
                ue9 ue9Var = py5Var.e;
                ty5 ty5Var = (ty5) this.c;
                RecyclerView recyclerView = ty5Var.I;
                if (recyclerView != null && recyclerView.H && !py5Var.w && ue9Var.b() != -1) {
                    de9 itemAnimator = ty5Var.I.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = ty5Var.G;
                        int size2 = arrayList2.size();
                        while (i < size2) {
                            if (((py5) arrayList2.get(i)).x) {
                                i++;
                            }
                        }
                        ty5Var.y.r(ue9Var);
                        return;
                    }
                    ty5Var.I.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((dg2) arrayList3.get(i2)).a != null) {
                        ((dg2) arrayList3.get(i2)).a.m(0);
                    }
                }
                pl.e3(new kq6(this, arrayList3, (byte) 11));
                return;
            case 10:
                ((ar4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((hfa) this.c).b) {
                        ((hfa) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                jk9 jk9Var = (jk9) this.c;
                try {
                    ((jk9) this.b).get();
                    jk9Var.k(null);
                    return;
                } catch (Exception e3) {
                    jk9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                ct ctVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((ws) ctVar.values()).iterator();
                while (it.hasNext()) {
                    ((gc6) it.next()).cancel(false);
                }
                ctVar.clear();
                shortcutInfoCompatSaverImpl.h((jk9) this.b);
                return;
            case 14:
                if (!(((jk9) this.b).a instanceof u3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((jk9) this.b).k(null);
                        return;
                    } catch (Exception e4) {
                        ((jk9) this.b).l(e4);
                        return;
                    }
                }
                return;
            case 15:
                ic6 ic6Var = (ic6) this.c;
                hc6 hc6Var = ((jc6) this.b).b;
                if (hc6Var != null) {
                    ic6Var.d(hc6Var.a);
                    return;
                }
                return;
            case 16:
                ti0 ti0Var = (ti0) this.b;
                fj0 fj0Var = (fj0) this.c;
                bj0 bj0Var = (bj0) ti0Var.f.c;
                ej0 ej0Var = ti0Var.f;
                if (bj0Var != null) {
                    ((bj0) ej0Var.c).m(fj0Var, null, null);
                    return;
                } else {
                    wtd.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                fj0 fj0Var2 = pwd.i;
                ((ti0) this.b).y(24, 4, fj0Var2);
                ((jv2) this.c).d(fj0Var2);
                return;
            case 18:
                fj0 fj0Var3 = pwd.i;
                ((ti0) this.b).y(24, 9, fj0Var3);
                srd srdVar = esd.b;
                ((a59) this.c).a(fj0Var3, mud.e);
                return;
            case 19:
                ((qpd) this.b).V((l07) this.c);
                return;
            case 20:
                asd asdVar = ((trd) this.b).c;
                ui6 ui6Var = asd.H;
                String str = ((zhd) this.c).a;
                if (!re1.d(str, asdVar.v)) {
                    asdVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                asd.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(asdVar.o));
                ruf rufVar = asdVar.E;
                if (rufVar != null && (z || asdVar.o)) {
                    rufVar.d();
                }
                asdVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((did) this.c).c;
                fie fieVar = (fie) this.b;
                String str2 = fieVar.b;
                String str3 = fieVar.d;
                byte[] bArr = fieVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        ef4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                pl.e3(new tyc(str2, str3, bArr, (byte) 8));
                return;
            case 24:
                bl4 bl4Var = (bl4) this.b;
                AtomicReference atomicReference = (AtomicReference) bl4Var.d;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                    z2 = false;
                }
                n4f.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    bl4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        bl4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                vpd vpdVar = (vpd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((did) this.c).c;
                vpdVar.b(wearAuthListenerService2);
                vpdVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                oo3 oo3Var = new oo3(yv4.class.getSimpleName(), (byte) 23);
                cq4 cq4Var = new cq4((byte) 12);
                ((cq4) oo3Var.d).c = cq4Var;
                oo3Var.d = cq4Var;
                cq4Var.b = (xv4) obj;
                return oo3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((hfa) obj).c;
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

    public yv4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public yv4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public yv4(hfa hfaVar) {
        this.a = (byte) 11;
        this.c = hfaVar;
    }

    public yv4(ty5 ty5Var, py5 py5Var, int i) {
        this.a = (byte) 8;
        this.c = ty5Var;
        this.b = py5Var;
    }
}
