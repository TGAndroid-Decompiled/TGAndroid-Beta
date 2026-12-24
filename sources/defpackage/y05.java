package defpackage;

import android.os.Build;
public abstract class y05 implements xx7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        ?? u06Var = new u06(4);
        u06Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            u06Var.c("video/hevc");
        }
        if (i >= 33) {
            u06Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            u06Var.c("video/av01");
        }
        if (i >= 36) {
            u06Var.c("video/apv");
        }
        u06Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        ljf.a(3, objArr);
        b16.o(3, objArr);
    }
}
