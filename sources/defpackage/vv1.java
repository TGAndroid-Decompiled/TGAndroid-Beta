package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
public final class vv1 implements yjf {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public vv1(bb8 bb8Var, boolean z, p99 p99Var, View view) {
        this.a = (byte) 2;
        this.c = bb8Var;
        this.b = z;
        this.d = p99Var;
        this.e = view;
    }

    @Override
    public final void a(Object obj) {
        l99 l99Var;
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
                float f = ChatActivityEnterView.s9;
                ((bf) obj3).dismiss();
                d25 d25Var = new d25(chatActivityEnterView.getContext(), chatActivityEnterView.U, ((s8d) obj2).id, fp0.d(fp0.c(1, (List) obj)), null);
                d25Var.W0(z);
                d25Var.show();
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                t11 t11Var = (t11) obj3;
                int[] iArr = (int[]) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                if (t11Var != null) {
                    t11Var.b();
                }
                if (l != null) {
                    tLObject = gg7.w1(launchActivity.S).f2(l.longValue());
                }
                if (tLObject == null) {
                    e R = LaunchActivity.R();
                    if (R != null && (R instanceof wu1)) {
                        ((wu1) R).gc();
                        return;
                    }
                    return;
                }
                d25 d25Var2 = new d25(launchActivity, iArr[0], l.longValue(), null, null);
                if (z) {
                    d25Var2.o2 = true;
                    d25Var2.S1.O(false);
                }
                d25Var2.show();
                return;
            case 2:
                bb8 bb8Var = (bb8) obj4;
                p99 p99Var = (p99) obj3;
                View view = (View) obj2;
                Long l2 = (Long) obj;
                xb8 xb8Var = bb8Var.a;
                if (z && p99Var.f != null) {
                    try {
                        xb8Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    l99Var = new l99(view.getContext(), null, xb8Var.J1, null, view, xb8Var.getMeasuredWidth() / 2.0f, xb8Var.getMeasuredHeight() / 2.0f, p99Var, xb8Var.g2, 0, true);
                } else {
                    l99Var = new l99(view.getContext(), null, xb8Var.J1, null, view, xb8Var.getMeasuredWidth() / 2.0f, xb8Var.getMeasuredHeight() / 2.0f, p99Var, xb8Var.g2, 2, true);
                    p99Var = p99Var;
                }
                l99.B = l99Var;
                i99 i99Var = l99Var.i;
                i99Var.setTag(2131296593, 1);
                xb8Var.addView(i99Var);
                wb8 wb8Var = xb8Var.s1;
                l99Var.s = true;
                l99Var.y = System.currentTimeMillis();
                String str2 = p99Var.f;
                int i3 = xb8Var.g2;
                if (str2 != null) {
                    document = cw6.e0(i3).W(p99Var.f);
                    fba a = fba.a(xb8Var.f1, p99Var.f);
                    a.H = wb8Var.a;
                    a.S = l2.longValue();
                    hba.B(xb8Var.g2).q0(a);
                } else {
                    TLRPC.Document e = en.e(i3, p99Var.g);
                    String W = z77.W(e, null, null);
                    if (W == null) {
                        if (xb8Var.J1.getReactionsWindow() != null) {
                            xb8Var.J1.getReactionsWindow().e();
                        }
                        xb8Var.c0();
                        return;
                    }
                    fba a2 = fba.a(xb8Var.f1, W);
                    a2.w = new ArrayList();
                    ?? tLObject2 = new TLObject();
                    tLObject2.document_id = p99Var.g;
                    tLObject2.offset = 0;
                    tLObject2.length = W.length();
                    a2.w.add(tLObject2);
                    a2.H = wb8Var.a;
                    a2.S = l2.longValue();
                    hba.B(xb8Var.g2).q0(a2);
                    document = e;
                }
                if (l2.longValue() <= 0) {
                    c41 r = new j41(xb8Var.G0, xb8Var.f0).r(document, rf6.M0(2131745920, null), rf6.M0(2131742961, null), new sr7(bb8Var, (byte) 24));
                    r.j = 5000;
                    r.j();
                }
                if (xb8Var.J1.getReactionsWindow() != null) {
                    xb8Var.J1.getReactionsWindow().e();
                }
                xb8Var.c0();
                return;
            default:
                e0d e0dVar = (e0d) obj3;
                j63 j63Var = (j63) obj2;
                xb8 xb8Var2 = ((sb8) obj4).x;
                eb8 eb8Var = xb8Var2.G0;
                if (((Boolean) obj).booleanValue()) {
                    e0dVar.pinned = z;
                    i = 2131623980;
                    int i4 = 2131623990;
                    if (xb8Var2.g1) {
                        j41 j41Var2 = new j41(eb8Var, j63Var);
                        if (z) {
                            M0 = rf6.M0(2131743996, null);
                        } else {
                            i4 = 2131623980;
                            M0 = rf6.M0(2131744145, null);
                        }
                        j41Var2.Q(i4, 36, M0).j();
                        return;
                    } else if (z) {
                        new j41(eb8Var, j63Var).I(2131623990, rf6.M0(2131743998, null), rf6.M0(2131743997, null)).j();
                        return;
                    } else {
                        j41Var = new j41(eb8Var, j63Var);
                        i2 = 2131743868;
                    }
                } else {
                    j41Var = new j41(eb8Var, j63Var);
                    i = 2131624012;
                    i2 = 2131743292;
                }
                os2.v(null, i2, j41Var, i, 36);
                return;
        }
    }

    public vv1(sb8 sb8Var, e0d e0dVar, boolean z, j63 j63Var) {
        this.a = (byte) 3;
        this.c = sb8Var;
        this.d = e0dVar;
        this.b = z;
        this.e = j63Var;
    }

    public vv1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }
}
