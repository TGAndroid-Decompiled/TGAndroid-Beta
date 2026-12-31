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
public final class yw4 {
    public static final yw4 l = b(new zv4[0], new zv4[0], Collections.EMPTY_MAP, null, new xw4("", "", "", "", null), null);
    public final zv4[] a;
    public final zv4[] b;
    public final Map c;
    public final xw4 d;
    public final wv4 e;
    public final wv4 f;
    public final wv4 g;
    public final List h;
    public final List i;
    public final long[] j;
    public final zv4[] k;

    public yw4(zv4[] zv4VarArr, zv4[] zv4VarArr2, Map map, xw4 xw4Var, wv4 wv4Var, wv4 wv4Var2, wv4 wv4Var3, List list, List list2) {
        zv4 zv4Var;
        zv4 zv4Var2;
        this.a = zv4VarArr;
        this.b = zv4VarArr2;
        this.c = map;
        this.d = xw4Var;
        this.e = wv4Var;
        this.f = wv4Var2;
        this.g = wv4Var3;
        this.h = list;
        this.i = list2;
        int length = zv4VarArr.length + zv4VarArr2.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            if (i < zv4VarArr.length) {
                zv4Var2 = zv4VarArr[i];
            } else {
                zv4Var2 = zv4VarArr2[i - zv4VarArr.length];
            }
            jArr[i] = (zv4Var2.b() << 30) | i;
        }
        Arrays.sort(jArr);
        long[] jArr2 = new long[length];
        zv4[] zv4VarArr3 = new zv4[length];
        for (int i2 = 0; i2 < length; i2++) {
            long j = jArr[i2];
            int i3 = (int) (1073741823 & j);
            jArr2[i2] = j >>> 30;
            if (i3 < zv4VarArr.length) {
                zv4Var = zv4VarArr[i3];
            } else {
                zv4Var = zv4VarArr2[i3 - zv4VarArr.length];
            }
            zv4VarArr3[i2] = zv4Var;
        }
        this.j = jArr2;
        this.k = zv4VarArr3;
    }

    public static String a(String str, zv4 zv4Var, xw4 xw4Var) {
        int i;
        String str2;
        String str3;
        String str4 = zv4Var.e;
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
            hh2 hh2Var = xw4Var.e;
            if (hh2Var != null) {
                synchronized (hh2Var) {
                    if ("/sdcard".equals(str2)) {
                        str5 = rf6.M0(2131748830, null);
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (((ArrayList) hh2Var.c) == null || elapsedRealtime - hh2Var.b > 10000) {
                            hh2Var.c = pm.g1();
                            hh2Var.b = elapsedRealtime;
                        }
                        while (true) {
                            if (i2 >= ((ArrayList) hh2Var.c).size()) {
                                break;
                            }
                            File file = (File) ((ArrayList) hh2Var.c).get(i2);
                            if (!str2.equals(file.getAbsolutePath())) {
                                i2++;
                            } else if (i2 == 0) {
                                str5 = rf6.M0(2131748830, null);
                            } else {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    str3 = ej0.f(file);
                                } else {
                                    str3 = null;
                                }
                                if (str3 == null || str3.isEmpty()) {
                                    str3 = rf6.M0(2131745369, null);
                                }
                                str5 = str3;
                            }
                        }
                    }
                }
            } else if (str2.matches("/storage/emulated/\\d+") || str2.equals("/sdcard")) {
                str5 = xw4Var.d;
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
        return xw4Var.d;
    }

    public static yw4 b(zv4[] zv4VarArr, zv4[] zv4VarArr2, Map map, String str, xw4 xw4Var, yw4 yw4Var) {
        boolean z;
        int i;
        ww4 ww4Var;
        zv4 zv4Var;
        String str2;
        int i2;
        int i3;
        ww4 ww4Var2;
        zv4 zv4Var2;
        zv4[] zv4VarArr3 = zv4VarArr;
        String str3 = xw4Var.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        int length = zv4VarArr3.length;
        wv4 wv4Var = null;
        ww4 ww4Var3 = null;
        ww4 ww4Var4 = null;
        Integer num = null;
        Integer num2 = null;
        int i4 = 0;
        while (i4 < length) {
            zv4 zv4Var3 = zv4VarArr3[i4];
            if (ww4Var3 == null) {
                ww4Var3 = new ww4(1, 0, xw4Var.b, zv4Var3, zv4VarArr3.length);
                arrayList2.add(0, ww4Var3);
            }
            if (ww4Var4 == null) {
                ww4Var2 = ww4Var3;
                i2 = length;
                i3 = i4;
                zv4Var2 = zv4Var3;
                ww4 ww4Var5 = new ww4(0, 0, str3, zv4Var2, zv4VarArr3.length + zv4VarArr2.length);
                arrayList.add(0, ww4Var5);
                ww4Var4 = ww4Var5;
            } else {
                i2 = length;
                i3 = i4;
                ww4Var2 = ww4Var3;
                zv4Var2 = zv4Var3;
            }
            ww4Var2.a(zv4Var2);
            String str4 = zv4Var2.e;
            int i5 = zv4Var2.b;
            ww4Var4.a(zv4Var2);
            ww4 ww4Var6 = (ww4) hashMap.get(Integer.valueOf(i5));
            if (ww4Var6 == null) {
                int i6 = zv4Var2.b;
                ww4Var6 = new ww4(3, i6, a((String) map.get(Integer.valueOf(i6)), zv4Var2, xw4Var), zv4Var2, 16);
                hashMap.put(Integer.valueOf(i5), ww4Var6);
                if (num == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList.add(0, ww4Var6);
                    num = Integer.valueOf(i5);
                } else {
                    arrayList.add(ww4Var6);
                }
            }
            ww4Var6.a(zv4Var2);
            ww4 ww4Var7 = (ww4) hashMap2.get(Integer.valueOf(i5));
            if (ww4Var7 == null) {
                int i7 = zv4Var2.b;
                ww4Var7 = new ww4(4, i7, a((String) map.get(Integer.valueOf(i7)), zv4Var2, xw4Var), zv4Var2, 16);
                hashMap2.put(Integer.valueOf(i5), ww4Var7);
                if (num2 == null && str != null && str4 != null && str4.startsWith(str)) {
                    arrayList2.add(0, ww4Var7);
                    num2 = Integer.valueOf(i5);
                } else {
                    arrayList2.add(ww4Var7);
                }
            }
            ww4Var7.a(zv4Var2);
            i4 = i3 + 1;
            zv4VarArr3 = zv4VarArr;
            ww4Var3 = ww4Var2;
            length = i2;
        }
        int length2 = zv4VarArr2.length;
        ww4 ww4Var8 = null;
        int i8 = 0;
        while (true) {
            int i9 = 1;
            if (i8 >= length2) {
                break;
            }
            zv4 zv4Var4 = zv4VarArr2[i8];
            if (ww4Var8 == null) {
                ww4Var8 = new ww4(2, 0, xw4Var.c, zv4Var4, zv4VarArr2.length);
                if (ww4Var4 == null) {
                    i9 = 0;
                }
                if (ww4Var3 != null) {
                    i9++;
                }
                arrayList.add(Math.min(i9, arrayList.size()), ww4Var8);
            }
            ww4 ww4Var9 = ww4Var8;
            if (ww4Var4 == null) {
                i = length2;
                ww4Var = ww4Var3;
                zv4Var = zv4Var4;
                ww4 ww4Var10 = new ww4(0, 0, str3, zv4Var, zv4VarArr2.length);
                arrayList.add(0, ww4Var10);
                ww4Var4 = ww4Var10;
            } else {
                i = length2;
                ww4Var = ww4Var3;
                zv4Var = zv4Var4;
            }
            ww4Var9.a(zv4Var);
            int i10 = zv4Var.b;
            ww4Var4.a(zv4Var);
            ww4 ww4Var11 = (ww4) hashMap.get(Integer.valueOf(i10));
            if (ww4Var11 == null) {
                int i11 = zv4Var.b;
                ww4Var11 = new ww4(3, i11, a((String) map.get(Integer.valueOf(i11)), zv4Var, xw4Var), zv4Var, 16);
                hashMap.put(Integer.valueOf(i10), ww4Var11);
                if (num == null && str != null && (str2 = zv4Var.e) != null && str2.startsWith(str)) {
                    arrayList.add(0, ww4Var11);
                    num = Integer.valueOf(i10);
                } else {
                    arrayList.add(ww4Var11);
                }
            }
            ww4Var11.a(zv4Var);
            i8++;
            ww4Var3 = ww4Var;
            ww4Var8 = ww4Var9;
            length2 = i;
        }
        ww4 ww4Var12 = ww4Var3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        wv4 wv4Var2 = null;
        wv4 wv4Var3 = null;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ww4 ww4Var13 = (ww4) arrayList.get(i12);
            byte b = ww4Var13.a;
            if (b != 0 && b != 3) {
                z = false;
            } else {
                z = true;
            }
            wv4 f = f(yw4Var, ww4Var13.b(z));
            arrayList3.add(f);
            if (ww4Var13 == ww4Var4) {
                wv4Var3 = f;
            } else if (ww4Var13 == ww4Var8) {
                wv4Var2 = f;
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size());
        for (int i13 = 0; i13 < arrayList2.size(); i13++) {
            ww4 ww4Var14 = (ww4) arrayList2.get(i13);
            wv4 f2 = f(yw4Var, ww4Var14.b(false));
            arrayList4.add(f2);
            if (ww4Var14 == ww4Var12) {
                wv4Var = f2;
            }
        }
        return new yw4(zv4VarArr, zv4VarArr2, map, xw4Var, wv4Var3, wv4Var, wv4Var2, DesugarCollections.unmodifiableList(arrayList3), DesugarCollections.unmodifiableList(arrayList4));
    }

    public static zv4[] e(zv4[] zv4VarArr, int i, zv4[] zv4VarArr2, int i2, int i3) {
        zv4 zv4Var;
        int i4;
        zv4[] zv4VarArr3 = new zv4[(i3 - i2) + i];
        int i5 = 0;
        int i6 = 0;
        while (i5 < i && i2 < i3) {
            int i7 = i6 + 1;
            if (zv4.a(zv4VarArr[i5], zv4VarArr2[i2]) <= 0) {
                i4 = i5 + 1;
                zv4Var = zv4VarArr[i5];
            } else {
                int i8 = i5;
                zv4Var = zv4VarArr2[i2];
                i2++;
                i4 = i8;
            }
            zv4VarArr3[i6] = zv4Var;
            i6 = i7;
            i5 = i4;
        }
        while (i5 < i) {
            zv4VarArr3[i6] = zv4VarArr[i5];
            i6++;
            i5++;
        }
        while (i2 < i3) {
            zv4VarArr3[i6] = zv4VarArr2[i2];
            i6++;
            i2++;
        }
        return zv4VarArr3;
    }

    public static wv4 f(yw4 yw4Var, wv4 wv4Var) {
        wv4 wv4Var2;
        if (yw4Var != null) {
            wv4Var2 = yw4Var.d(wv4Var);
        } else {
            wv4Var2 = null;
        }
        if (wv4Var2 != null) {
            zv4[] zv4VarArr = wv4Var2.e;
            zv4 zv4Var = wv4Var2.d;
            zv4 zv4Var2 = wv4Var.d;
            zv4[] zv4VarArr2 = wv4Var.e;
            if (zv4Var == zv4Var2 && zv4VarArr.length == zv4VarArr2.length) {
                String str = wv4Var2.c;
                String str2 = wv4Var.c;
                if (str != null ? str.equals(str2) : str2 == null) {
                    for (int i = 0; i < zv4VarArr.length; i++) {
                        if (zv4VarArr[i] == zv4VarArr2[i]) {
                        }
                    }
                    return wv4Var2;
                }
            }
        }
        return wv4Var;
    }

    public final zv4 c(int i, boolean z) {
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

    public final wv4 d(wv4 wv4Var) {
        List list;
        if (wv4Var != null) {
            byte b = wv4Var.a;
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
                            wv4 wv4Var2 = (wv4) list.get(i);
                            if (wv4Var2.a == b && wv4Var2.b == wv4Var.b) {
                                return wv4Var2;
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
