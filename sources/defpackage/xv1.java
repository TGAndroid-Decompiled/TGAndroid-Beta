package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.s;
public final class xv1 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final wf2 b;
    public final zv1 c;

    public xv1(zv1 zv1Var, wf2 wf2Var, byte b) {
        this.a = b;
        this.c = zv1Var;
        this.b = wf2Var;
    }

    @Override
    public final boolean onPreDraw() {
        int[] iArr;
        float f;
        byte b = this.a;
        wf2 wf2Var = this.b;
        float f2 = 0.0f;
        zv1 zv1Var = this.c;
        switch (b) {
            case 0:
                MediaController.x().n0(false);
                wf2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ImageReceiver photoImage = wf2Var.getPhotoImage();
                float f3 = photoImage.Q0;
                rx1 rx1Var = zv1Var.U;
                RectF cameraRect = rx1Var.u3.getCameraRect();
                final float width = f3 / cameraRect.width();
                wf2Var.getTransitionParams().y0 = true;
                wf2Var.setAlpha(0.0f);
                wf2Var.setTimeAlpha(0.0f);
                wf2Var.getLocationOnScreen(r11);
                int[] iArr2 = {(int) ((photoImage.O0 - wf2Var.getAnimationOffsetX()) + iArr2[0]), (int) (((photoImage.P0 + wf2Var.getPaddingTop()) - wf2Var.getTranslationY()) + iArr2[1])};
                final n36 cameraContainer = rx1Var.u3.getCameraContainer();
                cameraContainer.getLocationOnScreen(new int[2]);
                cameraContainer.setPivotX(cameraRect.left - iArr[0]);
                cameraContainer.setPivotY(cameraRect.top - iArr[1]);
                cameraContainer.setImageReceiver(photoImage);
                AnimatorSet animatorSet = new AnimatorSet();
                float centerX = cameraRect.centerX();
                float centerY = cameraRect.centerY();
                float f4 = (f3 / 2.0f) + iArr2[0];
                float f5 = (photoImage.R0 / 2.0f) + iArr2[1];
                float translationX = cameraContainer.getTranslationX() + (centerX - iArr[0]);
                float translationY = cameraContainer.getTranslationY() + (centerY - iArr[1]);
                cameraContainer.setOutlineProvider(new wv1(translationX, cameraRect.width() / 2.0f, translationY));
                AnimatorSet animatorSet2 = new AnimatorSet();
                View buttonsLayout = rx1Var.u3.getButtonsLayout();
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(buttonsLayout, property, 0.0f), ObjectAnimator.ofInt(rx1Var.u3.getPaint(), sp.b, 0), ObjectAnimator.ofFloat(rx1Var.u3.getMuteImageView(), property, 0.0f));
                animatorSet2.setDuration(200L);
                animatorSet2.setInterpolator(d93.h);
                final float f6 = f4 - centerX;
                final float f7 = f5 - centerY;
                cameraContainer.setPivotX(translationX);
                cameraContainer.setPivotY(translationY);
                final float translationX2 = cameraContainer.getTranslationX();
                final float translationY2 = cameraContainer.getTranslationY();
                float max = Math.max(1.0f, (float) Math.hypot(f6, f7));
                final float f8 = 0.35f * f6;
                final float min = Math.min(0.0f, f7) - (0.14f * max);
                final float f9 = max / 0.3f;
                final float translationZ = cameraContainer.getTranslationZ();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.setDuration(640L);
                ofFloat.setInterpolator(new LinearInterpolator());
                final float[] fArr = {-1.0f};
                ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        float d;
                        float f10;
                        float f11;
                        float animatedFraction = (valueAnimator.getAnimatedFraction() * 640.0f) / 1000.0f;
                        if (valueAnimator.getAnimatedFraction() >= 1.0f) {
                            d = 1.0f;
                        } else {
                            d = ale.d(animatedFraction, 0.5f, 0.74f);
                        }
                        float f12 = 2.0f * d * (1.0f - d);
                        float f13 = d * d;
                        float f14 = (f6 * f13) + (f8 * f12);
                        float f15 = (f13 * f7) + (f12 * min);
                        float[] fArr2 = fArr;
                        float f16 = fArr2[0];
                        if (f16 >= 0.0f && animatedFraction > f16) {
                            float f17 = animatedFraction - f16;
                            f10 = (f14 - fArr2[1]) / f17;
                            f11 = (f15 - fArr2[2]) / f17;
                        } else {
                            f10 = 0.0f;
                            f11 = 0.0f;
                        }
                        fArr2[0] = animatedFraction;
                        fArr2[1] = f14;
                        fArr2[2] = f15;
                        double d2 = f10;
                        double d3 = f11;
                        float hypot = (float) Math.hypot(d2, d3);
                        float f18 = f9;
                        float min2 = Math.min(hypot / f18, 1.0f);
                        float z = kl4.z(width, 1.0f, d, 1.0f);
                        float f19 = (min2 * 0.1f) + 1.0f;
                        double atan2 = (float) Math.atan2(d3, d2);
                        float cos = (float) (Math.cos(atan2) * Math.cos(atan2));
                        float f20 = 1.0f - cos;
                        float f21 = (f20 / f19) + (f19 * cos);
                        float f22 = (cos / f19) + (f20 * f19);
                        float max2 = Math.max(-1.0f, Math.min(1.0f, f10 / f18)) * 0.12f;
                        float f23 = translationX2 + f14;
                        n36 n36Var = cameraContainer;
                        n36Var.setTranslationX(f23);
                        n36Var.setTranslationY(translationY2 + f15);
                        int i = (hypot > 0.0f ? 1 : (hypot == 0.0f ? 0 : -1));
                        if (i <= 0) {
                            f21 = 1.0f;
                        }
                        n36Var.setScaleX(f21 * z);
                        if (i <= 0) {
                            f22 = 1.0f;
                        }
                        n36Var.setScaleY(z * f22);
                        n36Var.setRotation((float) Math.toDegrees(max2));
                        n36Var.setTranslationZ((an.M(14.0f) * ((float) Math.sin(Math.max(0.0f, Math.min(1.0f, d)) * 3.141592653589793d))) + translationZ);
                    }
                });
                animatorSet.playTogether(ofFloat, animatorSet2);
                s sVar = rx1Var.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(true);
                }
                animatorSet.addListener(new v5(this, cameraContainer, (byte) 9));
                animatorSet.start();
                return true;
            default:
                rx1 rx1Var2 = zv1Var.U;
                wf2Var.getViewTreeObserver().removeOnPreDrawListener(this);
                rh7 rh7Var = wf2Var.getMessageObject().N1;
                if (rh7Var != null) {
                    rx1Var2.K6.add(wf2Var);
                    ImageReceiver photoImage2 = wf2Var.getPhotoImage();
                    float f10 = photoImage2.Q0;
                    if (rh7Var.h) {
                        f = 1.0f;
                    } else {
                        f = rh7Var.c / f10;
                    }
                    wf2Var.getTransitionParams().y0 = true;
                    wf2Var.getLocationInWindow(r10);
                    int[] iArr3 = {0, (int) (iArr3[1] - wf2Var.getTranslationY())};
                    if (rx1Var2.e0.g1()) {
                        iArr3[1] = an.M(48.0f) + iArr3[1];
                    }
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    po poVar = new po("p1", (byte) 8);
                    yv1 yv1Var = new yv1(this, (byte) 0);
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    animatorSet4.playTogether(ObjectAnimator.ofFloat(rh7Var, poVar, f, 1.0f), ObjectAnimator.ofFloat(rh7Var, new yv1(this, (byte) 1), 0.0f, 1.0f));
                    float f11 = rh7Var.a;
                    float f12 = iArr3[0];
                    if (!rh7Var.h) {
                        f2 = photoImage2.q();
                    }
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(rh7Var, yv1Var, f11, f12 + f2), animatorSet4);
                    animatorSet3.setInterpolator(d93.h);
                    animatorSet3.setDuration(460L);
                    animatorSet3.addListener(new k01(this, (byte) 12));
                    animatorSet3.start();
                    yv1 yv1Var2 = new yv1(this, (byte) 2);
                    AnimatorSet animatorSet5 = new AnimatorSet();
                    animatorSet5.playTogether(ObjectAnimator.ofFloat(rh7Var, yv1Var2, 0.0f, 1.0f));
                    animatorSet5.setDuration(100L);
                    animatorSet5.setStartDelay(150L);
                    animatorSet5.setInterpolator(new DecelerateInterpolator());
                    animatorSet5.start();
                }
                return true;
        }
    }
}
