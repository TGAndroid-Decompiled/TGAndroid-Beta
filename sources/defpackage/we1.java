package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class we1 extends FrameLayout {
    public static final int f = 0;
    public final s76 a;
    public final ve1 b;
    public Integer c;
    public ValueAnimator d;
    public final xe1 e;

    public we1(xe1 xe1Var, Activity activity) {
        super(activity);
        int i;
        this.e = xe1Var;
        xe1Var.G = this;
        setPadding(gl.M(18.0f), gl.M(10.0f), gl.M(18.0f), gl.M(17.0f));
        setClipChildren(false);
        s76 s76Var = new s76(activity, null);
        this.a = s76Var;
        s76Var.setTextSize(1, 15.0f);
        int i2 = pqb.F6;
        nrb.X(s76Var, i2, null);
        if (sc6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        s76Var.setGravity(i);
        int i3 = pqb.J6;
        nrb.G(s76Var, i3, null);
        int i4 = pqb.K6;
        nrb.C(s76Var, i4, null);
        s76Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        ve1 ve1Var = new ve1((byte) 0, activity, this);
        xe1Var.H = ve1Var;
        this.b = ve1Var;
        ve1Var.setTextSize(1, 15.0f);
        nrb.X(ve1Var, i2, null);
        ve1Var.setGravity(sc6.a0 ? 5 : 3);
        nrb.G(ve1Var, i3, null);
        nrb.C(ve1Var, i4, null);
        ve1Var.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
        addView(s76Var, que.e(-1, -2, 48));
        addView(ve1Var, que.e(-1, -2, 48));
        if (xe1Var.y != 0) {
            String M0 = sc6.M0(2131752911, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new xac("https://fragment.com", (hpb) null), indexOf, lastIndexOf - 1, 33);
            }
            s76Var.setText(spannableStringBuilder);
            return;
        }
        s76Var.setText(gl.T2(sc6.M0(2131743307, null)));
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
        int M = gl.M(27.0f);
        s76 s76Var = this.a;
        int height = s76Var.getHeight() + M;
        if (ve1Var.getVisibility() == 0 && !TextUtils.isEmpty(ve1Var.getText())) {
            i = gl.M(8.0f) + ve1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = s76Var.getTranslationY();
        if (ve1Var.getVisibility() == 0 && !TextUtils.isEmpty(ve1Var.getText())) {
            f2 = gl.M(8.0f) + ve1Var.getMeasuredHeight();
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
                we1Var.a.setTranslationY(gl.S1(translationY, f3, floatValue));
                we1Var.c = Integer.valueOf(gl.V1(floatValue, i2, i3));
                we1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(t43.h);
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
