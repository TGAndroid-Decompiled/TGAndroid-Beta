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
    public final bl2 b;
    public final CopyOnWriteArraySet c;
    public nh9 d;
    public th9 e;
    public int f;
    public uu5 i;
    public uu5 j;
    public int k;
    public cne l;
    public w57 m;
    public v57 n;

    public x57(d47 d47Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(d47Var);
        this.b = new bl2(d47Var);
        this.c = new CopyOnWriteArraySet();
        nh9 nh9Var = nh9.r;
        this.d = nh9Var;
        this.e = th9.h;
        this.i = nh9Var;
        this.j = nh9Var;
        this.k = 0;
    }

    public static void W(d47 d47Var, c37 c37Var, int i, mia miaVar) {
        try {
            b37 b37Var = c37Var.e;
            b37Var.getClass();
            b37Var.i(i, miaVar);
            d47Var.c.a(true, true);
        } catch (RemoteException e) {
            cdg.h("MediaSessionStub", "Failed to send result to controller " + c37Var, e);
        }
    }

    public static vl6 X(nv2 nv2Var) {
        return new vl6(new vl6(nv2Var, (byte) 11), (byte) 10);
    }

    public static se6 e(d47 d47Var, c37 c37Var, int i, u57 u57Var, nv2 nv2Var) {
        if (d47Var.i()) {
            return su5.b;
        }
        se6 se6Var = (se6) u57Var.h(d47Var, c37Var, i);
        ?? obj = new Object();
        se6Var.b(new t47(d47Var, obj, nv2Var, se6Var, (byte) 3), bs3.a);
        return obj;
    }

    public final void P(tq5 tq5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        nha nhaVar;
        Bundle p = t7f.p(bundle2);
        if (tq5Var != null && bundle != null && p != null) {
            try {
                int i2 = bundle.getInt(nha.h, 0);
                if (i2 != 0) {
                    nhaVar = new nha(i2);
                } else {
                    String string = bundle.getString(nha.i);
                    string.getClass();
                    Bundle p2 = t7f.p(bundle.getBundle(nha.j));
                    if (p2 == null) {
                        p2 = Bundle.EMPTY;
                    }
                    nhaVar = new nha(string, p2);
                }
                if (xo2.i(nhaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        d47 d47Var = (d47) this.a.get();
                        if (d47Var != null && !d47Var.i()) {
                            R(new pg(this, tq5Var.asBinder(), nhaVar, d47Var, i, tq5Var, (byte) 7));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(tq5Var, i, nhaVar, 0, new m57(new ji6(z, nhaVar, p), (byte) 1));
            } catch (RuntimeException e) {
                cdg.h("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(c37 c37Var, int i) {
        S(c37Var, i, 1, X(new ln6(this, c37Var, (byte) 10)));
    }

    public final void R(Runnable runnable) {
        d47 d47Var = (d47) this.a.get();
        if (d47Var != null) {
            t7f.c0(d47Var.l, runnable);
        }
    }

    public final void S(final c37 c37Var, final int i, int i2, final u57 u57Var) {
        boolean z;
        WeakReference weakReference = this.a;
        d47 d47Var = (d47) weakReference.get();
        if (d47Var != null) {
            if (Looper.myLooper() == d47Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
        }
        final d47 d47Var2 = (d47) weakReference.get();
        if (d47Var2 != null && !d47Var2.i()) {
            bl2 bl2Var = this.b;
            if (bl2Var.B(c37Var)) {
                if (!bl2Var.C(c37Var, i2)) {
                    W(d47Var2, c37Var, i, new mia(-4));
                    return;
                }
                dm5 dm5Var = d47Var2.e;
                d47Var2.q(c37Var);
                dm5Var.getClass();
                if (i2 == 27) {
                    u57Var.h(d47Var2, c37Var, i);
                    bl2Var.g(c37Var, i2, new Object());
                    return;
                }
                bl2Var.g(c37Var, i2, new su2() {
                    @Override
                    public final se6 run() {
                        return (se6) u57.this.h(d47Var2, c37Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        bl2 bl2Var = this.b;
        ((WeakReference) bl2Var.d).clear();
        dv5 t = bl2Var.t();
        int size = t.size();
        int i = 0;
        while (i < size) {
            Object obj = t.get(i);
            i++;
            c37 c37Var = (c37) obj;
            bl2Var.H(c37Var);
            b37 b37Var = c37Var.e;
            if (b37Var != null) {
                b37Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            b37 b37Var2 = ((c37) it.next()).e;
            if (b37Var2 != null) {
                b37Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(oo8 oo8Var, HashMap hashMap) {
        String str;
        Object obj = oo8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(oo8 oo8Var, HashMap hashMap) {
        String str;
        Object obj = oo8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(tq5 tq5Var, int i, Bundle bundle, boolean z) {
        if (tq5Var != null && bundle != null) {
            b(tq5Var, i, 31, new m57(new ln6(new j61(bundle, z, (byte) 9), new j57((byte) 15), (byte) 8), (byte) 1));
        }
    }

    public final void Z(tq5 tq5Var, int i, IBinder iBinder, boolean z) {
        if (tq5Var != null && iBinder != null) {
            b(tq5Var, i, 20, new m57(new ln6(new j61(iBinder, z, (byte) 11), new j57((byte) 15), (byte) 8), (byte) 1));
        }
    }

    public final oo8 a(oo8 oo8Var) {
        Object obj;
        Object obj2 = oo8Var.a;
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
        int i = oo8Var.b;
        Object obj3 = obj;
        nz6 nz6Var = oo8Var.c;
        Object obj4 = oo8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new oo8(obj2, i, nz6Var, obj3, oo8Var.e, oo8Var.f, oo8Var.g, oo8Var.h, oo8Var.i);
    }

    public final wo8 a0(wo8 wo8Var) {
        w57 w57Var;
        fxe fxeVar;
        boolean z;
        cne cneVar = wo8Var.j;
        oo8 oo8Var = wo8Var.d;
        oo8 oo8Var2 = wo8Var.e;
        jia jiaVar = wo8Var.c;
        if (cneVar.p()) {
            return wo8Var;
        }
        if (!Objects.equals(this.l, cneVar) || (w57Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            bne bneVar = new bne();
            for (int i = 0; i < cneVar.o(); i++) {
                cneVar.n(i, bneVar);
                Object obj = bneVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(bneVar.a);
                    Object obj2 = bneVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = t7f.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            zme zmeVar = new zme();
            for (int i3 = 0; i3 < cneVar.h(); i3++) {
                cneVar.f(i3, zmeVar, true);
                Object obj3 = zmeVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(zmeVar.b);
                    Object obj4 = zmeVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = t7f.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = zmeVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(zmeVar.a);
                    Object obj6 = zmeVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = t7f.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(jiaVar.a, hashMap);
            V(oo8Var, hashMap);
            V(oo8Var2, hashMap);
            U(jiaVar.a, hashMap2);
            U(oo8Var, hashMap2);
            U(oo8Var2, hashMap2);
            this.i = uu5.j(hashMap);
            this.j = uu5.j(hashMap2);
            this.l = cneVar;
            w57Var = new w57(cneVar, this.i, this.j);
            this.m = w57Var;
        }
        jia jiaVar2 = new jia(a(jiaVar.a), jiaVar.b, jiaVar.c, jiaVar.d, jiaVar.e, jiaVar.f, jiaVar.g, jiaVar.h, jiaVar.i, jiaVar.j);
        oo8 a = a(oo8Var);
        oo8 a2 = a(oo8Var2);
        n94 n94Var = wo8Var.a;
        int i6 = wo8Var.b;
        int i7 = wo8Var.f;
        zn8 zn8Var = wo8Var.g;
        int i8 = wo8Var.h;
        boolean z2 = wo8Var.i;
        int i9 = wo8Var.k;
        edf edfVar = wo8Var.l;
        vz6 vz6Var = wo8Var.m;
        float f = wo8Var.n;
        float f2 = wo8Var.o;
        int i10 = wo8Var.p;
        n10 n10Var = wo8Var.q;
        k63 k63Var = wo8Var.r;
        hi3 hi3Var = wo8Var.s;
        int i11 = wo8Var.t;
        boolean z3 = wo8Var.u;
        boolean z4 = wo8Var.v;
        int i12 = wo8Var.w;
        boolean z5 = wo8Var.x;
        boolean z6 = wo8Var.y;
        int i13 = wo8Var.z;
        int i14 = wo8Var.A;
        vz6 vz6Var2 = wo8Var.B;
        long j = wo8Var.C;
        long j2 = wo8Var.D;
        long j3 = wo8Var.E;
        ixe ixeVar = wo8Var.F;
        fxe fxeVar2 = wo8Var.G;
        if (!w57Var.p()) {
            fxeVar = fxeVar2;
            if (jiaVar2.a.b >= w57Var.e.o()) {
                z = false;
                evh.q(z);
                return new wo8(n94Var, i6, jiaVar2, a, a2, i7, zn8Var, i8, z2, edfVar, w57Var, i9, vz6Var, f, f2, n10Var, i10, k63Var, hi3Var, i11, z3, z4, i12, i13, i14, z5, z6, vz6Var2, j, j2, j3, ixeVar, fxeVar);
            }
        } else {
            fxeVar = fxeVar2;
        }
        z = true;
        evh.q(z);
        return new wo8(n94Var, i6, jiaVar2, a, a2, i7, zn8Var, i8, z2, edfVar, w57Var, i9, vz6Var, f, f2, n10Var, i10, k63Var, hi3Var, i11, z3, z4, i12, i13, i14, z5, z6, vz6Var2, j, j2, j3, ixeVar, fxeVar);
    }

    public final void b(tq5 tq5Var, int i, int i2, u57 u57Var) {
        c(tq5Var, i, new w94(this, i2, u57Var));
    }

    public final wo8 b0(wo8 wo8Var) {
        dv5 dv5Var = wo8Var.F.a;
        ?? wqVar = new wq(4);
        wq wqVar2 = new wq(4);
        for (int i = 0; i < dv5Var.size(); i++) {
            wwe wweVar = ((hxe) dv5Var.get(i)).b;
            String str = wweVar.b;
            String str2 = (String) this.d.get(wweVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = t7f.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            wqVar.E(wweVar, str2);
            wqVar2.x(str, str2);
        }
        this.d = wqVar.D();
        this.e = wqVar2.d(false);
        bv5 p = dv5.p();
        for (int i3 = 0; i3 < dv5Var.size(); i3++) {
            hxe hxeVar = (hxe) dv5Var.get(i3);
            p.c(new hxe(c0(hxeVar.b), hxeVar.c, hxeVar.d, hxeVar.e));
        }
        wo8 a = wo8Var.a(new ixe(p.g()));
        fxe fxeVar = a.G;
        if (fxeVar.H.isEmpty()) {
            return a;
        }
        exe c = fxeVar.a().c();
        b5f n = fxeVar.H.values().n();
        while (n.hasNext()) {
            cxe cxeVar = (cxe) n.next();
            c.a(new cxe(c0(cxeVar.a), cxeVar.b));
        }
        return a.d(c.b());
    }

    public final void c(tq5 tq5Var, int i, t57 t57Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            d47 d47Var = (d47) this.a.get();
            if (d47Var != null && !d47Var.i()) {
                R(new ua6(this, tq5Var.asBinder(), t57Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final wwe c0(wwe wweVar) {
        String str;
        String str2 = (String) this.d.get(wweVar);
        if (str2 == null) {
            str2 = wweVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = wweVar.a;
            dt4[] dt4VarArr = wweVar.d;
            if (i < i2) {
                if (dt4VarArr[i].n != null) {
                    dt4[] dt4VarArr2 = new dt4[i2];
                    for (int i3 = 0; i3 < wweVar.a; i3++) {
                        dt4 dt4Var = dt4VarArr[i3];
                        String str3 = dt4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            ct4 a = dt4Var.a();
                            a.m = str;
                            dt4VarArr2[i3] = new dt4(a);
                        } else {
                            dt4VarArr2[i3] = dt4Var;
                        }
                    }
                    return new wwe(str2, dt4VarArr2);
                }
                i++;
            } else {
                return new wwe(str2, dt4VarArr);
            }
        }
    }

    public final void d(tq5 tq5Var, final int i, final nha nhaVar, final int i2, final u57 u57Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final d47 d47Var = (d47) this.a.get();
            if (d47Var != null && !d47Var.i()) {
                final IBinder asBinder = tq5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        bl2 bl2Var = x57.this.b;
                        c37 u = bl2Var.u(asBinder);
                        if (u == null || !bl2Var.B(u)) {
                            return;
                        }
                        nha nhaVar2 = nhaVar;
                        d47 d47Var2 = d47Var;
                        int i3 = i;
                        if (nhaVar2 != null) {
                            if (!bl2Var.E(u, nhaVar2)) {
                                x57.W(d47Var2, u, i3, new mia(-4));
                                return;
                            }
                        } else if (!bl2Var.D(u, i2)) {
                            x57.W(d47Var2, u, i3, new mia(-4));
                            return;
                        }
                        u57Var.h(d47Var2, u, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(c37 c37Var, ap8 ap8Var, int i) {
        if (ap8Var.m0(17)) {
            bl2 bl2Var = this.b;
            if (!bl2Var.C(c37Var, 17) && bl2Var.C(c37Var, 16)) {
                return ap8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        tq5 tq5Var;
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
                tq5 a = nv6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new qc(readFloat, (byte) 4)));
                    break;
                }
                break;
            case 3003:
                tq5 a2 = nv6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new xf(readInt3, (byte) 10)));
                    return true;
                }
                break;
            case 3004:
                tq5 a3 = nv6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new ji6((byte) 27)));
                    return true;
                }
                break;
            case 3005:
                tq5 a4 = nv6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new j57((byte) 1)));
                    return true;
                }
                break;
            case 3006:
                tq5 a5 = nv6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new v94((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(nv6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) onh.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                tq5 a6 = nv6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new m57(new ln6(new j12(bundle2, readLong, (byte) 9), new j57((byte) 15), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(nv6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) onh.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(nv6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(nv6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                tq5 a7 = nv6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new m57(new ln6(new ch(readStrongBinder, readInt9, readLong2, (byte) 5), new j57((byte) 15), (byte) 8), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                tq5 a8 = nv6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new v94((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                tq5 a9 = nv6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        mia a10 = mia.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            d47 d47Var = (d47) this.a.get();
                            if (d47Var != null && !d47Var.i()) {
                                R(new ua6(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                tq5 a11 = nv6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                d47 d47Var2 = (d47) weakReference.get();
                if (a11 != null && bundle4 != null && d47Var2 != null) {
                    try {
                        Context context = d47Var2.f;
                        uu2 a12 = uu2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            cdg.g("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            ixh.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            w47 w47Var = new w47(str, callingPid, callingUid);
                            boolean L0 = yu9.J0(context).L0(w47Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            c37 c37Var = new c37(w47Var, i3, i4, L0, new q57(a11, i4), a12.e);
                            d47 d47Var3 = (d47) weakReference.get();
                            if (d47Var3 != null && !d47Var3.i()) {
                                this.c.add(c37Var);
                                t7f.c0(d47Var3.l, new t47(this, d47Var3, c37Var, a11, (byte) 2));
                            } else {
                                ixh.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    ixh.a(a11);
                    break;
                }
                break;
            case 3016:
                tq5 a13 = nv6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) onh.a(parcel, creator), (Bundle) onh.a(parcel, creator), false);
                return true;
            case 3017:
                tq5 a14 = nv6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new xf(readInt14, (byte) 9)));
                    return true;
                }
                break;
            case 3018:
                tq5 a15 = nv6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new v94((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                tq5 a16 = nv6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new vl6(new f57(this, readInt17, (byte) 4), (byte) 10));
                    return true;
                }
                break;
            case 3020:
                tq5 a17 = nv6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new vl6(new c57(this, readInt19, readInt20), (byte) 10));
                    return true;
                }
                break;
            case 3021:
                tq5 a18 = nv6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new j57((byte) 10)));
                    return true;
                }
                break;
            case 3022:
                tq5 a19 = nv6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new ln0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                tq5 a20 = nv6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new nv2() {
                        @Override
                        public final void accept(Object obj) {
                            ((ap8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                tq5 a21 = nv6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new t57(this) {
                        public final x57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(c37 c37Var2, int i5) {
                            byte b = r2;
                            x57 x57Var = this.b;
                            switch (b) {
                                case 0:
                                    x57Var.S(c37Var2, i5, 11, x57.X(new j57((byte) 13)));
                                    return;
                                case 1:
                                    x57Var.Q(c37Var2, i5);
                                    return;
                                case 2:
                                    x57Var.S(c37Var2, i5, 3, x57.X(new j57((byte) 18)));
                                    return;
                                case 3:
                                    x57Var.S(c37Var2, i5, 12, x57.X(new j57((byte) 16)));
                                    return;
                                case 4:
                                    x57Var.S(c37Var2, i5, 1, x57.X(new j57((byte) 12)));
                                    return;
                                case 5:
                                    x57Var.S(c37Var2, i5, 9, x57.X(new j57((byte) 17)));
                                    return;
                                default:
                                    x57Var.S(c37Var2, i5, 7, x57.X(new j57((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                tq5 a22 = nv6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new t57(this) {
                        public final x57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(c37 c37Var2, int i5) {
                            byte b = r2;
                            x57 x57Var = this.b;
                            switch (b) {
                                case 0:
                                    x57Var.S(c37Var2, i5, 11, x57.X(new j57((byte) 13)));
                                    return;
                                case 1:
                                    x57Var.Q(c37Var2, i5);
                                    return;
                                case 2:
                                    x57Var.S(c37Var2, i5, 3, x57.X(new j57((byte) 18)));
                                    return;
                                case 3:
                                    x57Var.S(c37Var2, i5, 12, x57.X(new j57((byte) 16)));
                                    return;
                                case 4:
                                    x57Var.S(c37Var2, i5, 1, x57.X(new j57((byte) 12)));
                                    return;
                                case 5:
                                    x57Var.S(c37Var2, i5, 9, x57.X(new j57((byte) 17)));
                                    return;
                                default:
                                    x57Var.S(c37Var2, i5, 7, x57.X(new j57((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                tq5 a23 = nv6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new j57((byte) 8)));
                    return true;
                }
                break;
            case 3027:
                tq5 a24 = nv6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new vl6(new zn8(bundle5.getFloat(zn8.e, 1.0f), bundle5.getFloat(zn8.f, 1.0f)), (byte) 9)));
                        break;
                    } catch (RuntimeException e3) {
                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                tq5 a25 = nv6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new qc(readFloat2, (byte) 3)));
                    return true;
                }
                break;
            case 3029:
                tq5 a26 = nv6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new m57(new ln6(new u57() {
                        @Override
                        public final Object h(d47 d47Var4, c37 c37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return d47Var4.k(c37Var2, dv5.u(nz6.a(c37Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return bmh.b(e4);
                                    }
                                case 1:
                                    try {
                                        return d47Var4.k(c37Var2, dv5.u(nz6.a(c37Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return bmh.b(e5);
                                    }
                                case 2:
                                    try {
                                        return d47Var4.k(c37Var2, dv5.u(nz6.a(c37Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return bmh.b(e6);
                                    }
                                default:
                                    try {
                                        vz6 b2 = vz6.b(c37Var2.c, bundle7);
                                        d47Var4.t();
                                        d47Var4.t.j0(b2);
                                        return bmh.c(new mia(0));
                                    } catch (RuntimeException e7) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return bmh.b(e7);
                                    }
                            }
                        }
                    }, new j57((byte) 3), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                tq5 a27 = nv6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new m57(new ln6(new u57() {
                        @Override
                        public final Object h(d47 d47Var4, c37 c37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return d47Var4.k(c37Var2, dv5.u(nz6.a(c37Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return bmh.b(e4);
                                    }
                                case 1:
                                    try {
                                        return d47Var4.k(c37Var2, dv5.u(nz6.a(c37Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return bmh.b(e5);
                                    }
                                case 2:
                                    try {
                                        return d47Var4.k(c37Var2, dv5.u(nz6.a(c37Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return bmh.b(e6);
                                    }
                                default:
                                    try {
                                        vz6 b2 = vz6.b(c37Var2.c, bundle72);
                                        d47Var4.t();
                                        d47Var4.t.j0(b2);
                                        return bmh.c(new mia(0));
                                    } catch (RuntimeException e7) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return bmh.b(e7);
                                    }
                            }
                        }
                    }, new f57(this, readInt36, (byte) 1), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                tq5 a28 = nv6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new m57(new ln6(new u57() {
                        @Override
                        public final Object h(d47 d47Var4, c37 c37Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        dv5 a29 = w41.a(iBinder);
                                        bv5 p = dv5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(nz6.a(c37Var2.c, bundle8));
                                            i6++;
                                        }
                                        return d47Var4.k(c37Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return bmh.b(e4);
                                    }
                                case 1:
                                    try {
                                        dv5 a30 = w41.a(iBinder);
                                        bv5 p2 = dv5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(nz6.a(c37Var2.c, bundle9));
                                            i6++;
                                        }
                                        return d47Var4.k(c37Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return bmh.b(e5);
                                    }
                                default:
                                    try {
                                        dv5 a31 = w41.a(iBinder);
                                        bv5 p3 = dv5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(nz6.a(c37Var2.c, bundle10));
                                            i6++;
                                        }
                                        return d47Var4.k(c37Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return bmh.b(e6);
                                    }
                            }
                        }
                    }, new j57((byte) 2), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                tq5 a29 = nv6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new m57(new ln6(new u57() {
                        @Override
                        public final Object h(d47 d47Var4, c37 c37Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        dv5 a292 = w41.a(iBinder);
                                        bv5 p = dv5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(nz6.a(c37Var2.c, bundle8));
                                            i6++;
                                        }
                                        return d47Var4.k(c37Var2, p.g());
                                    } catch (RuntimeException e4) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return bmh.b(e4);
                                    }
                                case 1:
                                    try {
                                        dv5 a30 = w41.a(iBinder);
                                        bv5 p2 = dv5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(nz6.a(c37Var2.c, bundle9));
                                            i6++;
                                        }
                                        return d47Var4.k(c37Var2, p2.g());
                                    } catch (RuntimeException e5) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return bmh.b(e5);
                                    }
                                default:
                                    try {
                                        dv5 a31 = w41.a(iBinder);
                                        bv5 p3 = dv5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(nz6.a(c37Var2.c, bundle10));
                                            i6++;
                                        }
                                        return d47Var4.k(c37Var2, p3.g());
                                    } catch (RuntimeException e6) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return bmh.b(e6);
                                    }
                            }
                        }
                    }, new f57(this, readInt39, (byte) 3), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                tq5 a30 = nv6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new m57(new u57() {
                        @Override
                        public final Object h(d47 d47Var4, c37 c37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return d47Var4.k(c37Var2, dv5.u(nz6.a(c37Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return bmh.b(e4);
                                    }
                                case 1:
                                    try {
                                        return d47Var4.k(c37Var2, dv5.u(nz6.a(c37Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return bmh.b(e5);
                                    }
                                case 2:
                                    try {
                                        return d47Var4.k(c37Var2, dv5.u(nz6.a(c37Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return bmh.b(e6);
                                    }
                                default:
                                    try {
                                        vz6 b2 = vz6.b(c37Var2.c, bundle72);
                                        d47Var4.t();
                                        d47Var4.t.j0(b2);
                                        return bmh.c(new mia(0));
                                    } catch (RuntimeException e7) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return bmh.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                tq5 a31 = nv6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new t57(this) {
                        public final x57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(c37 c37Var2, int i5) {
                            byte b = r2;
                            x57 x57Var = this.b;
                            switch (b) {
                                case 0:
                                    x57Var.S(c37Var2, i5, 11, x57.X(new j57((byte) 13)));
                                    return;
                                case 1:
                                    x57Var.Q(c37Var2, i5);
                                    return;
                                case 2:
                                    x57Var.S(c37Var2, i5, 3, x57.X(new j57((byte) 18)));
                                    return;
                                case 3:
                                    x57Var.S(c37Var2, i5, 12, x57.X(new j57((byte) 16)));
                                    return;
                                case 4:
                                    x57Var.S(c37Var2, i5, 1, x57.X(new j57((byte) 12)));
                                    return;
                                case 5:
                                    x57Var.S(c37Var2, i5, 9, x57.X(new j57((byte) 17)));
                                    return;
                                default:
                                    x57Var.S(c37Var2, i5, 7, x57.X(new j57((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                tq5 a32 = nv6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        d47 d47Var4 = (d47) this.a.get();
                        if (d47Var4 != null && !d47Var4.i()) {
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
                                            bl2 bl2Var = x57Var.b;
                                            bl2Var.K();
                                            c37 u = bl2Var.u(iBinder);
                                            if (u != null) {
                                                bl2Var.H(u);
                                                return;
                                            }
                                            return;
                                        default:
                                            bl2 bl2Var2 = x57Var.b;
                                            c37 u2 = bl2Var2.u(iBinder);
                                            if (u2 != null) {
                                                bl2Var2.q(u2);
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
                tq5 a33 = nv6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new j57((byte) 7)));
                    return true;
                }
                break;
            case 3037:
                tq5 a34 = nv6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new vl6(new f57(this, readInt44, (byte) 0), (byte) 10));
                    return true;
                }
                break;
            case 3038:
                tq5 a35 = nv6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new j60((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                tq5 a36 = nv6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new vl6(new ch(this, readInt47, readLong4, (byte) 4), (byte) 10));
                    return true;
                }
                break;
            case 3040:
                tq5 a37 = nv6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new t57(this) {
                        public final x57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(c37 c37Var2, int i5) {
                            byte b = r2;
                            x57 x57Var = this.b;
                            switch (b) {
                                case 0:
                                    x57Var.S(c37Var2, i5, 11, x57.X(new j57((byte) 13)));
                                    return;
                                case 1:
                                    x57Var.Q(c37Var2, i5);
                                    return;
                                case 2:
                                    x57Var.S(c37Var2, i5, 3, x57.X(new j57((byte) 18)));
                                    return;
                                case 3:
                                    x57Var.S(c37Var2, i5, 12, x57.X(new j57((byte) 16)));
                                    return;
                                case 4:
                                    x57Var.S(c37Var2, i5, 1, x57.X(new j57((byte) 12)));
                                    return;
                                case 5:
                                    x57Var.S(c37Var2, i5, 9, x57.X(new j57((byte) 17)));
                                    return;
                                default:
                                    x57Var.S(c37Var2, i5, 7, x57.X(new j57((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                tq5 a38 = nv6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new t57(this) {
                        public final x57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(c37 c37Var2, int i5) {
                            byte b = r2;
                            x57 x57Var = this.b;
                            switch (b) {
                                case 0:
                                    x57Var.S(c37Var2, i5, 11, x57.X(new j57((byte) 13)));
                                    return;
                                case 1:
                                    x57Var.Q(c37Var2, i5);
                                    return;
                                case 2:
                                    x57Var.S(c37Var2, i5, 3, x57.X(new j57((byte) 18)));
                                    return;
                                case 3:
                                    x57Var.S(c37Var2, i5, 12, x57.X(new j57((byte) 16)));
                                    return;
                                case 4:
                                    x57Var.S(c37Var2, i5, 1, x57.X(new j57((byte) 12)));
                                    return;
                                case 5:
                                    x57Var.S(c37Var2, i5, 9, x57.X(new j57((byte) 17)));
                                    return;
                                default:
                                    x57Var.S(c37Var2, i5, 7, x57.X(new j57((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                tq5 a39 = nv6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new ji6((byte) 28)));
                    return true;
                }
                break;
            case 3043:
                tq5 a40 = nv6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new ji6((byte) 25)));
                    return true;
                }
                break;
            case 3044:
                tq5 a41 = nv6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) onh.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new ln6(this, surface, (byte) 7)));
                    return true;
                }
                break;
            case 3045:
                tq5 a42 = nv6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        d47 d47Var5 = (d47) this.a.get();
                        if (d47Var5 != null && !d47Var5.i()) {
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
                                            bl2 bl2Var = x57Var.b;
                                            bl2Var.K();
                                            c37 u = bl2Var.u(iBinder);
                                            if (u != null) {
                                                bl2Var.H(u);
                                                return;
                                            }
                                            return;
                                        default:
                                            bl2 bl2Var2 = x57Var.b;
                                            c37 u2 = bl2Var2.u(iBinder);
                                            if (u2 != null) {
                                                bl2Var2.q(u2);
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
                tq5 a43 = nv6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new t57(this) {
                        public final x57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(c37 c37Var2, int i5) {
                            byte b = r2;
                            x57 x57Var = this.b;
                            switch (b) {
                                case 0:
                                    x57Var.S(c37Var2, i5, 11, x57.X(new j57((byte) 13)));
                                    return;
                                case 1:
                                    x57Var.Q(c37Var2, i5);
                                    return;
                                case 2:
                                    x57Var.S(c37Var2, i5, 3, x57.X(new j57((byte) 18)));
                                    return;
                                case 3:
                                    x57Var.S(c37Var2, i5, 12, x57.X(new j57((byte) 16)));
                                    return;
                                case 4:
                                    x57Var.S(c37Var2, i5, 1, x57.X(new j57((byte) 12)));
                                    return;
                                case 5:
                                    x57Var.S(c37Var2, i5, 9, x57.X(new j57((byte) 17)));
                                    return;
                                default:
                                    x57Var.S(c37Var2, i5, 7, x57.X(new j57((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                tq5 a44 = nv6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new t57(this) {
                        public final x57 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(c37 c37Var2, int i5) {
                            byte b = r2;
                            x57 x57Var = this.b;
                            switch (b) {
                                case 0:
                                    x57Var.S(c37Var2, i5, 11, x57.X(new j57((byte) 13)));
                                    return;
                                case 1:
                                    x57Var.Q(c37Var2, i5);
                                    return;
                                case 2:
                                    x57Var.S(c37Var2, i5, 3, x57.X(new j57((byte) 18)));
                                    return;
                                case 3:
                                    x57Var.S(c37Var2, i5, 12, x57.X(new j57((byte) 16)));
                                    return;
                                case 4:
                                    x57Var.S(c37Var2, i5, 1, x57.X(new j57((byte) 12)));
                                    return;
                                case 5:
                                    x57Var.S(c37Var2, i5, 9, x57.X(new j57((byte) 17)));
                                    return;
                                default:
                                    x57Var.S(c37Var2, i5, 7, x57.X(new j57((byte) 14)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                tq5 a45 = nv6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new ln6(this, fxe.b(bundle9), (byte) 6)));
                        break;
                    } catch (RuntimeException e4) {
                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                tq5 a46 = nv6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        cdg.g("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new m57(new j57(readString, hb9.a(bundle10), (byte) 0), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            cdg.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                tq5 a47 = nv6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new m57(new j57(hb9.a(bundle11), (byte) 19), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                tq5 a48 = nv6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new ln0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                tq5 a49 = nv6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new xf(readInt62, (byte) 8)));
                    return true;
                }
                break;
            case 3053:
                tq5 a50 = nv6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new xf(readInt64, (byte) 7)));
                    return true;
                }
                break;
            case 3054:
                tq5 a51 = nv6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new nv2() {
                        @Override
                        public final void accept(Object obj) {
                            ((ap8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                tq5 a52 = nv6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new m57(new ln6(new u57() {
                        @Override
                        public final Object h(d47 d47Var42, c37 c37Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return d47Var42.k(c37Var2, dv5.u(nz6.a(c37Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return bmh.b(e42);
                                    }
                                case 1:
                                    try {
                                        return d47Var42.k(c37Var2, dv5.u(nz6.a(c37Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return bmh.b(e52);
                                    }
                                case 2:
                                    try {
                                        return d47Var42.k(c37Var2, dv5.u(nz6.a(c37Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return bmh.b(e62);
                                    }
                                default:
                                    try {
                                        vz6 b2 = vz6.b(c37Var2.c, bundle72);
                                        d47Var42.t();
                                        d47Var42.t.j0(b2);
                                        return bmh.c(new mia(0));
                                    } catch (RuntimeException e7) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return bmh.b(e7);
                                    }
                            }
                        }
                    }, new f57(this, readInt68, (byte) 2), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                tq5 a53 = nv6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new m57(new ln6(new u57() {
                        @Override
                        public final Object h(d47 d47Var42, c37 c37Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        dv5 a292 = w41.a(iBinder);
                                        bv5 p = dv5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(nz6.a(c37Var2.c, bundle82));
                                            i6++;
                                        }
                                        return d47Var42.k(c37Var2, p.g());
                                    } catch (RuntimeException e42) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return bmh.b(e42);
                                    }
                                case 1:
                                    try {
                                        dv5 a302 = w41.a(iBinder);
                                        bv5 p2 = dv5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(nz6.a(c37Var2.c, bundle92));
                                            i6++;
                                        }
                                        return d47Var42.k(c37Var2, p2.g());
                                    } catch (RuntimeException e52) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return bmh.b(e52);
                                    }
                                default:
                                    try {
                                        dv5 a312 = w41.a(iBinder);
                                        bv5 p3 = dv5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(nz6.a(c37Var2.c, bundle102));
                                            i6++;
                                        }
                                        return d47Var42.k(c37Var2, p3.g());
                                    } catch (RuntimeException e62) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return bmh.b(e62);
                                    }
                            }
                        }
                    }, new c57(this, readInt70, readInt71), (byte) 9), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                tq5 a54 = nv6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new j61(n10.a(bundle13), z6, (byte) 10)));
                        break;
                    } catch (RuntimeException e7) {
                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                tq5 a55 = nv6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new ji6((byte) 24)));
                    return true;
                }
                break;
            case 3059:
                tq5 a56 = nv6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new j57((byte) 5)));
                    return true;
                }
                break;
            case 3060:
                tq5 a57 = nv6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) onh.a(parcel, creator2);
                Bundle bundle15 = (Bundle) onh.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    tq5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    tq5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(tq5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                tq5 a58 = nv6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) onh.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new v01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                tq5 a59 = nv6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new c57(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                pz6 pz6Var = null;
                switch (i) {
                    case 4001:
                        tq5 a60 = nv6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    pz6Var = pz6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    cdg.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new m57(new j57(pz6Var, (byte) 6), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        tq5 a61 = nv6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                cdg.g("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new m57(new ji6(readString2, (byte) 29), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        tq5 a62 = nv6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                cdg.g("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                cdg.g("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                cdg.g("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        pz6Var = pz6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new m57(new ji6(readString3, readInt85, readInt86, pz6Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        tq5 a63 = nv6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                cdg.g("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        pz6Var = pz6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new m57(new j57(readString4, pz6Var, (byte) 11), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        tq5 a64 = nv6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                cdg.g("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                cdg.g("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                cdg.g("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        pz6Var = pz6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new m57(new j57(readString5, readInt89, readInt90, pz6Var), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        tq5 a65 = nv6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) onh.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                cdg.g("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        pz6Var = pz6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        cdg.h("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new m57(new j57(readString6, pz6Var, (byte) 9), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        tq5 a66 = nv6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                cdg.g("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new m57(new ji6(readString7, (byte) 22), (byte) 0));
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
