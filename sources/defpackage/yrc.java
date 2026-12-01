package defpackage;

import android.animation.ValueAnimator;
public final class yrc implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final zrc b;

    public yrc(zrc zrcVar, byte b) {
        this.a = b;
        this.b = zrcVar;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        zrc zrcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zrcVar.d = intValue;
                zrcVar.e = intValue;
                zrcVar.f = intValue;
                zrcVar.h = intValue;
                zrcVar.n = intValue;
                zrcVar.invalidate();
                return;
            default:
                zrcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zrcVar.d = gl.V1(floatValue, zrcVar.G, gl.M(56.0f));
                zrcVar.e = gl.V1(floatValue, zrcVar.G, gl.M(36.0f));
                zrcVar.f = gl.V1(floatValue, zrcVar.G, gl.M(60.0f));
                zrcVar.h = gl.V1(floatValue, zrcVar.G, gl.M(36.0f));
                zrcVar.n = gl.V1(floatValue, zrcVar.G, gl.M(64.0f));
                zrcVar.r = gl.V1(floatValue, 0, gl.M(50.0f));
                zrcVar.s = gl.V1(floatValue, 0, gl.M(20.0f));
                zrcVar.w = gl.V1(floatValue, 0, 0);
                zrcVar.x = gl.V1(floatValue, 0, gl.M(-20.0f));
                zrcVar.y = gl.V1(floatValue, 0, gl.M(-40.0f));
                zrcVar.invalidate();
                return;
        }
    }
}
