package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public class yv8 extends sz0 implements tw7 {
    public boolean A2;
    public boolean B2;
    public FrameLayout C2;
    public final FrameLayout D2;
    public FrameLayout E2;
    public ud6[] F2;
    public ud6 G2;
    public final ArrayList O1;
    public int P1;
    public final TLRPC.User Q1;
    public final t25 R1;
    public final TL_stars.StarGift S1;
    public boolean T1;
    public final mv8 U1;
    public int V1;
    public int W1;
    public int X1;
    public int Y1;
    public int Z1;
    public int a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public final on4 f2;
    public final ov8 g2;
    public yb h2;
    public dc4 i2;
    public d1c j2;
    public final e k2;
    public Integer l2;
    public float m2;
    public float n2;
    public float o2;
    public float p2;
    public float q2;
    public View r2;
    public View s2;
    public TLRPC.InputStickerSet t2;
    public TLRPC.TL_emojiStatusCollectible u2;
    public boolean v2;
    public final int[] w2;
    public float x2;
    public boolean y2;
    public ValueAnimator z2;

    public yv8(e eVar, int i, TLRPC.User user, t25 t25Var, TL_stars.StarGift starGift, k0c k0cVar) {
        super(eVar, false, false, k0cVar);
        ArrayList arrayList = new ArrayList();
        this.O1 = arrayList;
        this.w2 = new int[2];
        this.x2 = 0.0f;
        F();
        this.k2 = eVar;
        this.q1 = 0.26f;
        this.Q1 = user;
        this.P1 = i;
        this.R1 = t25Var;
        this.S1 = starGift;
        this.U1 = new mv8(getContext(), null);
        PremiumPreviewFragment.s0(i, arrayList);
        if (t25Var != null || znc.h(i).p()) {
            this.C2.setVisibility(8);
        }
        ov8 ov8Var = new ov8(p0c.uk, p0c.vk, p0c.wk, p0c.xk, null);
        this.g2 = ov8Var;
        ov8Var.m = true;
        ov8Var.o = 1.0f;
        ov8Var.p = 0.0f;
        ov8Var.q = 0.0f;
        ov8Var.b = 0.0f;
        ov8Var.c = 0.0f;
        b1();
        this.j1.setPadding(bm.M(6.0f), 0, bm.M(6.0f), 0);
        this.j1.setOnItemClickListener(new tv8(this, i, eVar, (byte) 0));
        uz6.e0(i).r1();
        PremiumPreviewFragment.x0("profile");
        on4 on4Var = new on4(getContext());
        this.f2 = on4Var;
        this.c.addView(on4Var, o6f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.D2 = frameLayout;
        this.b.addView(frameLayout, o6f.e(-1, 140, 87));
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        return new sy0(this, (byte) 7);
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131743708, null);
    }

    @Override
    public final void J0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.O1;
            if (i3 < arrayList.size()) {
                mv8 mv8Var = this.U1;
                mv8Var.a((iw8) arrayList.get(i3), false);
                mv8Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                ((iw8) arrayList.get(i3)).e = i4;
                i4 += mv8Var.getMeasuredHeight();
                i3++;
            } else {
                this.V1 = i4;
                this.c.getLocationOnScreen(this.w2);
                return;
            }
        }
    }

    @Override
    public final void L0(oya oyaVar) {
        this.P1 = znc.t0;
        cv8 cv8Var = new cv8(this.H0, getContext(), false);
        cv8Var.b(PremiumPreviewFragment.t0(this.P1, null), new v17(this, (byte) 29), false);
        this.C2 = new FrameLayout(getContext());
        View view = new View(getContext());
        r1c.h(p0c.X6, this.H0, view);
        this.C2.addView(view, o6f.c(1.0f, -1));
        view.getLayoutParams().height = 1;
        bm.X3(view, true, 1.0f, true, false);
        if (!znc.h(this.P1).p() && !(this instanceof pw8)) {
            this.C2.addView(cv8Var, o6f.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
            r1c.h(p0c.b5, this.H0, this.C2);
            oyaVar.addView(this.C2, o6f.e(-1, 68, 80));
        }
    }

    @Override
    public final void T(Canvas canvas) {
        View view;
        Drawable drawable;
        int i;
        View view2 = this.s2;
        if (view2 != null) {
            if (this.y2) {
                i = 4;
            } else {
                i = 0;
            }
            view2.setVisibility(i);
        }
        if (this.r2 != null && this.y2) {
            View view3 = this.s2;
            if (view3 == null) {
                view = this.i2;
            } else {
                view = view3;
            }
            if (view == view3) {
                view3.setVisibility(0);
            }
            canvas.save();
            float[] fArr = {this.m2, this.n2};
            this.r2.getMatrix().mapPoints(fArr);
            View view4 = this.r2;
            if (view4 instanceof xxa) {
                drawable = ((xxa) view4).getRightDrawable();
            } else if (view4 instanceof yd2) {
                drawable = ((yd2) view4).Ia;
            } else {
                drawable = null;
            }
            if (drawable == null) {
                canvas.restore();
                return;
            }
            int[] iArr = this.w2;
            float f = (-iArr[0]) + this.o2 + fArr[0];
            float f2 = (-iArr[1]) + this.p2 + fArr[1];
            if (bm.S1()) {
                ViewGroup view5 = this.k2.getParentLayout().getView();
                f += view5.getX() + view5.getPaddingLeft();
                f2 += view5.getY() + view5.getPaddingTop();
            }
            float intrinsicWidth = this.q2 * drawable.getIntrinsicWidth();
            float measuredHeight = view.getMeasuredHeight() * 0.8f;
            float f3 = measuredHeight / intrinsicWidth;
            float f4 = intrinsicWidth / measuredHeight;
            float measuredWidth = view.getMeasuredWidth() / 2.0f;
            for (View view6 = view; view6 != this.c && view6 != null; view6 = (View) view6.getParent()) {
                measuredWidth += view6.getX();
            }
            float measuredHeight2 = (view.getMeasuredHeight() / 2.0f) + ((View) view.getParent().getParent()).getY() + ((View) view.getParent()).getY() + view.getY() + 0.0f;
            float V1 = bm.V1(f, measuredWidth, a73.h.getInterpolation(this.x2));
            float V12 = bm.V1(f2, measuredHeight2, this.x2);
            float f5 = this.q2;
            float f6 = this.x2;
            float f7 = (f3 * f6) + ((1.0f - f6) * f5);
            canvas.save();
            canvas.scale(f7, f7, V1, V12);
            int i2 = (int) V1;
            int i3 = (int) V12;
            drawable.setBounds(xr1.A(2, i2, drawable), xr1.z(2, i3, drawable), xr1.x(2, i2, drawable), xr1.m(2, i3, drawable));
            drawable.setAlpha((int) ((1.0f - Utilities.i(this.x2, 1.0f, 0.0f)) * 255.0f));
            drawable.draw(canvas);
            drawable.setAlpha(0);
            canvas.restore();
            float V13 = bm.V1(f4, 1.0f, this.x2);
            canvas.scale(V13, V13, V1, V12);
            nu9.n(view.getMeasuredHeight(), 2.0f, V12, V1 - (view.getMeasuredWidth() / 2.0f), canvas);
            view.draw(canvas);
            canvas.restore();
        }
    }

    public void V0(d1c d1cVar) {
        d1cVar.addView(this.s2, o6f.q(140, 140, 1.0f, 17, 10, 10, 10, 10));
    }

    public int W0() {
        return 0;
    }

    public View Y0(Context context, int i) {
        return null;
    }

    public final SpannableStringBuilder Z0(String str) {
        Integer num = this.l2;
        if (num == null) {
            return bm.Q2(str, p0c.o6, this.H0, null, false);
        }
        return bm.O2(str, num.intValue(), null);
    }

    public void a1(boolean z) {
        String str;
        SpannableStringBuilder spannableStringBuilder;
        TLRPC.Document document;
        SpannableStringBuilder spannableStringBuilder2;
        ud6[] ud6VarArr = this.F2;
        if (ud6VarArr != null && this.G2 != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.u2;
            TLRPC.User user = this.Q1;
            if (tL_emojiStatusCollectible != null) {
                String str2 = tL_emojiStatusCollectible.title;
                int lastIndexOf = str2.lastIndexOf(32);
                if (lastIndexOf >= 0) {
                    str2 = str2.substring(0, lastIndexOf);
                }
                this.F2[0].setText(bm.R2(wi6.a0(null, null, 2131743696, qi3.t(user), str2), -1, 0, new rv8(this, (byte) 0), null));
                this.G2.setText(bm.W2(wi6.M0(2131743694, null)));
            } else if (this.t2 != null) {
                CharSequence Z0 = Z0(wi6.a0(null, null, 2131743693, yx2.m(0, user.first_name, user.last_name), "<STICKERSET>"));
                try {
                    Z0 = sy3.m(Z0, this.F2[0].getPaint().getFontMetricsInt(), false, null, 0);
                } catch (Exception unused) {
                }
                if (Z0 instanceof SpannableStringBuilder) {
                    spannableStringBuilder = (SpannableStringBuilder) Z0;
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(Z0);
                }
                int indexOf = Z0.toString().indexOf("<STICKERSET>");
                if (indexOf >= 0) {
                    TLRPC.TL_messages_stickerSet o0 = uz6.e0(this.P1).o0(this.t2, false);
                    if (o0 != null && !o0.documents.isEmpty()) {
                        document = o0.documents.get(0);
                        if (o0.set != null) {
                            int i = 0;
                            while (true) {
                                if (i >= o0.documents.size()) {
                                    break;
                                } else if (o0.documents.get(i).id == o0.set.thumb_document_id) {
                                    document = o0.documents.get(i);
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    } else {
                        document = null;
                    }
                    if (document != null) {
                        spannableStringBuilder2 = new SpannableStringBuilder("x");
                        spannableStringBuilder2.setSpan(new bn(document, this.F2[0].getPaint().getFontMetricsInt()), 0, spannableStringBuilder2.length(), 33);
                        if (o0 != null && o0.set != null) {
                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) o0.set.title);
                        }
                    } else {
                        spannableStringBuilder2 = new SpannableStringBuilder("xxxxxx");
                        spannableStringBuilder2.setSpan(new fi6(bm.M(100.0f), this.F2[0]), 0, spannableStringBuilder2.length(), 33);
                    }
                    spannableStringBuilder.replace(indexOf, indexOf + 12, (CharSequence) spannableStringBuilder2);
                    spannableStringBuilder.setSpan(new g41(this, (byte) 10), indexOf, spannableStringBuilder2.length() + indexOf, 33);
                    this.F2[1].setOnLinkPressListener(new sv8(this, (byte) 0));
                    ud6[] ud6VarArr2 = this.F2;
                    if (document != null) {
                        if (ud6VarArr2 != null) {
                            ud6VarArr2[1].setText(spannableStringBuilder);
                            if (this.F2[1].getVisibility() != 0) {
                                ud6[] ud6VarArr3 = this.F2;
                                if (z) {
                                    ud6VarArr3[1].setAlpha(0.0f);
                                    this.F2[1].setVisibility(0);
                                    ViewPropertyAnimator alpha = this.F2[1].animate().alpha(1.0f);
                                    a73 a73Var = a73.f;
                                    vu8.u(alpha, a73Var, 200L);
                                    this.F2[0].animate().alpha(0.0f).setInterpolator(a73Var).setDuration(200L).withEndAction(new rv8(this, (byte) 2)).start();
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat.addUpdateListener(new uv8(this, (byte) 0));
                                    ofFloat.setInterpolator(a73Var);
                                    ofFloat.setDuration(200L);
                                    ofFloat.start();
                                } else {
                                    ud6VarArr3[1].setAlpha(1.0f);
                                    this.F2[1].setVisibility(0);
                                    this.F2[0].setAlpha(0.0f);
                                    this.F2[0].setVisibility(8);
                                }
                            }
                        }
                    } else {
                        ud6VarArr2[0].setText(spannableStringBuilder, (TextView.BufferType) null);
                    }
                }
                this.G2.setText(bm.W2(wi6.M0(2131743694, null)));
            } else if (this.v2) {
                ud6VarArr[0].setText(bm.W2(wi6.a0(null, null, 2131743695, yx2.m(0, user.first_name, user.last_name))));
                this.G2.setText(bm.W2(wi6.a0(null, null, 2131743694, yx2.m(0, user.first_name, user.last_name))));
            } else {
                t25 t25Var = this.R1;
                if (t25Var != null) {
                    if (this.T1) {
                        ud6 ud6Var = ud6VarArr[0];
                        String str3 = "";
                        if (user == null) {
                            str = "";
                        } else {
                            str = user.first_name;
                        }
                        ud6Var.setText(Z0(wi6.a0(null, null, 2131743697, str, wi6.G(t25Var.d(), "GiftMonths", new Object[0]))));
                        ud6 ud6Var2 = this.G2;
                        if (user != null) {
                            str3 = user.first_name;
                        }
                        ud6Var2.setText(Z0(wi6.a0(null, null, 2131743698, str3)));
                    } else if (user != null && !TextUtils.isEmpty(user.first_name) && user.id != 777000) {
                        this.F2[0].setText(Z0(wi6.a0(null, null, 2131743700, user.first_name, wi6.G(t25Var.d(), "GiftMonths", new Object[0]))));
                        this.G2.setText(bm.W2(wi6.M0(2131743701, null)));
                    } else {
                        this.F2[0].setText(Z0(wi6.a0(null, null, 2131743699, wi6.G(t25Var.d(), "GiftMonths", new Object[0]))));
                        this.G2.setText(bm.W2(wi6.M0(2131743701, null)));
                    }
                } else {
                    TL_stars.StarGift starGift = this.S1;
                    if (starGift != null) {
                        ud6VarArr[0].setText(wi6.M0(2131749979, null));
                        this.F2[0].setTextSize(1, 20.0f);
                        boolean z2 = starGift.limited_per_user;
                        ud6 ud6Var3 = this.G2;
                        if (z2) {
                            ud6Var3.setText(bm.W2(wi6.H(',', "Gift2PremiumSubtitleMany", starGift.per_user_total)));
                        } else {
                            ud6Var3.setText(bm.W2(wi6.M0(2131749983, null)));
                        }
                        this.G2.setTextSize(1, 14.0f);
                    } else if (user == null) {
                        ud6VarArr[0].setText(wi6.M0(2131743708, null));
                        this.G2.setText(bm.W2(wi6.M0(2131743706, null)));
                    } else {
                        ud6VarArr[0].setText(Z0(wi6.a0(null, null, 2131743702, yx2.m(0, user.first_name, user.last_name))));
                        this.G2.setText(bm.W2(wi6.M0(2131743703, null)));
                    }
                }
            }
            try {
                ud6 ud6Var4 = this.F2[0];
                ud6Var4.setText(sy3.m(ud6Var4.getText(), this.F2[0].getPaint().getFontMetricsInt(), false, null, 0));
            } catch (Exception unused2) {
            }
        }
    }

    public void b1() {
        int i = this.W1;
        int i2 = i + 1;
        this.W1 = i2;
        this.X1 = i;
        this.a2 = i2;
        int size = this.O1.size() + i2;
        this.b2 = size;
        this.W1 = size + 1;
        this.c2 = size;
        if (!znc.h(this.P1).p() && this.R1 == null) {
            int i3 = this.W1;
            this.W1 = i3 + 1;
            this.d2 = i3;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.InputStickerSet inputStickerSet;
        if (i == xw7.D0 && (inputStickerSet = this.t2) != null && inputStickerSet.id == ((Long) objArr[0]).longValue()) {
            a1(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        xw7.e().k(xw7.m1, 4);
        ValueAnimator valueAnimator = this.z2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        on4 on4Var = this.f2;
        if (on4Var.c) {
            on4Var.animate().alpha(0.0f).setDuration(150L).start();
        }
    }

    @Override
    public final boolean f0() {
        Drawable drawable;
        if (this.r2 == null) {
            return false;
        }
        this.z2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.x2 = 0.0f;
        this.y2 = true;
        this.j2.invalidate();
        View view = this.r2;
        if (view instanceof xxa) {
            drawable = ((xxa) view).getRightDrawable();
        } else if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            om omVar = yd2Var.Ia;
            yd2Var.y2();
            drawable = omVar;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        View view2 = this.r2;
        if (view2 instanceof yd2) {
            ((yd2) view2).y2();
        } else {
            view2.invalidate();
        }
        dc4 dc4Var = this.i2;
        if (dc4Var != null) {
            dc4Var.m(100L);
        }
        this.z2.addUpdateListener(new uv8(this, (byte) 1));
        this.z2.addListener(new sa8(this, drawable, (byte) 4));
        this.z2.setDuration(600L);
        this.z2.setInterpolator(a73.h);
        this.z2.start();
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(znc.t0).b(this, xw7.D0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(znc.t0).n(this, xw7.D0);
    }

    @Override
    public final void show() {
        super.show();
        xw7.e().k(xw7.l1, 4);
        if (this.A2) {
            bm.h3(new rv8(this, (byte) 1), 200L);
        }
    }

    @Override
    public final boolean t(Dialog dialog) {
        dc4 dc4Var = this.i2;
        if (dc4Var != null) {
            dc4Var.setDialogVisible(true);
        }
        this.h2.setPaused(true);
        dialog.setOnDismissListener(new qk8(this, (byte) 1));
        dialog.show();
        return true;
    }

    public void X0(View view) {
    }

    public void U0(int i, View view) {
    }

    public yv8(e eVar, int i, TLRPC.User user, k0c k0cVar) {
        this(eVar, i, user, null, null, k0cVar);
    }
}
