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
public final class x57 extends Binder implements IInterface {
    public final WeakReference a;
    public final w37 b;
    public final CopyOnWriteArraySet c;
    public ii9 d;
    public oi9 e;
    public int f;
    public pu5 i;
    public pu5 j;
    public int k;
    public j2c l;
    public w57 m;
    public v57 n;

    public x57(e47 e47Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(e47Var);
        this.b = new w37(e47Var);
        this.c = new CopyOnWriteArraySet();
        ii9 ii9Var = ii9.r;
        this.d = ii9Var;
        this.e = oi9.h;
        this.i = ii9Var;
        this.j = ii9Var;
        this.k = 0;
    }

    public static void W(e47 e47Var, b37 b37Var, int i, nja njaVar) {
        try {
            a37 a37Var = b37Var.e;
            a37Var.getClass();
            a37Var.g(i, njaVar);
            e47Var.c.a(true, true);
        } catch (RemoteException e) {
            lqd.g("MediaSessionStub", "Failed to send result to controller " + b37Var, e);
        }
    }

    public static us6 X(ew2 ew2Var) {
        return new us6(new us6(ew2Var, (byte) 7), (byte) 6);
    }

    public static oe6 e(e47 e47Var, b37 b37Var, int i, u57 u57Var, ew2 ew2Var) {
        if (e47Var.i()) {
            return nu5.b;
        }
        oe6 oe6Var = (oe6) u57Var.k(e47Var, b37Var, i);
        ?? obj = new Object();
        oe6Var.b(new y37(e47Var, obj, ew2Var, oe6Var, (byte) 4), mr3.a);
        return obj;
    }

