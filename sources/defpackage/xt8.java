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
public class xt8 extends d01 implements uv7 {
    public float A2;
    public boolean B2;
    public ValueAnimator C2;
    public boolean D2;
    public boolean E2;
    public FrameLayout F2;
    public final FrameLayout G2;
    public FrameLayout H2;
    public kd6[] I2;
    public kd6 J2;
    public final ArrayList R1;
    public int S1;
    public final qzc T1;
    public final o35 U1;
    public final TL_stars.StarGift V1;
    public boolean W1;
    public final mt8 X1;
    public int Y1;
    public int Z1;
    public int a2;
    public int b2;
    public int c2;
    public int d2;
    public int e2;
    public int f2;
    public int g2;
    public int h2;
    public final lo4 i2;
    public final ot8 j2;
    public wb k2;
    public yc4 l2;
    public oje m2;
    public final e n2;
    public Integer o2;
    public float p2;
    public float q2;
    public float r2;
    public float s2;
    public float t2;
    public View u2;
    public View v2;
    public x7c w2;
    public TLRPC.TL_emojiStatusCollectible x2;
    public boolean y2;
    public final int[] z2;

    public xt8(e eVar, int i, qzc qzcVar, o35 o35Var, TL_stars.StarGift starGift, wie wieVar) {
        super(eVar, false, false, wieVar);
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        this.z2 = new int[2];
        this.A2 = 0.0f;
        D();
        this.n2 = eVar;
        this.t1 = 0.26f;
        this.T1 = qzcVar;
        this.S1 = i;
        this.U1 = o35Var;
        this.V1 = starGift;
        this.X1 = new mt8(getContext(), null);
        PremiumPreviewFragment.z0(i, arrayList);
        if (o35Var != null || b6f.h(i).p()) {
            this.F2.setVisibility(8);
        }
        ot8 ot8Var = new ot8(aje.uk, aje.vk, aje.wk, aje.xk, null);
        this.j2 = ot8Var;
        ot8Var.m = true;
        ot8Var.o = 1.0f;
        ot8Var.p = 0.0f;
        ot8Var.q = 0.0f;
        ot8Var.b = 0.0f;
        ot8Var.c = 0.0f;
        b1();
        this.m1.setPadding(nm.M(6.0f), 0, nm.M(6.0f), 0);
        this.m1.setOnItemClickListener(new rt8(this, i, eVar, (byte) 0));
        sy6.e0(i).r1();
        PremiumPreviewFragment.E0("profile");
        lo4 lo4Var = new lo4(getContext());
        this.i2 = lo4Var;
        this.c.addView(lo4Var, nqh.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.G2 = frameLayout;
        this.b.addView(frameLayout, nqh.e(-1, 140, 87));
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        return new vc(this, (byte) 14);
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131743680, null);
    }

