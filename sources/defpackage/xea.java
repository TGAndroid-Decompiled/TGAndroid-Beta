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
public class xea extends d01 implements ax7, g15 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final TL_stars.StarGift W1;
    public d15 X1;
    public final p35 Y1;
    public final String Z1;
    public final Runnable a2;
    public final rea b2;
    public final LinearLayout c2;
    public final long d2;
    public final pb2 e2;
    public final aec f2;
    public final dc7 g2;
    public final LinearLayout h2;
    public final w61 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final sea n2;
    public f8f o2;
    public int p2;
    public final to2[] q2;
    public boolean r2;
    public final a75 s2;

    public xea(android.content.Context r37, int r38, final org.telegram.tgnet.tl.TL_stars.StarGift r39, final defpackage.p35 r40, long r41, java.lang.Runnable r43, final boolean r44, final boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xea.<init>(android.content.Context, int, org.telegram.tgnet.tl.TL_stars$StarGift, p35, long, java.lang.Runnable, boolean, boolean):void");
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(this.m1, getContext(), this.S1, 0, true, new mea(this, (byte) 0), this.K0);
        this.o2 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        if (this.R1) {
            i = 2131749804;
        } else {
            i = 2131749810;
        }
        return fj6.M0(i, null);
    }

    public final TLRPC.TL_textWithEntities U0() {
        if (mk7.w1(this.S1).Q1(this.T1) > 0) {
            return null;
        }
        aec aecVar = this.f2;
        if (aecVar instanceof ugc) {
            return ((ugc) aecVar).message;
        }
        if (aecVar instanceof efc) {
            return ((efc) aecVar).message;
        }
        if (!(aecVar instanceof ffc)) {
            return null;
        }
        return ((ffc) aecVar).message;
    }

    public v41 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return v41.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.S1;
        mk7 w1 = mk7.w1(i);
        long j = this.T1;
        l2d c2 = w1.c2(j);
        TLObject f2 = mk7.w1(i).f2(j);
        int i2 = 0;
        if (c2 != null && (f2 instanceof k2d)) {
            k2d k2dVar = (k2d) f2;
            k2dVar.premium = true;
            mk7.w1(i).n4(k2dVar, true, false);
            ex7.f(i).k(ex7.G0, Long.valueOf(k2dVar.id), c2);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            lr5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            yv1 yv1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof yv1) {
                    yv1Var = (yv1) eVar2;
                    if (yv1Var.a() != j) {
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
            if (yv1Var == null || yv1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new yv1(zt6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        long j;
        String str;
        d15 d15Var = this.X1;
        int i = this.S1;
        w61 w61Var = this.i2;
        if (d15Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            d15 d15Var2 = this.X1;
            if (g) {
                int i2 = d15Var2.d.auction_start_date - currentTime;
                w61Var.i(fj6.M0(2131750220, null), z, true);
                w61Var.g(fj6.a0(null, null, 2131750215, fj6.c0(i2)), z);
                return;
            }
            vsc vscVar = d15Var2.f;
            if (vscVar != null) {
                int i3 = vscVar.end_date - currentTime;
                w61Var.i(fj6.M0(2131750225, null), z, true);
                w61Var.g(fj6.a0(null, null, 2131750201, fj6.c0(i3)), z);
                return;
            }
            w61Var.i(fj6.M0(2131750225, null), z, true);
            w61Var.g(null, z);
            return;
        }
        TL_stars.StarGift starGift = this.W1;
        to2[] to2VarArr = this.q2;
        if (starGift != null) {
            long j2 = h7b.v(i, false).m().amount;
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
            w61Var.i(l9b.h1(false, fj6.H(',', str, (int) j6), to2VarArr), z, true);
            if (h7b.v(i, false).e && j6 > j2) {
                w61Var.g(fj6.H(',', "Gift2SendYourBalance", (int) j2), z);
                return;
            } else {
                w61Var.g(null, z);
                return;
            }
        }
        p35 p35Var = this.Y1;
        if (p35Var != null) {
            if (this.m2) {
                w61Var.i(l9b.c1(fj6.a0(null, null, 2131749860, fj6.E(p35Var.g(), ',')), 1.0f, to2VarArr), z, true);
                to2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                w61Var.i(new SpannableStringBuilder(fj6.a0(null, null, 2131749861, p35Var.c())), z, true);
            }
            w61Var.g(charSequence, z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.E3) {
            X0(true);
            f8f f8fVar = this.o2;
            if (f8fVar != null && this.Y1 != null) {
                f8fVar.O(true);
            }
        }
    }

    @Override
    public final void dismiss() {
        sea seaVar = this.n2;
        int emojiPadding = seaVar.b.getEmojiPadding();
        bx3 bx3Var = seaVar.b;
        if (emojiPadding > 0) {
            bx3Var.m(true);
        } else if (bx3Var.w) {
            bx3Var.l();
        } else {
            bx3Var.u();
            if (this.X1 != null) {
                h15.c(this.S1).n(this.X1.b, this);
            }
            this.r2 = true;
            super.dismiss();
        }
    }

    @Override
    public final void j0() {
        this.m1.e0();
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            LinearLayout linearLayout = this.h2;
            if (linearLayout != null) {
                int u0 = yle.u0(yle.b5, this.K0);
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
            a75 a75Var = this.s2;
            if (a75Var != null) {
                a75Var.a(yle.u0(yle.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.S1).b(this, ex7.E3);
    }

    @Override
    public final void onBackPressed() {
        sea seaVar = this.n2;
        int emojiPadding = seaVar.b.getEmojiPadding();
        bx3 bx3Var = seaVar.b;
        if (emojiPadding > 0) {
            bx3Var.m(true);
        } else if (bx3Var.w) {
            bx3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.S1).n(this, ex7.E3);
    }

    @Override
    public final void q(d15 d15Var) {
        this.X1 = d15Var;
    }

    @Override
    public final void show() {
        sea seaVar = this.n2;
        if (seaVar != null) {
            seaVar.b.v();
        }
        super.show();
    }
}
