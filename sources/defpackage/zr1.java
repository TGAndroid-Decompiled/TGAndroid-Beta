package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class zr1 implements Runnable {
    public final byte a;
    public final wx1 b;

    public zr1(wx1 wx1Var, byte b) {
        this.a = b;
        this.b = wx1Var;
    }

    @Override
    public final void run() {
        ju1 ju1Var;
        dg2 dg2Var;
        qh7 primaryMessageObject;
        TLRPC.Message message;
        byte b = this.a;
        dg2 dg2Var2 = null;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.h6 = null;
                if (wx1Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wx1Var.Ma, wx1Var.getParentActivity());
                    boolean T = fh2.T(wx1Var.e);
                    ef efVar = alertDialog$Builder.a;
                    if (T && !wx1Var.e.megagroup) {
                        efVar.X = uo6.M0(2131748727, null);
                        efVar.V = uo6.M0(2131748726, null);
                    } else {
                        efVar.X = uo6.M0(2131748725, null);
                        efVar.V = uo6.M0(2131748724, null);
                    }
                    alertDialog$Builder.j(uo6.M0(2131748723, null), new fo1(wx1Var, (byte) 5));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), new fo1(wx1Var, (byte) 6));
                    wx1Var.showDialog(efVar);
                    return;
                }
                return;
            case 1:
                wx1Var.q5();
                return;
            case 2:
                wx1Var.c5();
                return;
            case 3:
                if (!e.hasSheets(wx1Var) && (ju1Var = wx1Var.e0) != null) {
                    ju1Var.setFieldFocused(true);
                    wx1Var.e0.u1();
                    return;
                }
                return;
            case 4:
                wx1Var.Sd();
                wx1Var.T7();
                cn.e0(wx1Var.E0, new go1(wx1Var, (byte) 5));
                wx1Var.M5();
                au1 au1Var = wx1Var.q3;
                if (au1Var != null) {
                    au1Var.setTranslationX(wx1Var.u7() / 2.0f);
                }
                zt1 zt1Var = wx1Var.r3;
                if (zt1Var != null) {
                    zt1Var.setTranslationX(wx1Var.u7() / 2.0f);
                }
                FrameLayout frameLayout = wx1Var.j1;
                if (frameLayout != null) {
                    frameLayout.setTranslationX(wx1Var.u7() / 2.0f);
                }
                wx1Var.k5();
                wx1Var.L5();
                return;
            case 5:
                mhc m0 = mhc.m0(-wx1Var.p6, 0L);
                m0.H = wx1Var;
                wx1Var.presentFragment(m0);
                return;
            case 6:
                FrameLayout.LayoutParams e = eff.e(-1, -2, 87);
                e.bottomMargin = wx1Var.e0.getMeasuredHeight();
                wx1Var.q1.addView(wx1Var.R1, e);
                wx1Var.R1.setTranslationY(-cn.n);
                wx1Var.R1.q(0.0f, wx1Var.e0.getEmojiButton().getX() + cn.M(22.0f));
                wx1Var.R1.y();
                return;
            case 7:
                int i = wx1.Xd;
                wx1Var.r5();
                return;
            case 8:
                int i2 = wx1.Xd;
                if (wx1Var.S1 == null) {
                    for (int childCount = wx1Var.E0.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = wx1Var.E0.getChildAt(childCount);
                        if ((childAt instanceof dg2) && (primaryMessageObject = (dg2Var = (dg2) childAt).getPrimaryMessageObject()) != null && (message = primaryMessageObject.k) != null && message.via_business_bot_id != 0) {
                            dg2Var2 = dg2Var;
                        }
                    }
                    wx1Var.hc(dg2Var2);
                    return;
                }
                return;
            case 9:
                int i3 = wx1.Xd;
                wx1Var.pb();
                return;
            default:
                if (wx1Var.getParentLayout() != null) {
                    gjc.U0(wx1Var);
                    return;
                }
                return;
        }
    }
}
