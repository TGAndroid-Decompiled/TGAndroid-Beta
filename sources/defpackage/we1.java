package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class we1 extends FrameLayout {
    public static final int f = 0;
    public final v86 a;
    public final ve1 b;
    public Integer c;
    public ValueAnimator d;
    public final xe1 e;

    public we1(xe1 xe1Var, Activity activity) {
        super(activity);
        int i;
        this.e = xe1Var;
        xe1Var.G = this;
        setPadding(hl.M(18.0f), hl.M(10.0f), hl.M(18.0f), hl.M(17.0f));
        setClipChildren(false);
        v86 v86Var = new v86(activity, null);
        this.a = v86Var;
        v86Var.setTextSize(1, 15.0f);
        int i2 = xrb.F6;
        vsb.X(v86Var, i2, null);
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        v86Var.setGravity(i);
        int i3 = xrb.J6;
        vsb.G(v86Var, i3, null);
        int i4 = xrb.K6;
        vsb.C(v86Var, i4, null);
        v86Var.setPadding(hl.M(3.0f), 0, hl.M(3.0f), 0);
        ve1 ve1Var = new ve1((byte) 0, activity, this);
        xe1Var.H = ve1Var;
        this.b = ve1Var;
        ve1Var.setTextSize(1, 15.0f);
        vsb.X(ve1Var, i2, null);
        ve1Var.setGravity(xd6.a0 ? 5 : 3);
        vsb.G(ve1Var, i3, null);
        vsb.C(ve1Var, i4, null);
        ve1Var.setPadding(hl.M(3.0f), 0, hl.M(3.0f), 0);
        addView(v86Var, rwe.e(-1, -2, 48));
        addView(ve1Var, rwe.e(-1, -2, 48));
        if (xe1Var.y != 0) {
            String M0 = xd6.M0(2131752911, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new ecc("https://fragment.com", (pqb) null), indexOf, lastIndexOf - 1, 33);
            }
            v86Var.setText(spannableStringBuilder);
            return;
        }
        v86Var.setText(hl.T2(xd6.M0(2131743307, null)));
    }

    public final void a() {
        int intValue;
        int i;
        float f2;
        ve1 ve1Var = this.b;
        if (ve1Var.getVisibility() == 0) {
            ve1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), -2137483649);
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Integer num = this.c;
        if (num == null) {
            intValue = getMeasuredHeight();
        } else {
            intValue = num.intValue();
        }
        final int i2 = intValue;
        int M = hl.M(27.0f);
        v86 v86Var = this.a;
        int height = v86Var.getHeight() + M;
        if (ve1Var.getVisibility() == 0 && !TextUtils.isEmpty(ve1Var.getText())) {
            i = hl.M(8.0f) + ve1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = v86Var.getTranslationY();
        if (ve1Var.getVisibility() == 0 && !TextUtils.isEmpty(ve1Var.getText())) {
            f2 = hl.M(8.0f) + ve1Var.getMeasuredHeight();
        } else {
            f2 = 0.0f;
        }
        final float f3 = f2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                we1 we1Var = we1.this;
                we1Var.a.setTranslationY(hl.S1(translationY, f3, floatValue));
                we1Var.c = Integer.valueOf(hl.V1(floatValue, i2, i3));
                we1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(v43.h);
        this.d.start();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        Integer num = this.c;
        if (num != null) {
            i2 = View.MeasureSpec.makeMeasureSpec(num.intValue(), 1073741824);
        }
        super.onMeasure(i, i2);
    }
}
