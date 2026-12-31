package defpackage;

import java.io.IOException;
import java.security.AccessController;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;
public final class y4h implements h8h {
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final int e;
    public final kwg f;
    public final boolean g;
    public final int[] h;
    public final int[] i;
    public final int[] j;
    public final b6h k;
    public final g0h l;
    public final vbh m;
    public final k3h n;

    static {
        Unsafe unsafe;
        Logger logger = gdh.a;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new ahf((byte) 2));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public y4h(int[] iArr, Object[] objArr, int i, int i2, int i3, kwg kwgVar, boolean z, int[] iArr2, int[] iArr3, int[] iArr4, b6h b6hVar, g0h g0hVar, vbh vbhVar, ysg ysgVar, k3h k3hVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.g = z;
        this.h = iArr2;
        this.i = iArr3;
        this.j = iArr4;
        this.k = b6hVar;
        this.l = g0hVar;
        this.m = vbhVar;
        this.f = kwgVar;
        this.n = k3hVar;
    }

    public static int A(long j, Object obj) {
        return ((Integer) gdh.l(j, obj)).intValue();
    }

    public static long B(long j, Object obj) {
        return ((Long) gdh.l(j, obj)).longValue();
    }

    public static int k(h8h h8hVar, int i, byte[] bArr, int i2, int i3, ayg aygVar, kog kogVar) {
        int m = m(h8hVar, bArr, i2, i3, kogVar);
        while (true) {
            aygVar.add(kogVar.c);
            if (m >= i3) {
                break;
            }
            int d = yfi.d(bArr, m, kogVar);
            if (i != kogVar.a) {
                break;
            }
            m = m(h8hVar, bArr, d, i3, kogVar);
        }
        return m;
    }

    public static int l(h8h h8hVar, byte[] bArr, int i, int i2, int i3, kog kogVar) {
        y4h y4hVar = (y4h) h8hVar;
        Object a = y4hVar.a();
        int j = y4hVar.j(a, bArr, i, i2, i3, kogVar);
        y4hVar.b(a);
        kogVar.c = a;
        return j;
    }

    public static int m(h8h h8hVar, byte[] bArr, int i, int i2, kog kogVar) {
        int i3 = i + 1;
        int i4 = bArr[i];
        if (i4 < 0) {
            i3 = yfi.c(i4, bArr, i3, kogVar);
            i4 = kogVar.a;
        }
        int i5 = i3;
        if (i4 >= 0 && i4 <= i2 - i5) {
            Object a = h8hVar.a();
            int i6 = i5 + i4;
            h8hVar.c(a, bArr, i5, i6, kogVar);
            h8hVar.b(a);
            kogVar.c = a;
            return i6;
        }
        throw jyg.a();
    }

