package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class yge implements oie {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final ezd e;
    public final int[] f;
    public final int g;
    public final int h;
    public final odd i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public yge(int[] iArr, Object[] objArr, int i, int i2, ezd ezdVar, int[] iArr2, int i3, int i4, odd oddVar, wjd wjdVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = oddVar;
        this.e = ezdVar;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof p9e) {
            return ((p9e) obj).m();
        }
        return true;
    }

    public static int p(long j2, Object obj) {
        return ((Integer) bne.g(obj, j2)).intValue();
    }

    public static int r(int i) {
        return (i >>> 20) & 255;
    }

    public static long t(long j2, Object obj) {
        return ((Long) bne.g(obj, j2)).longValue();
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
            StringBuilder l = mqb.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString(), e);
        }
    }

    @Override
    public final void a(Object obj, byte[] bArr, int i, int i2, um6 um6Var) {
        o(obj, bArr, i, i2, 0, um6Var);
    }

    @Override
    public final boolean b(p9e p9eVar, p9e p9eVar2) {
        boolean e;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int s = s(i);
                long j2 = s & 1048575;
                switch (r(s)) {
                    case 0:
                        if (!j(p9eVar, p9eVar2, i)) {
                            break;
                        } else {
                            tcc tccVar = bne.c;
                            if (Double.doubleToLongBits(tccVar.k(p9eVar, j2)) != Double.doubleToLongBits(tccVar.k(p9eVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 1:
                        if (!j(p9eVar, p9eVar2, i)) {
                            break;
                        } else {
                            tcc tccVar2 = bne.c;
                            if (Float.floatToIntBits(tccVar2.p(p9eVar, j2)) != Float.floatToIntBits(tccVar2.p(p9eVar2, j2))) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 2:
                        if (j(p9eVar, p9eVar2, i) && bne.f(p9eVar, j2) == bne.f(p9eVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (j(p9eVar, p9eVar2, i) && bne.f(p9eVar, j2) == bne.f(p9eVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (j(p9eVar, p9eVar2, i) && bne.e(p9eVar, j2) == bne.e(p9eVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (j(p9eVar, p9eVar2, i) && bne.f(p9eVar, j2) == bne.f(p9eVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (j(p9eVar, p9eVar2, i) && bne.e(p9eVar, j2) == bne.e(p9eVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (!j(p9eVar, p9eVar2, i)) {
                            break;
                        } else {
                            tcc tccVar3 = bne.c;
                            if (tccVar3.x(p9eVar, j2) != tccVar3.x(p9eVar2, j2)) {
                                break;
                            } else {
                                continue;
                                i += 3;
                            }
                        }
                    case 8:
                        if (j(p9eVar, p9eVar2, i) && cje.e(bne.g(p9eVar, j2), bne.g(p9eVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (j(p9eVar, p9eVar2, i) && cje.e(bne.g(p9eVar, j2), bne.g(p9eVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (j(p9eVar, p9eVar2, i) && cje.e(bne.g(p9eVar, j2), bne.g(p9eVar2, j2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (j(p9eVar, p9eVar2, i) && bne.e(p9eVar, j2) == bne.e(p9eVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (j(p9eVar, p9eVar2, i) && bne.e(p9eVar, j2) == bne.e(p9eVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (j(p9eVar, p9eVar2, i) && bne.e(p9eVar, j2) == bne.e(p9eVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (j(p9eVar, p9eVar2, i) && bne.f(p9eVar, j2) == bne.f(p9eVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (j(p9eVar, p9eVar2, i) && bne.e(p9eVar, j2) == bne.e(p9eVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (j(p9eVar, p9eVar2, i) && bne.f(p9eVar, j2) == bne.f(p9eVar2, j2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (j(p9eVar, p9eVar2, i) && cje.e(bne.g(p9eVar, j2), bne.g(p9eVar2, j2))) {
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
                        e = cje.e(bne.g(p9eVar, j2), bne.g(p9eVar2, j2));
                        break;
                    case 50:
                        e = cje.e(bne.g(p9eVar, j2), bne.g(p9eVar2, j2));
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
                        if (bne.e(p9eVar, j3) == bne.e(p9eVar2, j3) && cje.e(bne.g(p9eVar, j2), bne.g(p9eVar2, j2))) {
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
            } else if (p9eVar.zzc.equals(p9eVar2.zzc)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final int c(defpackage.p9e r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yge.c(p9e):int");
    }

    @Override
    public final boolean d(Object obj) {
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
                                if (r == 50 && !((efe) bne.g(obj, s & 1048575)).isEmpty()) {
                                    w(i2).getClass();
                                    wtb.o();
                                    return false;
                                }
                            }
                        } else if (n(i8, i2, obj) && !v(i2).d(bne.g(obj, s & 1048575))) {
                        }
                        i5++;
                        i6 = i;
                        i4 = i3;
                    }
                    List list = (List) bne.g(obj, s & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        oie v = v(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (v.d(list.get(i13))) {
                            }
                        }
                        continue;
                    }
                    i5++;
                    i6 = i;
                    i4 = i3;
                } else {
                    if (l(obj, i2, i, i3, i11) && !v(i2).d(bne.g(obj, s & 1048575))) {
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
    public final int e(defpackage.p9e r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yge.e(p9e):int");
    }

    @Override
    public final void f(Object obj, ltd ltdVar) {
        int i;
        int i2;
        yge ygeVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = ygeVar.a;
            if (i4 < iArr.length) {
                int s = ygeVar.s(i4);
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
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            ((p3e) ltdVar.a).h(i7, Double.doubleToRawLongBits(bne.c.k(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            ((p3e) ltdVar.a).f(i7, Float.floatToRawIntBits(bne.c.p(obj, j2)));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            ((p3e) ltdVar.a).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            ((p3e) ltdVar.a).p(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            ((p3e) ltdVar.a).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            ((p3e) ltdVar.a).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            ((p3e) ltdVar.a).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            byte x = bne.c.x(obj, j2);
                            p3e p3eVar = (p3e) ltdVar.a;
                            p3eVar.o(i7 << 3);
                            int i10 = p3eVar.d;
                            try {
                                int i11 = i10 + 1;
                                try {
                                    p3eVar.b[i10] = x;
                                    p3eVar.d = i11;
                                    break;
                                } catch (IndexOutOfBoundsException e) {
                                    e = e;
                                    i10 = i11;
                                    throw new fl2(i10, p3eVar.c, 1, e);
                                }
                            } catch (IndexOutOfBoundsException e2) {
                                e = e2;
                            }
                        } else {
                            continue;
                        }
                    case 8:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            Object object = unsafe.getObject(obj, j2);
                            if (object instanceof String) {
                                ((p3e) ltdVar.a).l(i7, (String) object);
                                break;
                            } else {
                                ((p3e) ltdVar.a).e(i7, (m2e) object);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            ltdVar.h(i7, unsafe.getObject(obj, j2), ygeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            ((p3e) ltdVar.a).e(i7, (m2e) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            ((p3e) ltdVar.a).n(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            ((p3e) ltdVar.a).j(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            ((p3e) ltdVar.a).f(i7, unsafe.getInt(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            ((p3e) ltdVar.a).h(i7, unsafe.getLong(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            int i12 = unsafe.getInt(obj, j2);
                            ((p3e) ltdVar.a).n(i7, (i12 << 1) ^ (i12 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            long j3 = unsafe.getLong(obj, j2);
                            ((p3e) ltdVar.a).p(i7, (j3 << 1) ^ (j3 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (ygeVar.l(obj, i4, i6, i5, i)) {
                            ltdVar.f(i7, unsafe.getObject(obj, j2), ygeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        cje.q(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, false);
                        break;
                    case 19:
                        cje.u(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, false);
                        break;
                    case 20:
                        cje.w(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, false);
                        break;
                    case 21:
                        cje.d(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, false);
                        break;
                    case 22:
                        cje.v(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, false);
                        break;
                    case 23:
                        cje.t(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, false);
                        break;
                    case 24:
                        cje.s(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, false);
                        break;
                    case 25:
                        cje.p(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, false);
                        break;
                    case 26:
                        int i13 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j2);
                        odd oddVar = cje.a;
                        if (list != null && !list.isEmpty()) {
                            p3e p3eVar2 = (p3e) ltdVar.a;
                            if (list instanceof tce) {
                                tce tceVar = (tce) list;
                                for (int i14 = 0; i14 < list.size(); i14++) {
                                    Object zza = tceVar.zza();
                                    if (zza instanceof String) {
                                        p3eVar2.l(i13, (String) zza);
                                    } else {
                                        p3eVar2.e(i13, (m2e) zza);
                                    }
                                }
                                break;
                            } else {
                                for (int i15 = 0; i15 < list.size(); i15++) {
                                    p3eVar2.l(i13, (String) list.get(i15));
                                }
                                break;
                            }
                        }
                        break;
                    case 27:
                        int i16 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j2);
                        oie v = ygeVar.v(i4);
                        odd oddVar2 = cje.a;
                        if (list2 != null && !list2.isEmpty()) {
                            for (int i17 = 0; i17 < list2.size(); i17++) {
                                ltdVar.h(i16, list2.get(i17), v);
                            }
                            break;
                        }
                        break;
                    case 28:
                        int i18 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j2);
                        odd oddVar3 = cje.a;
                        if (list3 != null && !list3.isEmpty()) {
                            ltdVar.getClass();
                            for (int i19 = 0; i19 < list3.size(); i19++) {
                                ((p3e) ltdVar.a).e(i18, (m2e) list3.get(i19));
                            }
                            break;
                        }
                        break;
                    case 29:
                        cje.c(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, false);
                        break;
                    case 30:
                        cje.r(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, false);
                        break;
                    case 31:
                        cje.x(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, false);
                        break;
                    case 32:
                        cje.y(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, false);
                        break;
                    case 33:
                        cje.a(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, false);
                        break;
                    case 34:
                        cje.b(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, false);
                        break;
                    case 35:
                        cje.q(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, true);
                        break;
                    case 36:
                        cje.u(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, true);
                        break;
                    case 37:
                        cje.w(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, true);
                        break;
                    case 38:
                        cje.d(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, true);
                        break;
                    case 39:
                        cje.v(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, true);
                        break;
                    case 40:
                        cje.t(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, true);
                        break;
                    case 41:
                        cje.s(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, true);
                        break;
                    case 42:
                        cje.p(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, true);
                        break;
                    case 43:
                        cje.c(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, true);
                        break;
                    case 44:
                        cje.r(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, true);
                        break;
                    case 45:
                        cje.x(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, true);
                        break;
                    case 46:
                        cje.y(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, true);
                        break;
                    case 47:
                        cje.a(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, true);
                        break;
                    case 48:
                        cje.b(iArr[i4], (List) unsafe.getObject(obj, j2), ltdVar, true);
                        break;
                    case 49:
                        int i20 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j2);
                        oie v2 = ygeVar.v(i4);
                        odd oddVar4 = cje.a;
                        if (list4 != null && !list4.isEmpty()) {
                            for (int i21 = 0; i21 < list4.size(); i21++) {
                                ltdVar.f(i20, list4.get(i21), v2);
                            }
                            break;
                        }
                        break;
                    case 50:
                        if (unsafe.getObject(obj, j2) != null) {
                            ygeVar.w(i4).getClass();
                            wtb.o();
                            return;
                        }
                        break;
                    case 51:
                        if (ygeVar.n(i7, i4, obj)) {
                            ((p3e) ltdVar.a).h(i7, Double.doubleToRawLongBits(((Double) bne.g(obj, j2)).doubleValue()));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (ygeVar.n(i7, i4, obj)) {
                            ((p3e) ltdVar.a).f(i7, Float.floatToRawIntBits(((Float) bne.g(obj, j2)).floatValue()));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (ygeVar.n(i7, i4, obj)) {
                            ((p3e) ltdVar.a).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (ygeVar.n(i7, i4, obj)) {
                            ((p3e) ltdVar.a).p(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (ygeVar.n(i7, i4, obj)) {
                            ((p3e) ltdVar.a).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (ygeVar.n(i7, i4, obj)) {
                            ((p3e) ltdVar.a).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (ygeVar.n(i7, i4, obj)) {
                            ((p3e) ltdVar.a).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (ygeVar.n(i7, i4, obj)) {
                            byte booleanValue = ((Boolean) bne.g(obj, j2)).booleanValue();
                            p3e p3eVar3 = (p3e) ltdVar.a;
                            p3eVar3.o(i7 << 3);
                            int i22 = p3eVar3.d;
                            try {
                                i2 = i22 + 1;
                            } catch (IndexOutOfBoundsException e3) {
                                e = e3;
                            }
                            try {
                                p3eVar3.b[i22] = booleanValue;
                                p3eVar3.d = i2;
                                break;
                            } catch (IndexOutOfBoundsException e4) {
                                e = e4;
                                i22 = i2;
                                throw new fl2(i22, p3eVar3.c, 1, e);
                            }
                        } else {
                            continue;
                        }
                    case 59:
                        if (ygeVar.n(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j2);
                            if (object2 instanceof String) {
                                ((p3e) ltdVar.a).l(i7, (String) object2);
                                break;
                            } else {
                                ((p3e) ltdVar.a).e(i7, (m2e) object2);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (ygeVar.n(i7, i4, obj)) {
                            ltdVar.h(i7, unsafe.getObject(obj, j2), ygeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (ygeVar.n(i7, i4, obj)) {
                            ((p3e) ltdVar.a).e(i7, (m2e) unsafe.getObject(obj, j2));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (ygeVar.n(i7, i4, obj)) {
                            ((p3e) ltdVar.a).n(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (ygeVar.n(i7, i4, obj)) {
                            ((p3e) ltdVar.a).j(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (ygeVar.n(i7, i4, obj)) {
                            ((p3e) ltdVar.a).f(i7, p(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (ygeVar.n(i7, i4, obj)) {
                            ((p3e) ltdVar.a).h(i7, t(j2, obj));
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (ygeVar.n(i7, i4, obj)) {
                            int p = p(j2, obj);
                            ((p3e) ltdVar.a).n(i7, (p << 1) ^ (p >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (ygeVar.n(i7, i4, obj)) {
                            long t = t(j2, obj);
                            ((p3e) ltdVar.a).p(i7, (t << 1) ^ (t >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (ygeVar.n(i7, i4, obj)) {
                            ltdVar.f(i7, unsafe.getObject(obj, j2), ygeVar.v(i4));
                            break;
                        } else {
                            break;
                        }
                }
                i4 += 3;
                i3 = 1048575;
                ygeVar = this;
            } else {
                ((p9e) obj).zzc.d(ltdVar);
                return;
            }
        }
    }

    public final void g(int i, Object obj, Object obj2) {
        if (!k(i, obj2)) {
            return;
        }
        long s = s(i) & 1048575;
        Unsafe unsafe = k;
        Object object = unsafe.getObject(obj2, s);
        if (object != null) {
            oie v = v(i);
            if (!k(i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    p9e zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                i(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                p9e zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        wtb.i(a2f.d("Source subfield ", this.a[i], " is present but null: ", obj2.toString()));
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
            oie v = v(i);
            if (!n(i2, i, obj)) {
                if (!m(object)) {
                    unsafe.putObject(obj, s, object);
                } else {
                    p9e zze = v.zze();
                    v.zzg(zze, object);
                    unsafe.putObject(obj, s, zze);
                }
                bne.h(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, s);
            if (!m(object2)) {
                p9e zze2 = v.zze();
                v.zzg(zze2, object2);
                unsafe.putObject(obj, s, zze2);
                object2 = zze2;
            }
            v.zzg(object2, object);
            return;
        }
        wtb.i(a2f.d("Source subfield ", iArr[i], " is present but null: ", obj2.toString()));
    }

    public final void i(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        bne.h(obj, j2, bne.e(obj, j2) | (1 << (i2 >>> 20)));
    }

    public final boolean j(p9e p9eVar, p9e p9eVar2, int i) {
        if (k(i, p9eVar) == k(i, p9eVar2)) {
            return true;
        }
        return false;
    }

    public final boolean k(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yge.k(int, java.lang.Object):boolean");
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
        if (bne.e(obj, this.a[i2 + 2] & 1048575) == i) {
            return true;
        }
        return false;
    }

    public final int o(java.lang.Object r38, byte[] r39, int r40, int r41, int r42, defpackage.um6 r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yge.o(java.lang.Object, byte[], int, int, int, um6):int");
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

    public final lyd u(int i) {
        return (lyd) this.b[((i / 3) << 1) + 1];
    }

    public final oie v(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        oie oieVar = (oie) objArr[i2];
        if (oieVar != null) {
            return oieVar;
        }
        oie a = whe.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final Object w(int i) {
        return this.b[(i / 3) << 1];
    }

    public final Object x(int i, Object obj) {
        oie v = v(i);
        int s = s(i) & 1048575;
        if (!k(i, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s);
        if (m(object)) {
            return object;
        }
        p9e zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    public final Object y(int i, int i2, Object obj) {
        oie v = v(i2);
        if (!n(i, i2, obj)) {
            return v.zze();
        }
        Object object = k.getObject(obj, s(i2) & 1048575);
        if (m(object)) {
            return object;
        }
        p9e zze = v.zze();
        if (object != null) {
            v.zzg(zze, object);
        }
        return zze;
    }

    @Override
    public final p9e zze() {
        return (p9e) ((p9e) this.e).d(4);
    }

    @Override
    public final void zzf(Object obj) {
        if (m(obj)) {
            if (obj instanceof p9e) {
                p9e p9eVar = (p9e) obj;
                p9eVar.l();
                p9eVar.zza = 0;
                p9eVar.j();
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
                                    ozd ozdVar = (ozd) ((nae) bne.g(obj, j2));
                                    if (!ozdVar.a) {
                                        break;
                                    } else {
                                        ozdVar.a = false;
                                        break;
                                    }
                                case 50:
                                    Object object = unsafe.getObject(obj, j2);
                                    if (object == null) {
                                        break;
                                    } else {
                                        ((efe) object).a = false;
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
                    wle wleVar = ((p9e) obj).zzc;
                    if (wleVar.e) {
                        wleVar.e = false;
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
                                tcc tccVar = bne.c;
                                tccVar.v(obj3, j2, tccVar.k(obj2, j2));
                                i(i, obj3);
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                tcc tccVar2 = bne.c;
                                tccVar2.w(obj3, j2, tccVar2.p(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                bne.c.a.putLong(obj3, j2, bne.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                bne.c.a.putLong(obj3, j2, bne.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                bne.h(obj3, j2, bne.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                bne.c.a.putLong(obj3, j2, bne.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                bne.h(obj3, j2, bne.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                tcc tccVar3 = bne.c;
                                tccVar3.s(obj3, j2, tccVar3.x(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                bne.i(obj3, j2, bne.g(obj2, j2));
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
                                bne.i(obj3, j2, bne.g(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                bne.h(obj3, j2, bne.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                bne.h(obj3, j2, bne.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                bne.h(obj3, j2, bne.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                bne.c.a.putLong(obj3, j2, bne.f(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (k(i, obj2)) {
                                bne.h(obj3, j2, bne.e(obj2, j2));
                                i(i, obj3);
                            } else {
                                continue;
                            }
                            i += 3;
                            obj = obj3;
                        case 16:
                            if (k(i, obj2)) {
                                obj3 = obj;
                                bne.c.a.putLong(obj3, j2, bne.f(obj2, j2));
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
                            nae naeVar = (nae) bne.g(obj, j2);
                            nae naeVar2 = (nae) bne.g(obj2, j2);
                            int size = naeVar.size();
                            int size2 = naeVar2.size();
                            if (size > 0 && size2 > 0) {
                                if (!((ozd) naeVar).a) {
                                    naeVar = naeVar.zzd(size2 + size);
                                }
                                naeVar.addAll(naeVar2);
                            }
                            if (size > 0) {
                                naeVar2 = naeVar;
                            }
                            bne.i(obj, j2, naeVar2);
                            break;
                        case 50:
                            odd oddVar = cje.a;
                            bne.i(obj, j2, wjd.a(bne.g(obj, j2), bne.g(obj2, j2)));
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
                                bne.i(obj, j2, bne.g(obj2, j2));
                                bne.h(obj, iArr[i + 2] & 1048575, i3);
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
                                bne.i(obj, j2, bne.g(obj2, j2));
                                bne.h(obj, iArr[i + 2] & 1048575, i3);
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
                    cje.o(obj, obj2);
                    return;
                }
            }
        } else {
            kr5.i("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }
}
