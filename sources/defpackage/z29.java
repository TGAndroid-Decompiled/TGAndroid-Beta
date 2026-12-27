package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class z29 extends j29 {
    public final ArrayList K2;

    public z29(e eVar, int i, ArrayList arrayList, krd krdVar) {
        super(eVar, i, null, null, null, krdVar);
        ArrayList arrayList2 = new ArrayList();
        this.K2 = arrayList2;
        arrayList2.addAll(arrayList);
        b1();
        this.U0 = false;
        this.w0 = false;
        this.u0 = 0;
        p8 p8Var = new p8(getContext(), this.K0);
        p8Var.setOnClickListener(new pz8(this, (byte) 4));
        p8Var.setCloseStyle(true);
        this.b.addView(p8Var, tzg.d(-1, 64.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        oo9 oo9Var = this.m1;
        int i2 = this.v0;
        oo9Var.setPadding(i2, 0, i2, an.M(64.0f));
        Context context = getContext();
        int i3 = y29.f;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        if (arrayList2.size() == 1) {
            frameLayout.addView(frameLayout2, tzg.d(-1, 94.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            y29 y29Var = new y29(context, 47.0f);
            y29Var.d = false;
            TLRPC.User user = (TLRPC.User) arrayList2.get(0);
            je0 je0Var = y29Var.e;
            je0Var.q(user);
            y29Var.a.g(user, je0Var);
            frameLayout2.addView(y29Var, 0, tzg.e(94, 94, 17));
        } else {
            frameLayout.addView(frameLayout2, tzg.d(-1, 83.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            int i4 = 0;
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                TLRPC.User user2 = (TLRPC.User) arrayList2.get(i5);
                y29 y29Var2 = new y29(context, 41.5f);
                je0 je0Var2 = y29Var2.e;
                je0Var2.q(user2);
                y29Var2.a.g(user2, je0Var2);
                frameLayout2.addView(y29Var2, 0, tzg.e(83, 83, 17));
                y29Var2.setTranslationX(an.M(29.0f) * (-i5));
                if (i5 == 0 && arrayList2.size() > 3) {
                    x29 x29Var = y29Var2.b;
                    x29Var.setAlpha(1.0f);
                    x29Var.b = arrayList2.size() - 3;
                }
                i4++;
                if (i5 == 2) {
                    break;
                }
            }
            frameLayout.setTranslationX((i4 - 1) * an.M(14.5f));
        }
        this.v2 = frameLayout;
        D();
    }

    public static void c1(ArrayList arrayList) {
        e R = LaunchActivity.R();
        if (R == null) {
            return;
        }
        z29 z29Var = new z29(R, mfe.w0, arrayList, R.getResourceProvider());
        z29Var.D2 = true;
        z29Var.E2 = true;
        z29Var.show();
    }

    @Override
    public final void U0(int i, View view) {
        if (i == 0) {
            view.setOutlineProvider(new sk((byte) 9));
            view.setClipToOutline(true);
            qsd.h(ord.U6, this.K0, view);
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = -an.M(6.0f);
        }
    }

    @Override
    public final void V0(csd csdVar) {
        int i;
        float f;
        float f2;
        View view = this.v2;
        ArrayList arrayList = this.K2;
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
        csdVar.addView(view, tzg.k(0.0f, f3, 0.0f, f2, -1, i2));
    }

    @Override
    public final void a1(boolean z) {
        String a0;
        this.I2[0].setTextSize(1, 20.0f);
        this.J2.setPadding(an.M(30.0f), 0, an.M(30.0f), 0);
        this.J2.setLineSpacing(an.M(2.0f), 1.0f);
        pj6 pj6Var = this.I2[0];
        ArrayList arrayList = this.K2;
        pj6Var.setText(qo6.J0(arrayList.size(), "GiftPremiumGiftsSent"));
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).bottomMargin = an.M(16.0f);
        ((ViewGroup.MarginLayoutParams) this.J2.getLayoutParams()).topMargin = an.M(4.0f);
        int size = arrayList.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    a0 = qo6.G(arrayList.size() - 3, "GiftPremiumUsersPurchasedMany", qo6.a0("GiftPremiumUsersThree", null, 2131749338, zfe.k((TLRPC.User) arrayList.get(0), true), zfe.k((TLRPC.User) arrayList.get(1), true), zfe.k((TLRPC.User) arrayList.get(2), true)));
                } else {
                    a0 = qo6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749342, qo6.a0("GiftPremiumUsersThree", null, 2131749338, zfe.k((TLRPC.User) arrayList.get(0), true), zfe.k((TLRPC.User) arrayList.get(1), true), zfe.k((TLRPC.User) arrayList.get(2), true)));
                }
            } else {
                a0 = qo6.a0("GiftPremiumUsersPurchasedManyZero", null, 2131749342, qo6.a0("GiftPremiumUsersTwo", null, 2131749337, zfe.k((TLRPC.User) arrayList.get(0), true), zfe.k((TLRPC.User) arrayList.get(1), true)));
            }
        } else {
            a0 = qo6.a0(null, null, 2131749342, qo6.a0(null, null, 2131749344, zfe.k((TLRPC.User) arrayList.get(0), true)));
        }
        this.J2.setText(an.X2(a0));
        this.J2.append("\n");
        this.J2.append("\n");
        int size2 = arrayList.size();
        pj6 pj6Var2 = this.J2;
        if (size2 == 1) {
            pj6Var2.append(an.X2(qo6.a0("GiftPremiumGiftsSentStatusForUser", null, 2131749357, zfe.k((TLRPC.User) arrayList.get(0), true))));
        } else {
            pj6Var2.append(an.X2(qo6.M0(2131749358, "GiftPremiumGiftsSentStatus")));
        }
    }

    @Override
    public final void b1() {
        this.Z1 = 1;
        this.a2 = 0;
        this.d2 = 1;
        int size = this.R1.size();
        int i = 1 + size;
        this.e2 = i;
        this.Z1 = size + 2;
        this.h2 = i;
    }
}
