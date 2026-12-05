package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
public final class zpc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final mqc b;

    public zpc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                mqcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = mqcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (mqcVar.E) {
                        mqcVar.E(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        View view2 = viewArr[0];
                        mqcVar.E(view2, (-view2.getMeasuredWidth()) * floatValue);
                    } else {
                        mqcVar.E(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        View view3 = viewArr[0];
                        mqcVar.E(view3, view3.getMeasuredWidth() * floatValue);
                    }
                    mqcVar.c = floatValue;
                    mqcVar.w(true);
                    bqc bqcVar = mqcVar.N;
                    if (bqcVar != null) {
                        bqcVar.w.invalidate();
                        mqcVar.N.w.l1();
                        mqcVar.N.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                mqcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                mqcVar.O.onAnimationUpdate(valueAnimator);
                mqcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mqcVar.N.w.l1();
                mqcVar.N.invalidate();
                return;
            default:
                mqcVar.getClass();
                mqcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
