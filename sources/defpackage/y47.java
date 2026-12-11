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
public final class y47 extends Binder implements IInterface {
    public final WeakReference a;
    public final x27 b;
    public final CopyOnWriteArraySet c;
    public ch9 d;
    public ih9 e;
    public int f;
    public rt5 i;
    public rt5 j;
    public int k;
    public j0c l;
    public x47 m;
    public w47 n;

    public y47(e37 e37Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(e37Var);
        this.b = new x27(e37Var);
        this.c = new CopyOnWriteArraySet();
        ch9 ch9Var = ch9.r;
        this.d = ch9Var;
        this.e = ih9.h;
        this.i = ch9Var;
        this.j = ch9Var;
        this.k = 0;
    }

    public static void W(e37 e37Var, d27 d27Var, int i, yha yhaVar) {
        try {
            c27 c27Var = d27Var.e;
            c27Var.getClass();
            c27Var.g(i, yhaVar);
            e37Var.c.a(true, true);
        } catch (RemoteException e) {
            hod.g("MediaSessionStub", "Failed to send result to controller " + d27Var, e);
        }
    }

    public static cp6 X(sv2 sv2Var) {
        return new cp6(new cp6(sv2Var, (byte) 8), (byte) 7);
    }

    public static pd6 e(e37 e37Var, d27 d27Var, int i, v47 v47Var, sv2 sv2Var) {
        if (e37Var.i()) {
            return pt5.b;
        }
        pd6 pd6Var = (pd6) v47Var.n(e37Var, d27Var, i);
        ?? obj = new Object();
        pd6Var.b(new u37(e37Var, obj, sv2Var, pd6Var, (byte) 3), vq3.a);
        return obj;
    }

