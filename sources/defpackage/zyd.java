package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class zyd implements i2e {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final jqd f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final b0e k;
    public final hud l;
    public final w5e m;
    public final lxd n;

    static {
        Unsafe unsafe;
        Logger logger = h7e.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public zyd(int[] iArr, Object[] objArr, int i, int i2, int i3, jqd jqdVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, b0e b0eVar, hud hudVar, w5e w5eVar, xmd xmdVar, lxd lxdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = b0eVar;
        this.l = hudVar;
        this.m = w5eVar;
        this.f = jqdVar;
        this.n = lxdVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) h7e.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) h7e.l(j, obj)).longValue();
    }

    public static int k(i2e i2eVar, int i, byte[] bArr, int i2, int i3, asd asdVar, iid iidVar) {
        int m = m(i2eVar, bArr, i2, i3, iidVar);
        while (true) {
            asdVar.add(iidVar.c);
            if (m >= i3) {
                break;
            }
            int d = g7f.d(bArr, m, iidVar);
            if (i != iidVar.a) {
                break;
            }
            m = m(i2eVar, bArr, d, i3, iidVar);
        }
        return m;
    }

    public static int l(i2e i2eVar, byte[] bArr, int i, int i2, int i3, iid iidVar) {
        zyd zydVar = (zyd) i2eVar;
        Object a = zydVar.a();
        int j = zydVar.j(a, bArr, i, i2, i3, iidVar);
        zydVar.b(a);
        iidVar.c = a;
        return j;
    }

    public static int m(i2e i2eVar, byte[] bArr, int i, int i2, iid iidVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = g7f.c(i4, bArr, i3, iidVar);
            i4 = iidVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = i2eVar.a();
            int i6 = i5 + i4;
            i2eVar.c(a, bArr, i5, i6, iidVar);
            i2eVar.b(a);
            iidVar.c = a;
            return i6;
        }
        throw jsd.a();
    }

    public static defpackage.zyd n(defpackage.s1e r24, defpackage.b0e r25, defpackage.hud r26, defpackage.w5e r27, defpackage.xmd r28, defpackage.lxd r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zyd.n(s1e, b0e, hud, w5e, xmd, lxd):zyd");
    }

    @Override
    public final Object a() {
        this.k.getClass();
        return this.f.a(4);
    }

    @Override
    public final void b(Object obj) {
        int[] iArr = this.i;
        if (iArr != null) {
            for (int i : iArr) {
                long v = v(i) & 1048575;
                Object l = h7e.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((ywd) l).a = false;
                    h7e.d(v, obj, l);
                }
            }
        }
        int[] iArr2 = this.j;
        if (iArr2 != null) {
            for (int i2 : iArr2) {
                this.l.a(i2, obj);
            }
        }
        this.m.getClass();
        ((jqd) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.iid r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zyd.c(java.lang.Object, byte[], int, int, iid):void");
    }

    @Override
    public final void d(jqd jqdVar, jqd jqdVar2) {
        jqd jqdVar3;
        long k;
        Unsafe unsafe;
        int i;
        jqdVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        } else {
                            tcc tccVar = h7e.d;
                            tccVar.m(jqdVar3, j, tccVar.A(jqdVar2, j));
                            x(jqdVar3, i2);
                            break;
                        }
                    case 1:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        } else {
                            tcc tccVar2 = h7e.d;
                            tccVar2.n(jqdVar3, j, tccVar2.z(j, jqdVar2));
                            x(jqdVar3, i2);
                            break;
                        }
                    case 2:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        }
                        k = h7e.k(j, jqdVar2);
                        unsafe = h7e.d.a;
                        unsafe.putLong(jqdVar3, j, k);
                        x(jqdVar3, i2);
                        break;
                    case 3:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        }
                        k = h7e.k(j, jqdVar2);
                        unsafe = h7e.d.a;
                        unsafe.putLong(jqdVar3, j, k);
                        x(jqdVar3, i2);
                        break;
                    case 4:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        }
                        h7e.c(j, jqdVar3, h7e.j(j, jqdVar2));
                        x(jqdVar3, i2);
                        break;
                    case 5:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        }
                        k = h7e.k(j, jqdVar2);
                        unsafe = h7e.d.a;
                        unsafe.putLong(jqdVar3, j, k);
                        x(jqdVar3, i2);
                        break;
                    case 6:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        }
                        h7e.c(j, jqdVar3, h7e.j(j, jqdVar2));
                        x(jqdVar3, i2);
                        break;
                    case 7:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        } else {
                            tcc tccVar3 = h7e.d;
                            tccVar3.o(jqdVar3, j, tccVar3.y(j, jqdVar2));
                            x(jqdVar3, i2);
                            break;
                        }
                    case 8:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        }
                        h7e.d(j, jqdVar3, h7e.l(j, jqdVar2));
                        x(jqdVar3, i2);
                        break;
                    case 9:
                        jqdVar3 = jqdVar;
                        p(jqdVar3, jqdVar2, i2);
                        break;
                    case 10:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        }
                        h7e.d(j, jqdVar3, h7e.l(j, jqdVar2));
                        x(jqdVar3, i2);
                        break;
                    case 11:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        }
                        h7e.c(j, jqdVar3, h7e.j(j, jqdVar2));
                        x(jqdVar3, i2);
                        break;
                    case 12:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        }
                        h7e.c(j, jqdVar3, h7e.j(j, jqdVar2));
                        x(jqdVar3, i2);
                        break;
                    case 13:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        }
                        h7e.c(j, jqdVar3, h7e.j(j, jqdVar2));
                        x(jqdVar3, i2);
                        break;
                    case 14:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        }
                        k = h7e.k(j, jqdVar2);
                        unsafe = h7e.d.a;
                        unsafe.putLong(jqdVar3, j, k);
                        x(jqdVar3, i2);
                        break;
                    case 15:
                        jqdVar3 = jqdVar;
                        if (!r(i2, jqdVar2)) {
                            break;
                        }
                        h7e.c(j, jqdVar3, h7e.j(j, jqdVar2));
                        x(jqdVar3, i2);
                        break;
                    case 16:
                        if (r(i2, jqdVar2)) {
                            k = h7e.k(j, jqdVar2);
                            unsafe = h7e.d.a;
                            jqdVar3 = jqdVar;
                            unsafe.putLong(jqdVar3, j, k);
                            x(jqdVar3, i2);
                            break;
                        }
                        jqdVar3 = jqdVar;
                        break;
                    case 17:
                        p(jqdVar, jqdVar2, i2);
                        jqdVar3 = jqdVar;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        this.l.b(jqdVar, jqdVar2, j);
                        jqdVar3 = jqdVar;
                        break;
                    case 50:
                        Class cls = t2e.a;
                        Object l = h7e.l(j, jqdVar);
                        Object l2 = h7e.l(j, jqdVar2);
                        this.n.getClass();
                        h7e.d(j, jqdVar, lxd.a(l, l2));
                        jqdVar3 = jqdVar;
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        if (q(i3, i2, jqdVar2)) {
                            h7e.d(j, jqdVar, h7e.l(j, jqdVar2));
                            i = iArr[i2 + 2];
                            h7e.c(i & 1048575, jqdVar, i3);
                        }
                        jqdVar3 = jqdVar;
                        break;
                    case 60:
                    case 68:
                        y(jqdVar, jqdVar2, i2);
                        jqdVar3 = jqdVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, jqdVar2)) {
                            h7e.d(j, jqdVar, h7e.l(j, jqdVar2));
                            i = iArr[i2 + 2];
                            h7e.c(i & 1048575, jqdVar, i3);
                        }
                        jqdVar3 = jqdVar;
                        break;
                    default:
                        jqdVar3 = jqdVar;
                        break;
                }
                i2 += 4;
                jqdVar = jqdVar3;
            } else {
                jqd jqdVar4 = jqdVar;
                if (!this.g) {
                    t2e.a(this.m, jqdVar4, jqdVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.jqd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zyd.e(jqd):int");
    }

    @Override
    public final boolean f(defpackage.jqd r11, defpackage.jqd r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zyd.f(jqd, jqd):boolean");
    }

    @Override
    public final boolean g(Object obj) {
        boolean z;
        int[] iArr;
        int i;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        z4 = true;
        z4 = true;
        int[] iArr2 = this.h;
        if (iArr2 != null && iArr2.length != 0) {
            int length = iArr2.length;
            int i2 = -1;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                int i5 = iArr2[i3];
                int w = w(i5);
                int v = v(w);
                boolean z5 = this.g;
                if (!z5) {
                    int i6 = this.a[w + 2];
                    int i7 = i6 & 1048575;
                    i = (z4 ? 1 : 0) << (i6 >>> 20);
                    if (i7 != i2) {
                        Unsafe unsafe = o;
                        z = z4 ? 1 : 0;
                        iArr = iArr2;
                        i4 = unsafe.getInt(obj, i7);
                        i2 = i7;
                    } else {
                        z = z4 ? 1 : 0;
                        iArr = iArr2;
                    }
                } else {
                    z = z4 ? 1 : 0;
                    iArr = iArr2;
                    i = 0;
                }
                if ((268435456 & v) != 0) {
                    if (z5) {
                        z3 = r(w, obj);
                    } else if ((i4 & i) != 0) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        return false;
                    }
                }
                int i8 = (267386880 & v) >>> 20;
                if (i8 != 9 && i8 != 17) {
                    if (i8 != 27) {
                        if (i8 != 60 && i8 != 68) {
                            if (i8 != 49) {
                                if (i8 == 50) {
                                    Object l = h7e.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((ywd) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(h7e.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) h7e.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        i2e s = s(w);
                        for (int i9 = 0; i9 < list.size(); i9++) {
                            if (!s.g(list.get(i9))) {
                                return false;
                            }
                        }
                        continue;
                    }
                    i3++;
                    z4 = z;
                    iArr2 = iArr;
                } else {
                    if (z5) {
                        z2 = r(w, obj);
                    } else if ((i & i4) != 0) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    if (z2 && !s(w).g(h7e.l(v & 1048575, obj))) {
                        return false;
                    }
                    i3++;
                    z4 = z;
                    iArr2 = iArr;
                }
            }
        }
        return z4;
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, iid iidVar) {
        int i9;
        Object valueOf;
        int i10;
        Object valueOf2;
        int e;
        Object valueOf3;
        int i11;
        Object str;
        long j2 = this.a[i8 + 2] & 1048575;
        Object obj2 = null;
        boolean z = true;
        Unsafe unsafe = o;
        switch (i7) {
            case 51:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Double.valueOf(Double.longBitsToDouble(g7f.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(g7f.f(i10, bArr)));
                    unsafe.putObject(obj, j, valueOf2);
                    e = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                e = g7f.e(bArr, i, iidVar);
                valueOf3 = Long.valueOf(iidVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = g7f.d(bArr, i, iidVar);
                valueOf3 = Integer.valueOf(iidVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(g7f.h(i9, bArr));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 57:
            case 64:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Integer.valueOf(g7f.f(i10, bArr));
                    unsafe.putObject(obj, j, valueOf2);
                    e = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i10;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                e = g7f.e(bArr, i, iidVar);
                if (iidVar.b == 0) {
                    z = false;
                }
                valueOf3 = Boolean.valueOf(z);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                e = g7f.d(bArr, i, iidVar);
                i11 = iidVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!y7e.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, sqd.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, iidVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = iidVar.c;
                if (obj2 != null) {
                    valueOf3 = sqd.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = g7f.d(bArr, i, iidVar);
                i11 = iidVar.a;
                if (i11 == 0) {
                    valueOf3 = skd.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = skd.i(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = g7f.d(bArr, i, iidVar);
                int i12 = iidVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = g7f.d(bArr, i, iidVar);
                int i13 = iidVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = g7f.e(bArr, i, iidVar);
                long j3 = iidVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, iidVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = iidVar.c;
                    if (obj2 != null) {
                        obj3 = sqd.a(obj2, obj3);
                    }
                    unsafe.putObject(obj, j, obj3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i;
            default:
                return i;
        }
    }

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.iid r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zyd.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, iid):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.iid r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zyd.j(java.lang.Object, byte[], int, int, int, iid):int");
    }

    public final void o(long j, Object obj, int i) {
        ywd ywdVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((ywd) object).a) {
            ywd ywdVar2 = ywd.b;
            if (ywdVar2.isEmpty()) {
                ywdVar = new ywd();
            } else {
                ?? linkedHashMap = new LinkedHashMap(ywdVar2);
                linkedHashMap.a = true;
                ywdVar = linkedHashMap;
            }
            lxd.a(ywdVar, object);
            unsafe.putObject(obj, j, ywdVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(jqd jqdVar, jqd jqdVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, jqdVar2)) {
            Object l = h7e.l(v, jqdVar);
            Object l2 = h7e.l(v, jqdVar2);
            if (l != null && l2 != null) {
                l2 = sqd.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            h7e.d(v, jqdVar, l2);
            x(jqdVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (h7e.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zyd.r(int, java.lang.Object):boolean");
    }

    public final i2e s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        i2e i2eVar = (i2e) objArr[i2];
        if (i2eVar != null) {
            return i2eVar;
        }
        i2e a = g1e.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final lhe u(int i) {
        return (lhe) this.b[((i / 4) << 1) + 1];
    }

    public final int v(int i) {
        return this.a[i + 1];
    }

    public final int w(int i) {
        int i2 = this.c;
        if (i >= i2) {
            int[] iArr = this.a;
            int i3 = this.e;
            if (i < i3) {
                int i4 = (i - i2) << 2;
                if (iArr[i4] == i) {
                    return i4;
                }
                return -1;
            } else if (i <= this.d) {
                int i5 = i3 - i2;
                int length = (iArr.length / 4) - 1;
                while (i5 <= length) {
                    int i6 = (length + i5) >>> 1;
                    int i7 = i6 << 2;
                    int i8 = iArr[i7];
                    if (i == i8) {
                        return i7;
                    }
                    if (i < i8) {
                        length = i6 - 1;
                    } else {
                        i5 = i6 + 1;
                    }
                }
                return -1;
            } else {
                return -1;
            }
        }
        return -1;
    }

    public final void x(jqd jqdVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        h7e.c(j, jqdVar, h7e.j(j, jqdVar) | (1 << (i2 >>> 20)));
    }

    public final void y(jqd jqdVar, jqd jqdVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, jqdVar2)) {
            Object l = h7e.l(j, jqdVar);
            Object l2 = h7e.l(j, jqdVar2);
            if (l != null && l2 != null) {
                h7e.d(j, jqdVar, sqd.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                h7e.d(j, jqdVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            h7e.c(i2 & 1048575, jqdVar, i3);
        }
    }

    public final boolean z(jqd jqdVar, jqd jqdVar2, int i) {
        if (r(i, jqdVar) == r(i, jqdVar2)) {
            return true;
        }
        return false;
    }
}
