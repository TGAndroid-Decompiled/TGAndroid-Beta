package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;
public final class x8g implements f9g {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final v5g c;
    public final int[] d;
    public final int e;
    public final k8g f;
    public final p9g g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new q2((byte) 7));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public x8g(int[] iArr, Object[] objArr, v5g v5gVar, int[] iArr2, int i2, k8g k8gVar, p9g p9gVar, a7g a7gVar) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = k8gVar;
        this.g = p9gVar;
        this.c = v5gVar;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof h7g) {
            return ((h7g) obj).g();
        }
        return true;
    }

    public static defpackage.x8g j(defpackage.e9g r30, defpackage.k8g r31, defpackage.p9g r32, defpackage.a7g r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x8g.j(e9g, k8g, p9g, a7g):x8g");
    }

    public static int k(long j, Object obj) {
        return ((Integer) s9g.g(obj, j)).intValue();
    }

    public static int l(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) s9g.g(obj, j)).longValue();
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
            StringBuilder l = xyb.l("Field ", str, " for ", name, " not found. Known fields are ");
            l.append(arrays);
            throw new RuntimeException(l.toString());
        }
    }

    @Override
    public final void a(java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x8g.a(java.lang.Object):void");
    }

    @Override
    public final boolean b(h7g h7gVar, h7g h7gVar2) {
        boolean e;
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 < iArr.length) {
                int m = m(i2);
                long j = m & 1048575;
                switch (l(m)) {
                    case 0:
                        if (!t(h7gVar, h7gVar2, i2)) {
                            break;
                        } else {
                            mvc mvcVar = s9g.c;
                            if (Double.doubleToLongBits(mvcVar.k(h7gVar, j)) != Double.doubleToLongBits(mvcVar.k(h7gVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 1:
                        if (!t(h7gVar, h7gVar2, i2)) {
                            break;
                        } else {
                            mvc mvcVar2 = s9g.c;
                            if (Float.floatToIntBits(mvcVar2.p(h7gVar, j)) != Float.floatToIntBits(mvcVar2.p(h7gVar2, j))) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 2:
                        if (t(h7gVar, h7gVar2, i2) && s9g.f(h7gVar, j) == s9g.f(h7gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 3:
                        if (t(h7gVar, h7gVar2, i2) && s9g.f(h7gVar, j) == s9g.f(h7gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 4:
                        if (t(h7gVar, h7gVar2, i2) && s9g.e(h7gVar, j) == s9g.e(h7gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 5:
                        if (t(h7gVar, h7gVar2, i2) && s9g.f(h7gVar, j) == s9g.f(h7gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 6:
                        if (t(h7gVar, h7gVar2, i2) && s9g.e(h7gVar, j) == s9g.e(h7gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 7:
                        if (!t(h7gVar, h7gVar2, i2)) {
                            break;
                        } else {
                            mvc mvcVar3 = s9g.c;
                            if (mvcVar3.x(h7gVar, j) != mvcVar3.x(h7gVar2, j)) {
                                break;
                            } else {
                                continue;
                                i2 += 3;
                            }
                        }
                    case 8:
                        if (t(h7gVar, h7gVar2, i2) && g9g.e(s9g.g(h7gVar, j), s9g.g(h7gVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 9:
                        if (t(h7gVar, h7gVar2, i2) && g9g.e(s9g.g(h7gVar, j), s9g.g(h7gVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 10:
                        if (t(h7gVar, h7gVar2, i2) && g9g.e(s9g.g(h7gVar, j), s9g.g(h7gVar2, j))) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 11:
                        if (t(h7gVar, h7gVar2, i2) && s9g.e(h7gVar, j) == s9g.e(h7gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 12:
                        if (t(h7gVar, h7gVar2, i2) && s9g.e(h7gVar, j) == s9g.e(h7gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 13:
                        if (t(h7gVar, h7gVar2, i2) && s9g.e(h7gVar, j) == s9g.e(h7gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 14:
                        if (t(h7gVar, h7gVar2, i2) && s9g.f(h7gVar, j) == s9g.f(h7gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 15:
                        if (t(h7gVar, h7gVar2, i2) && s9g.e(h7gVar, j) == s9g.e(h7gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 16:
                        if (t(h7gVar, h7gVar2, i2) && s9g.f(h7gVar, j) == s9g.f(h7gVar2, j)) {
                            continue;
                            i2 += 3;
                        }
                        break;
                    case 17:
                        if (t(h7gVar, h7gVar2, i2) && g9g.e(s9g.g(h7gVar, j), s9g.g(h7gVar2, j))) {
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
                        e = g9g.e(s9g.g(h7gVar, j), s9g.g(h7gVar2, j));
                        break;
                    case 50:
                        e = g9g.e(s9g.g(h7gVar, j), s9g.g(h7gVar2, j));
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
                        if (s9g.e(h7gVar, j2) == s9g.e(h7gVar2, j2) && g9g.e(s9g.g(h7gVar, j), s9g.g(h7gVar2, j))) {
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
                if (h7gVar.zzc.equals(h7gVar2.zzc)) {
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
                                mvc mvcVar = s9g.c;
                                mvcVar.v(obj3, j, mvcVar.k(obj2, j));
                                s(i2, obj3);
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 1:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                mvc mvcVar2 = s9g.c;
                                mvcVar2.w(obj3, j, mvcVar2.p(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 2:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                s9g.c.a.putLong(obj3, j, s9g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 3:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                s9g.c.a.putLong(obj3, j, s9g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 4:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                s9g.h(obj3, j, s9g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 5:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                s9g.c.a.putLong(obj3, j, s9g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 6:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                s9g.h(obj3, j, s9g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 7:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                mvc mvcVar3 = s9g.c;
                                mvcVar3.s(obj3, j, mvcVar3.x(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 8:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                s9g.i(obj3, j, s9g.g(obj2, j));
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
                                s9g.i(obj3, j, s9g.g(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 11:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                s9g.h(obj3, j, s9g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 12:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                s9g.h(obj3, j, s9g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 13:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                s9g.h(obj3, j, s9g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 14:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                s9g.c.a.putLong(obj3, j, s9g.f(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 15:
                            obj3 = obj;
                            if (u(i2, obj2)) {
                                s9g.h(obj3, j, s9g.e(obj2, j));
                                s(i2, obj3);
                            } else {
                                continue;
                            }
                            i2 += 3;
                            obj = obj3;
                        case 16:
                            if (u(i2, obj2)) {
                                obj3 = obj;
                                s9g.c.a.putLong(obj3, j, s9g.f(obj2, j));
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
                            Class cls = g9g.a;
                            Object g = s9g.g(obj, j);
                            Object g2 = s9g.g(obj2, j);
                            if (g == null) {
                                g2.getClass();
                                w5c.o();
                                return;
                            }
                            w5c.o();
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
                                s9g.i(obj, j, s9g.g(obj2, j));
                                s9g.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                                s9g.i(obj, j, s9g.g(obj2, j));
                                s9g.h(obj, iArr[i2 + 2] & 1048575, i4);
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
                    g9g.o(this.g, obj, obj2);
                    return;
                }
            }
        } else {
            wo6.j("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    @Override
    public final int d(defpackage.h7g r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x8g.d(h7g):int");
    }

    @Override
    public final int e(defpackage.h7g r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x8g.e(h7g):int");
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
                                    s9g.g(obj, m & 1048575).getClass();
                                    w5c.o();
                                    return false;
                                }
                            }
                        } else if (i(i9, i3, obj) && !o(i3).f(s9g.g(obj, m & 1048575))) {
                        }
                        i6++;
                        i7 = i2;
                        i5 = i4;
                    }
                    List list = (List) s9g.g(obj, m & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        f9g o = o(i3);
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
                    if (v(obj, i3, i2, i4, i12) && !o(i3).f(s9g.g(obj, m & 1048575))) {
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
    public final void g(Object obj, vld vldVar) {
        int i2;
        x8g x8gVar = this;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (true) {
            int[] iArr = x8gVar.a;
            if (i4 < iArr.length) {
                int m = x8gVar.m(i4);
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
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            ((t6g) vldVar.b).f(i7, Double.doubleToRawLongBits(s9g.c.k(obj, j)));
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 1:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            ((t6g) vldVar.b).d(i7, Float.floatToRawIntBits(s9g.c.p(obj, j)));
                            break;
                        }
                        break;
                    case 2:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            ((t6g) vldVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 3:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            ((t6g) vldVar.b).k(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 4:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            int i10 = unsafe.getInt(obj, j);
                            t6g t6gVar = (t6g) vldVar.b;
                            t6gVar.j(i7 << 3);
                            if (i10 >= 0) {
                                t6gVar.j(i10);
                                break;
                            } else {
                                t6gVar.l(i10);
                                break;
                            }
                        }
                        break;
                    case 5:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            ((t6g) vldVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 6:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            ((t6g) vldVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 7:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            boolean x = s9g.c.x(obj, j);
                            t6g t6gVar2 = (t6g) vldVar.b;
                            t6gVar2.j(i7 << 3);
                            t6gVar2.a(x ? (byte) 1 : (byte) 0);
                            break;
                        }
                        break;
                    case 8:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            Object object = unsafe.getObject(obj, j);
                            if (object instanceof String) {
                                ((t6g) vldVar.b).h(i7, (String) object);
                                break;
                            } else {
                                ((t6g) vldVar.b).c(i7, (j6g) object);
                                break;
                            }
                        }
                        break;
                    case 9:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            vldVar.i(i7, unsafe.getObject(obj, j), x8gVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 10:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            ((t6g) vldVar.b).c(i7, (j6g) unsafe.getObject(obj, j));
                            break;
                        }
                        break;
                    case 11:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            int i11 = unsafe.getInt(obj, j);
                            t6g t6gVar3 = (t6g) vldVar.b;
                            t6gVar3.j(i7 << 3);
                            t6gVar3.j(i11);
                            break;
                        }
                        break;
                    case 12:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            int i12 = unsafe.getInt(obj, j);
                            t6g t6gVar4 = (t6g) vldVar.b;
                            t6gVar4.j(i7 << 3);
                            if (i12 >= 0) {
                                t6gVar4.j(i12);
                                break;
                            } else {
                                t6gVar4.l(i12);
                                break;
                            }
                        }
                        break;
                    case 13:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            ((t6g) vldVar.b).d(i7, unsafe.getInt(obj, j));
                            break;
                        }
                        break;
                    case 14:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            ((t6g) vldVar.b).f(i7, unsafe.getLong(obj, j));
                            break;
                        }
                        break;
                    case 15:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            int i13 = unsafe.getInt(obj, j);
                            int i14 = (i13 << 1) ^ (i13 >> 31);
                            t6g t6gVar5 = (t6g) vldVar.b;
                            t6gVar5.j(i7 << 3);
                            t6gVar5.j(i14);
                            break;
                        }
                        break;
                    case 16:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            long j2 = unsafe.getLong(obj, j);
                            ((t6g) vldVar.b).k(i7, (j2 << 1) ^ (j2 >> 63));
                            break;
                        }
                        break;
                    case 17:
                        if (x8gVar.v(obj, i4, i6, i5, i2)) {
                            vldVar.f(i7, unsafe.getObject(obj, j), x8gVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 18:
                        g9g.q(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 19:
                        g9g.u(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 20:
                        g9g.w(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 21:
                        g9g.d(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 22:
                        g9g.v(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 23:
                        g9g.t(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 24:
                        g9g.s(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 25:
                        g9g.p(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 26:
                        int i15 = iArr[i4];
                        List list = (List) unsafe.getObject(obj, j);
                        Class cls = g9g.a;
                        if (list == null) {
                            continue;
                        } else if (!list.isEmpty()) {
                            t6g t6gVar6 = (t6g) vldVar.b;
                            if (list instanceof e8g) {
                                e8g e8gVar = (e8g) list;
                                for (int i16 = 0; i16 < list.size(); i16++) {
                                    Object b = e8gVar.b(i16);
                                    if (b instanceof String) {
                                        t6gVar6.h(i15, (String) b);
                                    } else {
                                        t6gVar6.c(i15, (j6g) b);
                                    }
                                }
                            } else {
                                for (int i17 = 0; i17 < list.size(); i17++) {
                                    t6gVar6.h(i15, (String) list.get(i17));
                                }
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 27:
                        int i18 = iArr[i4];
                        List list2 = (List) unsafe.getObject(obj, j);
                        f9g o = x8gVar.o(i4);
                        Class cls2 = g9g.a;
                        if (list2 == null) {
                            continue;
                        } else if (!list2.isEmpty()) {
                            for (int i19 = 0; i19 < list2.size(); i19++) {
                                vldVar.i(i18, list2.get(i19), o);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 28:
                        int i20 = iArr[i4];
                        List list3 = (List) unsafe.getObject(obj, j);
                        Class cls3 = g9g.a;
                        if (list3 == null) {
                            continue;
                        } else if (!list3.isEmpty()) {
                            vldVar.getClass();
                            for (int i21 = 0; i21 < list3.size(); i21++) {
                                ((t6g) vldVar.b).c(i20, (j6g) list3.get(i21));
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 29:
                        g9g.c(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 30:
                        g9g.r(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 31:
                        g9g.x(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 32:
                        g9g.y(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 33:
                        g9g.a(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 34:
                        g9g.b(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, false);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 35:
                        g9g.q(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 36:
                        g9g.u(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 37:
                        g9g.w(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 38:
                        g9g.d(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 39:
                        g9g.v(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 40:
                        g9g.t(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 41:
                        g9g.s(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 42:
                        g9g.p(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 43:
                        g9g.c(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 44:
                        g9g.r(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 45:
                        g9g.x(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 46:
                        g9g.y(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 47:
                        g9g.a(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 48:
                        g9g.b(iArr[i4], (List) unsafe.getObject(obj, j), vldVar, true);
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 49:
                        int i22 = iArr[i4];
                        List list4 = (List) unsafe.getObject(obj, j);
                        f9g o2 = x8gVar.o(i4);
                        Class cls4 = g9g.a;
                        if (list4 == null) {
                            continue;
                        } else if (!list4.isEmpty()) {
                            for (int i23 = 0; i23 < list4.size(); i23++) {
                                vldVar.f(i22, list4.get(i23), o2);
                            }
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 50:
                        if (unsafe.getObject(obj, j) != null) {
                            x8gVar.b[(i4 / 3) << 1].getClass();
                            w5c.o();
                            return;
                        }
                        continue;
                        i4 += 3;
                        i3 = 1048575;
                    case 51:
                        if (x8gVar.i(i7, i4, obj)) {
                            ((t6g) vldVar.b).f(i7, Double.doubleToRawLongBits(((Double) s9g.g(obj, j)).doubleValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 52:
                        if (x8gVar.i(i7, i4, obj)) {
                            ((t6g) vldVar.b).d(i7, Float.floatToRawIntBits(((Float) s9g.g(obj, j)).floatValue()));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 53:
                        if (x8gVar.i(i7, i4, obj)) {
                            ((t6g) vldVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 54:
                        if (x8gVar.i(i7, i4, obj)) {
                            ((t6g) vldVar.b).k(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 55:
                        if (x8gVar.i(i7, i4, obj)) {
                            int k = k(j, obj);
                            t6g t6gVar7 = (t6g) vldVar.b;
                            t6gVar7.j(i7 << 3);
                            if (k >= 0) {
                                t6gVar7.j(k);
                            } else {
                                t6gVar7.l(k);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 56:
                        if (x8gVar.i(i7, i4, obj)) {
                            ((t6g) vldVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 57:
                        if (x8gVar.i(i7, i4, obj)) {
                            ((t6g) vldVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 58:
                        if (x8gVar.i(i7, i4, obj)) {
                            boolean booleanValue = ((Boolean) s9g.g(obj, j)).booleanValue();
                            t6g t6gVar8 = (t6g) vldVar.b;
                            t6gVar8.j(i7 << 3);
                            t6gVar8.a(booleanValue ? (byte) 1 : (byte) 0);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 59:
                        if (x8gVar.i(i7, i4, obj)) {
                            Object object2 = unsafe.getObject(obj, j);
                            if (object2 instanceof String) {
                                ((t6g) vldVar.b).h(i7, (String) object2);
                            } else {
                                ((t6g) vldVar.b).c(i7, (j6g) object2);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 60:
                        if (x8gVar.i(i7, i4, obj)) {
                            vldVar.i(i7, unsafe.getObject(obj, j), x8gVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 61:
                        if (x8gVar.i(i7, i4, obj)) {
                            ((t6g) vldVar.b).c(i7, (j6g) unsafe.getObject(obj, j));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 62:
                        if (x8gVar.i(i7, i4, obj)) {
                            int k2 = k(j, obj);
                            t6g t6gVar9 = (t6g) vldVar.b;
                            t6gVar9.j(i7 << 3);
                            t6gVar9.j(k2);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 63:
                        if (x8gVar.i(i7, i4, obj)) {
                            int k3 = k(j, obj);
                            t6g t6gVar10 = (t6g) vldVar.b;
                            t6gVar10.j(i7 << 3);
                            if (k3 >= 0) {
                                t6gVar10.j(k3);
                            } else {
                                t6gVar10.l(k3);
                            }
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 64:
                        if (x8gVar.i(i7, i4, obj)) {
                            ((t6g) vldVar.b).d(i7, k(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 65:
                        if (x8gVar.i(i7, i4, obj)) {
                            ((t6g) vldVar.b).f(i7, n(j, obj));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 66:
                        if (x8gVar.i(i7, i4, obj)) {
                            int k4 = k(j, obj);
                            int i24 = (k4 << 1) ^ (k4 >> 31);
                            t6g t6gVar11 = (t6g) vldVar.b;
                            t6gVar11.j(i7 << 3);
                            t6gVar11.j(i24);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 67:
                        if (x8gVar.i(i7, i4, obj)) {
                            long n = n(j, obj);
                            ((t6g) vldVar.b).k(i7, (n << 1) ^ (n >> 63));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    case 68:
                        if (x8gVar.i(i7, i4, obj)) {
                            vldVar.f(i7, unsafe.getObject(obj, j), x8gVar.o(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i3 = 1048575;
                    default:
                        i4 += 3;
                        i3 = 1048575;
                }
                x8gVar = this;
                i4 += 3;
                i3 = 1048575;
            } else {
                x8gVar.g.getClass();
                o9g o9gVar = ((h7g) obj).zzc;
                return;
            }
        }
    }

    public final boolean i(int i2, int i3, Object obj) {
        if (s9g.e(obj, this.a[i3 + 2] & 1048575) == i2) {
            return true;
        }
        return false;
    }

    public final int m(int i2) {
        return this.a[i2 + 1];
    }

    public final f9g o(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        f9g f9gVar = (f9g) objArr[i3];
        if (f9gVar != null) {
            return f9gVar;
        }
        f9g a = c9g.c.a((Class) objArr[i3 + 1]);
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
            f9g o = o(i2);
            if (!u(i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    h7g zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                h7g zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        uod.f(this.a[i2], obj2);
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
            f9g o = o(i2);
            if (!i(i3, i2, obj)) {
                if (!h(object)) {
                    unsafe.putObject(obj, m, object);
                } else {
                    h7g zzc = o.zzc();
                    o.c(zzc, object);
                    unsafe.putObject(obj, m, zzc);
                }
                s9g.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, m);
            if (!h(object2)) {
                h7g zzc2 = o.zzc();
                o.c(zzc2, object2);
                unsafe.putObject(obj, m, zzc2);
                object2 = zzc2;
            }
            o.c(object2, object);
            return;
        }
        uod.f(iArr[i2], obj2);
    }

    public final void s(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        s9g.h(obj, j, s9g.e(obj, j) | (1 << (i3 >>> 20)));
    }

    public final boolean t(h7g h7gVar, h7g h7gVar2, int i2) {
        if (u(i2, h7gVar) == u(i2, h7gVar2)) {
            return true;
        }
        return false;
    }

    public final boolean u(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x8g.u(int, java.lang.Object):boolean");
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
    public final h7g zzc() {
        return (h7g) ((h7g) this.c).h(4, null);
    }
}
