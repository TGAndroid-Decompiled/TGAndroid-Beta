package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class w extends tpa {
    public final b1 Q2;

    public w(b1 b1Var, Context context, String str, String str2, k0c k0cVar) {
        super(context, null, str, false, str2, false, k0cVar);
        this.Q2 = b1Var;
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String str;
        FrameLayout frameLayout = this.Q2.z2;
        if (z) {
            j41 j41Var = new j41(frameLayout, this.H0);
            if (kp6Var.m() == 1) {
                long j = kp6Var.j(0);
                if (j == znc.h(this.a).n) {
                    b41 G = j41Var.G(2131624189, 5000, bm.W2(wi6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = M0.title;
                        }
                        b41 G2 = j41Var.G(2131624029, 5000, bm.W2(wi6.a0(null, null, 2131754968, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        b41 G3 = j41Var.G(2131624029, 5000, bm.W2(wi6.a0(null, null, 2131754968, pk7.u1(i3).Z1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                b41 Q = j41Var.Q(2131624029, 36, bm.W2(wi6.G(kp6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(kp6Var.m()))));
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
