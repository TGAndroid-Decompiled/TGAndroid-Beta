package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
public final class zb7 implements j2a {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final b05 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final ms7 j;
    public final ce6 k;
    public final w4f l;
    public final cr6 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public zb7(int[] iArr, Object[] objArr, int i, int i2, b05 b05Var, int[] iArr2, int i3, int i4, ms7 ms7Var, ce6 ce6Var, w4f w4fVar, nb4 nb4Var, cr6 cr6Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = vs8.B(b05Var);
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = ms7Var;
        this.k = ce6Var;
        this.l = w4fVar;
        this.e = b05Var;
        this.m = cr6Var;
    }

    public static Field F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder p = vs8.p("Field ", str, " for ");
            p.append(cls.getName());
            p.append(" not found. Known fields are ");
            p.append(Arrays.toString(declaredFields));
            throw new RuntimeException(p.toString());
        }
    }

    public static int I(int i) {
        return (i & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof b05) {
            return ((b05) obj).g();
        }
        return true;
    }

    public static defpackage.zb7 w(defpackage.kb9 r32, defpackage.ms7 r33, defpackage.ce6 r34, defpackage.w4f r35, defpackage.nb4 r36, defpackage.cr6 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb7.w(kb9, ms7, ce6, w4f, nb4, cr6):zb7");
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) j5f.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) j5f.h(j, obj)).longValue();
    }

    public final int A(int i) {
        if (i >= this.c && i <= this.d) {
            int[] iArr = this.a;
            int length = (iArr.length / 3) - 1;
            int i2 = 0;
            while (i2 <= length) {
                int i3 = (length + i2) >>> 1;
                int i4 = i3 * 3;
                int i5 = iArr[i4];
                if (i == i5) {
                    return i4;
                }
                if (i < i5) {
                    length = i3 - 1;
                } else {
                    i2 = i3 + 1;
                }
            }
            return -1;
        }
        return -1;
    }

    public final void B(Object obj, long j, bh0 bh0Var, j2a j2aVar, mb4 mb4Var) {
        int u;
        this.k.getClass();
        oy5 a = ce6.a(j, obj);
        pm2 pm2Var = (pm2) bh0Var.d;
        int i = bh0Var.a;
        if ((i & 7) == 3) {
            do {
                b05 a2 = j2aVar.a();
                bh0Var.e(a2, j2aVar, mb4Var);
                j2aVar.c(a2);
                a.add(a2);
                if (!pm2Var.c() && bh0Var.c == 0) {
                    u = pm2Var.u();
                } else {
                    return;
                }
            } while (u == i);
            bh0Var.c = u;
            return;
        }
        throw dz5.b();
    }

    public final void C(Object obj, int i, bh0 bh0Var, j2a j2aVar, mb4 mb4Var) {
        int u;
        this.k.getClass();
        oy5 a = ce6.a(i & 1048575, obj);
        pm2 pm2Var = (pm2) bh0Var.d;
        int i2 = bh0Var.a;
        if ((i2 & 7) == 2) {
            do {
                b05 a2 = j2aVar.a();
                bh0Var.f(a2, j2aVar, mb4Var);
                j2aVar.c(a2);
                a.add(a2);
                if (!pm2Var.c() && bh0Var.c == 0) {
                    u = pm2Var.u();
                } else {
                    return;
                }
            } while (u == i2);
            bh0Var.c = u;
            return;
        }
        throw dz5.b();
    }

    public final void D(int i, bh0 bh0Var, Object obj) {
        pm2 pm2Var = (pm2) bh0Var.d;
        if ((536870912 & i) != 0) {
            bh0Var.B(2);
            j5f.o(i & 1048575, obj, pm2Var.t());
            return;
        }
        int i2 = i & 1048575;
        if (this.f) {
            bh0Var.B(2);
            j5f.o(i2, obj, pm2Var.s());
            return;
        }
        j5f.o(i2, obj, bh0Var.h());
    }

    public final void E(int i, bh0 bh0Var, Object obj) {
        boolean z;
        if ((536870912 & i) != 0) {
            z = true;
        } else {
            z = false;
        }
        ce6 ce6Var = this.k;
        int i2 = i & 1048575;
        if (z) {
            ce6Var.getClass();
            bh0Var.v(ce6.a(i2, obj), true);
            return;
        }
        ce6Var.getClass();
        bh0Var.v(ce6.a(i2, obj), false);
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        j5f.m(j, obj, j5f.f(j, obj) | (1 << (i2 >>> 20)));
    }

    public final void H(int i, int i2, Object obj) {
        j5f.m(this.a[i2 + 2] & 1048575, obj, i);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    @Override
    public final b05 a() {
        this.j.getClass();
        return this.e.i();
    }

    @Override
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (p(obj)) {
            obj2.getClass();
            int i = 0;
            while (true) {
                int[] iArr = this.a;
                if (i < iArr.length) {
                    int J = J(i);
                    long j = 1048575 & J;
                    int i2 = iArr[i];
                    switch (I(J)) {
                        case 0:
                            if (n(i, obj2)) {
                                i5f i5fVar = j5f.c;
                                obj3 = obj;
                                i5fVar.f(obj3, j, i5fVar.b(j, obj2));
                                G(i, obj3);
                                continue;
                                i += 3;
                                obj = obj3;
                            }
                            break;
                        case 1:
                            if (n(i, obj2)) {
                                i5f i5fVar2 = j5f.c;
                                i5fVar2.g(obj, j, i5fVar2.c(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 2:
                            if (n(i, obj2)) {
                                j5f.n(obj, j, j5f.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 3:
                            if (n(i, obj2)) {
                                j5f.n(obj, j, j5f.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 4:
                            if (n(i, obj2)) {
                                j5f.m(j, obj, j5f.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 5:
                            if (n(i, obj2)) {
                                j5f.n(obj, j, j5f.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 6:
                            if (n(i, obj2)) {
                                j5f.m(j, obj, j5f.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 7:
                            if (n(i, obj2)) {
                                i5f i5fVar3 = j5f.c;
                                i5fVar3.d(obj, j, i5fVar3.a(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 8:
                            if (n(i, obj2)) {
                                j5f.o(j, obj, j5f.h(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 9:
                            s(i, obj, obj2);
                            break;
                        case 10:
                            if (n(i, obj2)) {
                                j5f.o(j, obj, j5f.h(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 11:
                            if (n(i, obj2)) {
                                j5f.m(j, obj, j5f.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 12:
                            if (n(i, obj2)) {
                                j5f.m(j, obj, j5f.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 13:
                            if (n(i, obj2)) {
                                j5f.m(j, obj, j5f.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 14:
                            if (n(i, obj2)) {
                                j5f.n(obj, j, j5f.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 15:
                            if (n(i, obj2)) {
                                j5f.m(j, obj, j5f.f(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 16:
                            if (n(i, obj2)) {
                                j5f.n(obj, j, j5f.g(j, obj2));
                                G(i, obj);
                                break;
                            }
                            break;
                        case 17:
                            s(i, obj, obj2);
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
                            this.k.getClass();
                            oy5 oy5Var = (oy5) j5f.h(j, obj);
                            oy5 oy5Var2 = (oy5) j5f.h(j, obj2);
                            int size = oy5Var.size();
                            int size2 = oy5Var2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((t3) oy5Var).a) {
                                    oy5Var = ((h59) oy5Var).h(size2 + size);
                                }
                                oy5Var.addAll(oy5Var2);
                            }
                            if (size > 0) {
                                oy5Var2 = oy5Var;
                            }
                            j5f.o(j, obj, oy5Var2);
                            break;
                        case 50:
                            Class cls = m2a.a;
                            Object h = j5f.h(j, obj);
                            Object h2 = j5f.h(j, obj2);
                            this.m.getClass();
                            j5f.o(j, obj, cr6.a(h, h2));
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
                            if (q(i2, i, obj2)) {
                                j5f.o(j, obj, j5f.h(j, obj2));
                                H(i2, i, obj);
                                break;
                            }
                            break;
                        case 60:
                            t(i, obj, obj2);
                            break;
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                            if (q(i2, i, obj2)) {
                                j5f.o(j, obj, j5f.h(j, obj2));
                                H(i2, i, obj);
                                break;
                            }
                            break;
                        case 68:
                            t(i, obj, obj2);
                            break;
                    }
                    obj3 = obj;
                    i += 3;
                    obj = obj3;
                } else {
                    m2a.k(this.l, obj, obj2);
                    return;
                }
            }
        } else {
            ji6.j(obj, "Mutating immutable message: ");
        }
    }

    @Override
    public final void c(Object obj) {
        if (p(obj)) {
            if (obj instanceof b05) {
                b05 b05Var = (b05) obj;
                b05Var.k(Integer.MAX_VALUE);
                b05Var.memoizedHashCode = 0;
                b05Var.h();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int J = J(i);
                long j = 1048575 & J;
                int I = I(J);
                Unsafe unsafe = o;
                if (I != 9) {
                    if (I != 60 && I != 68) {
                        switch (I) {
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
                                this.k.getClass();
                                t3 t3Var = (t3) ((oy5) j5f.h(j, obj));
                                if (t3Var.a) {
                                    t3Var.a = false;
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((br6) object).a = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (q(iArr[i], i, obj)) {
                        m(i).c(unsafe.getObject(obj, j));
                    }
                }
                if (n(i, obj)) {
                    m(i).c(unsafe.getObject(obj, j));
                }
            }
            this.l.getClass();
            v4f v4fVar = ((b05) obj).unknownFields;
            if (v4fVar.e) {
                v4fVar.e = false;
            }
        }
    }

    @Override
    public final boolean d(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h) {
            int i7 = this.g[i6];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int J = J(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = o.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i5;
                i = i10;
            } else {
                int i12 = i5;
                i = i4;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & J) == 0 || o(obj, i2, i, i3, i11)) {
                int I = I(J);
                if (I != 9 && I != 17) {
                    if (I != 27) {
                        if (I != 60 && I != 68) {
                            if (I != 49) {
                                if (I == 50) {
                                    Object h = j5f.h(J & 1048575, obj);
                                    this.m.getClass();
                                    br6 br6Var = (br6) h;
                                    if (br6Var.isEmpty()) {
                                        continue;
                                    } else {
                                        if (((r0g) ((ar6) this.b[(i2 / 3) << 1]).a.c).a == u0g.r) {
                                            j2a j2aVar = null;
                                            for (Object obj2 : br6Var.values()) {
                                                if (j2aVar == null) {
                                                    j2aVar = f59.c.a(obj2.getClass());
                                                }
                                                if (!j2aVar.d(obj2)) {
                                                }
                                            }
                                            continue;
                                        } else {
                                            continue;
                                        }
                                    }
                                } else {
                                    continue;
                                }
                                i6++;
                                i4 = i;
                                i5 = i3;
                            }
                        } else {
                            if (q(i8, i2, obj) && !m(i2).d(j5f.h(J & 1048575, obj))) {
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) j5f.h(J & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        j2a m = m(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (m.d(list.get(i13))) {
                            }
                        }
                        continue;
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else {
                    if (o(obj, i2, i, i3, i11) && !m(i2).d(j5f.h(J & 1048575, obj))) {
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final boolean e(defpackage.b05 r12, defpackage.b05 r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb7.e(b05, b05):boolean");
    }

    @Override
    public final int f(defpackage.b05 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb7.f(b05):int");
    }

    @Override
    public final void g(Object obj, u6g u6gVar) {
        int i;
        int i2;
        int i3;
        zb7 zb7Var = this;
        u6gVar.getClass();
        rm2 rm2Var = (rm2) u6gVar.a;
        int[] iArr = zb7Var.a;
        int length = iArr.length;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            int J = zb7Var.J(i6);
            int i8 = iArr[i6];
            int I = I(J);
            Unsafe unsafe = o;
            if (I <= 17) {
                int i9 = iArr[i6 + 2];
                i = 1;
                int i10 = i9 & i4;
                if (i10 != i5) {
                    if (i10 == i4) {
                        i7 = 0;
                    } else {
                        i7 = unsafe.getInt(obj, i10);
                    }
                    i5 = i10;
                }
                int i11 = 1 << (i9 >>> 20);
                i2 = J;
                i3 = i11;
            } else {
                i = 1;
                i2 = J;
                i3 = 0;
            }
            long j = i2 & i4;
            switch (I) {
                case 0:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.s(i8, Double.doubleToRawLongBits(j5f.c.b(j, obj)));
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 1:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.q(i8, Float.floatToRawIntBits(j5f.c.c(j, obj)));
                        break;
                    }
                    break;
                case 2:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 3:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.D(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 4:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 5:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 6:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 7:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.n(i8, j5f.c.a(j, obj));
                        break;
                    }
                    break;
                case 8:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            rm2Var.y(i8, (String) object);
                            break;
                        } else {
                            rm2Var.o(i8, (g71) object);
                            break;
                        }
                    }
                    break;
                case 9:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.x(i8, (p3) unsafe.getObject(obj, j), zb7Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 10:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.o(i8, (g71) unsafe.getObject(obj, j));
                        break;
                    }
                    break;
                case 11:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.B(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 12:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.u(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 13:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.q(i8, unsafe.getInt(obj, j));
                        break;
                    }
                    break;
                case 14:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        rm2Var.s(i8, unsafe.getLong(obj, j));
                        break;
                    }
                    break;
                case 15:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        int i12 = unsafe.getInt(obj, j);
                        rm2Var.B(i8, (i12 << 1) ^ (i12 >> 31));
                        break;
                    }
                    break;
                case 16:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        long j2 = unsafe.getLong(obj, j);
                        rm2Var.D(i8, (j2 << 1) ^ (j2 >> 63));
                        break;
                    }
                    break;
                case 17:
                    if (zb7Var.o(obj, i6, i5, i7, i3)) {
                        u6gVar.i1(i8, unsafe.getObject(obj, j), zb7Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 18:
                    m2a.n(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 19:
                    m2a.r(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 20:
                    m2a.t(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 21:
                    m2a.z(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 22:
                    m2a.s(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 23:
                    m2a.q(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 24:
                    m2a.p(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 25:
                    m2a.m(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 26:
                    int i13 = iArr[i6];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = m2a.a;
                    if (list == null) {
                        continue;
                    } else if (!list.isEmpty()) {
                        if (list instanceof g96) {
                            g96 g96Var = (g96) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object a = g96Var.a();
                                if (a instanceof String) {
                                    rm2Var.y(i13, (String) a);
                                } else {
                                    rm2Var.o(i13, (g71) a);
                                }
                            }
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                rm2Var.y(i13, (String) list.get(i15));
                            }
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 27:
                    int i16 = iArr[i6];
                    List list2 = (List) unsafe.getObject(obj, j);
                    j2a m = zb7Var.m(i6);
                    Class cls2 = m2a.a;
                    if (list2 == null) {
                        continue;
                    } else if (!list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            rm2Var.x(i16, (p3) list2.get(i17), m);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 28:
                    int i18 = iArr[i6];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = m2a.a;
                    if (list3 == null) {
                        continue;
                    } else if (!list3.isEmpty()) {
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            rm2Var.o(i18, (g71) list3.get(i19));
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 29:
                    m2a.y(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 30:
                    m2a.o(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 31:
                    m2a.u(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 32:
                    m2a.v(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 33:
                    m2a.w(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 34:
                    m2a.x(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, false);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 35:
                    m2a.n(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 36:
                    m2a.r(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 37:
                    m2a.t(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 38:
                    m2a.z(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 39:
                    m2a.s(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 40:
                    m2a.q(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 41:
                    m2a.p(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 42:
                    m2a.m(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 43:
                    m2a.y(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 44:
                    m2a.o(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 45:
                    m2a.u(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 46:
                    m2a.v(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 47:
                    m2a.w(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, i == 1 ? 1 : 0);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 48:
                    m2a.x(iArr[i6], (List) unsafe.getObject(obj, j), u6gVar, true);
                    continue;
                    i6 += 3;
                    i4 = 1048575;
                case 49:
                    int i20 = iArr[i6];
                    List list4 = (List) unsafe.getObject(obj, j);
                    j2a m2 = zb7Var.m(i6);
                    Class cls4 = m2a.a;
                    if (list4 == null) {
                        continue;
                    } else if (!list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            u6gVar.i1(i20, list4.get(i21), m2);
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object obj2 = zb7Var.b[(i6 / 3) << 1];
                        zb7Var.m.getClass();
                        bl2 bl2Var = ((ar6) obj2).a;
                        for (Map.Entry entry : ((br6) object2).entrySet()) {
                            rm2Var.A(i8, 2);
                            rm2Var.C(ar6.a(bl2Var, entry.getKey(), entry.getValue()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            lf4.b(rm2Var, (p0g) bl2Var.b, i, key);
                            lf4.b(rm2Var, (r0g) bl2Var.c, 2, value);
                            i = 1;
                        }
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 51:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.s(i8, Double.doubleToRawLongBits(((Double) j5f.h(j, obj)).doubleValue()));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 52:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.q(i8, Float.floatToRawIntBits(((Float) j5f.h(j, obj)).floatValue()));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 53:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.D(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 54:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.D(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 55:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.u(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 56:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.s(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 57:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.q(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 58:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.n(i8, ((Boolean) j5f.h(j, obj)).booleanValue());
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 59:
                    if (zb7Var.q(i8, i6, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            rm2Var.y(i8, (String) object3);
                        } else {
                            rm2Var.o(i8, (g71) object3);
                        }
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 60:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.x(i8, (p3) unsafe.getObject(obj, j), zb7Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 61:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.o(i8, (g71) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 62:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.B(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 63:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.u(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 64:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.q(i8, y(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 65:
                    if (zb7Var.q(i8, i6, obj)) {
                        rm2Var.s(i8, z(j, obj));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 66:
                    if (zb7Var.q(i8, i6, obj)) {
                        int y = y(j, obj);
                        rm2Var.B(i8, (y << 1) ^ (y >> 31));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 67:
                    if (zb7Var.q(i8, i6, obj)) {
                        long z = z(j, obj);
                        rm2Var.D(i8, (z << (i == 1 ? 1L : 0L)) ^ (z >> 63));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                case 68:
                    if (zb7Var.q(i8, i6, obj)) {
                        u6gVar.i1(i8, unsafe.getObject(obj, j), zb7Var.m(i6));
                    } else {
                        continue;
                    }
                    i6 += 3;
                    i4 = 1048575;
                default:
                    i6 += 3;
                    i4 = 1048575;
            }
            zb7Var = this;
            i6 += 3;
            i4 = 1048575;
        }
        zb7Var.l.getClass();
        ((b05) obj).unknownFields.d(u6gVar);
    }

    @Override
    public final int h(b05 b05Var) {
        int i;
        int g;
        int g2;
        int g3;
        int i2;
        int g4;
        int i3;
        int g5;
        int g6;
        int f;
        int g7;
        int a;
        int g8;
        int a2;
        int c;
        int g9;
        int size;
        int i4;
        int g10;
        int g11;
        int g12;
        int size2;
        int g13;
        int i5;
        int g14;
        int g15;
        int i6;
        int g16;
        int i7;
        int f2;
        zb7 zb7Var = this;
        b05 b05Var2 = b05Var;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (true) {
            int[] iArr = zb7Var.a;
            if (i8 < iArr.length) {
                int J = zb7Var.J(i8);
                int I = I(J);
                int i12 = iArr[i8];
                int i13 = iArr[i8 + 2];
                int i14 = i13 & 1048575;
                Unsafe unsafe = o;
                if (I <= 17) {
                    if (i14 != i11) {
                        if (i14 == 1048575) {
                            i9 = 0;
                        } else {
                            i9 = unsafe.getInt(b05Var2, i14);
                        }
                        i11 = i14;
                    }
                    i = 1 << (i13 >>> 20);
                } else {
                    i = 0;
                }
                long j = J & 1048575;
                if (I >= mf4.b.a) {
                    byte b = mf4.c.a;
                }
                switch (I) {
                    case 0:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            g = rm2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            g2 = rm2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        zb7Var = this;
                        b05Var2 = b05Var;
                        break;
                    case 2:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            long j2 = unsafe.getLong(b05Var2, j);
                            g3 = rm2.g(i12);
                            i2 = rm2.i(j2);
                            i10 += i2 + g3;
                        }
                        zb7Var = this;
                        break;
                    case 3:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            long j3 = unsafe.getLong(b05Var2, j);
                            g3 = rm2.g(i12);
                            i2 = rm2.i(j3);
                            i10 += i2 + g3;
                        }
                        zb7Var = this;
                        break;
                    case 4:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            int i15 = unsafe.getInt(b05Var2, j);
                            g4 = rm2.g(i12);
                            i3 = rm2.i(i15);
                            i10 += i3 + g4;
                        }
                        zb7Var = this;
                        break;
                    case 5:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            g5 = rm2.g(i12);
                            g6 = g5 + 8;
                            i10 += g6;
                        }
                        zb7Var = this;
                        b05Var2 = b05Var;
                        break;
                    case 6:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            g2 = rm2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        zb7Var = this;
                        b05Var2 = b05Var;
                        break;
                    case 7:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            g6 = rm2.g(i12) + 1;
                            i10 += g6;
                        }
                        zb7Var = this;
                        b05Var2 = b05Var;
                        break;
                    case 8:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            Object object = unsafe.getObject(b05Var2, j);
                            if (object instanceof g71) {
                                int g17 = rm2.g(i12);
                                int size3 = ((g71) object).size();
                                f = ss6.f(size3, size3, g17, i10);
                            } else {
                                f = rm2.f((String) object) + rm2.g(i12) + i10;
                            }
                            i10 = f;
                        }
                        zb7Var = this;
                        break;
                    case 9:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            Object object2 = unsafe.getObject(b05Var2, j);
                            j2a m = zb7Var.m(i8);
                            Class cls = m2a.a;
                            g7 = rm2.g(i12);
                            a = ((p3) object2).a(m);
                            i10 = ss6.f(a, a, g7, i10);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            int g18 = rm2.g(i12);
                            int size4 = ((g71) unsafe.getObject(b05Var2, j)).size();
                            i10 = ss6.f(size4, size4, g18, i10);
                        }
                        zb7Var = this;
                        break;
                    case 11:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            int i16 = unsafe.getInt(b05Var2, j);
                            g4 = rm2.g(i12);
                            i3 = rm2.h(i16);
                            i10 += i3 + g4;
                        }
                        zb7Var = this;
                        break;
                    case 12:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            int i17 = unsafe.getInt(b05Var2, j);
                            g4 = rm2.g(i12);
                            i3 = rm2.i(i17);
                            i10 += i3 + g4;
                        }
                        zb7Var = this;
                        break;
                    case 13:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            g2 = rm2.g(i12);
                            g6 = g2 + 4;
                            i10 += g6;
                        }
                        zb7Var = this;
                        b05Var2 = b05Var;
                        break;
                    case 14:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            g5 = rm2.g(i12);
                            g6 = g5 + 8;
                            i10 += g6;
                        }
                        zb7Var = this;
                        b05Var2 = b05Var;
                        break;
                    case 15:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            int i18 = unsafe.getInt(b05Var2, j);
                            g4 = rm2.g(i12);
                            i3 = rm2.h((i18 << 1) ^ (i18 >> 31));
                            i10 += i3 + g4;
                        }
                        zb7Var = this;
                        break;
                    case 16:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            long j4 = unsafe.getLong(b05Var2, j);
                            g3 = rm2.g(i12);
                            i2 = rm2.i((j4 << 1) ^ (j4 >> 63));
                            i10 += i2 + g3;
                        }
                        zb7Var = this;
                        break;
                    case 17:
                        if (zb7Var.o(b05Var2, i8, i11, i9, i)) {
                            j2a m2 = zb7Var.m(i8);
                            g8 = rm2.g(i12) << 1;
                            a2 = ((p3) unsafe.getObject(b05Var2, j)).a(m2);
                            c = a2 + g8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        c = m2a.c(i12, (List) unsafe.getObject(b05Var2, j));
                        i10 += c;
                        break;
                    case 19:
                        c = m2a.b(i12, (List) unsafe.getObject(b05Var2, j));
                        i10 += c;
                        break;
                    case 20:
                        List list = (List) unsafe.getObject(b05Var2, j);
                        Class cls2 = m2a.a;
                        if (list.size() != 0) {
                            g9 = (rm2.g(i12) * list.size()) + m2a.e(list);
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 21:
                        List list2 = (List) unsafe.getObject(b05Var2, j);
                        Class cls3 = m2a.a;
                        size = list2.size();
                        if (size != 0) {
                            i4 = m2a.i(list2);
                            g10 = rm2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 22:
                        List list3 = (List) unsafe.getObject(b05Var2, j);
                        Class cls4 = m2a.a;
                        size = list3.size();
                        if (size != 0) {
                            i4 = m2a.d(list3);
                            g10 = rm2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 23:
                        c = m2a.c(i12, (List) unsafe.getObject(b05Var2, j));
                        i10 += c;
                        break;
                    case 24:
                        c = m2a.b(i12, (List) unsafe.getObject(b05Var2, j));
                        i10 += c;
                        break;
                    case 25:
                        Class cls5 = m2a.a;
                        int size5 = ((List) unsafe.getObject(b05Var2, j)).size();
                        if (size5 == 0) {
                            g11 = 0;
                        } else {
                            g11 = (rm2.g(i12) + 1) * size5;
                        }
                        i10 += g11;
                        break;
                    case 26:
                        List list4 = (List) unsafe.getObject(b05Var2, j);
                        Class cls6 = m2a.a;
                        int size6 = list4.size();
                        if (size6 != 0) {
                            g9 = rm2.g(i12) * size6;
                            if (list4 instanceof g96) {
                                g96 g96Var = (g96) list4;
                                for (int i19 = 0; i19 < size6; i19++) {
                                    Object a3 = g96Var.a();
                                    if (a3 instanceof g71) {
                                        int size7 = ((g71) a3).size();
                                        g9 = rm2.h(size7) + size7 + g9;
                                    } else {
                                        g9 = rm2.f((String) a3) + g9;
                                    }
                                }
                            } else {
                                for (int i20 = 0; i20 < size6; i20++) {
                                    Object obj = list4.get(i20);
                                    if (obj instanceof g71) {
                                        int size8 = ((g71) obj).size();
                                        g9 = rm2.h(size8) + size8 + g9;
                                    } else {
                                        g9 = rm2.f((String) obj) + g9;
                                    }
                                }
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 27:
                        List list5 = (List) unsafe.getObject(b05Var2, j);
                        j2a m3 = zb7Var.m(i8);
                        Class cls7 = m2a.a;
                        int size9 = list5.size();
                        if (size9 == 0) {
                            g12 = 0;
                        } else {
                            g12 = rm2.g(i12) * size9;
                            for (int i21 = 0; i21 < size9; i21++) {
                                int a4 = ((p3) list5.get(i21)).a(m3);
                                g12 += rm2.h(a4) + a4;
                            }
                        }
                        i10 += g12;
                        break;
                    case 28:
                        List list6 = (List) unsafe.getObject(b05Var2, j);
                        Class cls8 = m2a.a;
                        int size10 = list6.size();
                        if (size10 != 0) {
                            g9 = rm2.g(i12) * size10;
                            for (int i22 = 0; i22 < list6.size(); i22++) {
                                int size11 = ((g71) list6.get(i22)).size();
                                g9 += rm2.h(size11) + size11;
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 29:
                        List list7 = (List) unsafe.getObject(b05Var2, j);
                        Class cls9 = m2a.a;
                        size = list7.size();
                        if (size != 0) {
                            i4 = m2a.h(list7);
                            g10 = rm2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 30:
                        List list8 = (List) unsafe.getObject(b05Var2, j);
                        Class cls10 = m2a.a;
                        size = list8.size();
                        if (size != 0) {
                            i4 = m2a.a(list8);
                            g10 = rm2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 31:
                        c = m2a.b(i12, (List) unsafe.getObject(b05Var2, j));
                        i10 += c;
                        break;
                    case 32:
                        c = m2a.c(i12, (List) unsafe.getObject(b05Var2, j));
                        i10 += c;
                        break;
                    case 33:
                        List list9 = (List) unsafe.getObject(b05Var2, j);
                        Class cls11 = m2a.a;
                        size = list9.size();
                        if (size != 0) {
                            i4 = m2a.f(list9);
                            g10 = rm2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 34:
                        List list10 = (List) unsafe.getObject(b05Var2, j);
                        Class cls12 = m2a.a;
                        size = list10.size();
                        if (size != 0) {
                            i4 = m2a.g(list10);
                            g10 = rm2.g(i12);
                            g9 = (g10 * size) + i4;
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 35:
                        Class cls13 = m2a.a;
                        size2 = ((List) unsafe.getObject(b05Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = rm2.g(i12);
                            i10 = ss6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        Class cls14 = m2a.a;
                        size2 = ((List) unsafe.getObject(b05Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = rm2.g(i12);
                            i10 = ss6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        size2 = m2a.e((List) unsafe.getObject(b05Var2, j));
                        if (size2 > 0) {
                            g13 = rm2.g(i12);
                            i10 = ss6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        size2 = m2a.i((List) unsafe.getObject(b05Var2, j));
                        if (size2 > 0) {
                            g13 = rm2.g(i12);
                            i10 = ss6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        size2 = m2a.d((List) unsafe.getObject(b05Var2, j));
                        if (size2 > 0) {
                            g13 = rm2.g(i12);
                            i10 = ss6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        Class cls15 = m2a.a;
                        size2 = ((List) unsafe.getObject(b05Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = rm2.g(i12);
                            i10 = ss6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        Class cls16 = m2a.a;
                        size2 = ((List) unsafe.getObject(b05Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = rm2.g(i12);
                            i10 = ss6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls17 = m2a.a;
                        size2 = ((List) unsafe.getObject(b05Var2, j)).size();
                        if (size2 > 0) {
                            g13 = rm2.g(i12);
                            i10 = ss6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        size2 = m2a.h((List) unsafe.getObject(b05Var2, j));
                        if (size2 > 0) {
                            g13 = rm2.g(i12);
                            i10 = ss6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        size2 = m2a.a((List) unsafe.getObject(b05Var2, j));
                        if (size2 > 0) {
                            g13 = rm2.g(i12);
                            i10 = ss6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        Class cls18 = m2a.a;
                        size2 = ((List) unsafe.getObject(b05Var2, j)).size() << 2;
                        if (size2 > 0) {
                            g13 = rm2.g(i12);
                            i10 = ss6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        Class cls19 = m2a.a;
                        size2 = ((List) unsafe.getObject(b05Var2, j)).size() << 3;
                        if (size2 > 0) {
                            g13 = rm2.g(i12);
                            i10 = ss6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        size2 = m2a.f((List) unsafe.getObject(b05Var2, j));
                        if (size2 > 0) {
                            g13 = rm2.g(i12);
                            i10 = ss6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        size2 = m2a.g((List) unsafe.getObject(b05Var2, j));
                        if (size2 > 0) {
                            g13 = rm2.g(i12);
                            i10 = ss6.f(size2, g13, size2, i10);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list11 = (List) unsafe.getObject(b05Var2, j);
                        j2a m4 = zb7Var.m(i8);
                        Class cls20 = m2a.a;
                        int size12 = list11.size();
                        if (size12 == 0) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                            for (int i23 = 0; i23 < size12; i23++) {
                                i5 += ((p3) list11.get(i23)).a(m4) + (rm2.g(i12) << 1);
                            }
                        }
                        i10 += i5;
                        break;
                    case 50:
                        Object object3 = unsafe.getObject(b05Var2, j);
                        Object obj2 = zb7Var.b[(i8 / 3) << 1];
                        zb7Var.m.getClass();
                        br6 br6Var = (br6) object3;
                        ar6 ar6Var = (ar6) obj2;
                        if (!br6Var.isEmpty()) {
                            g9 = 0;
                            for (Map.Entry entry : br6Var.entrySet()) {
                                Object key = entry.getKey();
                                Object value = entry.getValue();
                                ar6Var.getClass();
                                int g19 = rm2.g(i12);
                                int a5 = ar6.a(ar6Var.a, key, value);
                                g9 = ss6.f(a5, a5, g19, g9);
                            }
                            i10 += g9;
                            break;
                        }
                        g9 = 0;
                        i10 += g9;
                    case 51:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            g = rm2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            g14 = rm2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            long z = z(j, b05Var2);
                            g15 = rm2.g(i12);
                            i6 = rm2.i(z);
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            long z2 = z(j, b05Var2);
                            g15 = rm2.g(i12);
                            i6 = rm2.i(z2);
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            int y = y(j, b05Var2);
                            g16 = rm2.g(i12);
                            i7 = rm2.i(y);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            g = rm2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            g14 = rm2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            c = rm2.g(i12) + 1;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            Object object4 = unsafe.getObject(b05Var2, j);
                            if (object4 instanceof g71) {
                                int g20 = rm2.g(i12);
                                int size13 = ((g71) object4).size();
                                f2 = ss6.f(size13, size13, g20, i10);
                            } else {
                                f2 = rm2.f((String) object4) + rm2.g(i12) + i10;
                            }
                            i10 = f2;
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            Object object5 = unsafe.getObject(b05Var2, j);
                            j2a m5 = zb7Var.m(i8);
                            Class cls21 = m2a.a;
                            g7 = rm2.g(i12);
                            a = ((p3) object5).a(m5);
                            i10 = ss6.f(a, a, g7, i10);
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            int g21 = rm2.g(i12);
                            int size14 = ((g71) unsafe.getObject(b05Var2, j)).size();
                            i10 = ss6.f(size14, size14, g21, i10);
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            int y2 = y(j, b05Var2);
                            g16 = rm2.g(i12);
                            i7 = rm2.h(y2);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            int y3 = y(j, b05Var2);
                            g16 = rm2.g(i12);
                            i7 = rm2.i(y3);
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            g14 = rm2.g(i12);
                            c = g14 + 4;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            g = rm2.g(i12);
                            c = g + 8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            int y4 = y(j, b05Var2);
                            g16 = rm2.g(i12);
                            i7 = rm2.h((y4 << 1) ^ (y4 >> 31));
                            c = i7 + g16;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            long z3 = z(j, b05Var2);
                            g15 = rm2.g(i12);
                            i6 = rm2.i((z3 << 1) ^ (z3 >> 63));
                            i10 += i6 + g15;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (zb7Var.q(i12, i8, b05Var2)) {
                            j2a m6 = zb7Var.m(i8);
                            g8 = rm2.g(i12) << 1;
                            a2 = ((p3) unsafe.getObject(b05Var2, j)).a(m6);
                            c = a2 + g8;
                            i10 += c;
                            break;
                        } else {
                            break;
                        }
                }
                i8 += 3;
            } else {
                zb7Var.l.getClass();
                return b05Var2.unknownFields.b() + i10;
            }
        }
    }

    @Override
    public final void i(java.lang.Object r21, defpackage.bh0 r22, defpackage.mb4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb7.i(java.lang.Object, bh0, mb4):void");
    }

    public final boolean j(b05 b05Var, b05 b05Var2, int i) {
        if (n(i, b05Var) == n(i, b05Var2)) {
            return true;
        }
        return false;
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (j5f.h(J(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) << 1) + 1] == null) {
            return;
        }
        wte.g();
    }

    public final j2a m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        j2a j2aVar = (j2a) objArr[i2];
        if (j2aVar != null) {
            return j2aVar;
        }
        j2a a = f59.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final boolean n(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb7.n(int, java.lang.Object):boolean");
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return n(i, obj);
        }
        if ((i3 & i4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean q(int i, int i2, Object obj) {
        if (j5f.f(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final void r(java.lang.Object r8, int r9, java.lang.Object r10, defpackage.mb4 r11, defpackage.bh0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb7.r(java.lang.Object, int, java.lang.Object, mb4, bh0):void");
    }

    public final void s(int i, Object obj, Object obj2) {
        if (!n(i, obj2)) {
            return;
        }
        long J = J(i) & 1048575;
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj2, J);
        if (object != null) {
            j2a m = m(i);
            if (!n(i, obj)) {
                if (!p(object)) {
                    unsafe.putObject(obj, J, object);
                } else {
                    b05 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                b05 a2 = m.a();
                m.b(a2, object2);
                unsafe.putObject(obj, J, a2);
                object2 = a2;
            }
            m.b(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2);
    }

    public final void t(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (!q(i2, i, obj2)) {
            return;
        }
        long J = J(i) & 1048575;
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj2, J);
        if (object != null) {
            j2a m = m(i);
            if (!q(i2, i, obj)) {
                if (!p(object)) {
                    unsafe.putObject(obj, J, object);
                } else {
                    b05 a = m.a();
                    m.b(a, object);
                    unsafe.putObject(obj, J, a);
                }
                H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                b05 a2 = m.a();
                m.b(a2, object2);
                unsafe.putObject(obj, J, a2);
                object2 = a2;
            }
            m.b(object2, object);
            return;
        }
        throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
    }

    public final Object u(int i, Object obj) {
        j2a m = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        b05 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }

    public final Object v(int i, int i2, Object obj) {
        j2a m = m(i2);
        if (!q(i, i2, obj)) {
            return m.a();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        b05 a = m.a();
        if (object != null) {
            m.b(a, object);
        }
        return a;
    }
}
