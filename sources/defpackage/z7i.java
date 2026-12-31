package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;
public final class z7i implements gai {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final zqh e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final c9i j;
    public final i4i k;
    public final uci l;
    public final q6i m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new ahf((byte) 4));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public z7i(int[] iArr, Object[] objArr, int i, int i2, zqh zqhVar, boolean z, int[] iArr2, int i3, int i4, c9i c9iVar, i4i i4iVar, uci uciVar, fyh fyhVar, q6i q6iVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = c9iVar;
        this.k = i4iVar;
        this.l = uciVar;
        this.e = zqhVar;
        this.m = q6iVar;
    }

    public static long A(long j, Object obj) {
        return ((Long) rdi.l(obj, j)).longValue();
    }

    public static yci B(Object obj) {
        w0i w0iVar = (w0i) obj;
        yci yciVar = w0iVar.zzb;
        if (yciVar == yci.f) {
            yci b = yci.b();
            w0iVar.zzb = b;
            return b;
        }
        return yciVar;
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
            tk4.h(c50.k(sb, " not found. Known fields are ", arrays));
            return null;
        }
    }

    public static defpackage.z7i l(defpackage.bai r33, defpackage.c9i r34, defpackage.i4i r35, defpackage.uci r36, defpackage.fyh r37, defpackage.q6i r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7i.l(bai, c9i, i4i, uci, fyh, q6i):z7i");
    }

    public static void n(int i, Object obj, kig kigVar) {
        if (obj instanceof String) {
            String str = (String) obj;
            uwh uwhVar = (uwh) kigVar.b;
            uwhVar.c(i, 2);
            byte[] bArr = uwhVar.b;
            int i2 = uwhVar.d;
            try {
                int t = uwh.t(str.length() * 3);
                int t2 = uwh.t(str.length());
                if (t2 == t) {
                    int i3 = i2 + t2;
                    uwhVar.d = i3;
                    int b = zdi.a.b(str, bArr, i3, uwhVar.e());
                    uwhVar.d = i2;
                    uwhVar.g((b - i2) - t2);
                    uwhVar.d = b;
                    return;
                }
                uwhVar.g(zdi.a(str));
                uwhVar.d = zdi.a.b(str, bArr, uwhVar.d, uwhVar.e());
                return;
            } catch (hei e) {
                uwhVar.d = i2;
                uwh.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                byte[] bytes = str.getBytes(p1i.a);
                try {
                    uwhVar.g(bytes.length);
                    uwhVar.k(bytes, 0, bytes.length);
                    return;
                } catch (IndexOutOfBoundsException e2) {
                    throw new vwh(e2);
                } catch (vwh e3) {
                    throw e3;
                }
            } catch (IndexOutOfBoundsException e4) {
                throw new vwh(e4);
            }
        }
        kigVar.b(i, (bwh) obj);
    }

    public static int z(long j, Object obj) {
        return ((Integer) rdi.l(obj, j)).intValue();
    }

    @Override
    public final boolean a(java.lang.Object r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7i.a(java.lang.Object):boolean");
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
            Object l = rdi.l(obj, y);
            if (l != null) {
                this.m.getClass();
                ((i6i) l).a = false;
                rdi.d(y, obj, l);
            }
            i2++;
        }
        int length = iArr.length;
        while (i < length) {
            this.k.b(iArr[i], obj);
            i++;
        }
        this.l.getClass();
        ((w0i) obj).zzb.e = false;
    }

    @Override
    public final void c(Object obj, byte[] bArr, int i, int i2, kog kogVar) {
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
        z7i z7iVar = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i16 = i2;
        kog kogVar2 = kogVar;
        if (z7iVar.f) {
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
                        i22 = dli.d(i23, bArr2, i22, kogVar2);
                        i23 = kogVar2.a;
                    }
                    int i24 = i22;
                    int i25 = i23 >>> 3;
                    int i26 = i23 & 7;
                    int i27 = z7iVar.d;
                    int i28 = z7iVar.c;
                    if (i25 > i18) {
                        int i29 = i19 / 3;
                        if (i25 >= i28 && i25 <= i27) {
                            i4 = z7iVar.s(i25, i29);
                        } else {
                            i4 = -1;
                        }
                        i3 = 0;
                    } else if (i25 >= i28 && i25 <= i27) {
                        i3 = 0;
                        i4 = z7iVar.s(i25, 0);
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
                        int[] iArr = z7iVar.a;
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
                                        rdi.c.m(obj5, j, Double.longBitsToDouble(dli.j(i24, bArr2)));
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
                                        rdi.c.n(obj5, j, Float.intBitsToFloat(dli.a(i24, bArr2)));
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
                                        i11 = dli.i(bArr2, i24, kogVar2);
                                        unsafe.putLong(obj5, j, kogVar2.b);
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
                                        int h = dli.h(bArr2, i24, kogVar2);
                                        unsafe.putInt(obj5, j, kogVar2.a);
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
                                        unsafe.putLong(obj5, j, dli.j(i24, bArr2));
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
                                        unsafe.putInt(obj5, j, dli.a(i24, bArr2));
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
                                        i17 = dli.i(bArr2, i24, kogVar2);
                                        if (kogVar2.b != 0) {
                                            z = i9;
                                        } else {
                                            z = false;
                                        }
                                        rdi.c.o(obj5, j, z);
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
                                            i17 = dli.k(bArr2, i24, kogVar2);
                                        } else {
                                            i17 = dli.l(bArr2, i24, kogVar2);
                                        }
                                        unsafe.putObject(obj5, j, kogVar2.c);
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
                                        i17 = dli.g(z7iVar.m(i30), bArr2, i24, i16, kogVar2);
                                        Object object = unsafe.getObject(obj5, j);
                                        Object obj6 = kogVar2.c;
                                        if (object == null) {
                                            unsafe.putObject(obj5, j, obj6);
                                        } else {
                                            unsafe.putObject(obj5, j, p1i.b(object, obj6));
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
                                        i17 = dli.m(bArr2, i24, kogVar2);
                                        unsafe.putObject(obj5, j, kogVar2.c);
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
                                        i17 = dli.h(bArr2, i24, kogVar2);
                                        unsafe.putInt(obj5, j, kogVar2.a);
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
                                        i17 = dli.h(bArr2, i24, kogVar2);
                                        unsafe.putInt(obj5, j, kli.a(kogVar2.a));
                                        i21 |= i35;
                                        i19 = i30;
                                        i18 = i10;
                                        break;
                                    }
                                case 16:
                                    if (i26 == 0) {
                                        i11 = dli.i(bArr2, i24, kogVar2);
                                        long j2 = kogVar2.b;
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
                                    u2i u2iVar = (u2i) unsafe.getObject(obj7, j);
                                    if (!u2iVar.zza()) {
                                        int size = u2iVar.size();
                                        if (size == 0) {
                                            i14 = 10;
                                        } else {
                                            i14 = size << 1;
                                        }
                                        u2iVar = u2iVar.zza(i14);
                                        unsafe.putObject(obj7, j, u2iVar);
                                    }
                                    i17 = dli.e(z7iVar.m(i30), i33, bArr2, i24, i16, u2iVar, kogVar2);
                                    obj5 = obj;
                                    bArr2 = bArr;
                                    i16 = i2;
                                    kogVar2 = kogVar;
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
                                    i15 = z7iVar.i(obj, bArr, i24, i2, i5, i25, i26, i30, i31, i32, j, kogVar);
                                    obj5 = obj;
                                    i8 = i30;
                                    if (i15 == i24) {
                                        obj2 = obj5;
                                        i7 = i15;
                                    } else {
                                        i16 = i2;
                                        kogVar2 = kogVar;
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
                                            z7iVar.o(j, obj4, i8);
                                            throw null;
                                        }
                                    } else {
                                        i15 = z7iVar.h(obj4, bArr, i12, i2, i5, i25, i26, i31, i32, j, i8, kogVar);
                                        obj2 = obj4;
                                        if (i15 == i12) {
                                            i7 = i15;
                                        } else {
                                            z7iVar = this;
                                            kogVar2 = kogVar;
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
                    kogVar2 = kogVar;
                    i17 = dli.c(i5, bArr, i7, i2, B(obj2), kogVar);
                    obj5 = obj2;
                    i19 = i8;
                    i21 = i6;
                    z7iVar = this;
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
            j(obj5, bArr, i, i16, 0, kogVar);
        }
    }

    @Override
    public final boolean d(defpackage.w0i r12, defpackage.w0i r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7i.d(w0i, w0i):boolean");
    }

    @Override
    public final void e(Object obj, kig kigVar) {
        int i;
        int i2;
        int i3;
        int i4;
        kigVar.getClass();
        uwh uwhVar = (uwh) kigVar.b;
        boolean z = this.f;
        uci uciVar = this.l;
        q6i q6iVar = this.m;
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
                            long doubleToRawLongBits = Double.doubleToRawLongBits(rdi.c.t(y & 1048575, obj));
                            uwhVar.c(i8, 1);
                            uwhVar.j(doubleToRawLongBits);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i7, obj)) {
                            int floatToRawIntBits = Float.floatToRawIntBits(rdi.c.r(y & 1048575, obj));
                            uwhVar.c(i8, 5);
                            uwhVar.l(floatToRawIntBits);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i7, obj)) {
                            long g = rdi.g(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.d(g);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i7, obj)) {
                            long g2 = rdi.g(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.d(g2);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i7, obj)) {
                            int b = rdi.b(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.b(b);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i7, obj)) {
                            long g3 = rdi.g(y & 1048575, obj);
                            uwhVar.c(i8, 1);
                            uwhVar.j(g3);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i7, obj)) {
                            int b2 = rdi.b(y & 1048575, obj);
                            uwhVar.c(i8, 5);
                            uwhVar.l(b2);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i7, obj)) {
                            boolean q = rdi.c.q(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.a(q ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i7, obj)) {
                            n(i8, rdi.l(obj, y & 1048575), kigVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i7, obj)) {
                            kigVar.a(i8, rdi.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i7, obj)) {
                            kigVar.b(i8, (bwh) rdi.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i7, obj)) {
                            int b3 = rdi.b(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.g(b3);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i7, obj)) {
                            int b4 = rdi.b(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.b(b4);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i7, obj)) {
                            int b5 = rdi.b(y & 1048575, obj);
                            uwhVar.c(i8, 5);
                            uwhVar.l(b5);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i7, obj)) {
                            long g4 = rdi.g(y & 1048575, obj);
                            uwhVar.c(i8, 1);
                            uwhVar.j(g4);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i7, obj)) {
                            int b6 = rdi.b(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.g((b6 << 1) ^ (b6 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i7, obj)) {
                            long g5 = rdi.g(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.d((g5 << 1) ^ (g5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i7, obj)) {
                            kigVar.c(i8, rdi.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        oai.g(i8, (List) rdi.l(obj, y & 1048575), kigVar, false);
                        break;
                    case 19:
                        oai.n(i8, (List) rdi.l(obj, y & 1048575), kigVar, false);
                        break;
                    case 20:
                        oai.q(i8, (List) rdi.l(obj, y & 1048575), kigVar, false);
                        break;
                    case 21:
                        oai.s(i8, (List) rdi.l(obj, y & 1048575), kigVar, false);
                        break;
                    case 22:
                        oai.B(i8, (List) rdi.l(obj, y & 1048575), kigVar, false);
                        break;
                    case 23:
                        oai.w(i8, (List) rdi.l(obj, y & 1048575), kigVar, false);
                        break;
                    case 24:
                        oai.G(i8, (List) rdi.l(obj, y & 1048575), kigVar, false);
                        break;
                    case 25:
                        oai.J(i8, (List) rdi.l(obj, y & 1048575), kigVar, false);
                        break;
                    case 26:
                        oai.e(i8, (List) rdi.l(obj, y & 1048575), kigVar);
                        break;
                    case 27:
                        oai.f(i8, (List) rdi.l(obj, y & 1048575), kigVar, m(i7));
                        break;
                    case 28:
                        oai.l(i8, (List) rdi.l(obj, y & 1048575), kigVar);
                        break;
                    case 29:
                        oai.E(i8, (List) rdi.l(obj, y & 1048575), kigVar, false);
                        break;
                    case 30:
                        oai.I(i8, (List) rdi.l(obj, y & 1048575), kigVar, false);
                        break;
                    case 31:
                        oai.H(i8, (List) rdi.l(obj, y & 1048575), kigVar, false);
                        break;
                    case 32:
                        oai.y(i8, (List) rdi.l(obj, y & 1048575), kigVar, false);
                        break;
                    case 33:
                        oai.F(i8, (List) rdi.l(obj, y & 1048575), kigVar, false);
                        break;
                    case 34:
                        oai.u(i8, (List) rdi.l(obj, y & 1048575), kigVar, false);
                        break;
                    case 35:
                        oai.g(i8, (List) rdi.l(obj, y & 1048575), kigVar, true);
                        break;
                    case 36:
                        oai.n(i8, (List) rdi.l(obj, y & 1048575), kigVar, true);
                        break;
                    case 37:
                        oai.q(i8, (List) rdi.l(obj, y & 1048575), kigVar, true);
                        break;
                    case 38:
                        oai.s(i8, (List) rdi.l(obj, y & 1048575), kigVar, true);
                        break;
                    case 39:
                        oai.B(i8, (List) rdi.l(obj, y & 1048575), kigVar, true);
                        break;
                    case 40:
                        oai.w(i8, (List) rdi.l(obj, y & 1048575), kigVar, true);
                        break;
                    case 41:
                        oai.G(i8, (List) rdi.l(obj, y & 1048575), kigVar, true);
                        break;
                    case 42:
                        oai.J(i8, (List) rdi.l(obj, y & 1048575), kigVar, true);
                        break;
                    case 43:
                        oai.E(i8, (List) rdi.l(obj, y & 1048575), kigVar, true);
                        break;
                    case 44:
                        oai.I(i8, (List) rdi.l(obj, y & 1048575), kigVar, true);
                        break;
                    case 45:
                        oai.H(i8, (List) rdi.l(obj, y & 1048575), kigVar, true);
                        break;
                    case 46:
                        oai.y(i8, (List) rdi.l(obj, y & 1048575), kigVar, true);
                        break;
                    case 47:
                        oai.F(i8, (List) rdi.l(obj, y & 1048575), kigVar, true);
                        break;
                    case 48:
                        oai.u(i8, (List) rdi.l(obj, y & 1048575), kigVar, true);
                        break;
                    case 49:
                        oai.m(i8, (List) rdi.l(obj, y & 1048575), kigVar, m(i7));
                        break;
                    case 50:
                        if (rdi.l(obj, y & 1048575) != null) {
                            Object t = t(i7);
                            q6iVar.getClass();
                            if (t != null) {
                                v8f.e();
                                return;
                            }
                            throw new NoSuchMethodError();
                        }
                        break;
                    case 51:
                        if (q(i8, i7, obj)) {
                            long doubleToRawLongBits2 = Double.doubleToRawLongBits(((Double) rdi.l(obj, y & 1048575)).doubleValue());
                            uwhVar.c(i8, 1);
                            uwhVar.j(doubleToRawLongBits2);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i8, i7, obj)) {
                            int floatToRawIntBits2 = Float.floatToRawIntBits(((Float) rdi.l(obj, y & 1048575)).floatValue());
                            uwhVar.c(i8, 5);
                            uwhVar.l(floatToRawIntBits2);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i8, i7, obj)) {
                            long A = A(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.d(A);
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i8, i7, obj)) {
                            long A2 = A(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.d(A2);
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i8, i7, obj)) {
                            int z2 = z(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.b(z2);
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i8, i7, obj)) {
                            long A3 = A(y & 1048575, obj);
                            uwhVar.c(i8, 1);
                            uwhVar.j(A3);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i8, i7, obj)) {
                            int z3 = z(y & 1048575, obj);
                            uwhVar.c(i8, 5);
                            uwhVar.l(z3);
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i8, i7, obj)) {
                            boolean booleanValue = ((Boolean) rdi.l(obj, y & 1048575)).booleanValue();
                            uwhVar.c(i8, 0);
                            uwhVar.a(booleanValue ? (byte) 1 : (byte) 0);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i8, i7, obj)) {
                            n(i8, rdi.l(obj, y & 1048575), kigVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i8, i7, obj)) {
                            kigVar.a(i8, rdi.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i8, i7, obj)) {
                            kigVar.b(i8, (bwh) rdi.l(obj, y & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i8, i7, obj)) {
                            int z4 = z(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.g(z4);
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i8, i7, obj)) {
                            int z5 = z(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.b(z5);
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i8, i7, obj)) {
                            int z6 = z(y & 1048575, obj);
                            uwhVar.c(i8, 5);
                            uwhVar.l(z6);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i8, i7, obj)) {
                            long A4 = A(y & 1048575, obj);
                            uwhVar.c(i8, 1);
                            uwhVar.j(A4);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i8, i7, obj)) {
                            int z7 = z(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.g((z7 << 1) ^ (z7 >> 31));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i8, i7, obj)) {
                            long A5 = A(y & 1048575, obj);
                            uwhVar.c(i8, 0);
                            uwhVar.d((A5 << 1) ^ (A5 >> 63));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i8, i7, obj)) {
                            kigVar.c(i8, rdi.l(obj, y & 1048575), m(i7));
                            break;
                        } else {
                            break;
                        }
                }
            }
            uciVar.getClass();
            ((w0i) obj).zzb.c(kigVar);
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
            uci uciVar2 = uciVar;
            long j = y2 & i13;
            switch (i14) {
                case 0:
                    if ((i10 & i18) != 0) {
                        long doubleToRawLongBits3 = Double.doubleToRawLongBits(rdi.c.t(j, obj));
                        i3 = 1;
                        uwhVar.c(i12, 1);
                        uwhVar.j(doubleToRawLongBits3);
                        break;
                    }
                    i3 = 1;
                    break;
                case 1:
                    if ((i10 & i18) != 0) {
                        int floatToRawIntBits3 = Float.floatToRawIntBits(rdi.c.r(j, obj));
                        uwhVar.c(i12, 5);
                        uwhVar.l(floatToRawIntBits3);
                    }
                    i3 = 1;
                    break;
                case 2:
                    if ((i10 & i18) != 0) {
                        long j2 = unsafe.getLong(obj, j);
                        uwhVar.c(i12, 0);
                        uwhVar.d(j2);
                    }
                    i3 = 1;
                    break;
                case 3:
                    if ((i10 & i18) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        uwhVar.c(i12, 0);
                        uwhVar.d(j3);
                    }
                    i3 = 1;
                    break;
                case 4:
                    if ((i10 & i18) != 0) {
                        int i19 = unsafe.getInt(obj, j);
                        uwhVar.c(i12, 0);
                        uwhVar.b(i19);
                    }
                    i3 = 1;
                    break;
                case 5:
                    if ((i10 & i18) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        uwhVar.c(i12, 1);
                        uwhVar.j(j4);
                    }
                    i3 = 1;
                    break;
                case 6:
                    if ((i10 & i18) != 0) {
                        int i20 = unsafe.getInt(obj, j);
                        uwhVar.c(i12, 5);
                        uwhVar.l(i20);
                    }
                    i3 = 1;
                    break;
                case 7:
                    if ((i10 & i18) != 0) {
                        boolean q2 = rdi.c.q(j, obj);
                        uwhVar.c(i12, 0);
                        uwhVar.a(q2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 8:
                    if ((i10 & i18) != 0) {
                        n(i12, unsafe.getObject(obj, j), kigVar);
                    }
                    i3 = 1;
                    break;
                case 9:
                    if ((i10 & i18) != 0) {
                        kigVar.a(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 10:
                    if ((i10 & i18) != 0) {
                        kigVar.b(i12, (bwh) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 11:
                    if ((i10 & i18) != 0) {
                        int i21 = unsafe.getInt(obj, j);
                        uwhVar.c(i12, 0);
                        uwhVar.g(i21);
                    }
                    i3 = 1;
                    break;
                case 12:
                    if ((i10 & i18) != 0) {
                        int i22 = unsafe.getInt(obj, j);
                        uwhVar.c(i12, 0);
                        uwhVar.b(i22);
                    }
                    i3 = 1;
                    break;
                case 13:
                    if ((i10 & i18) != 0) {
                        int i23 = unsafe.getInt(obj, j);
                        uwhVar.c(i12, 5);
                        uwhVar.l(i23);
                    }
                    i3 = 1;
                    break;
                case 14:
                    if ((i10 & i18) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        uwhVar.c(i12, 1);
                        uwhVar.j(j5);
                    }
                    i3 = 1;
                    break;
                case 15:
                    if ((i10 & i18) != 0) {
                        int i24 = unsafe.getInt(obj, j);
                        uwhVar.c(i12, 0);
                        uwhVar.g((i24 << 1) ^ (i24 >> 31));
                    }
                    i3 = 1;
                    break;
                case 16:
                    if ((i10 & i18) != 0) {
                        long j6 = unsafe.getLong(obj, j);
                        uwhVar.c(i12, 0);
                        uwhVar.d((j6 << 1) ^ (j6 >> 63));
                    }
                    i3 = 1;
                    break;
                case 17:
                    if ((i10 & i18) != 0) {
                        kigVar.c(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 18:
                    oai.g(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, false);
                    i3 = 1;
                    break;
                case 19:
                    oai.n(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, false);
                    i3 = 1;
                    break;
                case 20:
                    oai.q(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, false);
                    i3 = 1;
                    break;
                case 21:
                    oai.s(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, false);
                    i3 = 1;
                    break;
                case 22:
                    oai.B(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, false);
                    i3 = 1;
                    break;
                case 23:
                    oai.w(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, false);
                    i3 = 1;
                    break;
                case 24:
                    oai.G(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, false);
                    i3 = 1;
                    break;
                case 25:
                    oai.J(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, false);
                    i3 = 1;
                    break;
                case 26:
                    oai.e(iArr[i9], (List) unsafe.getObject(obj, j), kigVar);
                    i3 = 1;
                    break;
                case 27:
                    oai.f(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, m(i9));
                    i3 = 1;
                    break;
                case 28:
                    oai.l(iArr[i9], (List) unsafe.getObject(obj, j), kigVar);
                    i3 = 1;
                    break;
                case 29:
                    oai.E(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, false);
                    i3 = 1;
                    break;
                case 30:
                    oai.I(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, false);
                    i3 = 1;
                    break;
                case 31:
                    oai.H(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, false);
                    i3 = 1;
                    break;
                case 32:
                    oai.y(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, false);
                    i3 = 1;
                    break;
                case 33:
                    oai.F(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, false);
                    i3 = 1;
                    break;
                case 34:
                    oai.u(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, false);
                    i3 = 1;
                    break;
                case 35:
                    boolean z8 = i15;
                    oai.g(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, z8);
                    i4 = z8;
                    i3 = i4;
                    break;
                case 36:
                    boolean z9 = i15;
                    oai.n(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, z9);
                    i4 = z9;
                    i3 = i4;
                    break;
                case 37:
                    boolean z10 = i15;
                    oai.q(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, z10);
                    i4 = z10;
                    i3 = i4;
                    break;
                case 38:
                    boolean z11 = i15;
                    oai.s(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, z11);
                    i4 = z11;
                    i3 = i4;
                    break;
                case 39:
                    boolean z12 = i15;
                    oai.B(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, z12);
                    i4 = z12;
                    i3 = i4;
                    break;
                case 40:
                    boolean z13 = i15;
                    oai.w(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, z13);
                    i4 = z13;
                    i3 = i4;
                    break;
                case 41:
                    boolean z14 = i15;
                    oai.G(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, z14);
                    i4 = z14;
                    i3 = i4;
                    break;
                case 42:
                    boolean z15 = i15;
                    oai.J(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, z15);
                    i4 = z15;
                    i3 = i4;
                    break;
                case 43:
                    boolean z16 = i15;
                    oai.E(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, z16);
                    i4 = z16;
                    i3 = i4;
                    break;
                case 44:
                    boolean z17 = i15;
                    oai.I(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, z17);
                    i4 = z17;
                    i3 = i4;
                    break;
                case 45:
                    boolean z18 = i15;
                    oai.H(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, z18);
                    i4 = z18;
                    i3 = i4;
                    break;
                case 46:
                    boolean z19 = i15;
                    oai.y(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, z19);
                    i4 = z19;
                    i3 = i4;
                    break;
                case 47:
                    boolean z20 = i15;
                    oai.F(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, z20);
                    i4 = z20;
                    i3 = i4;
                    break;
                case 48:
                    i4 = 1;
                    oai.u(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, true);
                    i3 = i4;
                    break;
                case 49:
                    oai.m(iArr[i9], (List) unsafe.getObject(obj, j), kigVar, m(i9));
                    i3 = 1;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        Object t2 = t(i9);
                        q6iVar.getClass();
                        if (t2 != null) {
                            v8f.e();
                            return;
                        }
                        throw new NoSuchMethodError();
                    }
                    i3 = 1;
                    break;
                case 51:
                    if (q(i12, i9, obj)) {
                        long doubleToRawLongBits4 = Double.doubleToRawLongBits(((Double) rdi.l(obj, j)).doubleValue());
                        uwhVar.c(i12, 1);
                        uwhVar.j(doubleToRawLongBits4);
                    }
                    i3 = 1;
                    break;
                case 52:
                    if (q(i12, i9, obj)) {
                        int floatToRawIntBits4 = Float.floatToRawIntBits(((Float) rdi.l(obj, j)).floatValue());
                        uwhVar.c(i12, 5);
                        uwhVar.l(floatToRawIntBits4);
                    }
                    i3 = 1;
                    break;
                case 53:
                    if (q(i12, i9, obj)) {
                        long A6 = A(j, obj);
                        uwhVar.c(i12, 0);
                        uwhVar.d(A6);
                    }
                    i3 = 1;
                    break;
                case 54:
                    if (q(i12, i9, obj)) {
                        long A7 = A(j, obj);
                        uwhVar.c(i12, 0);
                        uwhVar.d(A7);
                    }
                    i3 = 1;
                    break;
                case 55:
                    if (q(i12, i9, obj)) {
                        int z21 = z(j, obj);
                        uwhVar.c(i12, 0);
                        uwhVar.b(z21);
                    }
                    i3 = 1;
                    break;
                case 56:
                    if (q(i12, i9, obj)) {
                        long A8 = A(j, obj);
                        uwhVar.c(i12, 1);
                        uwhVar.j(A8);
                    }
                    i3 = 1;
                    break;
                case 57:
                    if (q(i12, i9, obj)) {
                        int z22 = z(j, obj);
                        uwhVar.c(i12, 5);
                        uwhVar.l(z22);
                    }
                    i3 = 1;
                    break;
                case 58:
                    if (q(i12, i9, obj)) {
                        boolean booleanValue2 = ((Boolean) rdi.l(obj, j)).booleanValue();
                        uwhVar.c(i12, 0);
                        uwhVar.a(booleanValue2 ? (byte) 1 : (byte) 0);
                    }
                    i3 = 1;
                    break;
                case 59:
                    if (q(i12, i9, obj)) {
                        n(i12, unsafe.getObject(obj, j), kigVar);
                    }
                    i3 = 1;
                    break;
                case 60:
                    if (q(i12, i9, obj)) {
                        kigVar.a(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = 1;
                    break;
                case 61:
                    if (q(i12, i9, obj)) {
                        kigVar.b(i12, (bwh) unsafe.getObject(obj, j));
                    }
                    i3 = 1;
                    break;
                case 62:
                    if (q(i12, i9, obj)) {
                        int z23 = z(j, obj);
                        uwhVar.c(i12, 0);
                        uwhVar.g(z23);
                    }
                    i3 = 1;
                    break;
                case 63:
                    if (q(i12, i9, obj)) {
                        int z24 = z(j, obj);
                        uwhVar.c(i12, 0);
                        uwhVar.b(z24);
                    }
                    i3 = 1;
                    break;
                case 64:
                    if (q(i12, i9, obj)) {
                        int z25 = z(j, obj);
                        uwhVar.c(i12, 5);
                        uwhVar.l(z25);
                    }
                    i3 = 1;
                    break;
                case 65:
                    if (q(i12, i9, obj)) {
                        long A9 = A(j, obj);
                        uwhVar.c(i12, i15);
                        uwhVar.j(A9);
                    }
                    i3 = 1;
                    break;
                case 66:
                    if (q(i12, i9, obj)) {
                        int z26 = z(j, obj);
                        uwhVar.c(i12, 0);
                        uwhVar.g((z26 << 1) ^ (z26 >> 31));
                    }
                    i3 = i15;
                    break;
                case 67:
                    if (q(i12, i9, obj)) {
                        long A10 = A(j, obj);
                        uwhVar.c(i12, 0);
                        uwhVar.d((A10 << i15) ^ (A10 >> 63));
                    }
                    i3 = i15;
                    break;
                case 68:
                    if (q(i12, i9, obj)) {
                        kigVar.c(i12, unsafe.getObject(obj, j), m(i9));
                    }
                    i3 = i15;
                    break;
                default:
                    i3 = i15;
                    break;
            }
            i9 += 3;
            uciVar = uciVar2;
            i5 = i3;
            i6 = i13;
            length2 = i;
        }
        uciVar.getClass();
        ((w0i) obj).zzb.c(kigVar);
    }

    @Override
    public final void f(w0i w0iVar, w0i w0iVar2) {
        w0i w0iVar3;
        w0iVar2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int y = y(i);
                long j = y & 1048575;
                int i2 = iArr[i];
                switch ((y & 267386880) >>> 20) {
                    case 0:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            dhf dhfVar = rdi.c;
                            dhfVar.m(w0iVar3, j, dhfVar.t(j, w0iVar2));
                            u(w0iVar3, i);
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 1:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            dhf dhfVar2 = rdi.c;
                            dhfVar2.n(w0iVar3, j, dhfVar2.r(j, w0iVar2));
                            u(w0iVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 2:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            rdi.c.a.putLong(w0iVar3, j, rdi.g(j, w0iVar2));
                            u(w0iVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 3:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            rdi.c.a.putLong(w0iVar3, j, rdi.g(j, w0iVar2));
                            u(w0iVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 4:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            rdi.c(j, w0iVar3, rdi.b(j, w0iVar2));
                            u(w0iVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 5:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            rdi.c.a.putLong(w0iVar3, j, rdi.g(j, w0iVar2));
                            u(w0iVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 6:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            rdi.c(j, w0iVar3, rdi.b(j, w0iVar2));
                            u(w0iVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 7:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            dhf dhfVar3 = rdi.c;
                            dhfVar3.o(w0iVar3, j, dhfVar3.q(j, w0iVar2));
                            u(w0iVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 8:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            rdi.d(j, w0iVar3, rdi.l(w0iVar2, j));
                            u(w0iVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 9:
                        w0iVar3 = w0iVar;
                        p(w0iVar3, w0iVar2, i);
                        continue;
                        i += 3;
                        w0iVar = w0iVar3;
                    case 10:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            rdi.d(j, w0iVar3, rdi.l(w0iVar2, j));
                            u(w0iVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 11:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            rdi.c(j, w0iVar3, rdi.b(j, w0iVar2));
                            u(w0iVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 12:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            rdi.c(j, w0iVar3, rdi.b(j, w0iVar2));
                            u(w0iVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 13:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            rdi.c(j, w0iVar3, rdi.b(j, w0iVar2));
                            u(w0iVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 14:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            rdi.c.a.putLong(w0iVar3, j, rdi.g(j, w0iVar2));
                            u(w0iVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 15:
                        w0iVar3 = w0iVar;
                        if (r(i, w0iVar2)) {
                            rdi.c(j, w0iVar3, rdi.b(j, w0iVar2));
                            u(w0iVar3, i);
                        } else {
                            continue;
                        }
                        i += 3;
                        w0iVar = w0iVar3;
                    case 16:
                        if (r(i, w0iVar2)) {
                            w0iVar3 = w0iVar;
                            rdi.c.a.putLong(w0iVar3, j, rdi.g(j, w0iVar2));
                            u(w0iVar3, i);
                            continue;
                            i += 3;
                            w0iVar = w0iVar3;
                        }
                        break;
                    case 17:
                        p(w0iVar, w0iVar2, i);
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
                        this.k.a(w0iVar, w0iVar2, j);
                        break;
                    case 50:
                        Class cls = oai.a;
                        Object l = rdi.l(w0iVar, j);
                        Object l2 = rdi.l(w0iVar2, j);
                        this.m.getClass();
                        rdi.d(j, w0iVar, q6i.a(l, l2));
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
                        if (q(i2, i, w0iVar2)) {
                            rdi.d(j, w0iVar, rdi.l(w0iVar2, j));
                            rdi.c(iArr[i + 2] & 1048575, w0iVar, i2);
                            break;
                        }
                        break;
                    case 60:
                        v(w0iVar, w0iVar2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (q(i2, i, w0iVar2)) {
                            rdi.d(j, w0iVar, rdi.l(w0iVar2, j));
                            rdi.c(iArr[i + 2] & 1048575, w0iVar, i2);
                            break;
                        }
                        break;
                    case 68:
                        v(w0iVar, w0iVar2, i);
                        break;
                }
                w0iVar3 = w0iVar;
                i += 3;
                w0iVar = w0iVar3;
            } else {
                oai.h(this.l, w0iVar, w0iVar2);
                return;
            }
        }
    }

    @Override
    public final int g(defpackage.w0i r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7i.g(w0i):int");
    }

    public final int h(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, kog kogVar) {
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
                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(dli.j(i9, bArr))));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 52:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(dli.a(i10, bArr))));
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
                i11 = dli.i(bArr, i, kogVar);
                unsafe.putObject(obj, j, Long.valueOf(kogVar.b));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                i11 = dli.h(bArr, i, kogVar);
                unsafe.putObject(obj, j, Integer.valueOf(kogVar.a));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 56:
            case 65:
                i9 = i;
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(dli.j(i9, bArr)));
                    i11 = i9 + 8;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i9;
            case 57:
            case 64:
                i10 = i;
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(dli.a(i10, bArr)));
                    i11 = i10 + 4;
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i10;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                i11 = dli.i(bArr, i, kogVar);
                if (kogVar.b == 0) {
                    z = false;
                }
                unsafe.putObject(obj, j, Boolean.valueOf(z));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int h = dli.h(bArr, i, kogVar);
                int i12 = kogVar.a;
                if (i12 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!zdi.a.c(h, h + i12, bArr)) {
                            throw p2i.c();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, h, i12, p1i.a));
                    h += i12;
                }
                unsafe.putInt(obj, j2, i4);
                return h;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int g = dli.g(m(i8), bArr, i, i2, kogVar);
                if (unsafe.getInt(obj, j2) == i4) {
                    obj2 = unsafe.getObject(obj, j);
                }
                Object obj3 = kogVar.c;
                if (obj2 == null) {
                    unsafe.putObject(obj, j, obj3);
                } else {
                    unsafe.putObject(obj, j, p1i.b(obj2, obj3));
                }
                unsafe.putInt(obj, j2, i4);
                return g;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                i11 = dli.m(bArr, i, kogVar);
                unsafe.putObject(obj, j, kogVar.c);
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int h2 = dli.h(bArr, i, kogVar);
                int i13 = kogVar.a;
                ngh w = w(i8);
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
                i11 = dli.h(bArr, i, kogVar);
                unsafe.putObject(obj, j, Integer.valueOf(kli.a(kogVar.a)));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                i11 = dli.i(bArr, i, kogVar);
                long j3 = kogVar.b;
                unsafe.putObject(obj, j, Long.valueOf((j3 >>> 1) ^ (-(j3 & 1))));
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 68:
                if (i5 == 3) {
                    i11 = dli.f(m(i8), bArr, i, i2, (i3 & (-8)) | 4, kogVar);
                    if (unsafe.getInt(obj, j2) == i4) {
                        obj2 = unsafe.getObject(obj, j);
                    }
                    Object obj4 = kogVar.c;
                    if (obj2 == null) {
                        unsafe.putObject(obj, j, obj4);
                    } else {
                        unsafe.putObject(obj, j, p1i.b(obj2, obj4));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return i11;
                }
                return i;
            default:
                return i;
        }
    }

    public final int i(java.lang.Object r13, byte[] r14, int r15, int r16, int r17, int r18, int r19, int r20, long r21, int r23, long r24, defpackage.kog r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7i.i(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, kog):int");
    }

    public final int j(Object obj, byte[] bArr, int i, int i2, int i3, kog kogVar) {
        int i4;
        Unsafe unsafe;
        int[] iArr;
        int i5;
        z7i z7iVar;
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
        kog kogVar2;
        int i14;
        int i15;
        boolean z;
        byte[] bArr3;
        int i16;
        Object obj3;
        int i17;
        int i18;
        int i19;
        int i20;
        int h;
        z7i z7iVar2 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i21 = i2;
        kog kogVar3 = kogVar;
        int i22 = i;
        int i23 = -1;
        int i24 = 0;
        int i25 = 0;
        int i26 = 1048575;
        int i27 = 0;
        while (true) {
            int[] iArr3 = z7iVar2.a;
            Unsafe unsafe3 = o;
            if (i22 < i21) {
                int i28 = i22 + 1;
                int i29 = bArr4[i22];
                if (i29 < 0) {
                    i28 = dli.d(i29, bArr4, i28, kogVar3);
                    i29 = kogVar3.a;
                }
                int i30 = i28;
                int i31 = i29;
                int i32 = i31 >>> 3;
                int i33 = i31 & 7;
                int i34 = z7iVar2.d;
                int i35 = z7iVar2.c;
                if (i32 > i23) {
                    int i36 = i24 / 3;
                    if (i32 >= i35 && i32 <= i34) {
                        i7 = z7iVar2.s(i32, i36);
                    } else {
                        i7 = -1;
                    }
                    i6 = 0;
                } else if (i32 >= i35 && i32 <= i34) {
                    i6 = 0;
                    i7 = z7iVar2.s(i32, 0);
                } else {
                    i6 = 0;
                    i7 = -1;
                }
                if (i7 == -1) {
                    iArr = iArr3;
                    i8 = i31;
                    i4 = i26;
                    unsafe = unsafe3;
                    i5 = i6;
                    i9 = i32;
                    z7iVar = z7iVar2;
                    obj2 = obj4;
                    i10 = i30;
                    i11 = i5;
                } else {
                    int i37 = iArr3[i7 + 1];
                    int i38 = (i37 & 267386880) >>> 20;
                    long j = i37 & 1048575;
                    if (i38 <= 17) {
                        int i39 = iArr3[i7 + 2];
                        int i40 = 1 << (i39 >>> 20);
                        int i41 = i39 & 1048575;
                        if (i41 != i26) {
                            iArr2 = iArr3;
                            if (i26 != 1048575) {
                                unsafe3.putInt(obj4, i26, i27);
                            }
                            i13 = i41;
                            i12 = unsafe3.getInt(obj4, i41);
                        } else {
                            iArr2 = iArr3;
                            i12 = i27;
                            i13 = i26;
                        }
                        switch (i38) {
                            case 0:
                                bArr2 = bArr;
                                i8 = i31;
                                kogVar2 = kogVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i30;
                                if (i33 == 1) {
                                    rdi.c.m(obj4, j, Double.longBitsToDouble(dli.j(i14, bArr2)));
                                    i22 = i14 + 8;
                                    int i42 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr2;
                                    i26 = i42;
                                    i21 = i2;
                                    kogVar3 = kogVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                } else {
                                    int i43 = i14;
                                    obj2 = obj4;
                                    i10 = i43;
                                    z7iVar = z7iVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 1:
                                bArr2 = bArr;
                                i8 = i31;
                                kogVar2 = kogVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i30;
                                if (i33 == 5) {
                                    rdi.c.n(obj4, j, Float.intBitsToFloat(dli.a(i14, bArr2)));
                                    i22 = i14 + 4;
                                    int i422 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr2;
                                    i26 = i422;
                                    i21 = i2;
                                    kogVar3 = kogVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                } else {
                                    int i432 = i14;
                                    obj2 = obj4;
                                    i10 = i432;
                                    z7iVar = z7iVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 2:
                            case 3:
                                i8 = i31;
                                kogVar2 = kogVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i30;
                                if (i33 == 0) {
                                    int i44 = dli.i(bArr, i14, kogVar2);
                                    unsafe2.putLong(obj4, j, kogVar2.b);
                                    int i45 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr;
                                    i26 = i45;
                                    i21 = i2;
                                    i22 = i44;
                                    kogVar3 = kogVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                } else {
                                    int i4322 = i14;
                                    obj2 = obj4;
                                    i10 = i4322;
                                    z7iVar = z7iVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 4:
                            case 11:
                                i8 = i31;
                                kogVar2 = kogVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i30;
                                if (i33 == 0) {
                                    int h2 = dli.h(bArr, i14, kogVar2);
                                    unsafe2.putInt(obj4, j, kogVar2.a);
                                    int i46 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr;
                                    i26 = i46;
                                    i21 = i2;
                                    i22 = h2;
                                    kogVar3 = kogVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                } else {
                                    int i43222 = i14;
                                    obj2 = obj4;
                                    i10 = i43222;
                                    z7iVar = z7iVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i8 = i31;
                                kogVar2 = kogVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i30;
                                if (i33 == 1) {
                                    unsafe2.putLong(obj4, j, dli.j(i14, bArr2));
                                    i22 = i14 + 8;
                                    int i4222 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr2;
                                    i26 = i4222;
                                    i21 = i2;
                                    kogVar3 = kogVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                } else {
                                    int i432222 = i14;
                                    obj2 = obj4;
                                    i10 = i432222;
                                    z7iVar = z7iVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i8 = i31;
                                kogVar2 = kogVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i14 = i30;
                                if (i33 == 5) {
                                    unsafe2.putInt(obj4, j, dli.a(i14, bArr2));
                                    i22 = i14 + 4;
                                    int i42222 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr2;
                                    i26 = i42222;
                                    i21 = i2;
                                    kogVar3 = kogVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                } else {
                                    int i4322222 = i14;
                                    obj2 = obj4;
                                    i10 = i4322222;
                                    z7iVar = z7iVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 7:
                                bArr2 = bArr;
                                i8 = i31;
                                i15 = i30;
                                kogVar2 = kogVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i33 != 0) {
                                    i14 = i15;
                                    int i43222222 = i14;
                                    obj2 = obj4;
                                    i10 = i43222222;
                                    z7iVar = z7iVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i22 = dli.i(bArr2, i15, kogVar2);
                                    if (kogVar2.b != 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    rdi.c.o(obj4, j, z);
                                    int i422222 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr2;
                                    i26 = i422222;
                                    i21 = i2;
                                    kogVar3 = kogVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                }
                            case 8:
                                bArr2 = bArr;
                                i8 = i31;
                                i15 = i30;
                                kogVar2 = kogVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                if (i33 != 2) {
                                    i14 = i15;
                                    int i432222222 = i14;
                                    obj2 = obj4;
                                    i10 = i432222222;
                                    z7iVar = z7iVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    if ((i37 & 536870912) == 0) {
                                        i22 = dli.k(bArr2, i15, kogVar2);
                                    } else {
                                        i22 = dli.l(bArr2, i15, kogVar2);
                                    }
                                    unsafe2.putObject(obj4, j, kogVar2.c);
                                    int i4222222 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr2;
                                    i26 = i4222222;
                                    i21 = i2;
                                    kogVar3 = kogVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                }
                            case 9:
                                bArr3 = bArr;
                                i8 = i31;
                                i15 = i30;
                                kogVar2 = kogVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i33 != 2) {
                                    i14 = i15;
                                    int i4322222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4322222222;
                                    z7iVar = z7iVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i22 = dli.g(z7iVar2.m(i11), bArr3, i15, i16, kogVar2);
                                    if ((i12 & i40) == 0) {
                                        unsafe2.putObject(obj4, j, kogVar2.c);
                                    } else {
                                        unsafe2.putObject(obj4, j, p1i.b(unsafe2.getObject(obj4, j), kogVar2.c));
                                    }
                                    int i47 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr3;
                                    i26 = i47;
                                    i21 = i16;
                                    kogVar3 = kogVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                }
                            case 10:
                                bArr3 = bArr;
                                i8 = i31;
                                i15 = i30;
                                kogVar2 = kogVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i33 != 2) {
                                    i14 = i15;
                                    int i43222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i43222222222;
                                    z7iVar = z7iVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i22 = dli.m(bArr3, i15, kogVar2);
                                    unsafe2.putObject(obj4, j, kogVar2.c);
                                    int i472 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr3;
                                    i26 = i472;
                                    i21 = i16;
                                    kogVar3 = kogVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                }
                            case 12:
                                bArr3 = bArr;
                                i8 = i31;
                                i15 = i30;
                                kogVar2 = kogVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i33 != 0) {
                                    i14 = i15;
                                    int i432222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i432222222222;
                                    z7iVar = z7iVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i22 = dli.h(bArr3, i15, kogVar2);
                                    int i48 = kogVar2.a;
                                    ngh w = z7iVar2.w(i11);
                                    if (w != null && !w.a(i48)) {
                                        B(obj4).a(i8, Long.valueOf(i48));
                                        bArr4 = bArr3;
                                        i21 = i16;
                                        i24 = i11;
                                        i26 = i13;
                                        i27 = i12;
                                        i25 = i8;
                                        i23 = i32;
                                        kogVar3 = kogVar2;
                                        break;
                                    } else {
                                        unsafe2.putInt(obj4, j, i48);
                                        int i4722 = i13;
                                        i27 = i12 | i40;
                                        bArr4 = bArr3;
                                        i26 = i4722;
                                        i21 = i16;
                                        kogVar3 = kogVar2;
                                        i24 = i11;
                                        i25 = i8;
                                        i23 = i32;
                                        break;
                                    }
                                }
                                break;
                            case 15:
                                bArr3 = bArr;
                                i8 = i31;
                                i15 = i30;
                                kogVar2 = kogVar;
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i16 = i2;
                                if (i33 != 0) {
                                    i14 = i15;
                                    int i4322222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i4322222222222;
                                    z7iVar = z7iVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                } else {
                                    i22 = dli.h(bArr3, i15, kogVar2);
                                    unsafe2.putInt(obj4, j, kli.a(kogVar2.a));
                                    int i47222 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr3;
                                    i26 = i47222;
                                    i21 = i16;
                                    kogVar3 = kogVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                }
                            case 16:
                                i8 = i31;
                                i15 = i30;
                                if (i33 == 0) {
                                    int i49 = dli.i(bArr, i15, kogVar);
                                    int i50 = i7;
                                    long j2 = kogVar.b;
                                    kogVar2 = kogVar;
                                    obj4 = obj;
                                    i11 = i50;
                                    i16 = i2;
                                    unsafe3.putLong(obj4, j, (j2 >>> 1) ^ (-(j2 & 1)));
                                    int i51 = i13;
                                    i27 = i12 | i40;
                                    bArr4 = bArr;
                                    i26 = i51;
                                    i22 = i49;
                                    i21 = i16;
                                    kogVar3 = kogVar2;
                                    i24 = i11;
                                    i25 = i8;
                                    i23 = i32;
                                    break;
                                } else {
                                    i11 = i7;
                                    unsafe2 = unsafe3;
                                    i14 = i15;
                                    int i43222222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i43222222222222;
                                    z7iVar = z7iVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            case 17:
                                if (i33 == 3) {
                                    i22 = dli.f(z7iVar2.m(i7), bArr, i30, i2, (i32 << 3) | 4, kogVar);
                                    if ((i12 & i40) == 0) {
                                        unsafe3.putObject(obj4, j, kogVar.c);
                                    } else {
                                        unsafe3.putObject(obj4, j, p1i.b(unsafe3.getObject(obj4, j), kogVar.c));
                                    }
                                    int i52 = i12 | i40;
                                    i24 = i7;
                                    kogVar3 = kogVar;
                                    bArr4 = bArr;
                                    i26 = i13;
                                    i25 = i31;
                                    i23 = i32;
                                    i27 = i52;
                                    i21 = i2;
                                    break;
                                } else {
                                    i8 = i31;
                                    i11 = i7;
                                    unsafe2 = unsafe3;
                                    i14 = i30;
                                    int i432222222222222 = i14;
                                    obj2 = obj4;
                                    i10 = i432222222222222;
                                    z7iVar = z7iVar2;
                                    unsafe = unsafe2;
                                    iArr = iArr2;
                                    i9 = i32;
                                    i4 = i13;
                                    i27 = i12;
                                    i5 = 0;
                                    break;
                                }
                            default:
                                i11 = i7;
                                unsafe2 = unsafe3;
                                i8 = i31;
                                i14 = i30;
                                int i4322222222222222 = i14;
                                obj2 = obj4;
                                i10 = i4322222222222222;
                                z7iVar = z7iVar2;
                                unsafe = unsafe2;
                                iArr = iArr2;
                                i9 = i32;
                                i4 = i13;
                                i27 = i12;
                                i5 = 0;
                                break;
                        }
                    } else {
                        kog kogVar4 = kogVar3;
                        i8 = i31;
                        i11 = i7;
                        if (i38 == 27) {
                            if (i33 == 2) {
                                u2i u2iVar = (u2i) unsafe3.getObject(obj4, j);
                                if (!u2iVar.zza()) {
                                    int size = u2iVar.size();
                                    if (size == 0) {
                                        i20 = 10;
                                    } else {
                                        i20 = size << 1;
                                    }
                                    u2iVar = u2iVar.zza(i20);
                                    unsafe3.putObject(obj4, j, u2iVar);
                                }
                                obj4 = obj;
                                i21 = i2;
                                kogVar3 = kogVar;
                                i22 = dli.e(z7iVar2.m(i11), i8, bArr, i30, i2, u2iVar, kogVar4);
                                i24 = i11;
                                i25 = i8;
                                i23 = i32;
                                bArr4 = bArr;
                            } else {
                                obj3 = obj;
                                unsafe = unsafe3;
                                i17 = i30;
                                i18 = i27;
                                iArr = iArr3;
                                i19 = i32;
                                i4 = i26;
                                i5 = 0;
                                z7iVar = z7iVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            }
                        } else if (i38 <= 49) {
                            unsafe = unsafe3;
                            i18 = i27;
                            iArr = iArr3;
                            i4 = i26;
                            i5 = 0;
                            h = z7iVar2.i(obj, bArr, i30, i2, i8, i32, i33, i11, i37, i38, j, kogVar);
                            obj4 = obj;
                            i8 = i8;
                            i23 = i32;
                            i11 = i11;
                            if (h == i30) {
                                z7iVar = z7iVar2;
                                obj2 = obj4;
                                i9 = i23;
                                i10 = h;
                            } else {
                                bArr4 = bArr;
                                i21 = i2;
                                kogVar3 = kogVar;
                                i22 = h;
                                i24 = i11;
                                i25 = i8;
                                i26 = i4;
                                i27 = i18;
                            }
                        } else {
                            obj3 = obj;
                            unsafe = unsafe3;
                            i18 = i27;
                            iArr = iArr3;
                            i4 = i26;
                            i17 = i30;
                            i19 = i32;
                            i5 = 0;
                            if (i38 == 50) {
                                if (i33 == 2) {
                                    z7iVar2.o(j, obj3, i11);
                                    throw null;
                                }
                                z7iVar = z7iVar2;
                                obj2 = obj3;
                                i10 = i17;
                                i9 = i19;
                            } else {
                                i9 = i19;
                                h = z7iVar2.h(obj3, bArr, i17, i2, i8, i9, i33, i37, i38, j, i11, kogVar);
                                z7iVar = z7iVar2;
                                obj2 = obj3;
                                i11 = i11;
                                if (h == i17) {
                                    i10 = h;
                                } else {
                                    bArr4 = bArr;
                                    i21 = i2;
                                    kogVar3 = kogVar;
                                    i23 = i9;
                                    i22 = h;
                                    z7iVar2 = z7iVar;
                                    obj4 = obj2;
                                    i24 = i11;
                                    i25 = i8;
                                    i26 = i4;
                                    i27 = i18;
                                }
                            }
                        }
                        i27 = i18;
                    }
                }
                if (i8 == i3 && i3 != 0) {
                    i21 = i2;
                    i22 = i10;
                    i25 = i8;
                } else {
                    bArr4 = bArr;
                    kogVar3 = kogVar;
                    i21 = i2;
                    i23 = i9;
                    z7iVar2 = z7iVar;
                    i24 = i11;
                    i25 = i8;
                    i26 = i4;
                    i22 = dli.c(i8, bArr4, i10, i2, B(obj2), kogVar);
                    obj4 = obj2;
                }
            } else {
                i4 = i26;
                unsafe = unsafe3;
                iArr = iArr3;
                i5 = 0;
                z7iVar = z7iVar2;
                obj2 = obj4;
            }
        }
        int i53 = i4;
        if (i53 != 1048575) {
            unsafe.putInt(obj2, i53, i27);
        }
        for (int i54 = z7iVar.h; i54 < z7iVar.i; i54++) {
            int i55 = z7iVar.g[i54];
            int i56 = iArr[i55];
            Object l = rdi.l(obj2, z7iVar.y(i55) & 1048575);
            if (l != null && z7iVar.w(i55) != null) {
                z7iVar.m.getClass();
                i6i i6iVar = (i6i) l;
                if (z7iVar.t(i55) != null) {
                    v8f.e();
                    return i5;
                }
                throw new NoSuchMethodError();
            }
        }
        if (i3 == 0) {
            if (i22 != i21) {
                throw new IOException("Failed to parse the message.");
            }
        } else if (i22 > i21 || i25 != i3) {
            throw new IOException("Failed to parse the message.");
        }
        return i22;
    }

    public final gai m(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        gai gaiVar = (gai) objArr[i2];
        if (gaiVar != null) {
            return gaiVar;
        }
        gai a = o9i.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    public final void o(long j, Object obj, int i) {
        i6i i6iVar;
        Object t = t(i);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((i6i) object).a) {
            i6i i6iVar2 = i6i.b;
            if (i6iVar2.isEmpty()) {
                i6iVar = new i6i();
            } else {
                ?? linkedHashMap = new LinkedHashMap(i6iVar2);
                linkedHashMap.a = true;
                i6iVar = linkedHashMap;
            }
            q6i.a(i6iVar, object);
            unsafe.putObject(obj, j, i6iVar);
        }
        if (t == null) {
            throw new NoSuchMethodError();
        }
        throw new ClassCastException();
    }

    public final void p(w0i w0iVar, w0i w0iVar2, int i) {
        long y = y(i) & 1048575;
        if (r(i, w0iVar2)) {
            Object l = rdi.l(w0iVar, y);
            Object l2 = rdi.l(w0iVar2, y);
            if (l != null && l2 != null) {
                rdi.d(y, w0iVar, p1i.b(l, l2));
                u(w0iVar, i);
            } else if (l2 != null) {
                rdi.d(y, w0iVar, l2);
                u(w0iVar, i);
            }
        }
    }

    public final boolean q(int i, int i2, Object obj) {
        if (rdi.b(this.a[i2 + 2] & 1048575, obj) == i) {
            return true;
        }
        return false;
    }

    public final boolean r(int r8, java.lang.Object r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7i.r(int, java.lang.Object):boolean");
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

    public final void u(w0i w0iVar, int i) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        rdi.c(j, w0iVar, rdi.b(j, w0iVar) | (1 << (i2 >>> 20)));
    }

    public final void v(w0i w0iVar, w0i w0iVar2, int i) {
        int[] iArr;
        Object obj;
        int y = y(i);
        int i2 = this.a[i];
        long j = y & 1048575;
        if (q(i2, i, w0iVar2)) {
            if (q(i2, i, w0iVar)) {
                obj = rdi.l(w0iVar, j);
            } else {
                obj = null;
            }
            Object l = rdi.l(w0iVar2, j);
            if (obj != null && l != null) {
                rdi.d(j, w0iVar, p1i.b(obj, l));
                rdi.c(iArr[i + 2] & 1048575, w0iVar, i2);
            } else if (l != null) {
                rdi.d(j, w0iVar, l);
                rdi.c(iArr[i + 2] & 1048575, w0iVar, i2);
            }
        }
    }

    public final ngh w(int i) {
        return (ngh) this.b[((i / 3) << 1) + 1];
    }

    public final boolean x(w0i w0iVar, w0i w0iVar2, int i) {
        if (r(i, w0iVar) == r(i, w0iVar2)) {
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
        return ((w0i) this.e).d(4);
    }

    @Override
    public final int zzb(Object obj) {
        uci uciVar;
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
        uci uciVar2 = this.l;
        q6i q6iVar = this.m;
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
                if (i12 >= hzh.b.a && i12 <= hzh.c.a) {
                    int i16 = iArr2[i10 + 2];
                }
                switch (i12) {
                    case 0:
                        if (r(i10, obj)) {
                            i11 = emg.p(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (r(i10, obj)) {
                            i11 = emg.p(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (r(i10, obj)) {
                            long g = rdi.g(j, obj);
                            t4 = uwh.t(i14 << 3);
                            o3 = uwh.o(g);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (r(i10, obj)) {
                            n2 = uwh.n(i14, rdi.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (r(i10, obj)) {
                            int b = rdi.b(j, obj);
                            t4 = uwh.t(i14 << 3);
                            o3 = uwh.p(b);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (r(i10, obj)) {
                            n2 = uwh.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (r(i10, obj)) {
                            n2 = uwh.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (r(i10, obj)) {
                            i11 = emg.p(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (r(i10, obj)) {
                            Object l = rdi.l(obj, j);
                            if (l instanceof bwh) {
                                n2 = uwh.i(i14, (bwh) l);
                                i11 += n2;
                                break;
                            } else {
                                t4 = uwh.t(i14 << 3);
                                o3 = uwh.f((String) l);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (r(i10, obj)) {
                            n2 = oai.a(i14, rdi.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (r(i10, obj)) {
                            n2 = uwh.i(i14, (bwh) rdi.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (r(i10, obj)) {
                            n2 = uwh.s(i14, rdi.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (r(i10, obj)) {
                            int b2 = rdi.b(j, obj);
                            t4 = uwh.t(i14 << 3);
                            o3 = uwh.p(b2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (r(i10, obj)) {
                            i11 = emg.p(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (r(i10, obj)) {
                            i11 = emg.p(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (r(i10, obj)) {
                            n2 = uwh.u(i14, rdi.b(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (r(i10, obj)) {
                            n2 = uwh.q(i14, rdi.g(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (r(i10, obj)) {
                            n2 = uwh.h(i14, (zqh) rdi.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        n2 = oai.C(i14, (List) rdi.l(obj, j));
                        i11 += n2;
                        break;
                    case 19:
                        n2 = oai.z(i14, (List) rdi.l(obj, j));
                        i11 += n2;
                        break;
                    case 20:
                        List list = (List) rdi.l(obj, j);
                        Class cls = oai.a;
                        if (list.size() != 0) {
                            n2 = emg.r(i14, list.size(), oai.c(list));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 21:
                        List list2 = (List) rdi.l(obj, j);
                        Class cls2 = oai.a;
                        int size = list2.size();
                        if (size != 0) {
                            n2 = emg.r(i14, size, oai.k(list2));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 22:
                        List list3 = (List) rdi.l(obj, j);
                        Class cls3 = oai.a;
                        int size2 = list3.size();
                        if (size2 != 0) {
                            n2 = emg.r(i14, size2, oai.t(list3));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 23:
                        n2 = oai.C(i14, (List) rdi.l(obj, j));
                        i11 += n2;
                        break;
                    case 24:
                        n2 = oai.z(i14, (List) rdi.l(obj, j));
                        i11 += n2;
                        break;
                    case 25:
                        Class cls4 = oai.a;
                        int size3 = ((List) rdi.l(obj, j)).size();
                        if (size3 != 0) {
                            n2 = (uwh.t(i14 << 3) + 1) * size3;
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 26:
                        n2 = oai.j(i14, (List) rdi.l(obj, j));
                        i11 += n2;
                        break;
                    case 27:
                        n2 = oai.b(i14, (List) rdi.l(obj, j), m(i10));
                        i11 += n2;
                        break;
                    case 28:
                        n2 = oai.o(i14, (List) rdi.l(obj, j));
                        i11 += n2;
                        break;
                    case 29:
                        List list4 = (List) rdi.l(obj, j);
                        Class cls5 = oai.a;
                        int size4 = list4.size();
                        if (size4 != 0) {
                            n2 = emg.r(i14, size4, oai.v(list4));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 30:
                        List list5 = (List) rdi.l(obj, j);
                        Class cls6 = oai.a;
                        int size5 = list5.size();
                        if (size5 != 0) {
                            n2 = emg.r(i14, size5, oai.r(list5));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 31:
                        n2 = oai.z(i14, (List) rdi.l(obj, j));
                        i11 += n2;
                        break;
                    case 32:
                        n2 = oai.C(i14, (List) rdi.l(obj, j));
                        i11 += n2;
                        break;
                    case 33:
                        List list6 = (List) rdi.l(obj, j);
                        Class cls7 = oai.a;
                        int size6 = list6.size();
                        if (size6 != 0) {
                            n2 = emg.r(i14, size6, oai.x(list6));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 34:
                        List list7 = (List) rdi.l(obj, j);
                        Class cls8 = oai.a;
                        int size7 = list7.size();
                        if (size7 != 0) {
                            n2 = emg.r(i14, size7, oai.p(list7));
                            i11 += n2;
                            break;
                        }
                        n2 = 0;
                        i11 += n2;
                    case 35:
                        int D = oai.D((List) unsafe.getObject(obj, j));
                        if (D > 0) {
                            i11 = emg.q(D, uwh.m(i14), D, i11);
                            break;
                        } else {
                            break;
                        }
                    case 36:
                        int A = oai.A((List) unsafe.getObject(obj, j));
                        if (A > 0) {
                            i11 = emg.q(A, uwh.m(i14), A, i11);
                            break;
                        } else {
                            break;
                        }
                    case 37:
                        int c = oai.c((List) unsafe.getObject(obj, j));
                        if (c > 0) {
                            i11 = emg.q(c, uwh.m(i14), c, i11);
                            break;
                        } else {
                            break;
                        }
                    case 38:
                        int k = oai.k((List) unsafe.getObject(obj, j));
                        if (k > 0) {
                            i11 = emg.q(k, uwh.m(i14), k, i11);
                            break;
                        } else {
                            break;
                        }
                    case 39:
                        int t5 = oai.t((List) unsafe.getObject(obj, j));
                        if (t5 > 0) {
                            i11 = emg.q(t5, uwh.m(i14), t5, i11);
                            break;
                        } else {
                            break;
                        }
                    case 40:
                        int D2 = oai.D((List) unsafe.getObject(obj, j));
                        if (D2 > 0) {
                            i11 = emg.q(D2, uwh.m(i14), D2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 41:
                        int A2 = oai.A((List) unsafe.getObject(obj, j));
                        if (A2 > 0) {
                            i11 = emg.q(A2, uwh.m(i14), A2, i11);
                            break;
                        } else {
                            break;
                        }
                    case 42:
                        Class cls9 = oai.a;
                        int size8 = ((List) unsafe.getObject(obj, j)).size();
                        if (size8 > 0) {
                            i11 = emg.q(size8, uwh.m(i14), size8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 43:
                        int v = oai.v((List) unsafe.getObject(obj, j));
                        if (v > 0) {
                            i11 = emg.q(v, uwh.m(i14), v, i11);
                            break;
                        } else {
                            break;
                        }
                    case 44:
                        int r = oai.r((List) unsafe.getObject(obj, j));
                        if (r > 0) {
                            i11 = emg.q(r, uwh.m(i14), r, i11);
                            break;
                        } else {
                            break;
                        }
                    case 45:
                        int A3 = oai.A((List) unsafe.getObject(obj, j));
                        if (A3 > 0) {
                            i11 = emg.q(A3, uwh.m(i14), A3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 46:
                        int D3 = oai.D((List) unsafe.getObject(obj, j));
                        if (D3 > 0) {
                            i11 = emg.q(D3, uwh.m(i14), D3, i11);
                            break;
                        } else {
                            break;
                        }
                    case 47:
                        int x = oai.x((List) unsafe.getObject(obj, j));
                        if (x > 0) {
                            i11 = emg.q(x, uwh.m(i14), x, i11);
                            break;
                        } else {
                            break;
                        }
                    case 48:
                        int p = oai.p((List) unsafe.getObject(obj, j));
                        if (p > 0) {
                            i11 = emg.q(p, uwh.m(i14), p, i11);
                            break;
                        } else {
                            break;
                        }
                    case 49:
                        List list8 = (List) rdi.l(obj, j);
                        gai m = m(i10);
                        Class cls10 = oai.a;
                        int size9 = list8.size();
                        if (size9 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            for (int i17 = 0; i17 < size9; i17++) {
                                i6 = uwh.h(i14, (zqh) list8.get(i17), m) + i6;
                            }
                        }
                        i11 = i6 + i11;
                        break;
                    case 50:
                        Object l2 = rdi.l(obj, j);
                        Object t6 = t(i10);
                        q6iVar.getClass();
                        q6i.b(l2, t6);
                        break;
                    case 51:
                        if (q(i14, i10, obj)) {
                            i11 = emg.p(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (q(i14, i10, obj)) {
                            i11 = emg.p(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (q(i14, i10, obj)) {
                            long A4 = A(j, obj);
                            t4 = uwh.t(i14 << 3);
                            o3 = uwh.o(A4);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (q(i14, i10, obj)) {
                            n2 = uwh.n(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (q(i14, i10, obj)) {
                            int z2 = z(j, obj);
                            t4 = uwh.t(i14 << 3);
                            o3 = uwh.p(z2);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (q(i14, i10, obj)) {
                            n2 = uwh.r(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (q(i14, i10, obj)) {
                            n2 = uwh.v(i14);
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (q(i14, i10, obj)) {
                            i11 = emg.p(i14 << 3, 1, i11);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (q(i14, i10, obj)) {
                            Object l3 = rdi.l(obj, j);
                            if (l3 instanceof bwh) {
                                n2 = uwh.i(i14, (bwh) l3);
                                i11 += n2;
                                break;
                            } else {
                                t4 = uwh.t(i14 << 3);
                                o3 = uwh.f((String) l3);
                                i11 += o3 + t4;
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (q(i14, i10, obj)) {
                            n2 = oai.a(i14, rdi.l(obj, j), m(i10));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (q(i14, i10, obj)) {
                            n2 = uwh.i(i14, (bwh) rdi.l(obj, j));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (q(i14, i10, obj)) {
                            n2 = uwh.s(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (q(i14, i10, obj)) {
                            int z3 = z(j, obj);
                            t4 = uwh.t(i14 << 3);
                            o3 = uwh.p(z3);
                            i11 += o3 + t4;
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (q(i14, i10, obj)) {
                            i11 = emg.p(i14 << 3, 4, i11);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (q(i14, i10, obj)) {
                            i11 = emg.p(i14 << 3, 8, i11);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (q(i14, i10, obj)) {
                            n2 = uwh.u(i14, z(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (q(i14, i10, obj)) {
                            n2 = uwh.q(i14, A(j, obj));
                            i11 += n2;
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (q(i14, i10, obj)) {
                            n2 = uwh.h(i14, (zqh) rdi.l(obj, j), m(i10));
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
            uciVar2.getClass();
            return ((w0i) obj).zzb.d() + i11;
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
                uciVar = uciVar2;
                if (i26 != i18) {
                    i21 = unsafe.getInt(obj, i26);
                    i18 = i26;
                }
            } else {
                uciVar = uciVar2;
                i = 0;
            }
            long j2 = y2 & 1048575;
            switch (i23) {
                case 0:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = emg.p(i22 << 3, 8, i20);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        i20 = emg.p(i22 << 3, 4, i20);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = uwh.o(unsafe.getLong(obj, j2)) + uwh.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = uwh.n(i22, unsafe.getLong(obj, j2));
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = uwh.p(unsafe.getInt(obj, j2)) + uwh.t(i22 << 3);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = uwh.r(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    i2 = i24;
                    if ((i & i21) != 0) {
                        o2 = uwh.v(i22);
                        i20 += o2;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i & i21) != 0) {
                        i2 = 1;
                        i20 = emg.p(i22 << 3, 1, i20);
                        break;
                    }
                    i2 = 1;
                    break;
                case 8:
                    if ((i & i21) != 0) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof bwh) {
                            i3 = uwh.i(i22, (bwh) object);
                            i20 += i3;
                        } else {
                            t = uwh.t(i22 << 3);
                            f = uwh.f((String) object);
                            i3 = f + t;
                            i20 += i3;
                        }
                    }
                    i2 = 1;
                    break;
                case 9:
                    if ((i & i21) != 0) {
                        i3 = oai.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 10:
                    if ((i & i21) != 0) {
                        i3 = uwh.i(i22, (bwh) unsafe.getObject(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 11:
                    if ((i & i21) != 0) {
                        i3 = uwh.s(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 12:
                    if ((i & i21) != 0) {
                        int i27 = unsafe.getInt(obj, j2);
                        t = uwh.t(i22 << 3);
                        f = uwh.p(i27);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 13:
                    if ((i & i21) != 0) {
                        i20 = emg.p(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 14:
                    if ((i & i21) != 0) {
                        i20 = emg.p(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 15:
                    if ((i & i21) != 0) {
                        i3 = uwh.u(i22, unsafe.getInt(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 16:
                    if ((i & i21) != 0) {
                        i3 = uwh.q(i22, unsafe.getLong(obj, j2));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 17:
                    if ((i & i21) != 0) {
                        i3 = uwh.h(i22, (zqh) unsafe.getObject(obj, j2), m(i19));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 18:
                    i3 = oai.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 19:
                    i3 = oai.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 20:
                    List list9 = (List) unsafe.getObject(obj, j2);
                    Class cls11 = oai.a;
                    if (list9.size() != 0) {
                        i3 = emg.r(i22, list9.size(), oai.c(list9));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 21:
                    List list10 = (List) unsafe.getObject(obj, j2);
                    Class cls12 = oai.a;
                    int size10 = list10.size();
                    if (size10 != 0) {
                        i3 = emg.r(i22, size10, oai.k(list10));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 22:
                    List list11 = (List) unsafe.getObject(obj, j2);
                    Class cls13 = oai.a;
                    int size11 = list11.size();
                    if (size11 != 0) {
                        i3 = emg.r(i22, size11, oai.t(list11));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 23:
                    i3 = oai.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 24:
                    i3 = oai.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 25:
                    Class cls14 = oai.a;
                    int size12 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size12 == 0) {
                        t2 = 0;
                    } else {
                        t2 = (uwh.t(i22 << 3) + 1) * size12;
                    }
                    i20 += t2;
                    i2 = 1;
                    break;
                case 26:
                    i3 = oai.j(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 27:
                    i3 = oai.b(i22, (List) unsafe.getObject(obj, j2), m(i19));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 28:
                    i3 = oai.o(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 29:
                    List list12 = (List) unsafe.getObject(obj, j2);
                    Class cls15 = oai.a;
                    int size13 = list12.size();
                    if (size13 != 0) {
                        i3 = emg.r(i22, size13, oai.v(list12));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 30:
                    List list13 = (List) unsafe.getObject(obj, j2);
                    Class cls16 = oai.a;
                    int size14 = list13.size();
                    if (size14 != 0) {
                        i3 = emg.r(i22, size14, oai.r(list13));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 31:
                    i3 = oai.z(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 32:
                    i3 = oai.C(i22, (List) unsafe.getObject(obj, j2));
                    i20 += i3;
                    i2 = 1;
                    break;
                case 33:
                    List list14 = (List) unsafe.getObject(obj, j2);
                    Class cls17 = oai.a;
                    int size15 = list14.size();
                    if (size15 != 0) {
                        i3 = emg.r(i22, size15, oai.x(list14));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 34:
                    List list15 = (List) unsafe.getObject(obj, j2);
                    Class cls18 = oai.a;
                    int size16 = list15.size();
                    if (size16 != 0) {
                        i3 = emg.r(i22, size16, oai.p(list15));
                        i20 += i3;
                        i2 = 1;
                        break;
                    }
                    i3 = 0;
                    i20 += i3;
                    i2 = 1;
                case 35:
                    int D4 = oai.D((List) unsafe.getObject(obj, j2));
                    if (D4 > 0) {
                        i20 = emg.q(D4, uwh.m(i22), D4, i20);
                    }
                    i2 = 1;
                    break;
                case 36:
                    int A5 = oai.A((List) unsafe.getObject(obj, j2));
                    if (A5 > 0) {
                        i20 = emg.q(A5, uwh.m(i22), A5, i20);
                    }
                    i2 = 1;
                    break;
                case 37:
                    int c2 = oai.c((List) unsafe.getObject(obj, j2));
                    if (c2 > 0) {
                        i20 = emg.q(c2, uwh.m(i22), c2, i20);
                    }
                    i2 = 1;
                    break;
                case 38:
                    int k2 = oai.k((List) unsafe.getObject(obj, j2));
                    if (k2 > 0) {
                        i20 = emg.q(k2, uwh.m(i22), k2, i20);
                    }
                    i2 = 1;
                    break;
                case 39:
                    int t7 = oai.t((List) unsafe.getObject(obj, j2));
                    if (t7 > 0) {
                        i20 = emg.q(t7, uwh.m(i22), t7, i20);
                    }
                    i2 = 1;
                    break;
                case 40:
                    int D5 = oai.D((List) unsafe.getObject(obj, j2));
                    if (D5 > 0) {
                        i20 = emg.q(D5, uwh.m(i22), D5, i20);
                    }
                    i2 = 1;
                    break;
                case 41:
                    int A6 = oai.A((List) unsafe.getObject(obj, j2));
                    if (A6 > 0) {
                        i20 = emg.q(A6, uwh.m(i22), A6, i20);
                    }
                    i2 = 1;
                    break;
                case 42:
                    Class cls19 = oai.a;
                    int size17 = ((List) unsafe.getObject(obj, j2)).size();
                    if (size17 > 0) {
                        i20 = emg.q(size17, uwh.m(i22), size17, i20);
                    }
                    i2 = 1;
                    break;
                case 43:
                    int v2 = oai.v((List) unsafe.getObject(obj, j2));
                    if (v2 > 0) {
                        i20 = emg.q(v2, uwh.m(i22), v2, i20);
                    }
                    i2 = 1;
                    break;
                case 44:
                    int r2 = oai.r((List) unsafe.getObject(obj, j2));
                    if (r2 > 0) {
                        i20 = emg.q(r2, uwh.m(i22), r2, i20);
                    }
                    i2 = 1;
                    break;
                case 45:
                    int A7 = oai.A((List) unsafe.getObject(obj, j2));
                    if (A7 > 0) {
                        i20 = emg.q(A7, uwh.m(i22), A7, i20);
                    }
                    i2 = 1;
                    break;
                case 46:
                    int D6 = oai.D((List) unsafe.getObject(obj, j2));
                    if (D6 > 0) {
                        i20 = emg.q(D6, uwh.m(i22), D6, i20);
                    }
                    i2 = 1;
                    break;
                case 47:
                    int x2 = oai.x((List) unsafe.getObject(obj, j2));
                    if (x2 > 0) {
                        i20 = emg.q(x2, uwh.m(i22), x2, i20);
                    }
                    i2 = 1;
                    break;
                case 48:
                    int p2 = oai.p((List) unsafe.getObject(obj, j2));
                    if (p2 > 0) {
                        i20 = emg.q(p2, uwh.m(i22), p2, i20);
                    }
                    i2 = 1;
                    break;
                case 49:
                    List list16 = (List) unsafe.getObject(obj, j2);
                    gai m2 = m(i19);
                    Class cls20 = oai.a;
                    int size18 = list16.size();
                    if (size18 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i28 = 0; i28 < size18; i28++) {
                            i4 += uwh.h(i22, (zqh) list16.get(i28), m2);
                        }
                    }
                    i20 += i4;
                    i2 = 1;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j2);
                    Object t8 = t(i19);
                    q6iVar.getClass();
                    q6i.b(object2, t8);
                    i2 = 1;
                    break;
                case 51:
                    if (q(i22, i19, obj)) {
                        i20 = emg.p(i22 << 3, 8, i20);
                    }
                    i2 = 1;
                    break;
                case 52:
                    if (q(i22, i19, obj)) {
                        i20 = emg.p(i22 << 3, 4, i20);
                    }
                    i2 = 1;
                    break;
                case 53:
                    if (q(i22, i19, obj)) {
                        i3 = uwh.o(A(j2, obj)) + uwh.t(i22 << 3);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 54:
                    if (q(i22, i19, obj)) {
                        i3 = uwh.n(i22, A(j2, obj));
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 55:
                    if (q(i22, i19, obj)) {
                        int z4 = z(j2, obj);
                        t = uwh.t(i22 << 3);
                        f = uwh.p(z4);
                        i3 = f + t;
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 56:
                    if (q(i22, i19, obj)) {
                        i3 = uwh.r(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 57:
                    if (q(i22, i19, obj)) {
                        i3 = uwh.v(i22);
                        i20 += i3;
                    }
                    i2 = 1;
                    break;
                case 58:
                    if (q(i22, i19, obj)) {
                        i20 = emg.p(i22 << 3, i24, i20);
                        i2 = i24;
                        break;
                    }
                    i2 = 1;
                    break;
                case 59:
                    if (q(i22, i19, obj)) {
                        Object object3 = unsafe.getObject(obj, j2);
                        if (object3 instanceof bwh) {
                            i5 = uwh.i(i22, (bwh) object3);
                            i20 += i5;
                        } else {
                            t3 = uwh.t(i22 << 3);
                            f2 = uwh.f((String) object3);
                            i5 = f2 + t3;
                            i20 += i5;
                        }
                    }
                    i2 = i24;
                    break;
                case 60:
                    if (q(i22, i19, obj)) {
                        i5 = oai.a(i22, unsafe.getObject(obj, j2), m(i19));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 61:
                    if (q(i22, i19, obj)) {
                        i5 = uwh.i(i22, (bwh) unsafe.getObject(obj, j2));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 62:
                    if (q(i22, i19, obj)) {
                        i5 = uwh.s(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 63:
                    if (q(i22, i19, obj)) {
                        int z5 = z(j2, obj);
                        t3 = uwh.t(i22 << 3);
                        f2 = uwh.p(z5);
                        i5 = f2 + t3;
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 64:
                    if (q(i22, i19, obj)) {
                        i20 = emg.p(i22 << 3, 4, i20);
                    }
                    i2 = i24;
                    break;
                case 65:
                    if (q(i22, i19, obj)) {
                        i20 = emg.p(i22 << 3, 8, i20);
                    }
                    i2 = i24;
                    break;
                case 66:
                    if (q(i22, i19, obj)) {
                        i5 = uwh.u(i22, z(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 67:
                    if (q(i22, i19, obj)) {
                        i5 = uwh.q(i22, A(j2, obj));
                        i20 += i5;
                    }
                    i2 = i24;
                    break;
                case 68:
                    if (q(i22, i19, obj)) {
                        i5 = uwh.h(i22, (zqh) unsafe.getObject(obj, j2), m(i19));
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
            uciVar2 = uciVar;
        }
        uciVar2.getClass();
        return ((w0i) obj).zzb.d() + i20;
    }
}
