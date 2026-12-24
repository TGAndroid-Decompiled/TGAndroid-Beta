package org.telegram.ui.Dictation;

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import java.io.FileInputStream;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public abstract class DictationLid {
    public static volatile long c;
    public static volatile String[] d;
    public static boolean e;
    public static volatile boolean f;
    public static volatile boolean g;
    public static volatile boolean h;
    public static long j;
    public static long k;
    public static long l;
    public static final ExecutorService a = Executors.newSingleThreadExecutor(new q50((byte) 2));
    public static final ExecutorService b = Executors.newSingleThreadExecutor();
    public static final Object i = new Object();
    public static final int[] m = {1000, 2000, 5000, 10000, 20000};

    public static void a(Context context, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        long j2;
        Context applicationContext = context.getApplicationContext();
        File file = new File(applicationContext.getFilesDir(), "tinylid.bin");
        if (System.currentTimeMillis() - pq7.f1().getLong("tinylid_checked", 0L) > 3600000) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 && file.exists() && !e) {
            File file2 = new File(applicationContext.getApplicationContext().getFilesDir(), "tinylid.bin");
            if (file2.exists()) {
                e = true;
                g = true;
                a.execute(new bu3(file2, (byte) 1));
            }
        }
        if (file.exists() || z || ju3.b()) {
            boolean i2 = ju3.i(ju3.f(ju3.a(), "tinylid"), file);
            if (!file.exists() || z3 || i2) {
                if (i2 && a.r()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (f) {
                    return;
                }
                f = true;
                h = z4;
                File file3 = new File(applicationContext.getFilesDir(), "tinylid.bin");
                if (!file3.exists()) {
                    TLRPC.TL_transcriptionModel f2 = ju3.f(ju3.a(), "tinylid");
                    if (f2 != null) {
                        j2 = f2.document.size;
                    } else {
                        j2 = 0;
                    }
                    DictationAsr.i.putIfAbsent("tinylid.bin", new long[]{0, Math.max(j2, 4400000L)});
                    DictationAsr.v();
                }
                b.execute(new bu3(file3, (byte) 0));
            }
        }
    }

    public static void b() {
        pq7.f1().edit().remove("tinylid_lang").apply();
    }

    public static void c() {
        long j2 = c;
        c = 0L;
        if (j2 != 0) {
            nativeFree(j2);
        }
    }

    public static void d(int i2, eu3 eu3Var, String str, byte[] bArr) {
        long j2 = c;
        if (j2 == 0) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        byte[] k2 = k(j2, bArr, false);
        int min = Math.min(k2.length, 960000);
        int i3 = min / 32;
        if (i3 < i2) {
            cn.g3(new n53(eu3Var, i3, (byte) 3));
            return;
        }
        float[] fArr = new float[d.length];
        boolean nativePredict = nativePredict(j2, k2, 0, min, false, false, fArr);
        if (nativePredict && str != null && !str.isEmpty()) {
            nativeRestrict(j2, fArr, str);
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
        tk4.b("Dictation: tinylid: " + i3 + " ms of speech heard in " + elapsedRealtime2 + " ms");
        cn.g3(new cu3(eu3Var, nativePredict, fArr, elapsedRealtime2, i3));
    }

    public static float[] e(byte[] bArr, int[] iArr, String str) {
        long j2 = c;
        if (j2 != 0) {
            byte[] k2 = k(j2, bArr, true);
            int min = Math.min(k2.length, 960000);
            int i2 = min / 32;
            iArr[0] = i2;
            if (i2 >= 500) {
                float[] fArr = new float[d.length];
                if (!nativePredict(j2, k2, 0, min, false, true, fArr)) {
                    return null;
                }
                if (iArr[0] < 5000 && str != null && !str.isEmpty()) {
                    nativeRestrict(j2, fArr, str);
                }
                return fArr;
            }
            return null;
        }
        return null;
    }

    public static Integer f(int i2, float[] fArr) {
        int i3;
        long j2 = c;
        if (j2 != 0 && m(j2)) {
            i3 = nativeSpeechMs(j2, fArr, 0, i2, true);
        } else {
            i3 = -1;
        }
        return Integer.valueOf(i3);
    }

    public static void g(File file) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            int i2 = 0;
            while (i2 < length) {
                int read = fileInputStream.read(bArr, i2, length - i2);
                if (read <= 0) {
                    break;
                }
                i2 += read;
            }
            long nativeLoad = nativeLoad(bArr);
            if (nativeLoad == 0) {
                tk4.d("Dictation: tinylid: model rejected (" + file.length() + " bytes)");
            } else {
                long j2 = c;
                d = nativeLanguages(nativeLoad);
                c = nativeLoad;
                if (j2 != 0) {
                    nativeFree(j2);
                }
                tk4.b("Dictation: tinylid: loaded " + d.length + " classes in " + (SystemClock.elapsedRealtime() - elapsedRealtime) + " ms");
            }
            fileInputStream.close();
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void h() {
        Object obj = i;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    public static float i(int i2) {
        if (i2 < 1000) {
            return 2.0f;
        }
        if (i2 < 2000) {
            return 0.85f;
        }
        if (i2 < 5000) {
            return 0.75f;
        }
        if (i2 < 10000) {
            return 0.6f;
        }
        return 0.5f;
    }

    public static void j(int i2, eu3 eu3Var, String str, byte[] bArr) {
        if (c == 0) {
            return;
        }
        a.execute(new u27(bArr, i2, eu3Var, str, (byte) 22));
    }

    public static byte[] k(long j2, byte[] bArr, boolean z) {
        byte[] bArr2;
        byte[] bArr3;
        if (j2 != 0 && m(j2)) {
            bArr2 = bArr;
            bArr3 = nativeSpeech(j2, bArr2, 0, bArr.length, z);
        } else {
            bArr2 = bArr;
            bArr3 = null;
        }
        if (bArr3 != null) {
            return bArr3;
        }
        byte[] l2 = l(bArr2, -55.0f);
        if (l2.length < 16000 && bArr2.length >= 64000) {
            byte[] l3 = l(bArr2, -65.0f);
            if (l3.length > l2.length) {
                return l3;
            }
        }
        return l2;
    }

    public static byte[] l(byte[] bArr, float f2) {
        int i2;
        int length = bArr.length / 960;
        if (length == 0) {
            return new byte[0];
        }
        float[] fArr = new float[length];
        int i3 = 0;
        while (i3 < length) {
            int i4 = i3 * 960;
            double d2 = 0.0d;
            while (true) {
                i2 = i3 + 1;
                if (i4 < i2 * 960) {
                    float f3 = ((short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8))) / 32768.0f;
                    d2 += f3 * f3;
                    i4 += 2;
                }
            }
            fArr[i3] = (float) (Math.log10((d2 / 480.0d) + 1.0E-12d) * 10.0d);
            i3 = i2;
        }
        float[] fArr2 = (float[]) fArr.clone();
        Arrays.sort(fArr2);
        float max = Math.max(fArr2[(int) (length * 0.1f)] + 12.0f, f2);
        boolean[] zArr = new boolean[length];
        for (int i5 = 0; i5 < length; i5++) {
            if (fArr[i5] > max) {
                for (int max2 = Math.max(0, i5 - 7); max2 <= Math.min(length - 1, i5 + 7); max2++) {
                    zArr[max2] = true;
                }
            }
        }
        int i6 = 0;
        for (int i7 = 0; i7 < length; i7++) {
            if (zArr[i7]) {
                i6++;
            }
        }
        byte[] bArr2 = new byte[i6 * 960];
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            if (zArr[i9]) {
                System.arraycopy(bArr, i9 * 960, bArr2, i8, 960);
                i8 += 960;
            }
        }
        return bArr2;
    }

    public static boolean m(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Dictation.DictationLid.m(long):boolean");
    }

    public static fu3 n(float f2, float[] fArr) {
        boolean z;
        String[] strArr = d;
        if (fArr != null && strArr != null && strArr.length == fArr.length) {
            boolean z2 = false;
            int i2 = 0;
            for (int i3 = 1; i3 < fArr.length; i3++) {
                if (fArr[i3] > fArr[i2]) {
                    i2 = i3;
                }
            }
            String str = strArr[i2];
            if (!"other".equals(str) && !"nospeech".equals(str)) {
                z = true;
            } else {
                z = false;
            }
            float f3 = fArr[i2];
            if (z && f3 >= f2) {
                z2 = true;
            }
            return new fu3(str, f3, z2);
        }
        return null;
    }

    private static native void nativeFree(long j2);

    private static native String[] nativeLanguages(long j2);

    private static native long nativeLoad(byte[] bArr);

    private static native boolean nativePredict(long j2, byte[] bArr, int i2, int i3, boolean z, boolean z2, float[] fArr);

    private static native boolean nativeRestrict(long j2, float[] fArr, String str);

    private static native boolean nativeSetVad(long j2, byte[] bArr);

    private static native byte[] nativeSpeech(long j2, byte[] bArr, int i2, int i3, boolean z);

    private static native int nativeSpeechMs(long j2, float[] fArr, int i2, int i3, boolean z);
}
