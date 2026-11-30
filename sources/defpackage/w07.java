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
public final class w07 extends Binder implements IInterface {
    public final WeakReference a;
    public final vy6 b;
    public final CopyOnWriteArraySet c;
    public qb9 d;
    public wb9 e;
    public int f;
    public ep5 i;
    public ep5 j;
    public int k;
    public qub l;
    public v07 m;
    public u07 n;

    public w07(cz6 cz6Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(cz6Var);
        this.b = new vy6(cz6Var);
        this.c = new CopyOnWriteArraySet();
        qb9 qb9Var = qb9.r;
        this.d = qb9Var;
        this.e = wb9.h;
        this.i = qb9Var;
        this.j = qb9Var;
        this.k = 0;
    }

    public static void W(cz6 cz6Var, by6 by6Var, int i, tca tcaVar) {
        try {
            ay6 ay6Var = by6Var.e;
            ay6Var.getClass();
            ay6Var.g(i, tcaVar);
            cz6Var.c.a(true, true);
        } catch (RemoteException e) {
            bid.g("MediaSessionStub", "Failed to send result to controller " + by6Var, e);
        }
    }

    public static gn6 X(xt2 xt2Var) {
        return new gn6(new gn6(xt2Var, (byte) 7), (byte) 6);
    }

    public static a96 e(cz6 cz6Var, by6 by6Var, int i, t07 t07Var, xt2 xt2Var) {
        if (cz6Var.i()) {
            return cp5.b;
        }
        a96 a96Var = (a96) t07Var.m(cz6Var, by6Var, i);
        ?? obj = new Object();
        a96Var.b(new sz6(cz6Var, obj, xt2Var, a96Var, (byte) 3), wo3.a);
        return obj;
    }

