package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class vy1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public vy1(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        float f = this.c;
        float f2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ((wy1) obj).d;
                chatActivityEnterView.H = f2 * floatValue;
                chatActivityEnterView.C2();
                chatActivityEnterView.R0.setTranslationX(f * floatValue);
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wu4 wu4Var = ((dn3) obj).a;
                wu4Var.d = f2 * floatValue2;
                wu4Var.i = f * floatValue2;
                return;
            case 2:
                f04 f04Var = (f04) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f04Var.L = floatValue3;
                f04Var.K = gl.S1(f2, f, floatValue3);
                f04Var.b.invalidate();
                return;
            case 3:
                z94 z94Var = (z94) obj;
                if (z94Var.h) {
                    DecelerateInterpolator decelerateInterpolator = tn.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    z94Var.d((f * animatedFraction) + f2, animatedFraction);
                    return;
                }
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                CropAreaView cropAreaView = photoViewer.D1.b.a;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * f2;
                float f3 = photoViewer.Z5;
                cropAreaView.o0 = floatValue4;
                cropAreaView.p0 = ((photoViewer.d6 - f3) * photoViewer.k6) + f3;
                cropAreaView.q0 = 0.0f;
                cropAreaView.r0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.D1.c.b(gl.S1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 5:
                ppc ppcVar = (ppc) obj;
                ppcVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + gl.M(28.0f);
                float M2 = f + gl.M(52.0f);
                float f4 = ppcVar.E;
                ppcVar.H = M - (M * f4);
                ppcVar.I = M2 - (f4 * M2);
                ppcVar.invalidate();
                return;
            case 6:
                vgb vgbVar = (vgb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vgbVar.r.setTranslationY(f2 * floatValue5);
                vgbVar.r.b(f * floatValue5);
                return;
            case 7:
                iuc iucVar = (iuc) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iucVar.A = (f2 * floatValue6) + iucVar.g();
                iucVar.B = (f * floatValue6) + (iucVar.k.F * 0.14f);
                if (floatValue6 > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                iucVar.D = z;
                iucVar.a.invalidate();
                return;
            default:
                jwc jwcVar = (jwc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jwcVar.O = f2 * floatValue7;
                jwcVar.P = f * floatValue7;
                return;
        }
    }
}
