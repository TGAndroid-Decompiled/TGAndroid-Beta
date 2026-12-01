package defpackage;
public final class vz1 {
    public static final vz1 d;
    public static final vz1 e;
    public static final vz1[] f;
    public final uz1 a;
    public final uz1 b;
    public final int c;

    static {
        uz1 uz1Var = uz1.a;
        uz1 uz1Var2 = uz1.b;
        vz1 vz1Var = new vz1("VOICE_TO_VIDEO", 0, uz1Var, uz1Var2, 2131624328);
        d = vz1Var;
        uz1 uz1Var3 = uz1.c;
        uz1 uz1Var4 = uz1.d;
        vz1 vz1Var2 = new vz1("STICKER_TO_KEYBOARD", 1, uz1Var3, uz1Var4, 2131624226);
        uz1 uz1Var5 = uz1.e;
        vz1 vz1Var3 = new vz1("SMILE_TO_KEYBOARD", 2, uz1Var5, uz1Var4, 2131624193);
        vz1 vz1Var4 = new vz1("VIDEO_TO_VOICE", 3, uz1Var2, uz1Var, 2131624328);
        e = vz1Var4;
        vz1 vz1Var5 = new vz1("KEYBOARD_TO_STICKER", 4, uz1Var4, uz1Var3, 2131624076);
        uz1 uz1Var6 = uz1.f;
        f = new vz1[]{vz1Var, vz1Var2, vz1Var3, vz1Var4, vz1Var5, new vz1("KEYBOARD_TO_GIF", 5, uz1Var4, uz1Var6, 2131624074), new vz1("KEYBOARD_TO_SMILE", 6, uz1Var4, uz1Var5, 2131624075), new vz1("GIF_TO_KEYBOARD", 7, uz1Var6, uz1Var4, 2131624032), new vz1("GIF_TO_SMILE", 8, uz1Var6, uz1Var5, 2131624033), new vz1("SMILE_TO_GIF", 9, uz1Var5, uz1Var6, 2131624192), new vz1("SMILE_TO_STICKER", 10, uz1Var5, uz1Var3, 2131624194), new vz1("STICKER_TO_SMILE", 11, uz1Var3, uz1Var5, 2131624227)};
    }

    public vz1(String str, int i, uz1 uz1Var, uz1 uz1Var2, int i2) {
        this.a = uz1Var;
        this.b = uz1Var2;
        this.c = i2;
    }

    public static vz1 valueOf(String str) {
        return (vz1) Enum.valueOf(vz1.class, str);
    }

    public static vz1[] values() {
        return (vz1[]) f.clone();
    }
}
