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
public class z09 extends k01 implements r18 {
    public float A2;
    public boolean B2;
    public ValueAnimator C2;
    public boolean D2;
    public boolean E2;
    public FrameLayout F2;
    public final FrameLayout G2;
    public FrameLayout H2;
    public mi6[] I2;
    public mi6 J2;
    public final ArrayList R1;
    public int S1;
    public final TLRPC.User T1;
    public final m65 U1;
    public final TL_stars.StarGift V1;
    public boolean W1;
    public final n09 X1;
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
    public final jr4 i2;
    public final p09 j2;
    public yb k2;
    public tf4 l2;
    public y6c m2;
    public final e n2;
    public Integer o2;
    public float p2;
    public float q2;
    public float r2;
    public float s2;
    public float t2;
    public View u2;
    public View v2;
    public TLRPC.InputStickerSet w2;
    public TLRPC.TL_emojiStatusCollectible x2;
    public boolean y2;
    public final int[] z2;

    public z09(e eVar, int i, TLRPC.User user, m65 m65Var, TL_stars.StarGift starGift, f6c f6cVar) {
        super(eVar, false, false, f6cVar);
        ArrayList arrayList = new ArrayList();
        this.R1 = arrayList;
        this.z2 = new int[2];
        this.A2 = 0.0f;
        D();
        this.n2 = eVar;
        this.t1 = 0.26f;
        this.T1 = user;
        this.S1 = i;
        this.U1 = m65Var;
        this.V1 = starGift;
        this.X1 = new n09(getContext(), null);
        PremiumPreviewFragment.y0(i, arrayList);
        if (m65Var != null || ztc.h(i).p()) {
            this.F2.setVisibility(8);
        }
        p09 p09Var = new p09(j6c.uk, j6c.vk, j6c.wk, j6c.xk, null);
        this.j2 = p09Var;
        p09Var.m = true;
        p09Var.o = 1.0f;
        p09Var.p = 0.0f;
        p09Var.q = 0.0f;
        p09Var.b = 0.0f;
        p09Var.c = 0.0f;
        a1();
        this.m1.setPadding(cm.M(6.0f), 0, cm.M(6.0f), 0);
        this.m1.setOnItemClickListener(new u09(this, i, eVar, (byte) 0));
        l47.d0(i).q1();
        PremiumPreviewFragment.E0("profile");
        jr4 jr4Var = new jr4(getContext());
        this.i2 = jr4Var;
        this.c.addView(jr4Var, zdf.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.G2 = frameLayout;
        this.b.addView(frameLayout, zdf.e(-1, 140, 87));
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        return new kz0(this, (byte) 7);
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131743751, null);
    }

