package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class wie {
    public final HashMap a = new HashMap();

    public static wie a(byte[] bArr) {
        int i;
        int i2;
        int i3;
        int i4;
        Object f;
        boolean z;
        wie wieVar = new wie();
        int i5 = 0;
        km0 km0Var = new km0(bArr, 0, bArr.length);
        while (km0Var.b < km0Var.c) {
            int g = (int) km0Var.g();
            int i6 = 3;
            if ((g >>> 3) == 3) {
                int i7 = 2;
                if ((g & 7) == 2) {
                    int g2 = (int) km0Var.g();
                    int i8 = km0Var.b;
                    km0 km0Var2 = new km0(bArr, i8, i8 + g2);
                    vie vieVar = new vie();
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        int i9 = 1;
                        if (km0Var2.b < km0Var2.c) {
                            i2 = 1;
                        } else {
                            i2 = i5;
                        }
                        byte[] bArr2 = km0Var2.a;
                        if (i2 != 0) {
                            int g3 = (int) km0Var2.g();
                            int i10 = g3 >>> 3;
                            if (i10 == 1) {
                                vieVar.a = km0Var2.f();
                            } else if (i10 == i7) {
                                int g4 = (int) km0Var2.g();
                                int i11 = km0Var2.b;
                                arrayList.add(new int[]{i11, i11 + g4});
                                km0Var2.b += g4;
                            } else if (i10 == i6) {
                                vieVar.c.add(km0Var2.f());
                            } else {
                                if (i10 == 4) {
                                    int g5 = (int) km0Var2.g();
                                    int i12 = km0Var2.b;
                                    km0 km0Var3 = new km0(bArr2, i12, i12 + g5);
                                    Object obj = null;
                                    while (km0Var3.b < km0Var3.c) {
                                        int g6 = (int) km0Var3.g();
                                        switch (g6 >>> 3) {
                                            case 1:
                                                i4 = i5;
                                                f = km0Var3.f();
                                                obj = f;
                                                i5 = i4;
                                            case 2:
                                                i4 = i5;
                                                f = Double.valueOf(Float.intBitsToFloat(km0Var3.b()));
                                                obj = f;
                                                i5 = i4;
                                            case 3:
                                                i4 = i5;
                                                f = Double.valueOf(Double.longBitsToDouble((km0Var3.b() & 4294967295L) | ((km0Var3.b() & 4294967295L) << 32)));
                                                obj = f;
                                                i5 = i4;
                                            case 4:
                                            case 5:
                                                obj = Double.valueOf(km0Var3.g());
                                                i4 = i5;
                                                i5 = i4;
                                            case 6:
                                                long g7 = km0Var3.g();
                                                obj = Double.valueOf((-(g7 & 1)) ^ (g7 >>> 1));
                                                i4 = i5;
                                                i5 = i4;
                                            case 7:
                                                if (km0Var3.g() != 0) {
                                                    z = 1;
                                                } else {
                                                    z = i5;
                                                }
                                                obj = Boolean.valueOf(z);
                                                i4 = i5;
                                                i5 = i4;
                                            default:
                                                km0Var3.e(g6 & 7);
                                                i4 = i5;
                                                i5 = i4;
                                        }
                                    }
                                    i3 = i5;
                                    vieVar.d.add(obj);
                                    km0Var2.b += g5;
                                } else {
                                    i3 = i5;
                                    if (i10 == 5) {
                                        vieVar.b = (int) km0Var2.g();
                                    } else {
                                        km0Var2.e(g3 & 7);
                                    }
                                }
                                i5 = i3;
                                i6 = 3;
                                i7 = 2;
                            }
                            i3 = i5;
                            i5 = i3;
                            i6 = 3;
                            i7 = 2;
                        } else {
                            i = i5;
                            int size = arrayList.size();
                            ArrayList arrayList2 = vieVar.e;
                            arrayList2.ensureCapacity(size);
                            int size2 = arrayList.size();
                            int i13 = i;
                            while (i13 < size2) {
                                Object obj2 = arrayList.get(i13);
                                i13++;
                                int[] iArr = (int[]) obj2;
                                km0 km0Var4 = new km0(bArr2, iArr[i], iArr[i9]);
                                ?? obj3 = new Object();
                                while (km0Var4.b < km0Var4.c) {
                                    int g8 = (int) km0Var4.g();
                                    int i14 = g8 >>> 3;
                                    if (i14 == i9) {
                                        obj3.b = km0Var4.g();
                                    } else if (i14 == 2) {
                                        obj3.d = km0Var4.c();
                                    } else if (i14 == 3) {
                                        obj3.c = (int) km0Var4.g();
                                    } else if (i14 == 4) {
                                        obj3.e = km0Var4.c();
                                    } else {
                                        km0Var4.e(g8 & 7);
                                    }
                                    i9 = 1;
                                }
                                obj3.a = vieVar;
                                arrayList2.add(obj3);
                                i9 = 1;
                            }
                            km0Var.b += g2;
                            String str = vieVar.a;
                            if (str != null) {
                                wieVar.a.put(str, vieVar);
                            }
                            i5 = i;
                        }
                    }
                }
            }
            i = i5;
            km0Var.e(g & 7);
            i5 = i;
        }
        return wieVar;
    }
}
