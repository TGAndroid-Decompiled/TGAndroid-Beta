package defpackage;

import android.os.Build;
import android.os.SystemClock;
import j$.util.DesugarCollections;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public final class xx4 {
    public static final xx4 l = b(new xw4[0], new xw4[0], Collections.EMPTY_MAP, null, new wx4("", "", "", "", null), null);
    public final xw4[] a;
    public final xw4[] b;
    public final Map c;
    public final wx4 d;
    public final uw4 e;
    public final uw4 f;
    public final uw4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final xw4[] k;

    public xx4(xw4[] xw4VarArr, xw4[] xw4VarArr2, Map map, wx4 wx4Var, uw4 uw4Var, uw4 uw4Var2, uw4 uw4Var3, List list, List list2) {
        xw4 xw4Var;
        xw4 xw4Var2;
        this.a = xw4VarArr;
        this.b = xw4VarArr2;
        this.c = map;
        this.d = wx4Var;
        this.e = uw4Var;
        this.f = uw4Var2;
        this.g = uw4Var3;
        this.h = list;
        this.i = list2;
        int length = xw4VarArr.length + xw4VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < xw4VarArr.length) {
                xw4Var2 = xw4VarArr[i];
            } else {
                xw4Var2 = xw4VarArr2[i - xw4VarArr.length];
            }
            jArr[i] = (xw4Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        xw4[] xw4VarArr3 = new xw4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < xw4VarArr.length) {
                xw4Var = xw4VarArr[i3];
            } else {
                xw4Var = xw4VarArr2[i3 - xw4VarArr.length];
            }
            xw4VarArr3[i2] = xw4Var;
        }
        this.j = jArr2;
        this.k = xw4VarArr3;
    }

    public static String a(String str, xw4 xw4Var, wx4 wx4Var) {
        int i;
        String str2;
        String str3;
        String str4 = xw4Var.e;
        if (str4 != null) {
            i = str4.lastIndexOf(47);
        } else {
            i = -1;
        }
        int i2 = 0;
        String str5 = null;
        if (i > 0) {
            str2 = str4.substring(0, i);
        } else {
            str2 = null;
        }
        if (str2 != null) {
            xi2 xi2Var = wx4Var.e;
            if (xi2Var != null) {
                synchronized (xi2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = kh6.M0(2131748926, null);
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) xi2Var.c) == null || elapsedRealtime - xi2Var.b > 10000) {
                            xi2Var.c = bm.f1();
                            xi2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i2 >= ((ArrayList) xi2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) xi2Var.c).get(i2);
                            if (!str2.equals(file.getAbsolutePath())) {
                                i2++;
                            } else if (i2 == 0) {
                                str5 = kh6.M0(2131748926, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = ti0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = kh6.M0(2131745504, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = wx4Var.d;
            }
            if (str5 != null) {
                return str5;
            }
        }
        if (str != null && !str.isEmpty()) {
            return str;
        }
        if (str2 != null) {
            String substring = str2.substring(str2.lastIndexOf(47) + 1);
            if (!substring.isEmpty()) {
                return substring;
            }
        }
        return wx4Var.d;
    }

    public static xx4 b(xw4[] xw4VarArr, xw4[] xw4VarArr2, Map map, String str, wx4 wx4Var, xx4 xx4Var) {
        boolean z;
        int i;
        vx4 vx4Var;
        xw4 xw4Var;
        String str2;
        int i2;
        int i3;
        vx4 vx4Var2;
        xw4 xw4Var2;
        xw4[] xw4VarArr3 = xw4VarArr;
        String str3 = wx4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = xw4VarArr3.length;
        uw4 uw4Var = null;
        vx4 vx4Var3 = null;
        vx4 vx4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            xw4 xw4Var3 = xw4VarArr3[i4];
            if (vx4Var3 == null) {
                vx4Var3 = new vx4(1, 0, wx4Var.b, xw4Var3, xw4VarArr3.length);
                arrayList2.add(0, vx4Var3);
            }
            if (vx4Var4 == null) {
                vx4Var2 = vx4Var3;
                i2 = length;
                i3 = i4;
                xw4Var2 = xw4Var3;
                vx4 vx4Var5 = new vx4(0, 0, str3, xw4Var2, xw4VarArr3.length + xw4VarArr2.length);
                arrayList.add(0, vx4Var5);
                vx4Var4 = vx4Var5;
            } else {
                i2 = length;
                i3 = i4;
                vx4Var2 = vx4Var3;
                xw4Var2 = xw4Var3;
            }
            vx4Var2.a(xw4Var2);
            String str4 = xw4Var2.e;
            int i5 = xw4Var2.b;
            vx4Var4.a(xw4Var2);
            vx4 vx4Var6 = (vx4) hashMap.get(Integer.valueOf(i5));
            if (vx4Var6 == null) {
                int i6 = xw4Var2.b;
                vx4Var6 = new vx4(3, i6, a((String) map.get(Integer.valueOf(i6)), xw4Var2, wx4Var), xw4Var2, 16);
                hashMap.put(Integer.valueOf(i5), vx4Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, vx4Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(vx4Var6);
                }
            }
            vx4Var6.a(xw4Var2);
            vx4 vx4Var7 = (vx4) hashMap2.get(Integer.valueOf(i5));
            if (vx4Var7 == null) {
                int i7 = xw4Var2.b;
                vx4Var7 = new vx4(4, i7, a((String) map.get(Integer.valueOf(i7)), xw4Var2, wx4Var), xw4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), vx4Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, vx4Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(vx4Var7);
                }
            }
            vx4Var7.a(xw4Var2);
            i4 = i3 + 1;
            xw4VarArr3 = xw4VarArr;
            vx4Var3 = vx4Var2;
            length = i2;
        }
        int length2 = xw4VarArr2.length;
        vx4 vx4Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            xw4 xw4Var4 = xw4VarArr2[i8];
            if (vx4Var8 == null) {
                vx4Var8 = new vx4(2, 0, wx4Var.c, xw4Var4, xw4VarArr2.length);
                if (vx4Var4 == null) {
                    i9 = 0;
                }
                if (vx4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), vx4Var8);
            }
            vx4 vx4Var9 = vx4Var8;
            if (vx4Var4 == null) {
                i = length2;
                vx4Var = vx4Var3;
                xw4Var = xw4Var4;
                vx4 vx4Var10 = new vx4(0, 0, str3, xw4Var, xw4VarArr2.length);
                arrayList.add(0, vx4Var10);
                vx4Var4 = vx4Var10;
            } else {
                i = length2;
                vx4Var = vx4Var3;
                xw4Var = xw4Var4;
            }
            vx4Var9.a(xw4Var);
            int i10 = xw4Var.b;
            vx4Var4.a(xw4Var);
            vx4 vx4Var11 = (vx4) hashMap.get(Integer.valueOf(i10));
            if (vx4Var11 == null) {
                int i11 = xw4Var.b;
                vx4Var11 = new vx4(3, i11, a((String) map.get(Integer.valueOf(i11)), xw4Var, wx4Var), xw4Var, 16);
                hashMap.put(Integer.valueOf(i10), vx4Var11);
                if (num == null && str != null && (str2 = xw4Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, vx4Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(vx4Var11);
                }
            }
            vx4Var11.a(xw4Var);
            i8++;
            vx4Var3 = vx4Var;
            vx4Var8 = vx4Var9;
            length2 = i;
        }
        vx4 vx4Var12 = vx4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        uw4 uw4Var2 = null;
        uw4 uw4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            vx4 vx4Var13 = (vx4) arrayList.get(i12);
            byte b = vx4Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            uw4 f = f(xx4Var, vx4Var13.b(z));
            arrayList3.add(f);
            if (vx4Var13 == vx4Var4) {
                uw4Var3 = f;
            } else if (vx4Var13 == vx4Var8) {
                uw4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            vx4 vx4Var14 = (vx4) arrayList2.get(i13);
            uw4 f2 = f(xx4Var, vx4Var14.b(false));
            arrayList4.add(f2);
            if (vx4Var14 == vx4Var12) {
                uw4Var = f2;
            }
        }
        return new xx4(xw4VarArr, xw4VarArr2, map, wx4Var, uw4Var3, uw4Var, uw4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static xw4[] e(xw4[] xw4VarArr, int i, xw4[] xw4VarArr2, int i2, int i3) {
        xw4 xw4Var;
        int i4;
        xw4[] xw4VarArr3 = new xw4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (xw4.a(xw4VarArr[i5], xw4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                xw4Var = xw4VarArr[i5];
            } else {
                int i8 = i5;
                xw4Var = xw4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            xw4VarArr3[i6] = xw4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            xw4VarArr3[i6] = xw4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            xw4VarArr3[i6] = xw4VarArr2[i2];
            i6++;
            i2++;
        }
        return xw4VarArr3;
    }

    public static uw4 f(xx4 xx4Var, uw4 uw4Var) {
        uw4 uw4Var2;
        if (xx4Var != null) {
            uw4Var2 = xx4Var.d(uw4Var);
        } else {
            uw4Var2 = null;
        }
        if (uw4Var2 != null) {
            xw4[] xw4VarArr = uw4Var2.e;
            xw4 xw4Var = uw4Var2.d;
            xw4 xw4Var2 = uw4Var.d;
            xw4[] xw4VarArr2 = uw4Var.e;
            if (xw4Var == xw4Var2 && xw4VarArr.length == xw4VarArr2.length) {
                String str = uw4Var2.c;
                String str2 = uw4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < xw4VarArr.length; i++) {
                        if (xw4VarArr[i] == xw4VarArr2[i]) {
                        }
                    }
                    return uw4Var2;
                }
            }
        }
        return uw4Var;
    }

    public final xw4 c(int i, boolean z) {
        long j;
        if (z) {
            j = 4294967296L;
        } else {
            j = 0;
        }
        int binarySearch = Arrays.binarySearch(this.j, j | (i & 4294967295L));
        if (binarySearch >= 0) {
            return this.k[binarySearch];
        }
        return null;
    }

    public final uw4 d(uw4 uw4Var) {
        List list;
        if (uw4Var != null) {
            byte b = uw4Var.a;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b == 4) {
                            list = this.i;
                        } else {
                            list = this.h;
                        }
                        int size = list.size();
                        for (int i = 0; i < size; i++) {
                            uw4 uw4Var2 = (uw4) list.get(i);
                            if (uw4Var2.a == b && uw4Var2.b == uw4Var.b) {
                                return uw4Var2;
                            }
                        }
                        return null;
                    }
                    return this.g;
                }
                return this.f;
            }
            return this.e;
        }
        return null;
    }
}