    @Override
    public final void J0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.R1;
            if (i3 < arrayList.size()) {
                mt8 mt8Var = this.X1;
                mt8Var.a((gu8) arrayList.get(i3), false);
                mt8Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                ((gu8) arrayList.get(i3)).e = i4;
                i4 += mt8Var.getMeasuredHeight();
                i3++;
            } else {
                this.Y1 = i4;
                this.c.getLocationOnScreen(this.z2);
                return;
            }
        }
    }

    @Override
    public final void L0(zua zuaVar) {
        this.S1 = b6f.w0;
        ct8 ct8Var = new ct8(this.K0, getContext(), false);
        ct8Var.b(PremiumPreviewFragment.A0(this.S1, null), new fr8(this, (byte) 1), false);
        this.F2 = new FrameLayout(getContext());
        View view = new View(getContext());
        cke.h(aje.X6, this.K0, view);
        this.F2.addView(view, nqh.c(1.0f, -1));
        view.getLayoutParams().height = 1;
        nm.Y3(view, true, 1.0f, true, false);
        if (!b6f.h(this.S1).p() && !(this instanceof mu8)) {
            this.F2.addView(ct8Var, nqh.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
            cke.h(aje.b5, this.K0, this.F2);
            zuaVar.addView(this.F2, nqh.e(-1, 68, 80));
        }
    }

    @Override
    public final void S(Canvas canvas) {
        View view;
        Drawable drawable;
        int i;
        View view2 = this.v2;
        if (view2 != null) {
            if (this.B2) {
                i = 4;
            } else {
                i = 0;
            }
            view2.setVisibility(i);
        }
        if (this.u2 != null && this.B2) {
            View view3 = this.v2;
            if (view3 == null) {
                view = this.l2;
            } else {
                view = view3;
            }
            if (view == view3) {
                view3.setVisibility(0);
            }
            canvas.save();
            float[] fArr = {this.p2, this.q2};
            this.u2.getMatrix().mapPoints(fArr);
            View view4 = this.u2;
            if (view4 instanceof hua) {
                drawable = ((hua) view4).getRightDrawable();
            } else if (view4 instanceof od2) {
                drawable = ((od2) view4).Pa;
            } else {
                drawable = null;
            }
            if (drawable == null) {
                canvas.restore();
                return;
            }
            int[] iArr = this.z2;
            float f = (-iArr[0]) + this.r2 + fArr[0];
            float f2 = (-iArr[1]) + this.s2 + fArr[1];
            if (nm.S1()) {
                ViewGroup view5 = this.n2.getParentLayout().getView();
                f += view5.getX() + view5.getPaddingLeft();
                f2 += view5.getY() + view5.getPaddingTop();
            }
            float intrinsicWidth = this.t2 * drawable.getIntrinsicWidth();
            float measuredHeight = view.getMeasuredHeight() * 0.8f;
            float f3 = measuredHeight / intrinsicWidth;
            float f4 = intrinsicWidth / measuredHeight;
            float measuredWidth = view.getMeasuredWidth() / 2.0f;
            for (View view6 = view; view6 != this.c && view6 != null; view6 = (View) view6.getParent()) {
                measuredWidth += view6.getX();
            }
            float measuredHeight2 = (view.getMeasuredHeight() / 2.0f) + ((View) view.getParent().getParent()).getY() + ((View) view.getParent()).getY() + view.getY() + 0.0f;
            float V1 = nm.V1(f, measuredWidth, h63.h.getInterpolation(this.A2));
            float V12 = nm.V1(f2, measuredHeight2, this.A2);
            float f5 = this.t2;
            float f6 = this.A2;
            float f7 = (f3 * f6) + ((1.0f - f6) * f5);
            canvas.save();
            canvas.scale(f7, f7, V1, V12);
            int i2 = (int) V1;
            int i3 = (int) V12;
            drawable.setBounds(mq1.z(2, i2, drawable), mq1.y(2, i3, drawable), mq1.w(2, i2, drawable), mq1.j(2, i3, drawable));
            drawable.setAlpha((int) ((1.0f - Utilities.i(this.A2, 1.0f, 0.0f)) * 255.0f));
            drawable.draw(canvas);
            drawable.setAlpha(0);
            canvas.restore();
            float V13 = nm.V1(f4, 1.0f, this.A2);
            canvas.scale(V13, V13, V1, V12);
            g59.m(view.getMeasuredHeight(), 2.0f, V12, V1 - (view.getMeasuredWidth() / 2.0f), canvas);
            view.draw(canvas);
            canvas.restore();
        }
    }

    public void V0(oje ojeVar) {
        ojeVar.addView(this.v2, nqh.q(140, 140, 1.0f, 17, 10, 10, 10, 10));
    }

    public int W0() {
        return 0;
    }

    public View Y0(Context context, int i) {
        return null;
    }

    public final SpannableStringBuilder Z0(String str) {
        Integer num = this.o2;
        if (num == null) {
            return nm.R2(str, aje.o6, this.K0, null, false);
        }
        return nm.P2(str, num.intValue(), null);
    }

    public void a1(boolean z) {
        String str;
        SpannableStringBuilder spannableStringBuilder;
        TLRPC.Document document;
        SpannableStringBuilder spannableStringBuilder2;
        kd6[] kd6VarArr = this.I2;
        if (kd6VarArr != null && this.J2 != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.x2;
            qzc qzcVar = this.T1;
            if (tL_emojiStatusCollectible != null) {
                String str2 = tL_emojiStatusCollectible.title;
                int lastIndexOf = str2.lastIndexOf(32);
                if (lastIndexOf >= 0) {
                    str2 = str2.substring(0, lastIndexOf);
                }
                this.I2[0].setText(nm.S2(ki6.a0(null, null, 2131743668, fj3.t(qzcVar), str2), -1, 0, new st8(this, (byte) 0), null));
                this.J2.setText(nm.X2(ki6.M0(2131743666, null)));
            } else if (this.w2 != null) {
                CharSequence Z0 = Z0(ki6.a0(null, null, 2131743665, hx2.m(0, qzcVar.first_name, qzcVar.last_name), "<STICKERSET>"));
                try {
                    Z0 = nz3.m(Z0, this.I2[0].getPaint().getFontMetricsInt(), false, null, 0);
                } catch (Exception unused) {
                }
                if (Z0 instanceof SpannableStringBuilder) {
                    spannableStringBuilder = (SpannableStringBuilder) Z0;
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(Z0);
                }
                int indexOf = Z0.toString().indexOf("<STICKERSET>");
                if (indexOf >= 0) {
                    TLRPC.TL_messages_stickerSet o0 = sy6.e0(this.S1).o0(this.w2, false);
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
                        spannableStringBuilder2.setSpan(new nn(document, this.I2[0].getPaint().getFontMetricsInt()), 0, spannableStringBuilder2.length(), 33);
                        if (o0 != null && o0.set != null) {
                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) o0.set.title);
                        }
                    } else {
                        spannableStringBuilder2 = new SpannableStringBuilder("xxxxxx");
                        spannableStringBuilder2.setSpan(new th6(nm.M(100.0f), this.I2[0]), 0, spannableStringBuilder2.length(), 33);
                    }
                    spannableStringBuilder.replace(indexOf, indexOf + 12, (CharSequence) spannableStringBuilder2);
                    spannableStringBuilder.setSpan(new r41(this, (byte) 12), indexOf, spannableStringBuilder2.length() + indexOf, 33);
                    this.I2[1].setOnLinkPressListener(new tt8(this, (byte) 0));
                    kd6[] kd6VarArr2 = this.I2;
                    if (document != null) {
                        if (kd6VarArr2 != null) {
                            kd6VarArr2[1].setText(spannableStringBuilder);
                            if (this.I2[1].getVisibility() != 0) {
                                kd6[] kd6VarArr3 = this.I2;
                                if (z) {
                                    kd6VarArr3[1].setAlpha(0.0f);
                                    this.I2[1].setVisibility(0);
                                    ViewPropertyAnimator alpha = this.I2[1].animate().alpha(1.0f);
                                    h63 h63Var = h63.f;
                                    vs8.u(alpha, h63Var, 200L);
                                    this.I2[0].animate().alpha(0.0f).setInterpolator(h63Var).setDuration(200L).withEndAction(new st8(this, (byte) 2)).start();
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat.addUpdateListener(new ut8(this, (byte) 0));
                                    ofFloat.setInterpolator(h63Var);
                                    ofFloat.setDuration(200L);
                                    ofFloat.start();
                                } else {
                                    kd6VarArr3[1].setAlpha(1.0f);
                                    this.I2[1].setVisibility(0);
                                    this.I2[0].setAlpha(0.0f);
                                    this.I2[0].setVisibility(8);
                                }
                            }
                        }
                    } else {
                        kd6VarArr2[0].setText(spannableStringBuilder, (TextView.BufferType) null);
                    }
                }
                this.J2.setText(nm.X2(ki6.M0(2131743666, null)));
            } else if (this.y2) {
                kd6VarArr[0].setText(nm.X2(ki6.a0(null, null, 2131743667, hx2.m(0, qzcVar.first_name, qzcVar.last_name))));
                this.J2.setText(nm.X2(ki6.a0(null, null, 2131743666, hx2.m(0, qzcVar.first_name, qzcVar.last_name))));
            } else {
                o35 o35Var = this.U1;
                if (o35Var != null) {
                    if (this.W1) {
                        kd6 kd6Var = kd6VarArr[0];
                        String str3 = "";
                        if (qzcVar == null) {
                            str = "";
                        } else {
                            str = qzcVar.first_name;
                        }
                        kd6Var.setText(Z0(ki6.a0(null, null, 2131743669, str, ki6.G(o35Var.d(), "GiftMonths", new Object[0]))));
                        kd6 kd6Var2 = this.J2;
                        if (qzcVar != null) {
                            str3 = qzcVar.first_name;
                        }
                        kd6Var2.setText(Z0(ki6.a0(null, null, 2131743670, str3)));
                    } else if (qzcVar != null && !TextUtils.isEmpty(qzcVar.first_name) && qzcVar.id != 777000) {
                        this.I2[0].setText(Z0(ki6.a0(null, null, 2131743672, qzcVar.first_name, ki6.G(o35Var.d(), "GiftMonths", new Object[0]))));
                        this.J2.setText(nm.X2(ki6.M0(2131743673, null)));
                    } else {
                        this.I2[0].setText(Z0(ki6.a0(null, null, 2131743671, ki6.G(o35Var.d(), "GiftMonths", new Object[0]))));
                        this.J2.setText(nm.X2(ki6.M0(2131743673, null)));
                    }
                } else {
                    TL_stars.StarGift starGift = this.V1;
                    if (starGift != null) {
                        kd6VarArr[0].setText(ki6.M0(2131749945, null));
                        this.I2[0].setTextSize(1, 20.0f);
                        boolean z2 = starGift.limited_per_user;
                        kd6 kd6Var3 = this.J2;
                        if (z2) {
                            kd6Var3.setText(nm.X2(ki6.H(',', "Gift2PremiumSubtitleMany", starGift.per_user_total)));
                        } else {
                            kd6Var3.setText(nm.X2(ki6.M0(2131749949, null)));
                        }
                        this.J2.setTextSize(1, 14.0f);
                    } else if (qzcVar == null) {
                        kd6VarArr[0].setText(ki6.M0(2131743680, null));
                        this.J2.setText(nm.X2(ki6.M0(2131743678, null)));
                    } else {
                        kd6VarArr[0].setText(Z0(ki6.a0(null, null, 2131743674, hx2.m(0, qzcVar.first_name, qzcVar.last_name))));
                        this.J2.setText(nm.X2(ki6.M0(2131743675, null)));
                    }
                }
            }
            try {
                kd6 kd6Var4 = this.I2[0];
                kd6Var4.setText(nz3.m(kd6Var4.getText(), this.I2[0].getPaint().getFontMetricsInt(), false, null, 0));
            } catch (Exception unused2) {
            }
        }
    }

    public void b1() {
        int i = this.Z1;
        int i2 = i + 1;
        this.Z1 = i2;
        this.a2 = i;
        this.d2 = i2;
        int size = this.R1.size() + i2;
        this.e2 = size;
        this.Z1 = size + 1;
        this.f2 = size;
        if (!b6f.h(this.S1).p() && this.U1 == null) {
            int i3 = this.Z1;
            this.Z1 = i3 + 1;
            this.g2 = i3;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        x7c x7cVar;
        if (i == yv7.D0 && (x7cVar = this.w2) != null && x7cVar.id == ((Long) objArr[0]).longValue()) {
            a1(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yv7.e().k(yv7.m1, 4);
        ValueAnimator valueAnimator = this.C2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        lo4 lo4Var = this.i2;
        if (lo4Var.c) {
            lo4Var.animate().alpha(0.0f).setDuration(150L).start();
        }
    }

    @Override
    public final boolean g0() {
        Drawable drawable;
        if (this.u2 == null) {
            return false;
        }
        this.C2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.A2 = 0.0f;
        this.B2 = true;
        this.m2.invalidate();
        View view = this.u2;
        if (view instanceof hua) {
            drawable = ((hua) view).getRightDrawable();
        } else if (view instanceof od2) {
            od2 od2Var = (od2) view;
            an anVar = od2Var.Pa;
            od2Var.z2();
            drawable = anVar;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        View view2 = this.u2;
        if (view2 instanceof od2) {
            ((od2) view2).z2();
        } else {
            view2.invalidate();
        }
        yc4 yc4Var = this.l2;
        if (yc4Var != null) {
            yc4Var.m(100L);
        }
        this.C2.addUpdateListener(new ut8(this, (byte) 1));
        this.C2.addListener(new e98(this, drawable, (byte) 4));
        this.C2.setDuration(600L);
        this.C2.setInterpolator(h63.h);
        this.C2.start();
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(b6f.w0).b(this, yv7.D0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(b6f.w0).n(this, yv7.D0);
    }

    @Override
    public final void show() {
        super.show();
        yv7.e().k(yv7.l1, 4);
        if (this.D2) {
            nm.i3(new st8(this, (byte) 1), 200L);
        }
    }

    @Override
    public final boolean t(Dialog dialog) {
        yc4 yc4Var = this.l2;
        if (yc4Var != null) {
            yc4Var.setDialogVisible(true);
        }
        this.k2.setPaused(true);
        dialog.setOnDismissListener(new ri8(this, (byte) 1));
        dialog.show();
        return true;
    }

    public void X0(View view) {
    }

    public void U0(int i, View view) {
    }

    public xt8(e eVar, int i, qzc qzcVar, wie wieVar) {
        this(eVar, i, qzcVar, null, null, wieVar);
    }
}
