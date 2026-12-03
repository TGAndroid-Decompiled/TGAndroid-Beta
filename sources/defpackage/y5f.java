package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;
public final class y5f implements e8f {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final xoe e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final a7f j;
    public final g2f k;
    public final uaf l;
    public final p4f m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 5));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public y5f(int[] iArr, Object[] objArr, int i, int i2, xoe xoeVar, boolean z, int[] iArr2, int i3, int i4, a7f a7fVar, g2f g2fVar, uaf uafVar, dwe dweVar, p4f p4fVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = a7fVar;
        this.k = g2fVar;
        this.l = uafVar;
        this.e = xoeVar;
        this.m = p4fVar;
    }

    public static long A(long j, Object obj) {
        return ((Long) rbf.l(obj, j)).longValue();
    }

    public static yaf B(Object obj) {
        uye uyeVar = (uye) obj;
        yaf yafVar = uyeVar.zzb;
        if (yafVar == yaf.f) {
            yaf b = yaf.b();
            uyeVar.zzb = b;
            return b;
        }
        return yafVar;
    }

    public static Field k(Class cls, String str) {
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
            StringBuilder sb = new StringBuilder(String.valueOf(arrays).length() + name.length() + String.valueOf(str).length() + 40);
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            dl4.i(z00.k(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    public static defpackage.y5f l(defpackage.z7f r33, defpackage.a7f r34, defpackage.g2f r35, defpackage.uaf r36, defpackage.dwe r37, defpackage.p4f r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5f.l(z7f, a7f, g2f, uaf, dwe, p4f):y5f");
    }

    public static void n(int i, Object obj, xc9 xc9Var) {
        if (obj instanceof String) {
            String str = (String) obj;
            sue sueVar = (sue) xc9Var.b;
            sueVar.c(i, 2);
            byte[] bArr = sueVar.b;
            int i2 = sueVar.d;
            try {
                int t = sue.t(str.length() * 3);
                int t2 = sue.t(str.length());
                if (t2 == t) {
                    int i3 = i2 + t2;
                    sueVar.d = i3;
                    int b = ybf.a.b(str, bArr, i3, sueVar.e());
                    sueVar.d = i2;
                    sueVar.g((b - i2) - t2);
                    sueVar.d = b;
                    return;
                }
                sueVar.g(ybf.a(str));
                sueVar.d = ybf.a.b(str, bArr, sueVar.d, sueVar.e());
                return;
            } catch (hcf e) {
                sueVar.d = i2;
                sue.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                byte[] bytes = str.getBytes(nze.a);
                try {
                    sueVar.g(bytes.length);
                    sueVar.k(bytes, 0, bytes.length);
                    return;
                } catch (IndexOutOfBoundsException e2) {
                    throw new tue(e2);
                } catch (tue e3) {
                    throw e3;
                }
            } catch (IndexOutOfBoundsException e4) {
                throw new tue(e4);
            }
        }
        xc9Var.s(i, (zte) obj);
    }

    public static int z(long j, Object obj) {
        return ((Integer) rbf.l(obj, j)).intValue();
    }

    @Override
    public final boolean a(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5f.a(java.lang.Object):boolean");
    }

    @Override
    public final void b(Object obj) {
        int[] iArr;
        int i;
        int i2 = this.h;
        while (true) {
            iArr = this.g;
            i = this.i;
            if (i2 >= i) {
                break;
            }
            long y = y(iArr[i2]) & 1048575;
            Object l = rbf.l(obj, y);
            if (l != null) {
                this.m.getClass();
                ((h4f) l).a = false;
                rbf.d(y, obj, l);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(iArr[i], obj);
            i++;
        }
        this.l.getClass();
        ((uye) obj).zzb.e = false;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, dmd dmdVar) {
        int i3;
        int i4;
        int i5;
        Object obj2;
        int i6;
        int i7;
        int i8;
        int i9;
        Object obj3;
        int i10;
        int i11;
        boolean z;
        Object obj4;
        int i12;
        int i13;
        int i14;
        int i15;
        y5f y5fVar = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i16 = i2;
        dmd dmdVar2 = dmdVar;
        if (y5fVar.f) {
            int i17 = i;
            int i18 = -1;
            int i19 = 0;
            int i20 = 1048575;
            int i21 = 0;
            while (true) {
                Unsafe unsafe = o;
                if (i17 < i16) {
                    int i22 = i17 + 1;
                    int i23 = bArr2[i17];
                    if (i23 < 0) {
                        i22 = udf.d(i23, bArr2, i22, dmdVar2);
                        i23 = dmdVar2.a;
                    }
                    int i24 = i22;
                    int i25 = i23 >>> 3;
                    int i26 = i23 & 7;
                    int i27 = y5fVar.d;
                    int i28 = y5fVar.c;
                    if (i25 > i18) {
                        int i29 = i19 / 3;
                        if (i25 >= i28 && i25 <= i27) {
                            i4 = y5fVar.s(i25, i29);
                        } else {
                            i4 = -1;
                        }
                        i3 = 0;
                    } else if (i25 >= i28 && i25 <= i27) {
                        i3 = 0;
                        i4 = y5fVar.s(i25, 0);
                    } else {
                        i3 = 0;
                        i4 = -1;
                    }
                    int i30 = i4;
                    if (i30 == -1) {
                        i5 = i23;
                        obj2 = obj5;
                        i6 = i21;
                        i7 = i24;
                        i8 = i3;
                    } else {
                        int[] iArr = y5fVar.a;
                        int i31 = iArr[i30 + 1];
                        int i32 = (i31 & 267386880) >>> 20;
                        int i33 = i23;
                        long j = i31 & 1048575;
                        if (i32 <= 17) {
                            int i34 = iArr[i30 + 2];
                            int i35 = 1 << (i34 >>> 20);
                            int i36 = i34 & 1048575;
                            if (i36 != i20) {
                                int i37 = 1048575;
                                i9 = 1;
                                if (i20 != 1048575) {
                                    unsafe.putInt(obj5, i20, i21);
                                    i37 = 1048575;
                                }
                                if (i36 != i37) {
                                    i21 = unsafe.getInt(obj5, i36);
                                }
                                i20 = i36;
                            } else {
                                i9 = 1;
                            }
                            switch (i32) {
                                case 0:
                                    i10 = i25;
                                    if (i26 != i9) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        rbf.c.m(obj5, j, Double.longBitsToDouble(udf.j(i24, bArr2)));
                                        i21 |= i35;
                                        obj5 = obj5;
                                        i17 = i24 + 8;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 1:
                                    i10 = i25;
                                    if (i26 != 5) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        rbf.c.n(obj5, j, Float.intBitsToFloat(udf.a(i24, bArr2)));
                                        i17 = i24 + 4;
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 2:
                                case 3:
                                    i10 = i25;
                                    if (i26 != 0) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        i11 = udf.i(bArr2, i24, dmdVar2);
                                        unsafe.putLong(obj5, j, dmdVar2.b);
                                        i21 |= i35;
                                        i17 = i11;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 4:
                                case 11:
                                    i10 = i25;
                                    if (i26 != 0) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        int h = udf.h(bArr2, i24, dmdVar2);
                                        unsafe.putInt(obj5, j, dmdVar2.a);
                                        i21 |= i35;
                                        i17 = h;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 5:
                                case 14:
                                    i10 = i25;
                                    if (i26 != i9) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        unsafe.putLong(obj5, j, udf.j(i24, bArr2));
                                        i17 = i24 + 8;
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 6:
                                case 13:
                                    i10 = i25;
                                    if (i26 != 5) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        unsafe.putInt(obj5, j, udf.a(i24, bArr2));
                                        i17 = i24 + 4;
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 7:
                                    i10 = i25;
                                    if (i26 != 0) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        i17 = udf.i(bArr2, i24, dmdVar2);
                                        if (dmdVar2.b != 0) {
                                            z = i9;
                                        } else {
                                            z = false;
                                        }
                                        rbf.c.o(obj5, j, z);
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 8:
                                    i10 = i25;
                                    if (i26 != 2) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        if ((i31 & 536870912) == 0) {
                                            i17 = udf.k(bArr2, i24, dmdVar2);
                                        } else {
                                            i17 = udf.l(bArr2, i24, dmdVar2);
                                        }
                                        unsafe.putObject(obj5, j, dmdVar2.c);
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 9:
                                    i10 = i25;
                                    if (i26 != 2) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        i17 = udf.g(y5fVar.m(i30), bArr2, i24, i16, dmdVar2);
                                        Object object = unsafe.getObject(obj5, j);
                                        Object obj6 = dmdVar2.c;
                                        if (object == null) {
                                            unsafe.putObject(obj5, j, obj6);
                                        } else {
                                            unsafe.putObject(obj5, j, nze.b(object, obj6));
                                        }
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 10:
                                    i10 = i25;
                                    if (i26 != 2) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        i17 = udf.m(bArr2, i24, dmdVar2);
                                        unsafe.putObject(obj5, j, dmdVar2.c);
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 12:
                                    i10 = i25;
                                    if (i26 != 0) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        i17 = udf.h(bArr2, i24, dmdVar2);
                                        unsafe.putInt(obj5, j, dmdVar2.a);
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 15:
                                    i10 = i25;
                                    if (i26 != 0) {
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    } else {
                                        i17 = udf.h(bArr2, i24, dmdVar2);
                                        unsafe.putInt(obj5, j, ief.a(dmdVar2.a));
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 16:
                                    if (i26 == 0) {
                                        i11 = udf.i(bArr2, i24, dmdVar2);
                                        long j2 = dmdVar2.b;
                                        i10 = i25;
                                        unsafe.putLong(obj5, j, (j2 >>> i9) ^ (-(j2 & 1)));
                                        i21 |= i35;
                                        i17 = i11;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    } else {
                                        i10 = i25;
                                        obj3 = obj5;
                                        obj2 = obj3;
                                        i6 = i21;
                                        i7 = i24;
                                        i8 = i30;
                                        i25 = i10;
                                        i5 = i33;
                                        break;
                                    }
                                default:
                                    obj3 = obj5;
                                    i10 = i25;
                                    obj2 = obj3;
                                    i6 = i21;
                                    i7 = i24;
                                    i8 = i30;
                                    i25 = i10;
                                    i5 = i33;
                                    break;
                            }
                        } else {
                            Object obj7 = obj5;
                            i10 = i25;
                            if (i32 == 27) {
                                if (i26 == 2) {
                                    r0f r0fVar = (r0f) unsafe.getObject(obj7, j);
                                    if (!r0fVar.zza()) {
                                        int size = r0fVar.size();
                                        if (size == 0) {
                                            i14 = 10;
                                        } else {
                                            i14 = size << 1;
                                        }
                                        r0fVar = r0fVar.zza(i14);
                                        unsafe.putObject(obj7, j, r0fVar);
                                    }
                                    i17 = udf.e(y5fVar.m(i30), i33, bArr2, i24, i16, r0fVar, dmdVar2);
                                    obj5 = obj;
                                    bArr2 = bArr;
                                    i16 = i2;
                                    dmdVar2 = dmdVar;
                                    i19 = i30;
                                    i18 = i10;
                                } else {
                                    obj4 = obj;
                                    i6 = i21;
                                    i12 = i24;
                                    i8 = i30;
                                    i25 = i10;
                                    i5 = i33;
                                    i13 = i20;
                                }
                            } else {
                                i5 = i33;
                                if (i32 <= 49) {
                                    i6 = i21;
                                    i13 = i20;
                                    i25 = i10;
                                    i15 = y5fVar.i(obj, bArr, i24, i2, i5, i25, i26, i30, i31, i32, j, dmdVar);
                                    obj5 = obj;
                                    i8 = i30;
                                    if (i15 == i24) {
                                        obj2 = obj5;
                                        i7 = i15;
                                    } else {
                                        i16 = i2;
                                        dmdVar2 = dmdVar;
                                        i18 = i25;
                                        i17 = i15;
                                        i19 = i8;
                                        i20 = i13;
                                        i21 = i6;
                                        bArr2 = bArr;
                                    }
                                } else {
                                    obj4 = obj;
                                    i6 = i21;
                                    i8 = i30;
                                    i13 = i20;
                                    i12 = i24;
                                    i25 = i10;
                                    if (i32 == 50) {
                                        if (i26 == 2) {
                                            y5fVar.o(j, obj4, i8);
                                            throw null;
                                        }
                                    } else {
                                        i15 = y5fVar.h(obj4, bArr, i12, i2, i5, i25, i26, i31, i32, j, i8, dmdVar);
                                        obj2 = obj4;
                                        if (i15 == i12) {
                                            i7 = i15;
                                        } else {
                                            y5fVar = this;
                                            dmdVar2 = dmdVar;
                                            i18 = i25;
                                            i17 = i15;
                                            obj5 = obj2;
                                            i19 = i8;
                                            i20 = i13;
                                            i21 = i6;
                                            bArr2 = bArr;
                                            i16 = i2;
                                        }
                                    }
                                }
                                i20 = i13;
                            }
                            obj2 = obj4;
                            i7 = i12;
                            i20 = i13;
                        }
                    }
                    bArr2 = bArr;
                    dmdVar2 = dmdVar;
                    i17 = udf.c(i5, bArr, i7, i2, B(obj2), dmdVar);
                    obj5 = obj2;
                    i19 = i8;
                    i21 = i6;
                    y5fVar = this;
                    i16 = i2;
                    i18 = i25;
                } else {
                    int i38 = i16;
                    int i39 = i20;
                    int i40 = i21;
                    Object obj8 = obj5;
                    if (i39 != 1048575) {
                        unsafe.putInt(obj8, i39, i40);
                    }
                    if (i17 == i38) {
                        return;
                    }
                    throw new IOException("Failed to parse the message.");
                }
            }
        } else {
            j(obj5, bArr, i, i16, 0, dmdVar);
        }
    }

    @Override
    public final void d(Object obj, xc9 xc9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        xc9Var.getClass();
        sue sueVar = (sue) xc9Var.b;
        boolean z = this.f;
        uaf uafVar = this.l;
        p4f p4fVar = this.m;
        int[] iArr = this.a;
        int i5 = 1;
        int i6 = 1048575;
        if (z) {
            int length = iArr.length;
            for (int i7 = 0; i7 < length; i7 += 3) {
                int y = y(i7);
                int i8 = iArr[i7];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        if (r(i7, obj)) {
                            long doubleToRawLongBits = Double.doubleToRawLongBits(rbf.c.t(y & 1048575, obj));
                            sueVar.c(i8, 1);
                            sueVar.j(doubleToRawLongBits);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i7, obj)) {
                            int floatToRawIntBits = Float.floatToRawIntBits(rbf.c.r(y & 1048575, obj));
                            sueVar.c(i8, 5);
                            sueVar.l(floatToRawIntBits);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i7, obj)) {
                            long g = rbf.g(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.d(g);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i7, obj)) {
                            long g2 = rbf.g(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.d(g2);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i7, obj)) {
                            int b = rbf.b(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.b(b);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i7, obj)) {
                            long g3 = rbf.g(y & 1048575, obj);
                            sueVar.c(i8, 1);
                            sueVar.j(g3);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i7, obj)) {
                            int b2 = rbf.b(y & 1048575, obj);
                            sueVar.c(i8, 5);
                            sueVar.l(b2);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i7, obj)) {
                            boolean q = rbf.c.q(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.a(q ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i7, obj)) {
                            n(i8, rbf.l(obj, y & 1048575), xc9Var);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i7, obj)) {
                            xc9Var.r(i8, rbf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i7, obj)) {
                            xc9Var.s(i8, (zte) rbf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i7, obj)) {
                            int b3 = rbf.b(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.g(b3);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i7, obj)) {
                            int b4 = rbf.b(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.b(b4);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i7, obj)) {
                            int b5 = rbf.b(y & 1048575, obj);
                            sueVar.c(i8, 5);
                            sueVar.l(b5);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i7, obj)) {
                            long g4 = rbf.g(y & 1048575, obj);
                            sueVar.c(i8, 1);
                            sueVar.j(g4);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i7, obj)) {
                            int b6 = rbf.b(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.g((b6 << 1) ^ (b6 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i7, obj)) {
                            long g5 = rbf.g(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.d((g5 << 1) ^ (g5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i7, obj)) {
                            xc9Var.t(i8, rbf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        n8f.g(i8, (List) rbf.l(obj, y & 1048575), xc9Var, false);
                        break;
                    case 19:
                        n8f.n(i8, (List) rbf.l(obj, y & 1048575), xc9Var, false);
                        break;
                    case 20:
                        n8f.q(i8, (List) rbf.l(obj, y & 1048575), xc9Var, false);
                        break;
                    case 21:
                        n8f.s(i8, (List) rbf.l(obj, y & 1048575), xc9Var, false);
                        break;
                    case 22:
                        n8f.B(i8, (List) rbf.l(obj, y & 1048575), xc9Var, false);
                        break;
                    case 23:
                        n8f.w(i8, (List) rbf.l(obj, y & 1048575), xc9Var, false);
                        break;
                    case 24:
                        n8f.G(i8, (List) rbf.l(obj, y & 1048575), xc9Var, false);
                        break;
                    case 25:
                        n8f.J(i8, (List) rbf.l(obj, y & 1048575), xc9Var, false);
                        break;
                    case 26:
                        n8f.e(i8, (List) rbf.l(obj, y & 1048575), xc9Var);
                        break;
                    case 27:
                        n8f.f(i8, (List) rbf.l(obj, y & 1048575), xc9Var, m(i7));
                        break;
                    case 28:
                        n8f.l(i8, (List) rbf.l(obj, y & 1048575), xc9Var);
                        break;
                    case 29:
                        n8f.E(i8, (List) rbf.l(obj, y & 1048575), xc9Var, false);
                        break;
                    case 30:
                        n8f.I(i8, (List) rbf.l(obj, y & 1048575), xc9Var, false);
                        break;
                    case 31:
                        n8f.H(i8, (List) rbf.l(obj, y & 1048575), xc9Var, false);
                        break;
                    case 32:
                        n8f.y(i8, (List) rbf.l(obj, y & 1048575), xc9Var, false);
                        break;
                    case 33:
                        n8f.F(i8, (List) rbf.l(obj, y & 1048575), xc9Var, false);
                        break;
                    case 34:
                        n8f.u(i8, (List) rbf.l(obj, y & 1048575), xc9Var, false);
                        break;
                    case 35:
                        n8f.g(i8, (List) rbf.l(obj, y & 1048575), xc9Var, true);
                        break;
                    case 36:
                        n8f.n(i8, (List) rbf.l(obj, y & 1048575), xc9Var, true);
                        break;
                    case 37:
                        n8f.q(i8, (List) rbf.l(obj, y & 1048575), xc9Var, true);
                        break;
                    case 38:
                        n8f.s(i8, (List) rbf.l(obj, y & 1048575), xc9Var, true);
                        break;
                    case 39:
                        n8f.B(i8, (List) rbf.l(obj, y & 1048575), xc9Var, true);
                        break;
                    case 40:
                        n8f.w(i8, (List) rbf.l(obj, y & 1048575), xc9Var, true);
                        break;
                    case 41:
                        n8f.G(i8, (List) rbf.l(obj, y & 1048575), xc9Var, true);
                        break;
                    case 42:
                        n8f.J(i8, (List) rbf.l(obj, y & 1048575), xc9Var, true);
                        break;
                    case 43:
                        n8f.E(i8, (List) rbf.l(obj, y & 1048575), xc9Var, true);
                        break;
                    case 44:
                        n8f.I(i8, (List) rbf.l(obj, y & 1048575), xc9Var, true);
                        break;
                    case 45:
                        n8f.H(i8, (List) rbf.l(obj, y & 1048575), xc9Var, true);
                        break;
                    case 46:
                        n8f.y(i8, (List) rbf.l(obj, y & 1048575), xc9Var, true);
                        break;
                    case 47:
                        n8f.F(i8, (List) rbf.l(obj, y & 1048575), xc9Var, true);
                        break;
                    case 48:
                        n8f.u(i8, (List) rbf.l(obj, y & 1048575), xc9Var, true);
                        break;
                    case 49:
                        n8f.m(i8, (List) rbf.l(obj, y & 1048575), xc9Var, m(i7));
                        break;
                    case 50:
                        if (rbf.l(obj, y & 1048575) != null) {
                            Object t = t(i7);
                            p4fVar.getClass();
                            if (t != null) {
                                qkc.c();
                                return;
                            }
                            throw new NoSuchMethodError();
                        }
                        break;
                    case 51:
                        if (q(i8, i7, obj)) {
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) rbf.l(obj, y & 1048575)).doubleValue());
                            sueVar.c(i8, 1);
                            sueVar.j(doubleToRawLongBits2);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i8, i7, obj)) {
                            int floatToRawIntBits2 = Float.floatToRawIntBits(((Float) rbf.l(obj, y & 1048575)).floatValue());
                            sueVar.c(i8, 5);
                            sueVar.l(floatToRawIntBits2);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i8, i7, obj)) {
                            long A = A(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.d(A);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i8, i7, obj)) {
                            long A2 = A(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.d(A2);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i8, i7, obj)) {
                            int z2 = z(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.b(z2);
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i8, i7, obj)) {
                            long A3 = A(y & 1048575, obj);
                            sueVar.c(i8, 1);
                            sueVar.j(A3);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i8, i7, obj)) {
                            int z3 = z(y & 1048575, obj);
                            sueVar.c(i8, 5);
                            sueVar.l(z3);
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i8, i7, obj)) {
                            boolean booleanValue = ((Boolean) rbf.l(obj, y & 1048575)).booleanValue();
                            sueVar.c(i8, 0);
                            sueVar.a(booleanValue ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i8, i7, obj)) {
                            n(i8, rbf.l(obj, y & 1048575), xc9Var);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i8, i7, obj)) {
                            xc9Var.r(i8, rbf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i8, i7, obj)) {
                            xc9Var.s(i8, (zte) rbf.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i8, i7, obj)) {
                            int z4 = z(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.g(z4);
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i8, i7, obj)) {
                            int z5 = z(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.b(z5);
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i8, i7, obj)) {
                            int z6 = z(y & 1048575, obj);
                            sueVar.c(i8, 5);
                            sueVar.l(z6);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i8, i7, obj)) {
                            long A4 = A(y & 1048575, obj);
                            sueVar.c(i8, 1);
                            sueVar.j(A4);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i8, i7, obj)) {
                            int z7 = z(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.g((z7 << 1) ^ (z7 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i8, i7, obj)) {
                            long A5 = A(y & 1048575, obj);
                            sueVar.c(i8, 0);
                            sueVar.d((A5 << 1) ^ (A5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i8, i7, obj)) {
                            xc9Var.t(i8, rbf.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            uafVar.getClass();
            ((uye) obj).zzb.c(xc9Var);
            return;
        }
        int length2 = iArr.length;
        int i9 = 0;
        int i10 = 0;
        int i11 = 1048575;
        while (i9 < length2) {
            int y2 = y(i9);
            int i12 = iArr[i9];
            int i13 = i6;
            int i14 = (y2 & 267386880) >>> 20;
            int i15 = i5;
            Unsafe unsafe = o;
            if (i14 <= 17) {
                int i16 = iArr[i9 + 2];
                i = length2;
                int i17 = i16 & i13;
                if (i17 != i11) {
                    i10 = unsafe.getInt(obj, i17);
                    i11 = i17;
                }
                i2 = i15 << (i16 >>> 20);
            } else {
                i = length2;
                i2 = 0;
            }
            int i18 = i2;
            uaf uafVar2 = uafVar;
            long j = y2 & i13;
            switch (i14) {
                case 0:
                    if ((i10 & i18) != 0) {
                        long doubleToRawLongBits3 = Double.doubleToRawLongBits(rbf.c.t(j, obj));
                        i3 = 1;
                        sueVar.c(i12, 1);
                        sueVar.j(doubleToRawLongBits3);
                        break;
                    }
                    i3 = 1;
                    break;
                case 1:
                    if ((i10 & i18) != 0) {
                        int floatToRawIntBits3 = Float.floatToRawIntBits(rbf.c.r(j, obj));
                        sueVar.c(i12, 5);
                        sueVar.l(floatToRawIntBits3);
                    }
                    i3 = 1;
                    break;
                case 2:
                    if ((i10 & i18) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        sueVar.c(i12, 0);
                        sueVar.d(j2);
                    }
                    i3 = 1;
                    break;
                case 3:
                    if ((i10 & i18) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        sueVar.c(i12, 0);
                        sueVar.d(j3);
                    }
                    i3 = 1;
                    break;
                case 4:
                    if ((i10 & i18) != 0) {
                        int i19 = unsafe.getInt(obj, j);
                        sueVar.c(i12, 0);
                        sueVar.b(i19);
                    }
                    i3 = 1;
                    break;
                case 5:
                    if ((i10 & i18) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        sueVar.c(i12, 1);
                        sueVar.j(j4);
                    }
                    i3 = 1;
                    break;
                case 6:
                    if ((i10 & i18) != 0) {
                        int i20 = unsafe.getInt(obj, j);
                        sueVar.c(i12, 5);
                        sueVar.l(i20);
                    }
                    i3 = 1;
                    break;
                case 7:
                    if ((i10 & i18) != 0) {
                        boolean q2 = rbf.c.q(j, obj);
                        sueVar.c(i12, 0);
                        sueVar.a(q2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 8:
                    if ((i10 & i18) != 0) {
                        n(i12, unsafe.getObject(obj, j), xc9Var);
                    }
                    i3 = 1;
                    break;
                case 9:
                    if ((i10 & i18) != 0) {
                        xc9Var.r(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 10:
                    if ((i10 & i18) != 0) {
                        xc9Var.s(i12, (zte) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 11:
                    if ((i10 & i18) != 0) {
                        int i21 = unsafe.getInt(obj, j);
                        sueVar.c(i12, 0);
                        sueVar.g(i21);
                    }
                    i3 = 1;
                    break;
                case 12:
                    if ((i10 & i18) != 0) {
                        int i22 = unsafe.getInt(obj, j);
                        sueVar.c(i12, 0);
                        sueVar.b(i22);
                    }
                    i3 = 1;
                    break;
                case 13:
                    if ((i10 & i18) != 0) {
                        int i23 = unsafe.getInt(obj, j);
                        sueVar.c(i12, 5);
                        sueVar.l(i23);
                    }
                    i3 = 1;
                    break;
                case 14:
                    if ((i10 & i18) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        sueVar.c(i12, 1);
                        sueVar.j(j5);
                    }
                    i3 = 1;
                    break;
                case 15:
                    if ((i10 & i18) != 0) {
                        int i24 = unsafe.getInt(obj, j);
                        sueVar.c(i12, 0);
                        sueVar.g((i24 << 1) ^ (i24 >> 31));
                    }
                    i3 = 1;
                    break;
                case 16:
                    if ((i10 & i18) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        sueVar.c(i12, 0);
                        sueVar.d((j6 << 1) ^ (j6 >> 63));
                    }
                    i3 = 1;
                    break;
                case 17:
                    if ((i10 & i18) != 0) {
                        xc9Var.t(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 18:
                    n8f.g(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, false);
                    i3 = 1;
                    break;
                case 19:
                    n8f.n(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, false);
                    i3 = 1;
                    break;
                case 20:
                    n8f.q(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, false);
                    i3 = 1;
                    break;
                case 21:
                    n8f.s(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, false);
                    i3 = 1;
                    break;
                case 22:
                    n8f.B(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, false);
                    i3 = 1;
                    break;
                case 23:
                    n8f.w(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, false);
                    i3 = 1;
                    break;
                case 24:
                    n8f.G(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, false);
                    i3 = 1;
                    break;
                case 25:
                    n8f.J(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, false);
                    i3 = 1;
                    break;
                case 26:
                    n8f.e(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var);
                    i3 = 1;
                    break;
                case 27:
                    n8f.f(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, m(i9));
                    i3 = 1;
                    break;
                case 28:
                    n8f.l(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var);
                    i3 = 1;
                    break;
                case 29:
                    n8f.E(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, false);
                    i3 = 1;
                    break;
                case 30:
                    n8f.I(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, false);
                    i3 = 1;
                    break;
                case 31:
                    n8f.H(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, false);
                    i3 = 1;
                    break;
                case 32:
                    n8f.y(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, false);
                    i3 = 1;
                    break;
                case 33:
                    n8f.F(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, false);
                    i3 = 1;
                    break;
                case 34:
                    n8f.u(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, false);
                    i3 = 1;
                    break;
                case 35:
                    boolean z8 = i15;
                    n8f.g(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, z8);
                    i4 = z8;
                    i3 = i4;
                    break;
                case 36:
                    boolean z9 = i15;
                    n8f.n(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, z9);
                    i4 = z9;
                    i3 = i4;
                    break;
                case 37:
                    boolean z10 = i15;
                    n8f.q(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, z10);
                    i4 = z10;
                    i3 = i4;
                    break;
                case 38:
                    boolean z11 = i15;
                    n8f.s(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, z11);
                    i4 = z11;
                    i3 = i4;
                    break;
                case 39:
                    boolean z12 = i15;
                    n8f.B(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, z12);
                    i4 = z12;
                    i3 = i4;
                    break;
                case 40:
                    boolean z13 = i15;
                    n8f.w(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, z13);
                    i4 = z13;
                    i3 = i4;
                    break;
                case 41:
                    boolean z14 = i15;
                    n8f.G(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, z14);
                    i4 = z14;
                    i3 = i4;
                    break;
                case 42:
                    boolean z15 = i15;
                    n8f.J(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, z15);
                    i4 = z15;
                    i3 = i4;
                    break;
                case 43:
                    boolean z16 = i15;
                    n8f.E(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, z16);
                    i4 = z16;
                    i3 = i4;
                    break;
                case 44:
                    boolean z17 = i15;
                    n8f.I(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, z17);
                    i4 = z17;
                    i3 = i4;
                    break;
                case 45:
                    boolean z18 = i15;
                    n8f.H(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, z18);
                    i4 = z18;
                    i3 = i4;
                    break;
                case 46:
                    boolean z19 = i15;
                    n8f.y(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, z19);
                    i4 = z19;
                    i3 = i4;
                    break;
                case 47:
                    boolean z20 = i15;
                    n8f.F(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, z20);
                    i4 = z20;
                    i3 = i4;
                    break;
                case 48:
                    i4 = 1;
                    n8f.u(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, true);
                    i3 = i4;
                    break;
                case 49:
                    n8f.m(iArr[i9], (List) unsafe.getObject(obj, j), xc9Var, m(i9));
                    i3 = 1;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object t2 = t(i9);
                        p4fVar.getClass();
                        if (t2 != null) {
                            qkc.c();
                            return;
                        }
                        throw new NoSuchMethodError();
                    }
                    i3 = 1;
                    break;
                case 51:
                    if (q(i12, i9, obj)) {
                        long doubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) rbf.l(obj, j)).doubleValue());
                        sueVar.c(i12, 1);
                        sueVar.j(doubleToRawLongBits4);
                    }
                    i3 = 1;
                    break;
                case 52:
                    if (q(i12, i9, obj)) {
                        int floatToRawIntBits4 = Float.floatToRawIntBits(((Float) rbf.l(obj, j)).floatValue());
                        sueVar.c(i12, 5);
                        sueVar.l(floatToRawIntBits4);
                    }
                    i3 = 1;
                    break;
                case 53:
                    if (q(i12, i9, obj)) {
                        long A6 = A(j, obj);
                        sueVar.c(i12, 0);
                        sueVar.d(A6);
                    }
                    i3 = 1;
                    break;
                case 54:
                    if (q(i12, i9, obj)) {
                        long A7 = A(j, obj);
                        sueVar.c(i12, 0);
                        sueVar.d(A7);
                    }
                    i3 = 1;
                    break;
                case 55:
                    if (q(i12, i9, obj)) {
                        int z21 = z(j, obj);
                        sueVar.c(i12, 0);
                        sueVar.b(z21);
                    }
                    i3 = 1;
                    break;
                case 56:
                    if (q(i12, i9, obj)) {
                        long A8 = A(j, obj);
                        sueVar.c(i12, 1);
                        sueVar.j(A8);
                    }
                    i3 = 1;
                    break;
                case 57:
                    if (q(i12, i9, obj)) {
                        int z22 = z(j, obj);
                        sueVar.c(i12, 5);
                        sueVar.l(z22);
                    }
                    i3 = 1;
                    break;
                case 58:
                    if (q(i12, i9, obj)) {
                        boolean booleanValue2 = ((Boolean) rbf.l(obj, j)).booleanValue();
                        sueVar.c(i12, 0);
                        sueVar.a(booleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 59:
                    if (q(i12, i9, obj)) {
                        n(i12, unsafe.getObject(obj, j), xc9Var);
                    }
                    i3 = 1;
                    break;
                case 60:
                    if (q(i12, i9, obj)) {
                        xc9Var.r(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 61:
                    if (q(i12, i9, obj)) {
                        xc9Var.s(i12, (zte) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 62:
                    if (q(i12, i9, obj)) {
                        int z23 = z(j, obj);
                        sueVar.c(i12, 0);
                        sueVar.g(z23);
                    }
                    i3 = 1;
                    break;
                case 63:
                    if (q(i12, i9, obj)) {
                        int z24 = z(j, obj);
                        sueVar.c(i12, 0);
                        sueVar.b(z24);
                    }
                    i3 = 1;
                    break;
                case 64:
                    if (q(i12, i9, obj)) {
                        int z25 = z(j, obj);
                        sueVar.c(i12, 5);
                        sueVar.l(z25);
                    }
                    i3 = 1;
                    break;
                case 65:
                    if (q(i12, i9, obj)) {
                        long A9 = A(j, obj);
                        sueVar.c(i12, i15);
                        sueVar.j(A9);
                    }
                    i3 = 1;
                    break;
                case 66:
                    if (q(i12, i9, obj)) {
                        int z26 = z(j, obj);
                        sueVar.c(i12, 0);
                        sueVar.g((z26 << 1) ^ (z26 >> 31));
                    }
                    i3 = i15;
                    break;
                case 67:
                    if (q(i12, i9, obj)) {
                        long A10 = A(j, obj);
                        sueVar.c(i12, 0);
                        sueVar.d((A10 << i15) ^ (A10 >> 63));
                    }
                    i3 = i15;
                    break;
                case 68:
                    if (q(i12, i9, obj)) {
                        xc9Var.t(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = i15;
                    break;
                default:
                    i3 = i15;
                    break;
            }
            i9 += 3;
            uafVar = uafVar2;
            i5 = i3;
            i6 = i13;
            length2 = i;
        }
        uafVar.getClass();
        ((uye) obj).zzb.c(xc9Var);
    }

    @Override
    public final void e(uye uyeVar, uye uyeVar2) {
        uye uyeVar3;
        uyeVar2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int y = y(i);
                long j = y & 1048575;
                int i2 = iArr[i];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            bgc bgcVar = rbf.c;
                            bgcVar.m(uyeVar3, j, bgcVar.t(j, uyeVar2));
                            u(uyeVar3, i);
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 1:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            bgc bgcVar2 = rbf.c;
                            bgcVar2.n(uyeVar3, j, bgcVar2.r(j, uyeVar2));
                            u(uyeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 2:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            rbf.c.a.putLong(uyeVar3, j, rbf.g(j, uyeVar2));
                            u(uyeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 3:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            rbf.c.a.putLong(uyeVar3, j, rbf.g(j, uyeVar2));
                            u(uyeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 4:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            rbf.c(j, uyeVar3, rbf.b(j, uyeVar2));
                            u(uyeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 5:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            rbf.c.a.putLong(uyeVar3, j, rbf.g(j, uyeVar2));
                            u(uyeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 6:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            rbf.c(j, uyeVar3, rbf.b(j, uyeVar2));
                            u(uyeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 7:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            bgc bgcVar3 = rbf.c;
                            bgcVar3.o(uyeVar3, j, bgcVar3.q(j, uyeVar2));
                            u(uyeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 8:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            rbf.d(j, uyeVar3, rbf.l(uyeVar2, j));
                            u(uyeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 9:
                        uyeVar3 = uyeVar;
                        p(uyeVar3, uyeVar2, i);
                        continue;
                        i += 3;
                        uyeVar = uyeVar3;
                    case 10:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            rbf.d(j, uyeVar3, rbf.l(uyeVar2, j));
                            u(uyeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 11:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            rbf.c(j, uyeVar3, rbf.b(j, uyeVar2));
                            u(uyeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 12:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            rbf.c(j, uyeVar3, rbf.b(j, uyeVar2));
                            u(uyeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 13:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            rbf.c(j, uyeVar3, rbf.b(j, uyeVar2));
                            u(uyeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 14:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            rbf.c.a.putLong(uyeVar3, j, rbf.g(j, uyeVar2));
                            u(uyeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 15:
                        uyeVar3 = uyeVar;
                        if (r(i, uyeVar2)) {
                            rbf.c(j, uyeVar3, rbf.b(j, uyeVar2));
                            u(uyeVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        uyeVar = uyeVar3;
                    case 16:
                        if (r(i, uyeVar2)) {
                            uyeVar3 = uyeVar;
                            rbf.c.a.putLong(uyeVar3, j, rbf.g(j, uyeVar2));
                            u(uyeVar3, i);
                            continue;
                            i += 3;
                            uyeVar = uyeVar3;
                        }
                        break;
                    case 17:
                        p(uyeVar, uyeVar2, i);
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
                        this.k.a(uyeVar, uyeVar2, j);
                        break;
                    case 50:
                        Class cls = n8f.a;
                        Object l = rbf.l(uyeVar, j);
                        Object l2 = rbf.l(uyeVar2, j);
                        this.m.getClass();
                        rbf.d(j, uyeVar, p4f.a(l, l2));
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
                        if (q(i2, i, uyeVar2)) {
                            rbf.d(j, uyeVar, rbf.l(uyeVar2, j));
                            rbf.c(iArr[i + 2] & 1048575, uyeVar, i2);
                            break;
                        }
                        break;
                    case 60:
                        v(uyeVar, uyeVar2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i2, i, uyeVar2)) {
                            rbf.d(j, uyeVar, rbf.l(uyeVar2, j));
                            rbf.c(iArr[i + 2] & 1048575, uyeVar, i2);
                            break;
                        }
                        break;
                    case 68:
                        v(uyeVar, uyeVar2, i);
                        break;
                }
                uyeVar3 = uyeVar;
                i += 3;
                uyeVar = uyeVar3;
            } else {
                n8f.h(this.l, uyeVar, uyeVar2);
                return;
            }
        }
    }

    @Override
    public final boolean f(defpackage.uye r12, defpackage.uye r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5f.f(uye, uye):boolean");
    }

    @Override
    public final int g(defpackage.uye r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5f.g(uye):int");
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, dmd dmdVar) {
        int i9;
        int i10;
        int i11;
        long j2 = this.a[i8 + 2] & 1048575;
        Object obj2 = null;
        boolean z = true;
        Unsafe unsafe = o;
        switch (i7) {
            case 51:
                i9 = i;
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(udf.j(i9, bArr))));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(udf.a(i10, bArr))));
                    i11 = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                i11 = udf.i(bArr, i, dmdVar);
                unsafe.putObject(obj, j, Long.valueOf(dmdVar.b));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                i11 = udf.h(bArr, i, dmdVar);
                unsafe.putObject(obj, j, Integer.valueOf(dmdVar.a));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(udf.j(i9, bArr)));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 57:
            case 64:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(udf.a(i10, bArr)));
                    i11 = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i10;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                i11 = udf.i(bArr, i, dmdVar);
                if (dmdVar.b == 0) {
                    z = false;
                }
                unsafe.putObject(obj, j, Boolean.valueOf(z));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int h = udf.h(bArr, i, dmdVar);
                int i12 = dmdVar.a;
                if (i12 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!ybf.a.c(h, h + i12, bArr)) {
                            throw m0f.c();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, h, i12, nze.a));
                    h += i12;
                }
                unsafe.putInt(obj, j2, i4);
                return h;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int g = udf.g(m(i8), bArr, i, i2, dmdVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                Object obj3 = dmdVar.c;
                if (obj2 == null) {
                    unsafe.putObject(obj, j, obj3);
                } else {
                    unsafe.putObject(obj, j, nze.b(obj2, obj3));
                }
                unsafe.putInt(obj, j2, i4);
                return g;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                i11 = udf.m(bArr, i, dmdVar);
                unsafe.putObject(obj, j, dmdVar.c);
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int h2 = udf.h(bArr, i, dmdVar);
                int i13 = dmdVar.a;
                jee w = w(i8);
                if (w != null && !w.a(i13)) {
                    B(obj).a(i3, Long.valueOf(i13));
                    return h2;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i13));
                i11 = h2;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                i11 = udf.h(bArr, i, dmdVar);
                unsafe.putObject(obj, j, Integer.valueOf(ief.a(dmdVar.a)));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                i11 = udf.i(bArr, i, dmdVar);
                long j3 = dmdVar.b;
                unsafe.putObject(obj, j, Long.valueOf((j3 >>> 1) ^ (-(j3 & 1))));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 68:
                if (i5 == 3) {
                    i11 = udf.f(m(i8), bArr, i, i2, (i3 & (-8)) | 4, dmdVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj4 = dmdVar.c;
                    if (obj2 == null) {
                        unsafe.putObject(obj, j, obj4);
                    } else {
                        unsafe.putObject(obj, j, nze.b(obj2, obj4));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i;
            default:
                return i;
        }
    }

    public final int i(java.lang.Object r13, byte[] r14, int r15, int r16, int r17, int r18, int r19, int r20, long r21, int r23, long r24, defpackage.dmd r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5f.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, dmd):int");
    }

    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, dmd dmdVar) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        int i5;
        y5f y5fVar;
        Object obj2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int[] iArr2;
        int i12;
        int i13;
        Unsafe unsafe2;
        byte[] bArr2;
        dmd dmdVar2;
        int i14;
        int i15;
        byte[] bArr3;
        int i16;
        Object obj3;
        int i17;
        int i18;
        int i19;
        int h;
        y5f y5fVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i20 = i2;
        dmd dmdVar3 = dmdVar;
        int i21 = i;
        int i22 = -1;
        int i23 = 0;
        int i24 = 0;
        int i25 = 1048575;
        int i26 = 0;
        while (true) {
            int[] iArr3 = y5fVar2.a;
            Unsafe unsafe3 = o;
            if (i21 < i20) {
                int i27 = i21 + 1;
                int i28 = bArr4[i21];
                if (i28 < 0) {
                    i27 = udf.d(i28, bArr4, i27, dmdVar3);
                    i28 = dmdVar3.a;
                }
                int i29 = i27;
                int i30 = i28;
                int i31 = i30 >>> 3;
                int i32 = i30 & 7;
                int i33 = y5fVar2.d;
                int i34 = y5fVar2.c;
                if (i31 > i22) {
                    i7 = (i31 < i34 || i31 > i33) ? -1 : y5fVar2.s(i31, i23 / 3);
                    i6 = 0;
                } else if (i31 < i34 || i31 > i33) {
                    i6 = 0;
                    i7 = -1;
                } else {
                    i6 = 0;
                    i7 = y5fVar2.s(i31, 0);
                }
                if (i7 == -1) {
                    iArr = iArr3;
                    i8 = i30;
                    i4 = i25;
                    unsafe = unsafe3;
                    i5 = i6;
                    i9 = i31;
                    y5fVar = y5fVar2;
                    obj2 = obj4;
                    i10 = i29;
                    i11 = i5;
                } else {
                    int i35 = iArr3[i7 + 1];
                    int i36 = (i35 & 267386880) >>> 20;
                    long j = i35 & 1048575;
                    if (i36 <= 17) {
                        int i37 = iArr3[i7 + 2];
                        int i38 = 1 << (i37 >>> 20);
                        int i39 = i37 & 1048575;
                        if (i39 != i25) {
                            iArr2 = iArr3;
                            if (i25 != 1048575) {
                                unsafe3.putInt(obj4, i25, i26);
                            }
                            i13 = i39;
                            i12 = unsafe3.getInt(obj4, i39);
                        } else {
                            iArr2 = iArr3;
                            i12 = i26;
                            i13 = i25;
                        }
                        switch (i36) {
                            case 0:
                                bArr2 = bArr;
                                i8 = i30;
                                dmdVar2 = dmdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    rbf.c.m(obj4, j, Double.longBitsToDouble(udf.j(i14, bArr2)));
                                    i21 = i14 + 8;
                                    int i40 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40;
                                    i20 = i2;
                                    dmdVar3 = dmdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41 = i14;
                                    obj2 = obj4;
                                    i10 = i41;
                                    y5fVar = y5fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 1:
                                bArr2 = bArr;
                                i8 = i30;
                                dmdVar2 = dmdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    rbf.c.n(obj4, j, Float.intBitsToFloat(udf.a(i14, bArr2)));
                                    i21 = i14 + 4;
                                    int i402 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402;
                                    i20 = i2;
                                    dmdVar3 = dmdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412 = i14;
                                    obj2 = obj4;
                                    i10 = i412;
                                    y5fVar = y5fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 2:
                            case 3:
                                i8 = i30;
                                dmdVar2 = dmdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int i42 = udf.i(bArr, i14, dmdVar2);
                                    unsafe2.putLong(obj4, j, dmdVar2.b);
                                    int i43 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i43;
                                    i20 = i2;
                                    i21 = i42;
                                    dmdVar3 = dmdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122 = i14;
                                    obj2 = obj4;
                                    i10 = i4122;
                                    y5fVar = y5fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 4:
                            case 11:
                                i8 = i30;
                                dmdVar2 = dmdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 0) {
                                    int h2 = udf.h(bArr, i14, dmdVar2);
                                    unsafe2.putInt(obj4, j, dmdVar2.a);
                                    int i44 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i44;
                                    i20 = i2;
                                    i21 = h2;
                                    dmdVar3 = dmdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i41222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222;
                                    y5fVar = y5fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i8 = i30;
                                dmdVar2 = dmdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 1) {
                                    unsafe2.putLong(obj4, j, udf.j(i14, bArr2));
                                    i21 = i14 + 8;
                                    int i4022 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022;
                                    i20 = i2;
                                    dmdVar3 = dmdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i412222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222;
                                    y5fVar = y5fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i8 = i30;
                                dmdVar2 = dmdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i29;
                                if (i32 == 5) {
                                    unsafe2.putInt(obj4, j, udf.a(i14, bArr2));
                                    i21 = i14 + 4;
                                    int i40222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i40222;
                                    i20 = i2;
                                    dmdVar3 = dmdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    int i4122222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222;
                                    y5fVar = y5fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 7:
                                bArr2 = bArr;
                                i8 = i30;
                                i15 = i29;
                                dmdVar2 = dmdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 0) {
                                    i21 = udf.i(bArr2, i15, dmdVar2);
                                    rbf.c.o(obj4, j, dmdVar2.b != 0);
                                    int i402222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i402222;
                                    i20 = i2;
                                    dmdVar3 = dmdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222;
                                    y5fVar = y5fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 8:
                                bArr2 = bArr;
                                i8 = i30;
                                i15 = i29;
                                dmdVar2 = dmdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i32 == 2) {
                                    if ((i35 & 536870912) == 0) {
                                        i21 = udf.k(bArr2, i15, dmdVar2);
                                    } else {
                                        i21 = udf.l(bArr2, i15, dmdVar2);
                                    }
                                    unsafe2.putObject(obj4, j, dmdVar2.c);
                                    int i4022222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr2;
                                    i25 = i4022222;
                                    i20 = i2;
                                    dmdVar3 = dmdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i412222222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222222;
                                    y5fVar = y5fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 9:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                dmdVar2 = dmdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = udf.g(y5fVar2.m(i11), bArr3, i15, i16, dmdVar2);
                                    if ((i12 & i38) == 0) {
                                        unsafe2.putObject(obj4, j, dmdVar2.c);
                                    } else {
                                        unsafe2.putObject(obj4, j, nze.b(unsafe2.getObject(obj4, j), dmdVar2.c));
                                    }
                                    int i45 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45;
                                    i20 = i16;
                                    dmdVar3 = dmdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222;
                                    y5fVar = y5fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 10:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                dmdVar2 = dmdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 2) {
                                    i21 = udf.m(bArr3, i15, dmdVar2);
                                    unsafe2.putObject(obj4, j, dmdVar2.c);
                                    int i452 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i452;
                                    i20 = i16;
                                    dmdVar3 = dmdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i41222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222222;
                                    y5fVar = y5fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 12:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                dmdVar2 = dmdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = udf.h(bArr3, i15, dmdVar2);
                                    int i46 = dmdVar2.a;
                                    jee w = y5fVar2.w(i11);
                                    if (w != null && !w.a(i46)) {
                                        B(obj4).a(i8, Long.valueOf(i46));
                                        bArr4 = bArr3;
                                        i20 = i16;
                                        i23 = i11;
                                        i25 = i13;
                                        i26 = i12;
                                        i24 = i8;
                                        i22 = i31;
                                        dmdVar3 = dmdVar2;
                                        break;
                                    } else {
                                        unsafe2.putInt(obj4, j, i46);
                                        int i4522 = i13;
                                        i26 = i12 | i38;
                                        bArr4 = bArr3;
                                        i25 = i4522;
                                        i20 = i16;
                                        dmdVar3 = dmdVar2;
                                        i23 = i11;
                                        i24 = i8;
                                        i22 = i31;
                                        break;
                                    }
                                } else {
                                    i14 = i15;
                                    int i412222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222222222;
                                    y5fVar = y5fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                                break;
                            case 15:
                                bArr3 = bArr;
                                i8 = i30;
                                i15 = i29;
                                dmdVar2 = dmdVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i32 == 0) {
                                    i21 = udf.h(bArr3, i15, dmdVar2);
                                    unsafe2.putInt(obj4, j, ief.a(dmdVar2.a));
                                    int i45222 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr3;
                                    i25 = i45222;
                                    i20 = i16;
                                    dmdVar3 = dmdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i14 = i15;
                                    int i4122222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4122222222222;
                                    y5fVar = y5fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 16:
                                i8 = i30;
                                i15 = i29;
                                if (i32 == 0) {
                                    int i47 = udf.i(bArr, i15, dmdVar);
                                    int i48 = i7;
                                    long j2 = dmdVar.b;
                                    dmdVar2 = dmdVar;
                                    obj4 = obj;
                                    i11 = i48;
                                    i16 = i2;
                                    unsafe3.putLong(obj4, j, (j2 >>> 1) ^ (-(j2 & 1)));
                                    int i49 = i13;
                                    i26 = i12 | i38;
                                    bArr4 = bArr;
                                    i25 = i49;
                                    i21 = i47;
                                    i20 = i16;
                                    dmdVar3 = dmdVar2;
                                    i23 = i11;
                                    i24 = i8;
                                    i22 = i31;
                                    break;
                                } else {
                                    i11 = i7;
                                    unsafe2 = unsafe3;
                                    i14 = i15;
                                    int i41222222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i41222222222222;
                                    y5fVar = y5fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 17:
                                if (i32 == 3) {
                                    i21 = udf.f(y5fVar2.m(i7), bArr, i29, i2, (i31 << 3) | 4, dmdVar);
                                    if ((i12 & i38) == 0) {
                                        unsafe3.putObject(obj4, j, dmdVar.c);
                                    } else {
                                        unsafe3.putObject(obj4, j, nze.b(unsafe3.getObject(obj4, j), dmdVar.c));
                                    }
                                    int i50 = i12 | i38;
                                    i23 = i7;
                                    dmdVar3 = dmdVar;
                                    bArr4 = bArr;
                                    i25 = i13;
                                    i24 = i30;
                                    i22 = i31;
                                    i26 = i50;
                                    i20 = i2;
                                    break;
                                } else {
                                    i8 = i30;
                                    i11 = i7;
                                    unsafe2 = unsafe3;
                                    i14 = i29;
                                    int i412222222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i412222222222222;
                                    y5fVar = y5fVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i31;
                                    i4 = i13;
                                    i26 = i12;
                                    i5 = 0;
                                    break;
                                }
                            default:
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i8 = i30;
                                i14 = i29;
                                int i4122222222222222 = i14;
                                obj2 = obj4;
                                i10 = i4122222222222222;
                                y5fVar = y5fVar2;
                                unsafe = unsafe2;
                                iArr = iArr2;
                                i9 = i31;
                                i4 = i13;
                                i26 = i12;
                                i5 = 0;
                                break;
                        }
                    } else {
                        dmd dmdVar4 = dmdVar3;
                        i8 = i30;
                        i11 = i7;
                        if (i36 == 27) {
                            if (i32 == 2) {
                                r0f r0fVar = (r0f) unsafe3.getObject(obj4, j);
                                if (!r0fVar.zza()) {
                                    int size = r0fVar.size();
                                    r0fVar = r0fVar.zza(size == 0 ? 10 : size << 1);
                                    unsafe3.putObject(obj4, j, r0fVar);
                                }
                                obj4 = obj;
                                i20 = i2;
                                dmdVar3 = dmdVar;
                                i21 = udf.e(y5fVar2.m(i11), i8, bArr, i29, i2, r0fVar, dmdVar4);
                                i23 = i11;
                                i24 = i8;
                                i22 = i31;
                                bArr4 = bArr;
                            } else {
                                obj3 = obj;
                                unsafe = unsafe3;
                                i17 = i29;
                                i18 = i26;
                                iArr = iArr3;
                                i19 = i31;
                                i4 = i25;
                                i5 = 0;
                                y5fVar = y5fVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            }
                        } else if (i36 <= 49) {
                            unsafe = unsafe3;
                            i18 = i26;
                            iArr = iArr3;
                            i4 = i25;
                            i5 = 0;
                            h = y5fVar2.i(obj, bArr, i29, i2, i8, i31, i32, i11, i35, i36, j, dmdVar);
                            obj4 = obj;
                            i8 = i8;
                            i22 = i31;
                            i11 = i11;
                            if (h == i29) {
                                y5fVar = y5fVar2;
                                obj2 = obj4;
                                i9 = i22;
                                i10 = h;
                            } else {
                                bArr4 = bArr;
                                i20 = i2;
                                dmdVar3 = dmdVar;
                                i21 = h;
                                i23 = i11;
                                i24 = i8;
                                i25 = i4;
                                i26 = i18;
                            }
                        } else {
                            obj3 = obj;
                            unsafe = unsafe3;
                            i18 = i26;
                            iArr = iArr3;
                            i4 = i25;
                            i17 = i29;
                            i19 = i31;
                            i5 = 0;
                            if (i36 == 50) {
                                if (i32 == 2) {
                                    y5fVar2.o(j, obj3, i11);
                                    throw null;
                                }
                                y5fVar = y5fVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            } else {
                                i9 = i19;
                                h = y5fVar2.h(obj3, bArr, i17, i2, i8, i9, i32, i35, i36, j, i11, dmdVar);
                                y5fVar = y5fVar2;
                                obj2 = obj3;
                                i11 = i11;
                                if (h == i17) {
                                    i10 = h;
                                } else {
                                    bArr4 = bArr;
                                    i20 = i2;
                                    dmdVar3 = dmdVar;
                                    i22 = i9;
                                    i21 = h;
                                    y5fVar2 = y5fVar;
                                    obj4 = obj2;
                                    i23 = i11;
                                    i24 = i8;
                                    i25 = i4;
                                    i26 = i18;
                                }
                            }
                        }
                        i26 = i18;
                    }
                }
                if (i8 != i3 || i3 == 0) {
                    bArr4 = bArr;
                    dmdVar3 = dmdVar;
                    i20 = i2;
                    i22 = i9;
                    y5fVar2 = y5fVar;
                    i23 = i11;
                    i24 = i8;
                    i25 = i4;
                    i21 = udf.c(i8, bArr4, i10, i2, B(obj2), dmdVar);
                    obj4 = obj2;
                } else {
                    i20 = i2;
                    i21 = i10;
                    i24 = i8;
                }
            } else {
                i4 = i25;
                unsafe = unsafe3;
                iArr = iArr3;
                i5 = 0;
                y5fVar = y5fVar2;
                obj2 = obj4;
            }
        }
        int i51 = i4;
        if (i51 != 1048575) {
            unsafe.putInt(obj2, i51, i26);
        }
        for (int i52 = y5fVar.h; i52 < y5fVar.i; i52++) {
            int i53 = y5fVar.g[i52];
            int i54 = iArr[i53];
            Object l = rbf.l(obj2, y5fVar.y(i53) & 1048575);
            if (l != null && y5fVar.w(i53) != null) {
                y5fVar.m.getClass();
                h4f h4fVar = (h4f) l;
                if (y5fVar.t(i53) != null) {
                    qkc.c();
                    return i5;
                }
                throw new NoSuchMethodError();
            }
        }
        if (i3 == 0) {
            if (i21 != i20) {
                throw new IOException("Failed to parse the message.");
            }
        } else if (i21 > i20 || i24 != i3) {
            throw new IOException("Failed to parse the message.");
        }
        return i21;
    }

    public final e8f m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        e8f e8fVar = (e8f) objArr[i2];
        if (e8fVar != null) {
            return e8fVar;
        }
        e8f a = m7f.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final void o(long j, Object obj, int i) {
        h4f h4fVar;
        Object t = t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((h4f) object).a) {
            h4f h4fVar2 = h4f.b;
            if (h4fVar2.isEmpty()) {
                h4fVar = new h4f();
            } else {
                ?? linkedHashMap = new LinkedHashMap(h4fVar2);
                linkedHashMap.a = true;
                h4fVar = linkedHashMap;
            }
            p4f.a(h4fVar, object);
            unsafe.putObject(obj, j, h4fVar);
        }
        if (t == null) {
            throw new NoSuchMethodError();
        }
        throw new ClassCastException();
    }

    public final void p(uye uyeVar, uye uyeVar2, int i) {
        long y = y(i) & 1048575;
        if (r(i, uyeVar2)) {
            Object l = rbf.l(uyeVar, y);
            Object l2 = rbf.l(uyeVar2, y);
            if (l != null && l2 != null) {
                rbf.d(y, uyeVar, nze.b(l, l2));
                u(uyeVar, i);
            } else if (l2 != null) {
                rbf.d(y, uyeVar, l2);
                u(uyeVar, i);
            }
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (rbf.b(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5f.r(int, java.lang.Object):boolean");
    }

    public final int s(int i, int i2) {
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

    public final Object t(int i) {
        return this.b[(i / 3) << 1];
    }

    public final void u(uye uyeVar, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        rbf.c(j, uyeVar, rbf.b(j, uyeVar) | (1 << (i2 >>> 20)));
    }

    public final void v(uye uyeVar, uye uyeVar2, int i) {
        int[] iArr;
        Object obj;
        int y = y(i);
        int i2 = this.a[i];
        long j = y & 1048575;
        if (q(i2, i, uyeVar2)) {
            if (q(i2, i, uyeVar)) {
                obj = rbf.l(uyeVar, j);
            } else {
                obj = null;
            }
            Object l = rbf.l(uyeVar2, j);
            if (obj != null && l != null) {
                rbf.d(j, uyeVar, nze.b(obj, l));
                rbf.c(iArr[i + 2] & 1048575, uyeVar, i2);
            } else if (l != null) {
                rbf.d(j, uyeVar, l);
                rbf.c(iArr[i + 2] & 1048575, uyeVar, i2);
            }
        }
    }

    public final jee w(int i) {
        return (jee) this.b[((i / 3) << 1) + 1];
    }

    public final boolean x(uye uyeVar, uye uyeVar2, int i) {
        if (r(i, uyeVar) == r(i, uyeVar2)) {
            return true;
        }
        return false;
    }

    public final int y(int i) {
        return this.a[i + 1];
    }

    @Override
    public final Object zza() {
        this.j.getClass();
        return ((uye) this.e).d(4);
    }

    @Override
    public final int zzb(Object obj) {
        uaf uafVar;
        int i;
        int i2;
        int o2;
        int t;
        int f;
        int i3;
        int t2;
        int i4;
        int t3;
        int f2;
        int i5;
        int t4;
        int o3;
        int n2;
        int i6;
        uaf uafVar2 = this.l;
        p4f p4fVar = this.m;
        int i7 = 267386880;
        int i8 = 1048575;
        int[] iArr = this.a;
        int i9 = 1;
        boolean z = this.f;
        Unsafe unsafe = o;
        if (z) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < iArr.length) {
                int y = y(i10);
                int i12 = (y & i7) >>> 20;
                int i13 = i7;
                int i14 = iArr[i10];
                int i15 = i8;
                int[] iArr2 = iArr;
                long j = y & i8;
                if (i12 >= fxe.b.a && i12 <= fxe.c.a) {
                    int i16 = iArr2[i10 + 2];
                }
                switch (i12) {
                    case 0:
                        if (r(i10, obj)) {
                            i11 = ttb.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i10, obj)) {
                            i11 = ttb.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i10, obj)) {
                            long g = rbf.g(j, obj);
                            t4 = sue.t(i14 << 3);
                            o3 = sue.o(g);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i10, obj)) {
                            n2 = sue.n(i14, rbf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i10, obj)) {
                            int b = rbf.b(j, obj);
                            t4 = sue.t(i14 << 3);
                            o3 = sue.p(b);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i10, obj)) {
                            n2 = sue.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i10, obj)) {
                            n2 = sue.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i10, obj)) {
                            i11 = ttb.A(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i10, obj)) {
                            Object l = rbf.l(obj, j);
                            if (l instanceof zte) {
                                n2 = sue.i(i14, (zte) l);
                                i11 += n2;
                                break;
                            } else {
                                t4 = sue.t(i14 << 3);
                                o3 = sue.f((String) l);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i10, obj)) {
                            n2 = n8f.a(i14, rbf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i10, obj)) {
                            n2 = sue.i(i14, (zte) rbf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i10, obj)) {
                            n2 = sue.s(i14, rbf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i10, obj)) {
                            int b2 = rbf.b(j, obj);
                            t4 = sue.t(i14 << 3);
                            o3 = sue.p(b2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i10, obj)) {
                            i11 = ttb.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i10, obj)) {
                            i11 = ttb.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i10, obj)) {
                            n2 = sue.u(i14, rbf.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i10, obj)) {
                            n2 = sue.q(i14, rbf.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i10, obj)) {
                            n2 = sue.h(i14, (xoe) rbf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        n2 = n8f.C(i14, (List) rbf.l(obj, j));
                        i11 += n2;
                        break;
                    case 19:
                        n2 = n8f.z(i14, (List) rbf.l(obj, j));
                        i11 += n2;
                        break;
                    case 20:
                        List list = (List) rbf.l(obj, j);
                        Class cls = n8f.a;
                        if (list.size() != 0) {
                            n2 = t5f.a(i14, list.size(), n8f.c(list));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 21:
                        List list2 = (List) rbf.l(obj, j);
                        Class cls2 = n8f.a;
                        int size = list2.size();
                        if (size != 0) {
                            n2 = t5f.a(i14, size, n8f.k(list2));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 22:
                        List list3 = (List) rbf.l(obj, j);
                        Class cls3 = n8f.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            n2 = t5f.a(i14, size2, n8f.t(list3));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 23:
                        n2 = n8f.C(i14, (List) rbf.l(obj, j));
                        i11 += n2;
                        break;
                    case 24:
                        n2 = n8f.z(i14, (List) rbf.l(obj, j));
                        i11 += n2;
                        break;
                    case 25:
                        Class cls4 = n8f.a;
                        int size3 = ((List) rbf.l(obj, j)).size();
                        if (size3 != 0) {
                            n2 = (sue.t(i14 << 3) + 1) * size3;
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 26:
                        n2 = n8f.j(i14, (List) rbf.l(obj, j));
                        i11 += n2;
                        break;
                    case 27:
                        n2 = n8f.b(i14, (List) rbf.l(obj, j), m(i10));
                        i11 += n2;
                        break;
                    case 28:
                        n2 = n8f.o(i14, (List) rbf.l(obj, j));
                        i11 += n2;
                        break;
                    case 29:
                        List list4 = (List) rbf.l(obj, j);
                        Class cls5 = n8f.a;
                        int size4 = list4.size();
                        if (size4 != 0) {
                            n2 = t5f.a(i14, size4, n8f.v(list4));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 30:
                        List list5 = (List) rbf.l(obj, j);
                        Class cls6 = n8f.a;
                        int size5 = list5.size();
                        if (size5 != 0) {
                            n2 = t5f.a(i14, size5, n8f.r(list5));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 31:
                        n2 = n8f.z(i14, (List) rbf.l(obj, j));
                        i11 += n2;
                        break;
                    case 32:
                        n2 = n8f.C(i14, (List) rbf.l(obj, j));
                        i11 += n2;
                        break;
                    case 33:
                        List list6 = (List) rbf.l(obj, j);
                        Class cls7 = n8f.a;
                        int size6 = list6.size();
                        if (size6 != 0) {
                            n2 = t5f.a(i14, size6, n8f.x(list6));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 34:
                        List list7 = (List) rbf.l(obj, j);
                        Class cls8 = n8f.a;
                        int size7 = list7.size();
                        if (size7 != 0) {
                            n2 = t5f.a(i14, size7, n8f.p(list7));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 35:
                        int D = n8f.D((List) unsafe.getObject(obj, j));
                        if (D > 0) {
                            i11 = t5f.b(D, sue.m(i14), D, i11);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int A = n8f.A((List) unsafe.getObject(obj, j));
                        if (A > 0) {
                            i11 = t5f.b(A, sue.m(i14), A, i11);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int c = n8f.c((List) unsafe.getObject(obj, j));
                        if (c > 0) {
                            i11 = t5f.b(c, sue.m(i14), c, i11);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int k = n8f.k((List) unsafe.getObject(obj, j));
                        if (k > 0) {
                            i11 = t5f.b(k, sue.m(i14), k, i11);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int t5 = n8f.t((List) unsafe.getObject(obj, j));
                        if (t5 > 0) {
                            i11 = t5f.b(t5, sue.m(i14), t5, i11);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int D2 = n8f.D((List) unsafe.getObject(obj, j));
                        if (D2 > 0) {
                            i11 = t5f.b(D2, sue.m(i14), D2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int A2 = n8f.A((List) unsafe.getObject(obj, j));
                        if (A2 > 0) {
                            i11 = t5f.b(A2, sue.m(i14), A2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls9 = n8f.a;
                        int size8 = ((List) unsafe.getObject(obj, j)).size();
                        if (size8 > 0) {
                            i11 = t5f.b(size8, sue.m(i14), size8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int v = n8f.v((List) unsafe.getObject(obj, j));
                        if (v > 0) {
                            i11 = t5f.b(v, sue.m(i14), v, i11);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int r = n8f.r((List) unsafe.getObject(obj, j));
                        if (r > 0) {
                            i11 = t5f.b(r, sue.m(i14), r, i11);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int A3 = n8f.A((List) unsafe.getObject(obj, j));
                        if (A3 > 0) {
                            i11 = t5f.b(A3, sue.m(i14), A3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int D3 = n8f.D((List) unsafe.getObject(obj, j));
                        if (D3 > 0) {
                            i11 = t5f.b(D3, sue.m(i14), D3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int x = n8f.x((List) unsafe.getObject(obj, j));
                        if (x > 0) {
                            i11 = t5f.b(x, sue.m(i14), x, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p = n8f.p((List) unsafe.getObject(obj, j));
                        if (p > 0) {
                            i11 = t5f.b(p, sue.m(i14), p, i11);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list8 = (List) rbf.l(obj, j);
                        e8f m = m(i10);
                        Class cls10 = n8f.a;
                        int size9 = list8.size();
                        if (size9 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i17 = 0; i17 < size9; i17++) {
                                i6 = sue.h(i14, (xoe) list8.get(i17), m) + i6;
                            }
                        }
                        i11 = i6 + i11;
                        break;
                    case 50:
                        Object l2 = rbf.l(obj, j);
                        Object t6 = t(i10);
                        p4fVar.getClass();
                        p4f.b(l2, t6);
                        break;
                    case 51:
                        if (q(i14, i10, obj)) {
                            i11 = ttb.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i14, i10, obj)) {
                            i11 = ttb.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i14, i10, obj)) {
                            long A4 = A(j, obj);
                            t4 = sue.t(i14 << 3);
                            o3 = sue.o(A4);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i14, i10, obj)) {
                            n2 = sue.n(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i14, i10, obj)) {
                            int z2 = z(j, obj);
                            t4 = sue.t(i14 << 3);
                            o3 = sue.p(z2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i14, i10, obj)) {
                            n2 = sue.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i14, i10, obj)) {
                            n2 = sue.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i14, i10, obj)) {
                            i11 = ttb.A(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i14, i10, obj)) {
                            Object l3 = rbf.l(obj, j);
                            if (l3 instanceof zte) {
                                n2 = sue.i(i14, (zte) l3);
                                i11 += n2;
                                break;
                            } else {
                                t4 = sue.t(i14 << 3);
                                o3 = sue.f((String) l3);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i14, i10, obj)) {
                            n2 = n8f.a(i14, rbf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i14, i10, obj)) {
                            n2 = sue.i(i14, (zte) rbf.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i14, i10, obj)) {
                            n2 = sue.s(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i14, i10, obj)) {
                            int z3 = z(j, obj);
                            t4 = sue.t(i14 << 3);
                            o3 = sue.p(z3);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i14, i10, obj)) {
                            i11 = ttb.A(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i14, i10, obj)) {
                            i11 = ttb.A(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i14, i10, obj)) {
                            n2 = sue.u(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i14, i10, obj)) {
                            n2 = sue.q(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i14, i10, obj)) {
                            n2 = sue.h(i14, (xoe) rbf.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                }
                i10 += 3;
                i7 = i13;
                i8 = i15;
                iArr = iArr2;
            }
            uafVar2.getClass();
            return ((uye) obj).zzb.d() + i11;
        }
        int i18 = 1048575;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        while (i19 < iArr.length) {
            int y2 = y(i19);
            int i22 = iArr[i19];
            int i23 = (y2 & 267386880) >>> 20;
            int i24 = i9;
            if (i23 <= 17) {
                int i25 = iArr[i19 + 2];
                int i26 = i25 & 1048575;
                i = i24 << (i25 >>> 20);
                uafVar = uafVar2;
                if (i26 != i18) {
                    i21 = unsafe.getInt(obj, i26);
                    i18 = i26;
                }
            } else {
                uafVar = uafVar2;
                i = 0;
            }
            long j2 = y2 & 1048575;
            switch (i23) {
                case 0:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = ttb.A(i22 << 3, 8, i20);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = ttb.A(i22 << 3, 4, i20);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = sue.o(unsafe.getLong(obj, j2)) + sue.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = sue.n(i22, unsafe.getLong(obj, j2));
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = sue.p(unsafe.getInt(obj, j2)) + sue.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = sue.r(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = sue.v(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i & i21) != 0) {
                        i2 = 1;
                        i20 = ttb.A(i22 << 3, 1, i20);
                        break;
                    }
                    i2 = 1;
                    break;
                case 8:
                    if ((i & i21) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof zte) {
                            i3 = sue.i(i22, (zte) object);
                            i20 += i3;
                        } else {
                            t = sue.t(i22 << 3);
                            f = sue.f((String) object);
                            i3 = f + t;
                            i20 += i3;
                        }
                    }
                    i2 = 1;
                    break;
                case 9:
                    if ((i & i21) != 0) {
                        i3 = n8f.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 10:
                    if ((i & i21) != 0) {
                        i3 = sue.i(i22, (zte) unsafe.getObject(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 11:
                    if ((i & i21) != 0) {
                        i3 = sue.s(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 12:
                    if ((i & i21) != 0) {
                        int i27 = unsafe.getInt(obj, j2);
                        t = sue.t(i22 << 3);
                        f = sue.p(i27);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 13:
                    if ((i & i21) != 0) {
                        i20 = ttb.A(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 14:
                    if ((i & i21) != 0) {
                        i20 = ttb.A(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 15:
                    if ((i & i21) != 0) {
                        i3 = sue.u(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 16:
                    if ((i & i21) != 0) {
                        i3 = sue.q(i22, unsafe.getLong(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 17:
                    if ((i & i21) != 0) {
                        i3 = sue.h(i22, (xoe) unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 18:
                    i3 = n8f.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 19:
                    i3 = n8f.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 20:
                    List list9 = (List) unsafe.getObject(obj, j2);
                    Class cls11 = n8f.a;
                    if (list9.size() != 0) {
                        i3 = t5f.a(i22, list9.size(), n8f.c(list9));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 21:
                    List list10 = (List) unsafe.getObject(obj, j2);
                    Class cls12 = n8f.a;
                    int size10 = list10.size();
                    if (size10 != 0) {
                        i3 = t5f.a(i22, size10, n8f.k(list10));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 22:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    Class cls13 = n8f.a;
                    int size11 = list11.size();
                    if (size11 != 0) {
                        i3 = t5f.a(i22, size11, n8f.t(list11));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 23:
                    i3 = n8f.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 24:
                    i3 = n8f.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 25:
                    Class cls14 = n8f.a;
                    int size12 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size12 == 0) {
                        t2 = 0;
                    } else {
                        t2 = (sue.t(i22 << 3) + 1) * size12;
                    }
                    i20 += t2;
                    i2 = 1;
                    break;
                case 26:
                    i3 = n8f.j(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 27:
                    i3 = n8f.b(i22, (List) unsafe.getObject(obj, j2), m(i19));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 28:
                    i3 = n8f.o(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 29:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    Class cls15 = n8f.a;
                    int size13 = list12.size();
                    if (size13 != 0) {
                        i3 = t5f.a(i22, size13, n8f.v(list12));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 30:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    Class cls16 = n8f.a;
                    int size14 = list13.size();
                    if (size14 != 0) {
                        i3 = t5f.a(i22, size14, n8f.r(list13));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 31:
                    i3 = n8f.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 32:
                    i3 = n8f.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 33:
                    List list14 = (List) unsafe.getObject(obj, j2);
                    Class cls17 = n8f.a;
                    int size15 = list14.size();
                    if (size15 != 0) {
                        i3 = t5f.a(i22, size15, n8f.x(list14));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 34:
                    List list15 = (List) unsafe.getObject(obj, j2);
                    Class cls18 = n8f.a;
                    int size16 = list15.size();
                    if (size16 != 0) {
                        i3 = t5f.a(i22, size16, n8f.p(list15));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 35:
                    int D4 = n8f.D((List) unsafe.getObject(obj, j2));
                    if (D4 > 0) {
                        i20 = t5f.b(D4, sue.m(i22), D4, i20);
                    }
                    i2 = 1;
                    break;
                case 36:
                    int A5 = n8f.A((List) unsafe.getObject(obj, j2));
                    if (A5 > 0) {
                        i20 = t5f.b(A5, sue.m(i22), A5, i20);
                    }
                    i2 = 1;
                    break;
                case 37:
                    int c2 = n8f.c((List) unsafe.getObject(obj, j2));
                    if (c2 > 0) {
                        i20 = t5f.b(c2, sue.m(i22), c2, i20);
                    }
                    i2 = 1;
                    break;
                case 38:
                    int k2 = n8f.k((List) unsafe.getObject(obj, j2));
                    if (k2 > 0) {
                        i20 = t5f.b(k2, sue.m(i22), k2, i20);
                    }
                    i2 = 1;
                    break;
                case 39:
                    int t7 = n8f.t((List) unsafe.getObject(obj, j2));
                    if (t7 > 0) {
                        i20 = t5f.b(t7, sue.m(i22), t7, i20);
                    }
                    i2 = 1;
                    break;
                case 40:
                    int D5 = n8f.D((List) unsafe.getObject(obj, j2));
                    if (D5 > 0) {
                        i20 = t5f.b(D5, sue.m(i22), D5, i20);
                    }
                    i2 = 1;
                    break;
                case 41:
                    int A6 = n8f.A((List) unsafe.getObject(obj, j2));
                    if (A6 > 0) {
                        i20 = t5f.b(A6, sue.m(i22), A6, i20);
                    }
                    i2 = 1;
                    break;
                case 42:
                    Class cls19 = n8f.a;
                    int size17 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size17 > 0) {
                        i20 = t5f.b(size17, sue.m(i22), size17, i20);
                    }
                    i2 = 1;
                    break;
                case 43:
                    int v2 = n8f.v((List) unsafe.getObject(obj, j2));
                    if (v2 > 0) {
                        i20 = t5f.b(v2, sue.m(i22), v2, i20);
                    }
                    i2 = 1;
                    break;
                case 44:
                    int r2 = n8f.r((List) unsafe.getObject(obj, j2));
                    if (r2 > 0) {
                        i20 = t5f.b(r2, sue.m(i22), r2, i20);
                    }
                    i2 = 1;
                    break;
                case 45:
                    int A7 = n8f.A((List) unsafe.getObject(obj, j2));
                    if (A7 > 0) {
                        i20 = t5f.b(A7, sue.m(i22), A7, i20);
                    }
                    i2 = 1;
                    break;
                case 46:
                    int D6 = n8f.D((List) unsafe.getObject(obj, j2));
                    if (D6 > 0) {
                        i20 = t5f.b(D6, sue.m(i22), D6, i20);
                    }
                    i2 = 1;
                    break;
                case 47:
                    int x2 = n8f.x((List) unsafe.getObject(obj, j2));
                    if (x2 > 0) {
                        i20 = t5f.b(x2, sue.m(i22), x2, i20);
                    }
                    i2 = 1;
                    break;
                case 48:
                    int p2 = n8f.p((List) unsafe.getObject(obj, j2));
                    if (p2 > 0) {
                        i20 = t5f.b(p2, sue.m(i22), p2, i20);
                    }
                    i2 = 1;
                    break;
                case 49:
                    List list16 = (List) unsafe.getObject(obj, j2);
                    e8f m2 = m(i19);
                    Class cls20 = n8f.a;
                    int size18 = list16.size();
                    if (size18 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i28 = 0; i28 < size18; i28++) {
                            i4 += sue.h(i22, (xoe) list16.get(i28), m2);
                        }
                    }
                    i20 += i4;
                    i2 = 1;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j2);
                    Object t8 = t(i19);
                    p4fVar.getClass();
                    p4f.b(object2, t8);
                    i2 = 1;
                    break;
                case 51:
                    if (q(i22, i19, obj)) {
                        i20 = ttb.A(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 52:
                    if (q(i22, i19, obj)) {
                        i20 = ttb.A(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 53:
                    if (q(i22, i19, obj)) {
                        i3 = sue.o(A(j2, obj)) + sue.t(i22 << 3);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 54:
                    if (q(i22, i19, obj)) {
                        i3 = sue.n(i22, A(j2, obj));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 55:
                    if (q(i22, i19, obj)) {
                        int z4 = z(j2, obj);
                        t = sue.t(i22 << 3);
                        f = sue.p(z4);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 56:
                    if (q(i22, i19, obj)) {
                        i3 = sue.r(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 57:
                    if (q(i22, i19, obj)) {
                        i3 = sue.v(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 58:
                    if (q(i22, i19, obj)) {
                        i20 = ttb.A(i22 << 3, i24, i20);
                        i2 = i24;
                        break;
                    }
                    i2 = 1;
                    break;
                case 59:
                    if (q(i22, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof zte) {
                            i5 = sue.i(i22, (zte) object3);
                            i20 += i5;
                        } else {
                            t3 = sue.t(i22 << 3);
                            f2 = sue.f((String) object3);
                            i5 = f2 + t3;
                            i20 += i5;
                        }
                    }
                    i2 = i24;
                    break;
                case 60:
                    if (q(i22, i19, obj)) {
                        i5 = n8f.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 61:
                    if (q(i22, i19, obj)) {
                        i5 = sue.i(i22, (zte) unsafe.getObject(obj, j2));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 62:
                    if (q(i22, i19, obj)) {
                        i5 = sue.s(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 63:
                    if (q(i22, i19, obj)) {
                        int z5 = z(j2, obj);
                        t3 = sue.t(i22 << 3);
                        f2 = sue.p(z5);
                        i5 = f2 + t3;
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 64:
                    if (q(i22, i19, obj)) {
                        i20 = ttb.A(i22 << 3, 4, i20);
                    }
                    i2 = i24;
                    break;
                case 65:
                    if (q(i22, i19, obj)) {
                        i20 = ttb.A(i22 << 3, 8, i20);
                    }
                    i2 = i24;
                    break;
                case 66:
                    if (q(i22, i19, obj)) {
                        i5 = sue.u(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 67:
                    if (q(i22, i19, obj)) {
                        i5 = sue.q(i22, A(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 68:
                    if (q(i22, i19, obj)) {
                        i5 = sue.h(i22, (xoe) unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                default:
                    i2 = i24;
                    break;
            }
            i19 += 3;
            i9 = i2;
            uafVar2 = uafVar;
        }
        uafVar2.getClass();
        return ((uye) obj).zzb.d() + i20;
    }
}