    public final void P(fl5 fl5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        uba ubaVar;
        Bundle o = xec.o(bundle2);
        if (fl5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(uba.h, 0);
                if (i2 != 0) {
                    ubaVar = new uba(i2);
                } else {
                    String string = bundle.getString(uba.i);
                    string.getClass();
                    Bundle o2 = xec.o(bundle.getBundle(uba.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    ubaVar = new uba(string, o2);
                }
                if (kn2.i(ubaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        cz6 cz6Var = (cz6) this.a.get();
                        if (cz6Var != null && !cz6Var.i()) {
                            R(new se(this, fl5Var.asBinder(), ubaVar, cz6Var, i, fl5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(fl5Var, i, ubaVar, 0, new k07(new wr6(z, ubaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                bid.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(by6 by6Var, int i) {
        S(by6Var, i, 1, X(new wn6(this, by6Var, (byte) 6)));
    }

    public final void R(Runnable runnable) {
        cz6 cz6Var = (cz6) this.a.get();
        if (cz6Var != null) {
            xec.X(cz6Var.l, runnable);
        }
    }

    public final void S(final by6 by6Var, final int i, int i2, final t07 t07Var) {
        boolean z;
        WeakReference weakReference = this.a;
        cz6 cz6Var = (cz6) weakReference.get();
        if (cz6Var != null) {
            if (Looper.myLooper() == cz6Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            yye.p(z);
        }
        final cz6 cz6Var2 = (cz6) weakReference.get();
        if (cz6Var2 != null && !cz6Var2.i()) {
            vy6 vy6Var = this.b;
            if (vy6Var.Y(by6Var)) {
                if (!vy6Var.a0(by6Var, i2)) {
                    W(cz6Var2, by6Var, i, new tca(-4));
                    return;
                }
                pmf pmfVar = cz6Var2.e;
                cz6Var2.q(by6Var);
                pmfVar.getClass();
                if (i2 == 27) {
                    t07Var.m(cz6Var2, by6Var, i);
                    vy6Var.p(by6Var, i2, new Object());
                    return;
                }
                vy6Var.p(by6Var, i2, new ct2() {
                    @Override
                    public final a96 run() {
                        return (a96) t07.this.m(cz6Var2, by6Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        vy6 vy6Var = this.b;
        ((WeakReference) vy6Var.d).clear();
        op5 L = vy6Var.L();
        int size = L.size();
        int i = 0;
        while (i < size) {
            Object obj = L.get(i);
            i++;
            by6 by6Var = (by6) obj;
            vy6Var.k0(by6Var);
            ay6 ay6Var = by6Var.e;
            if (ay6Var != null) {
                ay6Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ay6 ay6Var2 = ((by6) it.next()).e;
            if (ay6Var2 != null) {
                ay6Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(ei8 ei8Var, HashMap hashMap) {
        String str;
        Object obj = ei8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(ei8 ei8Var, HashMap hashMap) {
        String str;
        Object obj = ei8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(fl5 fl5Var, int i, Bundle bundle, boolean z) {
        if (fl5Var != null && bundle != null) {
            b(fl5Var, i, 31, new k07(new wn6(new u41((byte) 9, bundle, z), new l07((byte) 0), (byte) 4), (byte) 1));
        }
    }

    public final void Z(fl5 fl5Var, int i, IBinder iBinder, boolean z) {
        if (fl5Var != null && iBinder != null) {
            b(fl5Var, i, 20, new k07(new wn6(new u41((byte) 11, iBinder, z), new l07((byte) 0), (byte) 4), (byte) 1));
        }
    }

    public final ei8 a(ei8 ei8Var) {
        Object obj;
        Object obj2 = ei8Var.a;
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
        int i = ei8Var.b;
        Object obj3 = obj;
        ju6 ju6Var = ei8Var.c;
        Object obj4 = ei8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new ei8(obj2, i, ju6Var, obj3, ei8Var.e, ei8Var.f, ei8Var.g, ei8Var.h, ei8Var.i);
    }

    public final mi8 a0(mi8 mi8Var) {
        v07 v07Var;
        t4c t4cVar;
        boolean z;
        qub qubVar = mi8Var.j;
        ei8 ei8Var = mi8Var.d;
        ei8 ei8Var2 = mi8Var.e;
        qca qcaVar = mi8Var.c;
        if (qubVar.p()) {
            return mi8Var;
        }
        if (!Objects.equals(this.l, qubVar) || (v07Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            pub pubVar = new pub();
            for (int i = 0; i < qubVar.o(); i++) {
                qubVar.n(i, pubVar);
                Object obj = pubVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(pubVar.a);
                    Object obj2 = pubVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = xec.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            nub nubVar = new nub();
            for (int i3 = 0; i3 < qubVar.h(); i3++) {
                qubVar.f(i3, nubVar, true);
                Object obj3 = nubVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(nubVar.b);
                    Object obj4 = nubVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = xec.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = nubVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(nubVar.a);
                    Object obj6 = nubVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = xec.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(qcaVar.a, hashMap);
            V(ei8Var, hashMap);
            V(ei8Var2, hashMap);
            U(qcaVar.a, hashMap2);
            U(ei8Var, hashMap2);
            U(ei8Var2, hashMap2);
            this.i = ep5.g(hashMap);
            this.j = ep5.g(hashMap2);
            this.l = qubVar;
            v07Var = new v07(qubVar, this.i, this.j);
            this.m = v07Var;
        }
        qca qcaVar2 = new qca(a(qcaVar.a), qcaVar.b, qcaVar.c, qcaVar.d, qcaVar.e, qcaVar.f, qcaVar.g, qcaVar.h, qcaVar.i, qcaVar.j);
        ei8 a = a(ei8Var);
        ei8 a2 = a(ei8Var2);
        n64 n64Var = mi8Var.a;
        int i6 = mi8Var.b;
        int i7 = mi8Var.f;
        qh8 qh8Var = mi8Var.g;
        int i8 = mi8Var.h;
        boolean z2 = mi8Var.i;
        int i9 = mi8Var.k;
        xic xicVar = mi8Var.l;
        ru6 ru6Var = mi8Var.m;
        float f = mi8Var.n;
        float f2 = mi8Var.o;
        int i10 = mi8Var.p;
        nz nzVar = mi8Var.q;
        w43 w43Var = mi8Var.r;
        gf3 gf3Var = mi8Var.s;
        int i11 = mi8Var.t;
        boolean z3 = mi8Var.u;
        boolean z4 = mi8Var.v;
        int i12 = mi8Var.w;
        boolean z5 = mi8Var.x;
        boolean z6 = mi8Var.y;
        int i13 = mi8Var.z;
        int i14 = mi8Var.A;
        ru6 ru6Var2 = mi8Var.B;
        long j = mi8Var.C;
        long j2 = mi8Var.D;
        long j3 = mi8Var.E;
        w4c w4cVar = mi8Var.F;
        t4c t4cVar2 = mi8Var.G;
        if (!v07Var.p()) {
            t4cVar = t4cVar2;
            if (qcaVar2.a.b >= v07Var.e.o()) {
                z = false;
                yye.p(z);
                return new mi8(n64Var, i6, qcaVar2, a, a2, i7, qh8Var, i8, z2, xicVar, v07Var, i9, ru6Var, f, f2, nzVar, i10, w43Var, gf3Var, i11, z3, z4, i12, i13, i14, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
            }
        } else {
            t4cVar = t4cVar2;
        }
        z = true;
        yye.p(z);
        return new mi8(n64Var, i6, qcaVar2, a, a2, i7, qh8Var, i8, z2, xicVar, v07Var, i9, ru6Var, f, f2, nzVar, i10, w43Var, gf3Var, i11, z3, z4, i12, i13, i14, z5, z6, ru6Var2, j, j2, j3, w4cVar, t4cVar);
    }

    public final void b(fl5 fl5Var, int i, int i2, t07 t07Var) {
        c(fl5Var, i, new u64(this, i2, t07Var));
    }

    public final mi8 b0(mi8 mi8Var) {
        op5 op5Var = mi8Var.F.a;
        ?? kpVar = new kp(4);
        kp kpVar2 = new kp(4);
        for (int i = 0; i < op5Var.size(); i++) {
            k4c k4cVar = ((v4c) op5Var.get(i)).b;
            String str = k4cVar.b;
            String str2 = (String) this.d.get(k4cVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = xec.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            kpVar.F(k4cVar, str2);
            kpVar2.x(str, str2);
        }
        this.d = kpVar.D();
        this.e = kpVar2.d(false);
        lp5 p = op5.p();
        for (int i3 = 0; i3 < op5Var.size(); i3++) {
            v4c v4cVar = (v4c) op5Var.get(i3);
            p.c(new v4c(c0(v4cVar.b), v4cVar.c, v4cVar.d, v4cVar.e));
        }
        mi8 a = mi8Var.a(new w4c(p.f()));
        t4c t4cVar = a.G;
        if (t4cVar.H.isEmpty()) {
            return a;
        }
        s4c c = t4cVar.a().c();
        mcc n = t4cVar.H.values().n();
        while (n.hasNext()) {
            q4c q4cVar = (q4c) n.next();
            c.a(new q4c(c0(q4cVar.a), q4cVar.b));
        }
        return a.d(c.b());
    }

    public final void c(fl5 fl5Var, int i, s07 s07Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            cz6 cz6Var = (cz6) this.a.get();
            if (cz6Var != null && !cz6Var.i()) {
                R(new a56(this, fl5Var.asBinder(), s07Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final k4c c0(k4c k4cVar) {
        String str;
        String str2 = (String) this.d.get(k4cVar);
        if (str2 == null) {
            str2 = k4cVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = k4cVar.a;
            ip4[] ip4VarArr = k4cVar.d;
            if (i < i2) {
                if (ip4VarArr[i].n != null) {
                    ip4[] ip4VarArr2 = new ip4[i2];
                    for (int i3 = 0; i3 < k4cVar.a; i3++) {
                        ip4 ip4Var = ip4VarArr[i3];
                        String str3 = ip4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            hp4 a = ip4Var.a();
                            a.m = str;
                            ip4VarArr2[i3] = new ip4(a);
                        } else {
                            ip4VarArr2[i3] = ip4Var;
                        }
                    }
                    return new k4c(str2, ip4VarArr2);
                }
                i++;
            } else {
                return new k4c(str2, ip4VarArr);
            }
        }
    }

    public final void d(fl5 fl5Var, final int i, final uba ubaVar, final int i2, final t07 t07Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final cz6 cz6Var = (cz6) this.a.get();
            if (cz6Var != null && !cz6Var.i()) {
                final IBinder asBinder = fl5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        vy6 vy6Var = w07.this.b;
                        by6 M = vy6Var.M(asBinder);
                        if (M == null || !vy6Var.Y(M)) {
                            return;
                        }
                        uba ubaVar2 = ubaVar;
                        cz6 cz6Var2 = cz6Var;
                        int i3 = i;
                        if (ubaVar2 != null) {
                            if (!vy6Var.c0(M, ubaVar2)) {
                                w07.W(cz6Var2, M, i3, new tca(-4));
                                return;
                            }
                        } else if (!vy6Var.b0(M, i2)) {
                            w07.W(cz6Var2, M, i3, new tca(-4));
                            return;
                        }
                        t07Var.m(cz6Var2, M, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(by6 by6Var, qi8 qi8Var, int i) {
        if (qi8Var.m0(17)) {
            vy6 vy6Var = this.b;
            if (!vy6Var.a0(by6Var, 17) && vy6Var.a0(by6Var, 16)) {
                return qi8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        fl5 fl5Var;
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
                fl5 a = iq6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new r64(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                fl5 a2 = iq6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new xd(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                fl5 a3 = iq6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new wr6((byte) 12)));
                    return true;
                }
                break;
            case 3005:
                fl5 a4 = iq6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new wr6((byte) 16)));
                    return true;
                }
                break;
            case 3006:
                fl5 a5 = iq6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new t64((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(iq6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) sre.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                fl5 a6 = iq6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new k07(new wn6(new l02(bundle2, readLong, (byte) 9), new l07((byte) 0), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(iq6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) sre.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(iq6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(iq6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                fl5 a7 = iq6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new k07(new wn6(new kf(readStrongBinder, readInt9, readLong2, (byte) 5), new l07((byte) 0), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                fl5 a8 = iq6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new t64((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                fl5 a9 = iq6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        tca a10 = tca.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            cz6 cz6Var = (cz6) this.a.get();
                            if (cz6Var != null && !cz6Var.i()) {
                                R(new a56(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                fl5 a11 = iq6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                cz6 cz6Var2 = (cz6) weakReference.get();
                if (a11 != null && bundle4 != null && cz6Var2 != null) {
                    try {
                        Context context = cz6Var2.f;
                        et2 a12 = et2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            bid.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            n1f.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            vz6 vz6Var = new vz6(str, callingPid, callingUid);
                            boolean K0 = kp9.J0(context).K0(vz6Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            by6 by6Var = new by6(vz6Var, i3, i4, K0, new p07(a11, i4), a12.e);
                            cz6 cz6Var3 = (cz6) weakReference.get();
                            if (cz6Var3 != null && !cz6Var3.i()) {
                                this.c.add(by6Var);
                                xec.X(cz6Var3.l, new sz6(this, cz6Var3, by6Var, a11, (byte) 2));
                            } else {
                                n1f.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    n1f.a(a11);
                    break;
                }
                break;
            case 3016:
                fl5 a13 = iq6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) sre.a(parcel, creator), (Bundle) sre.a(parcel, creator), false);
                return true;
            case 3017:
                fl5 a14 = iq6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new xd(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                fl5 a15 = iq6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new t64((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                fl5 a16 = iq6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new gn6(new e07(this, readInt17, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3020:
                fl5 a17 = iq6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new gn6(new b07(this, readInt19, readInt20), (byte) 6));
                    return true;
                }
                break;
            case 3021:
                fl5 a18 = iq6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new wr6((byte) 25)));
                    return true;
                }
                break;
            case 3022:
                fl5 a19 = iq6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new ml0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                fl5 a20 = iq6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new xt2() {
                        @Override
                        public final void accept(Object obj) {
                            ((qi8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                fl5 a21 = iq6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new s07(this) {
                        public final w07 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(by6 by6Var2, int i5) {
                            byte b = r2;
                            w07 w07Var = this.b;
                            switch (b) {
                                case 0:
                                    w07Var.S(by6Var2, i5, 11, w07.X(new wr6((byte) 28)));
                                    return;
                                case 1:
                                    w07Var.Q(by6Var2, i5);
                                    return;
                                case 2:
                                    w07Var.S(by6Var2, i5, 3, w07.X(new l07((byte) 3)));
                                    return;
                                case 3:
                                    w07Var.S(by6Var2, i5, 12, w07.X(new l07((byte) 1)));
                                    return;
                                case 4:
                                    w07Var.S(by6Var2, i5, 1, w07.X(new wr6((byte) 27)));
                                    return;
                                case 5:
                                    w07Var.S(by6Var2, i5, 9, w07.X(new l07((byte) 2)));
                                    return;
                                default:
                                    w07Var.S(by6Var2, i5, 7, w07.X(new wr6((byte) 29)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                fl5 a22 = iq6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new s07(this) {
                        public final w07 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(by6 by6Var2, int i5) {
                            byte b = r2;
                            w07 w07Var = this.b;
                            switch (b) {
                                case 0:
                                    w07Var.S(by6Var2, i5, 11, w07.X(new wr6((byte) 28)));
                                    return;
                                case 1:
                                    w07Var.Q(by6Var2, i5);
                                    return;
                                case 2:
                                    w07Var.S(by6Var2, i5, 3, w07.X(new l07((byte) 3)));
                                    return;
                                case 3:
                                    w07Var.S(by6Var2, i5, 12, w07.X(new l07((byte) 1)));
                                    return;
                                case 4:
                                    w07Var.S(by6Var2, i5, 1, w07.X(new wr6((byte) 27)));
                                    return;
                                case 5:
                                    w07Var.S(by6Var2, i5, 9, w07.X(new l07((byte) 2)));
                                    return;
                                default:
                                    w07Var.S(by6Var2, i5, 7, w07.X(new wr6((byte) 29)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                fl5 a23 = iq6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new wr6((byte) 23)));
                    return true;
                }
                break;
            case 3027:
                fl5 a24 = iq6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new gn6(new qh8(bundle5.getFloat(qh8.e, 1.0f), bundle5.getFloat(qh8.f, 1.0f)), (byte) 5)));
                        break;
                    } catch (RuntimeException e3) {
                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                fl5 a25 = iq6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new r64(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                fl5 a26 = iq6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new k07(new wn6(new t07() {
                        @Override
                        public final Object m(cz6 cz6Var4, by6 by6Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return cz6Var4.k(by6Var2, op5.u(ju6.a(by6Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return cqe.b(e4);
                                    }
                                case 1:
                                    try {
                                        return cz6Var4.k(by6Var2, op5.u(ju6.a(by6Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return cqe.b(e5);
                                    }
                                case 2:
                                    try {
                                        return cz6Var4.k(by6Var2, op5.u(ju6.a(by6Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return cqe.b(e6);
                                    }
                                default:
                                    try {
                                        ru6 b2 = ru6.b(by6Var2.c, bundle7);
                                        cz6Var4.t();
                                        cz6Var4.t.j0(b2);
                                        return cqe.c(new tca(0));
                                    } catch (RuntimeException e7) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return cqe.b(e7);
                                    }
                            }
                        }
                    }, new wr6((byte) 18), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                fl5 a27 = iq6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new k07(new wn6(new t07() {
                        @Override
                        public final Object m(cz6 cz6Var4, by6 by6Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return cz6Var4.k(by6Var2, op5.u(ju6.a(by6Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return cqe.b(e4);
                                    }
                                case 1:
                                    try {
                                        return cz6Var4.k(by6Var2, op5.u(ju6.a(by6Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return cqe.b(e5);
                                    }
                                case 2:
                                    try {
                                        return cz6Var4.k(by6Var2, op5.u(ju6.a(by6Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return cqe.b(e6);
                                    }
                                default:
                                    try {
                                        ru6 b2 = ru6.b(by6Var2.c, bundle72);
                                        cz6Var4.t();
                                        cz6Var4.t.j0(b2);
                                        return cqe.c(new tca(0));
                                    } catch (RuntimeException e7) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return cqe.b(e7);
                                    }
                            }
                        }
                    }, new e07(this, readInt36, (byte) 1), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                fl5 a28 = iq6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new k07(new wn6(new t07() {
                        @Override
                        public final Object m(cz6 cz6Var4, by6 by6Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        op5 a29 = g31.a(iBinder);
                                        lp5 p = op5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(ju6.a(by6Var2.c, bundle8));
                                            i6++;
                                        }
                                        return cz6Var4.k(by6Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return cqe.b(e4);
                                    }
                                case 1:
                                    try {
                                        op5 a30 = g31.a(iBinder);
                                        lp5 p2 = op5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(ju6.a(by6Var2.c, bundle9));
                                            i6++;
                                        }
                                        return cz6Var4.k(by6Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return cqe.b(e5);
                                    }
                                default:
                                    try {
                                        op5 a31 = g31.a(iBinder);
                                        lp5 p3 = op5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(ju6.a(by6Var2.c, bundle10));
                                            i6++;
                                        }
                                        return cz6Var4.k(by6Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return cqe.b(e6);
                                    }
                            }
                        }
                    }, new wr6((byte) 17), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                fl5 a29 = iq6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new k07(new wn6(new t07() {
                        @Override
                        public final Object m(cz6 cz6Var4, by6 by6Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        op5 a292 = g31.a(iBinder);
                                        lp5 p = op5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(ju6.a(by6Var2.c, bundle8));
                                            i6++;
                                        }
                                        return cz6Var4.k(by6Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return cqe.b(e4);
                                    }
                                case 1:
                                    try {
                                        op5 a30 = g31.a(iBinder);
                                        lp5 p2 = op5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(ju6.a(by6Var2.c, bundle9));
                                            i6++;
                                        }
                                        return cz6Var4.k(by6Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return cqe.b(e5);
                                    }
                                default:
                                    try {
                                        op5 a31 = g31.a(iBinder);
                                        lp5 p3 = op5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(ju6.a(by6Var2.c, bundle10));
                                            i6++;
                                        }
                                        return cz6Var4.k(by6Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return cqe.b(e6);
                                    }
                            }
                        }
                    }, new e07(this, readInt39, (byte) 3), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                fl5 a30 = iq6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new k07(new t07() {
                        @Override
                        public final Object m(cz6 cz6Var4, by6 by6Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return cz6Var4.k(by6Var2, op5.u(ju6.a(by6Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return cqe.b(e4);
                                    }
                                case 1:
                                    try {
                                        return cz6Var4.k(by6Var2, op5.u(ju6.a(by6Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return cqe.b(e5);
                                    }
                                case 2:
                                    try {
                                        return cz6Var4.k(by6Var2, op5.u(ju6.a(by6Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return cqe.b(e6);
                                    }
                                default:
                                    try {
                                        ru6 b2 = ru6.b(by6Var2.c, bundle72);
                                        cz6Var4.t();
                                        cz6Var4.t.j0(b2);
                                        return cqe.c(new tca(0));
                                    } catch (RuntimeException e7) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return cqe.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                fl5 a31 = iq6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new s07(this) {
                        public final w07 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(by6 by6Var2, int i5) {
                            byte b = r2;
                            w07 w07Var = this.b;
                            switch (b) {
                                case 0:
                                    w07Var.S(by6Var2, i5, 11, w07.X(new wr6((byte) 28)));
                                    return;
                                case 1:
                                    w07Var.Q(by6Var2, i5);
                                    return;
                                case 2:
                                    w07Var.S(by6Var2, i5, 3, w07.X(new l07((byte) 3)));
                                    return;
                                case 3:
                                    w07Var.S(by6Var2, i5, 12, w07.X(new l07((byte) 1)));
                                    return;
                                case 4:
                                    w07Var.S(by6Var2, i5, 1, w07.X(new wr6((byte) 27)));
                                    return;
                                case 5:
                                    w07Var.S(by6Var2, i5, 9, w07.X(new l07((byte) 2)));
                                    return;
                                default:
                                    w07Var.S(by6Var2, i5, 7, w07.X(new wr6((byte) 29)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                fl5 a32 = iq6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        cz6 cz6Var4 = (cz6) this.a.get();
                        if (cz6Var4 != null && !cz6Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final w07 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    w07 w07Var = this.b;
                                    switch (b) {
                                        case 0:
                                            vy6 vy6Var = w07Var.b;
                                            vy6Var.D0();
                                            by6 M = vy6Var.M(iBinder);
                                            if (M != null) {
                                                vy6Var.k0(M);
                                                return;
                                            }
                                            return;
                                        default:
                                            vy6 vy6Var2 = w07Var.b;
                                            by6 M2 = vy6Var2.M(iBinder);
                                            if (M2 != null) {
                                                vy6Var2.F(M2);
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
                fl5 a33 = iq6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new wr6((byte) 22)));
                    return true;
                }
                break;
            case 3037:
                fl5 a34 = iq6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new gn6(new e07(this, readInt44, (byte) 0), (byte) 6));
                    return true;
                }
                break;
            case 3038:
                fl5 a35 = iq6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new g40((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                fl5 a36 = iq6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new gn6(new kf(this, readInt47, readLong4, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3040:
                fl5 a37 = iq6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new s07(this) {
                        public final w07 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(by6 by6Var2, int i5) {
                            byte b = r2;
                            w07 w07Var = this.b;
                            switch (b) {
                                case 0:
                                    w07Var.S(by6Var2, i5, 11, w07.X(new wr6((byte) 28)));
                                    return;
                                case 1:
                                    w07Var.Q(by6Var2, i5);
                                    return;
                                case 2:
                                    w07Var.S(by6Var2, i5, 3, w07.X(new l07((byte) 3)));
                                    return;
                                case 3:
                                    w07Var.S(by6Var2, i5, 12, w07.X(new l07((byte) 1)));
                                    return;
                                case 4:
                                    w07Var.S(by6Var2, i5, 1, w07.X(new wr6((byte) 27)));
                                    return;
                                case 5:
                                    w07Var.S(by6Var2, i5, 9, w07.X(new l07((byte) 2)));
                                    return;
                                default:
                                    w07Var.S(by6Var2, i5, 7, w07.X(new wr6((byte) 29)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                fl5 a38 = iq6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new s07(this) {
                        public final w07 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(by6 by6Var2, int i5) {
                            byte b = r2;
                            w07 w07Var = this.b;
                            switch (b) {
                                case 0:
                                    w07Var.S(by6Var2, i5, 11, w07.X(new wr6((byte) 28)));
                                    return;
                                case 1:
                                    w07Var.Q(by6Var2, i5);
                                    return;
                                case 2:
                                    w07Var.S(by6Var2, i5, 3, w07.X(new l07((byte) 3)));
                                    return;
                                case 3:
                                    w07Var.S(by6Var2, i5, 12, w07.X(new l07((byte) 1)));
                                    return;
                                case 4:
                                    w07Var.S(by6Var2, i5, 1, w07.X(new wr6((byte) 27)));
                                    return;
                                case 5:
                                    w07Var.S(by6Var2, i5, 9, w07.X(new l07((byte) 2)));
                                    return;
                                default:
                                    w07Var.S(by6Var2, i5, 7, w07.X(new wr6((byte) 29)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                fl5 a39 = iq6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new wr6((byte) 13)));
                    return true;
                }
                break;
            case 3043:
                fl5 a40 = iq6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new wr6((byte) 10)));
                    return true;
                }
                break;
            case 3044:
                fl5 a41 = iq6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) sre.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new wn6(this, surface, (byte) 3)));
                    return true;
                }
                break;
            case 3045:
                fl5 a42 = iq6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        cz6 cz6Var5 = (cz6) this.a.get();
                        if (cz6Var5 != null && !cz6Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final w07 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    w07 w07Var = this.b;
                                    switch (b) {
                                        case 0:
                                            vy6 vy6Var = w07Var.b;
                                            vy6Var.D0();
                                            by6 M = vy6Var.M(iBinder);
                                            if (M != null) {
                                                vy6Var.k0(M);
                                                return;
                                            }
                                            return;
                                        default:
                                            vy6 vy6Var2 = w07Var.b;
                                            by6 M2 = vy6Var2.M(iBinder);
                                            if (M2 != null) {
                                                vy6Var2.F(M2);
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
                fl5 a43 = iq6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new s07(this) {
                        public final w07 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(by6 by6Var2, int i5) {
                            byte b = r2;
                            w07 w07Var = this.b;
                            switch (b) {
                                case 0:
                                    w07Var.S(by6Var2, i5, 11, w07.X(new wr6((byte) 28)));
                                    return;
                                case 1:
                                    w07Var.Q(by6Var2, i5);
                                    return;
                                case 2:
                                    w07Var.S(by6Var2, i5, 3, w07.X(new l07((byte) 3)));
                                    return;
                                case 3:
                                    w07Var.S(by6Var2, i5, 12, w07.X(new l07((byte) 1)));
                                    return;
                                case 4:
                                    w07Var.S(by6Var2, i5, 1, w07.X(new wr6((byte) 27)));
                                    return;
                                case 5:
                                    w07Var.S(by6Var2, i5, 9, w07.X(new l07((byte) 2)));
                                    return;
                                default:
                                    w07Var.S(by6Var2, i5, 7, w07.X(new wr6((byte) 29)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                fl5 a44 = iq6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new s07(this) {
                        public final w07 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(by6 by6Var2, int i5) {
                            byte b = r2;
                            w07 w07Var = this.b;
                            switch (b) {
                                case 0:
                                    w07Var.S(by6Var2, i5, 11, w07.X(new wr6((byte) 28)));
                                    return;
                                case 1:
                                    w07Var.Q(by6Var2, i5);
                                    return;
                                case 2:
                                    w07Var.S(by6Var2, i5, 3, w07.X(new l07((byte) 3)));
                                    return;
                                case 3:
                                    w07Var.S(by6Var2, i5, 12, w07.X(new l07((byte) 1)));
                                    return;
                                case 4:
                                    w07Var.S(by6Var2, i5, 1, w07.X(new wr6((byte) 27)));
                                    return;
                                case 5:
                                    w07Var.S(by6Var2, i5, 9, w07.X(new l07((byte) 2)));
                                    return;
                                default:
                                    w07Var.S(by6Var2, i5, 7, w07.X(new wr6((byte) 29)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                fl5 a45 = iq6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new wn6(this, t4c.b(bundle9), (byte) 2)));
                        break;
                    } catch (RuntimeException e4) {
                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                fl5 a46 = iq6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        bid.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new k07(new wr6((byte) 15, a59.a(bundle10), readString), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            bid.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                fl5 a47 = iq6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new k07(new l07(a59.a(bundle11)), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                fl5 a48 = iq6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new ml0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                fl5 a49 = iq6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new xd(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                fl5 a50 = iq6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new xd(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                fl5 a51 = iq6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new xt2() {
                        @Override
                        public final void accept(Object obj) {
                            ((qi8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                fl5 a52 = iq6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new k07(new wn6(new t07() {
                        @Override
                        public final Object m(cz6 cz6Var42, by6 by6Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return cz6Var42.k(by6Var2, op5.u(ju6.a(by6Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return cqe.b(e42);
                                    }
                                case 1:
                                    try {
                                        return cz6Var42.k(by6Var2, op5.u(ju6.a(by6Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return cqe.b(e52);
                                    }
                                case 2:
                                    try {
                                        return cz6Var42.k(by6Var2, op5.u(ju6.a(by6Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return cqe.b(e62);
                                    }
                                default:
                                    try {
                                        ru6 b2 = ru6.b(by6Var2.c, bundle72);
                                        cz6Var42.t();
                                        cz6Var42.t.j0(b2);
                                        return cqe.c(new tca(0));
                                    } catch (RuntimeException e7) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return cqe.b(e7);
                                    }
                            }
                        }
                    }, new e07(this, readInt68, (byte) 2), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                fl5 a53 = iq6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new k07(new wn6(new t07() {
                        @Override
                        public final Object m(cz6 cz6Var42, by6 by6Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        op5 a292 = g31.a(iBinder);
                                        lp5 p = op5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(ju6.a(by6Var2.c, bundle82));
                                            i6++;
                                        }
                                        return cz6Var42.k(by6Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return cqe.b(e42);
                                    }
                                case 1:
                                    try {
                                        op5 a302 = g31.a(iBinder);
                                        lp5 p2 = op5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(ju6.a(by6Var2.c, bundle92));
                                            i6++;
                                        }
                                        return cz6Var42.k(by6Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return cqe.b(e52);
                                    }
                                default:
                                    try {
                                        op5 a312 = g31.a(iBinder);
                                        lp5 p3 = op5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(ju6.a(by6Var2.c, bundle102));
                                            i6++;
                                        }
                                        return cz6Var42.k(by6Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return cqe.b(e62);
                                    }
                            }
                        }
                    }, new b07(this, readInt70, readInt71), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                fl5 a54 = iq6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new u41((byte) 10, nz.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                fl5 a55 = iq6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new wr6((byte) 9)));
                    return true;
                }
                break;
            case 3059:
                fl5 a56 = iq6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new wr6((byte) 20)));
                    return true;
                }
                break;
            case 3060:
                fl5 a57 = iq6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) sre.a(parcel, creator2);
                Bundle bundle15 = (Bundle) sre.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    fl5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    fl5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(fl5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                fl5 a58 = iq6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) sre.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new fz0(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                fl5 a59 = iq6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new b07(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                lu6 lu6Var = null;
                switch (i) {
                    case 4001:
                        fl5 a60 = iq6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    lu6Var = lu6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    bid.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new k07(new wr6(lu6Var, (byte) 21), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        fl5 a61 = iq6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                bid.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new k07(new wr6(readString2, (byte) 14), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        fl5 a62 = iq6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                bid.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                bid.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                bid.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        lu6Var = lu6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new k07(new wr6(readString3, readInt85, readInt86, lu6Var, (byte) 8), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        fl5 a63 = iq6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                bid.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        lu6Var = lu6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new k07(new wr6((byte) 26, lu6Var, readString4), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        fl5 a64 = iq6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                bid.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                bid.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                bid.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        lu6Var = lu6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new k07(new wr6(readString5, readInt89, readInt90, lu6Var, (byte) 19), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        fl5 a65 = iq6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) sre.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                bid.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        lu6Var = lu6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        bid.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new k07(new wr6((byte) 24, lu6Var, readString6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        fl5 a66 = iq6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                bid.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new k07(new wr6(readString7, (byte) 7), (byte) 0));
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
