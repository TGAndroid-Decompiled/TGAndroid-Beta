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
public final class w27 extends Binder implements IInterface {
    public final WeakReference a;
    public final v07 b;
    public final CopyOnWriteArraySet c;
    public be9 d;
    public he9 e;
    public int f;
    public fr5 i;
    public fr5 j;
    public int k;
    public cxb l;
    public v27 m;
    public u27 n;

    public w27(c17 c17Var) {
        attachInterface(this, "androidx.media3.session.IMediaSession");
        this.a = new WeakReference(c17Var);
        this.b = new v07(c17Var);
        this.c = new CopyOnWriteArraySet();
        be9 be9Var = be9.r;
        this.d = be9Var;
        this.e = he9.h;
        this.i = be9Var;
        this.j = be9Var;
        this.k = 0;
    }

    public static void W(c17 c17Var, b07 b07Var, int i, dfa dfaVar) {
        try {
            a07 a07Var = b07Var.e;
            a07Var.getClass();
            a07Var.g(i, dfaVar);
            c17Var.c.a(true, true);
        } catch (RemoteException e) {
            ald.g("MediaSessionStub", "Failed to send result to controller " + b07Var, e);
        }
    }

    public static hp6 X(ru2 ru2Var) {
        return new hp6(new hp6(ru2Var, (byte) 7), (byte) 6);
    }

    public static bb6 e(c17 c17Var, b07 b07Var, int i, t27 t27Var, ru2 ru2Var) {
        if (c17Var.i()) {
            return dr5.b;
        }
        bb6 bb6Var = (bb6) t27Var.n(c17Var, b07Var, i);
        ?? obj = new Object();
        bb6Var.b(new s17(c17Var, obj, ru2Var, bb6Var, (byte) 3), tp3.a);
        return obj;
    }

