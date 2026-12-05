package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class xc6 extends FrameLayout implements evb {
    public final zc6 E;
    public final bi0 a;
    public final SpannableStringBuilder b;
    public final gi2 c;
    public final TextView d;
    public final gi2 e;
    public final TextView f;
    public final n5a h;
    public final vc6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    public xc6(zc6 zc6Var, Context context) {
        super(context);
        int i;
        int i2;
        this.E = zc6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        linearLayout.setGravity(i);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        zt2.s(textView, 1, 15.0f);
        int i3 = lvb.L6;
        jwb.X(textView, i3, null);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2);
        textView.setText(ag6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, j0f.r(-2, -2, 16));
        gi2 gi2Var = new gi2(context, true, false, false);
        gi2Var.w = lvb.b0(pl.M(4.0f), lvb.p1(0.15f, lvb.w0(null, i3, false)));
        this.c = gi2Var;
        gi2Var.setTypeface(pl.o());
        gi2Var.setPadding(pl.M(5.33f), pl.M(2.0f), pl.M(5.33f), pl.M(2.0f));
        gi2Var.setTextSize(pl.M(12.0f));
        jwb.U(gi2Var, i3, null);
        linearLayout.addView(gi2Var, j0f.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, j0f.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        n5a n5aVar = new n5a(null, context, true);
        this.h = n5aVar;
        n5aVar.setReportChanges(true);
        n5aVar.setDelegate(new or3(this));
        n5aVar.setProgress(rc6.c() / 100.0f);
        n5aVar.setImportantForAccessibility(2);
        addView(n5aVar, j0f.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i4 = lvb.y6;
        textView2.setTextColor(lvb.w0(null, i4, false));
        textView2.setGravity(3);
        textView2.setText(ag6.M0(2131748617, null));
        frameLayout.addView(textView2, j0f.e(-2, -2, 19));
        gi2 gi2Var2 = new gi2(this, context);
        this.e = gi2Var2;
        gi2Var2.b(0.45f, 240L, j63.h);
        gi2Var2.setGravity(1);
        gi2Var2.setTextSize(pl.M(13.0f));
        jwb.U(gi2Var2, lvb.n6, null);
        frameLayout.addView(gi2Var2, j0f.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        bi0 bi0Var = new bi0();
        this.a = bi0Var;
        bi0Var.a = gi2Var2.getPaint();
        bi0Var.f = pl.M(1.5f);
        bi0Var.setBounds(pl.M(3.0f), pl.M(-20.0f), pl.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(bi0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(lvb.w0(null, i4, false));
        textView3.setGravity(5);
        textView3.setText(ag6.M0(2131748616, null));
        frameLayout.addView(textView3, j0f.e(-2, -2, 21));
        addView(frameLayout, j0f.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new vc6(this, (byte) 0);
        a();
    }

    public final void a() {
        int i;
        boolean z;
        float f;
        float f2;
        int c = rc6.c();
        gi2 gi2Var = this.e;
        gi2Var.a();
        if (c <= 0) {
            gi2Var.c(ag6.M0(2131748619, null), !ag6.a0, true);
        } else if (c >= 100) {
            gi2Var.c(ag6.M0(2131748618, null), !ag6.a0, true);
        } else {
            float f3 = c;
            this.a.a(true, f3 / 100.0f);
            gi2Var.c(pl.I2(ag6.M0(2131748610, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f3))), this.b), "%s"), !ag6.a0, true);
        }
        if (rc6.f()) {
            i = 2131748616;
        } else {
            i = 2131748617;
        }
        String upperCase = ag6.M0(i, null).toUpperCase();
        gi2 gi2Var2 = this.c;
        gi2Var2.setText(upperCase);
        if (c > 0 && c < 100) {
            z = true;
        } else {
            z = false;
        }
        float f4 = 0.0f;
        if (z != this.r) {
            this.r = z;
            gi2Var2.clearAnimation();
            ViewPropertyAnimator animate = gi2Var2.animate();
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            xq8.t(animate.alpha(f2), j63.h, 220L);
        }
        if (c >= 100) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (this.s != f) {
            this.s = f;
            ValueAnimator valueAnimator = this.w;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.w = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.s, f);
            this.w = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final xc6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    xc6 xc6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = xc6Var.f;
                            int w0 = lvb.w0(null, lvb.y6, false);
                            int w02 = lvb.w0(null, lvb.n6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            xc6Var.s = floatValue;
                            textView.setTextColor(mo2.f(floatValue, w0, w02));
                            return;
                        default:
                            TextView textView2 = xc6Var.d;
                            int w03 = lvb.w0(null, lvb.y6, false);
                            int w04 = lvb.w0(null, lvb.n6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            xc6Var.x = floatValue2;
                            textView2.setTextColor(mo2.f(floatValue2, w03, w04));
                            return;
                    }
                }
            });
            this.w.addListener(new wc6(this, f, (byte) 0));
            this.w.setInterpolator(j63.h);
            this.w.setDuration(320L);
            this.w.start();
        }
        if (c <= 0) {
            f4 = 1.0f;
        }
        if (this.x != f4) {
            this.x = f4;
            ValueAnimator valueAnimator2 = this.y;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.y = null;
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(this.x, f4);
            this.y = ofFloat2;
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                public final xc6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    xc6 xc6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = xc6Var.f;
                            int w0 = lvb.w0(null, lvb.y6, false);
                            int w02 = lvb.w0(null, lvb.n6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            xc6Var.s = floatValue;
                            textView.setTextColor(mo2.f(floatValue, w0, w02));
                            return;
                        default:
                            TextView textView2 = xc6Var.d;
                            int w03 = lvb.w0(null, lvb.y6, false);
                            int w04 = lvb.w0(null, lvb.n6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            xc6Var.x = floatValue2;
                            textView2.setTextColor(mo2.f(floatValue2, w03, w04));
                            return;
                    }
                }
            });
            this.y.addListener(new wc6(this, f4, (byte) 1));
            this.y.setInterpolator(j63.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.y6));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(112.0f), 1073741824));
    }

    @Override
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        this.n.onPopulateAccessibilityEvent(this, accessibilityEvent);
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return this.n.performAccessibilityAction(this, i, bundle);
    }

    @Override
    public final void updateColors() {
        ValueAnimator valueAnimator;
        TextView textView = this.f;
        if (textView != null) {
            try {
                ValueAnimator valueAnimator2 = this.w;
                if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
                    textView.setTextColor(mo2.f(this.s, lvb.w0(null, lvb.y6, false), lvb.w0(null, lvb.n6, false)));
                }
            } catch (Exception e) {
                ef4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(mo2.f(this.x, lvb.w0(null, lvb.y6, false), lvb.w0(null, lvb.n6, false)));
        }
        gi2 gi2Var = this.c;
        if (gi2Var != null) {
            gi2Var.invalidate();
        }
    }
}
