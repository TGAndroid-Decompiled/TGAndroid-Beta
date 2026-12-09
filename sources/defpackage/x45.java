package defpackage;
public final class x45 {
    public static final x45 E;
    public static final x45 F;
    public static final x45 G;
    public static final x45 H;
    public static final x45 I;
    public static final x45 J;
    public static final x45 K;
    public static final x45 L;
    public static final x45 M;
    public static final x45 N;
    public static final x45 O;
    public static final x45 P;
    public static final x45 Q;
    public static final x45 R;
    public static final x45 S;
    public static final x45 T;
    public static final x45[] U;
    public static final x45 f;
    public static final x45 h;
    public static final x45 n;
    public static final x45 r;
    public static final x45 s;
    public static final x45 w;
    public static final x45 x;
    public static final x45 y;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    x45 EF9;
    x45 EF1;

    static {
        x45 x45Var = new x45("CONTACTS", 0, 2131624257);
        f = x45Var;
        x45 x45Var2 = new x45("NEWS", 1, 2131624272);
        h = x45Var2;
        x45 x45Var3 = new x45("CALLS", 2, 2131624251);
        n = x45Var3;
        x45 x45Var4 = new x45("CHATS", 3, 2131624252);
        r = x45Var4;
        x45 x45Var5 = new x45("SETTINGS", 4, 2131624277);
        s = x45Var5;
        x45 x45Var6 = new x45(5, 2131624253, 2131624254, "CHECKLIST");
        w = x45Var6;
        x45 x45Var7 = new x45(6, 2131624255, 2131624256, "COLORS");
        x = x45Var7;
        x45 x45Var8 = new x45(7, 2131624260, 2131624261, "FILES");
        y = x45Var8;
        x45 x45Var9 = new x45(8, 2131624262, 2131624263, "GALLERY");
        E = x45Var9;
        x45 x45Var10 = new x45(9, 2131624264, 2131624265, "GIFT");
        x45 x45Var11 = new x45(10, 2131624266, 2131624267, "LOCATION");
        F = x45Var11;
        x45 x45Var12 = new x45(11, 2131624278, 2131624279, "STICKER");
        G = x45Var12;
        x45 x45Var13 = new x45(12, 2131624258, 2131624259, "EMOJI");
        H = x45Var13;
        x45 x45Var14 = new x45(13, 2131624268, 2131624269, "MODELS");
        I = x45Var14;
        x45 x45Var15 = new x45(14, 2131624270, 2131624271, "MUSIC");
        J = x45Var15;
        x45 x45Var16 = new x45(15, 2131624273, 2131624274, "POLL");
        K = x45Var16;
        x45 x45Var17 = new x45(16, 2131624280, 2131624281, "SYMBOLS");
        L = x45Var17;
        x45 x45Var18 = new x45(17, 2131624275, 2131624276, "REPLIES");
        M = x45Var18;
        x45 x45Var19 = new x45(18, 2131624282, 2131624283, "WALLET");
        x45 x45Var20 = new x45();
        N = x45Var20;
        x45 x45Var21 = new x45(20, 2131624249, 2131624250, "ARTICLE");
        O = x45Var21;
        x45 x45Var22 = new x45(21, 2131624042, 2131624043, "GRAM");
        P = x45Var22;
        x45 x45Var23 = new x45(22, 2131623944, 25, 49, "BOOSTS");
        Q = x45Var23;
        x45 x45Var24 = new x45(23, 2131624092, 19, 45, "MONETIZATION");
        R = x45Var24;
        x45 x45Var25 = new x45(24, 2131624103, 20, 40, "STORIES_SAVED");
        S = x45Var25;
        x45 x45Var26 = new x45("STORIES_ARCHIVE", 25, 2131624102);
        T = x45Var26;
        U = new x45[]{x45Var, x45Var2, x45Var3, x45Var4, x45Var5, x45Var6, x45Var7, x45Var8, x45Var9, x45Var10, x45Var11, x45Var12, x45Var13, x45Var14, x45Var15, x45Var16, x45Var17, x45Var18, x45Var19, x45Var20, x45Var21, x45Var22, x45Var23, x45Var24, x45Var25, x45Var26};
    }

    public x45() {
        this.c = 2131232806;
        this.a = -1;
        this.b = -1;
        this.d = -1;
        this.e = -1;
    }

    public static x45 valueOf(String str) {
        return (x45) Enum.valueOf(x45.class, str);
    }

    public static x45[] values() {
        return (x45[]) U.clone();
    }

    public x45(int i, int i2, int i3, int i4, String str) {
        this.a = i2;
        this.b = i2;
        this.d = i3;
        this.e = i4;
        this.c = -1;
    }

    public x45(String str, int i, int i2) {
        this.a = i2;
        this.b = i2;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }

    public x45(int i, int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.d = -1;
        this.e = -1;
        this.c = -1;
    }
}