    @Override
    public final void I0(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.R1;
            if (i3 < arrayList.size()) {
                n09 n09Var = this.X1;
                n09Var.a((j19) arrayList.get(i3), false);
                n09Var.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
                ((j19) arrayList.get(i3)).e = i4;
                i4 += n09Var.getMeasuredHeight();
                i3++;
            } else {
                this.Y1 = i4;
                this.c.getLocationOnScreen(this.z2);
                return;
            }
        }
    }

    @Override
    public final void K0(l4b l4bVar) {
        this.S1 = ztc.w0;
        d09 d09Var = new d09(this.K0, getContext(), false);
        d09Var.b(PremiumPreviewFragment.A0(this.S1, null), new k67(this, (byte) 29), false);
        this.F2 = new FrameLayout(getContext());
        View view = new View(getContext());
        m7c.h(j6c.X6, this.K0, view);
        this.F2.addView(view, zdf.c(1.0f, -1));
        view.getLayoutParams().height = 1;
        cm.W3(view, true, 1.0f, true, false);
        if (!ztc.h(this.S1).p() && !(this instanceof q19)) {
            this.F2.addView(d09Var, zdf.d(-1, 48.0f, 16, 16.0f, 0.0f, 16.0f, 0.0f));
            m7c.h(j6c.b5, this.K0, this.F2);
            l4bVar.addView(this.F2, zdf.e(-1, 68, 80));
        }
    }

    @Override
    public final void R(Canvas canvas) {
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
            if (view4 instanceof t3b) {
                drawable = ((t3b) view4).getRightDrawable();
            } else if (view4 instanceof bf2) {
                drawable = ((bf2) view4).Pa;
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
            if (cm.R1()) {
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
            float U1 = cm.U1(f, measuredWidth, i83.h.getInterpolation(this.A2));
            float U12 = cm.U1(f2, measuredHeight2, this.A2);
            float f5 = this.t2;
            float f6 = this.A2;
            float f7 = (f3 * f6) + ((1.0f - f6) * f5);
            canvas.save();
            canvas.scale(f7, f7, U1, U12);
            int i2 = (int) U1;
            int i3 = (int) U12;
            drawable.setBounds(fr1.z(2, i2, drawable), fr1.y(2, i3, drawable), fr1.w(2, i2, drawable), fr1.j(2, i3, drawable));
            drawable.setAlpha((int) ((1.0f - Utilities.i(this.A2, 1.0f, 0.0f)) * 255.0f));
            drawable.draw(canvas);
            drawable.setAlpha(0);
            canvas.restore();
            float U13 = cm.U1(f4, 1.0f, this.A2);
            canvas.scale(U13, U13, U1, U12);
            le9.n(view.getMeasuredHeight(), 2.0f, U12, U1 - (view.getMeasuredWidth() / 2.0f), canvas);
            view.draw(canvas);
            canvas.restore();
        }
    }

    public void U0(y6c y6cVar) {
        y6cVar.addView(this.v2, zdf.q(140, 140, 1.0f, 17, 10, 10, 10, 10));
    }

    public int V0() {
        return 0;
    }

    public View X0(Context context, int i) {
        return null;
    }

    public final SpannableStringBuilder Y0(String str) {
        Integer num = this.o2;
        if (num == null) {
            return cm.P2(str, j6c.o6, this.K0, null, false);
        }
        return cm.N2(str, num.intValue(), null);
    }

    public void Z0(boolean z) {
        String str;
        SpannableStringBuilder spannableStringBuilder;
        TLRPC.Document document;
        SpannableStringBuilder spannableStringBuilder2;
        mi6[] mi6VarArr = this.I2;
        if (mi6VarArr != null && this.J2 != null) {
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = this.x2;
            TLRPC.User user = this.T1;
            if (tL_emojiStatusCollectible != null) {
                String str2 = tL_emojiStatusCollectible.title;
                int lastIndexOf = str2.lastIndexOf(32);
                if (lastIndexOf >= 0) {
                    str2 = str2.substring(0, lastIndexOf);
                }
                this.I2[0].setText(cm.Q2(on6.a0(null, null, 2131743739, gl3.t(user), str2), -1, 0, new s09(this, (byte) 0), null));
                this.J2.setText(cm.V2(on6.M0(2131743737, null)));
            } else if (this.w2 != null) {
                CharSequence Y0 = Y0(on6.a0(null, null, 2131743736, gz2.m(0, user.first_name, user.last_name), "<STICKERSET>"));
                try {
                    Y0 = m14.m(Y0, this.I2[0].getPaint().getFontMetricsInt(), false, null, 0);
                } catch (Exception unused) {
                }
                if (Y0 instanceof SpannableStringBuilder) {
                    spannableStringBuilder = (SpannableStringBuilder) Y0;
                } else {
                    spannableStringBuilder = new SpannableStringBuilder(Y0);
                }
                int indexOf = Y0.toString().indexOf("<STICKERSET>");
                if (indexOf >= 0) {
                    TLRPC.TL_messages_stickerSet n0 = l47.d0(this.S1).n0(this.w2, false);
                    if (n0 != null && !n0.documents.isEmpty()) {
                        document = n0.documents.get(0);
                        if (n0.set != null) {
                            int i = 0;
                            while (true) {
                                if (i >= n0.documents.size()) {
                                    break;
                                } else if (n0.documents.get(i).id == n0.set.thumb_document_id) {
                                    document = n0.documents.get(i);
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
                        spannableStringBuilder2.setSpan(new cn(document, this.I2[0].getPaint().getFontMetricsInt()), 0, spannableStringBuilder2.length(), 33);
                        if (n0 != null && n0.set != null) {
                            spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) n0.set.title);
                        }
                    } else {
                        spannableStringBuilder2 = new SpannableStringBuilder("xxxxxx");
                        spannableStringBuilder2.setSpan(new xm6(cm.M(100.0f), this.I2[0]), 0, spannableStringBuilder2.length(), 33);
                    }
                    spannableStringBuilder.replace(indexOf, indexOf + 12, (CharSequence) spannableStringBuilder2);
                    spannableStringBuilder.setSpan(new a51(this, (byte) 10), indexOf, spannableStringBuilder2.length() + indexOf, 33);
                    this.I2[1].setOnLinkPressListener(new t09(this, (byte) 0));
                    mi6[] mi6VarArr2 = this.I2;
                    if (document != null) {
                        if (mi6VarArr2 != null) {
                            mi6VarArr2[1].setText(spannableStringBuilder);
                            if (this.I2[1].getVisibility() != 0) {
                                mi6[] mi6VarArr3 = this.I2;
                                if (z) {
                                    mi6VarArr3[1].setAlpha(0.0f);
                                    this.I2[1].setVisibility(0);
                                    ViewPropertyAnimator alpha = this.I2[1].animate().alpha(1.0f);
                                    i83 i83Var = i83.f;
                                    wz8.u(alpha, i83Var, 200L);
                                    this.I2[0].animate().alpha(0.0f).setInterpolator(i83Var).setDuration(200L).withEndAction(new s09(this, (byte) 2)).start();
                                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                    ofFloat.addUpdateListener(new v09(this, (byte) 0));
                                    ofFloat.setInterpolator(i83Var);
                                    ofFloat.setDuration(200L);
                                    ofFloat.start();
                                } else {
                                    mi6VarArr3[1].setAlpha(1.0f);
                                    this.I2[1].setVisibility(0);
                                    this.I2[0].setAlpha(0.0f);
                                    this.I2[0].setVisibility(8);
                                }
                            }
                        }
                    } else {
                        mi6VarArr2[0].setText(spannableStringBuilder, (TextView.BufferType) null);
                    }
                }
                this.J2.setText(cm.V2(on6.M0(2131743737, null)));
            } else if (this.y2) {
                mi6VarArr[0].setText(cm.V2(on6.a0(null, null, 2131743738, gz2.m(0, user.first_name, user.last_name))));
                this.J2.setText(cm.V2(on6.a0(null, null, 2131743737, gz2.m(0, user.first_name, user.last_name))));
            } else {
                m65 m65Var = this.U1;
                if (m65Var != null) {
                    if (this.W1) {
                        mi6 mi6Var = mi6VarArr[0];
                        String str3 = "";
                        if (user == null) {
                            str = "";
                        } else {
                            str = user.first_name;
                        }
                        mi6Var.setText(Y0(on6.a0(null, null, 2131743740, str, on6.G(m65Var.d(), "GiftMonths", new Object[0]))));
                        mi6 mi6Var2 = this.J2;
                        if (user != null) {
                            str3 = user.first_name;
                        }
                        mi6Var2.setText(Y0(on6.a0(null, null, 2131743741, str3)));
                    } else if (user != null && !TextUtils.isEmpty(user.first_name) && user.id != 777000) {
                        this.I2[0].setText(Y0(on6.a0(null, null, 2131743743, user.first_name, on6.G(m65Var.d(), "GiftMonths", new Object[0]))));
                        this.J2.setText(cm.V2(on6.M0(2131743744, null)));
                    } else {
                        this.I2[0].setText(Y0(on6.a0(null, null, 2131743742, on6.G(m65Var.d(), "GiftMonths", new Object[0]))));
                        this.J2.setText(cm.V2(on6.M0(2131743744, null)));
                    }
                } else {
                    TL_stars.StarGift starGift = this.V1;
                    if (starGift != null) {
                        mi6VarArr[0].setText(on6.M0(2131749992, null));
                        this.I2[0].setTextSize(1, 20.0f);
                        boolean z2 = starGift.limited_per_user;
                        mi6 mi6Var3 = this.J2;
                        if (z2) {
                            mi6Var3.setText(cm.V2(on6.H(',', "Gift2PremiumSubtitleMany", starGift.per_user_total)));
                        } else {
                            mi6Var3.setText(cm.V2(on6.M0(2131749996, null)));
                        }
                        this.J2.setTextSize(1, 14.0f);
                    } else if (user == null) {
                        mi6VarArr[0].setText(on6.M0(2131743751, null));
                        this.J2.setText(cm.V2(on6.M0(2131743749, null)));
                    } else {
                        mi6VarArr[0].setText(Y0(on6.a0(null, null, 2131743745, gz2.m(0, user.first_name, user.last_name))));
                        this.J2.setText(cm.V2(on6.M0(2131743746, null)));
                    }
                }
            }
            try {
                mi6 mi6Var4 = this.I2[0];
                mi6Var4.setText(m14.m(mi6Var4.getText(), this.I2[0].getPaint().getFontMetricsInt(), false, null, 0));
            } catch (Exception unused2) {
            }
        }
    }

    public void a1() {
        int i = this.Z1;
        int i2 = i + 1;
        this.Z1 = i2;
        this.a2 = i;
        this.d2 = i2;
        int size = this.R1.size() + i2;
        this.e2 = size;
        this.Z1 = size + 1;
        this.f2 = size;
        if (!ztc.h(this.S1).p() && this.U1 == null) {
            int i3 = this.Z1;
            this.Z1 = i3 + 1;
            this.g2 = i3;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.InputStickerSet inputStickerSet;
        if (i == v18.D0 && (inputStickerSet = this.w2) != null && inputStickerSet.id == ((Long) objArr[0]).longValue()) {
            Z0(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        v18.e().k(v18.m1, 4);
        ValueAnimator valueAnimator = this.C2;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        jr4 jr4Var = this.i2;
        if (jr4Var.c) {
            jr4Var.animate().alpha(0.0f).setDuration(150L).start();
        }
    }

    @Override
    public final boolean e0() {
        Drawable drawable;
        if (this.u2 == null) {
            return false;
        }
        this.C2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.A2 = 0.0f;
        this.B2 = true;
        this.m2.invalidate();
        View view = this.u2;
        if (view instanceof t3b) {
            drawable = ((t3b) view).getRightDrawable();
        } else if (view instanceof bf2) {
            bf2 bf2Var = (bf2) view;
            pm pmVar = bf2Var.Pa;
            bf2Var.t2();
            drawable = pmVar;
        } else {
            drawable = null;
        }
        if (drawable != null) {
            drawable.setAlpha(0);
        }
        View view2 = this.u2;
        if (view2 instanceof bf2) {
            ((bf2) view2).t2();
        } else {
            view2.invalidate();
        }
        tf4 tf4Var = this.l2;
        if (tf4Var != null) {
            tf4Var.m(100L);
        }
        this.C2.addUpdateListener(new v09(this, (byte) 1));
        this.C2.addListener(new sf8(this, drawable, (byte) 4));
        this.C2.setDuration(600L);
        this.C2.setInterpolator(i83.h);
        this.C2.start();
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(ztc.w0).b(this, v18.D0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(ztc.w0).n(this, v18.D0);
    }

    @Override
    public final void show() {
        super.show();
        v18.e().k(v18.l1, 4);
        if (this.D2) {
            cm.g3(new s09(this, (byte) 1), 200L);
        }
    }

    @Override
    public final boolean t(Dialog dialog) {
        tf4 tf4Var = this.l2;
        if (tf4Var != null) {
            tf4Var.setDialogVisible(true);
        }
        this.k2.setPaused(true);
        dialog.setOnDismissListener(new rp8(this, (byte) 1));
        dialog.show();
        return true;
    }

    public void W0(View view) {
    }

    public void T0(int i, View view) {
    }

    public z09(e eVar, int i, TLRPC.User user, f6c f6cVar) {
        this(eVar, i, user, null, null, f6cVar);
    }
}
