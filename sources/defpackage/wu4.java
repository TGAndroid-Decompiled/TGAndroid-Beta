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
public final class wu4 implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public wu4(fi0 fi0Var, qu2 qu2Var, pu2 pu2Var) {
        this.a = (byte) 17;
        this.b = fi0Var;
        this.c = qu2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        thf thfVar = (thf) this.b;
        synchronized (thfVar) {
            if (iBinder == null) {
                thfVar.b("Null service connection");
                return;
            }
            try {
                thfVar.c = new pob(iBinder);
                thfVar.a = (byte) 2;
                ((ScheduledExecutorService) thfVar.f.c).execute(new cxe(thfVar, (byte) 1));
            } catch (RemoteException e) {
                thfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        thf thfVar = (thf) this.b;
        int i = ((llf) this.c).a;
        synchronized (thfVar) {
            SparseArray sparseArray = thfVar.e;
            llf llfVar = (llf) sparseArray.get(i);
            if (llfVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                llfVar.c(new Exception("Timed out waiting for response", null));
                thfVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu4.c():void");
    }

    @Override
    public final void run() {
        i57 i57Var;
        boolean z;
        boolean z2 = true;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                vu4 vu4Var = (vu4) this.c;
                bb6 bb6Var = (bb6) this.b;
                if (bb6Var instanceof u2) {
                    u2 u2Var = (u2) bb6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        vu4Var.k(th);
                        return;
                    }
                }
                try {
                    vu4Var.onSuccess(ete.a(bb6Var));
                    return;
                } catch (ExecutionException e) {
                    vu4Var.k(e.getCause());
                    return;
                } catch (Throwable th2) {
                    vu4Var.k(th2);
                    return;
                }
            case 1:
                y8 y8Var = (y8) this.b;
                b9 b9Var = (b9) this.c;
                k57 k57Var = b9Var.c;
                if (k57Var != null && (i57Var = k57Var.e) != null) {
                    i57Var.T1(k57Var);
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
                xj0 xj0Var = ((mj0) this.c).m0;
                vyd vydVar = xj0Var.c;
                vyd vydVar2 = vydVar;
                if (vydVar == null) {
                    ?? obj2 = new Object();
                    xj0Var.c = obj2;
                    vydVar2 = obj2;
                }
                vydVar2.c((rj0) this.b);
                return;
            case 4:
                ov1 ov1Var = ((zt1) this.c).b;
                if (this == ov1Var.b6) {
                    ov1Var.tb((CharSequence) this.b, false);
                    ov1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                ypb ypbVar = (ypb) this.b;
                boolean z3 = ypbVar.d.h;
                ypbVar.setChecked(!z3);
                eh2 eh2Var = ((ah2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = eh2Var.E;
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
                gl.W3(eh2Var.c);
                yg2 z0 = eh2Var.z0();
                eh2Var.E0();
                eh2Var.C0(z0);
                return;
            case 6:
                fd3 fd3Var = (fd3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    dd3 dd3Var = (dd3) obj3;
                    fd3Var.B(dd3Var);
                    fd3Var.x.add(dd3Var);
                }
                arrayList.clear();
                fd3Var.v.remove(arrayList);
                return;
            case 7:
                ((h31) this.b).j();
                ((dx3) this.c).F = null;
                return;
            case 8:
                kx5 kx5Var = (kx5) this.b;
                yc9 yc9Var = kx5Var.e;
                ox5 ox5Var = (ox5) this.c;
                RecyclerView recyclerView = ox5Var.I;
                if (recyclerView != null && recyclerView.H && !kx5Var.w && yc9Var.b() != -1) {
                    gc9 itemAnimator = ox5Var.I.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = ox5Var.G;
                        int size2 = arrayList2.size();
                        while (i < size2) {
                            if (((kx5) arrayList2.get(i)).x) {
                                i++;
                            }
                        }
                        ox5Var.y.r(yc9Var);
                        return;
                    }
                    ox5Var.I.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((qf2) arrayList3.get(i2)).a != null) {
                        ((qf2) arrayList3.get(i2)).a.m(0);
                    }
                }
                gl.d3(new tq6(this, arrayList3, (byte) 9));
                return;
            case 10:
                ((yp4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((kda) this.c).b) {
                        ((kda) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                ni9 ni9Var = (ni9) this.c;
                try {
                    ((ni9) this.b).get();
                    ni9Var.k(null);
                    return;
                } catch (Exception e3) {
                    ni9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                os osVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((is) osVar.values()).iterator();
                while (it.hasNext()) {
                    ((bb6) it.next()).cancel(false);
                }
                osVar.clear();
                shortcutInfoCompatSaverImpl.h((ni9) this.b);
                return;
            case 14:
                if (!(((ni9) this.b).a instanceof u3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((ni9) this.b).k(null);
                        return;
                    } catch (Exception e4) {
                        ((ni9) this.b).l(e4);
                        return;
                    }
                }
                return;
            case 15:
                db6 db6Var = (db6) this.c;
                cb6 cb6Var = ((eb6) this.b).b;
                if (cb6Var != null) {
                    db6Var.a(cb6Var.a);
                    return;
                }
                return;
            case 16:
                fi0 fi0Var = (fi0) this.b;
                ri0 ri0Var = (ri0) this.c;
                ni0 ni0Var = (ni0) fi0Var.f.c;
                qi0 qi0Var = fi0Var.f;
                if (ni0Var != null) {
                    ((ni0) qi0Var.c).m(ri0Var, null, null);
                    return;
                } else {
                    grd.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                ri0 ri0Var2 = aud.i;
                ((fi0) this.b).y(24, 4, ri0Var2);
                ((qu2) this.c).d(ri0Var2);
                return;
            case 18:
                ri0 ri0Var3 = aud.i;
                ((fi0) this.b).y(24, 9, ri0Var3);
                cpd cpdVar = opd.b;
                ((z29) this.c).a(ri0Var3, wrd.e);
                return;
            case 19:
                ((and) this.b).V((hz6) this.c);
                return;
            case 20:
                kpd kpdVar = ((dpd) this.b).c;
                ph6 ph6Var = kpd.H;
                String str = ((lfd) this.c).a;
                if (!ee1.d(str, kpdVar.v)) {
                    kpdVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                kpd.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(kpdVar.o));
                bsf bsfVar = kpdVar.E;
                if (bsfVar != null && (z || kpdVar.o)) {
                    bsfVar.d();
                }
                kpdVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((pfd) this.c).c;
                qfe qfeVar = (qfe) this.b;
                String str2 = qfeVar.b;
                String str3 = qfeVar.d;
                byte[] bArr = qfeVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        ae4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                gl.d3(new pxc(str2, str3, bArr, false, (byte) 5));
                return;
            case 24:
                wj4 wj4Var = (wj4) this.b;
                AtomicReference atomicReference = (AtomicReference) wj4Var.d;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                    z2 = false;
                }
                w1f.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    wj4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        wj4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                fnd fndVar = (fnd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((pfd) this.c).c;
                fndVar.b(wearAuthListenerService2);
                fndVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                vn3 vn3Var = new vn3(wu4.class.getSimpleName(), (byte) 23);
                ap4 ap4Var = new ap4((byte) 12);
                ((ap4) vn3Var.d).c = ap4Var;
                vn3Var.d = ap4Var;
                ap4Var.b = (vu4) obj;
                return vn3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((kda) obj).c;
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

    public wu4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public wu4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public wu4(kda kdaVar) {
        this.a = (byte) 11;
        this.c = kdaVar;
    }

    public wu4(ox5 ox5Var, kx5 kx5Var, int i) {
        this.a = (byte) 8;
        this.c = ox5Var;
        this.b = kx5Var;
    }
}
