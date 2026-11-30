package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class ynf implements gof {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final wkf c;
    public final int[] d;
    public final int e;
    public final lnf f;
    public final qof g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public ynf(int[] iArr, Object[] objArr, wkf wkfVar, int[] iArr2, int i2, lnf lnfVar, qof qofVar, bmf bmfVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = lnfVar;
        this.g = qofVar;
        this.c = wkfVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof imf) {
            return ((imf) obj).g();
        }
        return true;
    }

    public static defpackage.ynf j(defpackage.fof r30, defpackage.lnf r31, defpackage.qof r32, defpackage.bmf r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ynf.j(fof, lnf, qof, bmf):ynf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) tof.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) tof.g(obj, j)).longValue();
    }

    public static Field p(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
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
            throw new RuntimeException(l.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ynf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(imf imfVar, imf imfVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(imfVar, imfVar2, i2)) {
                            break;
                        } else {
                            tcc tccVar = tof.c;
                            if (Double.doubleToLongBits(tccVar.k(imfVar, j)) != Double.doubleToLongBits(tccVar.k(imfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(imfVar, imfVar2, i2)) {
                            break;
                        } else {
                            tcc tccVar2 = tof.c;
                            if (Float.floatToIntBits(tccVar2.p(imfVar, j)) != Float.floatToIntBits(tccVar2.p(imfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(imfVar, imfVar2, i2) && tof.f(imfVar, j) == tof.f(imfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(imfVar, imfVar2, i2) && tof.f(imfVar, j) == tof.f(imfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(imfVar, imfVar2, i2) && tof.e(imfVar, j) == tof.e(imfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(imfVar, imfVar2, i2) && tof.f(imfVar, j) == tof.f(imfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(imfVar, imfVar2, i2) && tof.e(imfVar, j) == tof.e(imfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(imfVar, imfVar2, i2)) {
                            break;
                        } else {
                            tcc tccVar3 = tof.c;
                            if (tccVar3.x(imfVar, j) != tccVar3.x(imfVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(imfVar, imfVar2, i2) && hof.e(tof.g(imfVar, j), tof.g(imfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(imfVar, imfVar2, i2) && hof.e(tof.g(imfVar, j), tof.g(imfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(imfVar, imfVar2, i2) && hof.e(tof.g(imfVar, j), tof.g(imfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(imfVar, imfVar2, i2) && tof.e(imfVar, j) == tof.e(imfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(imfVar, imfVar2, i2) && tof.e(imfVar, j) == tof.e(imfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(imfVar, imfVar2, i2) && tof.e(imfVar, j) == tof.e(imfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(imfVar, imfVar2, i2) && tof.f(imfVar, j) == tof.f(imfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(imfVar, imfVar2, i2) && tof.e(imfVar, j) == tof.e(imfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(imfVar, imfVar2, i2) && tof.f(imfVar, j) == tof.f(imfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(imfVar, imfVar2, i2) && hof.e(tof.g(imfVar, j), tof.g(imfVar2, j))) {
                            continue;
                            i2 += 3;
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
                        e = hof.e(tof.g(imfVar, j), tof.g(imfVar2, j));
                        break;
                    case 50:
                        e = hof.e(tof.g(imfVar, j), tof.g(imfVar2, j));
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
                        long j2 = iArr[i2 + 2] & 1048575;
                        if (tof.e(imfVar, j2) == tof.e(imfVar2, j2) && hof.e(tof.g(imfVar, j), tof.g(imfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    default:
                        i2 += 3;
                }
                if (e) {
                    i2 += 3;
                }
            } else {
                this.g.getClass();
                if (imfVar.zzc.equals(imfVar2.zzc)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void c(Object obj, Object obj2) {
        Object obj3;
        if (h(obj)) {
            obj2.getClass();
            int i2 = 0;
            while (true) {
                int[] iArr = this.a;
                if (i2 < iArr.length) {
                    int m = m(i2);
                    int i3 = m & 1048575;
                    int l = l(m);
                    int i4 = iArr[i2];
                    long j = i3;
                    switch (l) {
                        case 0:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tcc tccVar = tof.c;
                                tccVar.v(obj3, j, tccVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tcc tccVar2 = tof.c;
                                tccVar2.w(obj3, j, tccVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tof.c.a.putLong(obj3, j, tof.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tof.c.a.putLong(obj3, j, tof.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tof.h(obj3, j, tof.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tof.c.a.putLong(obj3, j, tof.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tof.h(obj3, j, tof.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tcc tccVar3 = tof.c;
                                tccVar3.s(obj3, j, tccVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tof.i(obj3, j, tof.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 9:
                            obj3 = obj;
                            q(i2, obj3, obj2);
                            continue;
                            i2 += 3;
                            obj = obj3;
                        case 10:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tof.i(obj3, j, tof.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tof.h(obj3, j, tof.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tof.h(obj3, j, tof.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tof.h(obj3, j, tof.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tof.c.a.putLong(obj3, j, tof.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tof.h(obj3, j, tof.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                tof.c.a.putLong(obj3, j, tof.f(obj2, j));
                                s(i2, obj3);
                                continue;
                                i2 += 3;
                                obj = obj3;
                            }
                            break;
                        case 17:
                            q(i2, obj, obj2);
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
                            this.f.b(j, obj, obj2);
                            break;
                        case 50:
                            Class cls = hof.a;
                            Object g = tof.g(obj, j);
                            Object g2 = tof.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                wtb.o();
                                return;
                            }
                            wtb.o();
                            return;
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                            if (i(i4, i2, obj2)) {
                                tof.i(obj, j, tof.g(obj2, j));
                                tof.h(obj, iArr[i2 + 2] & 1048575, i4);
                                break;
                            }
                            break;
                        case 60:
                            r(i2, obj, obj2);
                            break;
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                            if (i(i4, i2, obj2)) {
                                tof.i(obj, j, tof.g(obj2, j));
                                tof.h(obj, iArr[i2 + 2] & 1048575, i4);
                                break;
                            }
                            break;
                        case 68:
                            r(i2, obj, obj2);
                            break;
                    }
                    obj3 = obj;
                    i2 += 3;
                    obj = obj3;
                } else {
                    hof.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            kr5.i("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.imf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ynf.d(imf):int");
    }

    @Override
    public final int e(defpackage.imf r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ynf.e(imf):int");
    }

    @Override
    public final boolean f(Object obj) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i6 < this.e) {
            int i8 = this.d[i6];
            int[] iArr = this.a;
            int i9 = iArr[i8];
            int m = m(i8);
            int i10 = iArr[i8 + 2];
            int i11 = i10 & 1048575;
            int i12 = 1 << (i10 >>> 20);
            if (i11 != i7) {
                if (i11 != 1048575) {
                    i5 = i.getInt(obj, i11);
                }
                i3 = i8;
                i4 = i5;
                i2 = i11;
            } else {
                int i13 = i5;
                i2 = i7;
                i3 = i8;
                i4 = i13;
            }
            if ((268435456 & m) == 0 || v(obj, i3, i2, i4, i12)) {
                int l = l(m);
                if (l != 9 && l != 17) {
                    if (l != 27) {
                        if (l != 60 && l != 68) {
                            if (l != 49) {
                                if (l == 50) {
                                    tof.g(obj, m & 1048575).getClass();
                                    wtb.o();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(tof.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) tof.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        gof o = o(i3);
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            if (o.f(list.get(i14))) {
                            }
                        }
                        continue;
                    }
                    i6++;
                    i7 = i2;
                    i5 = i4;
                } else {
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(tof.g(obj, m & 1048575))) {
                    }
                    i6++;
                    i7 = i2;
                    i5 = i4;
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final void g(Object obj, ltd ltdVar) {
        int i2;
        ynf ynfVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = ynfVar.a;
            if (i4 < iArr.length) {
                int m = ynfVar.m(i4);
                int l = l(m);
                int i7 = iArr[i4];
                Unsafe unsafe = i;
                if (l <= 17) {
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
                    i2 = 1 << (i8 >>> 20);
                } else {
                    i2 = 0;
                }
                long j = m & i3;
                switch (l) {
                    case 0:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            ((ulf) ltdVar.a).f(i7, Double.doubleToRawLongBits(tof.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            ((ulf) ltdVar.a).d(i7, Float.floatToRawIntBits(tof.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            ((ulf) ltdVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            ((ulf) ltdVar.a).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            ulf ulfVar = (ulf) ltdVar.a;
                            ulfVar.j(i7 << 3);
                            if (i10 >= 0) {
                                ulfVar.j(i10);
                                break;
                            } else {
                                ulfVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            ((ulf) ltdVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            ((ulf) ltdVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = tof.c.x(obj, j);
                            ulf ulfVar2 = (ulf) ltdVar.a;
                            ulfVar2.j(i7 << 3);
                            ulfVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((ulf) ltdVar.a).h(i7, (String) object);
                                break;
                            } else {
                                ((ulf) ltdVar.a).c(i7, (klf) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            ltdVar.g(i7, unsafe.getObject(obj, j), ynfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            ((ulf) ltdVar.a).c(i7, (klf) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            ulf ulfVar3 = (ulf) ltdVar.a;
                            ulfVar3.j(i7 << 3);
                            ulfVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            ulf ulfVar4 = (ulf) ltdVar.a;
                            ulfVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                ulfVar4.j(i12);
                                break;
                            } else {
                                ulfVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            ((ulf) ltdVar.a).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            ((ulf) ltdVar.a).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            ulf ulfVar5 = (ulf) ltdVar.a;
                            ulfVar5.j(i7 << 3);
                            ulfVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((ulf) ltdVar.a).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (ynfVar.v(obj, i4, i6, i5, i2)) {
                            ltdVar.e(i7, unsafe.getObject(obj, j), ynfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        hof.q(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        hof.u(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        hof.w(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        hof.d(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        hof.v(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        hof.t(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        hof.s(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        hof.p(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = hof.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            ulf ulfVar6 = (ulf) ltdVar.a;
                            if (list instanceof fnf) {
                                fnf fnfVar = (fnf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = fnfVar.b(i16);
                                    if (b instanceof String) {
                                        ulfVar6.h(i15, (String) b);
                                    } else {
                                        ulfVar6.c(i15, (klf) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    ulfVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        gof o = ynfVar.o(i4);
                        Class cls2 = hof.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                ltdVar.g(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = hof.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            ltdVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((ulf) ltdVar.a).c(i20, (klf) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        hof.c(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        hof.r(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        hof.x(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        hof.y(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        hof.a(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        hof.b(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        hof.q(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        hof.u(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        hof.w(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        hof.d(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        hof.v(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        hof.t(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        hof.s(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        hof.p(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        hof.c(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        hof.r(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        hof.x(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        hof.y(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        hof.a(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        hof.b(iArr[i4], (List) unsafe.getObject(obj, j), ltdVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        gof o2 = ynfVar.o(i4);
                        Class cls4 = hof.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                ltdVar.e(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            ynfVar.b[(i4 / 3) << 1].getClass();
                            wtb.o();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (ynfVar.i(i7, i4, obj)) {
                            ((ulf) ltdVar.a).f(i7, Double.doubleToRawLongBits(((Double) tof.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (ynfVar.i(i7, i4, obj)) {
                            ((ulf) ltdVar.a).d(i7, Float.floatToRawIntBits(((Float) tof.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (ynfVar.i(i7, i4, obj)) {
                            ((ulf) ltdVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (ynfVar.i(i7, i4, obj)) {
                            ((ulf) ltdVar.a).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (ynfVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            ulf ulfVar7 = (ulf) ltdVar.a;
                            ulfVar7.j(i7 << 3);
                            if (k >= 0) {
                                ulfVar7.j(k);
                            } else {
                                ulfVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (ynfVar.i(i7, i4, obj)) {
                            ((ulf) ltdVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (ynfVar.i(i7, i4, obj)) {
                            ((ulf) ltdVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (ynfVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) tof.g(obj, j)).booleanValue();
                            ulf ulfVar8 = (ulf) ltdVar.a;
                            ulfVar8.j(i7 << 3);
                            ulfVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (ynfVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((ulf) ltdVar.a).h(i7, (String) object2);
                            } else {
                                ((ulf) ltdVar.a).c(i7, (klf) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (ynfVar.i(i7, i4, obj)) {
                            ltdVar.g(i7, unsafe.getObject(obj, j), ynfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (ynfVar.i(i7, i4, obj)) {
                            ((ulf) ltdVar.a).c(i7, (klf) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (ynfVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            ulf ulfVar9 = (ulf) ltdVar.a;
                            ulfVar9.j(i7 << 3);
                            ulfVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (ynfVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            ulf ulfVar10 = (ulf) ltdVar.a;
                            ulfVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                ulfVar10.j(k3);
                            } else {
                                ulfVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (ynfVar.i(i7, i4, obj)) {
                            ((ulf) ltdVar.a).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (ynfVar.i(i7, i4, obj)) {
                            ((ulf) ltdVar.a).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (ynfVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            ulf ulfVar11 = (ulf) ltdVar.a;
                            ulfVar11.j(i7 << 3);
                            ulfVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (ynfVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((ulf) ltdVar.a).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (ynfVar.i(i7, i4, obj)) {
                            ltdVar.e(i7, unsafe.getObject(obj, j), ynfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                ynfVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                ynfVar.g.getClass();
                pof pofVar = ((imf) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (tof.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final gof o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        gof gofVar = (gof) objArr[i3];
        if (gofVar != null) {
            return gofVar;
        }
        gof a = dof.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = a;
        return a;
    }

    public final void q(int i2, Object obj, Object obj2) {
        if (!u(i2, obj2)) {
            return;
        }
        long m = m(i2) & 1048575;
        Unsafe unsafe = i;
        Object object = unsafe.getObject(obj2, m);
        if (object != null) {
            gof o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    imf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                imf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        wtb.i(a2f.d("Source subfield ", this.a[i2], " is present but null: ", obj2.toString()));
    }

    public final void r(int i2, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (!i(i3, i2, obj2)) {
            return;
        }
        long m = m(i2) & 1048575;
        Unsafe unsafe = i;
        Object object = unsafe.getObject(obj2, m);
        if (object != null) {
            gof o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    imf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                tof.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                imf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        wtb.i(a2f.d("Source subfield ", iArr[i2], " is present but null: ", obj2.toString()));
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        tof.h(obj, j, tof.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(imf imfVar, imf imfVar2, int i2) {
        if (u(i2, imfVar) == u(i2, imfVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ynf.u(int, java.lang.Object):boolean");
    }

    public final boolean v(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return u(i2, obj);
        }
        if ((i4 & i5) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public final imf zzc() {
        return (imf) ((imf) this.c).h(4, null);
    }
}
