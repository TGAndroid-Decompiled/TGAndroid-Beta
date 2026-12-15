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
public final class z57 extends Binder implements IInterface {
    public final WeakReference a;
    public final y37 b;
    public final CopyOnWriteArraySet c;
    public ki9 d;
    public qi9 e;
    public int f;
    public ru5 i;
    public ru5 j;
    public int k;
    public l2c l;
    public y57 m;
    public x57 n;

    public z57(g47 g47Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(g47Var);
        this.b = new y37(g47Var);
        this.c = new CopyOnWriteArraySet();
        ki9 ki9Var = ki9.r;
        this.d = ki9Var;
        this.e = qi9.h;
        this.i = ki9Var;
        this.j = ki9Var;
        this.k = 0;
    }

    public static void W(g47 g47Var, d37 d37Var, int i, pja pjaVar) {
        try {
            c37 c37Var = d37Var.e;
            c37Var.getClass();
            c37Var.g(i, pjaVar);
            g47Var.c.a(true, true);
        } catch (RemoteException e) {
            nqd.g("MediaSessionStub", "Failed to send result to controller " + d37Var, e);
        }
    }

    public static ws6 X(ew2 ew2Var) {
        return new ws6(new ws6(ew2Var, (byte) 7), (byte) 6);
    }

    public static qe6 e(g47 g47Var, d37 d37Var, int i, w57 w57Var, ew2 ew2Var) {
        if (g47Var.i()) {
            return pu5.b;
        }
        qe6 qe6Var = (qe6) w57Var.k(g47Var, d37Var, i);
        ?? obj = new Object();
        qe6Var.b(new a47(g47Var, obj, ew2Var, qe6Var, (byte) 4), mr3.a);
        return obj;
    }

