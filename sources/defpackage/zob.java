package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.xml.sax.Attributes;
public final class zob implements f9a, er3, frb, nb4, pk9, lsd, OnCompleteListener, j2e, cod, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public zob(Attributes attributes, HashMap hashMap) {
        this.a = (byte) 1;
        this.c = attributes;
        String k = usb.k("style", attributes);
        if (k != null) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(new ssb(k));
            return;
        }
        String k2 = usb.k("class", attributes);
        if (k2 != null) {
            this.b = new ArrayList();
            for (String str : k2.split(" ")) {
                ssb ssbVar = (ssb) hashMap.get(str.trim());
                if (ssbVar != null) {
                    ((ArrayList) this.b).add(ssbVar);
                }
            }
        }
    }

    private final void j(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zob.j(java.lang.Object, java.lang.Object):void");
    }

    public final int A(Context context, k65 k65Var) {
        raf.h(context);
        raf.h(k65Var);
        int i = 0;
        if (!k65Var.v()) {
            return 0;
        }
        int i2 = k65Var.i();
        int B = B(i2);
        if (B != -1) {
            return B;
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
                i = ((p65) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int B(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    public final void C(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new bp(status));
            }
        }
    }

    public final void D(h0f h0fVar) {
        try {
            K(h0fVar, (n4f) this.b);
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void E(h0f h0fVar, int i, long j) {
        try {
            c4f c4fVar = (c4f) ((n4f) this.b).g();
            c4fVar.b();
            n4f.p((n4f) c4fVar.b, i);
            n4f n4fVar = (n4f) c4fVar.a();
            this.b = n4fVar;
            if (j != 0) {
                c4f c4fVar2 = (c4f) n4fVar.g();
                c4fVar2.b();
                n4f.r((n4f) c4fVar2.b, j);
                n4fVar = (n4f) c4fVar2.a();
            }
            K(h0fVar, n4fVar);
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void F(h0f h0fVar, long j, boolean z) {
        try {
            vze vzeVar = (vze) h0fVar.g();
            h6f h6fVar = (h6f) h0fVar.o().g();
            h6fVar.b();
            h7f.n((h7f) h6fVar.b, z);
            vzeVar.b();
            h0f.r((h0f) vzeVar.b, (h7f) h6fVar.a());
            h0f h0fVar2 = (h0f) vzeVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            n4f n4fVar = (n4f) this.b;
            if (i != 0) {
                c4f c4fVar = (c4f) n4fVar.g();
                c4fVar.b();
                n4f.r((n4f) c4fVar.b, j);
                n4fVar = (n4f) c4fVar.a();
            }
            K(h0fVar2, n4fVar);
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(h0f h0fVar, int i, long j, boolean z) {
        try {
            c4f c4fVar = (c4f) ((n4f) this.b).g();
            c4fVar.b();
            n4f.p((n4f) c4fVar.b, i);
            this.b = (n4f) c4fVar.a();
            vze vzeVar = (vze) h0fVar.g();
            h6f h6fVar = (h6f) h0fVar.o().g();
            h6fVar.b();
            h7f.n((h7f) h6fVar.b, z);
            vzeVar.b();
            h0f.r((h0f) vzeVar.b, (h7f) h6fVar.a());
            h0f h0fVar2 = (h0f) vzeVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            n4f n4fVar = (n4f) this.b;
            if (i2 != 0) {
                c4f c4fVar2 = (c4f) n4fVar.g();
                c4fVar2.b();
                n4f.r((n4f) c4fVar2.b, j);
                n4fVar = (n4f) c4fVar2.a();
            }
            K(h0fVar2, n4fVar);
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void H(x2f x2fVar) {
        try {
            n7f t = v7f.t();
            t.c((n4f) this.b);
            t.b();
            v7f.p((v7f) t.b, x2fVar);
            ((t41) this.c).o((v7f) t.a());
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void I(b9f b9fVar) {
        try {
            n7f t = v7f.t();
            t.c((n4f) this.b);
            t.b();
            v7f.r((v7f) t.b, b9fVar);
            ((t41) this.c).o((v7f) t.a());
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(q9f q9fVar) {
        if (q9fVar == null) {
            return;
        }
        try {
            n7f t = v7f.t();
            t.c((n4f) this.b);
            t.b();
            v7f.s((v7f) t.b, q9fVar);
            ((t41) this.c).o((v7f) t.a());
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(h0f h0fVar, n4f n4fVar) {
        if (h0fVar == null) {
            return;
        }
        try {
            n7f t = v7f.t();
            t.c(n4fVar);
            t.b();
            v7f.n((v7f) t.b, h0fVar);
            ((t41) this.c).o((v7f) t.a());
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void L(h1f h1fVar, n4f n4fVar) {
        try {
            n7f t = v7f.t();
            t.c(n4fVar);
            t.b();
            v7f.o((v7f) t.b, h1fVar);
            ((t41) this.c).o((v7f) t.a());
        } catch (Throwable th) {
            d0e.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void a(String str, String str2) {
        String str3;
        q1d q1dVar = (q1d) this.c;
        fr3 fr3Var = (fr3) this.b;
        if (fr3Var != null && fr3Var == q1dVar.H) {
            if (!str.isEmpty()) {
                q1dVar.y(fr3Var, str);
            }
            if (str2 != null) {
                str3 = " error=".concat(str2);
            } else {
                str3 = "";
            }
            zf4.b("VoiceLive: field: sent voice's last words in".concat(str3));
            q1dVar.k(false);
        } else if (!q1dVar.N) {
            if (fr3Var == q1dVar.f) {
                q1dVar.a(str, str2);
            }
        } else if (fr3Var == q1dVar.Y) {
            q1dVar.Y = null;
            if (!str.isEmpty()) {
                q1dVar.y(fr3Var, str);
            }
            q1dVar.g();
            zf4.b("VoiceLive: field: final words in (" + q1dVar.P.size() + " words)");
            q1dVar.r();
        } else if (fr3Var != q1dVar.f) {
        } else {
            zf4.b("VoiceLive: field: recogniser ended by itself error=" + str2);
            if (!str.isEmpty()) {
                q1dVar.y(fr3Var, str);
            }
            q1dVar.f = null;
            if (jhf.a == q1dVar) {
                jhf.a = null;
            }
            q1dVar.d = null;
            q1dVar.e = null;
            q1dVar.g();
            q1dVar.r();
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 11:
                dmd dmdVar = new dmd((ne4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                uld uldVar = (uld) ((rmd) obj).k();
                Parcel c = uldVar.c();
                ild.c(c, dmdVar);
                ild.b(c, (fp) this.c);
                uldVar.d(c, 1);
                return;
            case 14:
                j(obj, obj2);
                return;
            default:
                fyd fydVar = (fyd) this.b;
                String str = (String) this.c;
                n0g n0gVar = (n0g) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (fydVar.G == 2) {
                    z = true;
                }
                raf.j("Not connected to device", z);
                cqd cqdVar = (cqd) n0gVar.k();
                Parcel R = cqdVar.R();
                R.writeString(str);
                cqdVar.W(R, 5);
                synchronized (fydVar.t) {
                    if (fydVar.q != null) {
                        taskCompletionSource.setException(l5e.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        fydVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final void b(m88 m88Var) {
        jjc jjcVar = (jjc) this.c;
        SparseArray sparseArray = jjcVar.h;
        jf1 jf1Var = (jf1) this.b;
        if (m88Var.A() == 0 && (m88Var.A() & 128) != 0) {
            m88Var.O(6);
            int a = m88Var.a() / 4;
            for (int i = 0; i < a; i++) {
                m88Var.k(0, 4, jf1Var.b);
                jf1Var.l(0);
                int f = jf1Var.f(16);
                jf1Var.n(3);
                if (f == 0) {
                    jf1Var.n(13);
                } else {
                    int f2 = jf1Var.f(13);
                    if (sparseArray.get(f2) == null) {
                        sparseArray.put(f2, new g9a(new bs6(jjcVar, f2)));
                        jjcVar.n++;
                    }
                }
            }
            if (jjcVar.a != 2) {
                sparseArray.remove(0);
            }
        }
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
        fr3 fr3Var = (fr3) this.b;
        q1d q1dVar = (q1d) this.c;
        if (fr3Var == q1dVar.f) {
            String[] j = cq3.j(strArr, fArr, i);
            q1dVar.M = j;
            t1d t1dVar = q1dVar.h;
            if (t1dVar != null) {
                t1dVar.setDetected(j);
            }
            h1d h1dVar = q1dVar.O;
            if (h1dVar != null) {
                h1dVar.setDetected(q1dVar.M);
            }
        }
    }

    @Override
    public final void e(float f) {
        fr3 fr3Var = (fr3) this.b;
        q1d q1dVar = (q1d) this.c;
        if (fr3Var == q1dVar.f) {
            q1dVar.e(f);
        }
    }

    @Override
    public final void f(String str) {
        ((q1d) this.c).q((fr3) this.b, str, -1);
    }

    @Override
    public final void g(String str, long j, int i, wrd wrdVar, long j2, long j3) {
        ((esd) this.c).g = null;
        lsd lsdVar = (lsd) this.b;
        if (lsdVar != null) {
            lsdVar.g(str, j, i, wrdVar, j2, j3);
        }
    }

    @Override
    public final void h(int i, String str) {
        ((q1d) this.c).q((fr3) this.b, str, i);
    }

    @Override
    public final void i(String str) {
        fr3 fr3Var = (fr3) this.b;
        q1d q1dVar = (q1d) this.c;
        if (fr3Var == q1dVar.f) {
            q1dVar.i(str);
        }
    }

    @Override
    public final vqb k(int i, int i2, byte[] bArr) {
        return nu9.c(this, bArr, i2);
    }

    @Override
    public final void l(String str, long j, long j2, long j3) {
        lsd lsdVar = (lsd) this.b;
        if (lsdVar != null) {
            lsdVar.l(str, j, j2, j3);
        }
    }

    public final void m(cj9 cj9Var, mb9 mb9Var) {
        pt ptVar = (pt) this.b;
        gvc gvcVar = (gvc) ptVar.get(cj9Var);
        if (gvcVar == null) {
            gvcVar = gvc.a();
            ptVar.put(cj9Var, gvcVar);
        }
        gvcVar.c = mb9Var;
        gvcVar.a |= 8;
    }

    @Override
    public final void n(byte[] r19, int r20, int r21, defpackage.erb r22, defpackage.cw2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zob.n(byte[], int, int, erb, cw2):void");
    }

    @Override
    public final int o() {
        return 1;
    }

    @Override
    public final void o0(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zob.o0(float, int):void");
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        ve1 ve1Var;
        boolean z3;
        String str;
        vvd vvdVar = (vvd) this.b;
        ve1 ve1Var2 = (ve1) this.c;
        u37 u37Var = vvdVar.b;
        ql6 ql6Var = vvd.i;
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
            ql6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(ql6Var.a, ql6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ve1Var2.y)));
                if (!z && ve1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (u37Var == null && (ve1Var = vvdVar.c) != null) {
                    boolean z4 = ve1Var.w;
                    boolean z5 = ve1Var.s;
                    v37 v37Var = new v37();
                    if (Build.VERSION.SDK_INT >= 30) {
                        v37Var.b = z2;
                        v37Var.d = z4;
                        v37Var.c = z5;
                    }
                    u37.i(new w37(v37Var));
                    Log.i(ql6Var.a, ql6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(vvdVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        dxd dxdVar = vvdVar.e;
                        raf.h(dxdVar);
                        bvd bvdVar = new bvd(dxdVar);
                        u37.b();
                        u37.c().f = bvdVar;
                        kof.a(mkf.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(ql6Var.a, ql6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ve1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (u37Var == null) {
        }
    }

    public final void p(fc3 fc3Var) {
        synchronized (fc3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new otc(this, fc3Var, (byte) 1));
        }
    }

    public final String q(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        String str2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                str2 = (String) ((ssb) arrayList.get(i)).a.get(str);
                if (str2 != null) {
                    break;
                }
            }
        }
        if (str2 == null) {
            return usb.k(str, (Attributes) this.c);
        }
        return str2;
    }

    @Override
    public final void r(Bitmap bitmap) {
        awb awbVar = (awb) this.b;
        awbVar.c = bitmap;
        eof eofVar = (eof) this.c;
        eofVar.l = awbVar;
        eofVar.b();
    }

    public final java.lang.Integer s(java.lang.String r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zob.s(java.lang.String):java.lang.Integer");
    }

    public final boolean t() {
        s4d s4dVar = (s4d) this.c;
        if (s4dVar.R0 <= 0.0f && !s4dVar.v0()) {
            return false;
        }
        return true;
    }

    @Override
    public final Object then(Task task) {
        p0a p0aVar = (p0a) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return p0aVar.d(bundle).onSuccessTask(qr3.d, jpd.a);
        }
        return task;
    }

    public final mb9 u(cj9 cj9Var, int i) {
        gvc gvcVar;
        mb9 mb9Var;
        pt ptVar = (pt) this.b;
        int d = ptVar.d(cj9Var);
        if (d >= 0 && (gvcVar = (gvc) ptVar.i(d)) != null) {
            int i2 = gvcVar.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                gvcVar.a = i3;
                if (i == 4) {
                    mb9Var = gvcVar.b;
                } else if (i == 8) {
                    mb9Var = gvcVar.c;
                } else {
                    vi6.i("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ptVar.g(d);
                    gvcVar.a = 0;
                    gvcVar.b = null;
                    gvcVar.c = null;
                    gvc.d.q0(gvcVar);
                }
                return mb9Var;
            }
        }
        return null;
    }

    public final void v(cj9 cj9Var) {
        gvc gvcVar = (gvc) ((pt) this.b).get(cj9Var);
        if (gvcVar == null) {
            return;
        }
        gvcVar.a &= -2;
    }

    public final void w(cj9 cj9Var) {
        pt ptVar = (pt) this.b;
        kp6 kp6Var = (kp6) this.c;
        int m = kp6Var.m() - 1;
        while (true) {
            if (m < 0) {
                break;
            } else if (cj9Var == kp6Var.n(m)) {
                Object[] objArr = kp6Var.c;
                Object obj = objArr[m];
                Object obj2 = vtd.a;
                if (obj != obj2) {
                    objArr[m] = obj2;
                    kp6Var.a = true;
                }
            } else {
                m--;
            }
        }
        gvc gvcVar = (gvc) ptVar.get(cj9Var);
        if (gvcVar != null) {
            ptVar.remove(cj9Var);
            gvcVar.a = 0;
            gvcVar.b = null;
            gvcVar.c = null;
            gvc.d.q0(gvcVar);
        }
    }

    public final void x(Object obj) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new fhb(this, obj, SystemClock.elapsedRealtime(), (byte) 14));
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        jhd jhdVar = (jhd) this.c;
        jhdVar.c.a(f);
        jhdVar.d.a(f);
        jhdVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void z(buc bucVar) {
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new dtc(this, bucVar, (byte) 2));
        }
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void c(w5c w5cVar, bb4 bb4Var, ljc ljcVar) {
    }

    public zob(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public zob(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public zob(Context context) {
        this.a = (byte) 25;
        this.c = new AtomicLong(-1L);
        this.b = new n65(context, ne4.o, new xwb("mlkit:vision"), m65.c);
    }

    public zob(Context context, n4f n4fVar) {
        this.a = (byte) 17;
        t41 t41Var = new t41((byte) 12);
        try {
            iic.b(context);
            t41Var.c = iic.a().c(z61.e).a("PLAY_BILLING_LIBRARY", new m64("proto"), new Object());
        } catch (Throwable unused) {
            t41Var.b = true;
        }
        this.c = t41Var;
        this.b = n4fVar;
    }

    public zob(IBinder iBinder) {
        this.a = (byte) 24;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new m6e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public zob(b0e b0eVar) {
        this.a = (byte) 22;
        this.c = new Object();
        this.b = b0eVar;
        klf.M3();
    }

    public zob(p65 p65Var) {
        this.a = (byte) 10;
        this.b = new SparseIntArray();
        raf.h(p65Var);
        this.c = p65Var;
    }

    public zob(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.b = new m88();
                this.c = new wdd();
                return;
            case 8:
            default:
                this.b = new nxa(0);
                this.c = new kp6();
                return;
            case 9:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
        }
    }

    public zob(Handler handler, qtc qtcVar) {
        this.a = (byte) 3;
        if (qtcVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = qtcVar;
    }

    public zob(q1d q1dVar) {
        this.a = (byte) 5;
        this.c = q1dVar;
    }

    public zob(jjc jjcVar) {
        this.a = (byte) 2;
        this.c = jjcVar;
        this.b = new jf1(4, new byte[4]);
    }

    public zob(byte b, boolean z) {
        this.a = b;
    }
}
