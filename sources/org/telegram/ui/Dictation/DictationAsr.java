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
    public static volatile lo3[] a = new lo3[0];
    public static volatile String[] b = new String[0];
    public static final String[][] d = {new String[]{"uz-Latn", "uz-Latin-Russian", "uz-Cyrl"}};
    public static final ExecutorService e = Executors.newSingleThreadExecutor();
    public static final ExecutorService f = Executors.newSingleThreadExecutor();
    public static final ExecutorService g = Executors.newSingleThreadExecutor();
    public static final ArrayList h = new ArrayList();
    public static final ConcurrentHashMap i = new ConcurrentHashMap();

    public static boolean A(lo3 lo3Var) {
        if (lo3Var != null && lo3Var.j) {
            return true;
        }
        return false;
    }

    public static boolean B() {
        if (lka.o() == 2) {
            return true;
        }
        return false;
    }

    public static boolean C(String str) {
        String string = yg7.e1().getString("asr_langs", null);
        if (string == null) {
            if (str != null) {
                lo3[] S = S();
                int length = S.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    lo3 lo3Var = S[i2];
                    if (lo3Var.c(str) && z(lo3Var)) {
                        if (yg7.e1().getBoolean("tinyasr_user_lang_".concat(str), false)) {
                            return true;
                        }
                    } else {
                        i2++;
                    }
                }
            }
            return false;
        }
        return ig4.y(",", string, ",").contains("," + str + ",");
    }

    public static boolean D(lo3 lo3Var) {
        if (lo3Var != null && lo3Var.f != 0) {
            return true;
        }
        return false;
    }

    public static boolean E(int i2) {
        if (!xgc.h(i2).p()) {
            return true;
        }
        return yg7.e1().getBoolean("asr_local_premium", false);
    }

    public static boolean F(lo3 lo3Var) {
        if (lo3Var != null) {
            SharedPreferences e1 = yg7.e1();
            if (e1.getBoolean("tinyasr_manual_" + lo3Var.a, false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean G(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[4];
            int read = fileInputStream.read(bArr);
            if (read == 4 && bArr[0] == 79 && bArr[1] == 103 && bArr[2] == 103 && bArr[3] == 83) {
                fileInputStream.close();
                return true;
            }
            ue4.b("Dictation: tinyasr: isOgg=false read=" + read + " magic=" + String.format(Locale.US, "%02x%02x%02x%02x", Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255), Integer.valueOf(bArr[2] & 255), Integer.valueOf(bArr[3] & 255)));
            fileInputStream.close();
            return false;
        } catch (IOException e2) {
            ue4.b("Dictation: tinyasr: isOgg io error: " + e2);
            return false;
        }
    }

    public static boolean H() {
        boolean z = d21.a;
        if (!yg7.e1().getBoolean("asr_show_detected", false)) {
            return false;
        }
        return true;
    }

    public static boolean I() {
        if (x(xgc.t0) && qp3.h()) {
            return true;
        }
        return false;
    }

    public static boolean J() {
        if (I()) {
            if (l() || qp3.b()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void K(String str, boolean[] zArr, p8c p8cVar, no3 no3Var) {
        float[] fArr;
        no3 no3Var2;
        try {
            File file = new File(str);
            if (G(str)) {
                int[] iArr = new int[3];
                fArr = nativeDecode(str, iArr);
                if (fArr == null) {
                    ue4.b("Dictation: tinyasr: nativeDecode failed err=" + iArr[0] + " errno=" + iArr[1] + " read=" + iArr[2] + " len=" + file.length());
                }
            } else {
                fArr = kdb.b(new sp4(file.getAbsolutePath(), file, (byte) 29), 0L, 0L, new long[1], null);
                if (fArr == null) {
                    ue4.b("Dictation: tinyasr: decodeAudio returned null (not ogg, exists=" + file.exists() + " canRead=" + file.canRead() + " len=" + file.length() + ")");
                }
            }
        } catch (Throwable th) {
            ue4.e("Dictation: tinyasr: decode failed", th);
            fArr = null;
        }
        if (fArr == null) {
            ue4.b("Dictation: tinyasr: can't decode " + str);
            ol.d3(new bo3(zArr, p8cVar, (byte) 0));
            return;
        }
        if (!zArr[0]) {
            no3Var2 = r(fArr, no3Var);
        } else {
            no3Var2 = no3Var;
        }
        ol.d3(new co3(zArr, no3Var2, p8cVar, fArr));
    }

    public static String[] L() {
        if (!c) {
            Y();
        }
        return b;
    }

    public static void M(lo3 lo3Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(s(), lo3Var.b());
        File file2 = new File(s(), "silero_vad.onnx");
        try {
            long nativeLoad = nativeLoad(file.getAbsolutePath(), file2.getAbsolutePath());
            if (nativeLoad == 0) {
                ue4.d("Dictation: tinyasr: " + lo3Var.a + " rejected (" + file.length() + " + " + file2.length() + " bytes)");
                file.delete();
                qp3.g(file);
                SharedPreferences.Editor edit = yg7.e1().edit();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(lo3Var.a);
                edit.remove(sb.toString()).apply();
                lo3Var.i = false;
                if (lo3Var.f == 0) {
                    ol.d3(new do3(false, lo3Var, (byte) 0));
                }
                o();
                return;
            }
            String[] nativeLangs = nativeLangs(nativeLoad);
            if (nativeLangs != null && nativeLangs.length > 0) {
                lo3Var.d = nativeLangs;
            }
            synchronized (lo3Var) {
                long j2 = lo3Var.f;
                lo3Var.f = nativeLoad;
                if (j2 != 0) {
                    if (lo3Var.g > 0) {
                        lo3Var.h.add(Long.valueOf(j2));
                    } else {
                        nativeFree(j2);
                    }
                }
            }
            ue4.b("Dictation: tinyasr: " + lo3Var.a + " loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            ol.d3(new do3(true, lo3Var, (byte) 0));
        } catch (Throwable th) {
            ue4.e("Dictation: tinyasr: load failed", th);
            lo3Var.i = false;
            ol.d3(new do3(false, lo3Var, (byte) 0));
        }
    }

    public static void N(String str) {
        if (str == null) {
            return;
        }
        yg7.e1().edit().putBoolean("tinyasr_user_lang_".concat(str), true).apply();
    }

    public static void O(String str) {
        if (i.remove(str) != null) {
            o();
        }
    }

    public static boolean P(long[] jArr) {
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

    public static lo3 Q(String str, no3 no3Var, boolean z, boolean z2) {
        ArrayList arrayList;
        boolean z3;
        lo3[] S;
        ArrayList arrayList2;
        if (z) {
            arrayList = null;
        } else {
            arrayList = (ArrayList) no3Var.d;
        }
        lo3 lo3Var = (lo3) no3Var.b;
        if (lo3Var.c(str) && k(str, lo3Var, arrayList)) {
            return lo3Var;
        }
        if (!z && !z2 && ((arrayList == null || !arrayList.contains(str)) && (y() || !C(str)))) {
            z3 = false;
        } else {
            z3 = true;
        }
        for (lo3 lo3Var2 : S()) {
            if (lo3Var2.c(str) && z(lo3Var2) && ((z3 || F(lo3Var2)) && k(str, lo3Var2, arrayList))) {
                return lo3Var2;
            }
        }
        lo3 R = R(str);
        if (R == null || (((arrayList2 = (ArrayList) no3Var.d) == null || !arrayList2.contains(str)) && (!z2 || !k(str, R, arrayList)))) {
            return null;
        }
        return R;
    }

    public static lo3 R(String str) {
        lo3[] S;
        lo3 lo3Var = null;
        for (lo3 lo3Var2 : S()) {
            if (lo3Var2.c(str) && (lo3Var == null || X(lo3Var2, str) > X(lo3Var, str))) {
                lo3Var = lo3Var2;
            }
        }
        return lo3Var;
    }

    public static lo3[] S() {
        if (!c) {
            Y();
        }
        return a;
    }

    public static String T(String[] strArr) {
        for (String str : strArr) {
            if (str.indexOf(45) >= 0) {
                return TextUtils.join("+", strArr);
            }
        }
        return TextUtils.join("-", strArr);
    }

    public static boolean U(lo3 lo3Var) {
        if (lo3Var != null && lo3Var.f == 0 && !z(lo3Var) && !qp3.b()) {
            return true;
        }
        return false;
    }

    public static void V() {
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
    }

    public static void W(ko3 ko3Var, boolean[] zArr, String str, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        ol.d3(new ye7(zArr, ko3Var, str, iArr, z, (byte) 9));
    }

    public static int X(lo3 lo3Var, String str) {
        String[] d2 = lo3Var.d(str);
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

    public static synchronized void Y() {
        lo3 lo3Var;
        int i2;
        boolean z;
        int i3;
        String[] strArr;
        synchronized (DictationAsr.class) {
            c = true;
            lo3[] lo3VarArr = a;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            File[] listFiles = s().listFiles();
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
            ArrayList a2 = qp3.a();
            if (a2 != null) {
                int size = a2.size();
                int i6 = 0;
                while (i6 < size) {
                    int i7 = i6 + 1;
                    TLRPC.TL_transcriptionModel tL_transcriptionModel = (TLRPC.TL_transcriptionModel) a2.get(i6);
                    if (!tL_transcriptionModel.languages.isEmpty() && !tL_transcriptionModel.languages.contains("tinylid") && !tL_transcriptionModel.languages.contains("silero-vad")) {
                        String[] strArr2 = (String[]) tL_transcriptionModel.languages.toArray(new String[0]);
                        int size2 = arrayList2.size();
                        String[] strArr3 = strArr2;
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj = arrayList2.get(i8);
                            i8++;
                            String[] strArr4 = (String[]) obj;
                            if (g0(strArr4, strArr2)) {
                                strArr3 = strArr4;
                            }
                        }
                        j(arrayList, lo3VarArr, strArr3, strArr2, tL_transcriptionModel.document.size);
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
                    z2 |= g0(((lo3) obj2).c, strArr5);
                }
                if (!z2) {
                    j(arrayList, lo3VarArr, strArr5, strArr5, new File(s(), T(strArr5) + ".tzf").length());
                }
                i9 = i10;
            }
            loop6: while (true) {
                int size5 = arrayList.size();
                int i12 = i4;
                while (i12 < size5) {
                    Object obj3 = arrayList.get(i12);
                    i12++;
                    lo3Var = (lo3) obj3;
                    String[] strArr6 = lo3Var.b;
                    int length2 = strArr6.length;
                    int i13 = i4;
                    int i14 = i13;
                    while (i13 < length2) {
                        String str = strArr6[i13];
                        int X = X(lo3Var, str);
                        int size6 = arrayList.size();
                        int i15 = i4;
                        int i16 = i15;
                        while (i16 < size6) {
                            Object obj4 = arrayList.get(i16);
                            i16++;
                            lo3 lo3Var2 = (lo3) obj4;
                            if (lo3Var2 != lo3Var) {
                                i15 = Math.max(i15, X(lo3Var2, str));
                            }
                        }
                        if (i15 >= X && i15 != 0) {
                            if (i15 > X) {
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
                        lo3 lo3Var3 = (lo3) obj5;
                        if (i14 == 0 && lo3Var3 != lo3Var) {
                            int length3 = lo3Var3.b.length;
                            String[] strArr7 = lo3Var.b;
                            if (length3 > strArr7.length) {
                                int length4 = strArr7.length;
                                boolean z3 = true;
                                for (int i18 = i4; i18 < length4; i18++) {
                                    String str2 = strArr7[i18];
                                    if (X(lo3Var3, str2) >= X(lo3Var, str2)) {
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
                arrayList.remove(lo3Var);
                i4 = 0;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size8 = arrayList.size();
            int i19 = 0;
            while (i19 < size8) {
                Object obj6 = arrayList.get(i19);
                i19++;
                Collections.addAll(linkedHashSet, ((lo3) obj6).b);
            }
            a = (lo3[]) arrayList.toArray(new lo3[0]);
            b = (String[]) linkedHashSet.toArray(new String[0]);
        }
    }

    public static void Z(lo3 lo3Var) {
        synchronized (lo3Var) {
            int i2 = lo3Var.g - 1;
            lo3Var.g = i2;
            if (i2 > 0) {
                return;
            }
            ArrayList arrayList = lo3Var.h;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                nativeFree(((Long) obj).longValue());
            }
            lo3Var.h.clear();
        }
    }

    public static void a0(Runnable runnable) {
        h.remove(runnable);
    }

    public static no3 b0(String str, ArrayList arrayList, ArrayList arrayList2) {
        lo3[] S;
        lo3 R = R(str);
        if (R != null) {
            int i2 = -1;
            for (lo3 lo3Var : S()) {
                if (lo3Var.c(str)) {
                    int X = (z(lo3Var) ? 1 : 0) + (X(lo3Var, str) * 1000);
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        String str2 = (String) obj;
                        if (!str.equals(str2) && lo3Var.c(str2)) {
                            X += 10;
                        }
                    }
                    if (X > i2) {
                        R = lo3Var;
                        i2 = X;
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
            if (!str3.equals(str) && R.c(str3)) {
                sb.append(',');
                sb.append(str3);
            }
        }
        return new no3(R, sb.toString(), arrayList2, (byte) 0);
    }

    public static no3 c0(ArrayList arrayList) {
        String[] L;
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
        if (!y()) {
            ArrayList arrayList3 = new ArrayList();
            for (String str : L()) {
                if (C(str)) {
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
                return b0(str2, arrayList3, arrayList2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            String str4 = (String) obj3;
            if (R(str4) != null) {
                return b0(str4, arrayList2, arrayList2);
            }
        }
        lo3[] S = S();
        lo3 lo3Var = null;
        if (S.length == 0) {
            qp3.j();
            return null;
        }
        int length = S.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            lo3 lo3Var2 = S[i5];
            if (z(lo3Var2) && F(lo3Var2)) {
                lo3Var = lo3Var2;
                break;
            }
            i5++;
        }
        for (lo3 lo3Var3 : S) {
            if (lo3Var == null && z(lo3Var3)) {
                lo3Var = lo3Var3;
            }
        }
        if (lo3Var == null) {
            lo3Var = S[0];
        }
        return new no3(lo3Var, TextUtils.join(",", lo3Var.b), arrayList2, (byte) 0);
    }

    public static no3 d0(String[] strArr, float[] fArr, no3 no3Var, boolean z) {
        if (strArr != null && fArr != null && strArr.length == fArr.length) {
            lo3[] S = S();
            if (S.length != 0) {
                lo3[] lo3VarArr = new lo3[fArr.length];
                float[] fArr2 = new float[S.length];
                for (int i2 = 0; i2 < fArr.length; i2++) {
                    if (fArr[i2] >= 0.1f) {
                        lo3 Q = Q(strArr[i2], no3Var, z, false);
                        lo3VarArr[i2] = Q;
                        if (Q != null) {
                            for (int i3 = 0; i3 < S.length; i3++) {
                                if (S[i3] == lo3VarArr[i2]) {
                                    fArr2[i3] = fArr2[i3] + fArr[i2];
                                }
                            }
                        }
                    }
                }
                int i4 = 0;
                for (int i5 = 1; i5 < S.length; i5++) {
                    if (fArr2[i5] > fArr2[i4]) {
                        i4 = i5;
                    }
                }
                if (fArr2[i4] != 0.0f) {
                    lo3 lo3Var = S[i4];
                    StringBuilder sb = new StringBuilder();
                    int length = fArr.length;
                    Integer[] numArr = new Integer[length];
                    for (int i6 = 0; i6 < length; i6++) {
                        numArr[i6] = Integer.valueOf(i6);
                    }
                    Arrays.sort(numArr, new jo3(fArr, (byte) 0));
                    for (int i7 = 0; i7 < length; i7++) {
                        int intValue = numArr[i7].intValue();
                        if (fArr[intValue] >= 0.1f && lo3VarArr[intValue] == lo3Var) {
                            if (sb.length() > 0) {
                                sb.append(',');
                            }
                            sb.append(strArr[intValue]);
                        }
                    }
                    String t = no3Var.t();
                    if (lo3Var.c(t)) {
                        if (!("," + ((Object) sb) + ",").contains("," + t + ",")) {
                            sb.append(',');
                            sb.append(t);
                        }
                    }
                    return new no3(lo3Var, sb.toString(), (ArrayList) no3Var.d, (byte) 0);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static no3 e0(String str, no3 no3Var) {
        lo3 Q = Q(str, no3Var, false, false);
        if (Q == null) {
            return null;
        }
        return new no3(Q, str, (ArrayList) no3Var.d, (byte) 0);
    }

    public static no3 f0(String str, no3 no3Var, boolean z) {
        lo3 Q = Q(str, no3Var, z, true);
        if (Q == null) {
            return null;
        }
        return new no3(Q, str, (ArrayList) no3Var.d, (byte) 0);
    }

    public static boolean g0(String[] strArr, String[] strArr2) {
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

    public static long h(lo3 lo3Var) {
        long j2;
        synchronized (lo3Var) {
            if (lo3Var.f != 0) {
                lo3Var.g++;
            }
            j2 = lo3Var.f;
        }
        return j2;
    }

    public static void h0(String str) {
        yg7.e1().edit().putBoolean("asr_auto", false).putString("asr_langs", str).apply();
    }

    public static void i(Runnable runnable) {
        h.add(runnable);
    }

    public static void i0(boolean z) {
        yg7.e1().edit().putBoolean("asr_auto", z).apply();
    }

    public static void j(ArrayList arrayList, lo3[] lo3VarArr, String[] strArr, String[] strArr2, long j2) {
        String T = T(strArr);
        List<String> asList = Arrays.asList(strArr2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : asList) {
            linkedHashSet.add(n(str));
        }
        String[] strArr3 = (String[]) linkedHashSet.toArray(new String[0]);
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((lo3) obj).a.equals(T)) {
                return;
            }
        }
        for (lo3 lo3Var : lo3VarArr) {
            if (lo3Var.a.equals(T)) {
                if (j2 > 0) {
                    lo3Var.e = j2;
                }
                lo3Var.c = strArr2;
                arrayList.add(lo3Var);
                return;
            }
        }
        arrayList.add(new lo3(T, strArr3, strArr2, j2));
    }

    public static void j0(java.lang.String r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Dictation.DictationAsr.j0(java.lang.String, boolean):void");
    }

    public static boolean k(String str, lo3 lo3Var, ArrayList arrayList) {
        if (arrayList != null && !"en".equals(str) && !arrayList.contains(str)) {
            if (y() || !C(str)) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    String str2 = (String) obj;
                    if (!"en".equals(str2) && lo3Var.c(str2)) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static void k0(String str, String str2) {
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putString("asr_variant_" + str, str2).apply();
    }

    public static boolean l() {
        for (lo3 lo3Var : S()) {
            if (z(lo3Var)) {
                return true;
            }
        }
        return false;
    }

    public static String l0() {
        String[] L;
        if (y()) {
            return null;
        }
        String str = null;
        for (String str2 : L()) {
            if (C(str2)) {
                if (str != null) {
                    return null;
                }
                str = str2;
            }
        }
        return str;
    }

    public static void m(StringBuilder sb, JSONArray jSONArray, ArrayList arrayList, int i2) {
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
                }
            }
        }
    }

    public static void m0(float[] fArr, no3 no3Var, ko3 ko3Var, boolean[] zArr) {
        int i2;
        long nativeFileNew;
        String nativeFileNext;
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
        lo3 lo3Var = (lo3) no3Var.b;
        long h2 = h(lo3Var);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i3 = (h2 > 0L ? 1 : (h2 == 0L ? 0 : -1));
        if (i3 == 0) {
            nativeFileNew = 0;
        } else {
            String a2 = lo3Var.a((String) no3Var.c);
            if (B()) {
                i2 = 4;
            } else {
                i2 = 2;
            }
            nativeFileNew = nativeFileNew(h2, fArr, a2, i2);
        }
        if (nativeFileNew == 0) {
            if (i3 != 0) {
                Z(lo3Var);
            }
            ue4.b("Dictation: tinyasr: can't transcribe");
            ol.d3(new ui3(zArr, ko3Var, (byte) 14));
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        while (!zArr[0] && (nativeFileNext = nativeFileNext(nativeFileNew)) != null) {
            try {
                try {
                    m(sb, new JSONArray(nativeFileNext), arrayList, 0);
                } catch (Exception e2) {
                    ue4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e2.getClass().getSimpleName());
                }
                W(ko3Var, zArr, sb.toString(), arrayList, false);
            } catch (Throwable th) {
                nativeFileFree(nativeFileNew);
                Z(lo3Var);
                throw th;
            }
        }
        ue4.b("Dictation: tinyasr: file " + no3Var + " in " + nativeFileLang(nativeFileNew) + ", " + sb.length() + " chars in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        nativeFileFree(nativeFileNew);
        Z(lo3Var);
        W(ko3Var, zArr, sb.toString(), arrayList, true);
    }

    public static String n(String str) {
        int indexOf = str.indexOf(45);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        return str.toLowerCase(Locale.ROOT);
    }

    public static lo3 n0(String str) {
        lo3[] S;
        for (lo3 lo3Var : S()) {
            if (lo3Var.c(str) && z(lo3Var)) {
                ArrayList a2 = qp3.a();
                if (qp3.i(qp3.f(a2, lo3Var.c), new File(s(), lo3Var.b())) || qp3.i(qp3.f(a2, "silero-vad"), new File(s(), "silero_vad.onnx"))) {
                    return lo3Var;
                }
            }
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

    private static native long nativeLoad(String str, String str2);

    private static native void nativePinFast();

    public static native String nativeSessionFinish(long j2);

    public static native void nativeSessionFree(long j2);

    public static native long nativeSessionNew(long j2, String str, String str2, int i2, boolean z);

    public static native String nativeSessionPush(long j2, byte[] bArr, int i2, int i3);

    private static native int nativeVersion();

    public static void o() {
        ol.d3(new go3((byte) 0));
    }

    public static float o0(String str) {
        lo3[] S;
        float f2 = 0.0f;
        if (str == null) {
            return 0.0f;
        }
        for (lo3 lo3Var : S()) {
            if (lo3Var.c(str) && A(lo3Var)) {
                synchronized (lo3Var.m) {
                    if (lo3Var.m.contains(str)) {
                        f2 = Math.max(f2, lo3Var.k);
                    }
                }
            }
        }
        return f2;
    }

    public static String p(String str, String str2, boolean z) {
        if (str.isEmpty()) {
            return str2;
        }
        if (str2.isEmpty()) {
            return str;
        }
        if (z) {
            return str.concat(str2);
        }
        return ig4.y(str, " ", str2);
    }

    public static String p0(ArrayList arrayList) {
        if (arrayList.size() >= 2) {
            int i2 = 0;
            String n = n((String) arrayList.get(0));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                String str = (String) obj;
                if (str.equalsIgnoreCase(n)) {
                    return str;
                }
            }
            if (Build.VERSION.SDK_INT >= 24) {
                String script = ULocale.addLikelySubtags(a3.a(n)).getScript();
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

    public static void q() {
        lo3[] S;
        for (lo3 lo3Var : S()) {
            synchronized (lo3Var) {
                if (lo3Var.f != 0) {
                    if (lo3Var.g > 0) {
                        lo3Var.h.add(Long.valueOf(lo3Var.f));
                    } else {
                        nativeFree(lo3Var.f);
                    }
                    lo3Var.f = 0L;
                }
                lo3Var.i = false;
            }
            synchronized (lo3Var.m) {
                lo3Var.m.clear();
            }
        }
        File[] listFiles = s().listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                file.delete();
            }
        }
        Context context = a.b;
        ExecutorService executorService = DictationLid.a;
        File file2 = new File(context.getApplicationContext().getFilesDir(), "tinylid.bin");
        file2.delete();
        qp3.g(file2);
        yg7.e1().edit().remove("tinylid_etag").remove("tinylid_checked").remove("tinylid_lang").apply();
        DictationLid.e = false;
        DictationLid.a.execute(new go3((byte) 2));
        SharedPreferences.Editor edit = yg7.e1().edit();
        for (String str : yg7.e1().getAll().keySet()) {
            if (str.startsWith("tinyasr_etag_") || str.startsWith("tinyasr_checked_") || str.startsWith("tinyasr_manual_") || str.startsWith("tinyasr_user_lang_")) {
                edit.remove(str);
            }
        }
        edit.apply();
        SharedPreferences.Editor edit2 = yg7.e1().edit();
        for (String str2 : yg7.e1().getAll().keySet()) {
            if (str2.startsWith("speech_doc_")) {
                edit2.remove(str2);
            }
        }
        edit2.apply();
        Y();
        ue4.b("Dictation: tinyasr: models, VAD and tinylid deleted");
        o();
    }

    public static String q0(lo3 lo3Var, String str) {
        String[] d2 = lo3Var.d(str);
        if (d2.length == 0) {
            return str;
        }
        SharedPreferences e1 = yg7.e1();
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

    public static defpackage.no3 r(float[] r13, defpackage.no3 r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Dictation.DictationAsr.r(float[], no3):no3");
    }

    public static int r0() {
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

    public static File s() {
        return new File(a.b.getFilesDir(), "tinyasr");
    }

    public static void s0(lo3 lo3Var, boolean z, mo3 mo3Var) {
        if (lo3Var.f != 0) {
            mo3Var.a(true);
        } else if (!z(lo3Var) && !z && !qp3.b()) {
            mo3Var.a(false);
        } else {
            lo3Var.l.add(mo3Var);
            if (z(lo3Var)) {
                if (lo3Var.i) {
                    return;
                }
                lo3Var.i = true;
                e.execute(new ho3(lo3Var, (byte) 0));
                return;
            }
            u(lo3Var, false);
        }
    }

    public static void t(lo3 lo3Var, String str) {
        if (lo3Var != null) {
            if (z(lo3Var)) {
                if (str != null) {
                    N(str);
                    o();
                    return;
                }
                return;
            }
            SharedPreferences.Editor edit = yg7.e1().edit();
            edit.putBoolean("tinyasr_manual_" + lo3Var.a, true).apply();
            if (str != null) {
                synchronized (lo3Var.m) {
                    lo3Var.m.add(str);
                }
                if (lo3Var.j) {
                    o();
                    return;
                }
            }
            u(lo3Var, false);
            Context context = a.b;
            if (context == null) {
                ExecutorService executorService = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
        }
    }

    public static void u(lo3 lo3Var, boolean z) {
        long j2;
        long j3;
        if (lo3Var.j) {
            return;
        }
        lo3Var.j = true;
        lo3Var.k = 0.0f;
        if (!new File(s(), "silero_vad.onnx").exists()) {
            TLRPC.TL_transcriptionModel f2 = qp3.f(qp3.a(), "silero-vad");
            if (f2 != null) {
                j2 = f2.document.size;
            } else {
                j2 = 0;
            }
            if (j2 > 0) {
                TLRPC.TL_transcriptionModel f3 = qp3.f(qp3.a(), "silero-vad");
                if (f3 != null) {
                    j3 = f3.document.size;
                } else {
                    j3 = 0;
                }
            } else {
                j3 = 2300000;
            }
            i.putIfAbsent("silero_vad.onnx", new long[]{0, j3});
            o();
        }
        if (!new File(s(), lo3Var.b()).exists()) {
            i.putIfAbsent(lo3Var.b(), new long[]{0, lo3Var.e});
            o();
        }
        o();
        f.execute(new do3(z, lo3Var, (byte) 1));
    }

    public static int v(String str, TLRPC.TL_transcriptionModel tL_transcriptionModel, lo3 lo3Var, boolean z) {
        File file = new File(s(), str);
        if (tL_transcriptionModel == null && !file.exists()) {
            ue4.b("Dictation: tinyasr: " + str + " isn't on the server");
        }
        try {
            return qp3.c(tL_transcriptionModel, file, z, new bw2(str, lo3Var, new long[]{0}, (byte) 7));
        } finally {
            O(str);
        }
    }

    public static boolean w(JSONArray jSONArray, JSONArray jSONArray2) {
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

    public static boolean x(int r5) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Dictation.DictationAsr.x(int):boolean");
    }

    public static boolean y() {
        return yg7.e1().getBoolean("asr_auto", true);
    }

    public static boolean z(lo3 lo3Var) {
        if (lo3Var != null && new File(s(), lo3Var.b()).exists() && new File(s(), "silero_vad.onnx").exists()) {
            return true;
        }
        return false;
    }
}