    public final void P(hn5 hn5Var, int i, Bundle bundle, Bundle bundle2, boolean z) {
        eea eeaVar;
        Bundle o = jhc.o(bundle2);
        if (hn5Var != null && bundle != null && o != null) {
            try {
                int i2 = bundle.getInt(eea.h, 0);
                if (i2 != 0) {
                    eeaVar = new eea(i2);
                } else {
                    String string = bundle.getString(eea.i);
                    string.getClass();
                    Bundle o2 = jhc.o(bundle.getBundle(eea.j));
                    if (o2 == null) {
                        o2 = Bundle.EMPTY;
                    }
                    eeaVar = new eea(string, o2);
                }
                if (eo2.i(eeaVar.b)) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        c17 c17Var = (c17) this.a.get();
                        if (c17Var != null && !c17Var.i()) {
                            R(new se(this, hn5Var.asBinder(), eeaVar, c17Var, i, hn5Var, (byte) 6));
                        }
                        return;
                    } finally {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    }
                }
                d(hn5Var, i, eeaVar, 0, new l27(new ue6(z, eeaVar, o), (byte) 1));
            } catch (RuntimeException e) {
                ald.g("MediaSessionStub", "Ignoring malformed Bundle for SessionCommand", e);
            }
        }
    }

    public final void Q(b07 b07Var, int i) {
        S(b07Var, i, 1, X(new xp6(this, b07Var, (byte) 6)));
    }

    public final void R(Runnable runnable) {
        c17 c17Var = (c17) this.a.get();
        if (c17Var != null) {
            jhc.X(c17Var.l, runnable);
        }
    }

    public final void S(final b07 b07Var, final int i, int i2, final t27 t27Var) {
        boolean z;
        WeakReference weakReference = this.a;
        c17 c17Var = (c17) weakReference.get();
        if (c17Var != null) {
            if (Looper.myLooper() == c17Var.l.getLooper()) {
                z = true;
            } else {
                z = false;
            }
            x1f.p(z);
        }
        final c17 c17Var2 = (c17) weakReference.get();
        if (c17Var2 != null && !c17Var2.i()) {
            v07 v07Var = this.b;
            if (v07Var.Y(b07Var)) {
                if (!v07Var.a0(b07Var, i2)) {
                    W(c17Var2, b07Var, i, new dfa(-4));
                    return;
                }
                jpf jpfVar = c17Var2.e;
                c17Var2.q(b07Var);
                jpfVar.getClass();
                if (i2 == 27) {
                    t27Var.n(c17Var2, b07Var, i);
                    v07Var.i(b07Var, i2, new Object());
                    return;
                }
                v07Var.i(b07Var, i2, new wt2() {
                    @Override
                    public final bb6 run() {
                        return (bb6) t27.this.n(c17Var2, b07Var, i);
                    }
                });
            }
        }
    }

    public final void T() {
        this.a.clear();
        v07 v07Var = this.b;
        ((WeakReference) v07Var.d).clear();
        pr5 N = v07Var.N();
        int size = N.size();
        int i = 0;
        while (i < size) {
            Object obj = N.get(i);
            i++;
            b07 b07Var = (b07) obj;
            v07Var.j0(b07Var);
            a07 a07Var = b07Var.e;
            if (a07Var != null) {
                a07Var.e();
            }
        }
        CopyOnWriteArraySet copyOnWriteArraySet = this.c;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            a07 a07Var2 = ((b07) it.next()).e;
            if (a07Var2 != null) {
                a07Var2.e();
            }
        }
        copyOnWriteArraySet.clear();
    }

    public final void U(qk8 qk8Var, HashMap hashMap) {
        String str;
        Object obj = qk8Var.d;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.j.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void V(qk8 qk8Var, HashMap hashMap) {
        String str;
        Object obj = qk8Var.a;
        if (obj != null && !hashMap.containsKey(obj) && (str = (String) this.i.get(obj)) != null) {
            hashMap.put(obj, str);
        }
    }

    public final void Y(hn5 hn5Var, int i, Bundle bundle, boolean z) {
        if (hn5Var != null && bundle != null) {
            b(hn5Var, i, 31, new l27(new xp6(new f51((byte) 9, bundle, z), new i27((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final void Z(hn5 hn5Var, int i, IBinder iBinder, boolean z) {
        if (hn5Var != null && iBinder != null) {
            b(hn5Var, i, 20, new l27(new xp6(new f51((byte) 11, iBinder, z), new i27((byte) 10), (byte) 4), (byte) 1));
        }
    }

    public final qk8 a(qk8 qk8Var) {
        Object obj;
        Object obj2 = qk8Var.a;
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
        int i = qk8Var.b;
        Object obj3 = obj;
        jw6 jw6Var = qk8Var.c;
        Object obj4 = qk8Var.d;
        if (obj4 != null) {
            Object obj5 = (String) this.j.get(obj4);
            if (obj5 == null) {
                obj5 = obj4;
            }
            obj3 = obj5;
        }
        return new qk8(obj2, i, jw6Var, obj3, qk8Var.e, qk8Var.f, qk8Var.g, qk8Var.h, qk8Var.i);
    }

    public final yk8 a0(yk8 yk8Var) {
        v27 v27Var;
        f7c f7cVar;
        boolean z;
        cxb cxbVar = yk8Var.j;
        qk8 qk8Var = yk8Var.d;
        qk8 qk8Var2 = yk8Var.e;
        afa afaVar = yk8Var.c;
        if (cxbVar.p()) {
            return yk8Var;
        }
        if (!Objects.equals(this.l, cxbVar) || (v27Var = this.m) == null) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            bxb bxbVar = new bxb();
            for (int i = 0; i < cxbVar.o(); i++) {
                cxbVar.n(i, bxbVar);
                Object obj = bxbVar.a;
                if (obj != null && !hashMap.containsKey(obj)) {
                    String str = (String) this.i.get(bxbVar.a);
                    Object obj2 = bxbVar.a;
                    if (str == null) {
                        int i2 = this.k;
                        this.k = i2 + 1;
                        String str2 = jhc.a;
                        str = Integer.toString(i2, 36);
                    }
                    hashMap.put(obj2, str);
                }
            }
            zwb zwbVar = new zwb();
            for (int i3 = 0; i3 < cxbVar.h(); i3++) {
                cxbVar.f(i3, zwbVar, true);
                Object obj3 = zwbVar.b;
                if (obj3 != null && !hashMap2.containsKey(obj3)) {
                    String str3 = (String) this.j.get(zwbVar.b);
                    Object obj4 = zwbVar.b;
                    if (str3 == null) {
                        int i4 = this.k;
                        this.k = i4 + 1;
                        String str4 = jhc.a;
                        str3 = Integer.toString(i4, 36);
                    }
                    hashMap2.put(obj4, str3);
                }
                Object obj5 = zwbVar.a;
                if (obj5 != null && !hashMap2.containsKey(obj5)) {
                    String str5 = (String) this.j.get(zwbVar.a);
                    Object obj6 = zwbVar.a;
                    if (str5 == null) {
                        int i5 = this.k;
                        this.k = i5 + 1;
                        String str6 = jhc.a;
                        str5 = Integer.toString(i5, 36);
                    }
                    hashMap2.put(obj6, str5);
                }
            }
            V(afaVar.a, hashMap);
            V(qk8Var, hashMap);
            V(qk8Var2, hashMap);
            U(afaVar.a, hashMap2);
            U(qk8Var, hashMap2);
            U(qk8Var2, hashMap2);
            this.i = fr5.g(hashMap);
            this.j = fr5.g(hashMap2);
            this.l = cxbVar;
            v27Var = new v27(cxbVar, this.i, this.j);
            this.m = v27Var;
        }
        afa afaVar2 = new afa(a(afaVar.a), afaVar.b, afaVar.c, afaVar.d, afaVar.e, afaVar.f, afaVar.g, afaVar.h, afaVar.i, afaVar.j);
        qk8 a = a(qk8Var);
        qk8 a2 = a(qk8Var2);
        l74 l74Var = yk8Var.a;
        int i6 = yk8Var.b;
        int i7 = yk8Var.f;
        ck8 ck8Var = yk8Var.g;
        int i8 = yk8Var.h;
        boolean z2 = yk8Var.i;
        int i9 = yk8Var.k;
        klc klcVar = yk8Var.l;
        rw6 rw6Var = yk8Var.m;
        float f = yk8Var.n;
        float f2 = yk8Var.o;
        int i10 = yk8Var.p;
        a00 a00Var = yk8Var.q;
        t53 t53Var = yk8Var.r;
        cg3 cg3Var = yk8Var.s;
        int i11 = yk8Var.t;
        boolean z3 = yk8Var.u;
        boolean z4 = yk8Var.v;
        int i12 = yk8Var.w;
        boolean z5 = yk8Var.x;
        boolean z6 = yk8Var.y;
        int i13 = yk8Var.z;
        int i14 = yk8Var.A;
        rw6 rw6Var2 = yk8Var.B;
        long j = yk8Var.C;
        long j2 = yk8Var.D;
        long j3 = yk8Var.E;
        i7c i7cVar = yk8Var.F;
        f7c f7cVar2 = yk8Var.G;
        if (!v27Var.p()) {
            f7cVar = f7cVar2;
            if (afaVar2.a.b >= v27Var.e.o()) {
                z = false;
                x1f.p(z);
                return new yk8(l74Var, i6, afaVar2, a, a2, i7, ck8Var, i8, z2, klcVar, v27Var, i9, rw6Var, f, f2, a00Var, i10, t53Var, cg3Var, i11, z3, z4, i12, i13, i14, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
            }
        } else {
            f7cVar = f7cVar2;
        }
        z = true;
        x1f.p(z);
        return new yk8(l74Var, i6, afaVar2, a, a2, i7, ck8Var, i8, z2, klcVar, v27Var, i9, rw6Var, f, f2, a00Var, i10, t53Var, cg3Var, i11, z3, z4, i12, i13, i14, z5, z6, rw6Var2, j, j2, j3, i7cVar, f7cVar);
    }

    public final void b(hn5 hn5Var, int i, int i2, t27 t27Var) {
        c(hn5Var, i, new s74(this, i2, t27Var));
    }

    public final yk8 b0(yk8 yk8Var) {
        pr5 pr5Var = yk8Var.F.a;
        ?? jpVar = new jp(4);
        jp jpVar2 = new jp(4);
        for (int i = 0; i < pr5Var.size(); i++) {
            w6c w6cVar = ((h7c) pr5Var.get(i)).b;
            String str = w6cVar.b;
            String str2 = (String) this.d.get(w6cVar);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                int i2 = this.f;
                this.f = i2 + 1;
                String str3 = jhc.a;
                sb.append(Integer.toString(i2, 36));
                sb.append("-");
                sb.append(str);
                str2 = sb.toString();
            }
            jpVar.E(w6cVar, str2);
            jpVar2.x(str, str2);
        }
        this.d = jpVar.D();
        this.e = jpVar2.e(false);
        mr5 p = pr5.p();
        for (int i3 = 0; i3 < pr5Var.size(); i3++) {
            h7c h7cVar = (h7c) pr5Var.get(i3);
            p.c(new h7c(c0(h7cVar.b), h7cVar.c, h7cVar.d, h7cVar.e));
        }
        yk8 a = yk8Var.a(new i7c(p.f()));
        f7c f7cVar = a.G;
        if (f7cVar.H.isEmpty()) {
            return a;
        }
        e7c c = f7cVar.a().c();
        yec n = f7cVar.H.values().n();
        while (n.hasNext()) {
            c7c c7cVar = (c7c) n.next();
            c.a(new c7c(c0(c7cVar.a), c7cVar.b));
        }
        return a.d(c.b());
    }

    public final void c(hn5 hn5Var, int i, s27 s27Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            c17 c17Var = (c17) this.a.get();
            if (c17Var != null && !c17Var.i()) {
                R(new b76(this, hn5Var.asBinder(), s27Var, i, (byte) 5));
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final w6c c0(w6c w6cVar) {
        String str;
        String str2 = (String) this.d.get(w6cVar);
        if (str2 == null) {
            str2 = w6cVar.b;
        }
        int i = 0;
        while (true) {
            int i2 = w6cVar.a;
            kq4[] kq4VarArr = w6cVar.d;
            if (i < i2) {
                if (kq4VarArr[i].n != null) {
                    kq4[] kq4VarArr2 = new kq4[i2];
                    for (int i3 = 0; i3 < w6cVar.a; i3++) {
                        kq4 kq4Var = kq4VarArr[i3];
                        String str3 = kq4Var.n;
                        if (str3 != null) {
                            str = (String) this.e.get(str3);
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            jq4 a = kq4Var.a();
                            a.m = str;
                            kq4VarArr2[i3] = new kq4(a);
                        } else {
                            kq4VarArr2[i3] = kq4Var;
                        }
                    }
                    return new w6c(str2, kq4VarArr2);
                }
                i++;
            } else {
                return new w6c(str2, kq4VarArr);
            }
        }
    }

    public final void d(hn5 hn5Var, final int i, final eea eeaVar, final int i2, final t27 t27Var) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final c17 c17Var = (c17) this.a.get();
            if (c17Var != null && !c17Var.i()) {
                final IBinder asBinder = hn5Var.asBinder();
                R(new Runnable() {
                    @Override
                    public final void run() {
                        v07 v07Var = w27.this.b;
                        b07 O = v07Var.O(asBinder);
                        if (O == null || !v07Var.Y(O)) {
                            return;
                        }
                        eea eeaVar2 = eeaVar;
                        c17 c17Var2 = c17Var;
                        int i3 = i;
                        if (eeaVar2 != null) {
                            if (!v07Var.d0(O, eeaVar2)) {
                                w27.W(c17Var2, O, i3, new dfa(-4));
                                return;
                            }
                        } else if (!v07Var.c0(O, i2)) {
                            w27.W(c17Var2, O, i3, new dfa(-4));
                            return;
                        }
                        t27Var.n(c17Var2, O, i3);
                    }
                });
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public final int f(b07 b07Var, cl8 cl8Var, int i) {
        if (cl8Var.m0(17)) {
            v07 v07Var = this.b;
            if (!v07Var.a0(b07Var, 17) && v07Var.a0(b07Var, 16)) {
                return cl8Var.l0() + i;
            }
        }
        return i;
    }

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        hn5 hn5Var;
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
                hn5 a = js6.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                float readFloat = parcel.readFloat();
                if (a != null && readFloat >= 0.0f && readFloat <= 1.0f) {
                    b(a, readInt, 24, X(new p74(readFloat, (byte) 2)));
                    break;
                }
                break;
            case 3003:
                hn5 a2 = js6.a(parcel.readStrongBinder());
                int readInt2 = parcel.readInt();
                int readInt3 = parcel.readInt();
                if (a2 != null && readInt3 >= 0) {
                    b(a2, readInt2, 25, X(new xd(readInt3, (byte) 9)));
                    return true;
                }
                break;
            case 3004:
                hn5 a3 = js6.a(parcel.readStrongBinder());
                int readInt4 = parcel.readInt();
                if (a3 != null) {
                    b(a3, readInt4, 26, X(new ue6((byte) 22)));
                    return true;
                }
                break;
            case 3005:
                hn5 a4 = js6.a(parcel.readStrongBinder());
                int readInt5 = parcel.readInt();
                if (a4 != null) {
                    b(a4, readInt5, 26, X(new ue6((byte) 26)));
                    return true;
                }
                break;
            case 3006:
                hn5 a5 = js6.a(parcel.readStrongBinder());
                int readInt6 = parcel.readInt();
                boolean z2 = parcel.readInt() != 0;
                if (a5 != null) {
                    b(a5, readInt6, 26, X(new r74((byte) 4, z2)));
                    return true;
                }
                break;
            case 3007:
                Y(js6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) wue.a(parcel, Bundle.CREATOR), true);
                return true;
            case 3008:
                hn5 a6 = js6.a(parcel.readStrongBinder());
                int readInt7 = parcel.readInt();
                Bundle bundle2 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                long readLong = parcel.readLong();
                if (a6 != null && bundle2 != null) {
                    b(a6, readInt7, 31, new l27(new xp6(new u02(bundle2, readLong, (byte) 9), new i27((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3009:
                Y(js6.a(parcel.readStrongBinder()), parcel.readInt(), (Bundle) wue.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                return true;
            case 3010:
                Z(js6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                return true;
            case 3011:
                Z(js6.a(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                return true;
            case 3012:
                hn5 a7 = js6.a(parcel.readStrongBinder());
                int readInt8 = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                int readInt9 = parcel.readInt();
                long readLong2 = parcel.readLong();
                if (a7 != null && readStrongBinder != null && (readInt9 == -1 || readInt9 >= 0)) {
                    b(a7, readInt8, 20, new l27(new xp6(new kf(readStrongBinder, readInt9, readLong2, (byte) 5), new i27((byte) 10), (byte) 4), (byte) 1));
                    return true;
                }
                break;
            case 3013:
                hn5 a8 = js6.a(parcel.readStrongBinder());
                int readInt10 = parcel.readInt();
                boolean z3 = parcel.readInt() != 0;
                if (a8 != null) {
                    b(a8, readInt10, 1, X(new r74((byte) 3, z3)));
                    return true;
                }
                break;
            case 3014:
                hn5 a9 = js6.a(parcel.readStrongBinder());
                int readInt11 = parcel.readInt();
                Bundle bundle3 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                if (a9 != null && bundle3 != null) {
                    try {
                        dfa a10 = dfa.a(bundle3);
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            c17 c17Var = (c17) this.a.get();
                            if (c17Var != null && !c17Var.i()) {
                                R(new b76(this, a9.asBinder(), readInt11, a10, (byte) 4));
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e) {
                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for SessionResult", e);
                        break;
                    }
                }
                break;
            case 3015:
                hn5 a11 = js6.a(parcel.readStrongBinder());
                parcel.readInt();
                Bundle bundle4 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                WeakReference weakReference = this.a;
                c17 c17Var2 = (c17) weakReference.get();
                if (a11 != null && bundle4 != null && c17Var2 != null) {
                    try {
                        Context context = c17Var2.f;
                        yt2 a12 = yt2.a(bundle4);
                        int callingUid = Binder.getCallingUid();
                        int callingPid = Binder.getCallingPid();
                        String str = a12.c;
                        String[] packagesForUid = context.getPackageManager().getPackagesForUid(callingUid);
                        if (packagesForUid != null && packagesForUid.length != 0) {
                            for (String str2 : packagesForUid) {
                                if (!str2.equals(str)) {
                                }
                            }
                            ald.f("MediaSessionStub", "Ignoring connection from invalid package name " + str + " (uid=" + callingUid + ")");
                            k4f.a(a11);
                            break;
                        }
                        long clearCallingIdentity2 = Binder.clearCallingIdentity();
                        if (callingPid == 0) {
                            callingPid = a12.d;
                        }
                        try {
                            v17 v17Var = new v17(str, callingPid, callingUid);
                            boolean B = tr9.A(context).B(v17Var);
                            int i3 = a12.a;
                            int i4 = a12.b;
                            b07 b07Var = new b07(v17Var, i3, i4, B, new p27(a11, i4), a12.e);
                            c17 c17Var3 = (c17) weakReference.get();
                            if (c17Var3 != null && !c17Var3.i()) {
                                this.c.add(b07Var);
                                jhc.X(c17Var3.l, new s17(this, c17Var3, b07Var, a11, (byte) 2));
                            } else {
                                k4f.a(a11);
                            }
                            break;
                        } finally {
                        }
                    } catch (RuntimeException e2) {
                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for ConnectionRequest", e2);
                        break;
                    }
                } else {
                    k4f.a(a11);
                    break;
                }
                break;
            case 3016:
                hn5 a13 = js6.a(parcel.readStrongBinder());
                int readInt12 = parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                P(a13, readInt12, (Bundle) wue.a(parcel, creator), (Bundle) wue.a(parcel, creator), false);
                return true;
            case 3017:
                hn5 a14 = js6.a(parcel.readStrongBinder());
                int readInt13 = parcel.readInt();
                int readInt14 = parcel.readInt();
                if (a14 != null && (readInt14 == 2 || readInt14 == 0 || readInt14 == 1)) {
                    b(a14, readInt13, 15, X(new xd(readInt14, (byte) 8)));
                    return true;
                }
                break;
            case 3018:
                hn5 a15 = js6.a(parcel.readStrongBinder());
                int readInt15 = parcel.readInt();
                boolean z4 = parcel.readInt() != 0;
                if (a15 != null) {
                    b(a15, readInt15, 14, X(new r74((byte) 5, z4)));
                    return true;
                }
                break;
            case 3019:
                hn5 a16 = js6.a(parcel.readStrongBinder());
                int readInt16 = parcel.readInt();
                int readInt17 = parcel.readInt();
                if (a16 != null && readInt17 >= 0) {
                    b(a16, readInt16, 20, new hp6(new e27(this, readInt17, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3020:
                hn5 a17 = js6.a(parcel.readStrongBinder());
                int readInt18 = parcel.readInt();
                int readInt19 = parcel.readInt();
                int readInt20 = parcel.readInt();
                if (a17 != null && readInt19 >= 0 && readInt20 >= readInt19) {
                    b(a17, readInt18, 20, new hp6(new b27(this, readInt19, readInt20), (byte) 6));
                    return true;
                }
                break;
            case 3021:
                hn5 a18 = js6.a(parcel.readStrongBinder());
                int readInt21 = parcel.readInt();
                if (a18 != null) {
                    b(a18, readInt21, 20, X(new i27((byte) 5)));
                    return true;
                }
                break;
            case 3022:
                hn5 a19 = js6.a(parcel.readStrongBinder());
                int readInt22 = parcel.readInt();
                int readInt23 = parcel.readInt();
                int readInt24 = parcel.readInt();
                if (a19 != null && readInt23 >= 0 && readInt24 >= 0) {
                    b(a19, readInt22, 20, X(new xl0(readInt23, readInt24, (byte) 5)));
                    return true;
                }
                break;
            case 3023:
                hn5 a20 = js6.a(parcel.readStrongBinder());
                int readInt25 = parcel.readInt();
                final int readInt26 = parcel.readInt();
                final int readInt27 = parcel.readInt();
                final int readInt28 = parcel.readInt();
                if (a20 != null && readInt26 >= 0 && readInt27 >= readInt26 && readInt28 >= 0) {
                    b(a20, readInt25, 20, X(new ru2() {
                        @Override
                        public final void accept(Object obj) {
                            ((cl8) obj).t0(readInt26, readInt27, readInt28);
                        }
                    }));
                    return true;
                }
                break;
            case 3024:
                hn5 a21 = js6.a(parcel.readStrongBinder());
                int readInt29 = parcel.readInt();
                if (a21 != null) {
                    c(a21, readInt29, new s27(this) {
                        public final w27 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(b07 b07Var2, int i5) {
                            byte b = r2;
                            w27 w27Var = this.b;
                            switch (b) {
                                case 0:
                                    w27Var.S(b07Var2, i5, 11, w27.X(new i27((byte) 8)));
                                    return;
                                case 1:
                                    w27Var.Q(b07Var2, i5);
                                    return;
                                case 2:
                                    w27Var.S(b07Var2, i5, 3, w27.X(new i27((byte) 13)));
                                    return;
                                case 3:
                                    w27Var.S(b07Var2, i5, 12, w27.X(new i27((byte) 11)));
                                    return;
                                case 4:
                                    w27Var.S(b07Var2, i5, 1, w27.X(new i27((byte) 7)));
                                    return;
                                case 5:
                                    w27Var.S(b07Var2, i5, 9, w27.X(new i27((byte) 12)));
                                    return;
                                default:
                                    w27Var.S(b07Var2, i5, 7, w27.X(new i27((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3025:
                hn5 a22 = js6.a(parcel.readStrongBinder());
                int readInt30 = parcel.readInt();
                if (a22 != null) {
                    c(a22, readInt30, new s27(this) {
                        public final w27 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(b07 b07Var2, int i5) {
                            byte b = r2;
                            w27 w27Var = this.b;
                            switch (b) {
                                case 0:
                                    w27Var.S(b07Var2, i5, 11, w27.X(new i27((byte) 8)));
                                    return;
                                case 1:
                                    w27Var.Q(b07Var2, i5);
                                    return;
                                case 2:
                                    w27Var.S(b07Var2, i5, 3, w27.X(new i27((byte) 13)));
                                    return;
                                case 3:
                                    w27Var.S(b07Var2, i5, 12, w27.X(new i27((byte) 11)));
                                    return;
                                case 4:
                                    w27Var.S(b07Var2, i5, 1, w27.X(new i27((byte) 7)));
                                    return;
                                case 5:
                                    w27Var.S(b07Var2, i5, 9, w27.X(new i27((byte) 12)));
                                    return;
                                default:
                                    w27Var.S(b07Var2, i5, 7, w27.X(new i27((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3026:
                hn5 a23 = js6.a(parcel.readStrongBinder());
                int readInt31 = parcel.readInt();
                if (a23 != null) {
                    b(a23, readInt31, 2, X(new i27((byte) 3)));
                    return true;
                }
                break;
            case 3027:
                hn5 a24 = js6.a(parcel.readStrongBinder());
                int readInt32 = parcel.readInt();
                Bundle bundle5 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                if (a24 != null && bundle5 != null) {
                    try {
                        b(a24, readInt32, 13, X(new hp6(new ck8(bundle5.getFloat(ck8.e, 1.0f), bundle5.getFloat(ck8.f, 1.0f)), (byte) 5)));
                        break;
                    } catch (RuntimeException e3) {
                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for PlaybackParameters", e3);
                        break;
                    }
                }
                break;
            case 3028:
                hn5 a25 = js6.a(parcel.readStrongBinder());
                int readInt33 = parcel.readInt();
                float readFloat2 = parcel.readFloat();
                if (a25 != null && readFloat2 > 0.0f) {
                    b(a25, readInt33, 13, X(new p74(readFloat2, (byte) 1)));
                    return true;
                }
                break;
            case 3029:
                hn5 a26 = js6.a(parcel.readStrongBinder());
                int readInt34 = parcel.readInt();
                final Bundle bundle6 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                if (a26 != null && bundle6 != null) {
                    b(a26, readInt34, 20, new l27(new xp6(new t27() {
                        @Override
                        public final Object n(c17 c17Var4, b07 b07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle7 = bundle6;
                            switch (b) {
                                case 0:
                                    try {
                                        return c17Var4.k(b07Var2, pr5.u(jw6.a(b07Var2.c, bundle7)));
                                    } catch (RuntimeException e4) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return ete.b(e4);
                                    }
                                case 1:
                                    try {
                                        return c17Var4.k(b07Var2, pr5.u(jw6.a(b07Var2.c, bundle7)));
                                    } catch (RuntimeException e5) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return ete.b(e5);
                                    }
                                case 2:
                                    try {
                                        return c17Var4.k(b07Var2, pr5.u(jw6.a(b07Var2.c, bundle7)));
                                    } catch (RuntimeException e6) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return ete.b(e6);
                                    }
                                default:
                                    try {
                                        rw6 b2 = rw6.b(b07Var2.c, bundle7);
                                        c17Var4.t();
                                        c17Var4.t.j0(b2);
                                        return ete.c(new dfa(0));
                                    } catch (RuntimeException e7) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return ete.b(e7);
                                    }
                            }
                        }
                    }, new ue6((byte) 28), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3030:
                hn5 a27 = js6.a(parcel.readStrongBinder());
                int readInt35 = parcel.readInt();
                int readInt36 = parcel.readInt();
                final Bundle bundle7 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                if (a27 != null && bundle7 != null && readInt36 >= 0) {
                    b(a27, readInt35, 20, new l27(new xp6(new t27() {
                        @Override
                        public final Object n(c17 c17Var4, b07 b07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle7;
                            switch (b) {
                                case 0:
                                    try {
                                        return c17Var4.k(b07Var2, pr5.u(jw6.a(b07Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return ete.b(e4);
                                    }
                                case 1:
                                    try {
                                        return c17Var4.k(b07Var2, pr5.u(jw6.a(b07Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return ete.b(e5);
                                    }
                                case 2:
                                    try {
                                        return c17Var4.k(b07Var2, pr5.u(jw6.a(b07Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return ete.b(e6);
                                    }
                                default:
                                    try {
                                        rw6 b2 = rw6.b(b07Var2.c, bundle72);
                                        c17Var4.t();
                                        c17Var4.t.j0(b2);
                                        return ete.c(new dfa(0));
                                    } catch (RuntimeException e7) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return ete.b(e7);
                                    }
                            }
                        }
                    }, new e27(this, readInt36, (byte) 1), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3031:
                hn5 a28 = js6.a(parcel.readStrongBinder());
                int readInt37 = parcel.readInt();
                final IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (a28 != null && readStrongBinder2 != null) {
                    b(a28, readInt37, 20, new l27(new xp6(new t27() {
                        @Override
                        public final Object n(c17 c17Var4, b07 b07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder2;
                            switch (b) {
                                case 0:
                                    try {
                                        pr5 a29 = r31.a(iBinder);
                                        mr5 p = pr5.p();
                                        while (i6 < a29.size()) {
                                            Bundle bundle8 = (Bundle) a29.get(i6);
                                            bundle8.getClass();
                                            p.c(jw6.a(b07Var2.c, bundle8));
                                            i6++;
                                        }
                                        return c17Var4.k(b07Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return ete.b(e4);
                                    }
                                case 1:
                                    try {
                                        pr5 a30 = r31.a(iBinder);
                                        mr5 p2 = pr5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(jw6.a(b07Var2.c, bundle9));
                                            i6++;
                                        }
                                        return c17Var4.k(b07Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return ete.b(e5);
                                    }
                                default:
                                    try {
                                        pr5 a31 = r31.a(iBinder);
                                        mr5 p3 = pr5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(jw6.a(b07Var2.c, bundle10));
                                            i6++;
                                        }
                                        return c17Var4.k(b07Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return ete.b(e6);
                                    }
                            }
                        }
                    }, new ue6((byte) 27), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3032:
                hn5 a29 = js6.a(parcel.readStrongBinder());
                int readInt38 = parcel.readInt();
                int readInt39 = parcel.readInt();
                final IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (a29 != null && readStrongBinder3 != null && readInt39 >= 0) {
                    b(a29, readInt38, 20, new l27(new xp6(new t27() {
                        @Override
                        public final Object n(c17 c17Var4, b07 b07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder3;
                            switch (b) {
                                case 0:
                                    try {
                                        pr5 a292 = r31.a(iBinder);
                                        mr5 p = pr5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle8 = (Bundle) a292.get(i6);
                                            bundle8.getClass();
                                            p.c(jw6.a(b07Var2.c, bundle8));
                                            i6++;
                                        }
                                        return c17Var4.k(b07Var2, p.f());
                                    } catch (RuntimeException e4) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return ete.b(e4);
                                    }
                                case 1:
                                    try {
                                        pr5 a30 = r31.a(iBinder);
                                        mr5 p2 = pr5.p();
                                        while (i6 < a30.size()) {
                                            Bundle bundle9 = (Bundle) a30.get(i6);
                                            bundle9.getClass();
                                            p2.c(jw6.a(b07Var2.c, bundle9));
                                            i6++;
                                        }
                                        return c17Var4.k(b07Var2, p2.f());
                                    } catch (RuntimeException e5) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return ete.b(e5);
                                    }
                                default:
                                    try {
                                        pr5 a31 = r31.a(iBinder);
                                        mr5 p3 = pr5.p();
                                        while (i6 < a31.size()) {
                                            Bundle bundle10 = (Bundle) a31.get(i6);
                                            bundle10.getClass();
                                            p3.c(jw6.a(b07Var2.c, bundle10));
                                            i6++;
                                        }
                                        return c17Var4.k(b07Var2, p3.f());
                                    } catch (RuntimeException e6) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return ete.b(e6);
                                    }
                            }
                        }
                    }, new e27(this, readInt39, (byte) 3), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3033:
                hn5 a30 = js6.a(parcel.readStrongBinder());
                int readInt40 = parcel.readInt();
                final Bundle bundle8 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                if (a30 != null && bundle8 != null) {
                    b(a30, readInt40, 19, new l27(new t27() {
                        @Override
                        public final Object n(c17 c17Var4, b07 b07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle8;
                            switch (b) {
                                case 0:
                                    try {
                                        return c17Var4.k(b07Var2, pr5.u(jw6.a(b07Var2.c, bundle72)));
                                    } catch (RuntimeException e4) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e4);
                                        return ete.b(e4);
                                    }
                                case 1:
                                    try {
                                        return c17Var4.k(b07Var2, pr5.u(jw6.a(b07Var2.c, bundle72)));
                                    } catch (RuntimeException e5) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e5);
                                        return ete.b(e5);
                                    }
                                case 2:
                                    try {
                                        return c17Var4.k(b07Var2, pr5.u(jw6.a(b07Var2.c, bundle72)));
                                    } catch (RuntimeException e6) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e6);
                                        return ete.b(e6);
                                    }
                                default:
                                    try {
                                        rw6 b2 = rw6.b(b07Var2.c, bundle72);
                                        c17Var4.t();
                                        c17Var4.t.j0(b2);
                                        return ete.c(new dfa(0));
                                    } catch (RuntimeException e7) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return ete.b(e7);
                                    }
                            }
                        }
                    }, (byte) 1));
                    return true;
                }
                break;
            case 3034:
                hn5 a31 = js6.a(parcel.readStrongBinder());
                int readInt41 = parcel.readInt();
                if (a31 != null) {
                    c(a31, readInt41, new s27(this) {
                        public final w27 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(b07 b07Var2, int i5) {
                            byte b = r2;
                            w27 w27Var = this.b;
                            switch (b) {
                                case 0:
                                    w27Var.S(b07Var2, i5, 11, w27.X(new i27((byte) 8)));
                                    return;
                                case 1:
                                    w27Var.Q(b07Var2, i5);
                                    return;
                                case 2:
                                    w27Var.S(b07Var2, i5, 3, w27.X(new i27((byte) 13)));
                                    return;
                                case 3:
                                    w27Var.S(b07Var2, i5, 12, w27.X(new i27((byte) 11)));
                                    return;
                                case 4:
                                    w27Var.S(b07Var2, i5, 1, w27.X(new i27((byte) 7)));
                                    return;
                                case 5:
                                    w27Var.S(b07Var2, i5, 9, w27.X(new i27((byte) 12)));
                                    return;
                                default:
                                    w27Var.S(b07Var2, i5, 7, w27.X(new i27((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3035:
                hn5 a32 = js6.a(parcel.readStrongBinder());
                parcel.readInt();
                if (a32 != null) {
                    long clearCallingIdentity3 = Binder.clearCallingIdentity();
                    try {
                        c17 c17Var4 = (c17) this.a.get();
                        if (c17Var4 != null && !c17Var4.i()) {
                            final IBinder asBinder = a32.asBinder();
                            R(new Runnable(this) {
                                public final w27 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder;
                                    w27 w27Var = this.b;
                                    switch (b) {
                                        case 0:
                                            v07 v07Var = w27Var.b;
                                            v07Var.F0();
                                            b07 O = v07Var.O(iBinder);
                                            if (O != null) {
                                                v07Var.j0(O);
                                                return;
                                            }
                                            return;
                                        default:
                                            v07 v07Var2 = w27Var.b;
                                            b07 O2 = v07Var2.O(iBinder);
                                            if (O2 != null) {
                                                v07Var2.G(O2);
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
                hn5 a33 = js6.a(parcel.readStrongBinder());
                int readInt42 = parcel.readInt();
                if (a33 != null) {
                    b(a33, readInt42, 4, X(new i27((byte) 2)));
                    return true;
                }
                break;
            case 3037:
                hn5 a34 = js6.a(parcel.readStrongBinder());
                int readInt43 = parcel.readInt();
                int readInt44 = parcel.readInt();
                if (a34 != null && readInt44 >= 0) {
                    b(a34, readInt43, 10, new hp6(new e27(this, readInt44, (byte) 0), (byte) 6));
                    return true;
                }
                break;
            case 3038:
                hn5 a35 = js6.a(parcel.readStrongBinder());
                int readInt45 = parcel.readInt();
                long readLong3 = parcel.readLong();
                if (a35 != null) {
                    b(a35, readInt45, 5, X(new q40((byte) 1, readLong3)));
                    return true;
                }
                break;
            case 3039:
                hn5 a36 = js6.a(parcel.readStrongBinder());
                int readInt46 = parcel.readInt();
                int readInt47 = parcel.readInt();
                long readLong4 = parcel.readLong();
                if (a36 != null && readInt47 >= 0) {
                    b(a36, readInt46, 10, new hp6(new kf(this, readInt47, readLong4, (byte) 4), (byte) 6));
                    return true;
                }
                break;
            case 3040:
                hn5 a37 = js6.a(parcel.readStrongBinder());
                int readInt48 = parcel.readInt();
                if (a37 != null) {
                    c(a37, readInt48, new s27(this) {
                        public final w27 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(b07 b07Var2, int i5) {
                            byte b = r2;
                            w27 w27Var = this.b;
                            switch (b) {
                                case 0:
                                    w27Var.S(b07Var2, i5, 11, w27.X(new i27((byte) 8)));
                                    return;
                                case 1:
                                    w27Var.Q(b07Var2, i5);
                                    return;
                                case 2:
                                    w27Var.S(b07Var2, i5, 3, w27.X(new i27((byte) 13)));
                                    return;
                                case 3:
                                    w27Var.S(b07Var2, i5, 12, w27.X(new i27((byte) 11)));
                                    return;
                                case 4:
                                    w27Var.S(b07Var2, i5, 1, w27.X(new i27((byte) 7)));
                                    return;
                                case 5:
                                    w27Var.S(b07Var2, i5, 9, w27.X(new i27((byte) 12)));
                                    return;
                                default:
                                    w27Var.S(b07Var2, i5, 7, w27.X(new i27((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3041:
                hn5 a38 = js6.a(parcel.readStrongBinder());
                int readInt49 = parcel.readInt();
                if (a38 != null) {
                    c(a38, readInt49, new s27(this) {
                        public final w27 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(b07 b07Var2, int i5) {
                            byte b = r2;
                            w27 w27Var = this.b;
                            switch (b) {
                                case 0:
                                    w27Var.S(b07Var2, i5, 11, w27.X(new i27((byte) 8)));
                                    return;
                                case 1:
                                    w27Var.Q(b07Var2, i5);
                                    return;
                                case 2:
                                    w27Var.S(b07Var2, i5, 3, w27.X(new i27((byte) 13)));
                                    return;
                                case 3:
                                    w27Var.S(b07Var2, i5, 12, w27.X(new i27((byte) 11)));
                                    return;
                                case 4:
                                    w27Var.S(b07Var2, i5, 1, w27.X(new i27((byte) 7)));
                                    return;
                                case 5:
                                    w27Var.S(b07Var2, i5, 9, w27.X(new i27((byte) 12)));
                                    return;
                                default:
                                    w27Var.S(b07Var2, i5, 7, w27.X(new i27((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3042:
                hn5 a39 = js6.a(parcel.readStrongBinder());
                int readInt50 = parcel.readInt();
                if (a39 != null) {
                    b(a39, readInt50, 6, X(new ue6((byte) 23)));
                    return true;
                }
                break;
            case 3043:
                hn5 a40 = js6.a(parcel.readStrongBinder());
                int readInt51 = parcel.readInt();
                if (a40 != null) {
                    b(a40, readInt51, 8, X(new ue6((byte) 20)));
                    return true;
                }
                break;
            case 3044:
                hn5 a41 = js6.a(parcel.readStrongBinder());
                int readInt52 = parcel.readInt();
                Surface surface = (Surface) wue.a(parcel, Surface.CREATOR);
                if (a41 != null) {
                    b(a41, readInt52, 27, X(new xp6(this, surface, (byte) 3)));
                    return true;
                }
                break;
            case 3045:
                hn5 a42 = js6.a(parcel.readStrongBinder());
                if (a42 != null) {
                    long clearCallingIdentity4 = Binder.clearCallingIdentity();
                    try {
                        c17 c17Var5 = (c17) this.a.get();
                        if (c17Var5 != null && !c17Var5.i()) {
                            final IBinder asBinder2 = a42.asBinder();
                            R(new Runnable(this) {
                                public final w27 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r3;
                                    IBinder iBinder = asBinder2;
                                    w27 w27Var = this.b;
                                    switch (b) {
                                        case 0:
                                            v07 v07Var = w27Var.b;
                                            v07Var.F0();
                                            b07 O = v07Var.O(iBinder);
                                            if (O != null) {
                                                v07Var.j0(O);
                                                return;
                                            }
                                            return;
                                        default:
                                            v07 v07Var2 = w27Var.b;
                                            b07 O2 = v07Var2.O(iBinder);
                                            if (O2 != null) {
                                                v07Var2.G(O2);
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
                hn5 a43 = js6.a(parcel.readStrongBinder());
                int readInt53 = parcel.readInt();
                if (a43 != null) {
                    c(a43, readInt53, new s27(this) {
                        public final w27 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(b07 b07Var2, int i5) {
                            byte b = r2;
                            w27 w27Var = this.b;
                            switch (b) {
                                case 0:
                                    w27Var.S(b07Var2, i5, 11, w27.X(new i27((byte) 8)));
                                    return;
                                case 1:
                                    w27Var.Q(b07Var2, i5);
                                    return;
                                case 2:
                                    w27Var.S(b07Var2, i5, 3, w27.X(new i27((byte) 13)));
                                    return;
                                case 3:
                                    w27Var.S(b07Var2, i5, 12, w27.X(new i27((byte) 11)));
                                    return;
                                case 4:
                                    w27Var.S(b07Var2, i5, 1, w27.X(new i27((byte) 7)));
                                    return;
                                case 5:
                                    w27Var.S(b07Var2, i5, 9, w27.X(new i27((byte) 12)));
                                    return;
                                default:
                                    w27Var.S(b07Var2, i5, 7, w27.X(new i27((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3047:
                hn5 a44 = js6.a(parcel.readStrongBinder());
                int readInt54 = parcel.readInt();
                if (a44 != null) {
                    c(a44, readInt54, new s27(this) {
                        public final w27 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void a(b07 b07Var2, int i5) {
                            byte b = r2;
                            w27 w27Var = this.b;
                            switch (b) {
                                case 0:
                                    w27Var.S(b07Var2, i5, 11, w27.X(new i27((byte) 8)));
                                    return;
                                case 1:
                                    w27Var.Q(b07Var2, i5);
                                    return;
                                case 2:
                                    w27Var.S(b07Var2, i5, 3, w27.X(new i27((byte) 13)));
                                    return;
                                case 3:
                                    w27Var.S(b07Var2, i5, 12, w27.X(new i27((byte) 11)));
                                    return;
                                case 4:
                                    w27Var.S(b07Var2, i5, 1, w27.X(new i27((byte) 7)));
                                    return;
                                case 5:
                                    w27Var.S(b07Var2, i5, 9, w27.X(new i27((byte) 12)));
                                    return;
                                default:
                                    w27Var.S(b07Var2, i5, 7, w27.X(new i27((byte) 9)));
                                    return;
                            }
                        }
                    });
                    return true;
                }
                break;
            case 3048:
                hn5 a45 = js6.a(parcel.readStrongBinder());
                int readInt55 = parcel.readInt();
                Bundle bundle9 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                if (a45 != null && bundle9 != null) {
                    try {
                        b(a45, readInt55, 29, X(new xp6(this, f7c.b(bundle9), (byte) 2)));
                        break;
                    } catch (RuntimeException e4) {
                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for TrackSelectionParameters", e4);
                        break;
                    }
                }
                break;
            case 3049:
                hn5 a46 = js6.a(parcel.readStrongBinder());
                int readInt56 = parcel.readInt();
                String readString = parcel.readString();
                Bundle bundle10 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                if (a46 != null && readString != null && bundle10 != null) {
                    if (TextUtils.isEmpty(readString)) {
                        ald.f("MediaSessionStub", "setRatingWithMediaId(): Ignoring empty mediaId");
                        break;
                    } else {
                        try {
                            d(a46, readInt56, null, 40010, new l27(new ue6(readString, i79.a(bundle10)), (byte) 1));
                            break;
                        } catch (RuntimeException e5) {
                            ald.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e5);
                            break;
                        }
                    }
                }
                break;
            case 3050:
                hn5 a47 = js6.a(parcel.readStrongBinder());
                int readInt57 = parcel.readInt();
                Bundle bundle11 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                if (a47 != null && bundle11 != null) {
                    try {
                        d(a47, readInt57, null, 40010, new l27(new i27(i79.a(bundle11), (byte) 14), (byte) 1));
                        break;
                    } catch (RuntimeException e6) {
                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for Rating", e6);
                        break;
                    }
                }
                break;
            case 3051:
                hn5 a48 = js6.a(parcel.readStrongBinder());
                int readInt58 = parcel.readInt();
                int readInt59 = parcel.readInt();
                int readInt60 = parcel.readInt();
                if (a48 != null && readInt59 >= 0) {
                    b(a48, readInt58, 33, X(new xl0(readInt59, readInt60, (byte) 4)));
                    return true;
                }
                break;
            case 3052:
                hn5 a49 = js6.a(parcel.readStrongBinder());
                int readInt61 = parcel.readInt();
                int readInt62 = parcel.readInt();
                if (a49 != null) {
                    b(a49, readInt61, 34, X(new xd(readInt62, (byte) 7)));
                    return true;
                }
                break;
            case 3053:
                hn5 a50 = js6.a(parcel.readStrongBinder());
                int readInt63 = parcel.readInt();
                int readInt64 = parcel.readInt();
                if (a50 != null) {
                    b(a50, readInt63, 34, X(new xd(readInt64, (byte) 6)));
                    return true;
                }
                break;
            case 3054:
                hn5 a51 = js6.a(parcel.readStrongBinder());
                int readInt65 = parcel.readInt();
                final boolean z5 = parcel.readInt() != 0;
                final int readInt66 = parcel.readInt();
                if (a51 != null) {
                    b(a51, readInt65, 34, X(new ru2() {
                        @Override
                        public final void accept(Object obj) {
                            ((cl8) obj).G(readInt66, z5);
                        }
                    }));
                    return true;
                }
                break;
            case 3055:
                hn5 a52 = js6.a(parcel.readStrongBinder());
                int readInt67 = parcel.readInt();
                int readInt68 = parcel.readInt();
                final Bundle bundle12 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                if (a52 != null && bundle12 != null && readInt68 >= 0) {
                    b(a52, readInt67, 20, new l27(new xp6(new t27() {
                        @Override
                        public final Object n(c17 c17Var42, b07 b07Var2, int i5) {
                            byte b = r2;
                            Bundle bundle72 = bundle12;
                            switch (b) {
                                case 0:
                                    try {
                                        return c17Var42.k(b07Var2, pr5.u(jw6.a(b07Var2.c, bundle72)));
                                    } catch (RuntimeException e42) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return ete.b(e42);
                                    }
                                case 1:
                                    try {
                                        return c17Var42.k(b07Var2, pr5.u(jw6.a(b07Var2.c, bundle72)));
                                    } catch (RuntimeException e52) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return ete.b(e52);
                                    }
                                case 2:
                                    try {
                                        return c17Var42.k(b07Var2, pr5.u(jw6.a(b07Var2.c, bundle72)));
                                    } catch (RuntimeException e62) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return ete.b(e62);
                                    }
                                default:
                                    try {
                                        rw6 b2 = rw6.b(b07Var2.c, bundle72);
                                        c17Var42.t();
                                        c17Var42.t.j0(b2);
                                        return ete.c(new dfa(0));
                                    } catch (RuntimeException e7) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaMetadata", e7);
                                        return ete.b(e7);
                                    }
                            }
                        }
                    }, new e27(this, readInt68, (byte) 2), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3056:
                hn5 a53 = js6.a(parcel.readStrongBinder());
                int readInt69 = parcel.readInt();
                int readInt70 = parcel.readInt();
                int readInt71 = parcel.readInt();
                final IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (a53 != null && readStrongBinder4 != null && readInt70 >= 0 && readInt71 >= readInt70) {
                    b(a53, readInt69, 20, new l27(new xp6(new t27() {
                        @Override
                        public final Object n(c17 c17Var42, b07 b07Var2, int i5) {
                            byte b = r2;
                            int i6 = 0;
                            IBinder iBinder = readStrongBinder4;
                            switch (b) {
                                case 0:
                                    try {
                                        pr5 a292 = r31.a(iBinder);
                                        mr5 p = pr5.p();
                                        while (i6 < a292.size()) {
                                            Bundle bundle82 = (Bundle) a292.get(i6);
                                            bundle82.getClass();
                                            p.c(jw6.a(b07Var2.c, bundle82));
                                            i6++;
                                        }
                                        return c17Var42.k(b07Var2, p.f());
                                    } catch (RuntimeException e42) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e42);
                                        return ete.b(e42);
                                    }
                                case 1:
                                    try {
                                        pr5 a302 = r31.a(iBinder);
                                        mr5 p2 = pr5.p();
                                        while (i6 < a302.size()) {
                                            Bundle bundle92 = (Bundle) a302.get(i6);
                                            bundle92.getClass();
                                            p2.c(jw6.a(b07Var2.c, bundle92));
                                            i6++;
                                        }
                                        return c17Var42.k(b07Var2, p2.f());
                                    } catch (RuntimeException e52) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e52);
                                        return ete.b(e52);
                                    }
                                default:
                                    try {
                                        pr5 a312 = r31.a(iBinder);
                                        mr5 p3 = pr5.p();
                                        while (i6 < a312.size()) {
                                            Bundle bundle102 = (Bundle) a312.get(i6);
                                            bundle102.getClass();
                                            p3.c(jw6.a(b07Var2.c, bundle102));
                                            i6++;
                                        }
                                        return c17Var42.k(b07Var2, p3.f());
                                    } catch (RuntimeException e62) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for MediaItem", e62);
                                        return ete.b(e62);
                                    }
                            }
                        }
                    }, new b27(this, readInt70, readInt71), (byte) 5), (byte) 1));
                    return true;
                }
                break;
            case 3057:
                hn5 a54 = js6.a(parcel.readStrongBinder());
                int readInt72 = parcel.readInt();
                Bundle bundle13 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                boolean z6 = parcel.readInt() != 0;
                if (a54 != null && bundle13 != null) {
                    try {
                        b(a54, readInt72, 35, X(new f51((byte) 10, a00.a(bundle13), z6)));
                        break;
                    } catch (RuntimeException e7) {
                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for AudioAttributes", e7);
                        break;
                    }
                }
                break;
            case 3058:
                hn5 a55 = js6.a(parcel.readStrongBinder());
                int readInt73 = parcel.readInt();
                if (a55 != null) {
                    b(a55, readInt73, 24, X(new ue6((byte) 19)));
                    return true;
                }
                break;
            case 3059:
                hn5 a56 = js6.a(parcel.readStrongBinder());
                int readInt74 = parcel.readInt();
                if (a56 != null) {
                    b(a56, readInt74, 24, X(new i27((byte) 0)));
                    return true;
                }
                break;
            case 3060:
                hn5 a57 = js6.a(parcel.readStrongBinder());
                int readInt75 = parcel.readInt();
                Parcelable.Creator creator2 = Bundle.CREATOR;
                Bundle bundle14 = (Bundle) wue.a(parcel, creator2);
                Bundle bundle15 = (Bundle) wue.a(parcel, creator2);
                if (parcel.readInt() != 0) {
                    hn5Var = a57;
                    bundle = bundle14;
                    z = true;
                } else {
                    hn5Var = a57;
                    bundle = bundle14;
                    z = false;
                }
                P(hn5Var, readInt75, bundle, bundle15, z);
                return true;
            case 3061:
                hn5 a58 = js6.a(parcel.readStrongBinder());
                int readInt76 = parcel.readInt();
                Surface surface2 = (Surface) wue.a(parcel, Surface.CREATOR);
                int readInt77 = parcel.readInt();
                int readInt78 = parcel.readInt();
                if (a58 != null) {
                    b(a58, readInt76, 27, X(new qz0(this, surface2, readInt77, readInt78)));
                    return true;
                }
                break;
            case 3062:
                hn5 a59 = js6.a(parcel.readStrongBinder());
                int readInt79 = parcel.readInt();
                int readInt80 = parcel.readInt();
                int readInt81 = parcel.readInt();
                if (a59 != null) {
                    b(a59, readInt79, 27, X(new b27(this, readInt80, readInt81)));
                    return true;
                }
                break;
            default:
                lw6 lw6Var = null;
                switch (i) {
                    case 4001:
                        hn5 a60 = js6.a(parcel.readStrongBinder());
                        int readInt82 = parcel.readInt();
                        Bundle bundle16 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                        if (a60 != null) {
                            if (bundle16 != null) {
                                try {
                                    lw6Var = lw6.a(bundle16);
                                } catch (RuntimeException e8) {
                                    ald.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e8);
                                    break;
                                }
                            }
                            d(a60, readInt82, null, 50000, new l27(new i27(lw6Var, (byte) 1), (byte) 0));
                            break;
                        }
                        break;
                    case 4002:
                        hn5 a61 = js6.a(parcel.readStrongBinder());
                        int readInt83 = parcel.readInt();
                        String readString2 = parcel.readString();
                        if (a61 != null) {
                            if (TextUtils.isEmpty(readString2)) {
                                ald.f("MediaSessionStub", "getItem(): Ignoring empty mediaId");
                                return true;
                            }
                            d(a61, readInt83, null, 50004, new l27(new ue6(readString2, (byte) 24), (byte) 0));
                            return true;
                        }
                        break;
                    case 4003:
                        hn5 a62 = js6.a(parcel.readStrongBinder());
                        int readInt84 = parcel.readInt();
                        String readString3 = parcel.readString();
                        int readInt85 = parcel.readInt();
                        int readInt86 = parcel.readInt();
                        Bundle bundle17 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                        if (a62 != null) {
                            if (TextUtils.isEmpty(readString3)) {
                                ald.f("MediaSessionStub", "getChildren(): Ignoring empty parentId");
                                break;
                            } else if (readInt85 < 0) {
                                ald.f("MediaSessionStub", "getChildren(): Ignoring negative page");
                                break;
                            } else if (readInt86 < 1) {
                                ald.f("MediaSessionStub", "getChildren(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle17 != null) {
                                    try {
                                        lw6Var = lw6.a(bundle17);
                                    } catch (RuntimeException e9) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e9);
                                        break;
                                    }
                                }
                                d(a62, readInt84, null, 50003, new l27(new ue6(readString3, readInt85, readInt86, lw6Var, (byte) 18), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4004:
                        hn5 a63 = js6.a(parcel.readStrongBinder());
                        int readInt87 = parcel.readInt();
                        String readString4 = parcel.readString();
                        Bundle bundle18 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                        if (a63 != null) {
                            if (TextUtils.isEmpty(readString4)) {
                                ald.f("MediaSessionStub", "search(): Ignoring empty query");
                                break;
                            } else {
                                if (bundle18 != null) {
                                    try {
                                        lw6Var = lw6.a(bundle18);
                                    } catch (RuntimeException e10) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e10);
                                        break;
                                    }
                                }
                                d(a63, readInt87, null, 50005, new l27(new i27(readString4, lw6Var, (byte) 6), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4005:
                        hn5 a64 = js6.a(parcel.readStrongBinder());
                        int readInt88 = parcel.readInt();
                        String readString5 = parcel.readString();
                        int readInt89 = parcel.readInt();
                        int readInt90 = parcel.readInt();
                        Bundle bundle19 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                        if (a64 != null) {
                            if (TextUtils.isEmpty(readString5)) {
                                ald.f("MediaSessionStub", "getSearchResult(): Ignoring empty query");
                                break;
                            } else if (readInt89 < 0) {
                                ald.f("MediaSessionStub", "getSearchResult(): Ignoring negative page");
                                break;
                            } else if (readInt90 < 1) {
                                ald.f("MediaSessionStub", "getSearchResult(): Ignoring pageSize less than 1");
                                break;
                            } else {
                                if (bundle19 != null) {
                                    try {
                                        lw6Var = lw6.a(bundle19);
                                    } catch (RuntimeException e11) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e11);
                                        break;
                                    }
                                }
                                d(a64, readInt88, null, 50006, new l27(new ue6(readString5, readInt89, readInt90, lw6Var, (byte) 29), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4006:
                        hn5 a65 = js6.a(parcel.readStrongBinder());
                        int readInt91 = parcel.readInt();
                        String readString6 = parcel.readString();
                        Bundle bundle20 = (Bundle) wue.a(parcel, Bundle.CREATOR);
                        if (a65 != null) {
                            if (TextUtils.isEmpty(readString6)) {
                                ald.f("MediaSessionStub", "subscribe(): Ignoring empty parentId");
                                break;
                            } else {
                                if (bundle20 != null) {
                                    try {
                                        lw6Var = lw6.a(bundle20);
                                    } catch (RuntimeException e12) {
                                        ald.g("MediaSessionStub", "Ignoring malformed Bundle for LibraryParams", e12);
                                        break;
                                    }
                                }
                                d(a65, readInt91, null, 50001, new l27(new i27(readString6, lw6Var, (byte) 4), (byte) 0));
                                break;
                            }
                        }
                        break;
                    case 4007:
                        hn5 a66 = js6.a(parcel.readStrongBinder());
                        int readInt92 = parcel.readInt();
                        String readString7 = parcel.readString();
                        if (a66 != null) {
                            if (TextUtils.isEmpty(readString7)) {
                                ald.f("MediaSessionStub", "unsubscribe(): Ignoring empty parentId");
                                return true;
                            }
                            d(a66, readInt92, null, 50002, new l27(new ue6(readString7, (byte) 17), (byte) 0));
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
