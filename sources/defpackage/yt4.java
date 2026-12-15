package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.support.v4.media.session.c;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class yt4 implements oj9, a69, o2c, e55, yj0, r99, z59, il0 {
    public final byte a;
    public Object b;
    public Object c;

    public yt4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 2;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static yt4 D(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        byte[] byteArray;
        yt4 yt4Var = new yt4((byte) 9, false);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return yt4Var;
                }
                SerializedData serializedData = new SerializedData();
                serializedData.writeBytes(bArr2, 0, 16);
                serializedData.writeBytes(bArr, i2, 36);
                byte[] byteArray2 = serializedData.toByteArray();
                Pattern pattern = Utilities.a;
                byte[] o = Utilities.o(byteArray2.length, byteArray2);
                serializedData.cleanup();
                SerializedData serializedData2 = new SerializedData();
                serializedData2.writeBytes(bArr, i2 + 40, 36);
                serializedData2.writeBytes(bArr2, 0, 16);
                byte[] o2 = Utilities.o(byteArray.length, serializedData2.toByteArray());
                serializedData2.cleanup();
                SerializedData serializedData3 = new SerializedData();
                serializedData3.writeBytes(o, 0, 8);
                serializedData3.writeBytes(o2, 8, 16);
                serializedData3.writeBytes(o, 24, 8);
                yt4Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(o2, 0, 8);
                serializedData4.writeBytes(o, 8, 16);
                serializedData4.writeBytes(o2, 24, 8);
                yt4Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return yt4Var;
            }
            SerializedData serializedData5 = new SerializedData();
            serializedData5.writeBytes(bArr2);
            serializedData5.writeBytes(bArr, i2, 32);
            byte[] n = Utilities.n(serializedData5.toByteArray());
            serializedData5.cleanup();
            SerializedData serializedData6 = new SerializedData();
            serializedData6.writeBytes(bArr, i2 + 32, 16);
            serializedData6.writeBytes(bArr2);
            serializedData6.writeBytes(bArr, i2 + 48, 16);
            byte[] n2 = Utilities.n(serializedData6.toByteArray());
            serializedData6.cleanup();
            SerializedData serializedData7 = new SerializedData();
            serializedData7.writeBytes(bArr, i2 + 64, 32);
            serializedData7.writeBytes(bArr2);
            byte[] n3 = Utilities.n(serializedData7.toByteArray());
            serializedData7.cleanup();
            SerializedData serializedData8 = new SerializedData();
            serializedData8.writeBytes(bArr2);
            serializedData8.writeBytes(bArr, i2 + 96, 32);
            byte[] n4 = Utilities.n(serializedData8.toByteArray());
            serializedData8.cleanup();
            SerializedData serializedData9 = new SerializedData();
            serializedData9.writeBytes(n, 0, 8);
            serializedData9.writeBytes(n2, 8, 12);
            serializedData9.writeBytes(n3, 4, 12);
            yt4Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            yt4Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return yt4Var;
        }
        yt4Var.c = null;
        yt4Var.b = null;
        return yt4Var;
    }

    public final void A(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.A(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            pfc.e();
        }
    }

    @Override
    public final void B(boolean z, float f) {
        hl8 hl8Var = (hl8) this.b;
        fm8 fm8Var = (fm8) this.c;
        vpc vpcVar = fm8Var.d;
        if (vpcVar != null) {
            long U = vpcVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            fm8Var.e = j;
            fm8Var.d.p0(j, !z);
            if (!z) {
                bm.r(hl8Var);
                bm.g3(hl8Var, 120L);
            }
        }
    }

    public final void C(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.C(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            pfc.e();
        }
    }

    @Override
    public final boolean E() {
        boolean z;
        zk8 zk8Var = (zk8) this.c;
        if (zk8Var.t0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            zk8Var.n0(null, true);
        }
        return z;
    }

    @Override
    public final oe6 H(tz6 tz6Var) {
        oe6 H = ((qd) this.b).H(tz6Var);
        if (H == null) {
            return null;
        }
        return e4.o(H, new cv4(this, (byte) 2));
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        w19 w19Var = (w19) this.c;
        if (w19Var.l != null) {
            f5 = w19Var.o;
        } else {
            f5 = 0.0f;
        }
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        if (i < 0) {
            ((u19) this.b).J(f, f2, f3, f4, canvas);
        }
        if (f5 > 0.0f) {
            if (i < 0) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            w19Var.l.J(f, f2, f3, f4, canvas);
            if (i < 0) {
                canvas.restore();
            }
        }
    }

    public final synchronized Map K() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final iv6 M() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            return new c(transportControls);
        }
        if (i >= 24) {
            return new c(transportControls);
        }
        return new c(transportControls);
    }

    @Override
    public final oe6 N(byte[] bArr) {
        return e4.o(((qd) this.b).N(bArr), new cv4(this, (byte) 2));
    }

    public final boolean O(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            rh9 rh9Var = (rh9) ((HashMap) this.c).get(l);
            if (rh9Var != null && !rh9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void S(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        s98 s98Var = ((d98) this.c).a;
        if (equals) {
            s98Var.S1(true, str2, (j38) this.b, this, s98Var.C1);
        } else {
            s98Var.R1(true, false);
        }
    }

    public final void T(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        af8 af8Var = (af8) this.c;
        qmb qmbVar = af8Var.e;
        qmb.B1 = f;
        pmb pmbVar = qmbVar.A0;
        if (pmbVar != null) {
            pmbVar.setSpeed(f);
        }
        ff8 ff8Var = af8Var.x;
        int i = ff8.F3;
        ff8Var.a1(z);
        if (z2 && actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
        }
    }

    public final void V(int i) {
        a11[] a11VarArr = (a11[]) this.b;
        a11 a11Var = a11VarArr[i];
        Integer num = (Integer) a11Var.e;
        if (num != null) {
            int i2 = i << 1;
            g(a11VarArr[i2], num.intValue());
            g(a11VarArr[i2 + 1], ((Integer) a11Var.e).intValue());
            a11Var.e = null;
        }
    }

    public final long W(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length < 30) {
            if (i < 0) {
                i = 0;
            }
            if (i2 > jArr.length - 1) {
                i2 = jArr.length - 1;
            }
            long j = Long.MIN_VALUE;
            while (i <= i2) {
                long j2 = jArr[i];
                if (j2 > j) {
                    j = j2;
                }
                i++;
            }
            return j;
        }
        return c0(1, i, i2);
    }

    @Override
    public final void Y() {
        zk8 zk8Var = (zk8) this.c;
        zk8Var.g0.a.i();
        zk8Var.M0.setViewHidden(false);
    }

    @Override
    public final void a(q99 q99Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            q99Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            q99Var.close();
        }
    }

    @Override
    public final xj0 b(yd3 yd3Var, long j) {
        long j2 = yd3Var.d;
        int min = (int) Math.min(20000L, yd3Var.c - j2);
        t68 t68Var = (t68) this.c;
        t68Var.K(min);
        yd3Var.f(t68Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (t68Var.a() >= 4) {
            if (bo4.b(t68Var.b, t68Var.a) != 442) {
                t68Var.O(1);
            } else {
                t68Var.O(4);
                long c = v69.c(t68Var);
                if (c != -9223372036854775807L) {
                    long b = ((e3c) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new xj0(b, -1, j2);
                        }
                        return new xj0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = t68Var.b;
                    if (i3 > 0) {
                        return new xj0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = t68Var.c;
                if (t68Var.a() < 10) {
                    t68Var.N(i5);
                } else {
                    t68Var.O(9);
                    int A = t68Var.A() & 7;
                    if (t68Var.a() < A) {
                        t68Var.N(i5);
                    } else {
                        t68Var.O(A);
                        if (t68Var.a() < 4) {
                            t68Var.N(i5);
                        } else {
                            if (bo4.b(t68Var.b, t68Var.a) == 443) {
                                t68Var.O(4);
                                int H = t68Var.H();
                                if (t68Var.a() < H) {
                                    t68Var.N(i5);
                                } else {
                                    t68Var.O(H);
                                }
                            }
                            while (true) {
                                if (t68Var.a() < 4) {
                                    break;
                                }
                                int b2 = bo4.b(t68Var.b, t68Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                t68Var.O(4);
                                if (t68Var.a() < 2) {
                                    t68Var.N(i5);
                                    break;
                                }
                                t68Var.N(Math.min(t68Var.c, t68Var.b + t68Var.H()));
                            }
                        }
                    }
                }
                i = t68Var.b;
            }
        }
        if (j3 != -9223372036854775807L) {
            return new xj0(j3, -2, j2 + i);
        }
        return xj0.d;
    }

    public final long c0(int i, int i2, int i3) {
        a11 a11Var = ((a11[]) this.b)[i];
        Integer num = (Integer) a11Var.e;
        if (num != null) {
            int i4 = a11Var.c;
            int i5 = a11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = a11Var.c;
        int i7 = a11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return a11Var.a;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            V(i);
            int i8 = i << 1;
            return Math.max(c0(i8, i2, i3), c0(i8 + 1, i2, i3));
        }
        return 0L;
    }

    @Override
    public final void d() {
        byte[] bArr = pmc.b;
        ((t68) this.c).L(bArr.length, bArr);
    }

    public final long d0(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length < 30) {
            if (i < 0) {
                i = 0;
            }
            if (i2 > jArr.length - 1) {
                i2 = jArr.length - 1;
            }
            long j = Long.MAX_VALUE;
            while (i <= i2) {
                long j2 = jArr[i];
                if (j2 < j) {
                    j = j2;
                }
                i++;
            }
            return j;
        }
        return g0(1, i, i2);
    }

    public final void e(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(e37.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    public final void f(int i, int i2, int i3) {
        a11[] a11VarArr = (a11[]) this.b;
        ?? obj = new Object();
        obj.e = null;
        a11VarArr[i] = obj;
        obj.c = i2;
        obj.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            obj.a = j;
            obj.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        f(i4, i2, i5);
        int i6 = i4 + 1;
        f(i6, i2 + i5, i3 - i5);
        a11 a11Var = a11VarArr[i];
        a11 a11Var2 = a11VarArr[i4];
        a11Var2.getClass();
        a11 a11Var3 = a11VarArr[i6];
        a11Var3.getClass();
        a11Var.getClass();
        a11Var.a = Math.max(a11Var2.a, a11Var3.a);
        a11VarArr[i].b = Math.min(a11VarArr[i4].b, a11VarArr[i6].b);
    }

    public final void g(a11 a11Var, int i) {
        a11Var.e = Integer.valueOf(i);
        int i2 = a11Var.c;
        long j = i;
        a11Var.a = j;
        a11Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    public final long g0(int i, int i2, int i3) {
        a11 a11Var = ((a11[]) this.b)[i];
        Integer num = (Integer) a11Var.e;
        if (num != null) {
            int i4 = a11Var.c;
            int i5 = a11Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return num.intValue();
            }
        }
        int i6 = a11Var.c;
        int i7 = a11Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return a11Var.b;
        }
        if ((i2 <= i6 && i3 >= i6) || (i2 >= i6 && i2 <= i7)) {
            V(i);
            int i8 = i << 1;
            return Math.min(g0(i8, i2, i3), g0(i8 + 1, i2, i3));
        }
        return 2147483647L;
    }

    @Override
    public final Object mo22get() {
        switch (this.a) {
            case 10:
                return new mm7((Context) ((pd3) this.b).b, (w37) ((u43) this.c).mo22get());
            case 24:
                return new cj9((rs) ((z59) this.b).mo22get(), (d03) ((yw5) this.c).a);
            case 26:
                ?? obj = new Object();
                aif aifVar = new aif((byte) 28);
                f3a f3aVar = (f3a) ((s89) this.b).mo22get();
                return new b1a(obj, aifVar, bb0.f, f3aVar, (a69) this.c);
            default:
                return new ika((hla) ((z59) this.b).mo22get(), (hla) ((z59) this.c).mo22get());
        }
    }

    public final void h(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.h(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            pfc.e();
        }
    }

    @Override
    public final void h0() {
        zk8 zk8Var = (zk8) this.c;
        if (zk8Var.t0 != null) {
            zk8Var.n0(null, true);
        }
        zk8Var.M0.setViewHidden(true);
    }

    public final void i(et4 et4Var, boolean z) {
        iu4 iu4Var = (iu4) this.b;
        Context context = iu4Var.w.b;
        et4 et4Var2 = iu4Var.y;
        if (et4Var2 != null) {
            et4Var2.p().o.i(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            pfc.e();
        }
    }

    public final void i0(d17 d17Var) {
        if (d17Var != null) {
            if (!((Set) this.c).add(d17Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            d17Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(d17Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    dv6 dv6Var = new dv6(d17Var);
                    aVar.d.put(d17Var, dv6Var);
                    d17Var.c = dv6Var;
                    try {
                        aVar.e.a().F(dv6Var);
                        d17Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    d17Var.c = null;
                    aVar.c.add(d17Var);
                }
            }
            return;
        }
        hi6.j("callback must not be null");
    }

    public final void j0(int i) {
        try {
            ule uleVar = (ule) this.b;
            Parcel R = uleVar.R();
            R.writeInt(i);
            uleVar.V(R, 16);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    public final void k(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.k(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            pfc.e();
        }
    }

    public final void l(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.l(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            pfc.e();
        }
    }

    public final void l0(d17 d17Var) {
        if (d17Var != null) {
            if (!((Set) this.c).remove(d17Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(d17Var);
                return;
            } finally {
                d17Var.f(null);
            }
        }
        hi6.j("callback must not be null");
    }

    public final void m(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.m(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            pfc.e();
        }
    }

    public final void o(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.o(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            pfc.e();
        }
    }

    public final void q(et4 et4Var, boolean z) {
        iu4 iu4Var = (iu4) this.b;
        Context context = iu4Var.w.b;
        et4 et4Var2 = iu4Var.y;
        if (et4Var2 != null) {
            et4Var2.p().o.q(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            pfc.e();
        }
    }

    public final void r(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.r(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            pfc.e();
        }
    }

    @Override
    public final void s() {
        ((pi8) this.b).run();
    }

    public final String toString() {
        switch (this.a) {
            case 13:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.c.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final void u() {
        wb wbVar = ((zk8) this.c).y0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    public final void v(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.v(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            pfc.e();
        }
    }

    @Override
    public final void w() {
        zk8 zk8Var = (zk8) this.c;
        if (zk8Var.L0) {
            zk8Var.L0 = false;
            return;
        }
        zk8Var.U0.b(1);
        zk8Var.s((e21) e21.a.get(0));
    }

    public final void x(et4 et4Var, Bundle bundle, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.x(et4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            pfc.e();
        }
    }

    public final void z(et4 et4Var, boolean z) {
        et4 et4Var2 = ((iu4) this.b).y;
        if (et4Var2 != null) {
            et4Var2.p().o.z(et4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            pfc.e();
        }
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void F(float f) {
    }

    @Override
    public final void G(boolean z) {
    }

    @Override
    public final void L(float f) {
    }

    @Override
    public final void P(long j) {
    }

    @Override
    public final void Q(boolean z) {
    }

    @Override
    public final void U(float f) {
    }

    @Override
    public final void X(float f) {
    }

    @Override
    public final void a0(float f) {
    }

    @Override
    public final void c(int i) {
    }

    @Override
    public final void e0(float f) {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void k0(long j) {
    }

    @Override
    public final void n(float f) {
    }

    @Override
    public final void I(float f, int i) {
    }

    @Override
    public final void R(float f, int i) {
    }

    @Override
    public final void Z(float f, int i) {
    }

    @Override
    public final void f0(int i, long j) {
    }

    @Override
    public final void p(long j, boolean z) {
    }

    public yt4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public yt4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public yt4(Object obj) {
        this.a = (byte) 13;
        this.c = obj;
        this.b = new ArrayList();
    }

    public yt4(ule uleVar) {
        this.a = (byte) 1;
        l7f.h(uleVar);
        this.b = uleVar;
    }

    public yt4(long[] jArr) {
        this.a = (byte) 27;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new a11[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            f(1, 0, jArr.length);
        }
    }

    public yt4(iu4 iu4Var) {
        this.a = (byte) 0;
        this.b = iu4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public yt4(ExecutorService executorService) {
        this.a = (byte) 25;
        this.c = new mva(0);
        this.b = executorService;
    }

    public yt4(e3c e3cVar) {
        this.a = (byte) 20;
        this.b = e3cVar;
        this.c = new t68();
    }

    public yt4(i48 i48Var) {
        this.a = (byte) 14;
        this.b = i48Var;
    }

    public yt4(fm8 fm8Var) {
        this.a = (byte) 17;
        this.c = fm8Var;
        this.b = new hl8(this, (byte) 5);
    }

    public yt4(byte b) {
        this.a = b;
        switch (b) {
            case 23:
                this.c = new HashMap();
                return;
            default:
                this.b = new HashMap();
                return;
        }
    }

    public yt4(byte b, boolean z) {
        this.a = b;
    }

    public yt4(int i, int i2) {
        this.a = (byte) 2;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public yt4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 7;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        hi6.j("sessionToken must not be null");
        throw null;
    }

    public yt4(int i, int i2, int i3) {
        this.a = (byte) 2;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public yt4(ji9 ji9Var, int[] iArr) {
        this.a = (byte) 12;
        this.b = zu5.q(ji9Var);
        this.c = iArr;
    }
}
