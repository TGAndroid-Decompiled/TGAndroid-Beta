package defpackage;

import android.animation.ValueAnimator;
public final class zeb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final gfb b;
    public final float c;
    public final float d;

    public zeb(gfb gfbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = gfbVar;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        gfb gfbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gfbVar.setScrollY((int) nm.V1(f2, 0.0f, floatValue));
                ffb ffbVar = gfbVar.e0;
                ffbVar.x = nm.V1(f, 0.0f, floatValue);
                ffbVar.invalidate();
                return;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gfbVar.setScrollY((int) nm.V1(f2, Math.min((gfbVar.getMeasuredHeight() - gfbVar.x0) - nm.M(64.0f), gfbVar.u0.getBottom() - gfbVar.getMeasuredHeight()), floatValue2));
                ffb ffbVar2 = gfbVar.e0;
                ffbVar2.x = nm.V1(f, 1.0f, floatValue2);
                ffbVar2.invalidate();
                return;
        }
    }
}
