package defpackage;
public final class w51 {
    public static final w51 H;
    public static final w51 I;
    public static final w51 J;
    public static final w51 K;
    public static final w51 L;
    public static final w51 M;
    public static final w51[] N;
    public static final w51 e;
    public static final w51 f;
    public static final w51 h;
    public static final w51 n;
    public static final w51 r;
    public static final w51 s;
    public static final w51 w;
    public static final w51 x;
    public static final w51 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final v51 d;

    static {
        v51 v51Var = v51.SAVED_TO_GALLERY;
        w51 w51Var = new w51("PHOTO", 0, "PhotoSavedHint", 2131746829, v51Var);
        e = w51Var;
        w51 w51Var2 = new w51("PHOTOS", 1, "PhotosSavedHint", v51Var);
        f = w51Var2;
        w51 w51Var3 = new w51("VIDEO", 2, "VideoSavedHint", 2131743031, v51Var);
        h = w51Var3;
        w51 w51Var4 = new w51("VIDEOS", 3, "VideosSavedHint", v51Var);
        n = w51Var4;
        w51 w51Var5 = new w51("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748473, v51Var);
        r = w51Var5;
        w51 w51Var6 = new w51("LIVEPHOTOS", 5, "LivePhotosSavedHint", v51Var);
        s = w51Var6;
        w51 w51Var7 = new w51("MEDIA", 6, "MediaSavedHint", v51Var);
        w = w51Var7;
        v51 v51Var2 = v51.SAVED_TO_DOWNLOADS;
        w51 w51Var8 = new w51("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746828, v51Var2);
        x = w51Var8;
        w51 w51Var9 = new w51("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131743030, v51Var2);
        y = w51Var9;
        w51 w51Var10 = new w51("GIF", 9, "GifSavedHint", 2131750350, v51.SAVED_TO_GIFS);
        H = w51Var10;
        w51 w51Var11 = new w51("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750349, v51Var2);
        I = w51Var11;
        v51 v51Var3 = v51.SAVED_TO_MUSIC;
        w51 w51Var12 = new w51("AUDIO", 11, "AudioSavedHint", 2131753862, v51Var3);
        J = w51Var12;
        w51 w51Var13 = new w51("AUDIOS", 12, "AudiosSavedHint", v51Var3);
        K = w51Var13;
        w51 w51Var14 = new w51("UNKNOWN", 13, "FileSavedHintLinked", 2131750751, v51Var2);
        L = w51Var14;
        w51 w51Var15 = new w51("UNKNOWNS", 14, "FilesSavedHintLinked", v51Var2);
        M = w51Var15;
        N = new w51[]{w51Var, w51Var2, w51Var3, w51Var4, w51Var5, w51Var6, w51Var7, w51Var8, w51Var9, w51Var10, w51Var11, w51Var12, w51Var13, w51Var14, w51Var15};
    }

    public w51(String str, int i, String str2, v51 v51Var) {
        this.a = str2;
        this.d = v51Var;
        this.b = 0;
        this.c = true;
    }

    public static w51 valueOf(String str) {
        return (w51) Enum.valueOf(w51.class, str);
    }

    public static w51[] values() {
        return (w51[]) N.clone();
    }

    public w51(String str, int i, String str2, int i2, v51 v51Var) {
        this.a = str2;
        this.b = i2;
        this.d = v51Var;
        this.c = false;
    }
}
