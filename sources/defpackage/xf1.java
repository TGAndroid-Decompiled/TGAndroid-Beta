package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class xf1 extends FrameLayout {
    public static final int f = 0;
    public final aa6 a;
    public final wf1 b;
    public Integer c;
    public ValueAnimator d;
    public final yf1 e;

    public xf1(yf1 yf1Var, Activity activity) {
        super(activity);
        int i;
        this.e = yf1Var;
        yf1Var.J = this;
        setPadding(pm.M(18.0f), pm.M(10.0f), pm.M(18.0f), pm.M(17.0f));
        setClipChildren(false);
        aa6 aa6Var = new aa6(activity, null);
        this.a = aa6Var;
        aa6Var.setTextSize(1, 15.0f);
        int i2 = ave.z6;
        bwe.X(aa6Var, i2, null);
        if (rf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        aa6Var.setGravity(i);
        int i3 = ave.D6;
        bwe.G(aa6Var, i3, null);
        int i4 = ave.E6;
        bwe.C(aa6Var, i4, null);
        aa6Var.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        wf1 wf1Var = new wf1((byte) 0, activity, this);
        yf1Var.K = wf1Var;
        this.b = wf1Var;
        wf1Var.setTextSize(1, 15.0f);
        bwe.X(wf1Var, i2, null);
        wf1Var.setGravity(rf6.a0 ? 5 : 3);
        bwe.G(wf1Var, i3, null);
        bwe.C(wf1Var, i4, null);
        wf1Var.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
        addView(aa6Var, g2i.e(-1, -2, 48));
        addView(wf1Var, g2i.e(-1, -2, 48));
        if (yf1Var.y != 0) {
            String M0 = rf6.M0(2131752881, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new eff("https://fragment.com", (qte) null), indexOf, lastIndexOf - 1, 33);
            }
            aa6Var.setText(spannableStringBuilder);
            return;
        }
        aa6Var.setText(pm.X2(rf6.M0(2131743073, null)));
    }

    public final void a() {
        int intValue;
        int i;
        float f2;
        wf1 wf1Var = this.b;
        if (wf1Var.getVisibility() == 0) {
            wf1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), -2137483649);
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
        int M = pm.M(27.0f);
        aa6 aa6Var = this.a;
        int height = aa6Var.getHeight() + M;
        if (wf1Var.getVisibility() == 0 && !TextUtils.isEmpty(wf1Var.getText())) {
            i = pm.M(8.0f) + wf1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = aa6Var.getTranslationY();
        if (wf1Var.getVisibility() == 0 && !TextUtils.isEmpty(wf1Var.getText())) {
            f2 = pm.M(8.0f) + wf1Var.getMeasuredHeight();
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
                xf1 xf1Var = xf1.this;
                xf1Var.a.setTranslationY(pm.V1(translationY, f3, floatValue));
                xf1Var.c = Integer.valueOf(pm.Y1(floatValue, i2, i3));
                xf1Var.requestLayout();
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
