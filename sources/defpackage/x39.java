package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class x39 extends noa {
    public final e T2;
    public final eqa U2;

    public x39(eqa eqaVar, Context context, String str, String str2, ule uleVar, e eVar) {
        super(context, null, str, false, str2, false, uleVar);
        this.U2 = eqaVar;
        this.T2 = eVar;
    }

    @Override
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        v41 b0;
        String str;
        if (z && (b0 = v41.b0(this.T2)) != null) {
            if (sp6Var.m() == 1) {
                long j = sp6Var.j(0);
                if (j == t9f.h(this.a).n) {
                    o41 G = b0.G(2131624202, 5000, nm.X2(fj6.a0(null, null, 2131749668, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    int i3 = this.a;
                    if (i2 < 0) {
                        bxb O0 = mk7.w1(i3).O0(Long.valueOf(-j));
                        if (tL_forumTopic != null) {
                            str = tL_forumTopic.title;
                        } else {
                            str = O0.title;
                        }
                        o41 G2 = b0.G(2131624029, 5000, nm.X2(fj6.a0(null, null, 2131749672, str)));
                        G2.s = false;
                        G2.j();
                    } else {
                        o41 G3 = b0.G(2131624029, 5000, nm.X2(fj6.a0(null, null, 2131749672, mk7.w1(i3).b2(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                o41 Q = b0.Q(2131624029, 36, nm.X2(fj6.G(sp6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(sp6Var.m()))));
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
