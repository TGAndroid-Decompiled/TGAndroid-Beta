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
public final class xw1 implements cqc {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xw1(zf8 zf8Var, boolean z, vf9 vf9Var, View view) {
        this.a = (byte) 2;
        this.c = zf8Var;
        this.b = z;
        this.d = vf9Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        rf9 rf9Var;
        TLRPC.Document document;
        j41 j41Var;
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
                int i3 = ChatActivityEnterView.V7;
                ((de) obj3).dismiss();
                a45 a45Var = new a45(chatActivityEnterView.getContext(), chatActivityEnterView.R, ((TLRPC.User) obj2).id, vo0.d(vo0.c(1, (List) obj)), null);
                a45Var.W0(z);
                a45Var.show();
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                r11 r11Var = (r11) obj3;
                int[] iArr = (int[]) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.G1;
                if (r11Var != null) {
                    r11Var.b();
                }
                if (l != null) {
                    tLObject = pk7.u1(launchActivity.P).d2(l.longValue());
                }
                if (tLObject == null) {
                    e R = LaunchActivity.R();
                    if (R != null && (R instanceof zv1)) {
                        ((zv1) R).Sb();
                        return;
                    }
                    return;
                }
                a45 a45Var2 = new a45(launchActivity, iArr[0], l.longValue(), null, null);
                if (z) {
                    a45Var2.l2 = true;
                    a45Var2.P1.O(false);
                }
                a45Var2.show();
                return;
            case 2:
                zf8 zf8Var = (zf8) obj4;
                vf9 vf9Var = (vf9) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                vg8 vg8Var = zf8Var.a;
                if (z && vf9Var.f != null) {
                    try {
                        vg8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    rf9Var = new rf9(view.getContext(), null, vg8Var.G1, null, view, vg8Var.getMeasuredWidth() / 2.0f, vg8Var.getMeasuredHeight() / 2.0f, vf9Var, vg8Var.d2, 0, true);
                } else {
                    rf9Var = new rf9(view.getContext(), null, vg8Var.G1, null, view, vg8Var.getMeasuredWidth() / 2.0f, vg8Var.getMeasuredHeight() / 2.0f, vf9Var, vg8Var.d2, 2, true);
                    vf9Var = vf9Var;
                }
                rf9.B = rf9Var;
                of9 of9Var = rf9Var.i;
                of9Var.setTag(2131296593, 1);
                vg8Var.addView(of9Var);
                ug8 ug8Var = vg8Var.p1;
                rf9Var.s = true;
                rf9Var.y = System.currentTimeMillis();
                String str2 = vf9Var.f;
                int i4 = vg8Var.d2;
                if (str2 != null) {
                    document = uz6.e0(i4).W(vf9Var.f);
                    nia a = nia.a(vg8Var.c1, vf9Var.f);
                    a.H = ug8Var.a;
                    a.S = l2.longValue();
                    pia.B(vg8Var.d2).q0(a);
                } else {
                    TLRPC.Document e = qm.e(i4, vf9Var.g);
                    String W = fc7.W(e, null, null);
                    if (W == null) {
                        if (vg8Var.G1.getReactionsWindow() != null) {
                            vg8Var.G1.getReactionsWindow().e();
                        }
                        vg8Var.c0();
                        return;
                    }
                    nia a2 = nia.a(vg8Var.c1, W);
                    a2.w = new ArrayList();
                    TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                    tL_messageEntityCustomEmoji.document_id = vf9Var.g;
                    tL_messageEntityCustomEmoji.offset = 0;
                    tL_messageEntityCustomEmoji.length = W.length();
                    a2.w.add(tL_messageEntityCustomEmoji);
                    a2.H = ug8Var.a;
                    a2.S = l2.longValue();
                    pia.B(vg8Var.d2).q0(a2);
                    document = e;
                }
                if (l2.longValue() <= 0) {
                    b41 r = new j41(vg8Var.D0, vg8Var.c0).r(document, wi6.M0(2131745981, null), wi6.M0(2131743026, null), new a58(zf8Var, (byte) 15));
                    r.j = 5000;
                    r.j();
                }
                if (vg8Var.G1.getReactionsWindow() != null) {
                    vg8Var.G1.getReactionsWindow().e();
                }
                vg8Var.c0();
                return;
            default:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj3;
                n83 n83Var = (n83) obj2;
                vg8 vg8Var2 = ((qg8) obj4).x;
                cg8 cg8Var = vg8Var2.D0;
                if (((Boolean) obj).booleanValue()) {
                    storyItem.pinned = z;
                    i = 2131623980;
                    int i5 = 2131623990;
                    if (vg8Var2.d1) {
                        j41 j41Var2 = new j41(cg8Var, n83Var);
                        if (z) {
                            M0 = wi6.M0(2131744060, null);
                        } else {
                            i5 = 2131623980;
                            M0 = wi6.M0(2131744208, null);
                        }
                        j41Var2.Q(i5, 36, M0).j();
                        return;
                    } else if (z) {
                        new j41(cg8Var, n83Var).I(2131623990, wi6.M0(2131744062, null), wi6.M0(2131744061, null)).j();
                        return;
                    } else {
                        j41Var = new j41(cg8Var, n83Var);
                        i2 = 2131743932;
                    }
                } else {
                    j41Var = new j41(cg8Var, n83Var);
                    i = 2131624012;
                    i2 = 2131743356;
                }
                xu2.u(null, i2, j41Var, i, 36);
                return;
        }
    }

    public xw1(qg8 qg8Var, TL_stories.StoryItem storyItem, boolean z, n83 n83Var) {
        this.a = (byte) 3;
        this.c = qg8Var;
        this.d = storyItem;
        this.b = z;
        this.e = n83Var;
    }

    public xw1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
