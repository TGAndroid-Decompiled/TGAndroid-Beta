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
public final class xt4 implements nj9, z59, m2c, d55, yj0, q99, y59, il0 {
    public final byte a;
    public Object b;
    public Object c;

    public xt4(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 2;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public static xt4 D(int i, boolean z, byte[] bArr, byte[] bArr2) {
        int i2;
        byte[] byteArray;
        xt4 xt4Var = new xt4((byte) 9, false);
        if (bArr != null && bArr.length != 0) {
            if (z) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return xt4Var;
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
                xt4Var.b = serializedData3.toByteArray();
                serializedData3.cleanup();
                SerializedData serializedData4 = new SerializedData();
                serializedData4.writeBytes(o2, 0, 8);
                serializedData4.writeBytes(o, 8, 16);
                serializedData4.writeBytes(o2, 24, 8);
                xt4Var.c = serializedData4.toByteArray();
                serializedData4.cleanup();
                return xt4Var;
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
            xt4Var.b = serializedData9.toByteArray();
            serializedData9.cleanup();
            SerializedData serializedData10 = new SerializedData();
            serializedData10.writeBytes(n, 8, 12);
            serializedData10.writeBytes(n2, 0, 8);
            serializedData10.writeBytes(n3, 16, 4);
            serializedData10.writeBytes(n4, 0, 8);
            xt4Var.c = serializedData10.toByteArray();
            serializedData10.cleanup();
            return xt4Var;
        }
        xt4Var.c = null;
        xt4Var.b = null;
        return xt4Var;
    }

    public final void A(dt4 dt4Var, boolean z) {
        dt4 dt4Var2 = ((hu4) this.b).y;
        if (dt4Var2 != null) {
            dt4Var2.p().o.A(dt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nfc.e();
        }
    }

    @Override
    public final void B(boolean z, float f) {
        gl8 gl8Var = (gl8) this.b;
        em8 em8Var = (em8) this.c;
        tpc tpcVar = em8Var.d;
        if (tpcVar != null) {
            long U = tpcVar.U();
            float max = 2.8f / ((float) Math.max(60L, U));
            long j = (((f / (1.0f - max)) * max) + f) * ((float) U);
            em8Var.e = j;
            em8Var.d.p0(j, !z);
            if (!z) {
                bm.r(gl8Var);
                bm.g3(gl8Var, 120L);
            }
        }
    }

    public final void C(dt4 dt4Var, boolean z) {
        dt4 dt4Var2 = ((hu4) this.b).y;
        if (dt4Var2 != null) {
            dt4Var2.p().o.C(dt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nfc.e();
        }
    }

    @Override
    public final boolean E() {
        boolean z;
        yk8 yk8Var = (yk8) this.c;
        if (yk8Var.t0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            yk8Var.n0(null, true);
        }
        return z;
    }

    @Override
    public final ne6 H(sz6 sz6Var) {
        ne6 H = ((qd) this.b).H(sz6Var);
        if (H == null) {
            return null;
        }
        return e4.o(H, new bv4(this, (byte) 2));
    }

    @Override
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        float f5;
        v19 v19Var = (v19) this.c;
        if (v19Var.l != null) {
            f5 = v19Var.o;
        } else {
            f5 = 0.0f;
        }
        int i = (f5 > 1.0f ? 1 : (f5 == 1.0f ? 0 : -1));
        if (i < 0) {
            ((t19) this.b).J(f, f2, f3, f4, canvas);
        }
        if (f5 > 0.0f) {
            if (i < 0) {
                canvas.saveLayerAlpha(f, f2, f3, f4, (int) (f5 * 255.0f));
            }
            v19Var.l.J(f, f2, f3, f4, canvas);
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

    public final hv6 M() {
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
    public final ne6 N(byte[] bArr) {
        return e4.o(((qd) this.b).N(bArr), new bv4(this, (byte) 2));
    }

    public final boolean O(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            qh9 qh9Var = (qh9) ((HashMap) this.c).get(l);
            if (qh9Var != null && !qh9Var.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void S(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        r98 r98Var = ((c98) this.c).a;
        if (equals) {
            r98Var.S1(true, str2, (i38) this.b, this, r98Var.C1);
        } else {
            r98Var.R1(true, false);
        }
    }

    public final void T(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        ze8 ze8Var = (ze8) this.c;
        nmb nmbVar = ze8Var.e;
        nmb.B1 = f;
        mmb mmbVar = nmbVar.A0;
        if (mmbVar != null) {
            mmbVar.setSpeed(f);
        }
        ef8 ef8Var = ze8Var.x;
        int i = ef8.F3;
        ef8Var.a1(z);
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
        yk8 yk8Var = (yk8) this.c;
        yk8Var.g0.a.i();
        yk8Var.M0.setViewHidden(false);
    }

    @Override
    public final void a(p99 p99Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            p99Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            p99Var.close();
        }
    }

    @Override
    public final xj0 b(yd3 yd3Var, long j) {
        long j2 = yd3Var.d;
        int min = (int) Math.min(20000L, yd3Var.c - j2);
        s68 s68Var = (s68) this.c;
        s68Var.K(min);
        yd3Var.f(s68Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (s68Var.a() >= 4) {
            if (ao4.b(s68Var.b, s68Var.a) != 442) {
                s68Var.O(1);
            } else {
                s68Var.O(4);
                long c = u69.c(s68Var);
                if (c != -9223372036854775807L) {
                    long b = ((c3c) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new xj0(b, -1, j2);
                        }
                        return new xj0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = s68Var.b;
                    if (i3 > 0) {
                        return new xj0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = s68Var.c;
                if (s68Var.a() < 10) {
                    s68Var.N(i5);
                } else {
                    s68Var.O(9);
                    int A = s68Var.A() & 7;
                    if (s68Var.a() < A) {
                        s68Var.N(i5);
                    } else {
                        s68Var.O(A);
                        if (s68Var.a() < 4) {
                            s68Var.N(i5);
                        } else {
                            if (ao4.b(s68Var.b, s68Var.a) == 443) {
                                s68Var.O(4);
                                int H = s68Var.H();
                                if (s68Var.a() < H) {
                                    s68Var.N(i5);
                                } else {
                                    s68Var.O(H);
                                }
                            }
                            while (true) {
                                if (s68Var.a() < 4) {
                                    break;
                                }
                                int b2 = ao4.b(s68Var.b, s68Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                s68Var.O(4);
                                if (s68Var.a() < 2) {
                                    s68Var.N(i5);
                                    break;
                                }
                                s68Var.N(Math.min(s68Var.c, s68Var.b + s68Var.H()));
                            }
                        }
                    }
                }
                i = s68Var.b;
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
        byte[] bArr = nmc.b;
        ((s68) this.c).L(bArr.length, bArr);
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
        ((ArrayList) this.b).add(d37.o(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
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
                return new lm7((Context) ((pd3) this.b).b, (v37) ((u43) this.c).mo22get());
            case 24:
                return new bj9((rs) ((y59) this.b).mo22get(), (d03) ((xw5) this.c).a);
            case 26:
                ?? obj = new Object();
                yhf yhfVar = new yhf((byte) 28);
                e3a e3aVar = (e3a) ((r89) this.b).mo22get();
                return new a1a(obj, yhfVar, bb0.f, e3aVar, (z59) this.c);
            default:
                return new hka((gla) ((y59) this.b).mo22get(), (gla) ((y59) this.c).mo22get());
        }
    }

    public final void h(dt4 dt4Var, boolean z) {
        dt4 dt4Var2 = ((hu4) this.b).y;
        if (dt4Var2 != null) {
            dt4Var2.p().o.h(dt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nfc.e();
        }
    }

    @Override
    public final void h0() {
        yk8 yk8Var = (yk8) this.c;
        if (yk8Var.t0 != null) {
            yk8Var.n0(null, true);
        }
        yk8Var.M0.setViewHidden(true);
    }

    public final void i(dt4 dt4Var, boolean z) {
        hu4 hu4Var = (hu4) this.b;
        Context context = hu4Var.w.b;
        dt4 dt4Var2 = hu4Var.y;
        if (dt4Var2 != null) {
            dt4Var2.p().o.i(dt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nfc.e();
        }
    }

    public final void i0(c17 c17Var) {
        if (c17Var != null) {
            if (!((Set) this.c).add(c17Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            c17Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(c17Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    cv6 cv6Var = new cv6(c17Var);
                    aVar.d.put(c17Var, cv6Var);
                    c17Var.c = cv6Var;
                    try {
                        aVar.e.a().F(cv6Var);
                        c17Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    c17Var.c = null;
                    aVar.c.add(c17Var);
                }
            }
            return;
        }
        gi6.j("callback must not be null");
    }

    public final void j0(int i) {
        try {
            sle sleVar = (sle) this.b;
            Parcel R = sleVar.R();
            R.writeInt(i);
            sleVar.V(R, 16);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    public final void k(dt4 dt4Var, boolean z) {
        dt4 dt4Var2 = ((hu4) this.b).y;
        if (dt4Var2 != null) {
            dt4Var2.p().o.k(dt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nfc.e();
        }
    }

    public final void l(dt4 dt4Var, boolean z) {
        dt4 dt4Var2 = ((hu4) this.b).y;
        if (dt4Var2 != null) {
            dt4Var2.p().o.l(dt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nfc.e();
        }
    }

    public final void l0(c17 c17Var) {
        if (c17Var != null) {
            if (!((Set) this.c).remove(c17Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(c17Var);
                return;
            } finally {
                c17Var.f(null);
            }
        }
        gi6.j("callback must not be null");
    }

    public final void m(dt4 dt4Var, boolean z) {
        dt4 dt4Var2 = ((hu4) this.b).y;
        if (dt4Var2 != null) {
            dt4Var2.p().o.m(dt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nfc.e();
        }
    }

    public final void o(dt4 dt4Var, boolean z) {
        dt4 dt4Var2 = ((hu4) this.b).y;
        if (dt4Var2 != null) {
            dt4Var2.p().o.o(dt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nfc.e();
        }
    }

    public final void q(dt4 dt4Var, boolean z) {
        hu4 hu4Var = (hu4) this.b;
        Context context = hu4Var.w.b;
        dt4 dt4Var2 = hu4Var.y;
        if (dt4Var2 != null) {
            dt4Var2.p().o.q(dt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nfc.e();
        }
    }

    public final void r(dt4 dt4Var, boolean z) {
        dt4 dt4Var2 = ((hu4) this.b).y;
        if (dt4Var2 != null) {
            dt4Var2.p().o.r(dt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nfc.e();
        }
    }

    @Override
    public final void s() {
        ((oi8) this.b).run();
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
        wb wbVar = ((yk8) this.c).y0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    public final void v(dt4 dt4Var, boolean z) {
        dt4 dt4Var2 = ((hu4) this.b).y;
        if (dt4Var2 != null) {
            dt4Var2.p().o.v(dt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nfc.e();
        }
    }

    @Override
    public final void w() {
        yk8 yk8Var = (yk8) this.c;
        if (yk8Var.L0) {
            yk8Var.L0 = false;
            return;
        }
        yk8Var.U0.b(1);
        yk8Var.s((e21) e21.a.get(0));
    }

    public final void x(dt4 dt4Var, Bundle bundle, boolean z) {
        dt4 dt4Var2 = ((hu4) this.b).y;
        if (dt4Var2 != null) {
            dt4Var2.p().o.x(dt4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nfc.e();
        }
    }

    public final void z(dt4 dt4Var, boolean z) {
        dt4 dt4Var2 = ((hu4) this.b).y;
        if (dt4Var2 != null) {
            dt4Var2.p().o.z(dt4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            nfc.e();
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

    public xt4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public xt4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public xt4(Object obj) {
        this.a = (byte) 13;
        this.c = obj;
        this.b = new ArrayList();
    }

    public xt4(sle sleVar) {
        this.a = (byte) 1;
        j7f.h(sleVar);
        this.b = sleVar;
    }

    public xt4(long[] jArr) {
        this.a = (byte) 27;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new a11[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            f(1, 0, jArr.length);
        }
    }

    public xt4(hu4 hu4Var) {
        this.a = (byte) 0;
        this.b = hu4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public xt4(ExecutorService executorService) {
        this.a = (byte) 25;
        this.c = new lva(0);
        this.b = executorService;
    }

    public xt4(c3c c3cVar) {
        this.a = (byte) 20;
        this.b = c3cVar;
        this.c = new s68();
    }

    public xt4(h48 h48Var) {
        this.a = (byte) 14;
        this.b = h48Var;
    }

    public xt4(em8 em8Var) {
        this.a = (byte) 17;
        this.c = em8Var;
        this.b = new gl8(this, (byte) 5);
    }

    public xt4(byte b) {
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

    public xt4(byte b, boolean z) {
        this.a = b;
    }

    public xt4(int i, int i2) {
        this.a = (byte) 2;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public xt4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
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
        gi6.j("sessionToken must not be null");
        throw null;
    }

    public xt4(int i, int i2, int i3) {
        this.a = (byte) 2;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public xt4(ii9 ii9Var, int[] iArr) {
        this.a = (byte) 12;
        this.b = yu5.q(ii9Var);
        this.c = iArr;
    }
}
