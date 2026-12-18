package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class xk8 extends tva {
    public final xl8 T2;

    public xk8(xl8 xl8Var, Context context, String str, String str2, boolean z, mw0 mw0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, mw0Var);
        this.T2 = xl8Var;
    }

    @Override
    public final void C() {
        super.C();
        this.T2.D2 = null;
    }

    @Override
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        if (!z) {
            return;
        }
        xl8 xl8Var = this.T2;
        d51 d51Var = new d51(xl8Var.G0, this.K0);
        if (cu6Var.m() == 1) {
            long j = cu6Var.j(0);
            if (j == ztc.h(this.a).n) {
                w41 G = d51Var.G(2131624201, 5000, cm.V2(on6.a0(null, null, 2131743984, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i3 = this.a;
                if (i2 < 0) {
                    TLRPC.Chat M0 = ep7.s1(i3).M0(Long.valueOf(-j));
                    if (tL_forumTopic != null) {
                        str = tL_forumTopic.title;
                    } else {
                        str = M0.title;
                    }
                    w41 G2 = d51Var.G(2131624029, 5000, cm.V2(on6.a0(null, null, 2131743997, str)));
                    G2.s = false;
                    G2.j();
                } else {
                    w41 G3 = d51Var.G(2131624029, 5000, cm.V2(on6.a0(null, null, 2131743997, ep7.s1(i3).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            w41 Q = d51Var.Q(2131624029, 36, cm.V2(on6.G(cu6Var.m(), "StorySharedToManyChats", Integer.valueOf(cu6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            xl8Var.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }

    @Override
    public final void H0(View view) {
        this.T2.V0();
    }
}
