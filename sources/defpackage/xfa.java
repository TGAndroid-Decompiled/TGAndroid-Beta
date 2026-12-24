package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public class xfa extends sz0 implements tw7, k05 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public h05 U1;
    public final t25 V1;
    public final String W1;
    public final Runnable X1;
    public final rfa Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final ub2 b2;
    public final TLRPC.MessageAction c2;
    public final fc7 d2;
    public final LinearLayout e2;
    public final l61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final sfa k2;
    public jmc l2;
    public int m2;
    public final gp2[] n2;
    public boolean o2;
    public final u55 p2;

    public xfa(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.t25 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xfa.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, t25, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.P1, 0, true, new mfa(this, (byte) 0), this.H0);
        this.l2 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.O1) {
            i = 2131749838;
        } else {
            i = 2131749844;
        }
        return wi6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities U0() {
        if (pk7.u1(this.P1).O1(this.Q1) > 0) {
            return null;
        }
        TLRPC.MessageAction messageAction = this.c2;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            return ((TLRPC.TL_messageActionStarGift) messageAction).message;
        }
        if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
            return ((TLRPC.TL_messageActionGiftCode) messageAction).message;
        }
        if (!(messageAction instanceof TLRPC.TL_messageActionGiftPremium)) {
            return null;
        }
        return ((TLRPC.TL_messageActionGiftPremium) messageAction).message;
    }

    public j41 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return j41.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.P1;
        pk7 u1 = pk7.u1(i);
        long j = this.Q1;
        TLRPC.UserFull a2 = u1.a2(j);
        TLObject d2 = pk7.u1(i).d2(j);
        int i2 = 0;
        if (a2 != null && (d2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) d2;
            user.premium = true;
            pk7.u1(i).l4(user, true, false);
            xw7.f(i).k(xw7.G0, Long.valueOf(user.id), a2);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            tr5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            zv1 zv1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof zv1) {
                    zv1Var = (zv1) eVar2;
                    if (zv1Var.a() != j) {
                        eVar2.removeSelfFromStack();
                    }
                } else if (eVar2 instanceof ProfileActivity) {
                    if (z && parentLayout.getLastFragment() == eVar2) {
                        eVar2.finishFragment();
                    } else {
                        eVar2.removeSelfFromStack();
                    }
                }
            }
            if (zv1Var == null || zv1Var.a() != j) {
                ((ActionBarLayout) parentLayout).S(new zv1(j47.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        h05 h05Var = this.U1;
        int i = this.P1;
        l61 l61Var = this.f2;
        if (h05Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            h05 h05Var2 = this.U1;
            if (g) {
                int i2 = h05Var2.d.auction_start_date - currentTime;
                l61Var.i(wi6.M0(2131750254, null), z, true);
                l61Var.g(wi6.a0(null, null, 2131750249, wi6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = h05Var2.f;
            if (tL_starGiftAuctionState != null) {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                l61Var.i(wi6.M0(2131750259, null), z, true);
                l61Var.g(wi6.a0(null, null, 2131750235, wi6.c0(i3)), z);
                return;
            }
            l61Var.i(wi6.M0(2131750259, null), z, true);
            l61Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.T1;
        gp2[] gp2VarArr = this.n2;
        if (starGift != null) {
            long j2 = a9b.v(i, false).m().amount;
            long j3 = starGift.stars;
            long j4 = 0;
            if (this.i2) {
                j = starGift.upgrade_stars;
            } else {
                j = 0;
            }
            long j5 = j3 + j;
            if (!TextUtils.isEmpty(this.k2.getText())) {
                j4 = this.a2;
            }
            long j6 = j5 + j4;
            if (this.O1) {
                str = "Gift2SendSelf";
            } else {
                str = "Gift2Send";
            }
            l61Var.i(fbb.a1(false, wi6.H(',', str, (int) j6), gp2VarArr), z, true);
            if (a9b.v(i, false).e && j6 > j2) {
                l61Var.g(wi6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                l61Var.g(null, z);
                return;
            }
        }
        t25 t25Var = this.V1;
        if (t25Var != null) {
            if (this.j2) {
                l61Var.i(fbb.V0(wi6.a0(null, null, 2131749894, wi6.E(t25Var.g(), ',')), 1.0f, gp2VarArr), z, true);
                gp2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                l61Var.i(new SpannableStringBuilder(wi6.a0(null, null, 2131749895, t25Var.c())), z, true);
            }
            l61Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.E3) {
            X0(true);
            jmc jmcVar = this.l2;
            if (jmcVar != null && this.V1 != null) {
                jmcVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        sfa sfaVar = this.k2;
        int emojiPadding = sfaVar.b.getEmojiPadding();
        nw3 nw3Var = sfaVar.b;
        if (emojiPadding > 0) {
            nw3Var.m(true);
        } else if (nw3Var.w) {
            nw3Var.l();
        } else {
            nw3Var.u();
            if (this.U1 != null) {
                l05.c(this.P1).n(this.U1.b, this);
            }
            this.o2 = true;
            super.dismiss();
        }
    }

    @Override
    public final void i0() {
        this.j1.e0();
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.e2;
            if (linearLayout != null) {
                int u0 = p0c.u0(p0c.b5, this.H0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != u0) {
                        colorDrawable.setColor(u0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(u0);
                    int i = this.s0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            u55 u55Var = this.p2;
            if (u55Var != null) {
                u55Var.a(p0c.u0(p0c.b5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.P1).b(this, xw7.E3);
    }

    @Override
    public final void onBackPressed() {
        sfa sfaVar = this.k2;
        int emojiPadding = sfaVar.b.getEmojiPadding();
        nw3 nw3Var = sfaVar.b;
        if (emojiPadding > 0) {
            nw3Var.m(true);
        } else if (nw3Var.w) {
            nw3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.P1).n(this, xw7.E3);
    }

    @Override
    public final void q(h05 h05Var) {
        this.U1 = h05Var;
    }

    @Override
    public final void show() {
        sfa sfaVar = this.k2;
        if (sfaVar != null) {
            sfaVar.b.v();
        }
        super.show();
    }
}
