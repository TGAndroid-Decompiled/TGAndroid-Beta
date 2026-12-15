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
public final class w57 extends Binder implements IInterface {
    public final WeakReference a;
    public final v37 b;
    public final CopyOnWriteArraySet c;
    public hi9 d;
    public ni9 e;
    public int f;
    public ou5 i;
    public ou5 j;
    public int k;
    public h2c l;
    public v57 m;
    public u57 n;

    public w57(d47 d47Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(d47Var);
        this.b = new v37(d47Var);
        this.c = new CopyOnWriteArraySet();
        hi9 hi9Var = hi9.r;
        this.d = hi9Var;
        this.e = ni9.h;
        this.i = hi9Var;
        this.j = hi9Var;
        this.k = 0;
    }

    public static void W(d47 d47Var, a37 a37Var, int i, mja mjaVar) {
        try {
            z27 z27Var = a37Var.e;
            z27Var.getClass();
            z27Var.g(i, mjaVar);
            d47Var.c.a(true, true);
        } catch (RemoteException e) {
            jqd.g("MediaSessionStub", "Failed to send result to controller " + a37Var, e);
        }
    }

    public static ts6 X(ew2 ew2Var) {
        return new ts6(new ts6(ew2Var, (byte) 7), (byte) 6);
    }

    public static ne6 e(d47 d47Var, a37 a37Var, int i, t57 t57Var, ew2 ew2Var) {
        if (d47Var.i()) {
            return mu5.b;
        }
        ne6 ne6Var = (ne6) t57Var.k(d47Var, a37Var, i);
        ?? obj = new Object();
        ne6Var.b(new x37(d47Var, obj, ew2Var, ne6Var, (byte) 4), lr3.a);
        return obj;
    }

