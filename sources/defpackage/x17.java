package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import j$.util.Objects;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class x17 extends Binder implements IInterface {
    public final WeakReference a;
    public final wz6 b;
    public final CopyOnWriteArraySet c;
    public xc9 d;
    public dd9 e;
    public int f;
    public iq5 i;
    public iq5 j;
    public int k;
    public xvb l;
    public w17 m;
    public v17 n;

    public x17(d07 d07Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(d07Var);
        this.b = new wz6(d07Var);
        this.c = new CopyOnWriteArraySet();
        xc9 xc9Var = xc9.r;
        this.d = xc9Var;
        this.e = dd9.h;
        this.i = xc9Var;
        this.j = xc9Var;
        this.k = 0;
    }

    public static void W(d07 d07Var, cz6 cz6Var, int i, zda zdaVar) {
        try {
            bz6 bz6Var = cz6Var.e;
            bz6Var.getClass();
            bz6Var.g(i, zdaVar);
            d07Var.c.a(true, true);
        } catch (RemoteException e) {
            xjd.g("MediaSessionStub", "Failed to send result to controller " + cz6Var, e);
        }
    }

    public static fp6 X(xt2 xt2Var) {
        return new fp6(new fp6(xt2Var, (byte) 6), (byte) 5);
    }

    public static da6 e(d07 d07Var, cz6 cz6Var, int i, u17 u17Var, xt2 xt2Var) {
        if (d07Var.i()) {
            return gq5.b;
        }
        da6 da6Var = (da6) u17Var.l(d07Var, cz6Var, i);
        ?? obj = new Object();
        da6Var.b(new t07(d07Var, obj, xt2Var, da6Var, (byte) 3), zo3.a);
        return obj;
    }

    public final void P(jm5 jm5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        ada adaVar;
        Bundle o = egc.o(bundle2);
        if (jm5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(ada.h, 0);
                if (i2 != 0) {
                    adaVar = new ada(i2);
                } else {
                    String string = bundle.getString(ada.i);
                    string.getClass();
                    Bundle o2 = egc.o(bundle.getBundle(ada.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    adaVar = new ada(string, o2);
                }
                if (ln2.i(adaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        d07 d07Var = (d07) this.a.get();
                        if (d07Var != null && !d07Var.i()) {
                            R(new te(this, jm5Var.asBinder(), adaVar, d07Var, i, jm5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(jm5Var, i, adaVar, 0, new m17(new wd6(z, adaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                xjd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(cz6 cz6Var, int i) {
        S(cz6Var, i, 1, X(new yo6(this, cz6Var, (byte) 6)));
    }

    public final void R(Runnable runnable) {
        d07 d07Var = (d07) this.a.get();
        if (d07Var != null) {
            egc.X(d07Var.l, runnable);
        }
    }

    public final void S(final cz6 cz6Var, final int i, int i2, final u17 u17Var) {
        boolean z;
        WeakReference weakReference = this.a;
        d07 d07Var = (d07) weakReference.get();
        if (d07Var != null) {
            if (Looper.myLooper() == d07Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            u0f.p(z);
        }
        final d07 d07Var2 = (d07) weakReference.get();
        if (d07Var2 != null && !d07Var2.i()) {
            wz6 wz6Var = this.b;
            if (wz6Var.W(cz6Var)) {
                if (!wz6Var.Y(cz6Var, i2)) {
                    W(d07Var2, cz6Var, i, new zda(-4));
                    return;
                }
                hof hofVar = d07Var2.e;
                d07Var2.q(cz6Var);
                hofVar.getClass();
                if (i2 == 27) {
                    u17Var.l(d07Var2, cz6Var, i);
                    wz6Var.m(cz6Var, i2, new Object());
                    return;
                }
                wz6Var.m(cz6Var, i2, new dt2() {
                    @Override
                    public final da6 run() {
                        return (da6) u17.this.l(d07Var2, cz6Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        wz6 wz6Var = this.b;
        ((WeakReference) wz6Var.d).clear();
        sq5 L = wz6Var.L();
        int size = L.size();
        int i = 0;
        while (i < size) {
            Object obj = L.get(i);
            i++;
            cz6 cz6Var = (cz6) obj;
            wz6Var.g0(cz6Var);
            bz6 bz6Var = cz6Var.e;
            if (bz6Var != null) {
                bz6Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            bz6 bz6Var2 = ((cz6) it.next()).e;
            if (bz6Var2 != null) {
                bz6Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(mj8 mj8Var, HashMap hashMap) {
        String str;
        Object obj = mj8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(mj8 mj8Var, HashMap hashMap) {
        String str;
        Object obj = mj8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(jm5 jm5Var, int i, Bundle bundle, boolean z) {
        if (jm5Var != null && bundle != null) {
            b(jm5Var, i, 31, new m17(new yo6(new u41((byte) 9, bundle, z), new j17((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final void Z(jm5 jm5Var, int i, IBinder iBinder, boolean z) {
        if (jm5Var != null && iBinder != null) {
            b(jm5Var, i, 20, new m17(new yo6(new u41((byte) 11, iBinder, z), new j17((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final mj8 a(mj8 mj8Var) {
        Object obj;
        Object obj2 = mj8Var.a;
        if (obj2 == null) {
            obj2 = null;
            obj = null;
        } else {
            String str = (String) this.i.get(obj2);
            if (str != null) {
                obj2 = str;
            }
            obj = null;
        }
        int i = mj8Var.b;
        Object obj3 = obj;
        lv6 lv6Var = mj8Var.c;
        Object obj4 = mj8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new mj8(obj2, i, lv6Var, obj3, mj8Var.e, mj8Var.f, mj8Var.g, mj8Var.h, mj8Var.i);
    }

    public final uj8 a0(uj8 uj8Var) {
        w17 w17Var;
        a6c a6cVar;
        boolean z;
        xvb xvbVar = uj8Var.j;
        mj8 mj8Var = uj8Var.d;
        mj8 mj8Var2 = uj8Var.e;
        wda wdaVar = uj8Var.c;
        if (xvbVar.p()) {
            return uj8Var;
        }
        if (!Objects.equals(this.l, xvbVar) || (w17Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            wvb wvbVar = new wvb();
            for (int i = 0; i < xvbVar.o(); i++) {
                xvbVar.n(i, wvbVar);
                Object obj = wvbVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(wvbVar.a);
                    Object obj2 = wvbVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = egc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            uvb uvbVar = new uvb();
            for (int i3 = 0; i3 < xvbVar.h(); i3++) {
                xvbVar.f(i3, uvbVar, true);
                Object obj3 = uvbVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(uvbVar.b);
                    Object obj4 = uvbVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = egc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = uvbVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(uvbVar.a);
                    Object obj6 = uvbVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = egc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(wdaVar.a, hashMap);
            V(mj8Var, hashMap);
            V(mj8Var2, hashMap);
            U(wdaVar.a, hashMap2);
            U(mj8Var, hashMap2);
            U(mj8Var2, hashMap2);
            this.i = iq5.g(hashMap);
            this.j = iq5.g(hashMap2);
            this.l = xvbVar;
            w17Var = new w17(xvbVar, this.i, this.j);
            this.m = w17Var;
        }
        wda wdaVar2 = new wda(a(wdaVar.a), wdaVar.b, wdaVar.c, wdaVar.d, wdaVar.e, wdaVar.f, wdaVar.g, wdaVar.h, wdaVar.i, wdaVar.j);
        mj8 a = a(mj8Var);
        mj8 a2 = a(mj8Var2);
        p64 p64Var = uj8Var.a;
        int i6 = uj8Var.b;
        int i7 = uj8Var.f;
        yi8 yi8Var = uj8Var.g;
        int i8 = uj8Var.h;
        boolean z2 = uj8Var.i;
        int i9 = uj8Var.k;
        fkc fkcVar = uj8Var.l;
        tv6 tv6Var = uj8Var.m;
        float f = uj8Var.n;
        float f2 = uj8Var.o;
        int i10 = uj8Var.p;
        nz nzVar = uj8Var.q;
        y43 y43Var = uj8Var.r;
        jf3 jf3Var = uj8Var.s;
        int i11 = uj8Var.t;
        boolean z3 = uj8Var.u;
        boolean z4 = uj8Var.v;
        int i12 = uj8Var.w;
        boolean z5 = uj8Var.x;
        boolean z6 = uj8Var.y;
        int i13 = uj8Var.z;
        int i14 = uj8Var.A;
        tv6 tv6Var2 = uj8Var.B;
        long j = uj8Var.C;
        long j2 = uj8Var.D;
        long j3 = uj8Var.E;
        d6c d6cVar = uj8Var.F;
        a6c a6cVar2 = uj8Var.G;
        if (!w17Var.p()) {
            a6cVar = a6cVar2;
            if (wdaVar2.a.b >= w17Var.e.o()) {
                z = false;
                u0f.p(z);
                return new uj8(p64Var, i6, wdaVar2, a, a2, i7, yi8Var, i8, z2, fkcVar, w17Var, i9, tv6Var, f, f2, nzVar, i10, y43Var, jf3Var, i11, z3, z4, i12, i13, i14, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
            }
        } else {
            a6cVar = a6cVar2;
        }
        z = true;
        u0f.p(z);
        return new uj8(p64Var, i6, wdaVar2, a, a2, i7, yi8Var, i8, z2, fkcVar, w17Var, i9, tv6Var, f, f2, nzVar, i10, y43Var, jf3Var, i11, z3, z4, i12, i13, i14, z5, z6, tv6Var2, j, j2, j3, d6cVar, a6cVar);
    }

    public final void b(jm5 jm5Var, int i, int i2, u17 u17Var) {
        c(jm5Var, i, new w64(this, i2, u17Var));
    }

    public final uj8 b0(uj8 uj8Var) {
        sq5 sq5Var = uj8Var.F.a;
        ?? kpVar = new kp(4);
        kp kpVar2 = new kp(4);
        for (int i = 0; i < sq5Var.size(); i++) {
            r5c r5cVar = ((c6c) sq5Var.get(i)).b;
            String str = r5cVar.b;
            String str2 = (String) this.d.get(r5cVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = egc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            kpVar.F(r5cVar, str2);
            kpVar2.x(str, str2);
        }
        this.d = kpVar.E();
        this.e = kpVar2.d(false);
        pq5 p = sq5.p();
        for (int i3 = 0; i3 < sq5Var.size(); i3++) {
            c6c c6cVar = (c6c) sq5Var.get(i3);
            p.c(new c6c(c0(c6cVar.b), c6cVar.c, c6cVar.d, c6cVar.e));
        }
        uj8 a = uj8Var.a(new d6c(p.f()));
        a6c a6cVar = a.G;
        if (a6cVar.H.isEmpty()) {
            return a;
        }
        z5c c = a6cVar.a().c();
        tdc n = a6cVar.H.values().n();
        while (n.hasNext()) {
            x5c x5cVar = (x5c) n.next();
            c.a(new x5c(c0(x5cVar.a), x5cVar.b));
        }
        return a.d(c.b());
    }

    public final void c(jm5 jm5Var, int i, t17 t17Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            d07 d07Var = (d07) this.a.get();
            if (d07Var != null && !d07Var.i()) {
                R(new d66(this, jm5Var.asBinder(), t17Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final r5c c0(r5c r5cVar) {
        String str;
        String str2 = (String) this.d.get(r5cVar);
        if (str2 == null) {
            str2 = r5cVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = r5cVar.a;
            np4[] np4VarArr = r5cVar.d;
            if (i < i2) {
                if (np4VarArr[i].n != null) {
                    np4[] np4VarArr2 = new np4[i2];
                    for (int i3 = 0; i3 < r5cVar.a; i3++) {
                        np4 np4Var = np4VarArr[i3];
                        String str3 = np4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            mp4 a = np4Var.a();
                            a.m = str;
                            np4VarArr2[i3] = new np4(a);
                        } else {
                            np4VarArr2[i3] = np4Var;
                        }
                    }
                    return new r5c(str2, np4VarArr2);
                }
                i++;
            } else {
                return new r5c(str2, np4VarArr);
            }
        }
    }

    public final void d(jm5 jm5Var, final int i, final ada adaVar, final int i2, final u17 u17Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final d07 d07Var = (d07) this.a.get();
            if (d07Var != null && !d07Var.i()) {
                final IBinder asBinder = jm5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        wz6 wz6Var = x17.this.b;
                        cz6 M = wz6Var.M(asBinder);
                        if (M == null || !wz6Var.W(M)) {
                            return;
                        }
                        ada adaVar2 = adaVar;
                        d07 d07Var2 = d07Var;
                        int i3 = i;
                        if (adaVar2 != null) {
                            if (!wz6Var.a0(M, adaVar2)) {
                                x17.W(d07Var2, M, i3, new zda(-4));
                                return;
                            }
                        } else if (!wz6Var.Z(M, i2)) {
                            x17.W(d07Var2, M, i3, new zda(-4));
                            return;
                        }
                        u17Var.l(d07Var2, M, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(cz6 cz6Var, yj8 yj8Var, int i) {
        if (yj8Var.m0(17)) {
            wz6 wz6Var = this.b;
            if (!wz6Var.Y(cz6Var, 17) && wz6Var.Y(cz6Var, 16)) {
                return yj8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        jm5 jm5Var;
        Bundle bundle;
        boolean z;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        switch (i) {
            case 3002:
                jm5 a = lr6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new t64(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                jm5 a2 = lr6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new yd(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                jm5 a3 = lr6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new wd6((byte) 22)));
                    return true;
                }
                break;
            case 3005:
                jm5 a4 = lr6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new wd6((byte) 26)));
                    return true;
                }
                break;
            case 3006:
                jm5 a5 = lr6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new v64((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(lr6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) nte.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                jm5 a6 = lr6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new m17(new yo6(new l02(bundle2, readLong, (byte) 9), new j17((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(lr6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) nte.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(lr6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(lr6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                jm5 a7 = lr6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new m17(new yo6(new lf(readStrongBinder, readInt9, readLong2, (byte) 5), new j17((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                jm5 a8 = lr6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new v64((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                jm5 a9 = lr6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        zda a10 = zda.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            d07 d07Var = (d07) this.a.get();
                            if (d07Var != null && !d07Var.i()) {
                                R(new d66(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                jm5 a11 = lr6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                d07 d07Var2 = (d07) weakReference.get();
                if (a11 != null && bundle4 != null && d07Var2 != null) {
                    try {
                        Context context = d07Var2.f;
                        ft2 a12 = ft2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            xjd.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            h3f.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            w07 w07Var = new w07(str, callingPid, callingUid);
                            boolean H0 = rq9.G0(context).H0(w07Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            cz6 cz6Var = new cz6(w07Var, i3, i4, H0, new q17(a11, i4), a12.e);
                            d07 d07Var3 = (d07) weakReference.get();
                            if (d07Var3 != null && !d07Var3.i()) {
                                this.c.add(cz6Var);
                                egc.X(d07Var3.l, new t07(this, d07Var3, cz6Var, a11, (byte) 2));
                            } else {
                                h3f.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    h3f.a(a11);
                    break;
                }
                break;
            case 3016:
                jm5 a13 = lr6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) nte.a(parcel, creator), (Bundle) nte.a(parcel, creator), false);
                return true;
            case 3017:
                jm5 a14 = lr6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new yd(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                jm5 a15 = lr6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new v64((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                jm5 a16 = lr6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new fp6(new f17(this, readInt17, (byte) 4), (byte) 5));
                    return true;
                }
                break;
            case 3020:
                jm5 a17 = lr6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new fp6(new c17(this, readInt19, readInt20), (byte) 5));
                    return true;
                }
                break;
            case 3021:
                jm5 a18 = lr6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new j17((byte) 5)));
                    return true;
                }
                break;
            case 3022:
                jm5 a19 = lr6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new ml0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                jm5 a20 = lr6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new xt2() {
                        @Override
                        public final void accept(Object obj) {
                            ((yj8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                jm5 a21 = lr6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new t17(this) {
                        public final x17 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(cz6 cz6Var2, int i5) {
                            byte b = r2;
                            x17 x17Var = this.b;
                            switch (b) {
                                case 0:
                                    x17Var.S(cz6Var2, i5, 11, x17.X(new j17((byte) 8)));
                                    return;
                                case 1:
                                    x17Var.Q(cz6Var2, i5);
                                    return;
                                case 2:
                                    x17Var.S(cz6Var2, i5, 3, x17.X(new j17((byte) 13)));
                                    return;
                                case 3:
                                    x17Var.S(cz6Var2, i5, 12, x17.X(new j17((byte) 11)));
                                    return;
                                case 4:
                                    x17Var.S(cz6Var2, i5, 1, x17.X(new j17((byte) 7)));
                                    return;
                                case 5:
                                    x17Var.S(cz6Var2, i5, 9, x17.X(new j17((byte) 12)));
                                    return;
                                default:
                                    x17Var.S(cz6Var2, i5, 7, x17.X(new j17((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                jm5 a22 = lr6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new t17(this) {
                        public final x17 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(cz6 cz6Var2, int i5) {
                            byte b = r2;
                            x17 x17Var = this.b;
                            switch (b) {
                                case 0:
                                    x17Var.S(cz6Var2, i5, 11, x17.X(new j17((byte) 8)));
                                    return;
                                case 1:
                                    x17Var.Q(cz6Var2, i5);
                                    return;
                                case 2:
                                    x17Var.S(cz6Var2, i5, 3, x17.X(new j17((byte) 13)));
                                    return;
                                case 3:
                                    x17Var.S(cz6Var2, i5, 12, x17.X(new j17((byte) 11)));
                                    return;
                                case 4:
                                    x17Var.S(cz6Var2, i5, 1, x17.X(new j17((byte) 7)));
                                    return;
                                case 5:
                                    x17Var.S(cz6Var2, i5, 9, x17.X(new j17((byte) 12)));
                                    return;
                                default:
                                    x17Var.S(cz6Var2, i5, 7, x17.X(new j17((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                jm5 a23 = lr6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new j17((byte) 3)));
                    return true;
                }
                break;
            case 3027:
                jm5 a24 = lr6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new fp6(new yi8(bundle5.getFloat(yi8.e, 1.0f), bundle5.getFloat(yi8.f, 1.0f)), (byte) 4)));
                        break;
                    } catch (RuntimeException e3) {
                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                jm5 a25 = lr6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new t64(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                jm5 a26 = lr6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new m17(new yo6(new u17() {
                        @Override
                        public final Object l(d07 d07Var4, cz6 cz6Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return d07Var4.k(cz6Var2, sq5.u(lv6.a(cz6Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return zre.b(e4);
                                    }
                                case 1:
                                    try {
                                        return d07Var4.k(cz6Var2, sq5.u(lv6.a(cz6Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return zre.b(e5);
                                    }
                                case 2:
                                    try {
                                        return d07Var4.k(cz6Var2, sq5.u(lv6.a(cz6Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return zre.b(e6);
                                    }
                                default:
                                    try {
                                        tv6 b2 = tv6.b(cz6Var2.c, bundle7);
                                        d07Var4.t();
                                        d07Var4.t.j0(b2);
                                        return zre.c(new zda(0));
                                    } catch (RuntimeException e7) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return zre.b(e7);
                                    }
                            }
                        }
                    }, new wd6((byte) 28), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                jm5 a27 = lr6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new m17(new yo6(new u17() {
                        @Override
                        public final Object l(d07 d07Var4, cz6 cz6Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return d07Var4.k(cz6Var2, sq5.u(lv6.a(cz6Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return zre.b(e4);
                                    }
                                case 1:
                                    try {
                                        return d07Var4.k(cz6Var2, sq5.u(lv6.a(cz6Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return zre.b(e5);
                                    }
                                case 2:
                                    try {
                                        return d07Var4.k(cz6Var2, sq5.u(lv6.a(cz6Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return zre.b(e6);
                                    }
                                default:
                                    try {
                                        tv6 b2 = tv6.b(cz6Var2.c, bundle72);
                                        d07Var4.t();
                                        d07Var4.t.j0(b2);
                                        return zre.c(new zda(0));
                                    } catch (RuntimeException e7) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return zre.b(e7);
                                    }
                            }
                        }
                    }, new f17(this, readInt36, (byte) 1), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                jm5 a28 = lr6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new m17(new yo6(new u17() {
                        @Override
                        public final Object l(d07 d07Var4, cz6 cz6Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        sq5 a29 = g31.a(iBinder);
                                        pq5 p = sq5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(lv6.a(cz6Var2.c, bundle8));
                                            i6++;
                                        }
                                        return d07Var4.k(cz6Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return zre.b(e4);
                                    }
                                case 1:
                                    try {
                                        sq5 a30 = g31.a(iBinder);
                                        pq5 p2 = sq5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(lv6.a(cz6Var2.c, bundle9));
                                            i6++;
                                        }
                                        return d07Var4.k(cz6Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return zre.b(e5);
                                    }
                                default:
                                    try {
                                        sq5 a31 = g31.a(iBinder);
                                        pq5 p3 = sq5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(lv6.a(cz6Var2.c, bundle10));
                                            i6++;
                                        }
                                        return d07Var4.k(cz6Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return zre.b(e6);
                                    }
                            }
                        }
                    }, new wd6((byte) 27), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                jm5 a29 = lr6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new m17(new yo6(new u17() {
                        @Override
                        public final Object l(d07 d07Var4, cz6 cz6Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        sq5 a292 = g31.a(iBinder);
                                        pq5 p = sq5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(lv6.a(cz6Var2.c, bundle8));
                                            i6++;
                                        }
                                        return d07Var4.k(cz6Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return zre.b(e4);
                                    }
                                case 1:
                                    try {
                                        sq5 a30 = g31.a(iBinder);
                                        pq5 p2 = sq5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(lv6.a(cz6Var2.c, bundle9));
                                            i6++;
                                        }
                                        return d07Var4.k(cz6Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return zre.b(e5);
                                    }
                                default:
                                    try {
                                        sq5 a31 = g31.a(iBinder);
                                        pq5 p3 = sq5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(lv6.a(cz6Var2.c, bundle10));
                                            i6++;
                                        }
                                        return d07Var4.k(cz6Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return zre.b(e6);
                                    }
                            }
                        }
                    }, new f17(this, readInt39, (byte) 3), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                jm5 a30 = lr6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new m17(new u17() {
                        @Override
                        public final Object l(d07 d07Var4, cz6 cz6Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return d07Var4.k(cz6Var2, sq5.u(lv6.a(cz6Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return zre.b(e4);
                                    }
                                case 1:
                                    try {
                                        return d07Var4.k(cz6Var2, sq5.u(lv6.a(cz6Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return zre.b(e5);
                                    }
                                case 2:
                                    try {
                                        return d07Var4.k(cz6Var2, sq5.u(lv6.a(cz6Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return zre.b(e6);
                                    }
                                default:
                                    try {
                                        tv6 b2 = tv6.b(cz6Var2.c, bundle72);
                                        d07Var4.t();
                                        d07Var4.t.j0(b2);
                                        return zre.c(new zda(0));
                                    } catch (RuntimeException e7) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return zre.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                jm5 a31 = lr6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new t17(this) {
                        public final x17 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(cz6 cz6Var2, int i5) {
                            byte b = r2;
                            x17 x17Var = this.b;
                            switch (b) {
                                case 0:
                                    x17Var.S(cz6Var2, i5, 11, x17.X(new j17((byte) 8)));
                                    return;
                                case 1:
                                    x17Var.Q(cz6Var2, i5);
                                    return;
                                case 2:
                                    x17Var.S(cz6Var2, i5, 3, x17.X(new j17((byte) 13)));
                                    return;
                                case 3:
                                    x17Var.S(cz6Var2, i5, 12, x17.X(new j17((byte) 11)));
                                    return;
                                case 4:
                                    x17Var.S(cz6Var2, i5, 1, x17.X(new j17((byte) 7)));
                                    return;
                                case 5:
                                    x17Var.S(cz6Var2, i5, 9, x17.X(new j17((byte) 12)));
                                    return;
                                default:
                                    x17Var.S(cz6Var2, i5, 7, x17.X(new j17((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                jm5 a32 = lr6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        d07 d07Var4 = (d07) this.a.get();
                        if (d07Var4 != null && !d07Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final x17 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    x17 x17Var = this.b;
                                    switch (b) {
                                        case 0:
                                            wz6 wz6Var = x17Var.b;
                                            wz6Var.B0();
                                            cz6 M = wz6Var.M(iBinder);
                                            if (M != null) {
                                                wz6Var.g0(M);
                                                return;
                                            }
                                            return;
                                        default:
                                            wz6 wz6Var2 = x17Var.b;
                                            cz6 M2 = wz6Var2.M(iBinder);
                                            if (M2 != null) {
                                                wz6Var2.E(M2);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        return true;
                    } finally {
                    }
                }
                break;
            case 3036:
                jm5 a33 = lr6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new j17((byte) 2)));
                    return true;
                }
                break;
            case 3037:
                jm5 a34 = lr6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new fp6(new f17(this, readInt44, (byte) 0), (byte) 5));
                    return true;
                }
                break;
            case 3038:
                jm5 a35 = lr6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new g40((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                jm5 a36 = lr6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new fp6(new lf(this, readInt47, readLong4, (byte) 4), (byte) 5));
                    return true;
                }
                break;
            case 3040:
                jm5 a37 = lr6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new t17(this) {
                        public final x17 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(cz6 cz6Var2, int i5) {
                            byte b = r2;
                            x17 x17Var = this.b;
                            switch (b) {
                                case 0:
                                    x17Var.S(cz6Var2, i5, 11, x17.X(new j17((byte) 8)));
                                    return;
                                case 1:
                                    x17Var.Q(cz6Var2, i5);
                                    return;
                                case 2:
                                    x17Var.S(cz6Var2, i5, 3, x17.X(new j17((byte) 13)));
                                    return;
                                case 3:
                                    x17Var.S(cz6Var2, i5, 12, x17.X(new j17((byte) 11)));
                                    return;
                                case 4:
                                    x17Var.S(cz6Var2, i5, 1, x17.X(new j17((byte) 7)));
                                    return;
                                case 5:
                                    x17Var.S(cz6Var2, i5, 9, x17.X(new j17((byte) 12)));
                                    return;
                                default:
                                    x17Var.S(cz6Var2, i5, 7, x17.X(new j17((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                jm5 a38 = lr6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new t17(this) {
                        public final x17 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(cz6 cz6Var2, int i5) {
                            byte b = r2;
                            x17 x17Var = this.b;
                            switch (b) {
                                case 0:
                                    x17Var.S(cz6Var2, i5, 11, x17.X(new j17((byte) 8)));
                                    return;
                                case 1:
                                    x17Var.Q(cz6Var2, i5);
                                    return;
                                case 2:
                                    x17Var.S(cz6Var2, i5, 3, x17.X(new j17((byte) 13)));
                                    return;
                                case 3:
                                    x17Var.S(cz6Var2, i5, 12, x17.X(new j17((byte) 11)));
                                    return;
                                case 4:
                                    x17Var.S(cz6Var2, i5, 1, x17.X(new j17((byte) 7)));
                                    return;
                                case 5:
                                    x17Var.S(cz6Var2, i5, 9, x17.X(new j17((byte) 12)));
                                    return;
                                default:
                                    x17Var.S(cz6Var2, i5, 7, x17.X(new j17((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                jm5 a39 = lr6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new wd6((byte) 23)));
                    return true;
                }
                break;
            case 3043:
                jm5 a40 = lr6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new wd6((byte) 20)));
                    return true;
                }
                break;
            case 3044:
                jm5 a41 = lr6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) nte.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new yo6(this, surface, (byte) 3)));
                    return true;
                }
                break;
            case 3045:
                jm5 a42 = lr6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        d07 d07Var5 = (d07) this.a.get();
                        if (d07Var5 != null && !d07Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final x17 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    x17 x17Var = this.b;
                                    switch (b) {
                                        case 0:
                                            wz6 wz6Var = x17Var.b;
                                            wz6Var.B0();
                                            cz6 M = wz6Var.M(iBinder);
                                            if (M != null) {
                                                wz6Var.g0(M);
                                                return;
                                            }
                                            return;
                                        default:
                                            wz6 wz6Var2 = x17Var.b;
                                            cz6 M2 = wz6Var2.M(iBinder);
                                            if (M2 != null) {
                                                wz6Var2.E(M2);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        return true;
                    } finally {
                    }
                }
                break;
            case 3046:
                jm5 a43 = lr6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new t17(this) {
                        public final x17 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(cz6 cz6Var2, int i5) {
                            byte b = r2;
                            x17 x17Var = this.b;
                            switch (b) {
                                case 0:
                                    x17Var.S(cz6Var2, i5, 11, x17.X(new j17((byte) 8)));
                                    return;
                                case 1:
                                    x17Var.Q(cz6Var2, i5);
                                    return;
                                case 2:
                                    x17Var.S(cz6Var2, i5, 3, x17.X(new j17((byte) 13)));
                                    return;
                                case 3:
                                    x17Var.S(cz6Var2, i5, 12, x17.X(new j17((byte) 11)));
                                    return;
                                case 4:
                                    x17Var.S(cz6Var2, i5, 1, x17.X(new j17((byte) 7)));
                                    return;
                                case 5:
                                    x17Var.S(cz6Var2, i5, 9, x17.X(new j17((byte) 12)));
                                    return;
                                default:
                                    x17Var.S(cz6Var2, i5, 7, x17.X(new j17((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                jm5 a44 = lr6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new t17(this) {
                        public final x17 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(cz6 cz6Var2, int i5) {
                            byte b = r2;
                            x17 x17Var = this.b;
                            switch (b) {
                                case 0:
                                    x17Var.S(cz6Var2, i5, 11, x17.X(new j17((byte) 8)));
                                    return;
                                case 1:
                                    x17Var.Q(cz6Var2, i5);
                                    return;
                                case 2:
                                    x17Var.S(cz6Var2, i5, 3, x17.X(new j17((byte) 13)));
                                    return;
                                case 3:
                                    x17Var.S(cz6Var2, i5, 12, x17.X(new j17((byte) 11)));
                                    return;
                                case 4:
                                    x17Var.S(cz6Var2, i5, 1, x17.X(new j17((byte) 7)));
                                    return;
                                case 5:
                                    x17Var.S(cz6Var2, i5, 9, x17.X(new j17((byte) 12)));
                                    return;
                                default:
                                    x17Var.S(cz6Var2, i5, 7, x17.X(new j17((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                jm5 a45 = lr6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new yo6(this, a6c.b(bundle9), (byte) 2)));
                        break;
                    } catch (RuntimeException e4) {
                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                jm5 a46 = lr6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        xjd.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new m17(new wd6(readString, g69.a(bundle10)), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            xjd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                jm5 a47 = lr6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new m17(new j17(g69.a(bundle11), (byte) 14), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                jm5 a48 = lr6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new ml0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                jm5 a49 = lr6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new yd(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                jm5 a50 = lr6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new yd(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                jm5 a51 = lr6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new xt2() {
                        @Override
                        public final void accept(Object obj) {
                            ((yj8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                jm5 a52 = lr6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new m17(new yo6(new u17() {
                        @Override
                        public final Object l(d07 d07Var42, cz6 cz6Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return d07Var42.k(cz6Var2, sq5.u(lv6.a(cz6Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return zre.b(e42);
                                    }
                                case 1:
                                    try {
                                        return d07Var42.k(cz6Var2, sq5.u(lv6.a(cz6Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return zre.b(e52);
                                    }
                                case 2:
                                    try {
                                        return d07Var42.k(cz6Var2, sq5.u(lv6.a(cz6Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return zre.b(e62);
                                    }
                                default:
                                    try {
                                        tv6 b2 = tv6.b(cz6Var2.c, bundle72);
                                        d07Var42.t();
                                        d07Var42.t.j0(b2);
                                        return zre.c(new zda(0));
                                    } catch (RuntimeException e7) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return zre.b(e7);
                                    }
                            }
                        }
                    }, new f17(this, readInt68, (byte) 2), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                jm5 a53 = lr6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new m17(new yo6(new u17() {
                        @Override
                        public final Object l(d07 d07Var42, cz6 cz6Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        sq5 a292 = g31.a(iBinder);
                                        pq5 p = sq5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(lv6.a(cz6Var2.c, bundle82));
                                            i6++;
                                        }
                                        return d07Var42.k(cz6Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return zre.b(e42);
                                    }
                                case 1:
                                    try {
                                        sq5 a302 = g31.a(iBinder);
                                        pq5 p2 = sq5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(lv6.a(cz6Var2.c, bundle92));
                                            i6++;
                                        }
                                        return d07Var42.k(cz6Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return zre.b(e52);
                                    }
                                default:
                                    try {
                                        sq5 a312 = g31.a(iBinder);
                                        pq5 p3 = sq5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(lv6.a(cz6Var2.c, bundle102));
                                            i6++;
                                        }
                                        return d07Var42.k(cz6Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return zre.b(e62);
                                    }
                            }
                        }
                    }, new c17(this, readInt70, readInt71), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                jm5 a54 = lr6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new u41((byte) 10, nz.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                jm5 a55 = lr6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new wd6((byte) 19)));
                    return true;
                }
                break;
            case 3059:
                jm5 a56 = lr6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new j17((byte) 0)));
                    return true;
                }
                break;
            case 3060:
                jm5 a57 = lr6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) nte.a(parcel, creator2);
                Bundle bundle15 = (Bundle) nte.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    jm5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    jm5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(jm5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                jm5 a58 = lr6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) nte.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new fz0(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                jm5 a59 = lr6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new c17(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                nv6 nv6Var = null;
                switch (i) {
                    case 4001:
                        jm5 a60 = lr6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    nv6Var = nv6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    xjd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new m17(new j17(nv6Var, (byte) 1), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        jm5 a61 = lr6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                xjd.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new m17(new wd6(readString2, (byte) 24), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        jm5 a62 = lr6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                xjd.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                xjd.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                xjd.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        nv6Var = nv6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new m17(new wd6(readString3, readInt85, readInt86, nv6Var, (byte) 18), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        jm5 a63 = lr6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                xjd.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        nv6Var = nv6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new m17(new j17(readString4, nv6Var, (byte) 6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        jm5 a64 = lr6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                xjd.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                xjd.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                xjd.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        nv6Var = nv6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new m17(new wd6(readString5, readInt89, readInt90, nv6Var, (byte) 29), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        jm5 a65 = lr6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) nte.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                xjd.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        nv6Var = nv6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        xjd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new m17(new j17(readString6, nv6Var, (byte) 4), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        jm5 a66 = lr6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                xjd.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new m17(new wd6(readString7, (byte) 17), (byte) 0));
                            return true;
                        }
                        break;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
        }
        return true;
    }

    @Override
    public final IBinder asBinder() {
        return this;
    }
}
