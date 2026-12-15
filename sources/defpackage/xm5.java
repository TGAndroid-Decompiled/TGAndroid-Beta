package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class xm5 {
    public static final xm5 d;
    public static final xm5 e;
    public static final xm5 f;
    public static final xm5 h;
    public static final xm5 n;
    public static final xm5 r;
    public static final xm5 s;
    public static final xm5 w;
    public static final xm5 x;
    public static final xm5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        xm5 xm5Var = new xm5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = xm5Var;
        xm5 xm5Var2 = new xm5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = xm5Var2;
        xm5 xm5Var3 = new xm5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = xm5Var3;
        xm5 xm5Var4 = new xm5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = xm5Var4;
        xm5 xm5Var5 = new xm5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = xm5Var5;
        xm5 xm5Var6 = new xm5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = xm5Var6;
        xm5 xm5Var7 = new xm5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = xm5Var7;
        xm5 xm5Var8 = new xm5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = xm5Var8;
        xm5 xm5Var9 = new xm5();
        x = xm5Var9;
        y = new xm5[]{xm5Var, xm5Var2, xm5Var3, xm5Var4, xm5Var5, xm5Var6, xm5Var7, xm5Var8, xm5Var9};
    }

    public xm5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static xm5 valueOf(String str) {
        return (xm5) Enum.valueOf(xm5.class, str);
    }

    public static xm5[] values() {
        return (xm5[]) y.clone();
    }

    public final void a() {
        mj7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = mj7.e1();
        String str = this.a;
        mj7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (mj7.e1().getInt(this.a, 0) < this.b) {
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

    public xm5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