    public final void P(sq5 sq5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        pia piaVar;
        Bundle o = smc.o(bundle2);
        if (sq5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(pia.h, 0);
                if (i2 != 0) {
                    piaVar = new pia(i2);
                } else {
                    String string = bundle.getString(pia.i);
                    string.getClass();
                    Bundle o2 = smc.o(bundle.getBundle(pia.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    piaVar = new pia(string, o2);
                }
                if (np2.i(piaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        g47 g47Var = (g47) this.a.get();
                        if (g47Var != null && !g47Var.i()) {
                            R(new of(this, sq5Var.asBinder(), piaVar, g47Var, i, sq5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(sq5Var, i, piaVar, 0, new o57(new ji6(z, piaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                nqd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(d37 d37Var, int i) {
        S(d37Var, i, 1, X(new jt6(this, d37Var, (byte) 7)));
    }

    public final void R(Runnable runnable) {
        g47 g47Var = (g47) this.a.get();
        if (g47Var != null) {
            smc.X(g47Var.l, runnable);
        }
    }

    public final void S(final d37 d37Var, final int i, int i2, final w57 w57Var) {
        boolean z;
        WeakReference weakReference = this.a;
        g47 g47Var = (g47) weakReference.get();
        if (g47Var != null) {
            if (Looper.myLooper() == g47Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            o7f.p(z);
        }
        final g47 g47Var2 = (g47) weakReference.get();
        if (g47Var2 != null && !g47Var2.i()) {
            y37 y37Var = this.b;
            if (y37Var.X(d37Var)) {
                if (!y37Var.Z(d37Var, i2)) {
                    W(g47Var2, d37Var, i, new pja(-4));
                    return;
                }
                wuf wufVar = g47Var2.e;
                g47Var2.q(d37Var);
                wufVar.getClass();
                if (i2 == 27) {
                    w57Var.k(g47Var2, d37Var, i);
                    y37Var.g(d37Var, i2, new Object());
                    return;
                }
                y37Var.g(d37Var, i2, new jv2() {
                    @Override
                    public final qe6 run() {
                        return (qe6) w57.this.k(g47Var2, d37Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        y37 y37Var = this.b;
        ((WeakReference) y37Var.d).clear();
        bv5 L = y37Var.L();
        int size = L.size();
        int i = 0;
        while (i < size) {
            Object obj = L.get(i);
            i++;
            d37 d37Var = (d37) obj;
            y37Var.g0(d37Var);
            c37 c37Var = d37Var.e;
            if (c37Var != null) {
                c37Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            c37 c37Var2 = ((d37) it.next()).e;
            if (c37Var2 != null) {
                c37Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(zo8 zo8Var, HashMap hashMap) {
        String str;
        Object obj = zo8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(zo8 zo8Var, HashMap hashMap) {
        String str;
        Object obj = zo8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(sq5 sq5Var, int i, Bundle bundle, boolean z) {
        if (sq5Var != null && bundle != null) {
            b(sq5Var, i, 31, new o57(new jt6(new c61((byte) 9, bundle, z), new l57((byte) 11), (byte) 5), (byte) 1));
        }
    }

    public final void Z(sq5 sq5Var, int i, IBinder iBinder, boolean z) {
        if (sq5Var != null && iBinder != null) {
            b(sq5Var, i, 20, new o57(new jt6(new c61((byte) 11, iBinder, z), new l57((byte) 11), (byte) 5), (byte) 1));
        }
    }

    public final zo8 a(zo8 zo8Var) {
        Object obj;
        Object obj2 = zo8Var.a;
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
        int i = zo8Var.b;
        Object obj3 = obj;
        nz6 nz6Var = zo8Var.c;
        Object obj4 = zo8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new zo8(obj2, i, nz6Var, obj3, zo8Var.e, zo8Var.f, zo8Var.g, zo8Var.h, zo8Var.i);
    }

    public final hp8 a0(hp8 hp8Var) {
        y57 y57Var;
        mcc mccVar;
        boolean z;
        l2c l2cVar = hp8Var.j;
        zo8 zo8Var = hp8Var.d;
        zo8 zo8Var2 = hp8Var.e;
        lja ljaVar = hp8Var.c;
        if (l2cVar.p()) {
            return hp8Var;
        }
        if (!Objects.equals(this.l, l2cVar) || (y57Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            k2c k2cVar = new k2c();
            for (int i = 0; i < l2cVar.o(); i++) {
                l2cVar.n(i, k2cVar);
                Object obj = k2cVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(k2cVar.a);
                    Object obj2 = k2cVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = smc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            i2c i2cVar = new i2c();
            for (int i3 = 0; i3 < l2cVar.h(); i3++) {
                l2cVar.f(i3, i2cVar, true);
                Object obj3 = i2cVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(i2cVar.b);
                    Object obj4 = i2cVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = smc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = i2cVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(i2cVar.a);
                    Object obj6 = i2cVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = smc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(ljaVar.a, hashMap);
            V(zo8Var, hashMap);
            V(zo8Var2, hashMap);
            U(ljaVar.a, hashMap2);
            U(zo8Var, hashMap2);
            U(zo8Var2, hashMap2);
            this.i = ru5.g(hashMap);
            this.j = ru5.g(hashMap2);
            this.l = l2cVar;
            y57Var = new y57(l2cVar, this.i, this.j);
            this.m = y57Var;
        }
        lja ljaVar2 = new lja(a(ljaVar.a), ljaVar.b, ljaVar.c, ljaVar.d, ljaVar.e, ljaVar.f, ljaVar.g, ljaVar.h, ljaVar.i, ljaVar.j);
        zo8 a = a(zo8Var);
        zo8 a2 = a(zo8Var2);
        d94 d94Var = hp8Var.a;
        int i6 = hp8Var.b;
        int i7 = hp8Var.f;
        lo8 lo8Var = hp8Var.g;
        int i8 = hp8Var.h;
        boolean z2 = hp8Var.i;
        int i9 = hp8Var.k;
        uqc uqcVar = hp8Var.l;
        vz6 vz6Var = hp8Var.m;
        float f = hp8Var.n;
        float f2 = hp8Var.o;
        int i10 = hp8Var.p;
        y00 y00Var = hp8Var.q;
        i73 i73Var = hp8Var.r;
        rh3 rh3Var = hp8Var.s;
        int i11 = hp8Var.t;
        boolean z3 = hp8Var.u;
        boolean z4 = hp8Var.v;
        int i12 = hp8Var.w;
        boolean z5 = hp8Var.x;
        boolean z6 = hp8Var.y;
        int i13 = hp8Var.z;
        int i14 = hp8Var.A;
        vz6 vz6Var2 = hp8Var.B;
        long j = hp8Var.C;
        long j2 = hp8Var.D;
        long j3 = hp8Var.E;
        pcc pccVar = hp8Var.F;
        mcc mccVar2 = hp8Var.G;
        if (!y57Var.p()) {
            mccVar = mccVar2;
            if (ljaVar2.a.b >= y57Var.e.o()) {
                z = false;
                o7f.p(z);
                return new hp8(d94Var, i6, ljaVar2, a, a2, i7, lo8Var, i8, z2, uqcVar, y57Var, i9, vz6Var, f, f2, y00Var, i10, i73Var, rh3Var, i11, z3, z4, i12, i13, i14, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
            }
        } else {
            mccVar = mccVar2;
        }
        z = true;
        o7f.p(z);
        return new hp8(d94Var, i6, ljaVar2, a, a2, i7, lo8Var, i8, z2, uqcVar, y57Var, i9, vz6Var, f, f2, y00Var, i10, i73Var, rh3Var, i11, z3, z4, i12, i13, i14, z5, z6, vz6Var2, j, j2, j3, pccVar, mccVar);
    }

    public final void b(sq5 sq5Var, int i, int i2, w57 w57Var) {
        c(sq5Var, i, new k94(this, i2, w57Var));
    }

    public final hp8 b0(hp8 hp8Var) {
        bv5 bv5Var = hp8Var.F.a;
        ?? kqVar = new kq(4);
        kq kqVar2 = new kq(4);
        for (int i = 0; i < bv5Var.size(); i++) {
            dcc dccVar = ((occ) bv5Var.get(i)).b;
            String str = dccVar.b;
            String str2 = (String) this.d.get(dccVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = smc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            kqVar.D(dccVar, str2);
            kqVar2.w(str, str2);
        }
        this.d = kqVar.C();
        this.e = kqVar2.e(false);
        yu5 p = bv5.p();
        for (int i3 = 0; i3 < bv5Var.size(); i3++) {
            occ occVar = (occ) bv5Var.get(i3);
            p.c(new occ(c0(occVar.b), occVar.c, occVar.d, occVar.e));
        }
        hp8 a = hp8Var.a(new pcc(p.f()));
        mcc mccVar = a.G;
        if (mccVar.H.isEmpty()) {
            return a;
        }
        lcc c = mccVar.a().c();
        fkc n = mccVar.H.values().n();
        while (n.hasNext()) {
            jcc jccVar = (jcc) n.next();
            c.a(new jcc(c0(jccVar.a), jccVar.b));
        }
        return a.d(c.b());
    }

    public final void c(sq5 sq5Var, int i, v57 v57Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            g47 g47Var = (g47) this.a.get();
            if (g47Var != null && !g47Var.i()) {
                R(new qa6(this, sq5Var.asBinder(), v57Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final dcc c0(dcc dccVar) {
        String str;
        String str2 = (String) this.d.get(dccVar);
        if (str2 == null) {
            str2 = dccVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = dccVar.a;
            is4[] is4VarArr = dccVar.d;
            if (i < i2) {
                if (is4VarArr[i].n != null) {
                    is4[] is4VarArr2 = new is4[i2];
                    for (int i3 = 0; i3 < dccVar.a; i3++) {
                        is4 is4Var = is4VarArr[i3];
                        String str3 = is4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            hs4 a = is4Var.a();
                            a.m = str;
                            is4VarArr2[i3] = new is4(a);
                        } else {
                            is4VarArr2[i3] = is4Var;
                        }
                    }
                    return new dcc(str2, is4VarArr2);
                }
                i++;
            } else {
                return new dcc(str2, is4VarArr);
            }
        }
    }

    public final void d(sq5 sq5Var, final int i, final pia piaVar, final int i2, final w57 w57Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final g47 g47Var = (g47) this.a.get();
            if (g47Var != null && !g47Var.i()) {
                final IBinder asBinder = sq5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        y37 y37Var = z57.this.b;
                        d37 M = y37Var.M(asBinder);
                        if (M == null || !y37Var.X(M)) {
                            return;
                        }
                        pia piaVar2 = piaVar;
                        g47 g47Var2 = g47Var;
                        int i3 = i;
                        if (piaVar2 != null) {
                            if (!y37Var.b0(M, piaVar2)) {
                                z57.W(g47Var2, M, i3, new pja(-4));
                                return;
                            }
                        } else if (!y37Var.a0(M, i2)) {
                            z57.W(g47Var2, M, i3, new pja(-4));
                            return;
                        }
                        w57Var.k(g47Var2, M, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(d37 d37Var, lp8 lp8Var, int i) {
        if (lp8Var.m0(17)) {
            y37 y37Var = this.b;
            if (!y37Var.Z(d37Var, 17) && y37Var.Z(d37Var, 16)) {
                return lp8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        sq5 sq5Var;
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
                sq5 a = nv6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new h94(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                sq5 a2 = nv6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new te(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                sq5 a3 = nv6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new ji6((byte) 23)));
                    return true;
                }
                break;
            case 3005:
                sq5 a4 = nv6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new ji6((byte) 27)));
                    return true;
                }
                break;
            case 3006:
                sq5 a5 = nv6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new j94((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(nv6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) n0f.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                sq5 a6 = nv6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new o57(new jt6(new m12(bundle2, readLong, (byte) 9), new l57((byte) 11), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(nv6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) n0f.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(nv6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(nv6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                sq5 a7 = nv6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new o57(new jt6(new fg(readStrongBinder, readInt9, readLong2, (byte) 5), new l57((byte) 11), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                sq5 a8 = nv6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new j94((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                sq5 a9 = nv6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        pja a10 = pja.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            g47 g47Var = (g47) this.a.get();
                            if (g47Var != null && !g47Var.i()) {
                                R(new qa6(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                sq5 a11 = nv6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                g47 g47Var2 = (g47) weakReference.get();
                if (a11 != null && bundle4 != null && g47Var2 != null) {
                    try {
                        Context context = g47Var2.f;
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
                            nqd.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            caf.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            y47 y47Var = new y47(str, callingPid, callingUid);
                            boolean F = bw9.C(context).F(y47Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            d37 d37Var = new d37(y47Var, i3, i4, F, new s57(a11, i4), a12.e);
                            g47 g47Var3 = (g47) weakReference.get();
                            if (g47Var3 != null && !g47Var3.i()) {
                                this.c.add(d37Var);
                                smc.X(g47Var3.l, new a47(this, g47Var3, d37Var, a11));
                            } else {
                                caf.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    caf.a(a11);
                    break;
                }
                break;
            case 3016:
                sq5 a13 = nv6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) n0f.a(parcel, creator), (Bundle) n0f.a(parcel, creator), false);
                return true;
            case 3017:
                sq5 a14 = nv6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new te(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                sq5 a15 = nv6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new j94((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                sq5 a16 = nv6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new ws6(new h57(this, readInt17, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3020:
                sq5 a17 = nv6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new ws6(new e57(this, readInt19, readInt20), (byte) 6));
                    return true;
                }
                break;
            case 3021:
                sq5 a18 = nv6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new l57((byte) 6)));
                    return true;
                }
                break;
            case 3022:
                sq5 a19 = nv6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new vm0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                sq5 a20 = nv6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new ew2() {
                        @Override
                        public final void accept(Object obj) {
                            ((lp8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                sq5 a21 = nv6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new v57(this) {
                        public final z57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(d37 d37Var2, int i5) {
                            byte b = r2;
                            z57 z57Var = this.b;
                            switch (b) {
                                case 0:
                                    z57Var.S(d37Var2, i5, 11, z57.X(new l57((byte) 9)));
                                    return;
                                case 1:
                                    z57Var.Q(d37Var2, i5);
                                    return;
                                case 2:
                                    z57Var.S(d37Var2, i5, 3, z57.X(new l57((byte) 14)));
                                    return;
                                case 3:
                                    z57Var.S(d37Var2, i5, 12, z57.X(new l57((byte) 12)));
                                    return;
                                case 4:
                                    z57Var.S(d37Var2, i5, 1, z57.X(new l57((byte) 8)));
                                    return;
                                case 5:
                                    z57Var.S(d37Var2, i5, 9, z57.X(new l57((byte) 13)));
                                    return;
                                default:
                                    z57Var.S(d37Var2, i5, 7, z57.X(new l57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                sq5 a22 = nv6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new v57(this) {
                        public final z57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(d37 d37Var2, int i5) {
                            byte b = r2;
                            z57 z57Var = this.b;
                            switch (b) {
                                case 0:
                                    z57Var.S(d37Var2, i5, 11, z57.X(new l57((byte) 9)));
                                    return;
                                case 1:
                                    z57Var.Q(d37Var2, i5);
                                    return;
                                case 2:
                                    z57Var.S(d37Var2, i5, 3, z57.X(new l57((byte) 14)));
                                    return;
                                case 3:
                                    z57Var.S(d37Var2, i5, 12, z57.X(new l57((byte) 12)));
                                    return;
                                case 4:
                                    z57Var.S(d37Var2, i5, 1, z57.X(new l57((byte) 8)));
                                    return;
                                case 5:
                                    z57Var.S(d37Var2, i5, 9, z57.X(new l57((byte) 13)));
                                    return;
                                default:
                                    z57Var.S(d37Var2, i5, 7, z57.X(new l57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                sq5 a23 = nv6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new l57((byte) 4)));
                    return true;
                }
                break;
            case 3027:
                sq5 a24 = nv6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new ws6(new lo8(bundle5.getFloat(lo8.e, 1.0f), bundle5.getFloat(lo8.f, 1.0f)), (byte) 5)));
                        break;
                    } catch (RuntimeException e3) {
                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                sq5 a25 = nv6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new h94(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                sq5 a26 = nv6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new o57(new jt6(new w57() {
                        @Override
                        public final Object k(g47 g47Var4, d37 d37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return g47Var4.k(d37Var2, bv5.u(nz6.a(d37Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return rye.b(e4);
                                    }
                                case 1:
                                    try {
                                        return g47Var4.k(d37Var2, bv5.u(nz6.a(d37Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return rye.b(e5);
                                    }
                                case 2:
                                    try {
                                        return g47Var4.k(d37Var2, bv5.u(nz6.a(d37Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return rye.b(e6);
                                    }
                                default:
                                    try {
                                        vz6 b2 = vz6.b(d37Var2.c, bundle7);
                                        g47Var4.t();
                                        g47Var4.t.j0(b2);
                                        return rye.c(new pja(0));
                                    } catch (RuntimeException e7) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return rye.b(e7);
                                    }
                            }
                        }
                    }, new ji6((byte) 29), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                sq5 a27 = nv6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new o57(new jt6(new w57() {
                        @Override
                        public final Object k(g47 g47Var4, d37 d37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return g47Var4.k(d37Var2, bv5.u(nz6.a(d37Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return rye.b(e4);
                                    }
                                case 1:
                                    try {
                                        return g47Var4.k(d37Var2, bv5.u(nz6.a(d37Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return rye.b(e5);
                                    }
                                case 2:
                                    try {
                                        return g47Var4.k(d37Var2, bv5.u(nz6.a(d37Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return rye.b(e6);
                                    }
                                default:
                                    try {
                                        vz6 b2 = vz6.b(d37Var2.c, bundle72);
                                        g47Var4.t();
                                        g47Var4.t.j0(b2);
                                        return rye.c(new pja(0));
                                    } catch (RuntimeException e7) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return rye.b(e7);
                                    }
                            }
                        }
                    }, new h57(this, readInt36, (byte) 1), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                sq5 a28 = nv6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new o57(new jt6(new w57() {
                        @Override
                        public final Object k(g47 g47Var4, d37 d37Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        bv5 a29 = o41.a(iBinder);
                                        yu5 p = bv5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(nz6.a(d37Var2.c, bundle8));
                                            i6++;
                                        }
                                        return g47Var4.k(d37Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return rye.b(e4);
                                    }
                                case 1:
                                    try {
                                        bv5 a30 = o41.a(iBinder);
                                        yu5 p2 = bv5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(nz6.a(d37Var2.c, bundle9));
                                            i6++;
                                        }
                                        return g47Var4.k(d37Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return rye.b(e5);
                                    }
                                default:
                                    try {
                                        bv5 a31 = o41.a(iBinder);
                                        yu5 p3 = bv5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(nz6.a(d37Var2.c, bundle10));
                                            i6++;
                                        }
                                        return g47Var4.k(d37Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return rye.b(e6);
                                    }
                            }
                        }
                    }, new ji6((byte) 28), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                sq5 a29 = nv6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new o57(new jt6(new w57() {
                        @Override
                        public final Object k(g47 g47Var4, d37 d37Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        bv5 a292 = o41.a(iBinder);
                                        yu5 p = bv5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(nz6.a(d37Var2.c, bundle8));
                                            i6++;
                                        }
                                        return g47Var4.k(d37Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return rye.b(e4);
                                    }
                                case 1:
                                    try {
                                        bv5 a30 = o41.a(iBinder);
                                        yu5 p2 = bv5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(nz6.a(d37Var2.c, bundle9));
                                            i6++;
                                        }
                                        return g47Var4.k(d37Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return rye.b(e5);
                                    }
                                default:
                                    try {
                                        bv5 a31 = o41.a(iBinder);
                                        yu5 p3 = bv5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(nz6.a(d37Var2.c, bundle10));
                                            i6++;
                                        }
                                        return g47Var4.k(d37Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return rye.b(e6);
                                    }
                            }
                        }
                    }, new h57(this, readInt39, (byte) 3), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                sq5 a30 = nv6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new o57(new w57() {
                        @Override
                        public final Object k(g47 g47Var4, d37 d37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return g47Var4.k(d37Var2, bv5.u(nz6.a(d37Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return rye.b(e4);
                                    }
                                case 1:
                                    try {
                                        return g47Var4.k(d37Var2, bv5.u(nz6.a(d37Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return rye.b(e5);
                                    }
                                case 2:
                                    try {
                                        return g47Var4.k(d37Var2, bv5.u(nz6.a(d37Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return rye.b(e6);
                                    }
                                default:
                                    try {
                                        vz6 b2 = vz6.b(d37Var2.c, bundle72);
                                        g47Var4.t();
                                        g47Var4.t.j0(b2);
                                        return rye.c(new pja(0));
                                    } catch (RuntimeException e7) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return rye.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                sq5 a31 = nv6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new v57(this) {
                        public final z57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(d37 d37Var2, int i5) {
                            byte b = r2;
                            z57 z57Var = this.b;
                            switch (b) {
                                case 0:
                                    z57Var.S(d37Var2, i5, 11, z57.X(new l57((byte) 9)));
                                    return;
                                case 1:
                                    z57Var.Q(d37Var2, i5);
                                    return;
                                case 2:
                                    z57Var.S(d37Var2, i5, 3, z57.X(new l57((byte) 14)));
                                    return;
                                case 3:
                                    z57Var.S(d37Var2, i5, 12, z57.X(new l57((byte) 12)));
                                    return;
                                case 4:
                                    z57Var.S(d37Var2, i5, 1, z57.X(new l57((byte) 8)));
                                    return;
                                case 5:
                                    z57Var.S(d37Var2, i5, 9, z57.X(new l57((byte) 13)));
                                    return;
                                default:
                                    z57Var.S(d37Var2, i5, 7, z57.X(new l57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                sq5 a32 = nv6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        g47 g47Var4 = (g47) this.a.get();
                        if (g47Var4 != null && !g47Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final z57 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    z57 z57Var = this.b;
                                    switch (b) {
                                        case 0:
                                            y37 y37Var = z57Var.b;
                                            y37Var.y0();
                                            d37 M = y37Var.M(iBinder);
                                            if (M != null) {
                                                y37Var.g0(M);
                                                return;
                                            }
                                            return;
                                        default:
                                            y37 y37Var2 = z57Var.b;
                                            d37 M2 = y37Var2.M(iBinder);
                                            if (M2 != null) {
                                                y37Var2.F(M2);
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
                sq5 a33 = nv6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new l57((byte) 3)));
                    return true;
                }
                break;
            case 3037:
                sq5 a34 = nv6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new ws6(new h57(this, readInt44, (byte) 0), (byte) 6));
                    return true;
                }
                break;
            case 3038:
                sq5 a35 = nv6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new p50((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                sq5 a36 = nv6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new ws6(new fg(this, readInt47, readLong4, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3040:
                sq5 a37 = nv6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new v57(this) {
                        public final z57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(d37 d37Var2, int i5) {
                            byte b = r2;
                            z57 z57Var = this.b;
                            switch (b) {
                                case 0:
                                    z57Var.S(d37Var2, i5, 11, z57.X(new l57((byte) 9)));
                                    return;
                                case 1:
                                    z57Var.Q(d37Var2, i5);
                                    return;
                                case 2:
                                    z57Var.S(d37Var2, i5, 3, z57.X(new l57((byte) 14)));
                                    return;
                                case 3:
                                    z57Var.S(d37Var2, i5, 12, z57.X(new l57((byte) 12)));
                                    return;
                                case 4:
                                    z57Var.S(d37Var2, i5, 1, z57.X(new l57((byte) 8)));
                                    return;
                                case 5:
                                    z57Var.S(d37Var2, i5, 9, z57.X(new l57((byte) 13)));
                                    return;
                                default:
                                    z57Var.S(d37Var2, i5, 7, z57.X(new l57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                sq5 a38 = nv6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new v57(this) {
                        public final z57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(d37 d37Var2, int i5) {
                            byte b = r2;
                            z57 z57Var = this.b;
                            switch (b) {
                                case 0:
                                    z57Var.S(d37Var2, i5, 11, z57.X(new l57((byte) 9)));
                                    return;
                                case 1:
                                    z57Var.Q(d37Var2, i5);
                                    return;
                                case 2:
                                    z57Var.S(d37Var2, i5, 3, z57.X(new l57((byte) 14)));
                                    return;
                                case 3:
                                    z57Var.S(d37Var2, i5, 12, z57.X(new l57((byte) 12)));
                                    return;
                                case 4:
                                    z57Var.S(d37Var2, i5, 1, z57.X(new l57((byte) 8)));
                                    return;
                                case 5:
                                    z57Var.S(d37Var2, i5, 9, z57.X(new l57((byte) 13)));
                                    return;
                                default:
                                    z57Var.S(d37Var2, i5, 7, z57.X(new l57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                sq5 a39 = nv6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new ji6((byte) 24)));
                    return true;
                }
                break;
            case 3043:
                sq5 a40 = nv6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new ji6((byte) 21)));
                    return true;
                }
                break;
            case 3044:
                sq5 a41 = nv6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) n0f.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new jt6(this, surface, (byte) 4)));
                    return true;
                }
                break;
            case 3045:
                sq5 a42 = nv6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        g47 g47Var5 = (g47) this.a.get();
                        if (g47Var5 != null && !g47Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final z57 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    z57 z57Var = this.b;
                                    switch (b) {
                                        case 0:
                                            y37 y37Var = z57Var.b;
                                            y37Var.y0();
                                            d37 M = y37Var.M(iBinder);
                                            if (M != null) {
                                                y37Var.g0(M);
                                                return;
                                            }
                                            return;
                                        default:
                                            y37 y37Var2 = z57Var.b;
                                            d37 M2 = y37Var2.M(iBinder);
                                            if (M2 != null) {
                                                y37Var2.F(M2);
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
                sq5 a43 = nv6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new v57(this) {
                        public final z57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(d37 d37Var2, int i5) {
                            byte b = r2;
                            z57 z57Var = this.b;
                            switch (b) {
                                case 0:
                                    z57Var.S(d37Var2, i5, 11, z57.X(new l57((byte) 9)));
                                    return;
                                case 1:
                                    z57Var.Q(d37Var2, i5);
                                    return;
                                case 2:
                                    z57Var.S(d37Var2, i5, 3, z57.X(new l57((byte) 14)));
                                    return;
                                case 3:
                                    z57Var.S(d37Var2, i5, 12, z57.X(new l57((byte) 12)));
                                    return;
                                case 4:
                                    z57Var.S(d37Var2, i5, 1, z57.X(new l57((byte) 8)));
                                    return;
                                case 5:
                                    z57Var.S(d37Var2, i5, 9, z57.X(new l57((byte) 13)));
                                    return;
                                default:
                                    z57Var.S(d37Var2, i5, 7, z57.X(new l57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                sq5 a44 = nv6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new v57(this) {
                        public final z57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(d37 d37Var2, int i5) {
                            byte b = r2;
                            z57 z57Var = this.b;
                            switch (b) {
                                case 0:
                                    z57Var.S(d37Var2, i5, 11, z57.X(new l57((byte) 9)));
                                    return;
                                case 1:
                                    z57Var.Q(d37Var2, i5);
                                    return;
                                case 2:
                                    z57Var.S(d37Var2, i5, 3, z57.X(new l57((byte) 14)));
                                    return;
                                case 3:
                                    z57Var.S(d37Var2, i5, 12, z57.X(new l57((byte) 12)));
                                    return;
                                case 4:
                                    z57Var.S(d37Var2, i5, 1, z57.X(new l57((byte) 8)));
                                    return;
                                case 5:
                                    z57Var.S(d37Var2, i5, 9, z57.X(new l57((byte) 13)));
                                    return;
                                default:
                                    z57Var.S(d37Var2, i5, 7, z57.X(new l57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                sq5 a45 = nv6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new jt6(this, mcc.b(bundle9), (byte) 3)));
                        break;
                    } catch (RuntimeException e4) {
                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                sq5 a46 = nv6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        nqd.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new o57(new ji6(readString, xb9.a(bundle10)), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            nqd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                sq5 a47 = nv6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new o57(new l57(xb9.a(bundle11), (byte) 15), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                sq5 a48 = nv6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new vm0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                sq5 a49 = nv6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new te(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                sq5 a50 = nv6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new te(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                sq5 a51 = nv6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new ew2() {
                        @Override
                        public final void accept(Object obj) {
                            ((lp8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                sq5 a52 = nv6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new o57(new jt6(new w57() {
                        @Override
                        public final Object k(g47 g47Var42, d37 d37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return g47Var42.k(d37Var2, bv5.u(nz6.a(d37Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return rye.b(e42);
                                    }
                                case 1:
                                    try {
                                        return g47Var42.k(d37Var2, bv5.u(nz6.a(d37Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return rye.b(e52);
                                    }
                                case 2:
                                    try {
                                        return g47Var42.k(d37Var2, bv5.u(nz6.a(d37Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return rye.b(e62);
                                    }
                                default:
                                    try {
                                        vz6 b2 = vz6.b(d37Var2.c, bundle72);
                                        g47Var42.t();
                                        g47Var42.t.j0(b2);
                                        return rye.c(new pja(0));
                                    } catch (RuntimeException e7) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return rye.b(e7);
                                    }
                            }
                        }
                    }, new h57(this, readInt68, (byte) 2), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                sq5 a53 = nv6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new o57(new jt6(new w57() {
                        @Override
                        public final Object k(g47 g47Var42, d37 d37Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        bv5 a292 = o41.a(iBinder);
                                        yu5 p = bv5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(nz6.a(d37Var2.c, bundle82));
                                            i6++;
                                        }
                                        return g47Var42.k(d37Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return rye.b(e42);
                                    }
                                case 1:
                                    try {
                                        bv5 a302 = o41.a(iBinder);
                                        yu5 p2 = bv5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(nz6.a(d37Var2.c, bundle92));
                                            i6++;
                                        }
                                        return g47Var42.k(d37Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return rye.b(e52);
                                    }
                                default:
                                    try {
                                        bv5 a312 = o41.a(iBinder);
                                        yu5 p3 = bv5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(nz6.a(d37Var2.c, bundle102));
                                            i6++;
                                        }
                                        return g47Var42.k(d37Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return rye.b(e62);
                                    }
                            }
                        }
                    }, new e57(this, readInt70, readInt71), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                sq5 a54 = nv6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new c61((byte) 10, y00.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                sq5 a55 = nv6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new ji6((byte) 20)));
                    return true;
                }
                break;
            case 3059:
                sq5 a56 = nv6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new l57((byte) 1)));
                    return true;
                }
                break;
            case 3060:
                sq5 a57 = nv6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) n0f.a(parcel, creator2);
                Bundle bundle15 = (Bundle) n0f.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    sq5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    sq5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(sq5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                sq5 a58 = nv6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) n0f.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new n01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                sq5 a59 = nv6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new e57(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                pz6 pz6Var = null;
                switch (i) {
                    case 4001:
                        sq5 a60 = nv6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    pz6Var = pz6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    nqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new o57(new l57(pz6Var, (byte) 2), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        sq5 a61 = nv6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                nqd.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new o57(new ji6(readString2, (byte) 25), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        sq5 a62 = nv6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                nqd.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                nqd.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                nqd.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        pz6Var = pz6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new o57(new ji6(readString3, readInt85, readInt86, pz6Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        sq5 a63 = nv6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                nqd.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        pz6Var = pz6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new o57(new l57(readString4, pz6Var, (byte) 7), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        sq5 a64 = nv6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                nqd.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                nqd.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                nqd.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        pz6Var = pz6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new o57(new l57(readString5, readInt89, readInt90, pz6Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        sq5 a65 = nv6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) n0f.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                nqd.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        pz6Var = pz6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        nqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new o57(new l57(readString6, pz6Var, (byte) 5), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        sq5 a66 = nv6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                nqd.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new o57(new ji6(readString7, (byte) 18), (byte) 0));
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