    public final void P(qq5 qq5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        nia niaVar;
        Bundle o = pmc.o(bundle2);
        if (qq5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(nia.h, 0);
                if (i2 != 0) {
                    niaVar = new nia(i2);
                } else {
                    String string = bundle.getString(nia.i);
                    string.getClass();
                    Bundle o2 = pmc.o(bundle.getBundle(nia.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    niaVar = new nia(string, o2);
                }
                if (np2.i(niaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        e47 e47Var = (e47) this.a.get();
                        if (e47Var != null && !e47Var.i()) {
                            R(new of(this, qq5Var.asBinder(), niaVar, e47Var, i, qq5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(qq5Var, i, niaVar, 0, new m57(new hi6(z, niaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                lqd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(b37 b37Var, int i) {
        S(b37Var, i, 1, X(new ht6(this, b37Var, (byte) 7)));
    }

    public final void R(Runnable runnable) {
        e47 e47Var = (e47) this.a.get();
        if (e47Var != null) {
            pmc.X(e47Var.l, runnable);
        }
    }

    public final void S(final b37 b37Var, final int i, int i2, final u57 u57Var) {
        boolean z;
        WeakReference weakReference = this.a;
        e47 e47Var = (e47) weakReference.get();
        if (e47Var != null) {
            if (Looper.myLooper() == e47Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            m7f.p(z);
        }
        final e47 e47Var2 = (e47) weakReference.get();
        if (e47Var2 != null && !e47Var2.i()) {
            w37 w37Var = this.b;
            if (w37Var.X(b37Var)) {
                if (!w37Var.Z(b37Var, i2)) {
                    W(e47Var2, b37Var, i, new nja(-4));
                    return;
                }
                uuf uufVar = e47Var2.e;
                e47Var2.q(b37Var);
                uufVar.getClass();
                if (i2 == 27) {
                    u57Var.k(e47Var2, b37Var, i);
                    w37Var.g(b37Var, i2, new Object());
                    return;
                }
                w37Var.g(b37Var, i2, new jv2() {
                    @Override
                    public final oe6 run() {
                        return (oe6) u57.this.k(e47Var2, b37Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        w37 w37Var = this.b;
        ((WeakReference) w37Var.d).clear();
        zu5 L = w37Var.L();
        int size = L.size();
        int i = 0;
        while (i < size) {
            Object obj = L.get(i);
            i++;
            b37 b37Var = (b37) obj;
            w37Var.g0(b37Var);
            a37 a37Var = b37Var.e;
            if (a37Var != null) {
                a37Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            a37 a37Var2 = ((b37) it.next()).e;
            if (a37Var2 != null) {
                a37Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(xo8 xo8Var, HashMap hashMap) {
        String str;
        Object obj = xo8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(xo8 xo8Var, HashMap hashMap) {
        String str;
        Object obj = xo8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(qq5 qq5Var, int i, Bundle bundle, boolean z) {
        if (qq5Var != null && bundle != null) {
            b(qq5Var, i, 31, new m57(new ht6(new c61((byte) 9, bundle, z), new j57((byte) 11), (byte) 5), (byte) 1));
        }
    }

    public final void Z(qq5 qq5Var, int i, IBinder iBinder, boolean z) {
        if (qq5Var != null && iBinder != null) {
            b(qq5Var, i, 20, new m57(new ht6(new c61((byte) 11, iBinder, z), new j57((byte) 11), (byte) 5), (byte) 1));
        }
    }

    public final xo8 a(xo8 xo8Var) {
        Object obj;
        Object obj2 = xo8Var.a;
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
        int i = xo8Var.b;
        Object obj3 = obj;
        lz6 lz6Var = xo8Var.c;
        Object obj4 = xo8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new xo8(obj2, i, lz6Var, obj3, xo8Var.e, xo8Var.f, xo8Var.g, xo8Var.h, xo8Var.i);
    }

    public final fp8 a0(fp8 fp8Var) {
        w57 w57Var;
        kcc kccVar;
        boolean z;
        j2c j2cVar = fp8Var.j;
        xo8 xo8Var = fp8Var.d;
        xo8 xo8Var2 = fp8Var.e;
        jja jjaVar = fp8Var.c;
        if (j2cVar.p()) {
            return fp8Var;
        }
        if (!Objects.equals(this.l, j2cVar) || (w57Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            i2c i2cVar = new i2c();
            for (int i = 0; i < j2cVar.o(); i++) {
                j2cVar.n(i, i2cVar);
                Object obj = i2cVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(i2cVar.a);
                    Object obj2 = i2cVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = pmc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            g2c g2cVar = new g2c();
            for (int i3 = 0; i3 < j2cVar.h(); i3++) {
                j2cVar.f(i3, g2cVar, true);
                Object obj3 = g2cVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(g2cVar.b);
                    Object obj4 = g2cVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = pmc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = g2cVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(g2cVar.a);
                    Object obj6 = g2cVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = pmc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(jjaVar.a, hashMap);
            V(xo8Var, hashMap);
            V(xo8Var2, hashMap);
            U(jjaVar.a, hashMap2);
            U(xo8Var, hashMap2);
            U(xo8Var2, hashMap2);
            this.i = pu5.g(hashMap);
            this.j = pu5.g(hashMap2);
            this.l = j2cVar;
            w57Var = new w57(j2cVar, this.i, this.j);
            this.m = w57Var;
        }
        jja jjaVar2 = new jja(a(jjaVar.a), jjaVar.b, jjaVar.c, jjaVar.d, jjaVar.e, jjaVar.f, jjaVar.g, jjaVar.h, jjaVar.i, jjaVar.j);
        xo8 a = a(xo8Var);
        xo8 a2 = a(xo8Var2);
        d94 d94Var = fp8Var.a;
        int i6 = fp8Var.b;
        int i7 = fp8Var.f;
        jo8 jo8Var = fp8Var.g;
        int i8 = fp8Var.h;
        boolean z2 = fp8Var.i;
        int i9 = fp8Var.k;
        sqc sqcVar = fp8Var.l;
        tz6 tz6Var = fp8Var.m;
        float f = fp8Var.n;
        float f2 = fp8Var.o;
        int i10 = fp8Var.p;
        y00 y00Var = fp8Var.q;
        i73 i73Var = fp8Var.r;
        rh3 rh3Var = fp8Var.s;
        int i11 = fp8Var.t;
        boolean z3 = fp8Var.u;
        boolean z4 = fp8Var.v;
        int i12 = fp8Var.w;
        boolean z5 = fp8Var.x;
        boolean z6 = fp8Var.y;
        int i13 = fp8Var.z;
        int i14 = fp8Var.A;
        tz6 tz6Var2 = fp8Var.B;
        long j = fp8Var.C;
        long j2 = fp8Var.D;
        long j3 = fp8Var.E;
        ncc nccVar = fp8Var.F;
        kcc kccVar2 = fp8Var.G;
        if (!w57Var.p()) {
            kccVar = kccVar2;
            if (jjaVar2.a.b >= w57Var.e.o()) {
                z = false;
                m7f.p(z);
                return new fp8(d94Var, i6, jjaVar2, a, a2, i7, jo8Var, i8, z2, sqcVar, w57Var, i9, tz6Var, f, f2, y00Var, i10, i73Var, rh3Var, i11, z3, z4, i12, i13, i14, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
            }
        } else {
            kccVar = kccVar2;
        }
        z = true;
        m7f.p(z);
        return new fp8(d94Var, i6, jjaVar2, a, a2, i7, jo8Var, i8, z2, sqcVar, w57Var, i9, tz6Var, f, f2, y00Var, i10, i73Var, rh3Var, i11, z3, z4, i12, i13, i14, z5, z6, tz6Var2, j, j2, j3, nccVar, kccVar);
    }

    public final void b(qq5 qq5Var, int i, int i2, u57 u57Var) {
        c(qq5Var, i, new k94(this, i2, u57Var));
    }

    public final fp8 b0(fp8 fp8Var) {
        zu5 zu5Var = fp8Var.F.a;
        ?? kqVar = new kq(4);
        kq kqVar2 = new kq(4);
        for (int i = 0; i < zu5Var.size(); i++) {
            bcc bccVar = ((mcc) zu5Var.get(i)).b;
            String str = bccVar.b;
            String str2 = (String) this.d.get(bccVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = pmc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            kqVar.D(bccVar, str2);
            kqVar2.w(str, str2);
        }
        this.d = kqVar.C();
        this.e = kqVar2.e(false);
        wu5 p = zu5.p();
        for (int i3 = 0; i3 < zu5Var.size(); i3++) {
            mcc mccVar = (mcc) zu5Var.get(i3);
            p.c(new mcc(c0(mccVar.b), mccVar.c, mccVar.d, mccVar.e));
        }
        fp8 a = fp8Var.a(new ncc(p.f()));
        kcc kccVar = a.G;
        if (kccVar.H.isEmpty()) {
            return a;
        }
        jcc c = kccVar.a().c();
        dkc n = kccVar.H.values().n();
        while (n.hasNext()) {
            hcc hccVar = (hcc) n.next();
            c.a(new hcc(c0(hccVar.a), hccVar.b));
        }
        return a.d(c.b());
    }

    public final void c(qq5 qq5Var, int i, t57 t57Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            e47 e47Var = (e47) this.a.get();
            if (e47Var != null && !e47Var.i()) {
                R(new oa6(this, qq5Var.asBinder(), t57Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final bcc c0(bcc bccVar) {
        String str;
        String str2 = (String) this.d.get(bccVar);
        if (str2 == null) {
            str2 = bccVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = bccVar.a;
            is4[] is4VarArr = bccVar.d;
            if (i < i2) {
                if (is4VarArr[i].n != null) {
                    is4[] is4VarArr2 = new is4[i2];
                    for (int i3 = 0; i3 < bccVar.a; i3++) {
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
                    return new bcc(str2, is4VarArr2);
                }
                i++;
            } else {
                return new bcc(str2, is4VarArr);
            }
        }
    }

    public final void d(qq5 qq5Var, final int i, final nia niaVar, final int i2, final u57 u57Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final e47 e47Var = (e47) this.a.get();
            if (e47Var != null && !e47Var.i()) {
                final IBinder asBinder = qq5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        w37 w37Var = x57.this.b;
                        b37 M = w37Var.M(asBinder);
                        if (M == null || !w37Var.X(M)) {
                            return;
                        }
                        nia niaVar2 = niaVar;
                        e47 e47Var2 = e47Var;
                        int i3 = i;
                        if (niaVar2 != null) {
                            if (!w37Var.b0(M, niaVar2)) {
                                x57.W(e47Var2, M, i3, new nja(-4));
                                return;
                            }
                        } else if (!w37Var.a0(M, i2)) {
                            x57.W(e47Var2, M, i3, new nja(-4));
                            return;
                        }
                        u57Var.k(e47Var2, M, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(b37 b37Var, jp8 jp8Var, int i) {
        if (jp8Var.m0(17)) {
            w37 w37Var = this.b;
            if (!w37Var.Z(b37Var, 17) && w37Var.Z(b37Var, 16)) {
                return jp8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        qq5 qq5Var;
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
                qq5 a = lv6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new h94(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                qq5 a2 = lv6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new te(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                qq5 a3 = lv6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new hi6((byte) 23)));
                    return true;
                }
                break;
            case 3005:
                qq5 a4 = lv6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new hi6((byte) 27)));
                    return true;
                }
                break;
            case 3006:
                qq5 a5 = lv6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new j94((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(lv6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) l0f.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                qq5 a6 = lv6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new m57(new ht6(new m12(bundle2, readLong, (byte) 9), new j57((byte) 11), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(lv6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) l0f.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(lv6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(lv6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                qq5 a7 = lv6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new m57(new ht6(new fg(readStrongBinder, readInt9, readLong2, (byte) 5), new j57((byte) 11), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                qq5 a8 = lv6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new j94((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                qq5 a9 = lv6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        nja a10 = nja.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            e47 e47Var = (e47) this.a.get();
                            if (e47Var != null && !e47Var.i()) {
                                R(new oa6(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                qq5 a11 = lv6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                e47 e47Var2 = (e47) weakReference.get();
                if (a11 != null && bundle4 != null && e47Var2 != null) {
                    try {
                        Context context = e47Var2.f;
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
                            lqd.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            aaf.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            w47 w47Var = new w47(str, callingPid, callingUid);
                            boolean F = zv9.C(context).F(w47Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            b37 b37Var = new b37(w47Var, i3, i4, F, new q57(a11, i4), a12.e);
                            e47 e47Var3 = (e47) weakReference.get();
                            if (e47Var3 != null && !e47Var3.i()) {
                                this.c.add(b37Var);
                                pmc.X(e47Var3.l, new y37(this, e47Var3, b37Var, a11));
                            } else {
                                aaf.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    aaf.a(a11);
                    break;
                }
                break;
            case 3016:
                qq5 a13 = lv6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) l0f.a(parcel, creator), (Bundle) l0f.a(parcel, creator), false);
                return true;
            case 3017:
                qq5 a14 = lv6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new te(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                qq5 a15 = lv6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new j94((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                qq5 a16 = lv6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new us6(new f57(this, readInt17, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3020:
                qq5 a17 = lv6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new us6(new c57(this, readInt19, readInt20), (byte) 6));
                    return true;
                }
                break;
            case 3021:
                qq5 a18 = lv6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new j57((byte) 6)));
                    return true;
                }
                break;
            case 3022:
                qq5 a19 = lv6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new vm0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                qq5 a20 = lv6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new ew2() {
                        @Override
                        public final void accept(Object obj) {
                            ((jp8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                qq5 a21 = lv6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new t57(this) {
                        public final x57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(b37 b37Var2, int i5) {
                            byte b = r2;
                            x57 x57Var = this.b;
                            switch (b) {
                                case 0:
                                    x57Var.S(b37Var2, i5, 11, x57.X(new j57((byte) 9)));
                                    return;
                                case 1:
                                    x57Var.Q(b37Var2, i5);
                                    return;
                                case 2:
                                    x57Var.S(b37Var2, i5, 3, x57.X(new j57((byte) 14)));
                                    return;
                                case 3:
                                    x57Var.S(b37Var2, i5, 12, x57.X(new j57((byte) 12)));
                                    return;
                                case 4:
                                    x57Var.S(b37Var2, i5, 1, x57.X(new j57((byte) 8)));
                                    return;
                                case 5:
                                    x57Var.S(b37Var2, i5, 9, x57.X(new j57((byte) 13)));
                                    return;
                                default:
                                    x57Var.S(b37Var2, i5, 7, x57.X(new j57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                qq5 a22 = lv6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new t57(this) {
                        public final x57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(b37 b37Var2, int i5) {
                            byte b = r2;
                            x57 x57Var = this.b;
                            switch (b) {
                                case 0:
                                    x57Var.S(b37Var2, i5, 11, x57.X(new j57((byte) 9)));
                                    return;
                                case 1:
                                    x57Var.Q(b37Var2, i5);
                                    return;
                                case 2:
                                    x57Var.S(b37Var2, i5, 3, x57.X(new j57((byte) 14)));
                                    return;
                                case 3:
                                    x57Var.S(b37Var2, i5, 12, x57.X(new j57((byte) 12)));
                                    return;
                                case 4:
                                    x57Var.S(b37Var2, i5, 1, x57.X(new j57((byte) 8)));
                                    return;
                                case 5:
                                    x57Var.S(b37Var2, i5, 9, x57.X(new j57((byte) 13)));
                                    return;
                                default:
                                    x57Var.S(b37Var2, i5, 7, x57.X(new j57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                qq5 a23 = lv6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new j57((byte) 4)));
                    return true;
                }
                break;
            case 3027:
                qq5 a24 = lv6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new us6(new jo8(bundle5.getFloat(jo8.e, 1.0f), bundle5.getFloat(jo8.f, 1.0f)), (byte) 5)));
                        break;
                    } catch (RuntimeException e3) {
                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                qq5 a25 = lv6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new h94(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                qq5 a26 = lv6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new m57(new ht6(new u57() {
                        @Override
                        public final Object k(e47 e47Var4, b37 b37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return e47Var4.k(b37Var2, zu5.u(lz6.a(b37Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return pye.b(e4);
                                    }
                                case 1:
                                    try {
                                        return e47Var4.k(b37Var2, zu5.u(lz6.a(b37Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return pye.b(e5);
                                    }
                                case 2:
                                    try {
                                        return e47Var4.k(b37Var2, zu5.u(lz6.a(b37Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return pye.b(e6);
                                    }
                                default:
                                    try {
                                        tz6 b2 = tz6.b(b37Var2.c, bundle7);
                                        e47Var4.t();
                                        e47Var4.t.j0(b2);
                                        return pye.c(new nja(0));
                                    } catch (RuntimeException e7) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return pye.b(e7);
                                    }
                            }
                        }
                    }, new hi6((byte) 29), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                qq5 a27 = lv6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new m57(new ht6(new u57() {
                        @Override
                        public final Object k(e47 e47Var4, b37 b37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return e47Var4.k(b37Var2, zu5.u(lz6.a(b37Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return pye.b(e4);
                                    }
                                case 1:
                                    try {
                                        return e47Var4.k(b37Var2, zu5.u(lz6.a(b37Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return pye.b(e5);
                                    }
                                case 2:
                                    try {
                                        return e47Var4.k(b37Var2, zu5.u(lz6.a(b37Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return pye.b(e6);
                                    }
                                default:
                                    try {
                                        tz6 b2 = tz6.b(b37Var2.c, bundle72);
                                        e47Var4.t();
                                        e47Var4.t.j0(b2);
                                        return pye.c(new nja(0));
                                    } catch (RuntimeException e7) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return pye.b(e7);
                                    }
                            }
                        }
                    }, new f57(this, readInt36, (byte) 1), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                qq5 a28 = lv6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new m57(new ht6(new u57() {
                        @Override
                        public final Object k(e47 e47Var4, b37 b37Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        zu5 a29 = o41.a(iBinder);
                                        wu5 p = zu5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(lz6.a(b37Var2.c, bundle8));
                                            i6++;
                                        }
                                        return e47Var4.k(b37Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return pye.b(e4);
                                    }
                                case 1:
                                    try {
                                        zu5 a30 = o41.a(iBinder);
                                        wu5 p2 = zu5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(lz6.a(b37Var2.c, bundle9));
                                            i6++;
                                        }
                                        return e47Var4.k(b37Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return pye.b(e5);
                                    }
                                default:
                                    try {
                                        zu5 a31 = o41.a(iBinder);
                                        wu5 p3 = zu5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(lz6.a(b37Var2.c, bundle10));
                                            i6++;
                                        }
                                        return e47Var4.k(b37Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return pye.b(e6);
                                    }
                            }
                        }
                    }, new hi6((byte) 28), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                qq5 a29 = lv6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new m57(new ht6(new u57() {
                        @Override
                        public final Object k(e47 e47Var4, b37 b37Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        zu5 a292 = o41.a(iBinder);
                                        wu5 p = zu5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(lz6.a(b37Var2.c, bundle8));
                                            i6++;
                                        }
                                        return e47Var4.k(b37Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return pye.b(e4);
                                    }
                                case 1:
                                    try {
                                        zu5 a30 = o41.a(iBinder);
                                        wu5 p2 = zu5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(lz6.a(b37Var2.c, bundle9));
                                            i6++;
                                        }
                                        return e47Var4.k(b37Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return pye.b(e5);
                                    }
                                default:
                                    try {
                                        zu5 a31 = o41.a(iBinder);
                                        wu5 p3 = zu5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(lz6.a(b37Var2.c, bundle10));
                                            i6++;
                                        }
                                        return e47Var4.k(b37Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return pye.b(e6);
                                    }
                            }
                        }
                    }, new f57(this, readInt39, (byte) 3), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                qq5 a30 = lv6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new m57(new u57() {
                        @Override
                        public final Object k(e47 e47Var4, b37 b37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return e47Var4.k(b37Var2, zu5.u(lz6.a(b37Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return pye.b(e4);
                                    }
                                case 1:
                                    try {
                                        return e47Var4.k(b37Var2, zu5.u(lz6.a(b37Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return pye.b(e5);
                                    }
                                case 2:
                                    try {
                                        return e47Var4.k(b37Var2, zu5.u(lz6.a(b37Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return pye.b(e6);
                                    }
                                default:
                                    try {
                                        tz6 b2 = tz6.b(b37Var2.c, bundle72);
                                        e47Var4.t();
                                        e47Var4.t.j0(b2);
                                        return pye.c(new nja(0));
                                    } catch (RuntimeException e7) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return pye.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                qq5 a31 = lv6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new t57(this) {
                        public final x57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(b37 b37Var2, int i5) {
                            byte b = r2;
                            x57 x57Var = this.b;
                            switch (b) {
                                case 0:
                                    x57Var.S(b37Var2, i5, 11, x57.X(new j57((byte) 9)));
                                    return;
                                case 1:
                                    x57Var.Q(b37Var2, i5);
                                    return;
                                case 2:
                                    x57Var.S(b37Var2, i5, 3, x57.X(new j57((byte) 14)));
                                    return;
                                case 3:
                                    x57Var.S(b37Var2, i5, 12, x57.X(new j57((byte) 12)));
                                    return;
                                case 4:
                                    x57Var.S(b37Var2, i5, 1, x57.X(new j57((byte) 8)));
                                    return;
                                case 5:
                                    x57Var.S(b37Var2, i5, 9, x57.X(new j57((byte) 13)));
                                    return;
                                default:
                                    x57Var.S(b37Var2, i5, 7, x57.X(new j57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                qq5 a32 = lv6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        e47 e47Var4 = (e47) this.a.get();
                        if (e47Var4 != null && !e47Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final x57 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    x57 x57Var = this.b;
                                    switch (b) {
                                        case 0:
                                            w37 w37Var = x57Var.b;
                                            w37Var.y0();
                                            b37 M = w37Var.M(iBinder);
                                            if (M != null) {
                                                w37Var.g0(M);
                                                return;
                                            }
                                            return;
                                        default:
                                            w37 w37Var2 = x57Var.b;
                                            b37 M2 = w37Var2.M(iBinder);
                                            if (M2 != null) {
                                                w37Var2.F(M2);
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
                qq5 a33 = lv6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new j57((byte) 3)));
                    return true;
                }
                break;
            case 3037:
                qq5 a34 = lv6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new us6(new f57(this, readInt44, (byte) 0), (byte) 6));
                    return true;
                }
                break;
            case 3038:
                qq5 a35 = lv6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new p50((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                qq5 a36 = lv6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new us6(new fg(this, readInt47, readLong4, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3040:
                qq5 a37 = lv6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new t57(this) {
                        public final x57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(b37 b37Var2, int i5) {
                            byte b = r2;
                            x57 x57Var = this.b;
                            switch (b) {
                                case 0:
                                    x57Var.S(b37Var2, i5, 11, x57.X(new j57((byte) 9)));
                                    return;
                                case 1:
                                    x57Var.Q(b37Var2, i5);
                                    return;
                                case 2:
                                    x57Var.S(b37Var2, i5, 3, x57.X(new j57((byte) 14)));
                                    return;
                                case 3:
                                    x57Var.S(b37Var2, i5, 12, x57.X(new j57((byte) 12)));
                                    return;
                                case 4:
                                    x57Var.S(b37Var2, i5, 1, x57.X(new j57((byte) 8)));
                                    return;
                                case 5:
                                    x57Var.S(b37Var2, i5, 9, x57.X(new j57((byte) 13)));
                                    return;
                                default:
                                    x57Var.S(b37Var2, i5, 7, x57.X(new j57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                qq5 a38 = lv6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new t57(this) {
                        public final x57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(b37 b37Var2, int i5) {
                            byte b = r2;
                            x57 x57Var = this.b;
                            switch (b) {
                                case 0:
                                    x57Var.S(b37Var2, i5, 11, x57.X(new j57((byte) 9)));
                                    return;
                                case 1:
                                    x57Var.Q(b37Var2, i5);
                                    return;
                                case 2:
                                    x57Var.S(b37Var2, i5, 3, x57.X(new j57((byte) 14)));
                                    return;
                                case 3:
                                    x57Var.S(b37Var2, i5, 12, x57.X(new j57((byte) 12)));
                                    return;
                                case 4:
                                    x57Var.S(b37Var2, i5, 1, x57.X(new j57((byte) 8)));
                                    return;
                                case 5:
                                    x57Var.S(b37Var2, i5, 9, x57.X(new j57((byte) 13)));
                                    return;
                                default:
                                    x57Var.S(b37Var2, i5, 7, x57.X(new j57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                qq5 a39 = lv6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new hi6((byte) 24)));
                    return true;
                }
                break;
            case 3043:
                qq5 a40 = lv6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new hi6((byte) 21)));
                    return true;
                }
                break;
            case 3044:
                qq5 a41 = lv6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) l0f.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new ht6(this, surface, (byte) 4)));
                    return true;
                }
                break;
            case 3045:
                qq5 a42 = lv6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        e47 e47Var5 = (e47) this.a.get();
                        if (e47Var5 != null && !e47Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final x57 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    x57 x57Var = this.b;
                                    switch (b) {
                                        case 0:
                                            w37 w37Var = x57Var.b;
                                            w37Var.y0();
                                            b37 M = w37Var.M(iBinder);
                                            if (M != null) {
                                                w37Var.g0(M);
                                                return;
                                            }
                                            return;
                                        default:
                                            w37 w37Var2 = x57Var.b;
                                            b37 M2 = w37Var2.M(iBinder);
                                            if (M2 != null) {
                                                w37Var2.F(M2);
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
                qq5 a43 = lv6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new t57(this) {
                        public final x57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(b37 b37Var2, int i5) {
                            byte b = r2;
                            x57 x57Var = this.b;
                            switch (b) {
                                case 0:
                                    x57Var.S(b37Var2, i5, 11, x57.X(new j57((byte) 9)));
                                    return;
                                case 1:
                                    x57Var.Q(b37Var2, i5);
                                    return;
                                case 2:
                                    x57Var.S(b37Var2, i5, 3, x57.X(new j57((byte) 14)));
                                    return;
                                case 3:
                                    x57Var.S(b37Var2, i5, 12, x57.X(new j57((byte) 12)));
                                    return;
                                case 4:
                                    x57Var.S(b37Var2, i5, 1, x57.X(new j57((byte) 8)));
                                    return;
                                case 5:
                                    x57Var.S(b37Var2, i5, 9, x57.X(new j57((byte) 13)));
                                    return;
                                default:
                                    x57Var.S(b37Var2, i5, 7, x57.X(new j57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                qq5 a44 = lv6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new t57(this) {
                        public final x57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(b37 b37Var2, int i5) {
                            byte b = r2;
                            x57 x57Var = this.b;
                            switch (b) {
                                case 0:
                                    x57Var.S(b37Var2, i5, 11, x57.X(new j57((byte) 9)));
                                    return;
                                case 1:
                                    x57Var.Q(b37Var2, i5);
                                    return;
                                case 2:
                                    x57Var.S(b37Var2, i5, 3, x57.X(new j57((byte) 14)));
                                    return;
                                case 3:
                                    x57Var.S(b37Var2, i5, 12, x57.X(new j57((byte) 12)));
                                    return;
                                case 4:
                                    x57Var.S(b37Var2, i5, 1, x57.X(new j57((byte) 8)));
                                    return;
                                case 5:
                                    x57Var.S(b37Var2, i5, 9, x57.X(new j57((byte) 13)));
                                    return;
                                default:
                                    x57Var.S(b37Var2, i5, 7, x57.X(new j57((byte) 10)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                qq5 a45 = lv6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new ht6(this, kcc.b(bundle9), (byte) 3)));
                        break;
                    } catch (RuntimeException e4) {
                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                qq5 a46 = lv6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        lqd.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new m57(new hi6(readString, vb9.a(bundle10)), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            lqd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                qq5 a47 = lv6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new m57(new j57(vb9.a(bundle11), (byte) 15), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                qq5 a48 = lv6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new vm0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                qq5 a49 = lv6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new te(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                qq5 a50 = lv6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new te(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                qq5 a51 = lv6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new ew2() {
                        @Override
                        public final void accept(Object obj) {
                            ((jp8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                qq5 a52 = lv6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new m57(new ht6(new u57() {
                        @Override
                        public final Object k(e47 e47Var42, b37 b37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return e47Var42.k(b37Var2, zu5.u(lz6.a(b37Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return pye.b(e42);
                                    }
                                case 1:
                                    try {
                                        return e47Var42.k(b37Var2, zu5.u(lz6.a(b37Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return pye.b(e52);
                                    }
                                case 2:
                                    try {
                                        return e47Var42.k(b37Var2, zu5.u(lz6.a(b37Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return pye.b(e62);
                                    }
                                default:
                                    try {
                                        tz6 b2 = tz6.b(b37Var2.c, bundle72);
                                        e47Var42.t();
                                        e47Var42.t.j0(b2);
                                        return pye.c(new nja(0));
                                    } catch (RuntimeException e7) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return pye.b(e7);
                                    }
                            }
                        }
                    }, new f57(this, readInt68, (byte) 2), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                qq5 a53 = lv6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new m57(new ht6(new u57() {
                        @Override
                        public final Object k(e47 e47Var42, b37 b37Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        zu5 a292 = o41.a(iBinder);
                                        wu5 p = zu5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(lz6.a(b37Var2.c, bundle82));
                                            i6++;
                                        }
                                        return e47Var42.k(b37Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return pye.b(e42);
                                    }
                                case 1:
                                    try {
                                        zu5 a302 = o41.a(iBinder);
                                        wu5 p2 = zu5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(lz6.a(b37Var2.c, bundle92));
                                            i6++;
                                        }
                                        return e47Var42.k(b37Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return pye.b(e52);
                                    }
                                default:
                                    try {
                                        zu5 a312 = o41.a(iBinder);
                                        wu5 p3 = zu5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(lz6.a(b37Var2.c, bundle102));
                                            i6++;
                                        }
                                        return e47Var42.k(b37Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return pye.b(e62);
                                    }
                            }
                        }
                    }, new c57(this, readInt70, readInt71), (byte) 6), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                qq5 a54 = lv6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new c61((byte) 10, y00.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                qq5 a55 = lv6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new hi6((byte) 20)));
                    return true;
                }
                break;
            case 3059:
                qq5 a56 = lv6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new j57((byte) 1)));
                    return true;
                }
                break;
            case 3060:
                qq5 a57 = lv6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) l0f.a(parcel, creator2);
                Bundle bundle15 = (Bundle) l0f.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    qq5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    qq5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(qq5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                qq5 a58 = lv6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) l0f.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new n01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                qq5 a59 = lv6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new c57(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                nz6 nz6Var = null;
                switch (i) {
                    case 4001:
                        qq5 a60 = lv6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    nz6Var = nz6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    lqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new m57(new j57(nz6Var, (byte) 2), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        qq5 a61 = lv6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                lqd.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new m57(new hi6(readString2, (byte) 25), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        qq5 a62 = lv6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                lqd.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                lqd.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                lqd.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        nz6Var = nz6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new m57(new hi6(readString3, readInt85, readInt86, nz6Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        qq5 a63 = lv6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                lqd.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        nz6Var = nz6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new m57(new j57(readString4, nz6Var, (byte) 7), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        qq5 a64 = lv6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                lqd.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                lqd.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                lqd.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        nz6Var = nz6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new m57(new j57(readString5, readInt89, readInt90, nz6Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        qq5 a65 = lv6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) l0f.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                lqd.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        nz6Var = nz6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        lqd.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new m57(new j57(readString6, nz6Var, (byte) 5), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        qq5 a66 = lv6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                lqd.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new m57(new hi6(readString7, (byte) 18), (byte) 0));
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
