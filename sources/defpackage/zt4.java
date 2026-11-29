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
public final class zt4 implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public zt4(vi0 vi0Var, su2 su2Var, ru2 ru2Var) {
        this.a = (byte) 17;
        this.b = vi0Var;
        this.c = su2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        lff lffVar = (lff) this.b;
        synchronized (lffVar) {
            if (iBinder == null) {
                lffVar.b("Null service connection");
                return;
            }
            try {
                lffVar.c = new nmb(iBinder);
                lffVar.a = (byte) 2;
                ((ScheduledExecutorService) lffVar.f.c).execute(new tue(lffVar, (byte) 1));
            } catch (RemoteException e) {
                lffVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        lff lffVar = (lff) this.b;
        int i = ((djf) this.c).a;
        synchronized (lffVar) {
            SparseArray sparseArray = lffVar.e;
            djf djfVar = (djf) sparseArray.get(i);
            if (djfVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                djfVar.c(new Exception("Timed out waiting for response", null));
                lffVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt4.c():void");
    }

    @Override
    public final void run() {
        b47 b47Var;
        boolean z;
        boolean z2 = true;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                yt4 yt4Var = (yt4) this.c;
                v96 v96Var = (v96) this.b;
                if (v96Var instanceof u2) {
                    u2 u2Var = (u2) v96Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        yt4Var.j(th);
                        return;
                    }
                }
                try {
                    yt4Var.onSuccess(pqe.a(v96Var));
                    return;
                } catch (ExecutionException e) {
                    yt4Var.j(e.getCause());
                    return;
                } catch (Throwable th2) {
                    yt4Var.j(th2);
                    return;
                }
            case 1:
                y8 y8Var = (y8) this.b;
                b9 b9Var = (b9) this.c;
                d47 d47Var = b9Var.c;
                if (d47Var != null && (b47Var = d47Var.e) != null) {
                    b47Var.Q1(d47Var);
                }
                View view = (View) b9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!y8Var.b()) {
                        if (y8Var.e != null) {
                            y8Var.d(0, 0, false, false);
                        }
                    }
                    b9Var.J = y8Var;
                }
                b9Var.L = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((o9) this.c);
                return;
            case 3:
                mk0 mk0Var = ((bk0) this.c).m0;
                fwd fwdVar = mk0Var.c;
                fwd fwdVar2 = fwdVar;
                if (fwdVar == null) {
                    ?? obj2 = new Object();
                    mk0Var.c = obj2;
                    fwdVar2 = obj2;
                }
                fwdVar2.c((gk0) this.b);
                return;
            case 4:
                zv1 zv1Var = ((ku1) this.c).b;
                if (this == zv1Var.b6) {
                    zv1Var.ub((CharSequence) this.b, false);
                    zv1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                wnb wnbVar = (wnb) this.b;
                boolean z3 = wnbVar.d.h;
                wnbVar.setChecked(!z3);
                hh2 hh2Var = ((dh2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = hh2Var.E;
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
                hm.V3(hh2Var.c);
                bh2 A0 = hh2Var.A0();
                hh2Var.F0();
                hh2Var.D0(A0);
                return;
            case 6:
                hd3 hd3Var = (hd3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    fd3 fd3Var = (fd3) obj3;
                    hd3Var.B(fd3Var);
                    hd3Var.x.add(fd3Var);
                }
                arrayList.clear();
                hd3Var.v.remove(arrayList);
                return;
            case 7:
                ((v31) this.b).j();
                ((yw3) this.c).F = null;
                return;
            case 8:
                dw5 dw5Var = (dw5) this.b;
                xa9 xa9Var = dw5Var.e;
                hw5 hw5Var = (hw5) this.c;
                RecyclerView recyclerView = hw5Var.I;
                if (recyclerView != null && recyclerView.H && !dw5Var.w && xa9Var.b() != -1) {
                    fa9 itemAnimator = hw5Var.I.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = hw5Var.G;
                        int size2 = arrayList2.size();
                        while (i < size2) {
                            if (((dw5) arrayList2.get(i)).x) {
                                i++;
                            }
                        }
                        hw5Var.y.r(xa9Var);
                        return;
                    }
                    hw5Var.I.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((tf2) arrayList3.get(i2)).a != null) {
                        ((tf2) arrayList3.get(i2)).a.m(0);
                    }
                }
                hm.c3(new mp6(this, arrayList3, (byte) 10));
                return;
            case 10:
                ((bp4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((gba) this.c).b) {
                        ((gba) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                mg9 mg9Var = (mg9) this.c;
                try {
                    ((mg9) this.b).get();
                    mg9Var.k(null);
                    return;
                } catch (Exception e3) {
                    mg9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                qt qtVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((kt) qtVar.values()).iterator();
                while (it.hasNext()) {
                    ((v96) it.next()).cancel(false);
                }
                qtVar.clear();
                shortcutInfoCompatSaverImpl.h((mg9) this.b);
                return;
            case 14:
                if (!(((mg9) this.b).a instanceof u3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((mg9) this.b).k(null);
                        return;
                    } catch (Exception e4) {
                        ((mg9) this.b).l(e4);
                        return;
                    }
                }
                return;
            case 15:
                x96 x96Var = (x96) this.c;
                w96 w96Var = ((y96) this.b).b;
                if (w96Var != null) {
                    x96Var.R(w96Var.a);
                    return;
                }
                return;
            case 16:
                vi0 vi0Var = (vi0) this.b;
                gj0 gj0Var = (gj0) this.c;
                dj0 dj0Var = (dj0) vi0Var.f.c;
                fj0 fj0Var = vi0Var.f;
                if (dj0Var != null) {
                    ((dj0) fj0Var.c).m(gj0Var, null, null);
                    return;
                } else {
                    xod.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                gj0 gj0Var2 = qrd.i;
                ((vi0) this.b).x(24, 4, gj0Var2);
                ((su2) this.c).d(gj0Var2);
                return;
            case 18:
                gj0 gj0Var3 = qrd.i;
                ((vi0) this.b).x(24, 9, gj0Var3);
                smd smdVar = end.b;
                ((v09) this.c).a(gj0Var3, npd.e);
                return;
            case 19:
                ((qkd) this.b).V((ay6) this.c);
                return;
            case 20:
                and andVar = ((tmd) this.b).c;
                hg6 hg6Var = and.H;
                String str = ((cdd) this.c).a;
                if (!re1.d(str, andVar.v)) {
                    andVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                and.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(andVar.o));
                tpf tpfVar = andVar.E;
                if (tpfVar != null && (z || andVar.o)) {
                    tpfVar.d();
                }
                andVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((gdd) this.c).c;
                ide ideVar = (ide) this.b;
                String str2 = ideVar.b;
                String str3 = ideVar.d;
                byte[] bArr = ideVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        fd4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                hm.c3(new pzc(str2, str3, bArr, (byte) 0));
                return;
            case 24:
                bj4 bj4Var = (bj4) this.b;
                AtomicReference atomicReference = (AtomicReference) bj4Var.d;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                    z2 = false;
                }
                hze.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    bj4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        bj4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                vkd vkdVar = (vkd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((gdd) this.c).c;
                vkdVar.b(wearAuthListenerService2);
                vkdVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                wn3 wn3Var = new wn3(zt4.class.getSimpleName(), (byte) 23);
                do4 do4Var = new do4((byte) 12);
                ((do4) wn3Var.d).c = do4Var;
                wn3Var.d = do4Var;
                do4Var.b = (yt4) obj;
                return wn3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((gba) obj).c;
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

    public zt4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public zt4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public zt4(gba gbaVar) {
        this.a = (byte) 11;
        this.c = gbaVar;
    }

    public zt4(hw5 hw5Var, dw5 dw5Var, int i) {
        this.a = (byte) 8;
        this.c = hw5Var;
        this.b = dw5Var;
    }
}
