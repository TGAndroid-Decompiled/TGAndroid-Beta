package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class xy8 extends yja {
    public final e Q2;
    public final qla R2;

    public xy8(qla qlaVar, Context context, String str, String str2, rtb rtbVar, e eVar) {
        super(context, null, str, false, str2, false, rtbVar);
        this.R2 = qlaVar;
        this.Q2 = eVar;
    }

    @Override
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        b41 b0;
        String str;
        if (z && (b0 = b41.b0(this.Q2)) != null) {
            if (zl6Var.m() == 1) {
                long j = zl6Var.j(0);
                if (j == xgc.h(this.a).n) {
                    t31 G = b0.G(2131624187, 5000, ol.T2(of6.a0(null, null, 2131749740, new Object[0])));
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
                        t31 G2 = b0.G(2131624029, 5000, ol.T2(of6.a0(null, null, 2131749744, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        t31 G3 = b0.G(2131624029, 5000, ol.T2(of6.a0(null, null, 2131749744, yg7.s1(i3).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                t31 Q = b0.Q(2131624029, 36, ol.T2(of6.G(zl6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(zl6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                this.R2.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }
}
