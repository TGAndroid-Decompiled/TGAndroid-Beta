package defpackage;

import android.os.Build;
public abstract class w05 implements jx7 {
    public static final String a;

    static {
        StringBuilder sb = new StringBuilder("android.media:");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        a = sb.toString();
        ?? q06Var = new q06(4);
        q06Var.f("video/avc", "video/3gpp", "video/mp4v-es");
        if (i >= 24) {
            q06Var.c("video/hevc");
        }
        if (i >= 33) {
            q06Var.c("video/dolby-vision");
        }
        if (i >= 34) {
            q06Var.c("video/av01");
        }
        if (i >= 36) {
            q06Var.c("video/apv");
        }
        q06Var.g();
        Object[] objArr = {"audio/mp4a-latm", "audio/3gpp", "audio/amr-wb"};
        fif.a(3, objArr);
        x06.o(3, objArr);
    }
}
