package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.os.PowerManager;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
public final class ylc implements qu7, pib, d94, hd9, nid, y34, OnCompleteListener, jsd, fed, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public ylc(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
            case 9:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            default:
                this.b = new i18();
                this.c = new y3d();
                return;
        }
    }

    private final void c(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ylc.c(java.lang.Object, java.lang.Object):void");
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        k7d k7dVar = (k7d) this.c;
        k7dVar.c.a(f);
        k7dVar.d.a(f);
        k7dVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        emc emcVar = (emc) this.c;
        a7d i = hlc.i(view, a7dVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = emcVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            a7d b = hlc.b(emcVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override
    public final void X(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ylc.X(float, int):void");
    }

    @Override
    public final y34 a(Class cls, cu7 cu7Var) {
        ((HashMap) this.b).put(cls, cu7Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 6:
                fcd fcdVar = new fcd((sb4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                wbd wbdVar = (wbd) ((tcd) obj).k();
                Parcel c = wbdVar.c();
                kbd.c(c, fcdVar);
                kbd.b(c, (fo) this.c);
                wbdVar.d(c, 1);
                return;
            case 10:
                c(obj, obj2);
                return;
            default:
                god godVar = (god) this.b;
                String str = (String) this.c;
                qqf qqfVar = (qqf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (godVar.G == 2) {
                    z = true;
                }
                r0f.j("Not connected to device", z);
                fgd fgdVar = (fgd) qqfVar.k();
                Parcel R = fgdVar.R();
                R.writeString(str);
                fgdVar.W(R, 5);
                synchronized (godVar.t) {
                    if (godVar.q != null) {
                        taskCompletionSource.setException(nvd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        godVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b(Bitmap bitmap) {
        gbb gbbVar = (gbb) this.b;
        gbbVar.c = bitmap;
        ief iefVar = (ief) this.c;
        iefVar.l = gbbVar;
        iefVar.b();
    }

    @Override
    public final void b0(String str, long j, int i, zhd zhdVar, long j2, long j3) {
        ((gid) this.c).g = null;
        nid nidVar = (nid) this.b;
        if (nidVar != null) {
            nidVar.b0(str, j, i, zhdVar, j2, j3);
        }
    }

    public final synchronized void d(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    xjd.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    xjd.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                }
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.c = newWakeLock;
                newWakeLock.setReferenceCounted(false);
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    @Override
    public final fib e(int i, int i2, byte[] bArr) {
        return jl9.c(this, bArr, i2);
    }

    public final int f(Context context, v15 v15Var) {
        r0f.h(context);
        r0f.h(v15Var);
        int i = 0;
        if (!v15Var.v()) {
            return 0;
        }
        int i2 = v15Var.i();
        int g = g(i2);
        if (g != -1) {
            return g;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            int i3 = 0;
            while (true) {
                if (i3 < sparseIntArray.size()) {
                    int keyAt = sparseIntArray.keyAt(i3);
                    if (keyAt > i2 && sparseIntArray.get(keyAt) == 0) {
                        break;
                    }
                    i3++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                i = ((a25) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int g(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void h(Status status, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.b;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.c;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).e(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new ao(status));
            }
        }
    }

    public final void i(lqe lqeVar) {
        try {
            q(lqeVar, (sue) this.b);
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void j(lqe lqeVar, int i, long j) {
        try {
            hue hueVar = (hue) ((sue) this.b).g();
            hueVar.b();
            sue.p((sue) hueVar.b, i);
            sue sueVar = (sue) hueVar.a();
            this.b = sueVar;
            if (j != 0) {
                hue hueVar2 = (hue) sueVar.g();
                hueVar2.b();
                sue.r((sue) hueVar2.b, j);
                sueVar = (sue) hueVar2.a();
            }
            q(lqeVar, sueVar);
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void k(lqe lqeVar, long j, boolean z) {
        try {
            zpe zpeVar = (zpe) lqeVar.g();
            mwe mweVar = (mwe) lqeVar.o().g();
            mweVar.b();
            mxe.n((mxe) mweVar.b, z);
            zpeVar.b();
            lqe.r((lqe) zpeVar.b, (mxe) mweVar.a());
            lqe lqeVar2 = (lqe) zpeVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            sue sueVar = (sue) this.b;
            if (i != 0) {
                hue hueVar = (hue) sueVar.g();
                hueVar.b();
                sue.r((sue) hueVar.b, j);
                sueVar = (sue) hueVar.a();
            }
            q(lqeVar2, sueVar);
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void l(byte[] r19, int r20, int r21, defpackage.oib r22, defpackage.xt2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ylc.l(byte[], int, int, oib, xt2):void");
    }

    public final void m(lqe lqeVar, int i, long j, boolean z) {
        try {
            hue hueVar = (hue) ((sue) this.b).g();
            hueVar.b();
            sue.p((sue) hueVar.b, i);
            this.b = (sue) hueVar.a();
            zpe zpeVar = (zpe) lqeVar.g();
            mwe mweVar = (mwe) lqeVar.o().g();
            mweVar.b();
            mxe.n((mxe) mweVar.b, z);
            zpeVar.b();
            lqe.r((lqe) zpeVar.b, (mxe) mweVar.a());
            lqe lqeVar2 = (lqe) zpeVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            sue sueVar = (sue) this.b;
            if (i2 != 0) {
                hue hueVar2 = (hue) sueVar.g();
                hueVar2.b();
                sue.r((sue) hueVar2.b, j);
                sueVar = (sue) hueVar2.a();
            }
            q(lqeVar2, sueVar);
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void n(cte cteVar) {
        try {
            sxe t = aye.t();
            t.c((sue) this.b);
            t.b();
            aye.p((aye) t.b, cteVar);
            ((o31) this.c).p((aye) t.a());
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void o(gze gzeVar) {
        try {
            sxe t = aye.t();
            t.c((sue) this.b);
            t.b();
            aye.r((aye) t.b, gzeVar);
            ((o31) this.c).p((aye) t.a());
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        nd1 nd1Var;
        boolean z3;
        String str;
        wld wldVar = (wld) this.b;
        nd1 nd1Var2 = (nd1) this.c;
        qy6 qy6Var = wldVar.b;
        rg6 rg6Var = wld.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            if (bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED")) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (true != z3) {
                str = "not existed";
            } else {
                str = "existed";
            }
            rg6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(rg6Var.a, rg6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(nd1Var2.y)));
                if (!z && nd1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (qy6Var == null && (nd1Var = wldVar.c) != null) {
                    boolean z4 = nd1Var.w;
                    boolean z5 = nd1Var.s;
                    ry6 ry6Var = new ry6();
                    if (Build.VERSION.SDK_INT >= 30) {
                        ry6Var.b = z2;
                        ry6Var.d = z4;
                        ry6Var.c = z5;
                    }
                    qy6.i(new sy6(ry6Var));
                    Log.i(rg6Var.a, rg6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(wldVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        end endVar = wldVar.e;
                        r0f.h(endVar);
                        dld dldVar = new dld(endVar);
                        qy6.b();
                        qy6.c().f = dldVar;
                        oef.a(qaf.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(rg6Var.a, rg6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(nd1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (qy6Var == null) {
        }
    }

    public final void p(vze vzeVar) {
        if (vzeVar == null) {
            return;
        }
        try {
            sxe t = aye.t();
            t.c((sue) this.b);
            t.b();
            aye.s((aye) t.b, vzeVar);
            ((o31) this.c).p((aye) t.a());
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void q(lqe lqeVar, sue sueVar) {
        if (lqeVar == null) {
            return;
        }
        try {
            sxe t = aye.t();
            t.c(sueVar);
            t.b();
            aye.n((aye) t.b, lqeVar);
            ((o31) this.c).p((aye) t.a());
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void s(lre lreVar, sue sueVar) {
        try {
            sxe t = aye.t();
            t.c(sueVar);
            t.b();
            aye.o((aye) t.b, lreVar);
            ((o31) this.c).p((aye) t.a());
        } catch (Throwable th) {
            dqd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        nid nidVar = (nid) this.b;
        if (nidVar != null) {
            nidVar.t0(str, j, j2, j3);
        }
    }

    @Override
    public final Object then(Task task) {
        lt9 lt9Var = (lt9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return lt9Var.d(bundle).onSuccessTask(ap3.d, mfd.a);
        }
        return task;
    }

    @Override
    public final void reset() {
    }

    public ylc(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ylc(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ylc(Context context, sue sueVar) {
        this.a = (byte) 13;
        o31 o31Var = new o31((byte) 12);
        try {
            f9c.b(context);
            o31Var.c = f9c.a().c(r51.e).a("PLAY_BILLING_LIBRARY", new z34("proto"), new Object());
        } catch (Throwable unused) {
            o31Var.b = true;
        }
        this.c = o31Var;
        this.b = sueVar;
    }

    public ylc(IBinder iBinder) {
        this.a = (byte) 20;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new owd(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public ylc(jwd jwdVar) {
        this.a = (byte) 18;
        this.c = new Object();
        this.b = jwdVar;
        obf.O3();
    }

    public ylc(a25 a25Var) {
        this.a = (byte) 5;
        this.b = new SparseIntArray();
        r0f.h(a25Var);
        this.c = a25Var;
    }

    public ylc(byte b, boolean z) {
        this.a = b;
    }

    public ylc(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.c = new AtomicLong(-1L);
                this.b = new y15(context, sb4.o, new gob("mlkit:vision"), x15.c);
                return;
            default:
                this.b = context;
                return;
        }
    }

    public ylc(emc emcVar) {
        this.a = (byte) 0;
        this.c = emcVar;
        this.b = new Rect();
    }
}