    public final void P(sp5 sp5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        zga zgaVar;
        Bundle o = nkc.o(bundle2);
        if (sp5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(zga.h, 0);
                if (i2 != 0) {
                    zgaVar = new zga(i2);
                } else {
                    String string = bundle.getString(zga.i);
                    string.getClass();
                    Bundle o2 = nkc.o(bundle.getBundle(zga.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    zgaVar = new zga(string, o2);
                }
                if (bp2.i(zgaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        e37 e37Var = (e37) this.a.get();
                        if (e37Var != null && !e37Var.i()) {
                            R(new nf(this, sp5Var.asBinder(), zgaVar, e37Var, i, sp5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(sp5Var, i, zgaVar, 0, new n47(new ih6(z, zgaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                hod.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(d27 d27Var, int i) {
        S(d27Var, i, 1, X(new ms6(this, d27Var, (byte) 6)));
    }

    public final void R(Runnable runnable) {
        e37 e37Var = (e37) this.a.get();
        if (e37Var != null) {
            nkc.X(e37Var.l, runnable);
        }
    }

    public final void S(final d27 d27Var, final int i, int i2, final v47 v47Var) {
        boolean z;
        WeakReference weakReference = this.a;
        e37 e37Var = (e37) weakReference.get();
        if (e37Var != null) {
            if (Looper.myLooper() == e37Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            g5f.p(z);
        }
        final e37 e37Var2 = (e37) weakReference.get();
        if (e37Var2 != null && !e37Var2.i()) {
            x27 x27Var = this.b;
            if (x27Var.X(d27Var)) {
                if (!x27Var.Z(d27Var, i2)) {
                    W(e37Var2, d27Var, i, new yha(-4));
                    return;
                }
                psf psfVar = e37Var2.e;
                e37Var2.q(d27Var);
                psfVar.getClass();
                if (i2 == 27) {
                    v47Var.n(e37Var2, d27Var, i);
                    x27Var.h(d27Var, i2, new Object());
                    return;
                }
                x27Var.h(d27Var, i2, new xu2() {
                    @Override
                    public final pd6 run() {
                        return (pd6) v47.this.n(e37Var2, d27Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        x27 x27Var = this.b;
        ((WeakReference) x27Var.d).clear();
        bu5 M = x27Var.M();
        int size = M.size();
        int i = 0;
        while (i < size) {
            Object obj = M.get(i);
            i++;
            d27 d27Var = (d27) obj;
            x27Var.i0(d27Var);
            c27 c27Var = d27Var.e;
            if (c27Var != null) {
                c27Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            c27 c27Var2 = ((d27) it.next()).e;
            if (c27Var2 != null) {
                c27Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(tn8 tn8Var, HashMap hashMap) {
        String str;
        Object obj = tn8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(tn8 tn8Var, HashMap hashMap) {
        String str;
        Object obj = tn8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(sp5 sp5Var, int i, Bundle bundle, boolean z) {
        if (sp5Var != null && bundle != null) {
            b(sp5Var, i, 31, new n47(new ms6(new c61((byte) 9, bundle, z), new k47((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final void Z(sp5 sp5Var, int i, IBinder iBinder, boolean z) {
        if (sp5Var != null && iBinder != null) {
            b(sp5Var, i, 20, new n47(new ms6(new c61((byte) 11, iBinder, z), new k47((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final tn8 a(tn8 tn8Var) {
        Object obj;
        Object obj2 = tn8Var.a;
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
        int i = tn8Var.b;
        Object obj3 = obj;
        my6 my6Var = tn8Var.c;
        Object obj4 = tn8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new tn8(obj2, i, my6Var, obj3, tn8Var.e, tn8Var.f, tn8Var.g, tn8Var.h, tn8Var.i);
    }

    public final bo8 a0(bo8 bo8Var) {
        x47 x47Var;
        iac iacVar;
        boolean z;
        j0c j0cVar = bo8Var.j;
        tn8 tn8Var = bo8Var.d;
        tn8 tn8Var2 = bo8Var.e;
        vha vhaVar = bo8Var.c;
        if (j0cVar.p()) {
            return bo8Var;
        }
        if (!Objects.equals(this.l, j0cVar) || (x47Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            i0c i0cVar = new i0c();
            for (int i = 0; i < j0cVar.o(); i++) {
                j0cVar.n(i, i0cVar);
                Object obj = i0cVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(i0cVar.a);
                    Object obj2 = i0cVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = nkc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            g0c g0cVar = new g0c();
            for (int i3 = 0; i3 < j0cVar.h(); i3++) {
                j0cVar.f(i3, g0cVar, true);
                Object obj3 = g0cVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(g0cVar.b);
                    Object obj4 = g0cVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = nkc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = g0cVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(g0cVar.a);
                    Object obj6 = g0cVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = nkc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(vhaVar.a, hashMap);
            V(tn8Var, hashMap);
            V(tn8Var2, hashMap);
            U(vhaVar.a, hashMap2);
            U(tn8Var, hashMap2);
            U(tn8Var2, hashMap2);
            this.i = rt5.g(hashMap);
            this.j = rt5.g(hashMap2);
            this.l = j0cVar;
            x47Var = new x47(j0cVar, this.i, this.j);
            this.m = x47Var;
        }
        vha vhaVar2 = new vha(a(vhaVar.a), vhaVar.b, vhaVar.c, vhaVar.d, vhaVar.e, vhaVar.f, vhaVar.g, vhaVar.h, vhaVar.i, vhaVar.j);
        tn8 a = a(tn8Var);
        tn8 a2 = a(tn8Var2);
        m84 m84Var = bo8Var.a;
        int i6 = bo8Var.b;
        int i7 = bo8Var.f;
        fn8 fn8Var = bo8Var.g;
        int i8 = bo8Var.h;
        boolean z2 = bo8Var.i;
        int i9 = bo8Var.k;
        poc pocVar = bo8Var.l;
        uy6 uy6Var = bo8Var.m;
        float f = bo8Var.n;
        float f2 = bo8Var.o;
        int i10 = bo8Var.p;
        x00 x00Var = bo8Var.q;
        u63 u63Var = bo8Var.r;
        fh3 fh3Var = bo8Var.s;
        int i11 = bo8Var.t;
        boolean z3 = bo8Var.u;
        boolean z4 = bo8Var.v;
        int i12 = bo8Var.w;
        boolean z5 = bo8Var.x;
        boolean z6 = bo8Var.y;
        int i13 = bo8Var.z;
        int i14 = bo8Var.A;
        uy6 uy6Var2 = bo8Var.B;
        long j = bo8Var.C;
        long j2 = bo8Var.D;
        long j3 = bo8Var.E;
        lac lacVar = bo8Var.F;
        iac iacVar2 = bo8Var.G;
        if (!x47Var.p()) {
            iacVar = iacVar2;
            if (vhaVar2.a.b >= x47Var.e.o()) {
                z = false;
                g5f.p(z);
                return new bo8(m84Var, i6, vhaVar2, a, a2, i7, fn8Var, i8, z2, pocVar, x47Var, i9, uy6Var, f, f2, x00Var, i10, u63Var, fh3Var, i11, z3, z4, i12, i13, i14, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
            }
        } else {
            iacVar = iacVar2;
        }
        z = true;
        g5f.p(z);
        return new bo8(m84Var, i6, vhaVar2, a, a2, i7, fn8Var, i8, z2, pocVar, x47Var, i9, uy6Var, f, f2, x00Var, i10, u63Var, fh3Var, i11, z3, z4, i12, i13, i14, z5, z6, uy6Var2, j, j2, j3, lacVar, iacVar);
    }

    public final void b(sp5 sp5Var, int i, int i2, v47 v47Var) {
        c(sp5Var, i, new t84(this, i2, v47Var));
    }

    public final bo8 b0(bo8 bo8Var) {
        bu5 bu5Var = bo8Var.F.a;
        ?? jqVar = new jq(4);
        jq jqVar2 = new jq(4);
        for (int i = 0; i < bu5Var.size(); i++) {
            z9c z9cVar = ((kac) bu5Var.get(i)).b;
            String str = z9cVar.b;
            String str2 = (String) this.d.get(z9cVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = nkc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            jqVar.F(z9cVar, str2);
            jqVar2.w(str, str2);
        }
        this.d = jqVar.E();
        this.e = jqVar2.e(false);
        yt5 p = bu5.p();
        for (int i3 = 0; i3 < bu5Var.size(); i3++) {
            kac kacVar = (kac) bu5Var.get(i3);
            p.c(new kac(c0(kacVar.b), kacVar.c, kacVar.d, kacVar.e));
        }
        bo8 a = bo8Var.a(new lac(p.f()));
        iac iacVar = a.G;
        if (iacVar.H.isEmpty()) {
            return a;
        }
        hac c = iacVar.a().c();
        bic n = iacVar.H.values().n();
        while (n.hasNext()) {
            fac facVar = (fac) n.next();
            c.a(new fac(c0(facVar.a), facVar.b));
        }
        return a.d(c.b());
    }

    public final void c(sp5 sp5Var, int i, u47 u47Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            e37 e37Var = (e37) this.a.get();
            if (e37Var != null && !e37Var.i()) {
                R(new p96(this, sp5Var.asBinder(), u47Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final z9c c0(z9c z9cVar) {
        String str;
        String str2 = (String) this.d.get(z9cVar);
        if (str2 == null) {
            str2 = z9cVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = z9cVar.a;
            sr4[] sr4VarArr = z9cVar.d;
            if (i < i2) {
                if (sr4VarArr[i].n != null) {
                    sr4[] sr4VarArr2 = new sr4[i2];
                    for (int i3 = 0; i3 < z9cVar.a; i3++) {
                        sr4 sr4Var = sr4VarArr[i3];
                        String str3 = sr4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            rr4 a = sr4Var.a();
                            a.m = str;
                            sr4VarArr2[i3] = new sr4(a);
                        } else {
                            sr4VarArr2[i3] = sr4Var;
                        }
                    }
                    return new z9c(str2, sr4VarArr2);
                }
                i++;
            } else {
                return new z9c(str2, sr4VarArr);
            }
        }
    }

    public final void d(sp5 sp5Var, final int i, final zga zgaVar, final int i2, final v47 v47Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final e37 e37Var = (e37) this.a.get();
            if (e37Var != null && !e37Var.i()) {
                final IBinder asBinder = sp5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        x27 x27Var = y47.this.b;
                        d27 N = x27Var.N(asBinder);
                        if (N == null || !x27Var.X(N)) {
                            return;
                        }
                        zga zgaVar2 = zgaVar;
                        e37 e37Var2 = e37Var;
                        int i3 = i;
                        if (zgaVar2 != null) {
                            if (!x27Var.c0(N, zgaVar2)) {
                                y47.W(e37Var2, N, i3, new yha(-4));
                                return;
                            }
                        } else if (!x27Var.b0(N, i2)) {
                            y47.W(e37Var2, N, i3, new yha(-4));
                            return;
                        }
                        v47Var.n(e37Var2, N, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(d27 d27Var, fo8 fo8Var, int i) {
        if (fo8Var.m0(17)) {
            x27 x27Var = this.b;
            if (!x27Var.Z(d27Var, 17) && x27Var.Z(d27Var, 16)) {
                return fo8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSession");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSession");
            return true;
        }
        switch (i) {
            case 3002:
                sp5 a = mu6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new q84(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                sp5 a2 = mu6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new se(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                sp5 a3 = mu6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new ih6((byte) 22)));
                    return true;
                }
                break;
            case 3005:
                sp5 a4 = mu6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new ih6((byte) 26)));
                    return true;
                }
                break;
            case 3006:
                sp5 a5 = mu6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new s84((byte) 4, z)));
                    return true;
                }
                break;
            case 3007:
                Y(mu6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) fye.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                sp5 a6 = mu6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle = (Bundle) fye.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle != null) {
                    b(a6, readInt7, 31, new n47(new ms6(new m12(bundle, readLong, (byte) 9), new k47((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(mu6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) fye.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(mu6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(mu6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                sp5 a7 = mu6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new n47(new ms6(new eg(readStrongBinder, readInt9, readLong2, (byte) 5), new k47((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                sp5 a8 = mu6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new s84((byte) 3, z2)));
                    return true;
                }
                break;
            case 3014:
                sp5 a9 = mu6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle2 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle2 != null) {
                    try {
                        yha a10 = yha.a(bundle2);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            e37 e37Var = (e37) this.a.get();
                            if (e37Var != null && !e37Var.i()) {
                                R(new p96(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                sp5 a11 = mu6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle3 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                e37 e37Var2 = (e37) weakReference.get();
                if (a11 != null && bundle3 != null && e37Var2 != null) {
                    try {
                        Context context = e37Var2.f;
                        zu2 a12 = zu2.a(bundle3);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            hod.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            u7f.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            x37 x37Var = new x37(str, callingPid, callingUid);
                            boolean E = ou9.D(context).E(x37Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            d27 d27Var = new d27(x37Var, i3, i4, E, new r47(a11, i4), a12.e);
                            e37 e37Var3 = (e37) weakReference.get();
                            if (e37Var3 != null && !e37Var3.i()) {
                                this.c.add(d27Var);
                                nkc.X(e37Var3.l, new u37(this, e37Var3, d27Var, a11, (byte) 2));
                            } else {
                                u7f.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    u7f.a(a11);
                    break;
                }
                break;
            case 3016:
                sp5 a13 = mu6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) fye.a(parcel, creator), (Bundle) fye.a(parcel, creator), false);
                return true;
            case 3017:
                sp5 a14 = mu6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new se(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                sp5 a15 = mu6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new s84((byte) 5, z3)));
                    return true;
                }
                break;
            case 3019:
                sp5 a16 = mu6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new cp6(new g47(this, readInt17, (byte) 4), (byte) 7));
                    return true;
                }
                break;
            case 3020:
                sp5 a17 = mu6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new cp6(new d47(this, readInt19, readInt20), (byte) 7));
                    return true;
                }
                break;
            case 3021:
                sp5 a18 = mu6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new k47((byte) 5)));
                    return true;
                }
                break;
            case 3022:
                sp5 a19 = mu6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new vm0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                sp5 a20 = mu6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new sv2() {
                        @Override
                        public final void accept(Object obj) {
                            ((fo8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                sp5 a21 = mu6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new u47(this) {
                        public final y47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(d27 d27Var2, int i5) {
                            byte b = r2;
                            y47 y47Var = this.b;
                            switch (b) {
                                case 0:
                                    y47Var.S(d27Var2, i5, 11, y47.X(new k47((byte) 8)));
                                    return;
                                case 1:
                                    y47Var.Q(d27Var2, i5);
                                    return;
                                case 2:
                                    y47Var.S(d27Var2, i5, 3, y47.X(new k47((byte) 13)));
                                    return;
                                case 3:
                                    y47Var.S(d27Var2, i5, 12, y47.X(new k47((byte) 11)));
                                    return;
                                case 4:
                                    y47Var.S(d27Var2, i5, 1, y47.X(new k47((byte) 7)));
                                    return;
                                case 5:
                                    y47Var.S(d27Var2, i5, 9, y47.X(new k47((byte) 12)));
                                    return;
                                default:
                                    y47Var.S(d27Var2, i5, 7, y47.X(new k47((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                sp5 a22 = mu6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new u47(this) {
                        public final y47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(d27 d27Var2, int i5) {
                            byte b = r2;
                            y47 y47Var = this.b;
                            switch (b) {
                                case 0:
                                    y47Var.S(d27Var2, i5, 11, y47.X(new k47((byte) 8)));
                                    return;
                                case 1:
                                    y47Var.Q(d27Var2, i5);
                                    return;
                                case 2:
                                    y47Var.S(d27Var2, i5, 3, y47.X(new k47((byte) 13)));
                                    return;
                                case 3:
                                    y47Var.S(d27Var2, i5, 12, y47.X(new k47((byte) 11)));
                                    return;
                                case 4:
                                    y47Var.S(d27Var2, i5, 1, y47.X(new k47((byte) 7)));
                                    return;
                                case 5:
                                    y47Var.S(d27Var2, i5, 9, y47.X(new k47((byte) 12)));
                                    return;
                                default:
                                    y47Var.S(d27Var2, i5, 7, y47.X(new k47((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                sp5 a23 = mu6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new k47((byte) 3)));
                    return true;
                }
                break;
            case 3027:
                sp5 a24 = mu6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle4 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle4 != null) {
                    try {
                        b(a24, readInt32, 13, X(new cp6(new fn8(bundle4.getFloat(fn8.e, 1.0f), bundle4.getFloat(fn8.f, 1.0f)), (byte) 6)));
                        break;
                    } catch (RuntimeException e3) {
                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                sp5 a25 = mu6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new q84(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                sp5 a26 = mu6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle5 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle5 != null) {
                    b(a26, readInt34, 20, new n47(new ms6(new v47() {
                        @Override
                        public final Object n(e37 e37Var4, d27 d27Var2, int i5) {
                            byte b = r2;
                            Bundle bundle6 = bundle5;
                            switch (b) {
                                case 0:
                                    try {
                                        return e37Var4.k(d27Var2, bu5.u(my6.a(d27Var2.c, bundle6)));
                                    } catch (RuntimeException e4) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return jwe.b(e4);
                                    }
                                case 1:
                                    try {
                                        return e37Var4.k(d27Var2, bu5.u(my6.a(d27Var2.c, bundle6)));
                                    } catch (RuntimeException e5) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return jwe.b(e5);
                                    }
                                case 2:
                                    try {
                                        return e37Var4.k(d27Var2, bu5.u(my6.a(d27Var2.c, bundle6)));
                                    } catch (RuntimeException e6) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return jwe.b(e6);
                                    }
                                default:
                                    try {
                                        uy6 b2 = uy6.b(d27Var2.c, bundle6);
                                        e37Var4.t();
                                        e37Var4.t.j0(b2);
                                        return jwe.c(new yha(0));
                                    } catch (RuntimeException e7) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return jwe.b(e7);
                                    }
                            }
                        }
                    }, new ih6((byte) 28), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                sp5 a27 = mu6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle6 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle6 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new n47(new ms6(new v47() {
                        @Override
                        public final Object n(e37 e37Var4, d27 d27Var2, int i5) {
                            byte b = r2;
                            Bundle bundle62 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return e37Var4.k(d27Var2, bu5.u(my6.a(d27Var2.c, bundle62)));
                                    } catch (RuntimeException e4) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return jwe.b(e4);
                                    }
                                case 1:
                                    try {
                                        return e37Var4.k(d27Var2, bu5.u(my6.a(d27Var2.c, bundle62)));
                                    } catch (RuntimeException e5) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return jwe.b(e5);
                                    }
                                case 2:
                                    try {
                                        return e37Var4.k(d27Var2, bu5.u(my6.a(d27Var2.c, bundle62)));
                                    } catch (RuntimeException e6) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return jwe.b(e6);
                                    }
                                default:
                                    try {
                                        uy6 b2 = uy6.b(d27Var2.c, bundle62);
                                        e37Var4.t();
                                        e37Var4.t.j0(b2);
                                        return jwe.c(new yha(0));
                                    } catch (RuntimeException e7) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return jwe.b(e7);
                                    }
                            }
                        }
                    }, new g47(this, readInt36, (byte) 1), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                sp5 a28 = mu6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new n47(new ms6(new v47() {
                        @Override
                        public final Object n(e37 e37Var4, d27 d27Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        bu5 a29 = o41.a(iBinder);
                                        yt5 p = bu5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle7 = (Bundle) a29.get(i6);
                                            bundle7.getClass();
                                            p.c(my6.a(d27Var2.c, bundle7));
                                            i6++;
                                        }
                                        return e37Var4.k(d27Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return jwe.b(e4);
                                    }
                                case 1:
                                    try {
                                        bu5 a30 = o41.a(iBinder);
                                        yt5 p2 = bu5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle8 = (Bundle) a30.get(i6);
                                            bundle8.getClass();
                                            p2.c(my6.a(d27Var2.c, bundle8));
                                            i6++;
                                        }
                                        return e37Var4.k(d27Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return jwe.b(e5);
                                    }
                                default:
                                    try {
                                        bu5 a31 = o41.a(iBinder);
                                        yt5 p3 = bu5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle9 = (Bundle) a31.get(i6);
                                            bundle9.getClass();
                                            p3.c(my6.a(d27Var2.c, bundle9));
                                            i6++;
                                        }
                                        return e37Var4.k(d27Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return jwe.b(e6);
                                    }
                            }
                        }
                    }, new ih6((byte) 27), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                sp5 a29 = mu6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new n47(new ms6(new v47() {
                        @Override
                        public final Object n(e37 e37Var4, d27 d27Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        bu5 a292 = o41.a(iBinder);
                                        yt5 p = bu5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle7 = (Bundle) a292.get(i6);
                                            bundle7.getClass();
                                            p.c(my6.a(d27Var2.c, bundle7));
                                            i6++;
                                        }
                                        return e37Var4.k(d27Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return jwe.b(e4);
                                    }
                                case 1:
                                    try {
                                        bu5 a30 = o41.a(iBinder);
                                        yt5 p2 = bu5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle8 = (Bundle) a30.get(i6);
                                            bundle8.getClass();
                                            p2.c(my6.a(d27Var2.c, bundle8));
                                            i6++;
                                        }
                                        return e37Var4.k(d27Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return jwe.b(e5);
                                    }
                                default:
                                    try {
                                        bu5 a31 = o41.a(iBinder);
                                        yt5 p3 = bu5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle9 = (Bundle) a31.get(i6);
                                            bundle9.getClass();
                                            p3.c(my6.a(d27Var2.c, bundle9));
                                            i6++;
                                        }
                                        return e37Var4.k(d27Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return jwe.b(e6);
                                    }
                            }
                        }
                    }, new g47(this, readInt39, (byte) 3), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                sp5 a30 = mu6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle7 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle7 != null) {
                    b(a30, readInt40, 19, new n47(new v47() {
                        @Override
                        public final Object n(e37 e37Var4, d27 d27Var2, int i5) {
                            byte b = r2;
                            Bundle bundle62 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return e37Var4.k(d27Var2, bu5.u(my6.a(d27Var2.c, bundle62)));
                                    } catch (RuntimeException e4) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return jwe.b(e4);
                                    }
                                case 1:
                                    try {
                                        return e37Var4.k(d27Var2, bu5.u(my6.a(d27Var2.c, bundle62)));
                                    } catch (RuntimeException e5) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return jwe.b(e5);
                                    }
                                case 2:
                                    try {
                                        return e37Var4.k(d27Var2, bu5.u(my6.a(d27Var2.c, bundle62)));
                                    } catch (RuntimeException e6) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return jwe.b(e6);
                                    }
                                default:
                                    try {
                                        uy6 b2 = uy6.b(d27Var2.c, bundle62);
                                        e37Var4.t();
                                        e37Var4.t.j0(b2);
                                        return jwe.c(new yha(0));
                                    } catch (RuntimeException e7) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return jwe.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                sp5 a31 = mu6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new u47(this) {
                        public final y47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(d27 d27Var2, int i5) {
                            byte b = r2;
                            y47 y47Var = this.b;
                            switch (b) {
                                case 0:
                                    y47Var.S(d27Var2, i5, 11, y47.X(new k47((byte) 8)));
                                    return;
                                case 1:
                                    y47Var.Q(d27Var2, i5);
                                    return;
                                case 2:
                                    y47Var.S(d27Var2, i5, 3, y47.X(new k47((byte) 13)));
                                    return;
                                case 3:
                                    y47Var.S(d27Var2, i5, 12, y47.X(new k47((byte) 11)));
                                    return;
                                case 4:
                                    y47Var.S(d27Var2, i5, 1, y47.X(new k47((byte) 7)));
                                    return;
                                case 5:
                                    y47Var.S(d27Var2, i5, 9, y47.X(new k47((byte) 12)));
                                    return;
                                default:
                                    y47Var.S(d27Var2, i5, 7, y47.X(new k47((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                sp5 a32 = mu6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        e37 e37Var4 = (e37) this.a.get();
                        if (e37Var4 != null && !e37Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final y47 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    y47 y47Var = this.b;
                                    switch (b) {
                                        case 0:
                                            x27 x27Var = y47Var.b;
                                            x27Var.F0();
                                            d27 N = x27Var.N(iBinder);
                                            if (N != null) {
                                                x27Var.i0(N);
                                                return;
                                            }
                                            return;
                                        default:
                                            x27 x27Var2 = y47Var.b;
                                            d27 N2 = x27Var2.N(iBinder);
                                            if (N2 != null) {
                                                x27Var2.G(N2);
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
                sp5 a33 = mu6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new k47((byte) 2)));
                    return true;
                }
                break;
            case 3037:
                sp5 a34 = mu6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new cp6(new g47(this, readInt44, (byte) 0), (byte) 7));
                    return true;
                }
                break;
            case 3038:
                sp5 a35 = mu6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new o50((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                sp5 a36 = mu6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new cp6(new eg(this, readInt47, readLong4, (byte) 4), (byte) 7));
                    return true;
                }
                break;
            case 3040:
                sp5 a37 = mu6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new u47(this) {
                        public final y47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(d27 d27Var2, int i5) {
                            byte b = r2;
                            y47 y47Var = this.b;
                            switch (b) {
                                case 0:
                                    y47Var.S(d27Var2, i5, 11, y47.X(new k47((byte) 8)));
                                    return;
                                case 1:
                                    y47Var.Q(d27Var2, i5);
                                    return;
                                case 2:
                                    y47Var.S(d27Var2, i5, 3, y47.X(new k47((byte) 13)));
                                    return;
                                case 3:
                                    y47Var.S(d27Var2, i5, 12, y47.X(new k47((byte) 11)));
                                    return;
                                case 4:
                                    y47Var.S(d27Var2, i5, 1, y47.X(new k47((byte) 7)));
                                    return;
                                case 5:
                                    y47Var.S(d27Var2, i5, 9, y47.X(new k47((byte) 12)));
                                    return;
                                default:
                                    y47Var.S(d27Var2, i5, 7, y47.X(new k47((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                sp5 a38 = mu6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new u47(this) {
                        public final y47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(d27 d27Var2, int i5) {
                            byte b = r2;
                            y47 y47Var = this.b;
                            switch (b) {
                                case 0:
                                    y47Var.S(d27Var2, i5, 11, y47.X(new k47((byte) 8)));
                                    return;
                                case 1:
                                    y47Var.Q(d27Var2, i5);
                                    return;
                                case 2:
                                    y47Var.S(d27Var2, i5, 3, y47.X(new k47((byte) 13)));
                                    return;
                                case 3:
                                    y47Var.S(d27Var2, i5, 12, y47.X(new k47((byte) 11)));
                                    return;
                                case 4:
                                    y47Var.S(d27Var2, i5, 1, y47.X(new k47((byte) 7)));
                                    return;
                                case 5:
                                    y47Var.S(d27Var2, i5, 9, y47.X(new k47((byte) 12)));
                                    return;
                                default:
                                    y47Var.S(d27Var2, i5, 7, y47.X(new k47((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                sp5 a39 = mu6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new ih6((byte) 23)));
                    return true;
                }
                break;
            case 3043:
                sp5 a40 = mu6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new ih6((byte) 20)));
                    return true;
                }
                break;
            case 3044:
                sp5 a41 = mu6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) fye.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new ms6(this, surface, (byte) 3)));
                    return true;
                }
                break;
            case 3045:
                sp5 a42 = mu6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        e37 e37Var5 = (e37) this.a.get();
                        if (e37Var5 != null && !e37Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final y47 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    y47 y47Var = this.b;
                                    switch (b) {
                                        case 0:
                                            x27 x27Var = y47Var.b;
                                            x27Var.F0();
                                            d27 N = x27Var.N(iBinder);
                                            if (N != null) {
                                                x27Var.i0(N);
                                                return;
                                            }
                                            return;
                                        default:
                                            x27 x27Var2 = y47Var.b;
                                            d27 N2 = x27Var2.N(iBinder);
                                            if (N2 != null) {
                                                x27Var2.G(N2);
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
                sp5 a43 = mu6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new u47(this) {
                        public final y47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(d27 d27Var2, int i5) {
                            byte b = r2;
                            y47 y47Var = this.b;
                            switch (b) {
                                case 0:
                                    y47Var.S(d27Var2, i5, 11, y47.X(new k47((byte) 8)));
                                    return;
                                case 1:
                                    y47Var.Q(d27Var2, i5);
                                    return;
                                case 2:
                                    y47Var.S(d27Var2, i5, 3, y47.X(new k47((byte) 13)));
                                    return;
                                case 3:
                                    y47Var.S(d27Var2, i5, 12, y47.X(new k47((byte) 11)));
                                    return;
                                case 4:
                                    y47Var.S(d27Var2, i5, 1, y47.X(new k47((byte) 7)));
                                    return;
                                case 5:
                                    y47Var.S(d27Var2, i5, 9, y47.X(new k47((byte) 12)));
                                    return;
                                default:
                                    y47Var.S(d27Var2, i5, 7, y47.X(new k47((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                sp5 a44 = mu6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new u47(this) {
                        public final y47 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(d27 d27Var2, int i5) {
                            byte b = r2;
                            y47 y47Var = this.b;
                            switch (b) {
                                case 0:
                                    y47Var.S(d27Var2, i5, 11, y47.X(new k47((byte) 8)));
                                    return;
                                case 1:
                                    y47Var.Q(d27Var2, i5);
                                    return;
                                case 2:
                                    y47Var.S(d27Var2, i5, 3, y47.X(new k47((byte) 13)));
                                    return;
                                case 3:
                                    y47Var.S(d27Var2, i5, 12, y47.X(new k47((byte) 11)));
                                    return;
                                case 4:
                                    y47Var.S(d27Var2, i5, 1, y47.X(new k47((byte) 7)));
                                    return;
                                case 5:
                                    y47Var.S(d27Var2, i5, 9, y47.X(new k47((byte) 12)));
                                    return;
                                default:
                                    y47Var.S(d27Var2, i5, 7, y47.X(new k47((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                sp5 a45 = mu6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle8 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle8 != null) {
                    try {
                        b(a45, readInt55, 29, X(new ms6(this, iac.b(bundle8), (byte) 2)));
                        break;
                    } catch (RuntimeException e4) {
                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                sp5 a46 = mu6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle9 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle9 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        hod.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new n47(new ih6(readString, qa9.a(bundle9)), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            hod.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                sp5 a47 = mu6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle10 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle10 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new n47(new k47(qa9.a(bundle10), (byte) 14), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                sp5 a48 = mu6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new vm0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                sp5 a49 = mu6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new se(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                sp5 a50 = mu6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new se(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                sp5 a51 = mu6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z4 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new sv2() {
                        @Override
                        public final void accept(Object obj) {
                            ((fo8) obj).G(readInt66, z4);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                sp5 a52 = mu6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle11 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle11 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new n47(new ms6(new v47() {
                        @Override
                        public final Object n(e37 e37Var42, d27 d27Var2, int i5) {
                            byte b = r2;
                            Bundle bundle62 = bundle11;
                            switch (b) {
                                case 0:
                                    try {
                                        return e37Var42.k(d27Var2, bu5.u(my6.a(d27Var2.c, bundle62)));
                                    } catch (RuntimeException e42) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return jwe.b(e42);
                                    }
                                case 1:
                                    try {
                                        return e37Var42.k(d27Var2, bu5.u(my6.a(d27Var2.c, bundle62)));
                                    } catch (RuntimeException e52) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return jwe.b(e52);
                                    }
                                case 2:
                                    try {
                                        return e37Var42.k(d27Var2, bu5.u(my6.a(d27Var2.c, bundle62)));
                                    } catch (RuntimeException e62) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return jwe.b(e62);
                                    }
                                default:
                                    try {
                                        uy6 b2 = uy6.b(d27Var2.c, bundle62);
                                        e37Var42.t();
                                        e37Var42.t.j0(b2);
                                        return jwe.c(new yha(0));
                                    } catch (RuntimeException e7) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return jwe.b(e7);
                                    }
                            }
                        }
                    }, new g47(this, readInt68, (byte) 2), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                sp5 a53 = mu6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new n47(new ms6(new v47() {
                        @Override
                        public final Object n(e37 e37Var42, d27 d27Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        bu5 a292 = o41.a(iBinder);
                                        yt5 p = bu5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle72 = (Bundle) a292.get(i6);
                                            bundle72.getClass();
                                            p.c(my6.a(d27Var2.c, bundle72));
                                            i6++;
                                        }
                                        return e37Var42.k(d27Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return jwe.b(e42);
                                    }
                                case 1:
                                    try {
                                        bu5 a302 = o41.a(iBinder);
                                        yt5 p2 = bu5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle82 = (Bundle) a302.get(i6);
                                            bundle82.getClass();
                                            p2.c(my6.a(d27Var2.c, bundle82));
                                            i6++;
                                        }
                                        return e37Var42.k(d27Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return jwe.b(e52);
                                    }
                                default:
                                    try {
                                        bu5 a312 = o41.a(iBinder);
                                        yt5 p3 = bu5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle92 = (Bundle) a312.get(i6);
                                            bundle92.getClass();
                                            p3.c(my6.a(d27Var2.c, bundle92));
                                            i6++;
                                        }
                                        return e37Var42.k(d27Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return jwe.b(e62);
                                    }
                            }
                        }
                    }, new d47(this, readInt70, readInt71), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                sp5 a54 = mu6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle12 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                boolean z5 = parcel.readInt() != 0;
                if (a54 != null && bundle12 != null) {
                    try {
                        b(a54, readInt72, 35, X(new c61((byte) 10, x00.a(bundle12), z5)));
                        break;
                    } catch (RuntimeException e7) {
                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                sp5 a55 = mu6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new ih6((byte) 19)));
                    return true;
                }
                break;
            case 3059:
                sp5 a56 = mu6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new k47((byte) 0)));
                    return true;
                }
                break;
            case 3060:
                sp5 a57 = mu6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                P(a57, readInt75, (Bundle) fye.a(parcel, creator2), (Bundle) fye.a(parcel, creator2), parcel.readInt() != 0);
                return true;
            case 3061:
                sp5 a58 = mu6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) fye.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new n01(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                sp5 a59 = mu6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new d47(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                oy6 oy6Var = null;
                switch (i) {
                    case 4001:
                        sp5 a60 = mu6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle13 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle13 != null) {
                                try {
                                    oy6Var = oy6.a(bundle13);
                                } catch (RuntimeException e8) {
                                    hod.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new n47(new k47(oy6Var, (byte) 1), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        sp5 a61 = mu6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                hod.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new n47(new ih6(readString2, (byte) 24), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        sp5 a62 = mu6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle14 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                hod.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                hod.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                hod.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle14 != null) {
                                    try {
                                        oy6Var = oy6.a(bundle14);
                                    } catch (RuntimeException e9) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new n47(new ih6(readString3, readInt85, readInt86, oy6Var, (byte) 18), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        sp5 a63 = mu6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle15 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                hod.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle15 != null) {
                                    try {
                                        oy6Var = oy6.a(bundle15);
                                    } catch (RuntimeException e10) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new n47(new k47(readString4, oy6Var, (byte) 6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        sp5 a64 = mu6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle16 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                hod.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                hod.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                hod.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle16 != null) {
                                    try {
                                        oy6Var = oy6.a(bundle16);
                                    } catch (RuntimeException e11) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new n47(new ih6(readString5, readInt89, readInt90, oy6Var, (byte) 29), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        sp5 a65 = mu6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle17 = (Bundle) fye.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                hod.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        oy6Var = oy6.a(bundle17);
                                    } catch (RuntimeException e12) {
                                        hod.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new n47(new k47(readString6, oy6Var, (byte) 4), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        sp5 a66 = mu6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                hod.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new n47(new ih6(readString7, (byte) 17), (byte) 0));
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
