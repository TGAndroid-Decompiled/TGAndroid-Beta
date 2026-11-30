package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class x2b extends oy0 implements hq7 {
    public final long S1;
    public final dr0 T1;
    public final FrameLayout U1;
    public final uk4 V1;
    public Runnable W1;
    public final TLRPC.InputPeer X1;
    public final boolean Y1;
    public jdc Z1;
    public boolean a2;

    public x2b(Context context, trb trbVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, null, false, false, trbVar);
        TLRPC.InputPeer j1;
        boolean z;
        String str2;
        String str3;
        this.u1 = 0.2f;
        this.W1 = runnable;
        if (j2 == 0) {
            j1 = null;
        } else {
            j1 = ef7.s1(this.a).j1(j2);
        }
        this.X1 = j1;
        e1b v = e1b.v(this.a, false);
        if (j1 != null && ef7.s1(v.a).l4.t0.f) {
            z = di0.h().j();
        } else {
            z = true;
        }
        this.Y1 = z;
        J();
        ra9 ra9Var = this.n1;
        int i2 = this.u0;
        ra9Var.setPadding(i2, 0, i2, 0);
        this.n1.setOnItemClickListener(new h79(this, (byte) 13));
        this.n1.u1();
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.n1.setItemAnimator(lc3Var);
        u0(xrb.i5);
        this.S1 = j;
        dr0 dr0Var = new dr0(this.a, trbVar, context);
        TextView textView = (TextView) dr0Var.e;
        this.T1 = dr0Var;
        ((TextView) dr0Var.b).setText(xd6.G((int) Math.max(0L, j - e1b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
        if (i == 1) {
            str2 = "StarsNeededTextBuySubscription";
        } else {
            if (i != 2) {
                if (i == 7) {
                    str2 = "StarsNeededTextKeepBotSubscription";
                } else if (i == 8) {
                    str2 = "StarsNeededTextKeepBizSubscription";
                } else if (i != 3) {
                    if (i == 4) {
                        str2 = "StarsNeededTextLink";
                        if (str == null) {
                            str3 = "StarsNeededTextLink";
                        } else {
                            str3 = "StarsNeededTextLink_" + str.toLowerCase();
                        }
                        String N0 = xd6.N0(str3);
                        if ((N0.startsWith("LOC_ERR") ? null : N0) != null) {
                            str2 = str3;
                        }
                    } else if (i == 5) {
                        str2 = "StarsNeededTextReactions";
                    } else if (i == 6) {
                        str2 = "StarsNeededTextGift";
                    } else if (i == 12) {
                        str2 = "StarsNeededTextGiftChannel";
                    } else if (i == 13) {
                        str2 = "StarsNeededTextPrivateMessage";
                    } else if (i == 10) {
                        str2 = "StarsNeededTextGiftUpgrade";
                    } else if (i == 11) {
                        str2 = "StarsNeededTextGiftTransfer";
                    } else if (i == 9) {
                        str2 = "StarsNeededBizText";
                    } else if (i == 14) {
                        str2 = "StarsNeededTextGiftBuyResale";
                    } else if (i == 15) {
                        str2 = "StarsNeededTextSearch";
                    } else if (i == 16) {
                        str2 = "StarsNeededRemoveGiftDescription";
                    } else if (i == 17) {
                        str2 = "StarsNeededLiveComments";
                    } else {
                        str2 = "StarsNeededText";
                    }
                }
            }
            str2 = "StarsNeededTextKeepSubscription";
        }
        if (TextUtils.isEmpty(str2)) {
            textView.setText("");
        } else {
            String a0 = xd6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(hl.T2(a0 == null ? xd6.N0(str2) : a0));
            textView.setMaxWidth(ni5.a(textView.getText(), textView.getPaint()));
        }
        this.o1.setTitle(K0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        v86 v86Var = new v86(context, trbVar);
        frameLayout.setPadding(0, hl.M(11.0f), 0, hl.M(11.0f));
        v86Var.setTextSize(1, 12.0f);
        vsb.X(v86Var, xrb.B6, trbVar);
        vsb.G(v86Var, xrb.Xc, trbVar);
        if (z) {
            v86Var.setText(hl.O2(xd6.M0(2131744616, null), -1, 0, new lqa(this, (byte) 15), null));
        } else {
            v86Var.setText(hl.T2(xd6.M0(2131744698, null)));
        }
        v86Var.setGravity(17);
        v86Var.setMaxWidth(ni5.a(v86Var.getText(), v86Var.getPaint()));
        frameLayout.addView(v86Var, rwe.e(-2, -1, 17));
        vsb.h(xrb.h5, trbVar, frameLayout);
        uk4 uk4Var = new uk4(getContext());
        this.V1 = uk4Var;
        this.b.addView(uk4Var, rwe.c(-1.0f, -1));
        jdc jdcVar = this.Z1;
        if (jdcVar != null) {
            jdcVar.O(false);
        }
    }

    @Override
    public final void H() {
        super.H();
        lq7.f(this.a).n(this, lq7.w3);
        lq7.f(this.a).n(this, lq7.z3);
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(this.n1, getContext(), this.a, 0, true, new wl8(this, (byte) 27), this.J0);
        this.Z1 = jdcVar;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        dr0 dr0Var = this.T1;
        if (dr0Var == null) {
            return null;
        }
        return ((TextView) dr0Var.b).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == lq7.w3 || i == lq7.z3) {
            jdc jdcVar = this.Z1;
            if (jdcVar != null) {
                jdcVar.O(true);
            }
            long j = e1b.v(this.a, false).m().amount;
            long j2 = this.S1;
            ((TextView) this.T1.b).setText(xd6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            ky0 ky0Var = this.o1;
            if (ky0Var != null) {
                ky0Var.setTitle(K0());
            }
            if (j >= j2 && (runnable = this.W1) != null) {
                runnable.run();
                this.W1 = null;
                dismiss();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        dr0 dr0Var = this.T1;
        if (dr0Var != null) {
            ((ku4) dr0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        pr1 pr1Var;
        if (!this.Y1) {
            ls2.u(null, 2131747116, new e31(p11.a(getContext()), this.J0), 2131624223, 36);
        } else if (e1b.v(this.a, false).m().amount >= this.S1) {
            Runnable runnable = this.W1;
            if (runnable != null) {
                runnable.run();
                this.W1 = null;
            }
        } else {
            e Q = LaunchActivity.Q();
            if (Q instanceof cv1) {
                cv1 cv1Var = (cv1) Q;
                if (cv1Var.W7() && (pr1Var = cv1Var.a0) != null) {
                    pr1Var.U();
                }
            }
            super.show();
            lq7.f(this.a).b(this, lq7.w3);
            lq7.f(this.a).b(this, lq7.z3);
        }
    }
}
