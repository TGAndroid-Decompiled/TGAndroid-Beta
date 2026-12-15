package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class zm5 {
    public static final zm5 d;
    public static final zm5 e;
    public static final zm5 f;
    public static final zm5 h;
    public static final zm5 n;
    public static final zm5 r;
    public static final zm5 s;
    public static final zm5 w;
    public static final zm5 x;
    public static final zm5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        zm5 zm5Var = new zm5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = zm5Var;
        zm5 zm5Var2 = new zm5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = zm5Var2;
        zm5 zm5Var3 = new zm5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = zm5Var3;
        zm5 zm5Var4 = new zm5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = zm5Var4;
        zm5 zm5Var5 = new zm5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = zm5Var5;
        zm5 zm5Var6 = new zm5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = zm5Var6;
        zm5 zm5Var7 = new zm5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = zm5Var7;
        zm5 zm5Var8 = new zm5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = zm5Var8;
        zm5 zm5Var9 = new zm5();
        x = zm5Var9;
        y = new zm5[]{zm5Var, zm5Var2, zm5Var3, zm5Var4, zm5Var5, zm5Var6, zm5Var7, zm5Var8, zm5Var9};
    }

    public zm5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static zm5 valueOf(String str) {
        return (zm5) Enum.valueOf(zm5.class, str);
    }

    public static zm5[] values() {
        return (zm5[]) y.clone();
    }

    public final void a() {
        oj7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = oj7.e1();
        String str = this.a;
        oj7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (oj7.e1().getInt(this.a, 0) < this.b) {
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

    public zm5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
