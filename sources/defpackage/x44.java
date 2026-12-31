package defpackage;

import android.media.CamcorderProfile;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public abstract class x44 {
    public static final xt a;

    static {
        ?? a3Var = new a3(sp2.c(12));
        knh.b(3, "expectedValuesPerKey");
        a = a3Var;
    }

    public static int a(int i, int i2) {
        if (i % 10 == 1) {
            return (int) (Math.floor(i / i2) * i2);
        }
        return Math.round(i / i2) * i2;
    }

    public static int b(MediaCodecInfo mediaCodecInfo, String str, int i) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int i2 = -1;
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : mediaCodecInfo.getCapabilitiesForType(str).profileLevels) {
            if (codecProfileLevel.profile == i) {
                i2 = Math.max(i2, codecProfileLevel.level);
            }
        }
        return i2;
    }

    public static int c(MediaCodecInfo mediaCodecInfo, String str, int i) {
        MediaCodecInfo.AudioCapabilities audioCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getAudioCapabilities();
        audioCapabilities.getClass();
        int[] supportedSampleRates = audioCapabilities.getSupportedSampleRates();
        int i2 = 0;
        int i3 = Integer.MAX_VALUE;
        if (supportedSampleRates != null) {
            int length = supportedSampleRates.length;
            while (i2 < length) {
                int i4 = supportedSampleRates[i2];
                if (Math.abs(i4 - i) < Math.abs(i3 - i)) {
                    i3 = i4;
                }
                i2++;
            }
            return i3;
        }
        Range<Integer>[] supportedSampleRateRanges = audioCapabilities.getSupportedSampleRateRanges();
        int length2 = supportedSampleRateRanges.length;
        while (i2 < length2) {
            int intValue = supportedSampleRateRanges[i2].clamp(Integer.valueOf(i)).intValue();
            if (Math.abs(intValue - i) < Math.abs(i3 - i)) {
                i3 = intValue;
            }
            i2++;
        }
        return i3;
    }

    public static defpackage.wd9 d(int r5, java.lang.String r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x44.d(int, java.lang.String):wd9");
    }

    public static synchronized vr5 e(String str) {
        n3 n3Var;
        vr5 q;
        synchronized (x44.class) {
            j();
            xt xtVar = a;
            String c = r1h.c(str);
            Collection collection = (Collection) xtVar.e.get(c);
            if (collection == null) {
                collection = xtVar.m();
            }
            List list = (List) collection;
            if (list instanceof RandomAccess) {
                n3Var = new n3(xtVar, c, list, (n3) null);
            } else {
                n3Var = new n3(xtVar, c, list, (n3) null);
            }
            q = vr5.q(n3Var);
        }
        return q;
    }

    public static wd9 f(String str, jm2 jm2Var) {
        if (Build.VERSION.SDK_INT >= 33 && jm2Var != null) {
            vr5 e = e(str);
            knh.b(4, "initialCapacity");
            Object[] objArr = new Object[4];
            int i = 0;
            for (int i2 = 0; i2 < e.size(); i2++) {
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) e.get(i2);
                if (!mediaCodecInfo.isAlias() && h(mediaCodecInfo, str, jm2Var)) {
                    int i3 = i + 1;
                    int b = qr5.b(objArr.length, i3);
                    if (b > objArr.length) {
                        objArr = Arrays.copyOf(objArr, b);
                    }
                    objArr[i] = mediaCodecInfo;
                    i = i3;
                }
            }
            return vr5.o(i, objArr);
        }
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    public static Size g(MediaCodecInfo mediaCodecInfo, String str, int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        videoCapabilities.getClass();
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int a2 = a(i, widthAlignment);
        int a3 = a(i2, heightAlignment);
        if (i(mediaCodecInfo, str, a2, a3)) {
            return new Size(a2, a3);
        }
        float[] fArr = {0.95f, 0.9f, 0.85f, 0.8f, 0.75f, 0.7f, 0.6666667f, 0.6f, 0.55f, 0.5f, 0.4f, 0.33333334f, 0.25f};
        for (int i3 = 0; i3 < 13; i3++) {
            float f = fArr[i3];
            int a4 = a(Math.round(i * f), widthAlignment);
            int a5 = a(Math.round(i2 * f), heightAlignment);
            if (i(mediaCodecInfo, str, a4, a5)) {
                return new Size(a4, a5);
            }
        }
        int intValue = videoCapabilities.getSupportedHeightsFor(videoCapabilities.getSupportedWidths().clamp(Integer.valueOf(i)).intValue()).clamp(Integer.valueOf(i2)).intValue();
        if (intValue != i2) {
            i = a((int) Math.round((i * intValue) / i2), widthAlignment);
            i2 = a(intValue, heightAlignment);
        }
        if (i(mediaCodecInfo, str, i, i2)) {
            return new Size(i, i2);
        }
        return null;
    }

    public static boolean h(MediaCodecInfo mediaCodecInfo, String str, jm2 jm2Var) {
        if (str.equals("video/dolby-vision") || mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported("hdr-editing") || (jm2Var.c == 7 && Build.VERSION.SDK_INT >= 35 && mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported("hlg-editing"))) {
            wd9 d = d(jm2Var.c, str);
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : mediaCodecInfo.getCapabilitiesForType(str).profileLevels) {
                if (d.contains(Integer.valueOf(codecProfileLevel.profile))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean i(MediaCodecInfo mediaCodecInfo, String str, int i, int i2) {
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        videoCapabilities.getClass();
        if (videoCapabilities.isSizeSupported(i, i2)) {
            return true;
        }
        if (i == 1920 && i2 == 1080) {
            return CamcorderProfile.hasProfile(6);
        }
        if (i == 3840 && i2 == 2160) {
            return CamcorderProfile.hasProfile(8);
        }
        return false;
    }

    public static synchronized void j() {
        boolean z;
        MediaCodecInfo[] codecInfos;
        synchronized (x44.class) {
            if (a.l() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                return;
            }
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
                if (mediaCodecInfo.isEncoder()) {
                    for (String str : mediaCodecInfo.getSupportedTypes()) {
                        a.n(r1h.c(str), mediaCodecInfo);
                    }
                }
            }
        }
    }
}
