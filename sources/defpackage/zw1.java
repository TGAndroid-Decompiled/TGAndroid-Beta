package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class zw1 implements qic {
    public final byte a = 2;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public zw1(qa8 qa8Var, boolean z, ga9 ga9Var, View view) {
        this.c = qa8Var;
        this.b = z;
        this.d = ga9Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        ca9 ca9Var;
        TLRPC.Document e;
        c41 c41Var;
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
                ((qd) obj3).dismiss();
                i15 i15Var = new i15(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, mo0.d(mo0.c(1, (List) obj)), null);
                i15Var.V0(z);
                i15Var.show();
                return;
            case 1:
                qa8 qa8Var = (qa8) obj4;
                ga9 ga9Var = (ga9) obj3;
                View view = (View) obj2;
                Long l = (Long) obj;
                ob8 ob8Var = qa8Var.a;
                if (z && ga9Var.f != null) {
                    try {
                        ob8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ca9Var = new ca9(view.getContext(), null, ob8Var.Z1, null, view, ob8Var.getMeasuredWidth() / 2.0f, ob8Var.getMeasuredHeight() / 2.0f, ga9Var, ob8Var.w2, 0, true);
                } else {
                    ca9Var = new ca9(view.getContext(), null, ob8Var.Z1, null, view, ob8Var.getMeasuredWidth() / 2.0f, ob8Var.getMeasuredHeight() / 2.0f, ga9Var, ob8Var.w2, 2, true);
                }
                ca9.B = ca9Var;
                z99 z99Var = ca9Var.i;
                z99Var.setTag(2131296593, 1);
                ob8Var.addView(z99Var);
                nb8 nb8Var = ob8Var.I1;
                ca9Var.s = true;
                ca9Var.y = System.currentTimeMillis();
                String str = ga9Var.f;
                int i4 = ob8Var.w2;
                if (str != null) {
                    e = iw6.d0(i4).V(ga9Var.f);
                    bda a = bda.a(ob8Var.v1, ga9Var.f);
                    a.H = nb8Var.a;
                    a.Q = l.longValue();
                    dda.B(ob8Var.w2).q0(a);
                } else {
                    e = em.e(i4, ga9Var.g);
                    String V = u87.V(e, null, null);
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
                    tL_messageEntityCustomEmoji.document_id = ga9Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = V.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = nb8Var.a;
                    a2.Q = l.longValue();
                    dda.B(ob8Var.w2).q0(a2);
                }
                if (l.longValue() <= 0) {
                    u31 r = new c41(ob8Var.W0, ob8Var.v0).r(e, qf6.M0(2131746103, null), qf6.M0(2131743188, null), new v58(qa8Var, (byte) 6));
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
                x73 x73Var = (x73) obj2;
                ob8 ob8Var2 = ((ib8) obj4).x;
                ta8 ta8Var = ob8Var2.W0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i5 = 2131623990;
                    if (ob8Var2.w1) {
                        c41 c41Var2 = new c41(ta8Var, x73Var);
                        if (z) {
                            M0 = qf6.M0(2131744220, null);
                        } else {
                            i5 = 2131623980;
                            M0 = qf6.M0(2131744368, null);
                        }
                        c41Var2.Q(i5, 36, M0).j();
                        return;
                    } else if (z) {
                        new c41(ta8Var, x73Var).I(2131623990, qf6.M0(2131744222, null), qf6.M0(2131744221, null)).j();
                        return;
                    } else {
                        c41Var = new c41(ta8Var, x73Var);
                        i2 = 2131744092;
                    }
                } else {
                    c41Var = new c41(ta8Var, x73Var);
                    i = 2131624012;
                    i2 = 2131743518;
                }
                zt2.v(null, i2, c41Var, i, 36);
                return;
        }
    }

    public zw1(ib8 ib8Var, TL_stories.StoryItem storyItem, boolean z, x73 x73Var) {
        this.c = ib8Var;
        this.d = storyItem;
        this.b = z;
        this.e = x73Var;
    }

    public zw1(ChatActivityEnterView chatActivityEnterView, qd qdVar, TLRPC.User user, boolean z) {
        this.c = chatActivityEnterView;
        this.d = qdVar;
        this.e = user;
        this.b = z;
    }
}
