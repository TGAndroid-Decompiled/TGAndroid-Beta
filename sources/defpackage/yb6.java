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
public final class yb6 extends FrameLayout implements tue {
    public final ac6 H;
    public final wi0 a;
    public final SpannableStringBuilder b;
    public final zg2 c;
    public final TextView d;
    public final zg2 e;
    public final TextView f;
    public final v2a h;
    public final wb6 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public float x;
    public ValueAnimator y;

    public yb6(ac6 ac6Var, Context context) {
        super(context);
        int i;
        int i2;
        this.H = ac6Var;
        LinearLayout linearLayout = new LinearLayout(context);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        linearLayout.setGravity(i);
        linearLayout.setImportantForAccessibility(4);
        TextView textView = new TextView(context);
        os2.t(textView, 1, 15.0f);
        int i3 = ave.F6;
        bwe.X(textView, i3, null);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2);
        textView.setText(rf6.N0("LiteBatteryTitle"));
        linearLayout.addView(textView, g2i.r(-2, -2, 16));
        zg2 zg2Var = new zg2(context, true, false, false);
        zg2Var.w = ave.Z(pm.M(4.0f), ave.q1(0.15f, ave.v0(null, i3, false)));
        this.c = zg2Var;
        zg2Var.setTypeface(pm.o());
        zg2Var.setPadding(pm.M(5.33f), pm.M(2.0f), pm.M(5.33f), pm.M(2.0f));
        zg2Var.setTextSize(pm.M(12.0f));
        bwe.U(zg2Var, i3, null);
        linearLayout.addView(zg2Var, g2i.t(-2, 17, 16, 6, 1, 0, 0));
        addView(linearLayout, g2i.d(-1, -2.0f, 55, 21.0f, 17.0f, 21.0f, 0.0f));
        v2a v2aVar = new v2a(null, context, true);
        this.h = v2aVar;
        v2aVar.setReportChanges(true);
        v2aVar.setDelegate(new lh3(this, (byte) 18));
        v2aVar.setProgress(a3i.c() / 100.0f);
        v2aVar.setImportantForAccessibility(2);
        addView(v2aVar, g2i.d(-1, 44.0f, 48, 6.0f, 68.0f, 6.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setImportantForAccessibility(4);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i4 = ave.s6;
        textView2.setTextColor(ave.v0(null, i4, false));
        textView2.setGravity(3);
        textView2.setText(rf6.M0(2131748510, null));
        frameLayout.addView(textView2, g2i.e(-2, -2, 19));
        zg2 zg2Var2 = new zg2(this, context);
        this.e = zg2Var2;
        zg2Var2.b(0.45f, 240L, t43.h);
        zg2Var2.setGravity(1);
        zg2Var2.setTextSize(pm.M(13.0f));
        bwe.U(zg2Var2, ave.h6, null);
        frameLayout.addView(zg2Var2, g2i.e(-2, -2, 17));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("b");
        this.b = spannableStringBuilder;
        wi0 wi0Var = new wi0();
        this.a = wi0Var;
        wi0Var.a = zg2Var2.getPaint();
        wi0Var.f = pm.M(1.5f);
        wi0Var.setBounds(pm.M(3.0f), pm.M(-20.0f), pm.M(23.0f), 0);
        spannableStringBuilder.setSpan(new ImageSpan(wi0Var, 0), 0, spannableStringBuilder.length(), 33);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setTextColor(ave.v0(null, i4, false));
        textView3.setGravity(5);
        textView3.setText(rf6.M0(2131748509, null));
        frameLayout.addView(textView3, g2i.e(-2, -2, 21));
        addView(frameLayout, g2i.d(-1, -2.0f, 55, 21.0f, 52.0f, 21.0f, 0.0f));
        this.n = new wb6(this, (byte) 0);
        a();
    }

    public final void a() {
        int i;
        boolean z;
        float f;
        float f2;
        int c = a3i.c();
        zg2 zg2Var = this.e;
        zg2Var.a();
        if (c <= 0) {
            zg2Var.c(rf6.M0(2131748512, null), !rf6.a0, true);
        } else if (c >= 100) {
            zg2Var.c(rf6.M0(2131748511, null), !rf6.a0, true);
        } else {
            float f3 = c;
            this.a.a(true, f3 / 100.0f);
            zg2Var.c(pm.L2(rf6.M0(2131748503, null), TextUtils.concat(String.format("%d%% ", Integer.valueOf(Math.round(f3))), this.b), "%s"), !rf6.a0, true);
        }
        if (a3i.f()) {
            i = 2131748509;
        } else {
            i = 2131748510;
        }
        String upperCase = rf6.M0(i, null).toUpperCase();
        zg2 zg2Var2 = this.c;
        zg2Var2.setText(upperCase);
        if (c > 0 && c < 100) {
            z = true;
        } else {
            z = false;
        }
        float f4 = 0.0f;
        if (z != this.r) {
            this.r = z;
            zg2Var2.clearAnimation();
            ViewPropertyAnimator animate = zg2Var2.animate();
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            qp8.u(animate.alpha(f2), t43.h, 220L);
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
                public final yb6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    byte b = r2;
                    yb6 yb6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = yb6Var.f;
                            int v0 = ave.v0(null, ave.s6, false);
                            int v02 = ave.v0(null, ave.h6, false);
                            float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            yb6Var.s = floatValue;
                            textView.setTextColor(en2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = yb6Var.d;
                            int v03 = ave.v0(null, ave.s6, false);
                            int v04 = ave.v0(null, ave.h6, false);
                            float floatValue2 = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                            yb6Var.x = floatValue2;
                            textView2.setTextColor(en2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.w.addListener(new xb6(this, f, (byte) 0));
            this.w.setInterpolator(t43.h);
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
                public final yb6 b;

                {
                    this.b = this;
                }

                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator22) {
                    byte b = r2;
                    yb6 yb6Var = this.b;
                    switch (b) {
                        case 0:
                            TextView textView = yb6Var.f;
                            int v0 = ave.v0(null, ave.s6, false);
                            int v02 = ave.v0(null, ave.h6, false);
                            float floatValue = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            yb6Var.s = floatValue;
                            textView.setTextColor(en2.f(floatValue, v0, v02));
                            return;
                        default:
                            TextView textView2 = yb6Var.d;
                            int v03 = ave.v0(null, ave.s6, false);
                            int v04 = ave.v0(null, ave.h6, false);
                            float floatValue2 = ((Float) valueAnimator22.getAnimatedValue()).floatValue();
                            yb6Var.x = floatValue2;
                            textView2.setTextColor(en2.f(floatValue2, v03, v04));
                            return;
                    }
                }
            });
            this.y.addListener(new xb6(this, f4, (byte) 1));
            this.y.setInterpolator(t43.h);
            this.y.setDuration(320L);
            this.y.start();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.s6));
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.n.onInitializeAccessibilityNodeInfo(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(112.0f), 1073741824));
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
                    textView.setTextColor(en2.f(this.s, ave.v0(null, ave.s6, false), ave.v0(null, ave.h6, false)));
                }
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null && ((valueAnimator = this.y) == null || !valueAnimator.isRunning())) {
            textView2.setTextColor(en2.f(this.x, ave.v0(null, ave.s6, false), ave.v0(null, ave.h6, false)));
        }
        zg2 zg2Var = this.c;
        if (zg2Var != null) {
            zg2Var.invalidate();
        }
    }
}
