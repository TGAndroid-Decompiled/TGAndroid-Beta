package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class wu8 extends fu8 {
    public final ArrayList H2;

    public wu8(e eVar, int i, ArrayList arrayList, ayb aybVar) {
        super(eVar, i, null, null, null, aybVar);
        ArrayList arrayList2 = new ArrayList();
        this.H2 = arrayList2;
        arrayList2.addAll(arrayList);
        a1();
        this.R0 = false;
        this.t0 = false;
        this.r0 = 0;
        p8 p8Var = new p8(getContext(), this.H0);
        p8Var.setOnClickListener(new qu8(this, (byte) 1));
        p8Var.setCloseStyle(true);
        this.b.addView(p8Var, j3f.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        eg9 eg9Var = this.j1;
        int i2 = this.s0;
        eg9Var.setPadding(i2, 0, i2, bm.M(64.0f));
        Context context = getContext();
        int i3 = vu8.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, j3f.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            vu8 vu8Var = new vu8(context, 47.0f);
            vu8Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            ad0 ad0Var = vu8Var.e;
            ad0Var.q(user);
            vu8Var.a.g(user, ad0Var);
            frameLayout2.addView(vu8Var, 0, j3f.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, j3f.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                vu8 vu8Var2 = new vu8(context, 41.5f);
                ad0 ad0Var2 = vu8Var2.e;
                ad0Var2.q(user2);
                vu8Var2.a.g(user2, ad0Var2);
                frameLayout2.addView(vu8Var2, 0, j3f.e(83, 83, 17));
                vu8Var2.setTranslationX(bm.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    uu8 uu8Var = vu8Var2.b;
                    uu8Var.setAlpha(1.0f);
                    uu8Var.b = arrayList2.size() - 3;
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
        wu8 wu8Var = new wu8(Q, glc.t0, arrayList, Q.getResourceProvider());
        wu8Var.A2 = true;
        wu8Var.B2 = true;
        wu8Var.show();
    }

    @Override
    public final void T0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new sj((byte) 11));
            view.setClipToOutline(true);
            gzb.h(eyb.U6, this.H0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -bm.M(6.0f);
        }
    }

    @Override
    public final void U0(syb sybVar) {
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
        sybVar.addView(view, j3f.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void Z0(boolean z) {
        String a0;
        this.F2[0].setTextSize(1, 20.0f);
        this.G2.setPadding(bm.M(30.0f), 0, bm.M(30.0f), 0);
        this.G2.setLineSpacing(bm.M(2.0f), 1.0f);
        gd6 gd6Var = this.F2[0];
        ArrayList arrayList = this.H2;
        gd6Var.setText(ii6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).bottomMargin = bm.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.G2.getLayoutParams()).topMargin = bm.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = ii6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", ii6.a0("GiftPremiumUsersThree", null, 2131749405, tlc.k((TLRPC.User) arrayList.get(0), true), tlc.k((TLRPC.User) arrayList.get(1), true), tlc.k((TLRPC.User) arrayList.get(2), true)));
                } else {
                    a0 = ii6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749409, ii6.a0("GiftPremiumUsersThree", null, 2131749405, tlc.k((TLRPC.User) arrayList.get(0), true), tlc.k((TLRPC.User) arrayList.get(1), true), tlc.k((TLRPC.User) arrayList.get(2), true)));
                }
            } else {
                a0 = ii6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749409, ii6.a0("GiftPremiumUsersTwo", null, 2131749404, tlc.k((TLRPC.User) arrayList.get(0), true), tlc.k((TLRPC.User) arrayList.get(1), true)));
            }
        } else {
            a0 = ii6.a0(null, null, 2131749409, ii6.a0(null, null, 2131749411, tlc.k((TLRPC.User) arrayList.get(0), true)));
        }
        this.G2.setText(bm.V2(a0));
        this.G2.append("\n");
        this.G2.append("\n");
        int size2 = arrayList.size();
        gd6 gd6Var2 = this.G2;
        if (size2 == 1) {
            gd6Var2.append(bm.V2(ii6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749424, tlc.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            gd6Var2.append(bm.V2(ii6.M0(2131749425, "GiftPremiumGiftsSentStatus")));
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