    public final void P(pq5 pq5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        mia miaVar;
        Bundle o = nmc.o(bundle2);
        if (pq5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(mia.h, 0);
                if (i2 != 0) {
                    miaVar = new mia(i2);
                } else {
                    String string = bundle.getString(mia.i);
                    string.getClass();
                    Bundle o2 = nmc.o(bundle.getBundle(mia.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    miaVar = new mia(string, o2);
                }
                if (np2.i(miaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        d47 d47Var = (d47) this.a.get();
                        if (d47Var != null && !d47Var.i()) {
                            R(new of(this, pq5Var.asBinder(), miaVar, d47Var, i, pq5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(pq5Var, i, miaVar, 0, new l57(new gi6(z, miaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                jqd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(a37 a37Var, int i) {
        S(a37Var, i, 1, X(new gt6(this, a37Var, (byte) 7)));
    }

    public final void R(Runnable runnable) {
        d47 d47Var = (d47) this.a.get();
        if (d47Var != null) {
            nmc.X(d47Var.l, runnable);
        }
    }

    public final void S(final a37 a37Var, final int i, int i2, final t57 t57Var) {
        boolean z;
        WeakReference weakReference = this.a;
        d47 d47Var = (d47) weakReference.get();
        if (d47Var != null) {
            if (Looper.myLooper() == d47Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            k7f.p(z);
        }
        final d47 d47Var2 = (d47) weakReference.get();
        if (d47Var2 != null && !d47Var2.i()) {
            v37 v37Var = this.b;
            if (v37Var.X(a37Var)) {
                if (!v37Var.Z(a37Var, i2)) {
                    W(d47Var2, a37Var, i, new mja(-4));
                    return;
                }
                suf sufVar = d47Var2.e;
                d47Var2.q(a37Var);
                sufVar.getClass();
                if (i2 == 27) {
                    t57Var.k(d47Var2, a37Var, i);
                    v37Var.g(a37Var, i2, new Object());
                    return;
                }
                v37Var.g(a37Var, i2, new jv2() {
                    @Override
                    public final ne6 run() {
                        return (ne6) t57.this.k(d47Var2, a37Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        v37 v37Var = this.b;
        ((WeakReference) v37Var.d).clear();
        yu5 L = v37Var.L();
        int size = L.size();
        int i = 0;
        while (i < size) {
            Object obj = L.get(i);
            i++;
            a37 a37Var = (a37) obj;
            v37Var.g0(a37Var);
            z27 z27Var = a37Var.e;
            if (z27Var != null) {
                z27Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            z27 z27Var2 = ((a37) it.next()).e;
            if (z27Var2 != null) {
                z27Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(wo8 wo8Var, HashMap hashMap) {
        String str;
        Object obj = wo8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(wo8 wo8Var, HashMap hashMap) {
        String str;
        Object obj = wo8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(pq5 pq5Var, int i, Bundle bundle, boolean z) {
        if (pq5Var != null && bundle != null) {
            b(pq5Var, i, 31, new l57(new gt6(new c61((byte) 9, bundle, z), new i57((byte) 11), (byte) 5), (byte) 1));
        }
    }

    public final void Z(pq5 pq5Var, int i, IBinder iBinder, boolean z) {
        if (pq5Var != null && iBinder != null) {
            b(pq5Var, i, 20, new l57(new gt6(new c61((byte) 11, iBinder, z), new i57((byte) 11), (byte) 5), (byte) 1));
        }
    }

    public final wo8 a(wo8 wo8Var) {
        Object obj;
        Object obj2 = wo8Var.a;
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
        int i = wo8Var.b;
        Object obj3 = obj;
        kz6 kz6Var = wo8Var.c;
        Object obj4 = wo8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new wo8(obj2, i, kz6Var, obj3, wo8Var.e, wo8Var.f, wo8Var.g, wo8Var.h, wo8Var.i);
    }

    public final ep8 a0(ep8 ep8Var) {
        v57 v57Var;
        icc iccVar;
        boolean z;
        h2c h2cVar = ep8Var.j;
        wo8 wo8Var = ep8Var.d;
        wo8 wo8Var2 = ep8Var.e;
        ija ijaVar = ep8Var.c;
        if (h2cVar.p()) {
            return ep8Var;
        }
        if (!Objects.equals(this.l, h2cVar) || (v57Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            g2c g2cVar = new g2c();
            for (int i = 0; i < h2cVar.o(); i++) {
                h2cVar.n(i, g2cVar);
                Object obj = g2cVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(g2cVar.a);
                    Object obj2 = g2cVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = nmc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            e2c e2cVar = new e2c();
            for (int i3 = 0; i3 < h2cVar.h(); i3++) {
                h2cVar.f(i3, e2cVar, true);
                Object obj3 = e2cVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(e2cVar.b);
                    Object obj4 = e2cVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = nmc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = e2cVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(e2cVar.a);
                    Object obj6 = e2cVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = nmc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(ijaVar.a, hashMap);
            V(wo8Var, hashMap);
            V(wo8Var2, hashMap);
            U(ijaVar.a, hashMap2);
            U(wo8Var, hashMap2);
            U(wo8Var2, hashMap2);
            this.i = ou5.g(hashMap);
            this.j = ou5.g(hashMap2);
            this.l = h2cVar;
            v57Var = new v57(h2cVar, this.i, this.j);
            this.m = v57Var;
        }
        ija ijaVar2 = new ija(a(ijaVar.a), ijaVar.b, ijaVar.c, ijaVar.d, ijaVar.e, ijaVar.f, ijaVar.g, ijaVar.h, ijaVar.i, ijaVar.j);
        wo8 a = a(wo8Var);
        wo8 a2 = a(wo8Var2);
        c94 c94Var = ep8Var.a;
        int i6 = ep8Var.b;
        int i7 = ep8Var.f;
        io8 io8Var = ep8Var.g;
        int i8 = ep8Var.h;
        boolean z2 = ep8Var.i;
        int i9 = ep8Var.k;
        qqc qqcVar = ep8Var.l;
        sz6 sz6Var = ep8Var.m;
        float f = ep8Var.n;
        float f2 = ep8Var.o;
        int i10 = ep8Var.p;
        y00 y00Var = ep8Var.q;
        i73 i73Var = ep8Var.r;
        rh3 rh3Var = ep8Var.s;
        int i11 = ep8Var.t;
        boolean z3 = ep8Var.u;
        boolean z4 = ep8Var.v;
        int i12 = ep8Var.w;
        boolean z5 = ep8Var.x;
        boolean z6 = ep8Var.y;
        int i13 = ep8Var.z;
        int i14 = ep8Var.A;
        sz6 sz6Var2 = ep8Var.B;
        long j = ep8Var.C;
        long j2 = ep8Var.D;
        long j3 = ep8Var.E;
        lcc lccVar = ep8Var.F;
        icc iccVar2 = ep8Var.G;
        if (!v57Var.p()) {
            iccVar = iccVar2;
            if (ijaVar2.a.b >= v57Var.e.o()) {
                z = false;
                k7f.p(z);
                return new ep8(c94Var, i6, ijaVar2, a, a2, i7, io8Var, i8, z2, qqcVar, v57Var, i9, sz6Var, f, f2, y00Var, i10, i73Var, rh3Var, i11, z3, z4, i12, i13, i14, z5, z6, sz6Var2, j, j2, j3, lccVar, iccVar);
            }
        } else {
            iccVar = iccVar2;
        }
        z = true;
        k7f.p(z);
        return new ep8(c94Var, i6, ijaVar2, a, a2, i7, io8Var, i8, z2, qqcVar, v57Var, i9, sz6Var, f, f2, y00Var, i10, i73Var, rh3Var, i11, z3, z4, i12, i13, i14, z5, z6, sz6Var2, j, j2, j3, lccVar, iccVar);
    }

    public final void b(pq5 pq5Var, int i, int i2, t57 t57Var) {
        c(pq5Var, i, new j94(this, i2, t57Var));
    }

    public final ep8 b0(ep8 ep8Var) {
        yu5 yu5Var = ep8Var.F.a;
        ?? kqVar = new kq(4);
        kq kqVar2 = new kq(4);
        for (int i = 0; i < yu5Var.size(); i++) {
            zbc zbcVar = ((kcc) yu5Var.get(i)).b;
            String str = zbcVar.b;
            String str2 = (String) this.d.get(zbcVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = nmc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            kqVar.D(zbcVar, str2);
            kqVar2.w(str, str2);
        }
        this.d = kqVar.C();
        this.e = kqVar2.e(false);
        vu5 p = yu5.p();
        for (int i3 = 0; i3 < yu5Var.size(); i3++) {
            kcc kccVar = (kcc) yu5Var.get(i3);
            p.c(new kcc(c0(kccVar.b), kccVar.c, kccVar.d, kccVar.e));
        }
        ep8 a = ep8Var.a(new lcc(p.f()));
        icc iccVar = a.G;
        if (iccVar.H.isEmpty()) {
            return a;
        }
        hcc c = iccVar.a().c();
        bkc n = iccVar.H.values().n();
        while (n.hasNext()) {
            fcc fccVar = (fcc) n.next();
            c.a(new fcc(c0(fccVar.a), fccVar.b));
        }
        return a.d(c.b());
    }

    public final void c(pq5 pq5Var, int i, s57 s57Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            d47 d47Var = (d47) this.a.get();
            if (d47Var != null && !d47Var.i()) {
                R(new na6(this, pq5Var.asBinder(), s57Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final zbc c0(zbc zbcVar) {
        String str;
        String str2 = (String) this.d.get(zbcVar);
        if (str2 == null) {
            str2 = zbcVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = zbcVar.a;
            hs4[] hs4VarArr = zbcVar.d;
            if (i < i2) {
                if (hs4VarArr[i].n != null) {
                    hs4[] hs4VarArr2 = new hs4[i2];
                    for (int i3 = 0; i3 < zbcVar.a; i3++) {
                        hs4 hs4Var = hs4VarArr[i3];
                        String str3 = hs4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            gs4 a = hs4Var.a();
                            a.m = str;
                            hs4VarArr2[i3] = new hs4(a);
                        } else {
                            hs4VarArr2[i3] = hs4Var;
                        }
                    }
                    return new zbc(str2, hs4VarArr2);
                }
                i++;
            } else {
                return new zbc(str2, hs4VarArr);
            }
        }
    }

    public final void d(pq5 pq5Var, final int i, final mia miaVar, final int i2, final t57 t57Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final d47 d47Var = (d47) this.a.get();
            if (d47Var != null && !d47Var.i()) {
                final IBinder asBinder = pq5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        v37 v37Var = w57.this.b;
                        a37 M = v37Var.M(asBinder);
                        if (M == null || !v37Var.X(M)) {
                            return;
                        }
                        mia miaVar2 = miaVar;
                        d47 d47Var2 = d47Var;
                        int i3 = i;
                        if (miaVar2 != null) {
                            if (!v37Var.b0(M, miaVar2)) {
                                w57.W(d47Var2, M, i3, new mja(-4));
                                return;
                            }
                        } else if (!v37Var.a0(M, i2)) {
                            w57.W(d47Var2, M, i3, new mja(-4));
                            return;
                        }
                        t57Var.k(d47Var2, M, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(a37 a37Var, ip8 ip8Var, int i) {
        if (ip8Var.m0(17)) {
            v37 v37Var = this.b;
            if (!v37Var.Z(a37Var, 17) && v37Var.Z(a37Var, 16)) {
                return ip8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        pq5 pq5Var;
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
                pq5 a = kv6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new g94(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                pq5 a2 = kv6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new te(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                pq5 a3 = kv6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new gi6((byte) 23)));
                    return true;
                }
                break;
            case 3005:
                pq5 a4 = kv6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new gi6((byte) 27)));
                    return true;
                }
                break;
            case 3006:
                pq5 a5 = kv6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new i94((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(kv6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) j0f.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                pq5 a6 = kv6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new l57(new gt6(new m12(bundle2, readLong, (byte) 9), new i57((byte) 11), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(kv6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) j0f.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(kv6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(kv6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                pq5 a7 = kv6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new l57(new gt6(new fg(readStrongBinder, readInt9, readLong2, (byte) 5), new i57((byte) 11), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                pq5 a8 = kv6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new i94((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                pq5 a9 = kv6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        mja a10 = mja.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            d47 d47Var = (d47) this.a.get();
                            if (d47Var != null && !d47Var.i()) {
                                R(new na6(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                pq5 a11 = kv6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                d47 d47Var2 = (d47) weakReference.get();
                if (a11 != null && bundle4 != null && d47Var2 != null) {
                    try {
                        Context context = d47Var2.f;
                        lv2 a12 = lv2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            jqd.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            y9f.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            v47 v47Var = new v47(str, callingPid, callingUid);
                            boolean F = yv9.C(context).F(v47Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            a37 a37Var = new a37(v47Var, i3, i4, F, new p57(a11, i4), a12.e);
                            d47 d47Var3 = (d47) weakReference.get();
                            if (d47Var3 != null && !d47Var3.i()) {
                                this.c.add(a37Var);
                                nmc.X(d47Var3.l, new x37(this, d47Var3, a37Var, a11));
                            } else {
                                y9f.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    y9f.a(a11);
                    break;
                }
                break;
            case 3016:
                pq5 a13 = kv6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) j0f.a(parcel, creator), (Bundle) j0f.a(parcel, creator), false);
                return true;
            case 3017:
                pq5 a14 = kv6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new te(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                pq5 a15 = kv6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new i94((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                pq5 a16 = kv6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new ts6(new e57(this, readInt17, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3020:
                pq5 a17 = kv6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new ts6(new b57(this, readInt19, readInt20), (byte) 6));
                    return true;
                }
                break;
            case 3021:
                pq5 a18 = kv6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new i57((byte) 6)));
                    return true;
                }
                break;
            case 3022:
                pq5 a19 = kv6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new vm0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                pq5 a20 = kv6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new ew2() {
                        @Override
                        public final void accept(Object obj) {
                            ((ip8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                pq5 a21 = kv6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new s57(this) {
                        public final w57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(a37 a37Var2, int i5) {
                            byte b = r2;
                            w57 w57Var = this.b;
                            switch (b) {
                                case 0:
                                    w57Var.S(a37Var2, i5, 11, w57.X(new i57((byte) 9)));
                                    return;
                                case 1:
                                    w57Var.Q(a37Var2, i5);
                                    return;
                                case 2:
                                    w57Var.S(a37Var2, i5, 3, w57.X(new i57((byte) 14)));
                                    return;
                                case 3:
                                    w57Var.S(a37Var2, i5, 12, w57.X(new i57((byte) 12)));
                                    return;
                                case 4:
                                    w57Var.S(a37Var2, i5, 1, w57.X(new i57((byte) 8)));
                                    return;
                                case 5:
                                    w57Var.S(a37Var2, i5, 9, w57.X(new i57((byte) 13)));
                                    return;
                                default:
                                    w57Var.S(a37Var2, i5, 7, w57.X(new i57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                pq5 a22 = kv6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new s57(this) {
                        public final w57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(a37 a37Var2, int i5) {
                            byte b = r2;
                            w57 w57Var = this.b;
                            switch (b) {
                                case 0:
                                    w57Var.S(a37Var2, i5, 11, w57.X(new i57((byte) 9)));
                                    return;
                                case 1:
                                    w57Var.Q(a37Var2, i5);
                                    return;
                                case 2:
                                    w57Var.S(a37Var2, i5, 3, w57.X(new i57((byte) 14)));
                                    return;
                                case 3:
                                    w57Var.S(a37Var2, i5, 12, w57.X(new i57((byte) 12)));
                                    return;
                                case 4:
                                    w57Var.S(a37Var2, i5, 1, w57.X(new i57((byte) 8)));
                                    return;
                                case 5:
                                    w57Var.S(a37Var2, i5, 9, w57.X(new i57((byte) 13)));
                                    return;
                                default:
                                    w57Var.S(a37Var2, i5, 7, w57.X(new i57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                pq5 a23 = kv6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new i57((byte) 4)));
                    return true;
                }
                break;
            case 3027:
                pq5 a24 = kv6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new ts6(new io8(bundle5.getFloat(io8.e, 1.0f), bundle5.getFloat(io8.f, 1.0f)), (byte) 5)));
                        break;
                    } catch (RuntimeException e3) {
                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                pq5 a25 = kv6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new g94(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                pq5 a26 = kv6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new l57(new gt6(new t57() {
                        @Override
                        public final Object k(d47 d47Var4, a37 a37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return d47Var4.k(a37Var2, yu5.u(kz6.a(a37Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return nye.b(e4);
                                    }
                                case 1:
                                    try {
                                        return d47Var4.k(a37Var2, yu5.u(kz6.a(a37Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return nye.b(e5);
                                    }
                                case 2:
                                    try {
                                        return d47Var4.k(a37Var2, yu5.u(kz6.a(a37Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return nye.b(e6);
                                    }
                                default:
                                    try {
                                        sz6 b2 = sz6.b(a37Var2.c, bundle7);
                                        d47Var4.t();
                                        d47Var4.t.j0(b2);
                                        return nye.c(new mja(0));
                                    } catch (RuntimeException e7) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return nye.b(e7);
                                    }
                            }
                        }
                    }, new gi6((byte) 29), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                pq5 a27 = kv6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new l57(new gt6(new t57() {
                        @Override
                        public final Object k(d47 d47Var4, a37 a37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return d47Var4.k(a37Var2, yu5.u(kz6.a(a37Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return nye.b(e4);
                                    }
                                case 1:
                                    try {
                                        return d47Var4.k(a37Var2, yu5.u(kz6.a(a37Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return nye.b(e5);
                                    }
                                case 2:
                                    try {
                                        return d47Var4.k(a37Var2, yu5.u(kz6.a(a37Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return nye.b(e6);
                                    }
                                default:
                                    try {
                                        sz6 b2 = sz6.b(a37Var2.c, bundle72);
                                        d47Var4.t();
                                        d47Var4.t.j0(b2);
                                        return nye.c(new mja(0));
                                    } catch (RuntimeException e7) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return nye.b(e7);
                                    }
                            }
                        }
                    }, new e57(this, readInt36, (byte) 1), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                pq5 a28 = kv6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new l57(new gt6(new t57() {
                        @Override
                        public final Object k(d47 d47Var4, a37 a37Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        yu5 a29 = o41.a(iBinder);
                                        vu5 p = yu5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(kz6.a(a37Var2.c, bundle8));
                                            i6++;
                                        }
                                        return d47Var4.k(a37Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return nye.b(e4);
                                    }
                                case 1:
                                    try {
                                        yu5 a30 = o41.a(iBinder);
                                        vu5 p2 = yu5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(kz6.a(a37Var2.c, bundle9));
                                            i6++;
                                        }
                                        return d47Var4.k(a37Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return nye.b(e5);
                                    }
                                default:
                                    try {
                                        yu5 a31 = o41.a(iBinder);
                                        vu5 p3 = yu5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(kz6.a(a37Var2.c, bundle10));
                                            i6++;
                                        }
                                        return d47Var4.k(a37Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return nye.b(e6);
                                    }
                            }
                        }
                    }, new gi6((byte) 28), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                pq5 a29 = kv6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new l57(new gt6(new t57() {
                        @Override
                        public final Object k(d47 d47Var4, a37 a37Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        yu5 a292 = o41.a(iBinder);
                                        vu5 p = yu5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(kz6.a(a37Var2.c, bundle8));
                                            i6++;
                                        }
                                        return d47Var4.k(a37Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return nye.b(e4);
                                    }
                                case 1:
                                    try {
                                        yu5 a30 = o41.a(iBinder);
                                        vu5 p2 = yu5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(kz6.a(a37Var2.c, bundle9));
                                            i6++;
                                        }
                                        return d47Var4.k(a37Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return nye.b(e5);
                                    }
                                default:
                                    try {
                                        yu5 a31 = o41.a(iBinder);
                                        vu5 p3 = yu5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(kz6.a(a37Var2.c, bundle10));
                                            i6++;
                                        }
                                        return d47Var4.k(a37Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return nye.b(e6);
                                    }
                            }
                        }
                    }, new e57(this, readInt39, (byte) 3), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                pq5 a30 = kv6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new l57(new t57() {
                        @Override
                        public final Object k(d47 d47Var4, a37 a37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return d47Var4.k(a37Var2, yu5.u(kz6.a(a37Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return nye.b(e4);
                                    }
                                case 1:
                                    try {
                                        return d47Var4.k(a37Var2, yu5.u(kz6.a(a37Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return nye.b(e5);
                                    }
                                case 2:
                                    try {
                                        return d47Var4.k(a37Var2, yu5.u(kz6.a(a37Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return nye.b(e6);
                                    }
                                default:
                                    try {
                                        sz6 b2 = sz6.b(a37Var2.c, bundle72);
                                        d47Var4.t();
                                        d47Var4.t.j0(b2);
                                        return nye.c(new mja(0));
                                    } catch (RuntimeException e7) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return nye.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                pq5 a31 = kv6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new s57(this) {
                        public final w57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(a37 a37Var2, int i5) {
                            byte b = r2;
                            w57 w57Var = this.b;
                            switch (b) {
                                case 0:
                                    w57Var.S(a37Var2, i5, 11, w57.X(new i57((byte) 9)));
                                    return;
                                case 1:
                                    w57Var.Q(a37Var2, i5);
                                    return;
                                case 2:
                                    w57Var.S(a37Var2, i5, 3, w57.X(new i57((byte) 14)));
                                    return;
                                case 3:
                                    w57Var.S(a37Var2, i5, 12, w57.X(new i57((byte) 12)));
                                    return;
                                case 4:
                                    w57Var.S(a37Var2, i5, 1, w57.X(new i57((byte) 8)));
                                    return;
                                case 5:
                                    w57Var.S(a37Var2, i5, 9, w57.X(new i57((byte) 13)));
                                    return;
                                default:
                                    w57Var.S(a37Var2, i5, 7, w57.X(new i57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                pq5 a32 = kv6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        d47 d47Var4 = (d47) this.a.get();
                        if (d47Var4 != null && !d47Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final w57 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    w57 w57Var = this.b;
                                    switch (b) {
                                        case 0:
                                            v37 v37Var = w57Var.b;
                                            v37Var.y0();
                                            a37 M = v37Var.M(iBinder);
                                            if (M != null) {
                                                v37Var.g0(M);
                                                return;
                                            }
                                            return;
                                        default:
                                            v37 v37Var2 = w57Var.b;
                                            a37 M2 = v37Var2.M(iBinder);
                                            if (M2 != null) {
                                                v37Var2.F(M2);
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
                pq5 a33 = kv6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new i57((byte) 3)));
                    return true;
                }
                break;
            case 3037:
                pq5 a34 = kv6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new ts6(new e57(this, readInt44, (byte) 0), (byte) 6));
                    return true;
                }
                break;
            case 3038:
                pq5 a35 = kv6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new p50((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                pq5 a36 = kv6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new ts6(new fg(this, readInt47, readLong4, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3040:
                pq5 a37 = kv6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new s57(this) {
                        public final w57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(a37 a37Var2, int i5) {
                            byte b = r2;
                            w57 w57Var = this.b;
                            switch (b) {
                                case 0:
                                    w57Var.S(a37Var2, i5, 11, w57.X(new i57((byte) 9)));
                                    return;
                                case 1:
                                    w57Var.Q(a37Var2, i5);
                                    return;
                                case 2:
                                    w57Var.S(a37Var2, i5, 3, w57.X(new i57((byte) 14)));
                                    return;
                                case 3:
                                    w57Var.S(a37Var2, i5, 12, w57.X(new i57((byte) 12)));
                                    return;
                                case 4:
                                    w57Var.S(a37Var2, i5, 1, w57.X(new i57((byte) 8)));
                                    return;
                                case 5:
                                    w57Var.S(a37Var2, i5, 9, w57.X(new i57((byte) 13)));
                                    return;
                                default:
                                    w57Var.S(a37Var2, i5, 7, w57.X(new i57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                pq5 a38 = kv6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new s57(this) {
                        public final w57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(a37 a37Var2, int i5) {
                            byte b = r2;
                            w57 w57Var = this.b;
                            switch (b) {
                                case 0:
                                    w57Var.S(a37Var2, i5, 11, w57.X(new i57((byte) 9)));
                                    return;
                                case 1:
                                    w57Var.Q(a37Var2, i5);
                                    return;
                                case 2:
                                    w57Var.S(a37Var2, i5, 3, w57.X(new i57((byte) 14)));
                                    return;
                                case 3:
                                    w57Var.S(a37Var2, i5, 12, w57.X(new i57((byte) 12)));
                                    return;
                                case 4:
                                    w57Var.S(a37Var2, i5, 1, w57.X(new i57((byte) 8)));
                                    return;
                                case 5:
                                    w57Var.S(a37Var2, i5, 9, w57.X(new i57((byte) 13)));
                                    return;
                                default:
                                    w57Var.S(a37Var2, i5, 7, w57.X(new i57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                pq5 a39 = kv6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new gi6((byte) 24)));
                    return true;
                }
                break;
            case 3043:
                pq5 a40 = kv6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new gi6((byte) 21)));
                    return true;
                }
                break;
            case 3044:
                pq5 a41 = kv6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) j0f.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new gt6(this, surface, (byte) 4)));
                    return true;
                }
                break;
            case 3045:
                pq5 a42 = kv6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        d47 d47Var5 = (d47) this.a.get();
                        if (d47Var5 != null && !d47Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final w57 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    w57 w57Var = this.b;
                                    switch (b) {
                                        case 0:
                                            v37 v37Var = w57Var.b;
                                            v37Var.y0();
                                            a37 M = v37Var.M(iBinder);
                                            if (M != null) {
                                                v37Var.g0(M);
                                                return;
                                            }
                                            return;
                                        default:
                                            v37 v37Var2 = w57Var.b;
                                            a37 M2 = v37Var2.M(iBinder);
                                            if (M2 != null) {
                                                v37Var2.F(M2);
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
                pq5 a43 = kv6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new s57(this) {
                        public final w57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(a37 a37Var2, int i5) {
                            byte b = r2;
                            w57 w57Var = this.b;
                            switch (b) {
                                case 0:
                                    w57Var.S(a37Var2, i5, 11, w57.X(new i57((byte) 9)));
                                    return;
                                case 1:
                                    w57Var.Q(a37Var2, i5);
                                    return;
                                case 2:
                                    w57Var.S(a37Var2, i5, 3, w57.X(new i57((byte) 14)));
                                    return;
                                case 3:
                                    w57Var.S(a37Var2, i5, 12, w57.X(new i57((byte) 12)));
                                    return;
                                case 4:
                                    w57Var.S(a37Var2, i5, 1, w57.X(new i57((byte) 8)));
                                    return;
                                case 5:
                                    w57Var.S(a37Var2, i5, 9, w57.X(new i57((byte) 13)));
                                    return;
                                default:
                                    w57Var.S(a37Var2, i5, 7, w57.X(new i57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                pq5 a44 = kv6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new s57(this) {
                        public final w57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(a37 a37Var2, int i5) {
                            byte b = r2;
                            w57 w57Var = this.b;
                            switch (b) {
                                case 0:
                                    w57Var.S(a37Var2, i5, 11, w57.X(new i57((byte) 9)));
                                    return;
                                case 1:
                                    w57Var.Q(a37Var2, i5);
                                    return;
                                case 2:
                                    w57Var.S(a37Var2, i5, 3, w57.X(new i57((byte) 14)));
                                    return;
                                case 3:
                                    w57Var.S(a37Var2, i5, 12, w57.X(new i57((byte) 12)));
                                    return;
                                case 4:
                                    w57Var.S(a37Var2, i5, 1, w57.X(new i57((byte) 8)));
                                    return;
                                case 5:
                                    w57Var.S(a37Var2, i5, 9, w57.X(new i57((byte) 13)));
                                    return;
                                default:
                                    w57Var.S(a37Var2, i5, 7, w57.X(new i57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                pq5 a45 = kv6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new gt6(this, icc.b(bundle9), (byte) 3)));
                        break;
                    } catch (RuntimeException e4) {
                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                pq5 a46 = kv6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        jqd.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new l57(new gi6(readString, ub9.a(bundle10)), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            jqd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                pq5 a47 = kv6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new l57(new i57(ub9.a(bundle11), (byte) 15), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                pq5 a48 = kv6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new vm0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                pq5 a49 = kv6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new te(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                pq5 a50 = kv6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new te(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                pq5 a51 = kv6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new ew2() {
                        @Override
                        public final void accept(Object obj) {
                            ((ip8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                pq5 a52 = kv6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new l57(new gt6(new t57() {
                        @Override
                        public final Object k(d47 d47Var42, a37 a37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return d47Var42.k(a37Var2, yu5.u(kz6.a(a37Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return nye.b(e42);
                                    }
                                case 1:
                                    try {
                                        return d47Var42.k(a37Var2, yu5.u(kz6.a(a37Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return nye.b(e52);
                                    }
                                case 2:
                                    try {
                                        return d47Var42.k(a37Var2, yu5.u(kz6.a(a37Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return nye.b(e62);
                                    }
                                default:
                                    try {
                                        sz6 b2 = sz6.b(a37Var2.c, bundle72);
                                        d47Var42.t();
                                        d47Var42.t.j0(b2);
                                        return nye.c(new mja(0));
                                    } catch (RuntimeException e7) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return nye.b(e7);
                                    }
                            }
                        }
                    }, new e57(this, readInt68, (byte) 2), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                pq5 a53 = kv6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new l57(new gt6(new t57() {
                        @Override
                        public final Object k(d47 d47Var42, a37 a37Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        yu5 a292 = o41.a(iBinder);
                                        vu5 p = yu5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(kz6.a(a37Var2.c, bundle82));
                                            i6++;
                                        }
                                        return d47Var42.k(a37Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return nye.b(e42);
                                    }
                                case 1:
                                    try {
                                        yu5 a302 = o41.a(iBinder);
                                        vu5 p2 = yu5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(kz6.a(a37Var2.c, bundle92));
                                            i6++;
                                        }
                                        return d47Var42.k(a37Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return nye.b(e52);
                                    }
                                default:
                                    try {
                                        yu5 a312 = o41.a(iBinder);
                                        vu5 p3 = yu5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(kz6.a(a37Var2.c, bundle102));
                                            i6++;
                                        }
                                        return d47Var42.k(a37Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return nye.b(e62);
                                    }
                            }
                        }
                    }, new b57(this, readInt70, readInt71), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                pq5 a54 = kv6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new c61((byte) 10, y00.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                pq5 a55 = kv6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new gi6((byte) 20)));
                    return true;
                }
                break;
            case 3059:
                pq5 a56 = kv6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new i57((byte) 1)));
                    return true;
                }
                break;
            case 3060:
                pq5 a57 = kv6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) j0f.a(parcel, creator2);
                Bundle bundle15 = (Bundle) j0f.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    pq5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    pq5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(pq5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                pq5 a58 = kv6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) j0f.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new n01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                pq5 a59 = kv6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new b57(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                mz6 mz6Var = null;
                switch (i) {
                    case 4001:
                        pq5 a60 = kv6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    mz6Var = mz6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    jqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new l57(new i57(mz6Var, (byte) 2), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        pq5 a61 = kv6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                jqd.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new l57(new gi6(readString2, (byte) 25), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        pq5 a62 = kv6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                jqd.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                jqd.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                jqd.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        mz6Var = mz6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new l57(new gi6(readString3, readInt85, readInt86, mz6Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        pq5 a63 = kv6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                jqd.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        mz6Var = mz6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new l57(new i57(readString4, mz6Var, (byte) 7), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        pq5 a64 = kv6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                jqd.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                jqd.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                jqd.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        mz6Var = mz6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new l57(new i57(readString5, readInt89, readInt90, mz6Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        pq5 a65 = kv6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) j0f.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                jqd.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        mz6Var = mz6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        jqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new l57(new i57(readString6, mz6Var, (byte) 5), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        pq5 a66 = kv6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                jqd.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new l57(new gi6(readString7, (byte) 18), (byte) 0));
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
