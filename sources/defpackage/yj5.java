package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class yj5 {
    public static final yj5 d;
    public static final yj5 e;
    public static final yj5 f;
    public static final yj5 h;
    public static final yj5 n;
    public static final yj5 r;
    public static final yj5 s;
    public static final yj5 w;
    public static final yj5 x;
    public static final yj5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        yj5 yj5Var = new yj5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = yj5Var;
        yj5 yj5Var2 = new yj5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = yj5Var2;
        yj5 yj5Var3 = new yj5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = yj5Var3;
        yj5 yj5Var4 = new yj5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = yj5Var4;
        yj5 yj5Var5 = new yj5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = yj5Var5;
        yj5 yj5Var6 = new yj5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = yj5Var6;
        yj5 yj5Var7 = new yj5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = yj5Var7;
        yj5 yj5Var8 = new yj5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = yj5Var8;
        yj5 yj5Var9 = new yj5();
        x = yj5Var9;
        y = new yj5[]{yj5Var, yj5Var2, yj5Var3, yj5Var4, yj5Var5, yj5Var6, yj5Var7, yj5Var8, yj5Var9};
    }

    public yj5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static yj5 valueOf(String str) {
        return (yj5) Enum.valueOf(yj5.class, str);
    }

    public static yj5[] values() {
        return (yj5[]) y.clone();
    }

    public final void a() {
        gg7.g1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences g1 = gg7.g1();
        String str = this.a;
        gg7.g1().edit().putInt(str, g1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (gg7.g1().getInt(this.a, 0) < this.b) {
            float f2 = this.c;
            if (f2 < 1.0f) {
                if (f2 > 0.0f && Utilities.c.nextFloat() < f2) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public yj5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
