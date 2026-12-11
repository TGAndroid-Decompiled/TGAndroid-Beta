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
    public static volatile uo3[] a = new uo3[0];
    public static volatile String[] b = new String[0];
    public static final String[][] d = {new String[]{"uz-Latn", "uz-Latin-Russian", "uz-Cyrl"}};
    public static final ExecutorService e = Executors.newSingleThreadExecutor();
    public static final ExecutorService f = Executors.newSingleThreadExecutor();
    public static final ExecutorService g = Executors.newSingleThreadExecutor();
    public static final ArrayList h = new ArrayList();
    public static final ConcurrentHashMap i = new ConcurrentHashMap();

    public static boolean A() {
        return li7.e1().getBoolean("asr_auto", true);
    }

    public static boolean B(uo3 uo3Var) {
        if (uo3Var != null && new File(t(), uo3Var.b()).exists() && new File(t(), "silero_vad.onnx").exists()) {
            return true;
        }
        return false;
    }

    public static boolean C(uo3 uo3Var) {
        if (uo3Var != null && uo3Var.m) {
            return true;
        }
        return false;
    }

    public static boolean D() {
        if (uma.o() == 2) {
            return true;
        }
        return false;
    }

    public static boolean E(String str) {
        String string = li7.e1().getString("asr_langs", null);
        if (string == null) {
            if (str != null) {
                uo3[] W = W();
                int length = W.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    uo3 uo3Var = W[i2];
                    if (uo3Var.c(str) && B(uo3Var)) {
                        if (li7.e1().getBoolean("tinyasr_user_lang_".concat(str), false)) {
                            return true;
                        }
                    } else {
                        i2++;
                    }
                }
            }
            return false;
        }
        return ah4.y(",", string, ",").contains("," + str + ",");
    }

    public static boolean F(uo3 uo3Var) {
        if (uo3Var != null && uo3Var.f != 0) {
            return true;
        }
        return false;
    }

    public static boolean G(int i2) {
        if (!djc.h(i2).p()) {
            return true;
        }
        return li7.e1().getBoolean("asr_local_premium", false);
    }

    public static boolean H(int i2) {
        if (z(i2) && yp3.h()) {
            return true;
        }
        return false;
    }

    public static boolean I(uo3 uo3Var) {
        if (uo3Var != null) {
            SharedPreferences e1 = li7.e1();
            if (e1.getBoolean("tinyasr_manual_" + uo3Var.a, false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[4];
            int read = fileInputStream.read(bArr);
            if (read == 4 && bArr[0] == 79 && bArr[1] == 103 && bArr[2] == 103 && bArr[3] == 83) {
                fileInputStream.close();
                return true;
            }
            lf4.b("Dictation: tinyasr: isOgg=false read=" + read + " magic=" + String.format(Locale.US, "%02x%02x%02x%02x", Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255), Integer.valueOf(bArr[2] & 255), Integer.valueOf(bArr[3] & 255)));
            fileInputStream.close();
            return false;
        } catch (IOException e2) {
            lf4.b("Dictation: tinyasr: isOgg io error: " + e2);
            return false;
        }
    }

    public static boolean K() {
        return li7.e1().getBoolean("asr_paragraphs", true);
    }

    public static boolean L() {
        boolean z = o21.a;
        if (!li7.e1().getBoolean("asr_show_detected", false)) {
            return false;
        }
        return true;
    }

    public static boolean M() {
        if (z(djc.t0) && yp3.h()) {
            return true;
        }
        return false;
    }

    public static boolean N() {
        if (M()) {
            if (m() || yp3.b()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void O(String str, boolean[] zArr, yac yacVar, wo3 wo3Var) {
        float[] fArr;
        wo3 wo3Var2;
        try {
            File file = new File(str);
            if (J(str)) {
                int[] iArr = new int[3];
                fArr = nativeDecode(str, iArr);
                if (fArr == null) {
                    lf4.b("Dictation: tinyasr: nativeDecode failed err=" + iArr[0] + " errno=" + iArr[1] + " read=" + iArr[2] + " len=" + file.length());
                }
            } else {
                fArr = zfb.b(new bq4(file.getAbsolutePath(), file, (byte) 27), 0L, 0L, new long[1], null);
                if (fArr == null) {
                    lf4.b("Dictation: tinyasr: decodeAudio returned null (not ogg, exists=" + file.exists() + " canRead=" + file.canRead() + " len=" + file.length() + ")");
                }
            }
        } catch (Throwable th) {
            lf4.e("Dictation: tinyasr: decode failed", th);
            fArr = null;
        }
        if (fArr == null) {
            lf4.b("Dictation: tinyasr: can't decode " + str);
            am.f3(new jo3(zArr, yacVar, (byte) 0));
            return;
        }
        if (!zArr[0]) {
            wo3Var2 = s(fArr, wo3Var);
        } else {
            wo3Var2 = wo3Var;
        }
        am.f3(new ko3(zArr, wo3Var2, yacVar, fArr));
    }

    public static String[] P() {
        if (!c) {
            c0();
        }
        return b;
    }

    public static void Q(uo3 uo3Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(t(), uo3Var.b());
        File file2 = new File(t(), "silero_vad.onnx");
        try {
            long nativeLoad = nativeLoad(file.getAbsolutePath(), file2.getAbsolutePath(), null);
            if (nativeLoad == 0) {
                lf4.d("Dictation: tinyasr: " + uo3Var.a + " rejected (" + file.length() + " + " + file2.length() + " bytes)");
                file.delete();
                yp3.g(file);
                SharedPreferences.Editor edit = li7.e1().edit();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(uo3Var.a);
                edit.remove(sb.toString()).apply();
                uo3Var.l = false;
                if (uo3Var.f == 0) {
                    am.f3(new mo3(false, uo3Var, (byte) 0));
                }
                p();
                return;
            }
            String[] nativeLangs = nativeLangs(nativeLoad);
            if (nativeLangs != null && nativeLangs.length > 0) {
                uo3Var.d = nativeLangs;
            }
            synchronized (uo3Var) {
                long j2 = uo3Var.f;
                uo3Var.f = nativeLoad;
                if (j2 != 0) {
                    if (uo3Var.j > 0) {
                        uo3Var.k.add(Long.valueOf(j2));
                    } else {
                        nativeFree(j2);
                    }
                }
                f0(uo3Var);
            }
            lf4.b("Dictation: tinyasr: " + uo3Var.a + " loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            am.f3(new mo3(true, uo3Var, (byte) 0));
        } catch (Throwable th) {
            lf4.e("Dictation: tinyasr: load failed", th);
            uo3Var.l = false;
            am.f3(new mo3(false, uo3Var, (byte) 0));
        }
    }

    public static void R(String str) {
        if (str == null) {
            return;
        }
        li7.e1().edit().putBoolean("tinyasr_user_lang_".concat(str), true).apply();
    }

    public static void S(String str) {
        if (i.remove(str) != null) {
            p();
        }
    }

    public static boolean T(long[] jArr) {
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

    public static uo3 U(String str, wo3 wo3Var, boolean z, boolean z2) {
        ArrayList arrayList;
        boolean z3;
        uo3[] W;
        ArrayList arrayList2;
        if (z) {
            arrayList = null;
        } else {
            arrayList = (ArrayList) wo3Var.d;
        }
        uo3 uo3Var = (uo3) wo3Var.b;
        if (uo3Var.c(str) && l(str, uo3Var, arrayList)) {
            return uo3Var;
        }
        if (!z && !z2 && ((arrayList == null || !arrayList.contains(str)) && (A() || !E(str)))) {
            z3 = false;
        } else {
            z3 = true;
        }
        for (uo3 uo3Var2 : W()) {
            if (uo3Var2.c(str) && B(uo3Var2) && ((z3 || I(uo3Var2)) && l(str, uo3Var2, arrayList))) {
                return uo3Var2;
            }
        }
        uo3 V = V(str);
        if (V == null || (((arrayList2 = (ArrayList) wo3Var.d) == null || !arrayList2.contains(str)) && (!z2 || !l(str, V, arrayList)))) {
            return null;
        }
        return V;
    }

    public static uo3 V(String str) {
        uo3[] W;
        uo3 uo3Var = null;
        for (uo3 uo3Var2 : W()) {
            if (uo3Var2.c(str) && (uo3Var == null || b0(uo3Var2, str) > b0(uo3Var, str))) {
                uo3Var = uo3Var2;
            }
        }
        return uo3Var;
    }

    public static uo3[] W() {
        if (!c) {
            c0();
        }
        return a;
    }

    public static String X(String[] strArr) {
        for (String str : strArr) {
            if (str.indexOf(45) >= 0) {
                return TextUtils.join("+", strArr);
            }
        }
        return TextUtils.join("-", strArr);
    }

    public static boolean Y(uo3 uo3Var) {
        if (uo3Var != null && uo3Var.f == 0 && !B(uo3Var) && !yp3.b()) {
            return true;
        }
        return false;
    }

    public static void Z() {
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
    }

    public static void a0(to3 to3Var, boolean[] zArr, String str, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        am.f3(new ig7(zArr, to3Var, str, iArr, z, (byte) 9));
    }

    public static int b0(uo3 uo3Var, String str) {
        String[] d2 = uo3Var.d(str);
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

    public static synchronized void c0() {
        uo3 uo3Var;
        int i2;
        boolean z;
        int i3;
        String[] strArr;
        synchronized (DictationAsr.class) {
            c = true;
            uo3[] uo3VarArr = a;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            File[] listFiles = t().listFiles();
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
            ArrayList a2 = yp3.a();
            if (a2 != null) {
                int size = a2.size();
                int i6 = 0;
                while (i6 < size) {
                    int i7 = i6 + 1;
                    TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) a2.get(i6);
                    if (yp3.j(tL_transcriptionModel)) {
                        String[] strArr2 = (String[]) tL_transcriptionModel.languages.toArray(new String[0]);
                        int size2 = arrayList2.size();
                        String[] strArr3 = strArr2;
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj = arrayList2.get(i8);
                            i8++;
                            String[] strArr4 = (String[]) obj;
                            if (l0(strArr4, strArr2)) {
                                strArr3 = strArr4;
                            }
                        }
                        k(arrayList, uo3VarArr, strArr3, strArr2, tL_transcriptionModel.document.size);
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
                    z2 |= l0(((uo3) obj2).c, strArr5);
                }
                if (!z2) {
                    k(arrayList, uo3VarArr, strArr5, strArr5, new File(t(), X(strArr5) + ".tzf").length());
                }
                i9 = i10;
            }
            loop6: while (true) {
                int size5 = arrayList.size();
                int i12 = i4;
                while (i12 < size5) {
                    Object obj3 = arrayList.get(i12);
                    i12++;
                    uo3Var = (uo3) obj3;
                    String[] strArr6 = uo3Var.b;
                    int length2 = strArr6.length;
                    int i13 = i4;
                    int i14 = i13;
                    while (i13 < length2) {
                        String str = strArr6[i13];
                        int b0 = b0(uo3Var, str);
                        int size6 = arrayList.size();
                        int i15 = i4;
                        int i16 = i15;
                        while (i16 < size6) {
                            Object obj4 = arrayList.get(i16);
                            i16++;
                            uo3 uo3Var2 = (uo3) obj4;
                            if (uo3Var2 != uo3Var) {
                                i15 = Math.max(i15, b0(uo3Var2, str));
                            }
                        }
                        if (i15 >= b0 && i15 != 0) {
                            if (i15 > b0) {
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
                        uo3 uo3Var3 = (uo3) obj5;
                        if (i14 == 0 && uo3Var3 != uo3Var) {
                            int length3 = uo3Var3.b.length;
                            String[] strArr7 = uo3Var.b;
                            if (length3 > strArr7.length) {
                                int length4 = strArr7.length;
                                boolean z3 = true;
                                for (int i18 = i4; i18 < length4; i18++) {
                                    String str2 = strArr7[i18];
                                    if (b0(uo3Var3, str2) >= b0(uo3Var, str2)) {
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
                arrayList.remove(uo3Var);
                i4 = 0;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size8 = arrayList.size();
            int i19 = 0;
            while (i19 < size8) {
                Object obj6 = arrayList.get(i19);
                i19++;
                Collections.addAll(linkedHashSet, ((uo3) obj6).b);
            }
            a = (uo3[]) arrayList.toArray(new uo3[0]);
            b = (String[]) linkedHashSet.toArray(new String[0]);
        }
    }

    public static void d0(uo3 uo3Var) {
        synchronized (uo3Var) {
            int i2 = uo3Var.j - 1;
            uo3Var.j = i2;
            if (i2 > 0) {
                return;
            }
            ArrayList arrayList = uo3Var.k;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                nativeFree(((Long) obj).longValue());
            }
            uo3Var.k.clear();
        }
    }

    public static void e0(Runnable runnable) {
        h.remove(runnable);
    }

    public static void f0(uo3 uo3Var) {
        long j2 = uo3Var.g;
        if (j2 != 0) {
            if (uo3Var.j > 0) {
                uo3Var.k.add(Long.valueOf(j2));
            } else {
                nativeFree(j2);
            }
            uo3Var.g = 0L;
        }
        uo3Var.h = false;
    }

    public static String g(long j2, byte[] bArr, int i2, int i3) {
        return nativeSessionPush(j2, bArr, i2, i3);
    }

    public static wo3 g0(String str, ArrayList arrayList, ArrayList arrayList2) {
        uo3[] W;
        uo3 V = V(str);
        if (V != null) {
            int i2 = -1;
            for (uo3 uo3Var : W()) {
                if (uo3Var.c(str)) {
                    int b0 = (B(uo3Var) ? 1 : 0) + (b0(uo3Var, str) * 1000);
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        String str2 = (String) obj;
                        if (!str.equals(str2) && uo3Var.c(str2)) {
                            b0 += 10;
                        }
                    }
                    if (b0 > i2) {
                        V = uo3Var;
                        i2 = b0;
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
            if (!str3.equals(str) && V.c(str3)) {
                sb.append(',');
                sb.append(str3);
            }
        }
        return new wo3(V, sb.toString(), arrayList2, (byte) 0);
    }

    public static long h(uo3 uo3Var) {
        long j2;
        synchronized (uo3Var) {
            if (uo3Var.f != 0) {
                uo3Var.j++;
            }
            j2 = uo3Var.f;
        }
        return j2;
    }

    public static wo3 h0(ArrayList arrayList) {
        String[] P;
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
        if (!A()) {
            ArrayList arrayList3 = new ArrayList();
            for (String str : P()) {
                if (E(str)) {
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
                return g0(str2, arrayList3, arrayList2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            String str4 = (String) obj3;
            if (V(str4) != null) {
                return g0(str4, arrayList2, arrayList2);
            }
        }
        uo3[] W = W();
        uo3 uo3Var = null;
        if (W.length == 0) {
            yp3.k();
            return null;
        }
        int length = W.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            uo3 uo3Var2 = W[i5];
            if (B(uo3Var2) && I(uo3Var2)) {
                uo3Var = uo3Var2;
                break;
            }
            i5++;
        }
        for (uo3 uo3Var3 : W) {
            if (uo3Var == null && B(uo3Var3)) {
                uo3Var = uo3Var3;
            }
        }
        if (uo3Var == null) {
            uo3Var = W[0];
        }
        return new wo3(uo3Var, TextUtils.join(",", uo3Var.b), arrayList2, (byte) 0);
    }

    public static long i(uo3 uo3Var) {
        boolean z;
        if (K() && new File(t(), "tinypar.tpar").exists()) {
            synchronized (uo3Var.i) {
                synchronized (uo3Var) {
                    if (uo3Var.g == 0 && !uo3Var.h && uo3Var.f != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (z) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long nativeLoad = nativeLoad(new File(t(), uo3Var.b()).getAbsolutePath(), new File(t(), "silero_vad.onnx").getAbsolutePath(), new File(t(), "tinypar.tpar").getAbsolutePath());
                    synchronized (uo3Var) {
                        if (nativeLoad == 0) {
                            uo3Var.h = true;
                            lf4.d("Dictation: tinyasr: " + uo3Var.a + " with tinypar rejected: no paragraphs");
                        } else if (uo3Var.g == 0 && uo3Var.f != 0 && K()) {
                            uo3Var.g = nativeLoad;
                            lf4.b("Dictation: tinyasr: " + uo3Var.a + " with tinypar loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
                        } else {
                            nativeFree(nativeLoad);
                        }
                    }
                }
                synchronized (uo3Var) {
                    long j2 = uo3Var.g;
                    if (j2 != 0) {
                        uo3Var.j++;
                        return j2;
                    }
                    return h(uo3Var);
                }
            }
        }
        return h(uo3Var);
    }

    public static wo3 i0(String[] strArr, float[] fArr, wo3 wo3Var, boolean z) {
        if (strArr != null && fArr != null && strArr.length == fArr.length) {
            uo3[] W = W();
            if (W.length != 0) {
                uo3[] uo3VarArr = new uo3[fArr.length];
                float[] fArr2 = new float[W.length];
                for (int i2 = 0; i2 < fArr.length; i2++) {
                    if (fArr[i2] >= 0.1f) {
                        uo3 U = U(strArr[i2], wo3Var, z, false);
                        uo3VarArr[i2] = U;
                        if (U != null) {
                            for (int i3 = 0; i3 < W.length; i3++) {
                                if (W[i3] == uo3VarArr[i2]) {
                                    fArr2[i3] = fArr2[i3] + fArr[i2];
                                }
                            }
                        }
                    }
                }
                int i4 = 0;
                for (int i5 = 1; i5 < W.length; i5++) {
                    if (fArr2[i5] > fArr2[i4]) {
                        i4 = i5;
                    }
                }
                if (fArr2[i4] != 0.0f) {
                    uo3 uo3Var = W[i4];
                    StringBuilder sb = new StringBuilder();
                    int length = fArr.length;
                    Integer[] numArr = new Integer[length];
                    for (int i6 = 0; i6 < length; i6++) {
                        numArr[i6] = Integer.valueOf(i6);
                    }
                    Arrays.sort(numArr, new lo3(fArr, (byte) 0));
                    for (int i7 = 0; i7 < length; i7++) {
                        int intValue = numArr[i7].intValue();
                        if (fArr[intValue] >= 0.1f && uo3VarArr[intValue] == uo3Var) {
                            if (sb.length() > 0) {
                                sb.append(',');
                            }
                            sb.append(strArr[intValue]);
                        }
                    }
                    String t = wo3Var.t();
                    if (uo3Var.c(t)) {
                        if (!("," + ((Object) sb) + ",").contains("," + t + ",")) {
                            sb.append(',');
                            sb.append(t);
                        }
                    }
                    return new wo3(uo3Var, sb.toString(), (ArrayList) wo3Var.d, (byte) 0);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static void j(Runnable runnable) {
        h.add(runnable);
    }

    public static wo3 j0(String str, wo3 wo3Var) {
        uo3 U = U(str, wo3Var, false, false);
        if (U == null) {
            return null;
        }
        return new wo3(U, str, (ArrayList) wo3Var.d, (byte) 0);
    }

    public static void k(ArrayList arrayList, uo3[] uo3VarArr, String[] strArr, String[] strArr2, long j2) {
        String X = X(strArr);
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
            if (((uo3) obj).a.equals(X)) {
                return;
            }
        }
        for (uo3 uo3Var : uo3VarArr) {
            if (uo3Var.a.equals(X)) {
                if (j2 > 0) {
                    uo3Var.e = j2;
                }
                uo3Var.c = strArr2;
                arrayList.add(uo3Var);
                return;
            }
        }
        arrayList.add(new uo3(X, strArr3, strArr2, j2));
    }

    public static wo3 k0(String str, wo3 wo3Var, boolean z) {
        uo3 U = U(str, wo3Var, z, true);
        if (U == null) {
            return null;
        }
        return new wo3(U, str, (ArrayList) wo3Var.d, (byte) 0);
    }

    public static boolean l(String str, uo3 uo3Var, ArrayList arrayList) {
        if (arrayList != null && !"en".equals(str) && !arrayList.contains(str)) {
            if (A() || !E(str)) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    String str2 = (String) obj;
                    if (!"en".equals(str2) && uo3Var.c(str2)) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static boolean l0(String[] strArr, String[] strArr2) {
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

    public static boolean m() {
        for (uo3 uo3Var : W()) {
            if (B(uo3Var)) {
                return true;
            }
        }
        return false;
    }

    public static void m0(String str) {
        li7.e1().edit().putBoolean("asr_auto", false).putString("asr_langs", str).apply();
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

    public static void n0(boolean z) {
        li7.e1().edit().putBoolean("asr_auto", z).apply();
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
        int indexOf = str.indexOf(45);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        return str.toLowerCase(Locale.ROOT);
    }

    public static void o0(java.lang.String r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Dictation.DictationAsr.o0(java.lang.String, boolean):void");
    }

    public static void p() {
        am.f3(new po3((byte) 0));
    }

    public static void p0(String str, String str2) {
        SharedPreferences.Editor edit = li7.e1().edit();
        edit.putString("asr_variant_" + str, str2).apply();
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
        return ah4.y(str, " ", str2);
    }

    public static String q0() {
        String[] P;
        if (A()) {
            return null;
        }
        String str = null;
        for (String str2 : P()) {
            if (E(str2)) {
                if (str != null) {
                    return null;
                }
                str = str2;
            }
        }
        return str;
    }

    public static void r() {
        uo3[] W;
        for (uo3 uo3Var : W()) {
            synchronized (uo3Var) {
                if (uo3Var.f != 0) {
                    if (uo3Var.j > 0) {
                        uo3Var.k.add(Long.valueOf(uo3Var.f));
                    } else {
                        nativeFree(uo3Var.f);
                    }
                    uo3Var.f = 0L;
                }
                f0(uo3Var);
                uo3Var.l = false;
            }
            synchronized (uo3Var.p) {
                uo3Var.p.clear();
            }
        }
        File[] listFiles = t().listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                file.delete();
            }
        }
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        File file2 = new File(context.getApplicationContext().getFilesDir(), "tinylid.bin");
        file2.delete();
        yp3.g(file2);
        li7.e1().edit().remove("tinylid_etag").remove("tinylid_checked").remove("tinylid_lang").apply();
        DictationLid.e = false;
        DictationLid.a.execute(new po3((byte) 2));
        SharedPreferences.Editor edit = li7.e1().edit();
        for (String str : li7.e1().getAll().keySet()) {
            if (str.startsWith("tinyasr_etag_") || str.startsWith("tinyasr_checked_") || str.startsWith("tinyasr_manual_") || str.startsWith("tinyasr_user_lang_")) {
                edit.remove(str);
            }
        }
        edit.apply();
        SharedPreferences.Editor edit2 = li7.e1().edit();
        for (String str2 : li7.e1().getAll().keySet()) {
            if (str2.startsWith("speech_doc_")) {
                edit2.remove(str2);
            }
        }
        edit2.apply();
        c0();
        lf4.b("Dictation: tinyasr: models, VAD, tinypar and tinylid deleted");
        p();
    }

    public static void r0(float[] fArr, wo3 wo3Var, to3 to3Var, boolean[] zArr, boolean z) {
        long h2;
        int i2;
        long nativeFileNew;
        String nativeFileNext;
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
        uo3 uo3Var = (uo3) wo3Var.b;
        if (z) {
            h2 = i(uo3Var);
        } else {
            h2 = h(uo3Var);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i3 = (h2 > 0L ? 1 : (h2 == 0L ? 0 : -1));
        if (i3 == 0) {
            nativeFileNew = 0;
        } else {
            String a2 = uo3Var.a((String) wo3Var.c);
            if (D()) {
                i2 = 4;
            } else {
                i2 = 2;
            }
            nativeFileNew = nativeFileNew(h2, fArr, a2, i2);
        }
        if (nativeFileNew == 0) {
            if (i3 != 0) {
                d0(uo3Var);
            }
            lf4.b("Dictation: tinyasr: can't transcribe");
            am.f3(new fg3(zArr, to3Var, (byte) 15));
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        while (!zArr[0] && (nativeFileNext = nativeFileNext(nativeFileNew)) != null) {
            try {
                try {
                    n(sb, new JSONArray(nativeFileNext), arrayList, 0);
                } catch (Exception e2) {
                    lf4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e2.getClass().getSimpleName());
                }
                a0(to3Var, zArr, sb.toString(), arrayList, false);
            } catch (Throwable th) {
                nativeFileFree(nativeFileNew);
                d0(uo3Var);
                throw th;
            }
        }
        lf4.b("Dictation: tinyasr: file " + wo3Var + " in " + nativeFileLang(nativeFileNew) + ", " + sb.length() + " chars in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        nativeFileFree(nativeFileNew);
        d0(uo3Var);
        a0(to3Var, zArr, sb.toString(), arrayList, true);
    }

    public static defpackage.wo3 s(float[] r13, defpackage.wo3 r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Dictation.DictationAsr.s(float[], wo3):wo3");
    }

    public static uo3 s0(String str) {
        uo3[] W;
        for (uo3 uo3Var : W()) {
            if (uo3Var.c(str) && B(uo3Var)) {
                ArrayList a2 = yp3.a();
                if (yp3.i(yp3.f(a2, uo3Var.c), new File(t(), uo3Var.b())) || yp3.i(yp3.f(a2, "silero-vad"), new File(t(), "silero_vad.onnx")) || (K() && yp3.i(yp3.f(a2, "tinypar"), new File(t(), "tinypar.tpar")))) {
                    return uo3Var;
                }
            }
        }
        return null;
    }

    public static File t() {
        return new File(a.b.getFilesDir(), "tinyasr");
    }

    public static float t0(String str) {
        uo3[] W;
        float f2 = 0.0f;
        if (str == null) {
            return 0.0f;
        }
        for (uo3 uo3Var : W()) {
            if (uo3Var.c(str) && C(uo3Var)) {
                synchronized (uo3Var.p) {
                    if (uo3Var.p.contains(str)) {
                        f2 = Math.max(f2, uo3Var.n);
                    }
                }
            }
        }
        return f2;
    }

    public static void u(uo3 uo3Var, String str) {
        if (uo3Var != null) {
            if (B(uo3Var)) {
                if (str != null) {
                    R(str);
                    p();
                    return;
                }
                return;
            }
            SharedPreferences.Editor edit = li7.e1().edit();
            edit.putBoolean("tinyasr_manual_" + uo3Var.a, true).apply();
            if (str != null) {
                synchronized (uo3Var.p) {
                    uo3Var.p.add(str);
                }
                if (uo3Var.m) {
                    p();
                    return;
                }
            }
            v(uo3Var, false);
            Context context = a.b;
            if (context == null) {
                ExecutorService executorService = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
        }
    }

    public static String u0(ArrayList arrayList) {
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

    public static void v(uo3 uo3Var, boolean z) {
        long j2;
        long j3;
        if (uo3Var.m) {
            return;
        }
        uo3Var.m = true;
        uo3Var.n = 0.0f;
        if (!new File(t(), "silero_vad.onnx").exists()) {
            TLRPC.TL_transcriptionModel f2 = yp3.f(yp3.a(), "silero-vad");
            if (f2 != null) {
                j2 = f2.document.size;
            } else {
                j2 = 0;
            }
            if (j2 > 0) {
                TLRPC.TL_transcriptionModel f3 = yp3.f(yp3.a(), "silero-vad");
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
        if (!new File(t(), uo3Var.b()).exists()) {
            i.putIfAbsent(uo3Var.b(), new long[]{0, uo3Var.e});
            p();
        }
        p();
        x(z);
        f.execute(new mo3(z, uo3Var, (byte) 1));
    }

    public static String v0(uo3 uo3Var, String str) {
        String[] d2 = uo3Var.d(str);
        if (d2.length == 0) {
            return str;
        }
        SharedPreferences e1 = li7.e1();
        String string = e1.getString("asr_variant_" + str, null);
        int length = d2.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = d2[i2];
            if (str2.equalsIgnoreCase(string)) {
                return str2;
            }
        }
        return d2[0];
    }

    public static int w(String str, TLRPC.TL_transcriptionModel tL_transcriptionModel, uo3 uo3Var, boolean z) {
        File file = new File(t(), str);
        if (tL_transcriptionModel == null && !file.exists()) {
            lf4.b("Dictation: tinyasr: " + str + " isn't on the server");
        }
        try {
            return yp3.c(tL_transcriptionModel, file, z, new jw2(str, uo3Var, new long[]{0}, (byte) 7));
        } finally {
            S(str);
        }
    }

    public static int w0() {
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

    public static void x(boolean z) {
        if (!K()) {
            return;
        }
        g.execute(new ro3((byte) 0, z));
    }

    public static void x0(uo3 uo3Var, boolean z, vo3 vo3Var) {
        if (uo3Var.f != 0) {
            vo3Var.a(true);
        } else if (!B(uo3Var) && !z && !yp3.b()) {
            vo3Var.a(false);
        } else {
            uo3Var.o.add(vo3Var);
            if (B(uo3Var)) {
                if (uo3Var.l) {
                    return;
                }
                uo3Var.l = true;
                e.execute(new qo3(uo3Var, (byte) 0));
                return;
            }
            v(uo3Var, false);
        }
    }

    public static boolean y(JSONArray jSONArray, JSONArray jSONArray2) {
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

    public static boolean z(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Dictation.DictationAsr.z(int):boolean");
    }
}
