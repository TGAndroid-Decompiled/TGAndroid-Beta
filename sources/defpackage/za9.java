package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class za9 extends bxa {
    public final e T2;
    public final uya U2;

    public za9(uya uyaVar, Context context, String str, String str2, krd krdVar, e eVar) {
        super(context, null, str, false, str2, false, krdVar);
        this.U2 = uyaVar;
        this.T2 = eVar;
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        x51 b0;
        String str;
        if (z && (b0 = x51.b0(this.T2)) != null) {
            if (fv6Var.m() == 1) {
                long j = fv6Var.j(0);
                if (j == mfe.h(this.a).n) {
                    q51 G = b0.G(2131624202, 5000, an.X2(qo6.a0(null, null, 2131749668, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        TLRPC.Chat O0 = kq7.w1(i3).O0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = O0.title;
                        }
                        q51 G2 = b0.G(2131624029, 5000, an.X2(qo6.a0(null, null, 2131749672, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        q51 G3 = b0.G(2131624029, 5000, an.X2(qo6.a0(null, null, 2131749672, kq7.w1(i3).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                q51 Q = b0.Q(2131624029, 36, an.X2(qo6.G(fv6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(fv6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                this.U2.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }
}
