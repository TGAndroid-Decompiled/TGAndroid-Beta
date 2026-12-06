package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class wk5 {
    public static final wk5 d;
    public static final wk5 e;
    public static final wk5 f;
    public static final wk5 h;
    public static final wk5 n;
    public static final wk5 r;
    public static final wk5 s;
    public static final wk5 w;
    public static final wk5 x;
    public static final wk5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        wk5 wk5Var = new wk5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = wk5Var;
        wk5 wk5Var2 = new wk5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = wk5Var2;
        wk5 wk5Var3 = new wk5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = wk5Var3;
        wk5 wk5Var4 = new wk5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = wk5Var4;
        wk5 wk5Var5 = new wk5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = wk5Var5;
        wk5 wk5Var6 = new wk5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = wk5Var6;
        wk5 wk5Var7 = new wk5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = wk5Var7;
        wk5 wk5Var8 = new wk5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = wk5Var8;
        wk5 wk5Var9 = new wk5();
        x = wk5Var9;
        y = new wk5[]{wk5Var, wk5Var2, wk5Var3, wk5Var4, wk5Var5, wk5Var6, wk5Var7, wk5Var8, wk5Var9};
    }

    public wk5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static wk5 valueOf(String str) {
        return (wk5) Enum.valueOf(wk5.class, str);
    }

    public static wk5[] values() {
        return (wk5[]) y.clone();
    }

    public final void a() {
        qh7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = qh7.e1();
        String str = this.a;
        qh7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (qh7.e1().getInt(this.a, 0) < this.b) {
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

    public wk5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
