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
public class yca extends wz0 implements zu7, pz4 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public mz4 U1;
    public final r15 V1;
    public final String W1;
    public final Runnable X1;
    public final sca Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final pm1 b2;
    public final TLRPC.MessageAction c2;
    public final pa7 d2;
    public final LinearLayout e2;
    public final l61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final tca k2;
    public bic l2;
    public int m2;
    public final wo2[] n2;
    public boolean o2;
    public final s45 p2;

    public yca(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.r15 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yca.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, r15, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(this.j1, getContext(), this.P1, 0, true, new nca(this, (byte) 0), this.H0);
        this.l2 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.O1) {
            i = 2131749878;
        } else {
            i = 2131749884;
        }
        return kh6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (xi7.s1(this.P1).M1(this.Q1) > 0) {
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

    public m41 U0() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return m41.b0(S);
    }

    public final void V0(boolean z) {
        int i = this.P1;
        xi7 s1 = xi7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = xi7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            xi7.s1(i).j4(user, true, false);
            dv7.f(i).k(dv7.G0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            jq5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            kw1 kw1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof kw1) {
                    kw1Var = (kw1) eVar2;
                    if (kw1Var.a() != j) {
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
            if (kw1Var == null || kw1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new kw1(j07.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        mz4 mz4Var = this.U1;
        int i = this.P1;
        l61 l61Var = this.f2;
        if (mz4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            mz4 mz4Var2 = this.U1;
            if (g) {
                int i2 = mz4Var2.d.auction_start_date - currentTime;
                l61Var.i(kh6.M0(2131750294, null), z, true);
                l61Var.g(kh6.a0(null, null, 2131750289, kh6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = mz4Var2.f;
            if (tL_starGiftAuctionState != null) {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                l61Var.i(kh6.M0(2131750299, null), z, true);
                l61Var.g(kh6.a0(null, null, 2131750275, kh6.c0(i3)), z);
                return;
            }
            l61Var.i(kh6.M0(2131750299, null), z, true);
            l61Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.T1;
        wo2[] wo2VarArr = this.n2;
        if (starGift != null) {
            long j2 = s5b.v(i, false).m().amount;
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
            l61Var.i(y7b.Z0(false, kh6.H(',', str, (int) j6), wo2VarArr), z, true);
            if (s5b.v(i, false).e && j6 > j2) {
                l61Var.g(kh6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                l61Var.g(null, z);
                return;
            }
        }
        r15 r15Var = this.V1;
        if (r15Var != null) {
            if (this.j2) {
                l61Var.i(y7b.U0(kh6.a0(null, null, 2131749934, kh6.E(r15Var.g(), ',')), 1.0f, wo2VarArr), z, true);
                wo2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                l61Var.i(new SpannableStringBuilder(kh6.a0(null, null, 2131749935, r15Var.c())), z, true);
            }
            l61Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.B3) {
            W0(true);
            bic bicVar = this.l2;
            if (bicVar != null && this.V1 != null) {
                bicVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        tca tcaVar = this.k2;
        int emojiPadding = tcaVar.b.getEmojiPadding();
        xv3 xv3Var = tcaVar.b;
        if (emojiPadding > 0) {
            xv3Var.m(true);
        } else if (xv3Var.w) {
            xv3Var.l();
        } else {
            xv3Var.u();
            if (this.U1 != null) {
                qz4.c(this.P1).n(this.U1.b, this);
            }
            this.o2 = true;
            super.dismiss();
        }
    }

    @Override
    public final void i0() {
        this.j1.c0();
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.e2;
            if (linearLayout != null) {
                int w0 = nwb.w0(nwb.h5, this.H0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != w0) {
                        colorDrawable.setColor(w0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(w0);
                    int i = this.s0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            s45 s45Var = this.p2;
            if (s45Var != null) {
                s45Var.a(nwb.w0(nwb.h5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.P1).b(this, dv7.B3);
    }

    @Override
    public final void onBackPressed() {
        tca tcaVar = this.k2;
        int emojiPadding = tcaVar.b.getEmojiPadding();
        xv3 xv3Var = tcaVar.b;
        if (emojiPadding > 0) {
            xv3Var.m(true);
        } else if (xv3Var.w) {
            xv3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.P1).n(this, dv7.B3);
    }

    @Override
    public final void q(mz4 mz4Var) {
        this.U1 = mz4Var;
    }

    @Override
    public final void show() {
        tca tcaVar = this.k2;
        if (tcaVar != null) {
            tcaVar.b.v();
        }
        super.show();
    }
}
