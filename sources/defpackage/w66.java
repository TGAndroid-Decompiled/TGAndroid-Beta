package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
public final class w66 implements um3 {
    public final byte a = 0;
    public final LaunchActivity b;
    public final k2d c;
    public final String d;
    public final int e;

    public w66(LaunchActivity launchActivity, k2d k2dVar, String str, int i) {
        this.b = launchActivity;
        this.c = k2dVar;
        this.d = str;
        this.e = i;
    }

    @Override
    public final boolean K() {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean t(an3 an3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, xxe xxeVar) {
        byte b = this.a;
        int i3 = this.e;
        String str = this.d;
        k2d k2dVar = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.I1;
                long j = ((bn7) arrayList.get(0)).a;
                TLRPC.TL_inputMediaGame tL_inputMediaGame = new TLRPC.TL_inputMediaGame();
                ?? tLObject = new TLObject();
                tL_inputMediaGame.id = tLObject;
                tLObject.short_name = str;
                tLObject.bot_id = mk7.w1(i3).u1(k2dVar);
                oha.B(i3).o0(mk7.w1(i3).n1(j), tL_inputMediaGame, 0L, 0L);
                Bundle m = eu2.m("scrollToTopOnResume", true);
                if (gj3.B(j)) {
                    m.putInt("enc_id", (int) (j & 4294967295L));
                } else if (gj3.D(j)) {
                    m.putLong("user_id", j);
                } else {
                    m.putLong("chat_id", -j);
                }
                if (mk7.w1(i3).C(m, an3Var, null, null)) {
                    ex7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new yv1(m), true, false);
                }
                return true;
            default:
                String str3 = LaunchActivity.I1;
                long j2 = ((bn7) arrayList.get(0)).a;
                Bundle m2 = eu2.m("scrollToTopOnResume", true);
                if (gj3.B(j2)) {
                    m2.putInt("enc_id", (int) (j2 & 4294967295L));
                } else if (gj3.D(j2)) {
                    m2.putLong("user_id", j2);
                } else {
                    m2.putLong("chat_id", -j2);
                }
                m2.putString("attach_bot", faf.p(k2dVar));
                if (str != null) {
                    m2.putString("attach_bot_start_command", str);
                }
                if (mk7.w1(i3).C(m2, an3Var, null, null)) {
                    ex7.f(i3).k(4, new Object[0]);
                    ((ActionBarLayout) launchActivity.O()).U(new yv1(m2), true, false);
                }
                return true;
        }
    }

    @Override
    public final boolean w(an3 an3Var) {
        byte b = this.a;
        return false;
    }

    public w66(LaunchActivity launchActivity, String str, int i, k2d k2dVar) {
        this.b = launchActivity;
        this.d = str;
        this.e = i;
        this.c = k2dVar;
    }
}
