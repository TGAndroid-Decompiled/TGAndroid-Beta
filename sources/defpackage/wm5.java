package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class wm5 {
    public static final wm5 d;
    public static final wm5 e;
    public static final wm5 f;
    public static final wm5 h;
    public static final wm5 n;
    public static final wm5 r;
    public static final wm5 s;
    public static final wm5 w;
    public static final wm5 x;
    public static final wm5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        wm5 wm5Var = new wm5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = wm5Var;
        wm5 wm5Var2 = new wm5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = wm5Var2;
        wm5 wm5Var3 = new wm5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = wm5Var3;
        wm5 wm5Var4 = new wm5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = wm5Var4;
        wm5 wm5Var5 = new wm5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = wm5Var5;
        wm5 wm5Var6 = new wm5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = wm5Var6;
        wm5 wm5Var7 = new wm5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = wm5Var7;
        wm5 wm5Var8 = new wm5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = wm5Var8;
        wm5 wm5Var9 = new wm5();
        x = wm5Var9;
        y = new wm5[]{wm5Var, wm5Var2, wm5Var3, wm5Var4, wm5Var5, wm5Var6, wm5Var7, wm5Var8, wm5Var9};
    }

    public wm5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static wm5 valueOf(String str) {
        return (wm5) Enum.valueOf(wm5.class, str);
    }

    public static wm5[] values() {
        return (wm5[]) y.clone();
    }

    public final void a() {
        lj7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = lj7.e1();
        String str = this.a;
        lj7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (lj7.e1().getInt(this.a, 0) < this.b) {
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

    public wm5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
