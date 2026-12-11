package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class yc8 extends gma {
    public final zd8 Q2;

    public yc8(zd8 zd8Var, Context context, String str, String str2, boolean z, yv0 yv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, yv0Var);
        this.Q2 = zd8Var;
    }

    @Override
    public final void E() {
        super.E();
        this.Q2.z2 = null;
    }

    @Override
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (!z) {
            return;
        }
        zd8 zd8Var = this.Q2;
        m41 m41Var = new m41(zd8Var.C0, this.H0);
        if (vn6Var.m() == 1) {
            long j = vn6Var.j(0);
            if (j == djc.h(this.a).n) {
                e41 G = m41Var.G(2131624188, 5000, am.V2(jh6.a0(null, null, 2131744036, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i3 = this.a;
                if (i2 < 0) {
                    TLRPC.Chat M0 = li7.s1(i3).M0(Long.valueOf(-j));
                    if (tL_forumTopic != null) {
                        str = tL_forumTopic.title;
                    } else {
                        str = M0.title;
                    }
                    e41 G2 = m41Var.G(2131624029, 5000, am.V2(jh6.a0(null, null, 2131744049, str)));
                    G2.s = false;
                    G2.j();
                } else {
                    e41 G3 = m41Var.G(2131624029, 5000, am.V2(jh6.a0(null, null, 2131744049, li7.s1(i3).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            e41 Q = m41Var.Q(2131624029, 36, am.V2(jh6.G(vn6Var.m(), "StorySharedToManyChats", Integer.valueOf(vn6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            zd8Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void H0(View view) {
        this.Q2.V0();
    }
}
