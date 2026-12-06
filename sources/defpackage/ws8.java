package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ws8 extends gs8 {
    public final ArrayList H2;

    public ws8(e eVar, int i, ArrayList arrayList, nvb nvbVar) {
        super(eVar, i, null, null, null, nvbVar);
        ArrayList arrayList2 = new ArrayList();
        this.H2 = arrayList2;
        arrayList2.addAll(arrayList);
        a1();
        this.R0 = false;
        this.t0 = false;
        this.r0 = 0;
        p8 p8Var = new p8(getContext(), this.H0);
        p8Var.setOnClickListener(new os7(this, (byte) 28));
        p8Var.setCloseStyle(true);
        this.b.addView(p8Var, n0f.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        ce9 ce9Var = this.j1;
        int i2 = this.s0;
        ce9Var.setPadding(i2, 0, i2, ul.M(64.0f));
        Context context = getContext();
        int i3 = vs8.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, n0f.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            vs8 vs8Var = new vs8(context, 47.0f);
            vs8Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            uc0 uc0Var = vs8Var.e;
            uc0Var.q(user);
            vs8Var.a.g(user, uc0Var);
            frameLayout2.addView(vs8Var, 0, n0f.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, n0f.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                vs8 vs8Var2 = new vs8(context, 41.5f);
                uc0 uc0Var2 = vs8Var2.e;
                uc0Var2.q(user2);
                vs8Var2.a.g(user2, uc0Var2);
                frameLayout2.addView(vs8Var2, 0, n0f.e(83, 83, 17));
                vs8Var2.setTranslationX(ul.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    us8 us8Var = vs8Var2.b;
                    us8Var.setAlpha(1.0f);
                    us8Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * ul.M(14.5f));
        }
        this.s2 = frameLayout;
        F();
    }

    public static void b1(ArrayList arrayList) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        ws8 ws8Var = new ws8(Q, uic.t0, arrayList, Q.getResourceProvider());
        ws8Var.A2 = true;
        ws8Var.B2 = true;
        ws8Var.show();
    }

    @Override
    public final void T0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new mj((byte) 11));
            view.setClipToOutline(true);
            qwb.h(svb.a7, this.H0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -ul.M(6.0f);
        }
    }

    @Override
    public final void U0(gwb gwbVar) {
        int i;
        float f;
        float f2;
        View view = this.s2;
        ArrayList arrayList = this.H2;
        if (arrayList.size() == 1) {
            i = 94;
        } else {
            i = 83;
        }
        int i2 = i;
        if (arrayList.size() == 1) {
            f = 28.0f;
        } else {
            f = 34.0f;
        }
        float f3 = f;
        if (arrayList.size() == 1) {
            f2 = 9.0f;
        } else {
            f2 = 14.0f;
        }
        gwbVar.addView(view, n0f.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void Z0(boolean z) {
        String a0;
        this.F2[0].setTextSize(1, 20.0f);
        this.G2.setPadding(ul.M(30.0f), 0, ul.M(30.0f), 0);
        this.G2.setLineSpacing(ul.M(2.0f), 1.0f);
        db6 db6Var = this.F2[0];
        ArrayList arrayList = this.H2;
        db6Var.setText(fg6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = ul.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = ul.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = fg6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", fg6.a0("GiftPremiumUsersThree", null, 2131749431, ijc.k((TLRPC.User) arrayList.get(0), true), ijc.k((TLRPC.User) arrayList.get(1), true), ijc.k((TLRPC.User) arrayList.get(2), true)));
                } else {
                    a0 = fg6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749435, fg6.a0("GiftPremiumUsersThree", null, 2131749431, ijc.k((TLRPC.User) arrayList.get(0), true), ijc.k((TLRPC.User) arrayList.get(1), true), ijc.k((TLRPC.User) arrayList.get(2), true)));
                }
            } else {
                a0 = fg6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749435, fg6.a0("GiftPremiumUsersTwo", null, 2131749430, ijc.k((TLRPC.User) arrayList.get(0), true), ijc.k((TLRPC.User) arrayList.get(1), true)));
            }
        } else {
            a0 = fg6.a0(null, null, 2131749435, fg6.a0(null, null, 2131749437, ijc.k((TLRPC.User) arrayList.get(0), true)));
        }
        this.G2.setText(ul.U2(a0));
        this.G2.append("\n");
        this.G2.append("\n");
        int size2 = arrayList.size();
        db6 db6Var2 = this.G2;
        if (size2 == 1) {
            db6Var2.append(ul.U2(fg6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749450, ijc.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            db6Var2.append(ul.U2(fg6.M0(2131749451, "GiftPremiumGiftsSentStatus")));
        }
    }

    @Override
    public final void a1() {
        this.W1 = 1;
        this.X1 = 0;
        this.a2 = 1;
        int size = this.O1.size();
        int i = 1 + size;
        this.b2 = i;
        this.W1 = size + 2;
        this.e2 = i;
    }
}
