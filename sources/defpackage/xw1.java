package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class xw1 implements d8f {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xw1(fe8 fe8Var, boolean z, id9 id9Var, View view) {
        this.a = (byte) 2;
        this.c = fe8Var;
        this.b = z;
        this.d = id9Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        ed9 ed9Var;
        TLRPC.Document document;
        u41 u41Var;
        int i;
        int i2;
        String M0;
        byte b = this.a;
        TLObject tLObject = null;
        Object obj2 = this.e;
        boolean z = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj4;
                float f = ChatActivityEnterView.s9;
                ((ze) obj3).dismiss();
                w45 w45Var = new w45(chatActivityEnterView.getContext(), chatActivityEnterView.U, ((qzc) obj2).id, mp0.d(mp0.c(1, (List) obj)), null);
                w45Var.W0(z);
                w45Var.show();
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                d21 d21Var = (d21) obj3;
                int[] iArr = (int[]) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                if (d21Var != null) {
                    d21Var.b();
                }
                if (l != null) {
                    tLObject = gj7.w1(launchActivity.S).f2(l.longValue());
                }
                if (tLObject == null) {
                    e R = LaunchActivity.R();
                    if (R != null && (R instanceof yv1)) {
                        ((yv1) R).ec();
                        return;
                    }
                    return;
                }
                w45 w45Var2 = new w45(launchActivity, iArr[0], l.longValue(), null, null);
                if (z) {
                    w45Var2.o2 = true;
                    w45Var2.S1.O(false);
                }
                w45Var2.show();
                return;
            case 2:
                fe8 fe8Var = (fe8) obj4;
                id9 id9Var = (id9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                bf8 bf8Var = fe8Var.a;
                if (z && id9Var.f != null) {
                    try {
                        bf8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ed9Var = new ed9(view.getContext(), null, bf8Var.J1, null, view, bf8Var.getMeasuredWidth() / 2.0f, bf8Var.getMeasuredHeight() / 2.0f, id9Var, bf8Var.g2, 0, true);
                } else {
                    ed9Var = new ed9(view.getContext(), null, bf8Var.J1, null, view, bf8Var.getMeasuredWidth() / 2.0f, bf8Var.getMeasuredHeight() / 2.0f, id9Var, bf8Var.g2, 2, true);
                    id9Var = id9Var;
                }
                ed9.B = ed9Var;
                bd9 bd9Var = ed9Var.i;
                bd9Var.setTag(2131296593, 1);
                bf8Var.addView(bd9Var);
                af8 af8Var = bf8Var.s1;
                ed9Var.s = true;
                ed9Var.y = System.currentTimeMillis();
                String str2 = id9Var.f;
                int i3 = bf8Var.g2;
                if (str2 != null) {
                    document = sy6.e0(i3).W(id9Var.f);
                    tfa a = tfa.a(bf8Var.f1, id9Var.f);
                    a.H = af8Var.a;
                    a.S = l2.longValue();
                    vfa.B(bf8Var.g2).q0(a);
                } else {
                    TLRPC.Document e = cn.e(i3, id9Var.g);
                    String W = xa7.W(e, null, null);
                    if (W == null) {
                        if (bf8Var.J1.getReactionsWindow() != null) {
                            bf8Var.J1.getReactionsWindow().e();
                        }
                        bf8Var.c0();
                        return;
                    }
                    tfa a2 = tfa.a(bf8Var.f1, W);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = id9Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = W.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = af8Var.a;
                    a2.S = l2.longValue();
                    vfa.B(bf8Var.g2).q0(a2);
                    document = e;
                }
                if (l2.longValue() <= 0) {
                    n41 r = new u41(bf8Var.G0, bf8Var.f0).r(document, ki6.M0(2131745953, null), ki6.M0(2131742998, null), new su7(fe8Var, (byte) 25));
                    r.j = 5000;
                    r.j();
                }
                if (bf8Var.J1.getReactionsWindow() != null) {
                    bf8Var.J1.getReactionsWindow().e();
                }
                bf8Var.c0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                x73 x73Var = (x73) obj2;
                bf8 bf8Var2 = ((we8) obj4).x;
                ie8 ie8Var = bf8Var2.G0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i4 = 2131623990;
                    if (bf8Var2.g1) {
                        u41 u41Var2 = new u41(ie8Var, x73Var);
                        if (z) {
                            M0 = ki6.M0(2131744032, null);
                        } else {
                            i4 = 2131623980;
                            M0 = ki6.M0(2131744180, null);
                        }
                        u41Var2.Q(i4, 36, M0).j();
                        return;
                    } else if (z) {
                        new u41(ie8Var, x73Var).I(2131623990, ki6.M0(2131744034, null), ki6.M0(2131744033, null)).j();
                        return;
                    } else {
                        u41Var = new u41(ie8Var, x73Var);
                        i2 = 2131743904;
                    }
                } else {
                    u41Var = new u41(ie8Var, x73Var);
                    i = 2131624012;
                    i2 = 2131743328;
                }
                du2.v(null, i2, u41Var, i, 36);
                return;
        }
    }

    public xw1(we8 we8Var, TL_stories.StoryItem storyItem, boolean z, x73 x73Var) {
        this.a = (byte) 3;
        this.c = we8Var;
        this.d = storyItem;
        this.b = z;
        this.e = x73Var;
    }

    public xw1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
