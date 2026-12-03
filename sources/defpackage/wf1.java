package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
public final class wf1 extends FrameLayout {
    public static final int f = 0;
    public final oa6 a;
    public final vf1 b;
    public Integer c;
    public ValueAnimator d;
    public final xf1 e;

    public wf1(xf1 xf1Var, Activity activity) {
        super(activity);
        int i;
        this.e = xf1Var;
        xf1Var.G = this;
        setPadding(pl.M(18.0f), pl.M(10.0f), pl.M(18.0f), pl.M(17.0f));
        setClipChildren(false);
        oa6 oa6Var = new oa6(activity, null);
        this.a = oa6Var;
        oa6Var.setTextSize(1, 15.0f);
        int i2 = wtb.F6;
        uub.X(oa6Var, i2, null);
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        oa6Var.setGravity(i);
        int i3 = wtb.J6;
        uub.G(oa6Var, i3, null);
        int i4 = wtb.K6;
        uub.C(oa6Var, i4, null);
        oa6Var.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
        vf1 vf1Var = new vf1((byte) 0, activity, this);
        xf1Var.H = vf1Var;
        this.b = vf1Var;
        vf1Var.setTextSize(1, 15.0f);
        uub.X(vf1Var, i2, null);
        vf1Var.setGravity(qf6.a0 ? 5 : 3);
        uub.G(vf1Var, i3, null);
        uub.C(vf1Var, i4, null);
        vf1Var.setPadding(pl.M(3.0f), 0, pl.M(3.0f), 0);
        addView(oa6Var, sye.e(-1, -2, 48));
        addView(vf1Var, sye.e(-1, -2, 48));
        if (xf1Var.y != 0) {
            String M0 = qf6.M0(2131752911, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                spannableStringBuilder.setSpan(new gec("https://fragment.com", (psb) null), indexOf, lastIndexOf - 1, 33);
            }
            oa6Var.setText(spannableStringBuilder);
            return;
        }
        oa6Var.setText(pl.U2(qf6.M0(2131743298, null)));
    }

    public final void a() {
        int intValue;
        int i;
        float f2;
        vf1 vf1Var = this.b;
        if (vf1Var.getVisibility() == 0) {
            vf1Var.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), -2137483649);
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
        int M = pl.M(27.0f);
        oa6 oa6Var = this.a;
        int height = oa6Var.getHeight() + M;
        if (vf1Var.getVisibility() == 0 && !TextUtils.isEmpty(vf1Var.getText())) {
            i = pl.M(8.0f) + vf1Var.getMeasuredHeight();
        } else {
            i = 0;
        }
        final int i3 = height + i;
        final float translationY = oa6Var.getTranslationY();
        if (vf1Var.getVisibility() == 0 && !TextUtils.isEmpty(vf1Var.getText())) {
            f2 = pl.M(8.0f) + vf1Var.getMeasuredHeight();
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
                wf1 wf1Var = wf1.this;
                wf1Var.a.setTranslationY(pl.T1(translationY, f3, floatValue));
                wf1Var.c = Integer.valueOf(pl.W1(floatValue, i2, i3));
                wf1Var.requestLayout();
            }
        });
        this.d.setDuration(200L);
        this.d.setInterpolator(k63.h);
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
