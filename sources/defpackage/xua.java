package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class xua extends FrameLayout {
    public final byte a;
    public final tva b;

    public xua(tva tvaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = tvaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                tva tvaVar = this.b;
                hn0 hn0Var = tvaVar.Q2;
                hn0Var.setBounds(0, (int) tvaVar.o2, getMeasuredWidth(), getMeasuredHeight());
                hn0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, tvaVar.o2, getMeasuredWidth(), getMeasuredHeight());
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
            case 0:
                tva tvaVar = this.b;
                xua xuaVar = tvaVar.l1;
                float f = tvaVar.p2;
                if (f != 0.0f && f != xuaVar.getTop() + tvaVar.p2) {
                    ValueAnimator valueAnimator = tvaVar.q2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = tvaVar.p2 - (xuaVar.getTop() + tvaVar.o2);
                    tvaVar.o2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    tvaVar.q2 = ofFloat;
                    ofFloat.addUpdateListener(new vha(this, (byte) 7));
                    tvaVar.q2.setInterpolator(i83.f);
                    tvaVar.q2.setDuration(200L);
                    tvaVar.q2.start();
                    tvaVar.p2 = 0.0f;
                }
                tvaVar.M1[1].setTranslationY((-(xuaVar.getMeasuredHeight() - cm.M(48.0f))) + tvaVar.o2 + tvaVar.n2 + ((1.0f - getAlpha()) * (xuaVar.getMeasuredHeight() - cm.M(48.0f))));
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        switch (this.a) {
            case 1:
                super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
                accessibilityNodeInfo.setText(on6.G(this.b.O1.m(), "AccDescrShareInChats", new Object[0]));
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
    public final void setAlpha(float f) {
        switch (this.a) {
            case 0:
                super.setAlpha(f);
                invalidate();
                return;
            default:
                super.setAlpha(f);
                return;
        }
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                if (i != 0) {
                    this.b.M1[1].setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
