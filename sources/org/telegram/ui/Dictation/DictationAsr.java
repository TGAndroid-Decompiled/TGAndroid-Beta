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
    public static volatile mo3[] a = new mo3[0];
    public static volatile String[] b = new String[0];
    public static final String[][] d = {new String[]{"uz-Latn", "uz-Latin-Russian", "uz-Cyrl"}};
    public static final ExecutorService e = Executors.newSingleThreadExecutor();
    public static final ExecutorService f = Executors.newSingleThreadExecutor();
    public static final ExecutorService g = Executors.newSingleThreadExecutor();
    public static final ArrayList h = new ArrayList();
    public static final ConcurrentHashMap i = new ConcurrentHashMap();

    public static boolean A(mo3 mo3Var) {
        if (mo3Var != null && mo3Var.j) {
            return true;
        }
        return false;
    }

    public static boolean B() {
        if (mka.o() == 2) {
            return true;
        }
        return false;
    }

    public static boolean C(String str) {
        String string = ah7.e1().getString("asr_langs", null);
        if (string == null) {
            if (str != null) {
                mo3[] T = T();
                int length = T.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    mo3 mo3Var = T[i2];
                    if (mo3Var.c(str) && z(mo3Var)) {
                        if (ah7.e1().getBoolean("tinyasr_user_lang_".concat(str), false)) {
                            return true;
                        }
                    } else {
                        i2++;
                    }
                }
            }
            return false;
        }
        return en4.x(",", string, ",").contains("," + str + ",");
    }

    public static boolean D(mo3 mo3Var) {
        if (mo3Var != null && mo3Var.f != 0) {
            return true;
        }
        return false;
    }

    public static boolean E(int i2) {
        if (!ygc.h(i2).p()) {
            return true;
        }
        return ah7.e1().getBoolean("asr_local_premium", false);
    }

    public static boolean F(int i2) {
        if (x(i2) && rp3.h()) {
            return true;
        }
        return false;
    }

    public static boolean G(mo3 mo3Var) {
        if (mo3Var != null) {
            SharedPreferences e1 = ah7.e1();
            if (e1.getBoolean("tinyasr_manual_" + mo3Var.a, false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean H(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[4];
            int read = fileInputStream.read(bArr);
            if (read == 4 && bArr[0] == 79 && bArr[1] == 103 && bArr[2] == 103 && bArr[3] == 83) {
                fileInputStream.close();
                return true;
            }
            ve4.b("Dictation: tinyasr: isOgg=false read=" + read + " magic=" + String.format(Locale.US, "%02x%02x%02x%02x", Integer.valueOf(bArr[0] & 255), Integer.valueOf(bArr[1] & 255), Integer.valueOf(bArr[2] & 255), Integer.valueOf(bArr[3] & 255)));
            fileInputStream.close();
            return false;
        } catch (IOException e2) {
            ve4.b("Dictation: tinyasr: isOgg io error: " + e2);
            return false;
        }
    }

    public static boolean I() {
        boolean z = e21.a;
        if (!ah7.e1().getBoolean("asr_show_detected", false)) {
            return false;
        }
        return true;
    }

    public static boolean J() {
        if (x(ygc.t0) && rp3.h()) {
            return true;
        }
        return false;
    }

    public static boolean K() {
        if (J()) {
            if (l() || rp3.b()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void L(String str, boolean[] zArr, q8c q8cVar, oo3 oo3Var) {
        float[] fArr;
        oo3 oo3Var2;
        try {
            File file = new File(str);
            if (H(str)) {
                int[] iArr = new int[3];
                fArr = nativeDecode(str, iArr);
                if (fArr == null) {
                    ve4.b("Dictation: tinyasr: nativeDecode failed err=" + iArr[0] + " errno=" + iArr[1] + " read=" + iArr[2] + " len=" + file.length());
                }
            } else {
                fArr = ldb.b(new up4(file.getAbsolutePath(), file, (byte) 29), 0L, 0L, new long[1], null);
                if (fArr == null) {
                    ve4.b("Dictation: tinyasr: decodeAudio returned null (not ogg, exists=" + file.exists() + " canRead=" + file.canRead() + " len=" + file.length() + ")");
                }
            }
        } catch (Throwable th) {
            ve4.e("Dictation: tinyasr: decode failed", th);
            fArr = null;
        }
        if (fArr == null) {
            ve4.b("Dictation: tinyasr: can't decode " + str);
            pl.e3(new co3(zArr, q8cVar, (byte) 0));
            return;
        }
        if (!zArr[0]) {
            oo3Var2 = r(fArr, oo3Var);
        } else {
            oo3Var2 = oo3Var;
        }
        pl.e3(new do3(zArr, oo3Var2, q8cVar, fArr));
    }

    public static String[] M() {
        if (!c) {
            Z();
        }
        return b;
    }

    public static void N(mo3 mo3Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        File file = new File(s(), mo3Var.b());
        File file2 = new File(s(), "silero_vad.onnx");
        try {
            long nativeLoad = nativeLoad(file.getAbsolutePath(), file2.getAbsolutePath());
            if (nativeLoad == 0) {
                ve4.d("Dictation: tinyasr: " + mo3Var.a + " rejected (" + file.length() + " + " + file2.length() + " bytes)");
                file.delete();
                rp3.g(file);
                SharedPreferences.Editor edit = ah7.e1().edit();
                StringBuilder sb = new StringBuilder("tinyasr_checked_");
                sb.append(mo3Var.a);
                edit.remove(sb.toString()).apply();
                mo3Var.i = false;
                if (mo3Var.f == 0) {
                    pl.e3(new eo3(false, mo3Var, (byte) 0));
                }
                o();
                return;
            }
            String[] nativeLangs = nativeLangs(nativeLoad);
            if (nativeLangs != null && nativeLangs.length > 0) {
                mo3Var.d = nativeLangs;
            }
            synchronized (mo3Var) {
                long j2 = mo3Var.f;
                mo3Var.f = nativeLoad;
                if (j2 != 0) {
                    if (mo3Var.g > 0) {
                        mo3Var.h.add(Long.valueOf(j2));
                    } else {
                        nativeFree(j2);
                    }
                }
            }
            ve4.b("Dictation: tinyasr: " + mo3Var.a + " loaded in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            pl.e3(new eo3(true, mo3Var, (byte) 0));
        } catch (Throwable th) {
            ve4.e("Dictation: tinyasr: load failed", th);
            mo3Var.i = false;
            pl.e3(new eo3(false, mo3Var, (byte) 0));
        }
    }

    public static void O(String str) {
        if (str == null) {
            return;
        }
        ah7.e1().edit().putBoolean("tinyasr_user_lang_".concat(str), true).apply();
    }

    public static void P(String str) {
        if (i.remove(str) != null) {
            o();
        }
    }

    public static boolean Q(long[] jArr) {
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

    public static mo3 R(String str, oo3 oo3Var, boolean z, boolean z2) {
        ArrayList arrayList;
        boolean z3;
        mo3[] T;
        ArrayList arrayList2;
        if (z) {
            arrayList = null;
        } else {
            arrayList = (ArrayList) oo3Var.d;
        }
        mo3 mo3Var = (mo3) oo3Var.b;
        if (mo3Var.c(str) && k(str, mo3Var, arrayList)) {
            return mo3Var;
        }
        if (!z && !z2 && ((arrayList == null || !arrayList.contains(str)) && (y() || !C(str)))) {
            z3 = false;
        } else {
            z3 = true;
        }
        for (mo3 mo3Var2 : T()) {
            if (mo3Var2.c(str) && z(mo3Var2) && ((z3 || G(mo3Var2)) && k(str, mo3Var2, arrayList))) {
                return mo3Var2;
            }
        }
        mo3 S = S(str);
        if (S == null || (((arrayList2 = (ArrayList) oo3Var.d) == null || !arrayList2.contains(str)) && (!z2 || !k(str, S, arrayList)))) {
            return null;
        }
        return S;
    }

    public static mo3 S(String str) {
        mo3[] T;
        mo3 mo3Var = null;
        for (mo3 mo3Var2 : T()) {
            if (mo3Var2.c(str) && (mo3Var == null || Y(mo3Var2, str) > Y(mo3Var, str))) {
                mo3Var = mo3Var2;
            }
        }
        return mo3Var;
    }

    public static mo3[] T() {
        if (!c) {
            Z();
        }
        return a;
    }

    public static String U(String[] strArr) {
        for (String str : strArr) {
            if (str.indexOf(45) >= 0) {
                return TextUtils.join("+", strArr);
            }
        }
        return TextUtils.join("-", strArr);
    }

    public static boolean V(mo3 mo3Var) {
        if (mo3Var != null && mo3Var.f == 0 && !z(mo3Var) && !rp3.b()) {
            return true;
        }
        return false;
    }

    public static void W() {
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
    }

    public static void X(lo3 lo3Var, boolean[] zArr, String str, ArrayList arrayList, boolean z) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        pl.e3(new af7(zArr, lo3Var, str, iArr, z, (byte) 9));
    }

    public static int Y(mo3 mo3Var, String str) {
        String[] d2 = mo3Var.d(str);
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

    public static synchronized void Z() {
        mo3 mo3Var;
        int i2;
        boolean z;
        int i3;
        String[] strArr;
        synchronized (DictationAsr.class) {
            c = true;
            mo3[] mo3VarArr = a;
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
            ArrayList a2 = rp3.a();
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
                            if (h0(strArr4, strArr2)) {
                                strArr3 = strArr4;
                            }
                        }
                        j(arrayList, mo3VarArr, strArr3, strArr2, tL_transcriptionModel.document.size);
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
                    z2 |= h0(((mo3) obj2).c, strArr5);
                }
                if (!z2) {
                    j(arrayList, mo3VarArr, strArr5, strArr5, new File(s(), U(strArr5) + ".tzf").length());
                }
                i9 = i10;
            }
            loop6: while (true) {
                int size5 = arrayList.size();
                int i12 = i4;
                while (i12 < size5) {
                    Object obj3 = arrayList.get(i12);
                    i12++;
                    mo3Var = (mo3) obj3;
                    String[] strArr6 = mo3Var.b;
                    int length2 = strArr6.length;
                    int i13 = i4;
                    int i14 = i13;
                    while (i13 < length2) {
                        String str = strArr6[i13];
                        int Y = Y(mo3Var, str);
                        int size6 = arrayList.size();
                        int i15 = i4;
                        int i16 = i15;
                        while (i16 < size6) {
                            Object obj4 = arrayList.get(i16);
                            i16++;
                            mo3 mo3Var2 = (mo3) obj4;
                            if (mo3Var2 != mo3Var) {
                                i15 = Math.max(i15, Y(mo3Var2, str));
                            }
                        }
                        if (i15 >= Y && i15 != 0) {
                            if (i15 > Y) {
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
                        mo3 mo3Var3 = (mo3) obj5;
                        if (i14 == 0 && mo3Var3 != mo3Var) {
                            int length3 = mo3Var3.b.length;
                            String[] strArr7 = mo3Var.b;
                            if (length3 > strArr7.length) {
                                int length4 = strArr7.length;
                                boolean z3 = true;
                                for (int i18 = i4; i18 < length4; i18++) {
                                    String str2 = strArr7[i18];
                                    if (Y(mo3Var3, str2) >= Y(mo3Var, str2)) {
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
                arrayList.remove(mo3Var);
                i4 = 0;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size8 = arrayList.size();
            int i19 = 0;
            while (i19 < size8) {
                Object obj6 = arrayList.get(i19);
                i19++;
                Collections.addAll(linkedHashSet, ((mo3) obj6).b);
            }
            a = (mo3[]) arrayList.toArray(new mo3[0]);
            b = (String[]) linkedHashSet.toArray(new String[0]);
        }
    }

    public static void a0(mo3 mo3Var) {
        synchronized (mo3Var) {
            int i2 = mo3Var.g - 1;
            mo3Var.g = i2;
            if (i2 > 0) {
                return;
            }
            ArrayList arrayList = mo3Var.h;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                nativeFree(((Long) obj).longValue());
            }
            mo3Var.h.clear();
        }
    }

    public static void b0(Runnable runnable) {
        h.remove(runnable);
    }

    public static oo3 c0(String str, ArrayList arrayList, ArrayList arrayList2) {
        mo3[] T;
        mo3 S = S(str);
        if (S != null) {
            int i2 = -1;
            for (mo3 mo3Var : T()) {
                if (mo3Var.c(str)) {
                    int Y = (z(mo3Var) ? 1 : 0) + (Y(mo3Var, str) * 1000);
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        String str2 = (String) obj;
                        if (!str.equals(str2) && mo3Var.c(str2)) {
                            Y += 10;
                        }
                    }
                    if (Y > i2) {
                        S = mo3Var;
                        i2 = Y;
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
            if (!str3.equals(str) && S.c(str3)) {
                sb.append(',');
                sb.append(str3);
            }
        }
        return new oo3(S, sb.toString(), arrayList2, (byte) 0);
    }

    public static oo3 d0(ArrayList arrayList) {
        String[] M;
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
            for (String str : M()) {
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
                return c0(str2, arrayList3, arrayList2);
            }
        }
        int size3 = arrayList2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            String str4 = (String) obj3;
            if (S(str4) != null) {
                return c0(str4, arrayList2, arrayList2);
            }
        }
        mo3[] T = T();
        mo3 mo3Var = null;
        if (T.length == 0) {
            rp3.j();
            return null;
        }
        int length = T.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                break;
            }
            mo3 mo3Var2 = T[i5];
            if (z(mo3Var2) && G(mo3Var2)) {
                mo3Var = mo3Var2;
                break;
            }
            i5++;
        }
        for (mo3 mo3Var3 : T) {
            if (mo3Var == null && z(mo3Var3)) {
                mo3Var = mo3Var3;
            }
        }
        if (mo3Var == null) {
            mo3Var = T[0];
        }
        return new oo3(mo3Var, TextUtils.join(",", mo3Var.b), arrayList2, (byte) 0);
    }

    public static oo3 e0(String[] strArr, float[] fArr, oo3 oo3Var, boolean z) {
        if (strArr != null && fArr != null && strArr.length == fArr.length) {
            mo3[] T = T();
            if (T.length != 0) {
                mo3[] mo3VarArr = new mo3[fArr.length];
                float[] fArr2 = new float[T.length];
                for (int i2 = 0; i2 < fArr.length; i2++) {
                    if (fArr[i2] >= 0.1f) {
                        mo3 R = R(strArr[i2], oo3Var, z, false);
                        mo3VarArr[i2] = R;
                        if (R != null) {
                            for (int i3 = 0; i3 < T.length; i3++) {
                                if (T[i3] == mo3VarArr[i2]) {
                                    fArr2[i3] = fArr2[i3] + fArr[i2];
                                }
                            }
                        }
                    }
                }
                int i4 = 0;
                for (int i5 = 1; i5 < T.length; i5++) {
                    if (fArr2[i5] > fArr2[i4]) {
                        i4 = i5;
                    }
                }
                if (fArr2[i4] != 0.0f) {
                    mo3 mo3Var = T[i4];
                    StringBuilder sb = new StringBuilder();
                    int length = fArr.length;
                    Integer[] numArr = new Integer[length];
                    for (int i6 = 0; i6 < length; i6++) {
                        numArr[i6] = Integer.valueOf(i6);
                    }
                    Arrays.sort(numArr, new ko3(fArr, (byte) 0));
                    for (int i7 = 0; i7 < length; i7++) {
                        int intValue = numArr[i7].intValue();
                        if (fArr[intValue] >= 0.1f && mo3VarArr[intValue] == mo3Var) {
                            if (sb.length() > 0) {
                                sb.append(',');
                            }
                            sb.append(strArr[intValue]);
                        }
                    }
                    String t = oo3Var.t();
                    if (mo3Var.c(t)) {
                        if (!("," + ((Object) sb) + ",").contains("," + t + ",")) {
                            sb.append(',');
                            sb.append(t);
                        }
                    }
                    return new oo3(mo3Var, sb.toString(), (ArrayList) oo3Var.d, (byte) 0);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public static oo3 f0(String str, oo3 oo3Var) {
        mo3 R = R(str, oo3Var, false, false);
        if (R == null) {
            return null;
        }
        return new oo3(R, str, (ArrayList) oo3Var.d, (byte) 0);
    }

    public static oo3 g0(String str, oo3 oo3Var, boolean z) {
        mo3 R = R(str, oo3Var, z, true);
        if (R == null) {
            return null;
        }
        return new oo3(R, str, (ArrayList) oo3Var.d, (byte) 0);
    }

    public static long h(mo3 mo3Var) {
        long j2;
        synchronized (mo3Var) {
            if (mo3Var.f != 0) {
                mo3Var.g++;
            }
            j2 = mo3Var.f;
        }
        return j2;
    }

    public static boolean h0(String[] strArr, String[] strArr2) {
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

    public static void i(Runnable runnable) {
        h.add(runnable);
    }

    public static void i0(String str) {
        ah7.e1().edit().putBoolean("asr_auto", false).putString("asr_langs", str).apply();
    }

    public static void j(ArrayList arrayList, mo3[] mo3VarArr, String[] strArr, String[] strArr2, long j2) {
        String U = U(strArr);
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
            if (((mo3) obj).a.equals(U)) {
                return;
            }
        }
        for (mo3 mo3Var : mo3VarArr) {
            if (mo3Var.a.equals(U)) {
                if (j2 > 0) {
                    mo3Var.e = j2;
                }
                mo3Var.c = strArr2;
                arrayList.add(mo3Var);
                return;
            }
        }
        arrayList.add(new mo3(U, strArr3, strArr2, j2));
    }

    public static void j0(boolean z) {
        ah7.e1().edit().putBoolean("asr_auto", z).apply();
    }

    public static boolean k(String str, mo3 mo3Var, ArrayList arrayList) {
        if (arrayList != null && !"en".equals(str) && !arrayList.contains(str)) {
            if (y() || !C(str)) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    String str2 = (String) obj;
                    if (!"en".equals(str2) && mo3Var.c(str2)) {
                        return false;
                    }
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static void k0(java.lang.String r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Dictation.DictationAsr.k0(java.lang.String, boolean):void");
    }

    public static boolean l() {
        for (mo3 mo3Var : T()) {
            if (z(mo3Var)) {
                return true;
            }
        }
        return false;
    }

    public static void l0(String str, String str2) {
        SharedPreferences.Editor edit = ah7.e1().edit();
        edit.putString("asr_variant_" + str, str2).apply();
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

    public static String m0() {
        String[] M;
        if (y()) {
            return null;
        }
        String str = null;
        for (String str2 : M()) {
            if (C(str2)) {
                if (str != null) {
                    return null;
                }
                str = str2;
            }
        }
        return str;
    }

    public static String n(String str) {
        int indexOf = str.indexOf(45);
        if (indexOf >= 0) {
            str = str.substring(0, indexOf);
        }
        return str.toLowerCase(Locale.ROOT);
    }

    public static void n0(float[] fArr, oo3 oo3Var, lo3 lo3Var, boolean[] zArr) {
        int i2;
        long nativeFileNew;
        String nativeFileNext;
        try {
            nativePinFast();
        } catch (Throwable unused) {
        }
        mo3 mo3Var = (mo3) oo3Var.b;
        long h2 = h(mo3Var);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i3 = (h2 > 0L ? 1 : (h2 == 0L ? 0 : -1));
        if (i3 == 0) {
            nativeFileNew = 0;
        } else {
            String a2 = mo3Var.a((String) oo3Var.c);
            if (B()) {
                i2 = 4;
            } else {
                i2 = 2;
            }
            nativeFileNew = nativeFileNew(h2, fArr, a2, i2);
        }
        if (nativeFileNew == 0) {
            if (i3 != 0) {
                a0(mo3Var);
            }
            ve4.b("Dictation: tinyasr: can't transcribe");
            pl.e3(new vi3(zArr, lo3Var, (byte) 14));
            return;
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        while (!zArr[0] && (nativeFileNext = nativeFileNext(nativeFileNew)) != null) {
            try {
                try {
                    m(sb, new JSONArray(nativeFileNext), arrayList, 0);
                } catch (Exception e2) {
                    ve4.d("Dictation: tinyasr: unreadable words (" + nativeFileNext.length() + " chars): " + e2.getClass().getSimpleName());
                }
                X(lo3Var, zArr, sb.toString(), arrayList, false);
            } catch (Throwable th) {
                nativeFileFree(nativeFileNew);
                a0(mo3Var);
                throw th;
            }
        }
        ve4.b("Dictation: tinyasr: file " + oo3Var + " in " + nativeFileLang(nativeFileNew) + ", " + sb.length() + " chars in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
        nativeFileFree(nativeFileNew);
        a0(mo3Var);
        X(lo3Var, zArr, sb.toString(), arrayList, true);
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
        pl.e3(new ho3((byte) 0));
    }

    public static mo3 o0(String str) {
        mo3[] T;
        for (mo3 mo3Var : T()) {
            if (mo3Var.c(str) && z(mo3Var)) {
                ArrayList a2 = rp3.a();
                if (rp3.i(rp3.f(a2, mo3Var.c), new File(s(), mo3Var.b())) || rp3.i(rp3.f(a2, "silero-vad"), new File(s(), "silero_vad.onnx"))) {
                    return mo3Var;
                }
            }
        }
        return null;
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
        return en4.x(str, " ", str2);
    }

    public static float p0(String str) {
        mo3[] T;
        float f2 = 0.0f;
        if (str == null) {
            return 0.0f;
        }
        for (mo3 mo3Var : T()) {
            if (mo3Var.c(str) && A(mo3Var)) {
                synchronized (mo3Var.m) {
                    if (mo3Var.m.contains(str)) {
                        f2 = Math.max(f2, mo3Var.k);
                    }
                }
            }
        }
        return f2;
    }

    public static void q() {
        mo3[] T;
        for (mo3 mo3Var : T()) {
            synchronized (mo3Var) {
                if (mo3Var.f != 0) {
                    if (mo3Var.g > 0) {
                        mo3Var.h.add(Long.valueOf(mo3Var.f));
                    } else {
                        nativeFree(mo3Var.f);
                    }
                    mo3Var.f = 0L;
                }
                mo3Var.i = false;
            }
            synchronized (mo3Var.m) {
                mo3Var.m.clear();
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
        rp3.g(file2);
        ah7.e1().edit().remove("tinylid_etag").remove("tinylid_checked").remove("tinylid_lang").apply();
        DictationLid.e = false;
        DictationLid.a.execute(new ho3((byte) 2));
        SharedPreferences.Editor edit = ah7.e1().edit();
        for (String str : ah7.e1().getAll().keySet()) {
            if (str.startsWith("tinyasr_etag_") || str.startsWith("tinyasr_checked_") || str.startsWith("tinyasr_manual_") || str.startsWith("tinyasr_user_lang_")) {
                edit.remove(str);
            }
        }
        edit.apply();
        SharedPreferences.Editor edit2 = ah7.e1().edit();
        for (String str2 : ah7.e1().getAll().keySet()) {
            if (str2.startsWith("speech_doc_")) {
                edit2.remove(str2);
            }
        }
        edit2.apply();
        Z();
        ve4.b("Dictation: tinyasr: models, VAD and tinylid deleted");
        o();
    }

    public static String q0(ArrayList arrayList) {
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

    public static defpackage.oo3 r(float[] r13, defpackage.oo3 r14) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Dictation.DictationAsr.r(float[], oo3):oo3");
    }

    public static String r0(mo3 mo3Var, String str) {
        String[] d2 = mo3Var.d(str);
        if (d2.length == 0) {
            return str;
        }
        SharedPreferences e1 = ah7.e1();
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

    public static File s() {
        return new File(a.b.getFilesDir(), "tinyasr");
    }

    public static int s0() {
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

    public static void t(mo3 mo3Var, String str) {
        if (mo3Var != null) {
            if (z(mo3Var)) {
                if (str != null) {
                    O(str);
                    o();
                    return;
                }
                return;
            }
            SharedPreferences.Editor edit = ah7.e1().edit();
            edit.putBoolean("tinyasr_manual_" + mo3Var.a, true).apply();
            if (str != null) {
                synchronized (mo3Var.m) {
                    mo3Var.m.add(str);
                }
                if (mo3Var.j) {
                    o();
                    return;
                }
            }
            u(mo3Var, false);
            Context context = a.b;
            if (context == null) {
                ExecutorService executorService = DictationLid.a;
            } else {
                DictationLid.a(context, true, true);
            }
        }
    }

    public static void t0(mo3 mo3Var, boolean z, no3 no3Var) {
        if (mo3Var.f != 0) {
            no3Var.a(true);
        } else if (!z(mo3Var) && !z && !rp3.b()) {
            no3Var.a(false);
        } else {
            mo3Var.l.add(no3Var);
            if (z(mo3Var)) {
                if (mo3Var.i) {
                    return;
                }
                mo3Var.i = true;
                e.execute(new io3(mo3Var, (byte) 0));
                return;
            }
            u(mo3Var, false);
        }
    }

    public static void u(mo3 mo3Var, boolean z) {
        long j2;
        long j3;
        if (mo3Var.j) {
            return;
        }
        mo3Var.j = true;
        mo3Var.k = 0.0f;
        if (!new File(s(), "silero_vad.onnx").exists()) {
            TLRPC.TL_transcriptionModel f2 = rp3.f(rp3.a(), "silero-vad");
            if (f2 != null) {
                j2 = f2.document.size;
            } else {
                j2 = 0;
            }
            if (j2 > 0) {
                TLRPC.TL_transcriptionModel f3 = rp3.f(rp3.a(), "silero-vad");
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
        if (!new File(s(), mo3Var.b()).exists()) {
            i.putIfAbsent(mo3Var.b(), new long[]{0, mo3Var.e});
            o();
        }
        o();
        f.execute(new eo3(z, mo3Var, (byte) 1));
    }

    public static int v(String str, TLRPC.TL_transcriptionModel tL_transcriptionModel, mo3 mo3Var, boolean z) {
        File file = new File(s(), str);
        if (tL_transcriptionModel == null && !file.exists()) {
            ve4.b("Dictation: tinyasr: " + str + " isn't on the server");
        }
        try {
            return rp3.c(tL_transcriptionModel, file, z, new cw2(str, mo3Var, new long[]{0}, (byte) 7));
        } finally {
            P(str);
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
        return ah7.e1().getBoolean("asr_auto", true);
    }

    public static boolean z(mo3 mo3Var) {
        if (mo3Var != null && new File(s(), mo3Var.b()).exists() && new File(s(), "silero_vad.onnx").exists()) {
            return true;
        }
        return false;
    }
}
