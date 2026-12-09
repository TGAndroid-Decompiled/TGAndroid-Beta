package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class z12 extends FrameLayout {
    public final byte a;
    public final f32 b;

    public z12(f32 f32Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = f32Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                canvas.save();
                canvas.clipRect(0.0f, this.b.Z2, getMeasuredWidth(), getMeasuredHeight());
                super.dispatchDraw(canvas);
                canvas.restore();
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                f32 f32Var = this.b;
                if (f32Var.L1.getAlpha() > 0.0f) {
                    int top = f32Var.M1.getTop() + f32Var.o3.a;
                    float f = f32Var.a3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = f32Var.b3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = f32Var.a3 - (f2 + f32Var.Z2);
                            f32Var.Z2 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            f32Var.b3 = ofFloat;
                            ofFloat.addUpdateListener(new eq1(this, (byte) 4));
                            f32Var.b3.setInterpolator(t63.f);
                            f32Var.b3.setDuration(200L);
                            f32Var.b3.start();
                            f32Var.a3 = 0.0f;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 2:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                f32 f32Var = this.b;
                t22 t22Var = f32Var.H1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = f32Var.p1;
                if (t22Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(kh6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    l52 l52Var = f32Var.v1;
                    if (t22Var == l52Var) {
                        accessibilityNodeInfo.setText(kh6.G(l52Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        p32 p32Var = f32Var.r1;
                        if (t22Var == p32Var) {
                            accessibilityNodeInfo.setText(kh6.G(p32Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
                        }
                    }
                }
                accessibilityNodeInfo.setClassName(Button.class.getName());
                accessibilityNodeInfo.setLongClickable(true);
                accessibilityNodeInfo.setClickable(true);
                return;
            default:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                f32 f32Var = this.b;
                if (f32Var.I0 && f32Var.J0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), bm.M(36.0f) + (bm.M(80.0f) * Integer.bitCount(f32Var.J0))), 1073741824), i2);
                    return;
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        switch (this.a) {
            case 1:
                super.setAlpha(f);
                invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setTranslationY(float f) {
        switch (this.a) {
            case 0:
                super.setTranslationY(f);
                this.b.H1.s();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}
