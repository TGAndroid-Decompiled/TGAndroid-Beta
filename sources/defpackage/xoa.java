package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class xoa extends FrameLayout {
    public final byte a;
    public final tpa b;

    public xoa(tpa tpaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = tpaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                tpa tpaVar = this.b;
                qm0 qm0Var = tpaVar.N2;
                qm0Var.setBounds(0, (int) tpaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                qm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, tpaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                tpa tpaVar = this.b;
                xoa xoaVar = tpaVar.i1;
                float f = tpaVar.m2;
                if (f != 0.0f && f != xoaVar.getTop() + tpaVar.m2) {
                    ValueAnimator valueAnimator = tpaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = tpaVar.m2 - (xoaVar.getTop() + tpaVar.l2);
                    tpaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    tpaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new bca(this, (byte) 6));
                    tpaVar.n2.setInterpolator(a73.f);
                    tpaVar.n2.setDuration(200L);
                    tpaVar.n2.start();
                    tpaVar.m2 = 0.0f;
                }
                tpaVar.J1[1].setTranslationY((-(xoaVar.getMeasuredHeight() - bm.M(48.0f))) + tpaVar.l2 + tpaVar.k2 + ((1.0f - getAlpha()) * (xoaVar.getMeasuredHeight() - bm.M(48.0f))));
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
                accessibilityNodeInfo.setText(wi6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
                    this.b.J1[1].setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
