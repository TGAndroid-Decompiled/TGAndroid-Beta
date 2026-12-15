package org.telegram.ui.Dictation;

import android.content.Context;
import android.content.SharedPreferences;
import android.icu.util.ULocale;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public abstract class DictationAsr {
    public static boolean c;
    public static int j;
    public static volatile jp3[] a = new jp3[0];
    public static volatile String[] b = new String[0];
    public static final String[][] d = {new String[]{"uz-Latn", "uz-Latin-Russian", "uz-Cyrl"}};
    public static final ExecutorService e = Executors.newSingleThreadExecutor();
    public static final ExecutorService f = Executors.newSingleThreadExecutor();
    public static final ExecutorService g = Executors.newSingleThreadExecutor();
    public static final ArrayList h = new ArrayList();
    public static final ConcurrentHashMap i = new ConcurrentHashMap();

    public static boolean A(String str, String str2) {
        String o = o(str2);
        for (String str3 : str.split(",")) {
            if (o(str3).equals(o)) {
                return true;
            }
        }
        return false;
    }

    public static String A0(jp3 jp3Var, String str) {
        String[] d2;
        String o = o(str);
        if (o != null && !o.equals(str)) {
            for (String str2 : jp3Var.d(o)) {
                if (str2.equalsIgnoreCase(str)) {
                    return str2;
                }
            }
            str = o;
        }
        String[] d3 = jp3Var.d(str);
        if (d3.length == 0) {
            return str;
        }
        String string = mj7.e1().getString("asr_variant_" + str, null);
        int length = d3.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str3 = d3[i2];
            if (str3.equalsIgnoreCase(string)) {
                return str3;
            }
        }
        return d3[0];
    }

    public static boolean B(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Dictation.DictationAsr.B(int):boolean");
    }

    public static int B0() {
        int i2 = j;
        if (i2 == 0) {
            try {
                int nativeVersion = nativeVersion();
                j = nativeVersion;
                return nativeVersion;
            } catch (Throwable unused) {
                j = 1;
                return 1;
            }
        }
        return i2;
    }

    public static boolean C() {
        return mj7.e1().getBoolean("asr_auto", true);
    }

    public static void C0(jp3 jp3Var, boolean z, kp3 kp3Var) {
        if (jp3Var.f != 0) {
            kp3Var.a(true);
        } else if (!D(jp3Var) && !z && !oq3.b()) {
            kp3Var.a(false);
        } else {
            jp3Var.o.add(kp3Var);
            if (D(jp3Var)) {
                if (jp3Var.l) {
                    return;
                }
                jp3Var.l = true;
                e.execute(new xo3(jp3Var, (byte) 1));
                return;
            }
            w(jp3Var, false);
        }
    }

    public static boolean D(jp3 jp3Var) {
        if (jp3Var != null && new File(u(), jp3Var.b()).exists() && new File(u(), "silero_vad.onnx").exists()) {
            return true;
        }
        return false;
    }

    public static boolean E(jp3 jp3Var) {
        if (jp3Var != null && jp3Var.m) {
            return true;
        }
        return false;
    }

    public static boolean F() {
        if (hoa.o() == 2) {
            return true;
        }
        return false;
    }

    public static boolean G(String str) {
        String string = mj7.e1().getString("asr_langs", null);
        if (string == null) {
            if (str != null) {
                jp3[] a0 = a0();
                int length = a0.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    jp3 jp3Var = a0[i2];
                    if (jp3Var.c(str) && D(jp3Var)) {
                        if (mj7.e1().getBoolean("tinyasr_user_lang_".concat(str), false)) {
                            return true;
                        }
                    } else {
                        i2++;
                    }
                }
            }
            return false;
        }
        return jo4.x(",", string, ",").contains("," + str + ",");
    }

    public static boolean H() {
        if (C()) {
            return true;
        }
        int i2 = 0;
        for (String str : S()) {
            if (G(str) && (i2 = i2 + 1) > 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean I(jp3 jp3Var) {
        if (jp3Var != null && jp3Var.f != 0) {
            return true;
        }
        return false;
    }

    public static boolean J(int i2) {
        if (!glc.h(i2).p()) {
            return true;
        }
        return mj7.e1().getBoolean("asr_local_premium", false);
    }

    public static boolean K(int i2) {
        if (B(i2) && oq3.h()) {
            return true;
        }
        return false;
    }

    public static boolean L(jp3 jp3Var) {
        if (jp3Var != null) {
            SharedPreferences e1 = mj7.e1();
            if (e1.getBoolean("tinyasr_manual_" + jp3Var.a, false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean M(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[4];
            int read = fileInputStream.read(bArr);
            if (read == 4 && bArr[0] == 79 && bArr[1] == 103 && bArr[2] == 103 && bArr[3] == 83) {
                fileInputStream.close();
                return true;
            }
            cg4.b("Dictation: tinyasr: isOgg=false read=" + read + " magic=" + String.format(Locale.US, "%02x%02x%02x%02x", Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255), Integer.valueOf(bArr[2] & 255), Integer.valueOf(bArr[3] & 255)));
            fileInputStream.close();
            return false;
        } catch (IOException e2) {
            cg4.b("Dictation: tinyasr: isOgg io error: " + e2);
            return false;
        }
    }

    public static boolean N() {
        return mj7.e1().getBoolean("asr_paragraphs", true);
    }

    public static boolean O() {
        boolean z = o21.a;
        if (!mj7.e1().getBoolean("asr_show_detected", false)) {
            return false;
        }
        return true;
    }

    public static boolean P() {
        if (B(glc.t0) && oq3.h()) {
            return true;
        }
        return false;
    }

    public static boolean Q() {
        if (P()) {
            if (m() || oq3.b()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void R(String str, boolean[] zArr, adc adcVar, lp3 lp3Var) {
        float[] fArr;
        lp3 lp3Var2;
        int[] iArr;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            File file = new File(str);
            if (M(str)) {
                fArr = nativeDecode(str, new int[3]);
                if (fArr == null) {
                    cg4.b("Dictation: tinyasr: nativeDecode failed err=" + iArr[0] + " errno=" + iArr[1] + " read=" + iArr[2] + " len=" + file.length());
                }
            } else {
                long[] jArr = vhb.K;
                fArr = vhb.c(new rq4(file.getAbsolutePath(), file, (byte) 27), 0L, 0L, new long[1], null, null);
                if (fArr == null) {
                    cg4.b("Dictation: tinyasr: decodeAudio returned null (not ogg, exists=" + file.exists() + " canRead=" + file.canRead() + " len=" + file.length() + ")");
                }
            }
        } catch (Throwable th) {
            cg4.e("Dictation: tinyasr: decode failed", th);
            fArr = null;
        }
        if (fArr != null) {
            cg4.b("Dictation: tinyasr: " + (fArr.length / 16) + " ms of audio decoded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            if (!zArr[0]) {
                lp3Var2 = s(lp3Var, fArr, null);
            } else {
                lp3Var2 = lp3Var;
            }
            bm.f3(new cp3(zArr, lp3Var2, adcVar, fArr));
            return;
        }
        cg4.b("Dictation: tinyasr: can't decode " + str);
        bm.f3(new bp3(zArr, adcVar, (byte) 0));
    }

    public static String[] S() {
        if (!c) {
            g0();
        }
        return b;
    }

    public static String T(String[] strArr, lp3 lp3Var) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (((List) lp3Var.d) != null && C()) {
            linkedHashSet.addAll((List) lp3Var.d);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && Y(str, lp3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public static void U(jp3 jp3Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(u(), jp3Var.b());
        File file2 = new File(u(), "silero_vad.onnx");
        try {
            long nativeLoad = nativeLoad(file.getAbsolutePath(), file2.getAbsolutePath(), null);
            if (nativeLoad == 0) {
                cg4.d("Dictation: tinyasr: " + jp3Var.a + " rejected (" + file.length() + " + " + file2.length() + " bytes)");
                file.delete();
                oq3.g(file);
                SharedPreferences.Editor edit = mj7.e1().edit();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(jp3Var.a);
                edit.remove(sb.toString()).apply();
                jp3Var.l = false;
                if (jp3Var.f == 0) {
                    bm.f3(new ap3(false, jp3Var, (byte) 0));
                }
                p();
                return;
            }
            String[] nativeLangs = nativeLangs(nativeLoad);
            if (nativeLangs != null && nativeLangs.length > 0) {
                jp3Var.d = nativeLangs;
            }
            synchronized (jp3Var) {
                long j2 = jp3Var.f;
                jp3Var.f = nativeLoad;
                if (j2 != 0) {
                    if (jp3Var.j > 0) {
                        jp3Var.k.add(Long.valueOf(j2));
                    } else {
                        nativeFree(j2);
                    }
                }
                j0(jp3Var);
            }
            cg4.b("Dictation: tinyasr: " + jp3Var.a + " loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            bm.f3(new ap3(true, jp3Var, (byte) 0));
        } catch (Throwable th) {
            cg4.e("Dictation: tinyasr: load failed", th);
            jp3Var.l = false;
            bm.f3(new ap3(false, jp3Var, (byte) 0));
        }
    }

    public static void V(String str) {
        if (str == null) {
            return;
        }
        mj7.e1().edit().putBoolean("tinyasr_user_lang_".concat(str), true).apply();
    }

    public static void W(String str) {
        if (i.remove(str) != null) {
            p();
        }
    }

    public static boolean X(long[] jArr) {
        ConcurrentHashMap concurrentHashMap;
        long j2 = 0;
        long j3 = 0;
        for (long[] jArr2 : i.values()) {
            long j4 = jArr2[0];
            j2 += j4;
            j3 += Math.max(j4, jArr2[1]);
        }
        jArr[0] = j2;
        jArr[1] = j3;
        return !concurrentHashMap.isEmpty();
    }

    public static jp3 Y(String str, lp3 lp3Var, boolean z, boolean z2) {
        List list;
        boolean z3;
        jp3[] a0;
        List list2;
        String o = o(str);
        if (z || C() || G(o)) {
            if (z) {
                list = null;
            } else {
                list = (List) lp3Var.d;
            }
            jp3 jp3Var = (jp3) lp3Var.b;
            if (jp3Var.c(o) && l(o, jp3Var, list)) {
                return jp3Var;
            }
            if (!z && !z2 && ((list == null || !list.contains(o)) && (C() || !G(o)))) {
                z3 = false;
            } else {
                z3 = true;
            }
            for (jp3 jp3Var2 : a0()) {
                if (jp3Var2.c(o) && D(jp3Var2) && ((z3 || L(jp3Var2)) && l(o, jp3Var2, list))) {
                    return jp3Var2;
                }
            }
            jp3 Z = Z(o);
            if (Z != null && (((list2 = (List) lp3Var.d) != null && list2.contains(o)) || (z2 && l(o, Z, list)))) {
                return Z;
            }
        }
        return null;
    }

    public static jp3 Z(String str) {
        jp3[] a0;
        jp3 jp3Var = null;
        for (jp3 jp3Var2 : a0()) {
            if (jp3Var2.c(str) && (jp3Var == null || f0(jp3Var2, str) > f0(jp3Var, str))) {
                jp3Var = jp3Var2;
            }
        }
        return jp3Var;
    }

    public static jp3[] a0() {
        if (!c) {
            g0();
        }
        return a;
    }

    public static String b0(String[] strArr) {
        for (String str : strArr) {
            if (str.indexOf(45) >= 0) {
                return TextUtils.join("+", strArr);
            }
        }
        return TextUtils.join("-", strArr);
    }

    public static boolean c0(jp3 jp3Var) {
        if (jp3Var != null && jp3Var.f == 0 && !D(jp3Var) && !oq3.b()) {
            return true;
        }
        return false;
    }

    public static void d0() {
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
    }

    public static void e0(ip3 ip3Var, boolean[] zArr, String str, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        bm.f3(new jh7(zArr, ip3Var, str, iArr, z, (byte) 9));
    }

    public static int f0(jp3 jp3Var, String str) {
        String[] d2 = jp3Var.d(str);
        int length = d2.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = 1;
            if (i2 < length) {
                if (d2[i2].indexOf(45) < 0) {
                    i4 = 0;
                }
                i3 |= i4;
                i2++;
            } else {
                return (d2.length << 1) + i3;
            }
        }
    }

    public static String g(long j2, byte[] bArr, int i2, int i3) {
        return nativeSessionPush(j2, bArr, i2, i3);
    }

    public static synchronized void g0() {
        jp3 jp3Var;
        int i2;
        boolean z;
        int i3;
        String[] strArr;
        synchronized (DictationAsr.class) {
            c = true;
            jp3[] jp3VarArr = a;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            File[] listFiles = u().listFiles();
            int i4 = 0;
            if (listFiles != null) {
                for (File file : listFiles) {
                    String name = file.getName();
                    if (name.endsWith(".tzf")) {
                        String substring = name.substring(0, name.length() - 4);
                        if (substring.indexOf(43) >= 0) {
                            strArr = substring.split("\\+");
                        } else {
                            String[] split = substring.split("-");
                            int length = split.length;
                            int i5 = 0;
                            while (true) {
                                if (i5 < length) {
                                    if (!split[i5].matches("[a-z]{2,3}")) {
                                        strArr = new String[]{substring};
                                        break;
                                    }
                                    i5++;
                                } else {
                                    strArr = split;
                                    break;
                                }
                            }
                        }
                        arrayList2.add(strArr);
                    }
                }
            }
            ArrayList a2 = oq3.a();
            if (a2 != null) {
                int size = a2.size();
                int i6 = 0;
                while (i6 < size) {
                    int i7 = i6 + 1;
                    TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) a2.get(i6);
                    if (oq3.j(tL_transcriptionModel)) {
                        String[] strArr2 = (String[]) tL_transcriptionModel.languages.toArray(new String[0]);
                        int size2 = arrayList2.size();
                        String[] strArr3 = strArr2;
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj = arrayList2.get(i8);
                            i8++;
                            String[] strArr4 = (String[]) obj;
                            if (q0(strArr4, strArr2)) {
                                strArr3 = strArr4;
                            }
                        }
                        k(arrayList, jp3VarArr, strArr3, strArr2, tL_transcriptionModel.document.size);
                    }
                    i6 = i7;
                }
            }
            int size3 = arrayList2.size();
            int i9 = 0;
            while (i9 < size3) {
                int i10 = i9 + 1;
                String[] strArr5 = (String[]) arrayList2.get(i9);
                int size4 = arrayList.size();
                boolean z2 = false;
                int i11 = 0;
                while (i11 < size4) {
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    z2 |= q0(((jp3) obj2).c, strArr5);
                }
                if (!z2) {
                    k(arrayList, jp3VarArr, strArr5, strArr5, new File(u(), b0(strArr5) + ".tzf").length());
                }
                i9 = i10;
            }
            loop6: while (true) {
                int size5 = arrayList.size();
                int i12 = i4;
                while (i12 < size5) {
                    Object obj3 = arrayList.get(i12);
                    i12++;
                    jp3Var = (jp3) obj3;
                    String[] strArr6 = jp3Var.b;
                    int length2 = strArr6.length;
                    int i13 = i4;
                    int i14 = i13;
                    while (i13 < length2) {
                        String str = strArr6[i13];
                        int f0 = f0(jp3Var, str);
                        int size6 = arrayList.size();
                        int i15 = i4;
                        int i16 = i15;
                        while (i16 < size6) {
                            Object obj4 = arrayList.get(i16);
                            i16++;
                            jp3 jp3Var2 = (jp3) obj4;
                            if (jp3Var2 != jp3Var) {
                                i15 = Math.max(i15, f0(jp3Var2, str));
                            }
                        }
                        if (i15 >= f0 && i15 != 0) {
                            if (i15 > f0) {
                                i3 = 1;
                            } else {
                                i3 = i4;
                            }
                            i14 |= i3;
                            i13++;
                        } else {
                            i2 = i4;
                            break;
                        }
                    }
                    i2 = 1;
                    int size7 = arrayList.size();
                    int i17 = i4;
                    while (i17 < size7) {
                        Object obj5 = arrayList.get(i17);
                        i17++;
                        jp3 jp3Var3 = (jp3) obj5;
                        if (i14 == 0 && jp3Var3 != jp3Var) {
                            int length3 = jp3Var3.b.length;
                            String[] strArr7 = jp3Var.b;
                            if (length3 > strArr7.length) {
                                int length4 = strArr7.length;
                                boolean z3 = true;
                                for (int i18 = i4; i18 < length4; i18++) {
                                    String str2 = strArr7[i18];
                                    if (f0(jp3Var3, str2) >= f0(jp3Var, str2)) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    z3 &= z;
                                }
                                if (z3) {
                                    i2 = 1;
                                    i14 = 1;
                                }
                            }
                        }
                        i4 = 0;
                    }
                    if (i2 == 0 || i14 == 0) {
                        i4 = 0;
                    }
                }
                arrayList.remove(jp3Var);
                i4 = 0;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size8 = arrayList.size();
            int i19 = 0;
            while (i19 < size8) {
                Object obj6 = arrayList.get(i19);
                i19++;
                Collections.addAll(linkedHashSet, ((jp3) obj6).b);
            }
            a = (jp3[]) arrayList.toArray(new jp3[0]);
            b = (String[]) linkedHashSet.toArray(new String[0]);
        }
    }

    public static long h(jp3 jp3Var) {
        long j2;
        synchronized (jp3Var) {
            if (jp3Var.f != 0) {
                jp3Var.j++;
            }
            j2 = jp3Var.f;
        }
        return j2;
    }

    public static void h0(jp3 jp3Var) {
        synchronized (jp3Var) {
            int i2 = jp3Var.j - 1;
            jp3Var.j = i2;
            if (i2 > 0) {
                return;
            }
            ArrayList arrayList = jp3Var.k;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                nativeFree(((Long) obj).longValue());
            }
            jp3Var.k.clear();
        }
    }

    public static long i(jp3 jp3Var) {
        boolean z;
        if (N() && new File(u(), "tinypar.tpar").exists()) {
            synchronized (jp3Var.i) {
                synchronized (jp3Var) {
                    if (jp3Var.g == 0 && !jp3Var.h && jp3Var.f != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long nativeLoad = nativeLoad(new File(u(), jp3Var.b()).getAbsolutePath(), new File(u(), "silero_vad.onnx").getAbsolutePath(), new File(u(), "tinypar.tpar").getAbsolutePath());
                    synchronized (jp3Var) {
                        if (nativeLoad == 0) {
                            jp3Var.h = true;
                            cg4.d("Dictation: tinyasr: " + jp3Var.a + " with tinypar rejected: no paragraphs");
                        } else if (jp3Var.g == 0 && jp3Var.f != 0 && N()) {
                            jp3Var.g = nativeLoad;
                            cg4.b("Dictation: tinyasr: " + jp3Var.a + " with tinypar loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                        } else {
                            nativeFree(nativeLoad);
                        }
                    }
                }
                synchronized (jp3Var) {
                    long j2 = jp3Var.g;
                    if (j2 != 0) {
                        jp3Var.j++;
                        return j2;
                    }
                    return h(jp3Var);
                }
            }
        }
        return h(jp3Var);
    }

    public static void i0(Runnable runnable) {
        h.remove(runnable);
    }

    public static void j(Runnable runnable) {
        h.add(runnable);
    }

    public static void j0(jp3 jp3Var) {
        long j2 = jp3Var.g;
        if (j2 != 0) {
            if (jp3Var.j > 0) {
                jp3Var.k.add(Long.valueOf(j2));
            } else {
                nativeFree(j2);
            }
            jp3Var.g = 0L;
        }
        jp3Var.h = false;
    }

    public static void k(ArrayList arrayList, jp3[] jp3VarArr, String[] strArr, String[] strArr2, long j2) {
        String b0 = b0(strArr);
        List<String> asList = Arrays.asList(strArr2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : asList) {
            linkedHashSet.add(o(str));
        }
        String[] strArr3 = (String[]) linkedHashSet.toArray(new String[0]);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((jp3) obj).a.equals(b0)) {
                return;
            }
        }
        for (jp3 jp3Var : jp3VarArr) {
            if (jp3Var.a.equals(b0)) {
                if (j2 > 0) {
                    jp3Var.e = j2;
                }
                jp3Var.c = strArr2;
                arrayList.add(jp3Var);
                return;
            }
        }
        arrayList.add(new jp3(b0, strArr3, strArr2, j2));
    }

    public static lp3 k0(String str, ArrayList arrayList, ArrayList arrayList2) {
        jp3[] a0;
        jp3 Z = Z(str);
        if (Z != null) {
            int i2 = -1;
            for (jp3 jp3Var : a0()) {
                if (jp3Var.c(str)) {
                    int f0 = (D(jp3Var) ? 1 : 0) + (f0(jp3Var, str) * 1000);
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        String str2 = (String) obj;
                        if (!str.equals(str2) && jp3Var.c(str2)) {
                            f0 += 10;
                        }
                    }
                    if (f0 > i2) {
                        Z = jp3Var;
                        i2 = f0;
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder(str);
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            String str3 = (String) obj2;
            if (!str3.equals(str) && Z.c(str3)) {
                sb.append(',');
                sb.append(str3);
            }
        }
        return new lp3(Z, sb.toString(), arrayList2, (byte) 0);
    }

    public static boolean l(String str, jp3 jp3Var, List list) {
        if (list == null || "en".equals(str) || list.contains(str) || (!C() && G(str))) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!"en".equals(str2) && jp3Var.c(str2)) {
                return false;
            }
        }
        return true;
    }

    public static lp3 l0(ArrayList arrayList) {
        String[] S;
        ArrayList arrayList2 = new ArrayList();
        int i2 = 0;
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                String language = Locale.forLanguageTag((String) obj).getLanguage();
                if (!TextUtils.isEmpty(language) && !arrayList2.contains(language)) {
                    arrayList2.add(language);
                }
            }
        }
        if (!C()) {
            ArrayList arrayList3 = new ArrayList();
            for (String str : S()) {
                if (G(str)) {
                    arrayList3.add(str);
                }
            }
            if (!arrayList3.isEmpty()) {
                String str2 = (String) arrayList3.get(0);
                int size2 = arrayList2.size();
                while (true) {
                    if (i2 >= size2) {
                        break;
                    }
                    Object obj2 = arrayList2.get(i2);
                    i2++;
                    String str3 = (String) obj2;
                    if (arrayList3.contains(str3)) {
                        str2 = str3;
                        break;
                    }
                }
                return k0(str2, arrayList3, arrayList2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            String str4 = (String) obj3;
            if (Z(str4) != null) {
                return k0(str4, arrayList2, arrayList2);
            }
        }
        jp3[] a0 = a0();
        jp3 jp3Var = null;
        if (a0.length == 0) {
            oq3.k();
            return null;
        }
        int length = a0.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            jp3 jp3Var2 = a0[i5];
            if (D(jp3Var2) && L(jp3Var2)) {
                jp3Var = jp3Var2;
                break;
            }
            i5++;
        }
        for (jp3 jp3Var3 : a0) {
            if (jp3Var == null && D(jp3Var3)) {
                jp3Var = jp3Var3;
            }
        }
        if (jp3Var == null) {
            jp3Var = a0[0];
        }
        return new lp3(jp3Var, TextUtils.join(",", jp3Var.b), arrayList2, (byte) 0);
    }

    public static boolean m() {
        for (jp3 jp3Var : a0()) {
            if (D(jp3Var)) {
                return true;
            }
        }
        return false;
    }

    public static lp3 m0(lp3 lp3Var, float[] fArr, String[] strArr) {
        lp3 n0 = n0(strArr, fArr, lp3Var, false);
        if (n0 != null && !C() && ((String) n0.c).indexOf(44) >= 0) {
            return new lp3((jp3) n0.b, n0.s(), (List) n0.d, (byte) 0);
        }
        return n0;
    }

    public static void n(StringBuilder sb, JSONArray jSONArray, ArrayList arrayList, int i2) {
        String str;
        if (jSONArray != null) {
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i3);
                if (optJSONObject != null) {
                    str = optJSONObject.optString("text");
                } else {
                    str = "";
                }
                if (!str.isEmpty()) {
                    if (!"\n".equals(str) && !"\n\n".equals(str)) {
                        if (sb.length() > 0 && !optJSONObject.optBoolean("join")) {
                            sb.append(' ');
                        }
                        if (arrayList != null) {
                            arrayList.add(Integer.valueOf(sb.length()));
                            arrayList.add(Integer.valueOf(str.length() + sb.length()));
                            arrayList.add(Integer.valueOf(Math.round(((float) optJSONObject.optDouble("start")) * 1000.0f) + i2));
                            arrayList.add(Integer.valueOf(Math.round(((float) optJSONObject.optDouble("end")) * 1000.0f) + i2));
                        }
                        sb.append(str);
                    } else if (sb.length() > 0) {
                        sb.append(str);
                    }
                }
            }
        }
    }

    public static lp3 n0(String[] strArr, float[] fArr, lp3 lp3Var, boolean z) {
        if (strArr != null && fArr != null && strArr.length == fArr.length) {
            jp3[] a0 = a0();
            if (a0.length != 0) {
                jp3[] jp3VarArr = new jp3[fArr.length];
                float[] fArr2 = new float[a0.length];
                for (int i2 = 0; i2 < fArr.length; i2++) {
                    if (fArr[i2] >= 0.1f) {
                        jp3 Y = Y(strArr[i2], lp3Var, z, false);
                        jp3VarArr[i2] = Y;
                        if (Y != null) {
                            for (int i3 = 0; i3 < a0.length; i3++) {
                                if (a0[i3] == jp3VarArr[i2]) {
                                    fArr2[i3] = fArr2[i3] + fArr[i2];
                                }
                            }
                        }
                    }
                }
                int i4 = 0;
                for (int i5 = 1; i5 < a0.length; i5++) {
                    if (fArr2[i5] > fArr2[i4]) {
                        i4 = i5;
                    }
                }
                if (fArr2[i4] != 0.0f) {
                    jp3 jp3Var = a0[i4];
                    StringBuilder sb = new StringBuilder();
                    int length = fArr.length;
                    Integer[] numArr = new Integer[length];
                    for (int i6 = 0; i6 < length; i6++) {
                        numArr[i6] = Integer.valueOf(i6);
                    }
                    Arrays.sort(numArr, new yo3(fArr, (byte) 0));
                    for (int i7 = 0; i7 < length; i7++) {
                        int intValue = numArr[i7].intValue();
                        if (fArr[intValue] >= 0.1f && jp3VarArr[intValue] == jp3Var) {
                            if (sb.length() > 0) {
                                sb.append(',');
                            }
                            sb.append(strArr[intValue]);
                        }
                    }
                    String s = lp3Var.s();
                    if (jp3Var.c(s) && !A(sb.toString(), s)) {
                        sb.append(',');
                        sb.append(s);
                    }
                    return new lp3(jp3Var, sb.toString(), (List) lp3Var.d, (byte) 0);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    private static native float[] nativeDecode(String str, int[] iArr);

    public static native void nativeFileFree(long j2);

    private static native String nativeFileLang(long j2);

    public static native long nativeFileNew(long j2, float[] fArr, String str, int i2);

    public static native String nativeFileNext(long j2);

    private static native void nativeFree(long j2);

    private static native String[] nativeLangs(long j2);

    private static native long nativeLoad(String str, String str2, String str3);

    private static native void nativePinFast();

    public static native String nativeSessionFinish(long j2);

    public static native void nativeSessionFree(long j2);

    public static native long nativeSessionNew(long j2, String str, String str2, int i2, boolean z);

    public static native String nativeSessionPush(long j2, byte[] bArr, int i2, int i3);

    private static native int nativeVersion();

    public static String o(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf(45);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        return str.toLowerCase(Locale.ROOT);
    }

    public static lp3 o0(String str, lp3 lp3Var) {
        jp3 Y = Y(str, lp3Var, false, false);
        if (Y == null) {
            return null;
        }
        return new lp3(Y, str, (List) lp3Var.d, (byte) 0);
    }

    public static void p() {
        bm.f3(new fp3((byte) 0));
    }

    public static lp3 p0(String str, lp3 lp3Var, boolean z) {
        jp3 Y = Y(str, lp3Var, z, true);
        if (Y == null) {
            return null;
        }
        return new lp3(Y, str, (List) lp3Var.d, (byte) 0);
    }

    public static String q(String str, String str2, boolean z) {
        if (str.isEmpty()) {
            return str2;
        }
        if (str2.isEmpty()) {
            return str;
        }
        if (z) {
            return str.concat(str2);
        }
        return jo4.x(str, " ", str2);
    }

    public static boolean q0(String[] strArr, String[] strArr2) {
        String[] strArr3 = new String[strArr.length];
        String[] strArr4 = new String[strArr2.length];
        for (int i2 = 0; i2 < strArr.length; i2++) {
            strArr3[i2] = strArr[i2].toLowerCase(Locale.ROOT);
        }
        for (int i3 = 0; i3 < strArr2.length; i3++) {
            strArr4[i3] = strArr2[i3].toLowerCase(Locale.ROOT);
        }
        Arrays.sort(strArr3);
        Arrays.sort(strArr4);
        return Arrays.equals(strArr3, strArr4);
    }

    public static void r() {
        jp3[] a0;
        for (jp3 jp3Var : a0()) {
            synchronized (jp3Var) {
                if (jp3Var.f != 0) {
                    if (jp3Var.j > 0) {
                        jp3Var.k.add(Long.valueOf(jp3Var.f));
                    } else {
                        nativeFree(jp3Var.f);
                    }
                    jp3Var.f = 0L;
                }
                j0(jp3Var);
                jp3Var.l = false;
            }
            synchronized (jp3Var.p) {
                jp3Var.p.clear();
            }
        }
        File[] listFiles = u().listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                file.delete();
            }
        }
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        File file2 = new File(context.getApplicationContext().getFilesDir(), "tinylid.bin");
        file2.delete();
        oq3.g(file2);
        mj7.e1().edit().remove("tinylid_etag").remove("tinylid_checked").remove("tinylid_lang").apply();
        DictationLid.e = false;
        DictationLid.a.execute(new fp3((byte) 1));
        SharedPreferences.Editor edit = mj7.e1().edit();
        for (String str : mj7.e1().getAll().keySet()) {
            if (str.startsWith("tinyasr_etag_") || str.startsWith("tinyasr_checked_") || str.startsWith("tinyasr_manual_") || str.startsWith("tinyasr_user_lang_")) {
                edit.remove(str);
            }
        }
        edit.apply();
        SharedPreferences.Editor edit2 = mj7.e1().edit();
        for (String str2 : mj7.e1().getAll().keySet()) {
            if (str2.startsWith("speech_doc_")) {
                edit2.remove(str2);
            }
        }
        edit2.apply();
        g0();
        cg4.b("Dictation: tinyasr: models, VAD, tinypar and tinylid deleted");
        p();
    }

    public static void r0(String str) {
        mj7.e1().edit().putBoolean("asr_auto", false).putString("asr_langs", str).apply();
    }

    public static defpackage.lp3 s(defpackage.lp3 r13, float[] r14, java.lang.String[] r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Dictation.DictationAsr.s(lp3, float[], java.lang.String[]):lp3");
    }

    public static void s0(boolean z) {
        mj7.e1().edit().putBoolean("asr_auto", z).apply();
    }

    public static lp3 t(float[] fArr, String[] strArr, boolean[] zArr) {
        boolean z;
        boolean z2;
        String[] strArr2;
        lp3 s;
        String str;
        if (strArr != null) {
            strArr[0] = null;
        }
        zArr[0] = false;
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        jp3[] a0 = a0();
        int length = a0.length;
        int i2 = 0;
        while (true) {
            z = true;
            if (i2 < length) {
                jp3 jp3Var = a0[i2];
                if (D(jp3Var) && L(jp3Var)) {
                    z2 = true;
                    break;
                }
                i2++;
            } else {
                z2 = false;
                break;
            }
        }
        DictationLid.a(context, z2, true);
        lp3 l0 = l0(null);
        if (l0 == null || fArr == null || fArr.length == 0 || (s = s(l0, fArr, (strArr2 = new String[1]))) == l0) {
            return null;
        }
        if (strArr2[0] != null && strArr != null) {
            if (s != null) {
                str = (String) s.c;
            } else {
                str = "-" + strArr2[0];
            }
            strArr[0] = str;
        }
        if (strArr2[0] == null || s == null) {
            z = false;
        }
        zArr[0] = z;
        return s;
    }

    public static void t0(java.lang.String r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Dictation.DictationAsr.t0(java.lang.String, boolean):void");
    }

    public static File u() {
        return new File(a.b.getFilesDir(), "tinyasr");
    }

    public static void u0(String str, String str2) {
        SharedPreferences.Editor edit = mj7.e1().edit();
        edit.putString("asr_variant_" + str, str2).apply();
    }

    public static void v(jp3 jp3Var, String str) {
        if (jp3Var != null) {
            if (D(jp3Var)) {
                if (str != null) {
                    V(str);
                    p();
                    return;
                }
                return;
            }
            SharedPreferences.Editor edit = mj7.e1().edit();
            edit.putBoolean("tinyasr_manual_" + jp3Var.a, true).apply();
            if (str != null) {
                synchronized (jp3Var.p) {
                    jp3Var.p.add(str);
                }
                if (jp3Var.m) {
                    p();
                    return;
                }
            }
            w(jp3Var, false);
            Context context = a.b;
            if (context == null) {
                ExecutorService executorService = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
        }
    }

    public static String v0() {
        String[] S;
        if (C()) {
            return null;
        }
        String str = null;
        for (String str2 : S()) {
            if (G(str2)) {
                if (str != null) {
                    return null;
                }
                str = str2;
            }
        }
        return str;
    }

    public static void w(jp3 jp3Var, boolean z) {
        long j2;
        long j3;
        if (jp3Var.m) {
            return;
        }
        jp3Var.m = true;
        jp3Var.n = 0.0f;
        if (!new File(u(), "silero_vad.onnx").exists()) {
            TLRPC.TL_transcriptionModel f2 = oq3.f(oq3.a(), "silero-vad");
            if (f2 != null) {
                j2 = f2.document.size;
            } else {
                j2 = 0;
            }
            if (j2 > 0) {
                TLRPC.TL_transcriptionModel f3 = oq3.f(oq3.a(), "silero-vad");
                if (f3 != null) {
                    j3 = f3.document.size;
                } else {
                    j3 = 0;
                }
            } else {
                j3 = 2300000;
            }
            i.putIfAbsent("silero_vad.onnx", new long[]{0, j3});
            p();
        }
        if (!new File(u(), jp3Var.b()).exists()) {
            i.putIfAbsent(jp3Var.b(), new long[]{0, jp3Var.e});
            p();
        }
        p();
        y(z);
        f.execute(new ap3(z, jp3Var, (byte) 1));
    }

    public static void w0(float[] fArr, lp3 lp3Var, ip3 ip3Var, boolean[] zArr, boolean z) {
        long h2;
        int i2;
        long nativeFileNew;
        String nativeFileNext;
        boolean z2;
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
        jp3 jp3Var = (jp3) lp3Var.b;
        if (z) {
            h2 = i(jp3Var);
        } else {
            h2 = h(jp3Var);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i3 = (h2 > 0L ? 1 : (h2 == 0L ? 0 : -1));
        if (i3 == 0) {
            nativeFileNew = 0;
        } else {
            String a2 = jp3Var.a((String) lp3Var.c);
            if (F()) {
                i2 = 4;
            } else {
                i2 = 2;
            }
            nativeFileNew = nativeFileNew(h2, fArr, a2, i2);
        }
        if (nativeFileNew == 0) {
            if (i3 != 0) {
                h0(jp3Var);
            }
            cg4.b("Dictation: tinyasr: can't transcribe");
            bm.f3(new vj3(zArr, ip3Var, (byte) 12));
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        boolean z3 = true;
        while (!zArr[0] && (nativeFileNext = nativeFileNext(nativeFileNew)) != null) {
            try {
                if (z3) {
                    cg4.b("Dictation: tinyasr: file, first words in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                    z2 = false;
                } else {
                    z2 = z3;
                }
                try {
                    n(sb, new JSONArray(nativeFileNext), arrayList, 0);
                } catch (Exception e2) {
                    cg4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e2.getClass().getSimpleName());
                }
                e0(ip3Var, zArr, sb.toString(), arrayList, false);
                z3 = z2;
            } catch (Throwable th) {
                nativeFileFree(nativeFileNew);
                h0(jp3Var);
                throw th;
            }
        }
        cg4.b("Dictation: tinyasr: file " + lp3Var + " in " + nativeFileLang(nativeFileNew) + ", " + sb.length() + " chars in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        nativeFileFree(nativeFileNew);
        h0(jp3Var);
        e0(ip3Var, zArr, sb.toString(), arrayList, true);
    }

    public static int x(String str, TLRPC.TL_transcriptionModel tL_transcriptionModel, jp3 jp3Var, boolean z) {
        File file = new File(u(), str);
        if (tL_transcriptionModel == null && !file.exists()) {
            cg4.b("Dictation: tinyasr: " + str + " isn't on the server");
        }
        try {
            return oq3.c(tL_transcriptionModel, file, z, new ww2(str, jp3Var, new long[]{0}, (byte) 7));
        } finally {
            W(str);
        }
    }

    public static jp3 x0(String str) {
        jp3[] a0;
        for (jp3 jp3Var : a0()) {
            if (jp3Var.c(str) && D(jp3Var)) {
                ArrayList a2 = oq3.a();
                if (oq3.i(oq3.f(a2, jp3Var.c), new File(u(), jp3Var.b())) || oq3.i(oq3.f(a2, "silero-vad"), new File(u(), "silero_vad.onnx")) || (N() && oq3.i(oq3.f(a2, "tinypar"), new File(u(), "tinypar.tpar")))) {
                    return jp3Var;
                }
            }
        }
        return null;
    }

    public static void y(boolean z) {
        if (!N()) {
            return;
        }
        g.execute(new gp3((byte) 0, z));
    }

    public static float y0(String str) {
        jp3[] a0;
        float f2 = 0.0f;
        if (str == null) {
            return 0.0f;
        }
        for (jp3 jp3Var : a0()) {
            if (jp3Var.c(str) && E(jp3Var)) {
                synchronized (jp3Var.p) {
                    if (jp3Var.p.contains(str)) {
                        f2 = Math.max(f2, jp3Var.n);
                    }
                }
            }
        }
        return f2;
    }

    public static boolean z(JSONArray jSONArray, JSONArray jSONArray2) {
        JSONObject jSONObject;
        if (jSONArray == null || jSONArray.length() <= 0) {
            jSONArray = jSONArray2;
        }
        if (jSONArray != null) {
            jSONObject = jSONArray.optJSONObject(0);
        } else {
            jSONObject = null;
        }
        if (jSONObject == null || !jSONObject.optBoolean("join")) {
            return false;
        }
        return true;
    }

    public static String z0(ArrayList arrayList) {
        if (arrayList.size() >= 2) {
            int i2 = 0;
            String o = o((String) arrayList.get(0));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                String str = (String) obj;
                if (str.equalsIgnoreCase(o)) {
                    return str;
                }
            }
            if (Build.VERSION.SDK_INT >= 24) {
                String script = ULocale.addLikelySubtags(a3.a(o)).getScript();
                if (!TextUtils.isEmpty(script)) {
                    int size2 = arrayList.size();
                    while (i2 < size2) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        String str2 = (String) obj2;
                        String[] split = str2.split("-");
                        if (split.length == 2 && split[1].equalsIgnoreCase(script)) {
                            return str2;
                        }
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
