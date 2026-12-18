package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class x22 extends FrameLayout {
    public final byte a;
    public final d42 b;

    public x22(d42 d42Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = d42Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                canvas.save();
                canvas.clipRect(0.0f, this.b.c3, getMeasuredWidth(), getMeasuredHeight());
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
                d42 d42Var = this.b;
                if (d42Var.O1.getAlpha() > 0.0f) {
                    int top = d42Var.P1.getTop() + d42Var.r3.a;
                    float f = d42Var.d3;
                    if (f != 0.0f) {
                        float f2 = top;
                        if (f != f2 + f) {
                            ValueAnimator valueAnimator = d42Var.e3;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            float f3 = d42Var.d3 - (f2 + d42Var.c3);
                            d42Var.c3 = f3;
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, 0.0f);
                            d42Var.e3 = ofFloat;
                            ofFloat.addUpdateListener(new h12(this, (byte) 3));
                            d42Var.e3.setInterpolator(i83.f);
                            d42Var.e3.setDuration(200L);
                            d42Var.e3.start();
                            d42Var.d3 = 0.0f;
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
                d42 d42Var = this.b;
                r32 r32Var = d42Var.K1;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d42Var.s1;
                if (r32Var == chatAttachAlertPhotoLayout) {
                    accessibilityNodeInfo.setText(on6.G(chatAttachAlertPhotoLayout.getSelectedItemsCount(), "AccDescrSendPhotos", new Object[0]));
                } else {
                    j62 j62Var = d42Var.y1;
                    if (r32Var == j62Var) {
                        accessibilityNodeInfo.setText(on6.G(j62Var.getSelectedItemsCount(), "AccDescrSendFiles", new Object[0]));
                    } else {
                        n42 n42Var = d42Var.u1;
                        if (r32Var == n42Var) {
                            accessibilityNodeInfo.setText(on6.G(n42Var.getSelectedItemsCount(), "AccDescrSendAudio", new Object[0]));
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
                d42 d42Var = this.b;
                if (d42Var.L0 && d42Var.M0 != 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), cm.M(36.0f) + (cm.M(80.0f) * Integer.bitCount(d42Var.M0))), 1073741824), i2);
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
                this.b.K1.t();
                return;
            default:
                super.setTranslationY(f);
                return;
        }
    }
}
