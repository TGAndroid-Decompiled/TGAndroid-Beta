package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yu8 extends hu8 {
    public final ArrayList H2;

    public yu8(e eVar, int i, ArrayList arrayList, cyb cybVar) {
        super(eVar, i, null, null, null, cybVar);
        ArrayList arrayList2 = new ArrayList();
        this.H2 = arrayList2;
        arrayList2.addAll(arrayList);
        a1();
        this.R0 = false;
        this.t0 = false;
        this.r0 = 0;
        p8 p8Var = new p8(getContext(), this.H0);
        p8Var.setOnClickListener(new su8(this, (byte) 1));
        p8Var.setCloseStyle(true);
        this.b.addView(p8Var, l3f.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        gg9 gg9Var = this.j1;
        int i2 = this.s0;
        gg9Var.setPadding(i2, 0, i2, bm.M(64.0f));
        Context context = getContext();
        int i3 = xu8.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, l3f.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            xu8 xu8Var = new xu8(context, 47.0f);
            xu8Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            ad0 ad0Var = xu8Var.e;
            ad0Var.q(user);
            xu8Var.a.g(user, ad0Var);
            frameLayout2.addView(xu8Var, 0, l3f.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, l3f.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                xu8 xu8Var2 = new xu8(context, 41.5f);
                ad0 ad0Var2 = xu8Var2.e;
                ad0Var2.q(user2);
                xu8Var2.a.g(user2, ad0Var2);
                frameLayout2.addView(xu8Var2, 0, l3f.e(83, 83, 17));
                xu8Var2.setTranslationX(bm.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    wu8 wu8Var = xu8Var2.b;
                    wu8Var.setAlpha(1.0f);
                    wu8Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * bm.M(14.5f));
        }
        this.s2 = frameLayout;
        G();
    }

    public static void b1(ArrayList arrayList) {
        e Q = LaunchActivity.Q();
        if (Q == null) {
            return;
        }
        yu8 yu8Var = new yu8(Q, ilc.t0, arrayList, Q.getResourceProvider());
        yu8Var.A2 = true;
        yu8Var.B2 = true;
        yu8Var.show();
    }

    @Override
    public final void T0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new sj((byte) 11));
            view.setClipToOutline(true);
            izb.h(gyb.U6, this.H0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -bm.M(6.0f);
        }
    }

    @Override
    public final void U0(uyb uybVar) {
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
        uybVar.addView(view, l3f.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void Z0(boolean z) {
        String a0;
        this.F2[0].setTextSize(1, 20.0f);
        this.G2.setPadding(bm.M(30.0f), 0, bm.M(30.0f), 0);
        this.G2.setLineSpacing(bm.M(2.0f), 1.0f);
        id6 id6Var = this.F2[0];
        ArrayList arrayList = this.H2;
        id6Var.setText(ki6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = bm.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = bm.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = ki6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", ki6.a0("GiftPremiumUsersThree", null, 2131749405, wlc.k((TLRPC.User) arrayList.get(0), true), wlc.k((TLRPC.User) arrayList.get(1), true), wlc.k((TLRPC.User) arrayList.get(2), true)));
                } else {
                    a0 = ki6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749409, ki6.a0("GiftPremiumUsersThree", null, 2131749405, wlc.k((TLRPC.User) arrayList.get(0), true), wlc.k((TLRPC.User) arrayList.get(1), true), wlc.k((TLRPC.User) arrayList.get(2), true)));
                }
            } else {
                a0 = ki6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749409, ki6.a0("GiftPremiumUsersTwo", null, 2131749404, wlc.k((TLRPC.User) arrayList.get(0), true), wlc.k((TLRPC.User) arrayList.get(1), true)));
            }
        } else {
            a0 = ki6.a0(null, null, 2131749409, ki6.a0(null, null, 2131749411, wlc.k((TLRPC.User) arrayList.get(0), true)));
        }
        this.G2.setText(bm.V2(a0));
        this.G2.append("\n");
        this.G2.append("\n");
        int size2 = arrayList.size();
        id6 id6Var2 = this.G2;
        if (size2 == 1) {
            id6Var2.append(bm.V2(ki6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749424, wlc.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            id6Var2.append(bm.V2(ki6.M0(2131749425, "GiftPremiumGiftsSentStatus")));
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
