package defpackage;

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;
public final class zl5 {
    public static final zl5 d;
    public static final zl5 e;
    public static final zl5 f;
    public static final zl5 h;
    public static final zl5 n;
    public static final zl5 r;
    public static final zl5 s;
    public static final zl5 w;
    public static final zl5 x;
    public static final zl5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        zl5 zl5Var = new zl5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = zl5Var;
        zl5 zl5Var2 = new zl5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = zl5Var2;
        zl5 zl5Var3 = new zl5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = zl5Var3;
        zl5 zl5Var4 = new zl5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = zl5Var4;
        zl5 zl5Var5 = new zl5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = zl5Var5;
        zl5 zl5Var6 = new zl5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = zl5Var6;
        zl5 zl5Var7 = new zl5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = zl5Var7;
        zl5 zl5Var8 = new zl5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = zl5Var8;
        zl5 zl5Var9 = new zl5();
        x = zl5Var9;
        y = new zl5[]{zl5Var, zl5Var2, zl5Var3, zl5Var4, zl5Var5, zl5Var6, zl5Var7, zl5Var8, zl5Var9};
    }

    public zl5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static zl5 valueOf(String str) {
        return (zl5) Enum.valueOf(zl5.class, str);
    }

    public static zl5[] values() {
        return (zl5[]) y.clone();
    }

    public final void a() {
        li7.e1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences e1 = li7.e1();
        String str = this.a;
        li7.e1().edit().putInt(str, e1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (li7.e1().getInt(this.a, 0) < this.b) {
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

    public zl5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
