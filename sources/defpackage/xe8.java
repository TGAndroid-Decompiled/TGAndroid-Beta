package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class xe8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final PhotoViewer b;

    public xe8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.i3.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                CropAreaView cropAreaView = photoViewer.D1.b.a;
                float S1 = ol.S1(photoViewer.Z5, photoViewer.d6, photoViewer.k6);
                float S12 = ol.S1(photoViewer.W5, photoViewer.b6, photoViewer.k6);
                float S13 = ol.S1(photoViewer.X5, photoViewer.c6, photoViewer.k6);
                cropAreaView.o0 = 0.0f;
                cropAreaView.p0 = S1;
                cropAreaView.q0 = S12;
                cropAreaView.r0 = S13;
                cropAreaView.invalidate();
                return;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer.M1.x0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.e9;
                photoViewer.M1.setOffsetTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.e9;
                photoViewer.D2();
                return;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.e9;
                photoViewer.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.e9;
                kh8 kh8Var = photoViewer.M1;
                if (kh8Var != null) {
                    kh8Var.X0.invalidate();
                    return;
                }
                return;
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.e9;
                photoViewer.M1.x0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                Drawable[] drawableArr9 = PhotoViewer.e9;
                photoViewer.M1.setOffsetTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                Drawable[] drawableArr10 = PhotoViewer.e9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.Y5 = floatValue;
                kh8 kh8Var2 = photoViewer.M1;
                if (kh8Var2 != null && Math.abs(floatValue - kh8Var2.R1) > 0.1f) {
                    kh8Var2.R1 = floatValue;
                    kh8Var2.z0(kh8Var2.C0, kh8Var2.D0, kh8Var2.E0, kh8Var2.H0, kh8Var2.I0);
                }
                photoViewer.f0.invalidate();
                return;
            case 10:
                Drawable[] drawableArr11 = PhotoViewer.e9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.H0();
                return;
            case 11:
                Drawable[] drawableArr12 = PhotoViewer.e9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 12:
                Drawable[] drawableArr13 = PhotoViewer.e9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 13:
                Drawable[] drawableArr14 = PhotoViewer.e9;
                photoViewer.X0[0].e(1, ((Float) valueAnimator.getAnimatedValue()).floatValue(), false);
                return;
            default:
                Drawable[] drawableArr15 = PhotoViewer.e9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
