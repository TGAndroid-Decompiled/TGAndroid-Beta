package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class xd6 implements aq3 {
    public final byte a = 1;
    public final LaunchActivity b;
    public final String c;
    public final int d;
    public final TLRPC.User e;

    public xd6(LaunchActivity launchActivity, String str, int i, TLRPC.User user) {
        this.b = launchActivity;
        this.c = str;
        this.d = i;
        this.e = user;
    }

    @Override
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        byte b = this.a;
        TLRPC.User user = this.e;
        int i3 = this.d;
        String str = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.J1;
                long j = ((dt7) arrayList.get(0)).a;
                Bundle m = ax2.m("scrollToTopOnResume", true);
                if (km3.B(j)) {
                    m.putInt("enc_id", (int) (j & 4294967295L));
                } else if (km3.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                m.putString("attach_bot", uwc.p(user));
                if (str != null) {
                    m.putString("attach_bot_start_command", str);
                }
                if (pq7.v1(i3).C(m, gq3Var, null, null)) {
                    j38.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new yx1(m), true, false);
                }
                return true;
            default:
                String str3 = LaunchActivity.J1;
                long j2 = ((dt7) arrayList.get(0)).a;
                TLRPC.TL_inputMediaGame tL_inputMediaGame = new TLRPC.TL_inputMediaGame();
                TLRPC.TL_inputGameShortName tL_inputGameShortName = new TLRPC.TL_inputGameShortName();
                tL_inputMediaGame.id = tL_inputGameShortName;
                tL_inputGameShortName.short_name = str;
                tL_inputGameShortName.bot_id = pq7.v1(i3).t1(user);
                eqa.B(i3).o0(pq7.v1(i3).m1(j2), tL_inputMediaGame, 0L, 0L);
                Bundle m2 = ax2.m("scrollToTopOnResume", true);
                if (km3.B(j2)) {
                    m2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (km3.D(j2)) {
                    m2.putLong("user_id", j2);
                } else {
                    m2.putLong("chat_id", -j2);
                }
                if (pq7.v1(i3).C(m2, gq3Var, null, null)) {
                    j38.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new yx1(m2), true, false);
                }
                return true;
        }
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        byte b = this.a;
        return false;
    }

    public xd6(LaunchActivity launchActivity, TLRPC.User user, String str, int i) {
        this.b = launchActivity;
        this.e = user;
        this.c = str;
        this.d = i;
    }
}