    public static defpackage.y4h n(defpackage.r7h r24, defpackage.b6h r25, defpackage.g0h r26, defpackage.vbh r27, defpackage.ysg r28, defpackage.k3h r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4h.n(r7h, b6h, g0h, vbh, ysg, k3h):y4h");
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
                Object l = gdh.l(v, obj);
                if (l != null) {
                    this.n.getClass();
                    ((x2h) l).a = false;
                    gdh.d(v, obj, l);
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
        ((kwg) obj).zzjp.d = false;
    }

    @Override
    public final void c(java.lang.Object r19, byte[] r20, int r21, int r22, defpackage.kog r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4h.c(java.lang.Object, byte[], int, int, kog):void");
    }

    @Override
    public final void d(kwg kwgVar, kwg kwgVar2) {
        kwg kwgVar3;
        long k;
        Unsafe unsafe;
        int i;
        kwgVar2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int v = v(i2);
                long j = v & 1048575;
                int i3 = iArr[i2];
                switch ((v & 267386880) >>> 20) {
                    case 0:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        } else {
                            dhf dhfVar = gdh.d;
                            dhfVar.m(kwgVar3, j, dhfVar.A(kwgVar2, j));
                            x(kwgVar3, i2);
                            break;
                        }
                    case 1:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        } else {
                            dhf dhfVar2 = gdh.d;
                            dhfVar2.n(kwgVar3, j, dhfVar2.z(j, kwgVar2));
                            x(kwgVar3, i2);
                            break;
                        }
                    case 2:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        }
                        k = gdh.k(j, kwgVar2);
                        unsafe = gdh.d.a;
                        unsafe.putLong(kwgVar3, j, k);
                        x(kwgVar3, i2);
                        break;
                    case 3:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        }
                        k = gdh.k(j, kwgVar2);
                        unsafe = gdh.d.a;
                        unsafe.putLong(kwgVar3, j, k);
                        x(kwgVar3, i2);
                        break;
                    case 4:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        }
                        gdh.c(j, kwgVar3, gdh.j(j, kwgVar2));
                        x(kwgVar3, i2);
                        break;
                    case 5:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        }
                        k = gdh.k(j, kwgVar2);
                        unsafe = gdh.d.a;
                        unsafe.putLong(kwgVar3, j, k);
                        x(kwgVar3, i2);
                        break;
                    case 6:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        }
                        gdh.c(j, kwgVar3, gdh.j(j, kwgVar2));
                        x(kwgVar3, i2);
                        break;
                    case 7:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        } else {
                            dhf dhfVar3 = gdh.d;
                            dhfVar3.o(kwgVar3, j, dhfVar3.y(j, kwgVar2));
                            x(kwgVar3, i2);
                            break;
                        }
                    case 8:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        }
                        gdh.d(j, kwgVar3, gdh.l(j, kwgVar2));
                        x(kwgVar3, i2);
                        break;
                    case 9:
                        kwgVar3 = kwgVar;
                        p(kwgVar3, kwgVar2, i2);
                        break;
                    case 10:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        }
                        gdh.d(j, kwgVar3, gdh.l(j, kwgVar2));
                        x(kwgVar3, i2);
                        break;
                    case 11:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        }
                        gdh.c(j, kwgVar3, gdh.j(j, kwgVar2));
                        x(kwgVar3, i2);
                        break;
                    case 12:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        }
                        gdh.c(j, kwgVar3, gdh.j(j, kwgVar2));
                        x(kwgVar3, i2);
                        break;
                    case 13:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        }
                        gdh.c(j, kwgVar3, gdh.j(j, kwgVar2));
                        x(kwgVar3, i2);
                        break;
                    case 14:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        }
                        k = gdh.k(j, kwgVar2);
                        unsafe = gdh.d.a;
                        unsafe.putLong(kwgVar3, j, k);
                        x(kwgVar3, i2);
                        break;
                    case 15:
                        kwgVar3 = kwgVar;
                        if (!r(i2, kwgVar2)) {
                            break;
                        }
                        gdh.c(j, kwgVar3, gdh.j(j, kwgVar2));
                        x(kwgVar3, i2);
                        break;
                    case 16:
                        if (r(i2, kwgVar2)) {
                            k = gdh.k(j, kwgVar2);
                            unsafe = gdh.d.a;
                            kwgVar3 = kwgVar;
                            unsafe.putLong(kwgVar3, j, k);
                            x(kwgVar3, i2);
                            break;
                        }
                        kwgVar3 = kwgVar;
                        break;
                    case 17:
                        p(kwgVar, kwgVar2, i2);
                        kwgVar3 = kwgVar;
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
                        this.l.b(kwgVar, kwgVar2, j);
                        kwgVar3 = kwgVar;
                        break;
                    case 50:
                        Class cls = s8h.a;
                        Object l = gdh.l(j, kwgVar);
                        Object l2 = gdh.l(j, kwgVar2);
                        this.n.getClass();
                        gdh.d(j, kwgVar, k3h.a(l, l2));
                        kwgVar3 = kwgVar;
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
                        if (q(i3, i2, kwgVar2)) {
                            gdh.d(j, kwgVar, gdh.l(j, kwgVar2));
                            i = iArr[i2 + 2];
                            gdh.c(i & 1048575, kwgVar, i3);
                        }
                        kwgVar3 = kwgVar;
                        break;
                    case 60:
                    case 68:
                        y(kwgVar, kwgVar2, i2);
                        kwgVar3 = kwgVar;
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i3, i2, kwgVar2)) {
                            gdh.d(j, kwgVar, gdh.l(j, kwgVar2));
                            i = iArr[i2 + 2];
                            gdh.c(i & 1048575, kwgVar, i3);
                        }
                        kwgVar3 = kwgVar;
                        break;
                    default:
                        kwgVar3 = kwgVar;
                        break;
                }
                i2 += 4;
                kwgVar = kwgVar3;
            } else {
                kwg kwgVar4 = kwgVar;
                if (!this.g) {
                    s8h.a(this.m, kwgVar4, kwgVar2);
                    return;
                }
                return;
            }
        }
    }

    @Override
    public final int e(defpackage.kwg r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4h.e(kwg):int");
    }

    @Override
    public final boolean f(defpackage.kwg r11, defpackage.kwg r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4h.f(kwg, kwg):boolean");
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
                                    Object l = gdh.l(v & 1048575, obj);
                                    this.n.getClass();
                                    if (!((x2h) l).isEmpty()) {
                                        t(w);
                                        throw new NoSuchMethodError();
                                    }
                                } else {
                                    continue;
                                }
                            }
                        } else if (q(i5, w, obj) && !s(w).g(gdh.l(v & 1048575, obj))) {
                            return false;
                        }
                        i3++;
                        z4 = z;
                        iArr2 = iArr;
                    }
                    List list = (List) gdh.l(v & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        h8h s = s(w);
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
                    if (z2 && !s(w).g(gdh.l(v & 1048575, obj))) {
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

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, kog kogVar) {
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
                    valueOf = Double.valueOf(Double.longBitsToDouble(yfi.h(i9, bArr)));
                    unsafe.putObject(obj, j, valueOf);
                    e = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    valueOf2 = Float.valueOf(Float.intBitsToFloat(yfi.f(i10, bArr)));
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
                e = yfi.e(bArr, i, kogVar);
                valueOf3 = Long.valueOf(kogVar.b);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                e = yfi.d(bArr, i, kogVar);
                valueOf3 = Integer.valueOf(kogVar.a);
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    valueOf = Long.valueOf(yfi.h(i9, bArr));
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
                    valueOf2 = Integer.valueOf(yfi.f(i10, bArr));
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
                e = yfi.e(bArr, i, kogVar);
                if (kogVar.b == 0) {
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
                e = yfi.d(bArr, i, kogVar);
                i11 = kogVar.a;
                if (i11 == 0) {
                    valueOf3 = "";
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                if ((i6 & 536870912) != 0) {
                    if (!xdh.a.b(bArr, e, e + i11)) {
                        throw new IOException("Protocol message had invalid UTF-8.");
                    }
                }
                str = new String(bArr, e, i11, twg.a);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                e = m(s(i8), bArr, i, i2, kogVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                valueOf3 = kogVar.c;
                if (obj2 != null) {
                    valueOf3 = twg.a(obj2, valueOf3);
                }
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                e = yfi.d(bArr, i, kogVar);
                i11 = kogVar.a;
                if (i11 == 0) {
                    valueOf3 = tqg.c;
                    unsafe.putObject(obj, j, valueOf3);
                    unsafe.putInt(obj, j2, i4);
                    return e;
                }
                str = tqg.g(e, i11, bArr);
                unsafe.putObject(obj, j, str);
                e += i11;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int d = yfi.d(bArr, i, kogVar);
                int i12 = kogVar.a;
                u(i8);
                unsafe.putObject(obj, j, Integer.valueOf(i12));
                e = d;
                unsafe.putInt(obj, j2, i4);
                return e;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                e = yfi.d(bArr, i, kogVar);
                int i13 = kogVar.a;
                valueOf3 = Integer.valueOf((i13 >>> 1) ^ (-(i13 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                e = yfi.e(bArr, i, kogVar);
                long j3 = kogVar.b;
                valueOf3 = Long.valueOf((j3 >>> 1) ^ (-(j3 & 1)));
                unsafe.putObject(obj, j, valueOf3);
                unsafe.putInt(obj, j2, i4);
                return e;
            case 68:
                if (i5 == 3) {
                    e = l(s(i8), bArr, i, i2, (i3 & (-8)) | 4, kogVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj3 = kogVar.c;
                    if (obj2 != null) {
                        obj3 = twg.a(obj2, obj3);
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

    public final int i(java.lang.Object r10, byte[] r11, int r12, int r13, int r14, int r15, int r16, int r17, long r18, int r20, long r21, defpackage.kog r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4h.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, kog):int");
    }

    public final int j(java.lang.Object r27, byte[] r28, int r29, int r30, int r31, defpackage.kog r32) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4h.j(java.lang.Object, byte[], int, int, int, kog):int");
    }

    public final void o(long j, Object obj, int i) {
        x2h x2hVar;
        t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.n.getClass();
        if (!((x2h) object).a) {
            x2h x2hVar2 = x2h.b;
            if (x2hVar2.isEmpty()) {
                x2hVar = new x2h();
            } else {
                ?? linkedHashMap = new LinkedHashMap(x2hVar2);
                linkedHashMap.a = true;
                x2hVar = linkedHashMap;
            }
            k3h.a(x2hVar, object);
            unsafe.putObject(obj, j, x2hVar);
        }
        throw new NoSuchMethodError();
    }

    public final void p(kwg kwgVar, kwg kwgVar2, int i) {
        long v = v(i) & 1048575;
        if (r(i, kwgVar2)) {
            Object l = gdh.l(v, kwgVar);
            Object l2 = gdh.l(v, kwgVar2);
            if (l != null && l2 != null) {
                l2 = twg.a(l, l2);
            } else if (l2 == null) {
                return;
            }
            gdh.d(v, kwgVar, l2);
            x(kwgVar, i);
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (gdh.j(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r7, java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y4h.r(int, java.lang.Object):boolean");
    }

    public final h8h s(int i) {
        int i2 = (i / 4) << 1;
        Object[] objArr = this.b;
        h8h h8hVar = (h8h) objArr[i2];
        if (h8hVar != null) {
            return h8hVar;
        }
        h8h a = f7h.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object t(int i) {
        return this.b[(i / 4) << 1];
    }

    public final inh u(int i) {
        return (inh) this.b[((i / 4) << 1) + 1];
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

    public final void x(kwg kwgVar, int i) {
        if (this.g) {
            return;
        }
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        gdh.c(j, kwgVar, gdh.j(j, kwgVar) | (1 << (i2 >>> 20)));
    }

    public final void y(kwg kwgVar, kwg kwgVar2, int i) {
        int i2;
        int v = v(i);
        int[] iArr = this.a;
        int i3 = iArr[i];
        long j = v & 1048575;
        if (q(i3, i, kwgVar2)) {
            Object l = gdh.l(j, kwgVar);
            Object l2 = gdh.l(j, kwgVar2);
            if (l != null && l2 != null) {
                gdh.d(j, kwgVar, twg.a(l, l2));
                i2 = iArr[i + 2];
            } else if (l2 != null) {
                gdh.d(j, kwgVar, l2);
                i2 = iArr[i + 2];
            } else {
                return;
            }
            gdh.c(i2 & 1048575, kwgVar, i3);
        }
    }

    public final boolean z(kwg kwgVar, kwg kwgVar2, int i) {
        if (r(i, kwgVar) == r(i, kwgVar2)) {
            return true;
        }
        return false;
    }
}
