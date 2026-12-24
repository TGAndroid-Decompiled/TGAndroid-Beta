package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class z1f implements p3f {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final ike e;
    public final int[] f;
    public final int g;
    public final int h;
    public final s7d i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public z1f(int[] iArr, Object[] objArr, int i, int i2, ike ikeVar, int[] iArr2, int i3, int i4, s7d s7dVar, dwd dwdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = s7dVar;
        this.e = ikeVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof sue) {
            return ((sue) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) b8f.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & 255;
    }

    public static long t(long j2, Object obj) {
        return ((Long) b8f.g(obj, j2)).longValue();
    }

    public static Field z(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder l = xyb.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString(), e);
        }
    }

    @Override
    public final void a(Object obj, vld vldVar) {
        int i;
        int i2;
        z1f z1fVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = z1fVar.a;
            if (i4 < iArr.length) {
                int s = z1fVar.s(i4);
                int r = r(s);
                int i7 = iArr[i4];
                Unsafe unsafe = k;
                if (r <= 17) {
                    int i8 = iArr[i4 + 2];
                    int i9 = i8 & i3;
                    if (i9 != i6) {
                        if (i9 == i3) {
                            i5 = 0;
                        } else {
                            i5 = unsafe.getInt(obj, i9);
                        }
                        i6 = i9;
                    }
                    i = 1 << (i8 >>> 20);
                } else {
                    i = 0;
                }
                long j2 = s & i3;
                switch (r) {
                    case 0:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            ((soe) vldVar.b).h(i7, Double.doubleToRawLongBits(b8f.c.k(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            ((soe) vldVar.b).f(i7, Float.floatToRawIntBits(b8f.c.p(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            ((soe) vldVar.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            ((soe) vldVar.b).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            ((soe) vldVar.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            ((soe) vldVar.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            ((soe) vldVar.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            byte x = b8f.c.x(obj, j2);
                            soe soeVar = (soe) vldVar.b;
                            soeVar.o(i7 << 3);
                            int i10 = soeVar.d;
                            try {
                                int i11 = i10 + 1;
                                try {
                                    soeVar.b[i10] = x;
                                    soeVar.d = i11;
                                    break;
                                } catch (IndexOutOfBoundsException e) {
                                    e = e;
                                    i10 = i11;
                                    throw new np2(i10, soeVar.c, 1, e);
                                }
                            } catch (IndexOutOfBoundsException e2) {
                                e = e2;
                            }
                        } else {
                            continue;
                        }
                    case 8:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            Object object = unsafe.getObject(obj, j2);
                            if (object instanceof String) {
                                ((soe) vldVar.b).l(i7, (String) object);
                                break;
                            } else {
                                ((soe) vldVar.b).e(i7, (pne) object);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            vldVar.j(i7, unsafe.getObject(obj, j2), z1fVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            ((soe) vldVar.b).e(i7, (pne) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            ((soe) vldVar.b).n(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            ((soe) vldVar.b).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            ((soe) vldVar.b).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            ((soe) vldVar.b).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            int i12 = unsafe.getInt(obj, j2);
                            ((soe) vldVar.b).n(i7, (i12 << 1) ^ (i12 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            long j3 = unsafe.getLong(obj, j2);
                            ((soe) vldVar.b).p(i7, (j3 << 1) ^ (j3 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (z1fVar.l(obj, i4, i6, i5, i)) {
                            vldVar.g(i7, unsafe.getObject(obj, j2), z1fVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        d4f.q(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, false);
                        break;
                    case 19:
                        d4f.u(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, false);
                        break;
                    case 20:
                        d4f.w(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, false);
                        break;
                    case 21:
                        d4f.d(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, false);
                        break;
                    case 22:
                        d4f.v(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, false);
                        break;
                    case 23:
                        d4f.t(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, false);
                        break;
                    case 24:
                        d4f.s(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, false);
                        break;
                    case 25:
                        d4f.p(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, false);
                        break;
                    case 26:
                        int i13 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j2);
                        s7d s7dVar = d4f.a;
                        if (list != null && !list.isEmpty()) {
                            soe soeVar2 = (soe) vldVar.b;
                            if (list instanceof wxe) {
                                wxe wxeVar = (wxe) list;
                                for (int i14 = 0; i14 < list.size(); i14++) {
                                    Object zza = wxeVar.zza();
                                    if (zza instanceof String) {
                                        soeVar2.l(i13, (String) zza);
                                    } else {
                                        soeVar2.e(i13, (pne) zza);
                                    }
                                }
                                break;
                            } else {
                                for (int i15 = 0; i15 < list.size(); i15++) {
                                    soeVar2.l(i13, (String) list.get(i15));
                                }
                                break;
                            }
                        }
                        break;
                    case 27:
                        int i16 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j2);
                        p3f v = z1fVar.v(i4);
                        s7d s7dVar2 = d4f.a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                vldVar.j(i16, list2.get(i17), v);
                            }
                            break;
                        }
                        break;
                    case 28:
                        int i18 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j2);
                        s7d s7dVar3 = d4f.a;
                        if (list3 != null && !list3.isEmpty()) {
                            vldVar.getClass();
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                ((soe) vldVar.b).e(i18, (pne) list3.get(i19));
                            }
                            break;
                        }
                        break;
                    case 29:
                        d4f.c(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, false);
                        break;
                    case 30:
                        d4f.r(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, false);
                        break;
                    case 31:
                        d4f.x(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, false);
                        break;
                    case 32:
                        d4f.y(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, false);
                        break;
                    case 33:
                        d4f.a(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, false);
                        break;
                    case 34:
                        d4f.b(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, false);
                        break;
                    case 35:
                        d4f.q(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, true);
                        break;
                    case 36:
                        d4f.u(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, true);
                        break;
                    case 37:
                        d4f.w(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, true);
                        break;
                    case 38:
                        d4f.d(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, true);
                        break;
                    case 39:
                        d4f.v(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, true);
                        break;
                    case 40:
                        d4f.t(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, true);
                        break;
                    case 41:
                        d4f.s(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, true);
                        break;
                    case 42:
                        d4f.p(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, true);
                        break;
                    case 43:
                        d4f.c(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, true);
                        break;
                    case 44:
                        d4f.r(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, true);
                        break;
                    case 45:
                        d4f.x(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, true);
                        break;
                    case 46:
                        d4f.y(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, true);
                        break;
                    case 47:
                        d4f.a(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, true);
                        break;
                    case 48:
                        d4f.b(iArr[i4], (List) unsafe.getObject(obj, j2), vldVar, true);
                        break;
                    case 49:
                        int i20 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j2);
                        p3f v2 = z1fVar.v(i4);
                        s7d s7dVar4 = d4f.a;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                vldVar.g(i20, list4.get(i21), v2);
                            }
                            break;
                        }
                        break;
                    case 50:
                        if (unsafe.getObject(obj, j2) != null) {
                            z1fVar.w(i4).getClass();
                            w5c.o();
                            return;
                        }
                        break;
                    case 51:
                        if (z1fVar.n(i7, i4, obj)) {
                            ((soe) vldVar.b).h(i7, Double.doubleToRawLongBits(((Double) b8f.g(obj, j2)).doubleValue()));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (z1fVar.n(i7, i4, obj)) {
                            ((soe) vldVar.b).f(i7, Float.floatToRawIntBits(((Float) b8f.g(obj, j2)).floatValue()));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (z1fVar.n(i7, i4, obj)) {
                            ((soe) vldVar.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (z1fVar.n(i7, i4, obj)) {
                            ((soe) vldVar.b).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (z1fVar.n(i7, i4, obj)) {
                            ((soe) vldVar.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (z1fVar.n(i7, i4, obj)) {
                            ((soe) vldVar.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (z1fVar.n(i7, i4, obj)) {
                            ((soe) vldVar.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (z1fVar.n(i7, i4, obj)) {
                            byte booleanValue = ((Boolean) b8f.g(obj, j2)).booleanValue();
                            soe soeVar3 = (soe) vldVar.b;
                            soeVar3.o(i7 << 3);
                            int i22 = soeVar3.d;
                            try {
                                i2 = i22 + 1;
                            } catch (IndexOutOfBoundsException e3) {
                                e = e3;
                            }
                            try {
                                soeVar3.b[i22] = booleanValue;
                                soeVar3.d = i2;
                                break;
                            } catch (IndexOutOfBoundsException e4) {
                                e = e4;
                                i22 = i2;
                                throw new np2(i22, soeVar3.c, 1, e);
                            }
                        } else {
                            continue;
                        }
                    case 59:
                        if (z1fVar.n(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j2);
                            if (object2 instanceof String) {
                                ((soe) vldVar.b).l(i7, (String) object2);
                                break;
                            } else {
                                ((soe) vldVar.b).e(i7, (pne) object2);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (z1fVar.n(i7, i4, obj)) {
                            vldVar.j(i7, unsafe.getObject(obj, j2), z1fVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (z1fVar.n(i7, i4, obj)) {
                            ((soe) vldVar.b).e(i7, (pne) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (z1fVar.n(i7, i4, obj)) {
                            ((soe) vldVar.b).n(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (z1fVar.n(i7, i4, obj)) {
                            ((soe) vldVar.b).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (z1fVar.n(i7, i4, obj)) {
                            ((soe) vldVar.b).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (z1fVar.n(i7, i4, obj)) {
                            ((soe) vldVar.b).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (z1fVar.n(i7, i4, obj)) {
                            int p = p(j2, obj);
                            ((soe) vldVar.b).n(i7, (p << 1) ^ (p >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (z1fVar.n(i7, i4, obj)) {
                            long t = t(j2, obj);
                            ((soe) vldVar.b).p(i7, (t << 1) ^ (t >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (z1fVar.n(i7, i4, obj)) {
                            vldVar.g(i7, unsafe.getObject(obj, j2), z1fVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                }
                i4 += 3;
                i3 = 1048575;
                z1fVar = this;
            } else {
                ((sue) obj).zzc.d(vldVar);
                return;
            }
        }
    }

    @Override
    public final void b(Object obj, byte[] bArr, int i, int i2, pz6 pz6Var) {
        o(obj, bArr, i, i2, 0, pz6Var);
    }

    @Override
    public final boolean c(sue sueVar, sue sueVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(sueVar, sueVar2, i)) {
                            break;
                        } else {
                            mvc mvcVar = b8f.c;
                            if (Double.doubleToLongBits(mvcVar.k(sueVar, j2)) != Double.doubleToLongBits(mvcVar.k(sueVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(sueVar, sueVar2, i)) {
                            break;
                        } else {
                            mvc mvcVar2 = b8f.c;
                            if (Float.floatToIntBits(mvcVar2.p(sueVar, j2)) != Float.floatToIntBits(mvcVar2.p(sueVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(sueVar, sueVar2, i) && b8f.f(sueVar, j2) == b8f.f(sueVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(sueVar, sueVar2, i) && b8f.f(sueVar, j2) == b8f.f(sueVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(sueVar, sueVar2, i) && b8f.e(sueVar, j2) == b8f.e(sueVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(sueVar, sueVar2, i) && b8f.f(sueVar, j2) == b8f.f(sueVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(sueVar, sueVar2, i) && b8f.e(sueVar, j2) == b8f.e(sueVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(sueVar, sueVar2, i)) {
                            break;
                        } else {
                            mvc mvcVar3 = b8f.c;
                            if (mvcVar3.x(sueVar, j2) != mvcVar3.x(sueVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(sueVar, sueVar2, i) && d4f.e(b8f.g(sueVar, j2), b8f.g(sueVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(sueVar, sueVar2, i) && d4f.e(b8f.g(sueVar, j2), b8f.g(sueVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(sueVar, sueVar2, i) && d4f.e(b8f.g(sueVar, j2), b8f.g(sueVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(sueVar, sueVar2, i) && b8f.e(sueVar, j2) == b8f.e(sueVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(sueVar, sueVar2, i) && b8f.e(sueVar, j2) == b8f.e(sueVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(sueVar, sueVar2, i) && b8f.e(sueVar, j2) == b8f.e(sueVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(sueVar, sueVar2, i) && b8f.f(sueVar, j2) == b8f.f(sueVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(sueVar, sueVar2, i) && b8f.e(sueVar, j2) == b8f.e(sueVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(sueVar, sueVar2, i) && b8f.f(sueVar, j2) == b8f.f(sueVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(sueVar, sueVar2, i) && d4f.e(b8f.g(sueVar, j2), b8f.g(sueVar2, j2))) {
                            continue;
                            i += 3;
                        }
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
                        e = d4f.e(b8f.g(sueVar, j2), b8f.g(sueVar2, j2));
                        break;
                    case 50:
                        e = d4f.e(b8f.g(sueVar, j2), b8f.g(sueVar2, j2));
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
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j3 = iArr[i + 2] & 1048575;
                        if (b8f.e(sueVar, j3) == b8f.e(sueVar2, j3) && d4f.e(b8f.g(sueVar, j2), b8f.g(sueVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        i += 3;
                }
                if (e) {
                    i += 3;
                }
            } else if (sueVar.zzc.equals(sueVar2.zzc)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int d(defpackage.sue r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z1f.d(sue):int");
    }

    @Override
    public final boolean e(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.g) {
            int i7 = this.f[i5];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int s = s(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = k.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i4;
                i = i10;
            } else {
                int i12 = i4;
                i = i6;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & s) == 0 || l(obj, i2, i, i3, i11)) {
                int r = r(s);
                if (r != 9 && r != 17) {
                    if (r != 27) {
                        if (r != 60 && r != 68) {
                            if (r != 49) {
                                if (r == 50 && !((f0f) b8f.g(obj, s & 1048575)).isEmpty()) {
                                    w(i2).getClass();
                                    w5c.o();
                                    return false;
                                }
                            }
                        } else if (n(i8, i2, obj) && !v(i2).e(b8f.g(obj, s & 1048575))) {
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) b8f.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        p3f v = v(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (v.e(list.get(i13))) {
                            }
                        }
                        continue;
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else {
                    if (l(obj, i2, i, i3, i11) && !v(i2).e(b8f.g(obj, s & 1048575))) {
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final int f(defpackage.sue r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z1f.f(sue):int");
    }

    public final void g(int i, Object obj, Object obj2) {
        if (!k(i, obj2)) {
            return;
        }
        long s = s(i) & 1048575;
        Unsafe unsafe = k;
        Object object = unsafe.getObject(obj2, s);
        if (object != null) {
            p3f v = v(i);
            if (!k(i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    sue zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                sue zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        uod.f(this.a[i], obj2);
    }

    public final void h(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (!n(i2, i, obj2)) {
            return;
        }
        long s = s(i) & 1048575;
        Unsafe unsafe = k;
        Object object = unsafe.getObject(obj2, s);
        if (object != null) {
            p3f v = v(i);
            if (!n(i2, i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    sue zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                b8f.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                sue zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        uod.f(iArr[i], obj2);
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        b8f.h(obj, j2, b8f.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(sue sueVar, sue sueVar2, int i) {
        if (k(i, sueVar) == k(i, sueVar2)) {
            return true;
        }
        return false;
    }

    public final boolean k(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z1f.k(int, java.lang.Object):boolean");
    }

    public final boolean l(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return k(i, obj);
        }
        if ((i3 & i4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean n(int i, int i2, Object obj) {
        if (b8f.e(obj, this.a[i2 + 2] & 1048575) == i) {
            return true;
        }
        return false;
    }

    public final int o(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, defpackage.pz6 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z1f.o(java.lang.Object, byte[], int, int, int, pz6):int");
    }

    public final int q(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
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

    public final int s(int i) {
        return this.a[i + 1];
    }

    public final oje u(int i) {
        return (oje) this.b[((i / 3) << 1) + 1];
    }

    public final p3f v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        p3f p3fVar = (p3f) objArr[i2];
        if (p3fVar != null) {
            return p3fVar;
        }
        p3f a = x2f.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        p3f v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        sue zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        p3f v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        sue zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override
    public final sue zze() {
        return (sue) ((sue) this.e).d(4);
    }

    @Override
    public final void zzf(Object obj) {
        if (m(obj)) {
            if (obj instanceof sue) {
                sue sueVar = (sue) obj;
                sueVar.l();
                sueVar.zza = 0;
                sueVar.j();
            }
            int i = 0;
            while (true) {
                int[] iArr = this.a;
                if (i < iArr.length) {
                    int s = s(i);
                    int i2 = 1048575 & s;
                    int r = r(s);
                    long j2 = i2;
                    Unsafe unsafe = k;
                    if (r != 9) {
                        if (r != 60 && r != 68) {
                            switch (r) {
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
                                    ske skeVar = (ske) ((qve) b8f.g(obj, j2));
                                    if (!skeVar.a) {
                                        break;
                                    } else {
                                        skeVar.a = false;
                                        break;
                                    }
                                case 50:
                                    Object object = unsafe.getObject(obj, j2);
                                    if (object == null) {
                                        break;
                                    } else {
                                        ((f0f) object).a = false;
                                        unsafe.putObject(obj, j2, object);
                                        break;
                                    }
                            }
                        } else if (n(iArr[i], i, obj)) {
                            v(i).zzf(unsafe.getObject(obj, j2));
                        }
                        i += 3;
                    }
                    if (k(i, obj)) {
                        v(i).zzf(unsafe.getObject(obj, j2));
                    }
                    i += 3;
                } else {
                    this.i.getClass();
                    w6f w6fVar = ((sue) obj).zzc;
                    if (w6fVar.e) {
                        w6fVar.e = false;
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override
    public final void zzg(Object obj, Object obj2) {
        Object obj3;
        if (m(obj)) {
            obj2.getClass();
            int i = 0;
            while (true) {
                int[] iArr = this.a;
                if (i < iArr.length) {
                    int s = s(i);
                    int i2 = s & 1048575;
                    int r = r(s);
                    int i3 = iArr[i];
                    long j2 = i2;
                    switch (r) {
                        case 0:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                mvc mvcVar = b8f.c;
                                mvcVar.v(obj3, j2, mvcVar.k(obj2, j2));
                                i(i, obj3);
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                mvc mvcVar2 = b8f.c;
                                mvcVar2.w(obj3, j2, mvcVar2.p(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                b8f.c.a.putLong(obj3, j2, b8f.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                b8f.c.a.putLong(obj3, j2, b8f.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                b8f.h(obj3, j2, b8f.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                b8f.c.a.putLong(obj3, j2, b8f.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                b8f.h(obj3, j2, b8f.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                mvc mvcVar3 = b8f.c;
                                mvcVar3.s(obj3, j2, mvcVar3.x(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                b8f.i(obj3, j2, b8f.g(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 9:
                            obj3 = obj;
                            g(i, obj3, obj2);
                            continue;
                            i += 3;
                            obj = obj3;
                        case 10:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                b8f.i(obj3, j2, b8f.g(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                b8f.h(obj3, j2, b8f.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                b8f.h(obj3, j2, b8f.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                b8f.h(obj3, j2, b8f.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                b8f.c.a.putLong(obj3, j2, b8f.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                b8f.h(obj3, j2, b8f.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 16:
                            if (k(i, obj2)) {
                                obj3 = obj;
                                b8f.c.a.putLong(obj3, j2, b8f.f(obj2, j2));
                                i(i, obj3);
                                continue;
                                i += 3;
                                obj = obj3;
                            }
                            break;
                        case 17:
                            g(i, obj, obj2);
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
                            qve qveVar = (qve) b8f.g(obj, j2);
                            qve qveVar2 = (qve) b8f.g(obj2, j2);
                            int size = qveVar.size();
                            int size2 = qveVar2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((ske) qveVar).a) {
                                    qveVar = qveVar.zzd(size2 + size);
                                }
                                qveVar.addAll(qveVar2);
                            }
                            if (size > 0) {
                                qveVar2 = qveVar;
                            }
                            b8f.i(obj, j2, qveVar2);
                            break;
                        case 50:
                            s7d s7dVar = d4f.a;
                            b8f.i(obj, j2, dwd.b(b8f.g(obj, j2), b8f.g(obj2, j2)));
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
                            if (n(i3, i, obj2)) {
                                b8f.i(obj, j2, b8f.g(obj2, j2));
                                b8f.h(obj, iArr[i + 2] & 1048575, i3);
                                break;
                            }
                            break;
                        case 60:
                            h(i, obj, obj2);
                            break;
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                            if (n(i3, i, obj2)) {
                                b8f.i(obj, j2, b8f.g(obj2, j2));
                                b8f.h(obj, iArr[i + 2] & 1048575, i3);
                                break;
                            }
                            break;
                        case 68:
                            h(i, obj, obj2);
                            break;
                    }
                    obj3 = obj;
                    i += 3;
                    obj = obj3;
                } else {
                    d4f.o(obj, obj2);
                    return;
                }
            }
        } else {
            wo6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }
}
