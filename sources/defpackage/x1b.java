package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class x1b extends nz0 implements kp7 {
    public final long S1;
    public final ds0 T1;
    public final FrameLayout U1;
    public final xk4 V1;
    public Runnable W1;
    public final TLRPC.InputPeer X1;
    public final boolean Y1;
    public ncc Z1;
    public boolean a2;

    public x1b(Context context, wqb wqbVar, long j, int i, String str, Runnable runnable, long j2) {
        super(context, null, false, false, wqbVar);
        TLRPC.InputPeer k1;
        boolean z;
        String str2;
        String str3;
        this.u1 = 0.2f;
        this.W1 = runnable;
        if (j2 == 0) {
            k1 = null;
        } else {
            k1 = ye7.t1(this.a).k1(j2);
        }
        this.X1 = k1;
        e0b v = e0b.v(this.a, false);
        if (k1 != null && ye7.t1(v.a).m4.t0.f) {
            z = dj0.h().j();
        } else {
            z = true;
        }
        this.Y1 = z;
        J();
        u99 u99Var = this.n1;
        int i2 = this.u0;
        u99Var.setPadding(i2, 0, i2, 0);
        this.n1.setOnItemClickListener(new u59(this, (byte) 14));
        this.n1.t1();
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.n1.setItemAnimator(hd3Var);
        u0(brb.i5);
        this.S1 = j;
        ds0 ds0Var = new ds0(this.a, wqbVar, context);
        TextView textView = (TextView) ds0Var.e;
        this.T1 = ds0Var;
        ((TextView) ds0Var.b).setText(nd6.G((int) Math.max(0L, j - e0b.v(this.a, false).m().amount), "StarsNeededTitle", new Object[0]));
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
                        String N0 = nd6.N0(str3);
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
            String a0 = nd6.a0(str2, null, 0, str);
            a0 = a0.startsWith("LOC_ERR") ? null : a0;
            textView.setText(hm.S2(a0 == null ? nd6.N0(str2) : a0));
            textView.setMaxWidth(ei5.a(textView.getText(), textView.getPaint()));
        }
        this.o1.setTitle(K0());
        FrameLayout frameLayout = new FrameLayout(context);
        this.U1 = frameLayout;
        n86 n86Var = new n86(context, wqbVar);
        frameLayout.setPadding(0, hm.L(11.0f), 0, hm.L(11.0f));
        n86Var.setTextSize(1, 12.0f);
        asb.X(n86Var, brb.B6, wqbVar);
        asb.G(n86Var, brb.Xc, wqbVar);
        if (z) {
            n86Var.setText(hm.N2(nd6.M0(2131744592, null), -1, 0, new mma(this, (byte) 16), null));
        } else {
            n86Var.setText(hm.S2(nd6.M0(2131744674, null)));
        }
        n86Var.setGravity(17);
        n86Var.setMaxWidth(ei5.a(n86Var.getText(), n86Var.getPaint()));
        frameLayout.addView(n86Var, dve.e(-2, -1, 17));
        asb.h(brb.h5, wqbVar, frameLayout);
        xk4 xk4Var = new xk4(getContext());
        this.V1 = xk4Var;
        this.b.addView(xk4Var, dve.c(-1.0f, -1));
        ncc nccVar = this.Z1;
        if (nccVar != null) {
            nccVar.O(false);
        }
    }

    @Override
    public final void H() {
        super.H();
        op7.f(this.a).n(this, op7.w3);
        op7.f(this.a).n(this, op7.z3);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(this.n1, getContext(), this.a, 0, true, new tl8(this, (byte) 26), this.J0);
        this.Z1 = nccVar;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        ds0 ds0Var = this.T1;
        if (ds0Var == null) {
            return null;
        }
        return ((TextView) ds0Var.b).getText();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        Runnable runnable;
        if (i == op7.w3 || i == op7.z3) {
            ncc nccVar = this.Z1;
            if (nccVar != null) {
                nccVar.O(true);
            }
            long j = e0b.v(this.a, false).m().amount;
            long j2 = this.S1;
            ((TextView) this.T1.b).setText(nd6.H(',', "StarsNeededTitle", (int) (j2 - j)));
            jz0 jz0Var = this.o1;
            if (jz0Var != null) {
                jz0Var.setTitle(K0());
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
        ds0 ds0Var = this.T1;
        if (ds0Var != null) {
            ((ku4) ds0Var.c).setPaused(true);
        }
    }

    @Override
    public final void show() {
        ns1 ns1Var;
        if (!this.Y1) {
            ht2.v(null, 2131747092, new d41(o21.a(getContext()), this.J0), 2131624221, 36);
        } else if (e0b.v(this.a, false).m().amount >= this.S1) {
            Runnable runnable = this.W1;
            if (runnable != null) {
                runnable.run();
                this.W1 = null;
            }
        } else {
            e Q = LaunchActivity.Q();
            if (Q instanceof zv1) {
                zv1 zv1Var = (zv1) Q;
                if (zv1Var.Y7() && (ns1Var = zv1Var.a0) != null) {
                    ns1Var.U();
                }
            }
            super.show();
            op7.f(this.a).b(this, op7.w3);
            op7.f(this.a).b(this, op7.z3);
        }
    }
}
