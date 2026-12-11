package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class ytf implements guf {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final wqf c;
    public final int[] d;
    public final int e;
    public final ltf f;
    public final quf g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public ytf(int[] iArr, Object[] objArr, wqf wqfVar, int[] iArr2, int i2, ltf ltfVar, quf qufVar, bsf bsfVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = ltfVar;
        this.g = qufVar;
        this.c = wqfVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof isf) {
            return ((isf) obj).g();
        }
        return true;
    }

    public static defpackage.ytf j(defpackage.fuf r30, defpackage.ltf r31, defpackage.quf r32, defpackage.bsf r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ytf.j(fuf, ltf, quf, bsf):ytf");
    }

    public static int k(long j, Object obj) {
        return ((Integer) tuf.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) tuf.g(obj, j)).longValue();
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
            StringBuilder l = gwb.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ytf.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(isf isfVar, isf isfVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(isfVar, isfVar2, i2)) {
                            break;
                        } else {
                            iic iicVar = tuf.c;
                            if (Double.doubleToLongBits(iicVar.k(isfVar, j)) != Double.doubleToLongBits(iicVar.k(isfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(isfVar, isfVar2, i2)) {
                            break;
                        } else {
                            iic iicVar2 = tuf.c;
                            if (Float.floatToIntBits(iicVar2.p(isfVar, j)) != Float.floatToIntBits(iicVar2.p(isfVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(isfVar, isfVar2, i2) && tuf.f(isfVar, j) == tuf.f(isfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(isfVar, isfVar2, i2) && tuf.f(isfVar, j) == tuf.f(isfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(isfVar, isfVar2, i2) && tuf.e(isfVar, j) == tuf.e(isfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(isfVar, isfVar2, i2) && tuf.f(isfVar, j) == tuf.f(isfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(isfVar, isfVar2, i2) && tuf.e(isfVar, j) == tuf.e(isfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(isfVar, isfVar2, i2)) {
                            break;
                        } else {
                            iic iicVar3 = tuf.c;
                            if (iicVar3.x(isfVar, j) != iicVar3.x(isfVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(isfVar, isfVar2, i2) && huf.e(tuf.g(isfVar, j), tuf.g(isfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(isfVar, isfVar2, i2) && huf.e(tuf.g(isfVar, j), tuf.g(isfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(isfVar, isfVar2, i2) && huf.e(tuf.g(isfVar, j), tuf.g(isfVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(isfVar, isfVar2, i2) && tuf.e(isfVar, j) == tuf.e(isfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(isfVar, isfVar2, i2) && tuf.e(isfVar, j) == tuf.e(isfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(isfVar, isfVar2, i2) && tuf.e(isfVar, j) == tuf.e(isfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(isfVar, isfVar2, i2) && tuf.f(isfVar, j) == tuf.f(isfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(isfVar, isfVar2, i2) && tuf.e(isfVar, j) == tuf.e(isfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(isfVar, isfVar2, i2) && tuf.f(isfVar, j) == tuf.f(isfVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(isfVar, isfVar2, i2) && huf.e(tuf.g(isfVar, j), tuf.g(isfVar2, j))) {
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
                        e = huf.e(tuf.g(isfVar, j), tuf.g(isfVar2, j));
                        break;
                    case 50:
                        e = huf.e(tuf.g(isfVar, j), tuf.g(isfVar2, j));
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
                        if (tuf.e(isfVar, j2) == tuf.e(isfVar2, j2) && huf.e(tuf.g(isfVar, j), tuf.g(isfVar2, j))) {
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
                if (isfVar.zzc.equals(isfVar2.zzc)) {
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
                                iic iicVar = tuf.c;
                                iicVar.v(obj3, j, iicVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                iic iicVar2 = tuf.c;
                                iicVar2.w(obj3, j, iicVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tuf.c.a.putLong(obj3, j, tuf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tuf.c.a.putLong(obj3, j, tuf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tuf.h(obj3, j, tuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tuf.c.a.putLong(obj3, j, tuf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tuf.h(obj3, j, tuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                iic iicVar3 = tuf.c;
                                iicVar3.s(obj3, j, iicVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tuf.i(obj3, j, tuf.g(obj2, j));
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
                                tuf.i(obj3, j, tuf.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tuf.h(obj3, j, tuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tuf.h(obj3, j, tuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tuf.h(obj3, j, tuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tuf.c.a.putLong(obj3, j, tuf.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                tuf.h(obj3, j, tuf.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                tuf.c.a.putLong(obj3, j, tuf.f(obj2, j));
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
                            Class cls = huf.a;
                            Object g = tuf.g(obj, j);
                            Object g2 = tuf.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                odc.d();
                                return;
                            }
                            odc.d();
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
                                tuf.i(obj, j, tuf.g(obj2, j));
                                tuf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                tuf.i(obj, j, tuf.g(obj2, j));
                                tuf.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    huf.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            ih6.i("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.isf r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ytf.d(isf):int");
    }

    @Override
    public final int e(defpackage.isf r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ytf.e(isf):int");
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
                                    tuf.g(obj, m & 1048575).getClass();
                                    odc.d();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(tuf.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) tuf.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        guf o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(tuf.g(obj, m & 1048575))) {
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
    public final void g(Object obj, r6d r6dVar) {
        int i2;
        ytf ytfVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = ytfVar.a;
            if (i4 < iArr.length) {
                int m = ytfVar.m(i4);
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
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            ((urf) r6dVar.b).f(i7, Double.doubleToRawLongBits(tuf.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            ((urf) r6dVar.b).d(i7, Float.floatToRawIntBits(tuf.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            ((urf) r6dVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            ((urf) r6dVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            urf urfVar = (urf) r6dVar.b;
                            urfVar.j(i7 << 3);
                            if (i10 >= 0) {
                                urfVar.j(i10);
                                break;
                            } else {
                                urfVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            ((urf) r6dVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            ((urf) r6dVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = tuf.c.x(obj, j);
                            urf urfVar2 = (urf) r6dVar.b;
                            urfVar2.j(i7 << 3);
                            urfVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((urf) r6dVar.b).h(i7, (String) object);
                                break;
                            } else {
                                ((urf) r6dVar.b).c(i7, (krf) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            r6dVar.h(i7, unsafe.getObject(obj, j), ytfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            ((urf) r6dVar.b).c(i7, (krf) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            urf urfVar3 = (urf) r6dVar.b;
                            urfVar3.j(i7 << 3);
                            urfVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            urf urfVar4 = (urf) r6dVar.b;
                            urfVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                urfVar4.j(i12);
                                break;
                            } else {
                                urfVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            ((urf) r6dVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            ((urf) r6dVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            urf urfVar5 = (urf) r6dVar.b;
                            urfVar5.j(i7 << 3);
                            urfVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((urf) r6dVar.b).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (ytfVar.v(obj, i4, i6, i5, i2)) {
                            r6dVar.e(i7, unsafe.getObject(obj, j), ytfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        huf.q(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        huf.u(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        huf.w(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        huf.d(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        huf.v(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        huf.t(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        huf.s(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        huf.p(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = huf.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            urf urfVar6 = (urf) r6dVar.b;
                            if (list instanceof ftf) {
                                ftf ftfVar = (ftf) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = ftfVar.b(i16);
                                    if (b instanceof String) {
                                        urfVar6.h(i15, (String) b);
                                    } else {
                                        urfVar6.c(i15, (krf) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    urfVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        guf o = ytfVar.o(i4);
                        Class cls2 = huf.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                r6dVar.h(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = huf.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            r6dVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((urf) r6dVar.b).c(i20, (krf) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        huf.c(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        huf.r(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        huf.x(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        huf.y(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        huf.a(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        huf.b(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        huf.q(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        huf.u(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        huf.w(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        huf.d(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        huf.v(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        huf.t(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        huf.s(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        huf.p(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        huf.c(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        huf.r(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        huf.x(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        huf.y(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        huf.a(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        huf.b(iArr[i4], (List) unsafe.getObject(obj, j), r6dVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        guf o2 = ytfVar.o(i4);
                        Class cls4 = huf.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                r6dVar.e(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            ytfVar.b[(i4 / 3) << 1].getClass();
                            odc.d();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (ytfVar.i(i7, i4, obj)) {
                            ((urf) r6dVar.b).f(i7, Double.doubleToRawLongBits(((Double) tuf.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (ytfVar.i(i7, i4, obj)) {
                            ((urf) r6dVar.b).d(i7, Float.floatToRawIntBits(((Float) tuf.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (ytfVar.i(i7, i4, obj)) {
                            ((urf) r6dVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (ytfVar.i(i7, i4, obj)) {
                            ((urf) r6dVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (ytfVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            urf urfVar7 = (urf) r6dVar.b;
                            urfVar7.j(i7 << 3);
                            if (k >= 0) {
                                urfVar7.j(k);
                            } else {
                                urfVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (ytfVar.i(i7, i4, obj)) {
                            ((urf) r6dVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (ytfVar.i(i7, i4, obj)) {
                            ((urf) r6dVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (ytfVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) tuf.g(obj, j)).booleanValue();
                            urf urfVar8 = (urf) r6dVar.b;
                            urfVar8.j(i7 << 3);
                            urfVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (ytfVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((urf) r6dVar.b).h(i7, (String) object2);
                            } else {
                                ((urf) r6dVar.b).c(i7, (krf) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (ytfVar.i(i7, i4, obj)) {
                            r6dVar.h(i7, unsafe.getObject(obj, j), ytfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (ytfVar.i(i7, i4, obj)) {
                            ((urf) r6dVar.b).c(i7, (krf) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (ytfVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            urf urfVar9 = (urf) r6dVar.b;
                            urfVar9.j(i7 << 3);
                            urfVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (ytfVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            urf urfVar10 = (urf) r6dVar.b;
                            urfVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                urfVar10.j(k3);
                            } else {
                                urfVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (ytfVar.i(i7, i4, obj)) {
                            ((urf) r6dVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (ytfVar.i(i7, i4, obj)) {
                            ((urf) r6dVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (ytfVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            urf urfVar11 = (urf) r6dVar.b;
                            urfVar11.j(i7 << 3);
                            urfVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (ytfVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((urf) r6dVar.b).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (ytfVar.i(i7, i4, obj)) {
                            r6dVar.e(i7, unsafe.getObject(obj, j), ytfVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                ytfVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                ytfVar.g.getClass();
                puf pufVar = ((isf) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (tuf.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final guf o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        guf gufVar = (guf) objArr[i3];
        if (gufVar != null) {
            return gufVar;
        }
        guf a = duf.c.a((Class) objArr[i3 + 1]);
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
            guf o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    isf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                isf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        t8d.f(this.a[i2], obj2);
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
            guf o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    isf zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                tuf.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                isf zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        t8d.f(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        tuf.h(obj, j, tuf.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(isf isfVar, isf isfVar2, int i2) {
        if (u(i2, isfVar) == u(i2, isfVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ytf.u(int, java.lang.Object):boolean");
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
    public final isf zzc() {
        return (isf) ((isf) this.c).h(4, null);
    }
}
