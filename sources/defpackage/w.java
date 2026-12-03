package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class w extends yja {
    public final b1 Q2;

    public w(b1 b1Var, Context context, String str, String str2, rtb rtbVar) {
        super(context, null, str, false, str2, false, rtbVar);
        this.Q2 = b1Var;
    }

    @Override
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        FrameLayout frameLayout = this.Q2.z2;
        if (z) {
            b41 b41Var = new b41(frameLayout, this.H0);
            if (zl6Var.m() == 1) {
                long j = zl6Var.j(0);
                if (j == xgc.h(this.a).n) {
                    t31 G = b41Var.G(2131624187, 5000, ol.T2(of6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = yg7.s1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        t31 G2 = b41Var.G(2131624029, 5000, ol.T2(of6.a0(null, null, 2131754968, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        t31 G3 = b41Var.G(2131624029, 5000, ol.T2(of6.a0(null, null, 2131754968, yg7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                t31 Q = b41Var.Q(2131624029, 36, ol.T2(of6.G(zl6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(zl6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                frameLayout.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }
}
