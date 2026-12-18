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
public class wla extends k01 implements r18, h45 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final TL_stars.StarGift W1;
    public e45 X1;
    public final m65 Y1;
    public final String Z1;
    public final Runnable a2;
    public final qla b2;
    public final LinearLayout c2;
    public final long d2;
    public final yc2 e2;
    public final TLRPC.MessageAction f2;
    public final ug7 g2;
    public final LinearLayout h2;
    public final f71 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final rla n2;
    public ksc o2;
    public int p2;
    public final mq2[] q2;
    public boolean r2;
    public final y95 s2;

    public wla(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.m65 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wla.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, m65, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.S1, 0, true, new lla(this, (byte) 0), this.K0);
        this.o2 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        if (this.R1) {
            i = 2131749851;
        } else {
            i = 2131749857;
        }
        return on6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (ep7.s1(this.S1).M1(this.T1) > 0) {
            return null;
        }
        TLRPC.MessageAction messageAction = this.f2;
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

    public d51 U0() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return d51.b0(S);
    }

    public final void V0(boolean z) {
        int i = this.S1;
        ep7 s1 = ep7.s1(i);
        long j = this.T1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = ep7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            ep7.s1(i).j4(user, true, false);
            v18.f(i).k(v18.G0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            aw5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            zw1 zw1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof zw1) {
                    zw1Var = (zw1) eVar2;
                    if (zw1Var.a() != j) {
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
            if (zw1Var == null || zw1Var.a() != j) {
                ((ActionBarLayout) parentLayout).S(new zw1(ny6.i(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        e45 e45Var = this.X1;
        int i = this.S1;
        f71 f71Var = this.i2;
        if (e45Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            e45 e45Var2 = this.X1;
            if (g) {
                int i2 = e45Var2.d.auction_start_date - currentTime;
                f71Var.i(on6.M0(2131750267, null), z, true);
                f71Var.g(on6.a0(null, null, 2131750262, on6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = e45Var2.f;
            if (tL_starGiftAuctionState != null) {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                f71Var.i(on6.M0(2131750272, null), z, true);
                f71Var.g(on6.a0(null, null, 2131750248, on6.c0(i3)), z);
                return;
            }
            f71Var.i(on6.M0(2131750272, null), z, true);
            f71Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.W1;
        mq2[] mq2VarArr = this.q2;
        if (starGift != null) {
            long j2 = afb.v(i, false).m().amount;
            long j3 = starGift.stars;
            long j4 = 0;
            if (this.l2) {
                j = starGift.upgrade_stars;
            } else {
                j = 0;
            }
            long j5 = j3 + j;
            if (!TextUtils.isEmpty(this.n2.getText())) {
                j4 = this.d2;
            }
            long j6 = j5 + j4;
            if (this.R1) {
                str = "Gift2SendSelf";
            } else {
                str = "Gift2Send";
            }
            f71Var.i(fhb.h1(false, on6.H(',', str, (int) j6), mq2VarArr), z, true);
            if (afb.v(i, false).e && j6 > j2) {
                f71Var.g(on6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                f71Var.g(null, z);
                return;
            }
        }
        m65 m65Var = this.Y1;
        if (m65Var != null) {
            if (this.m2) {
                f71Var.i(fhb.c1(on6.a0(null, null, 2131749907, on6.E(m65Var.g(), ',')), 1.0f, mq2VarArr), z, true);
                mq2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                f71Var.i(new SpannableStringBuilder(on6.a0(null, null, 2131749908, m65Var.c())), z, true);
            }
            f71Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.B3) {
            W0(true);
            ksc kscVar = this.o2;
            if (kscVar != null && this.Y1 != null) {
                kscVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        rla rlaVar = this.n2;
        int emojiPadding = rlaVar.b.getEmojiPadding();
        zy3 zy3Var = rlaVar.b;
        if (emojiPadding > 0) {
            zy3Var.m(true);
        } else if (zy3Var.w) {
            zy3Var.l();
        } else {
            zy3Var.u();
            if (this.X1 != null) {
                i45.c(this.S1).n(this.X1.b, this);
            }
            this.r2 = true;
            super.dismiss();
        }
    }

    @Override
    public final void h0() {
        this.m1.e0();
    }

    @Override
    public final void k0() {
        try {
            super.k0();
            LinearLayout linearLayout = this.h2;
            if (linearLayout != null) {
                int u0 = j6c.u0(j6c.b5, this.K0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != u0) {
                        colorDrawable.setColor(u0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(u0);
                    int i = this.v0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            y95 y95Var = this.s2;
            if (y95Var != null) {
                y95Var.a(j6c.u0(j6c.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.S1).b(this, v18.B3);
    }

    @Override
    public final void onBackPressed() {
        rla rlaVar = this.n2;
        int emojiPadding = rlaVar.b.getEmojiPadding();
        zy3 zy3Var = rlaVar.b;
        if (emojiPadding > 0) {
            zy3Var.m(true);
        } else if (zy3Var.w) {
            zy3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.S1).n(this, v18.B3);
    }

    @Override
    public final void q(e45 e45Var) {
        this.X1 = e45Var;
    }

    @Override
    public final void show() {
        rla rlaVar = this.n2;
        if (rlaVar != null) {
            rlaVar.b.v();
        }
        super.show();
    }
}
