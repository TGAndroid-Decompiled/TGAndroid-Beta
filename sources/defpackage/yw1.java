package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yw1 implements qic {
    public final byte a = 2;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public yw1(qa8 qa8Var, boolean z, fa9 fa9Var, View view) {
        this.c = qa8Var;
        this.b = z;
        this.d = fa9Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        ba9 ba9Var;
        TLRPC.Document e;
        b41 b41Var;
        int i;
        int i2;
        String M0;
        byte b = this.a;
        Object obj2 = this.e;
        boolean z = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                int i3 = ChatActivityEnterView.Y7;
                ((pd) obj3).dismiss();
                h15 h15Var = new h15(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, lo0.d(lo0.c(1, (List) obj)), null);
                h15Var.V0(z);
                h15Var.show();
                return;
            case 1:
                qa8 qa8Var = (qa8) obj4;
                fa9 fa9Var = (fa9) obj3;
                View view = (View) obj2;
                Long l = (Long) obj;
                ob8 ob8Var = qa8Var.a;
                if (z && fa9Var.f != null) {
                    try {
                        ob8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ba9Var = new ba9(view.getContext(), null, ob8Var.Z1, null, view, ob8Var.getMeasuredWidth() / 2.0f, ob8Var.getMeasuredHeight() / 2.0f, fa9Var, ob8Var.w2, 0, true);
                } else {
                    ba9Var = new ba9(view.getContext(), null, ob8Var.Z1, null, view, ob8Var.getMeasuredWidth() / 2.0f, ob8Var.getMeasuredHeight() / 2.0f, fa9Var, ob8Var.w2, 2, true);
                }
                ba9.B = ba9Var;
                y99 y99Var = ba9Var.i;
                y99Var.setTag(2131296593, 1);
                ob8Var.addView(y99Var);
                nb8 nb8Var = ob8Var.I1;
                ba9Var.s = true;
                ba9Var.y = System.currentTimeMillis();
                String str = fa9Var.f;
                int i4 = ob8Var.w2;
                if (str != null) {
                    e = hw6.d0(i4).V(fa9Var.f);
                    bda a = bda.a(ob8Var.v1, fa9Var.f);
                    a.H = nb8Var.a;
                    a.Q = l.longValue();
                    dda.B(ob8Var.w2).q0(a);
                } else {
                    e = dm.e(i4, fa9Var.g);
                    String V = t87.V(e, null, null);
                    if (V == null) {
                        if (ob8Var.Z1.getReactionsWindow() != null) {
                            ob8Var.Z1.getReactionsWindow().e();
                        }
                        ob8Var.k0();
                        return;
                    }
                    bda a2 = bda.a(ob8Var.v1, V);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = fa9Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = V.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = nb8Var.a;
                    a2.Q = l.longValue();
                    dda.B(ob8Var.w2).q0(a2);
                }
                if (l.longValue() <= 0) {
                    t31 r = new b41(ob8Var.W0, ob8Var.v0).r(e, pf6.M0(2131746103, null), pf6.M0(2131743190, null), new v58(qa8Var, (byte) 6));
                    r.j = 5000;
                    r.j();
                }
                if (ob8Var.Z1.getReactionsWindow() != null) {
                    ob8Var.Z1.getReactionsWindow().e();
                }
                ob8Var.k0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                w73 w73Var = (w73) obj2;
                ob8 ob8Var2 = ((ib8) obj4).x;
                ta8 ta8Var = ob8Var2.W0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i5 = 2131623990;
                    if (ob8Var2.w1) {
                        b41 b41Var2 = new b41(ta8Var, w73Var);
                        if (z) {
                            M0 = pf6.M0(2131744222, null);
                        } else {
                            i5 = 2131623980;
                            M0 = pf6.M0(2131744370, null);
                        }
                        b41Var2.Q(i5, 36, M0).j();
                        return;
                    } else if (z) {
                        new b41(ta8Var, w73Var).I(2131623990, pf6.M0(2131744224, null), pf6.M0(2131744223, null)).j();
                        return;
                    } else {
                        b41Var = new b41(ta8Var, w73Var);
                        i2 = 2131744094;
                    }
                } else {
                    b41Var = new b41(ta8Var, w73Var);
                    i = 2131624012;
                    i2 = 2131743520;
                }
                wt2.v(null, i2, b41Var, i, 36);
                return;
        }
    }

    public yw1(ib8 ib8Var, TL_stories.StoryItem storyItem, boolean z, w73 w73Var) {
        this.c = ib8Var;
        this.d = storyItem;
        this.b = z;
        this.e = w73Var;
    }

    public yw1(ChatActivityEnterView chatActivityEnterView, pd pdVar, TLRPC.User user, boolean z) {
        this.c = chatActivityEnterView;
        this.d = pdVar;
        this.e = user;
        this.b = z;
    }
}
