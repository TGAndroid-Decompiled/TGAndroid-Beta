package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class ys5 {
    public static final ys5 d;
    public static final ys5 e;
    public static final ys5 f;
    public static final ys5 h;
    public static final ys5 n;
    public static final ys5 r;
    public static final ys5 s;
    public static final ys5 w;
    public static final ys5 x;
    public static final ys5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        ys5 ys5Var = new ys5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = ys5Var;
        ys5 ys5Var2 = new ys5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = ys5Var2;
        ys5 ys5Var3 = new ys5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = ys5Var3;
        ys5 ys5Var4 = new ys5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = ys5Var4;
        ys5 ys5Var5 = new ys5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = ys5Var5;
        ys5 ys5Var6 = new ys5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = ys5Var6;
        ys5 ys5Var7 = new ys5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = ys5Var7;
        ys5 ys5Var8 = new ys5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = ys5Var8;
        ys5 ys5Var9 = new ys5();
        x = ys5Var9;
        y = new ys5[]{ys5Var, ys5Var2, ys5Var3, ys5Var4, ys5Var5, ys5Var6, ys5Var7, ys5Var8, ys5Var9};
    }

    public ys5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static ys5 valueOf(String str) {
        return (ys5) Enum.valueOf(ys5.class, str);
    }

    public static ys5[] values() {
        return (ys5[]) y.clone();
    }

    public final void a() {
        pq7.f1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences f1 = pq7.f1();
        String str = this.a;
        pq7.f1().edit().putInt(str, f1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (pq7.f1().getInt(this.a, 0) < this.b) {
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

    public ys5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
