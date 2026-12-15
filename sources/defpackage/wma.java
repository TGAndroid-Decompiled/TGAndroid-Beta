package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.FrameLayout;
public final class wma extends FrameLayout {
    public final byte a;
    public final tna b;

    public wma(tna tnaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = tnaVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 0:
                tna tnaVar = this.b;
                rm0 rm0Var = tnaVar.N2;
                rm0Var.setBounds(0, (int) tnaVar.l2, getMeasuredWidth(), getMeasuredHeight());
                rm0Var.draw(canvas);
                canvas.save();
                canvas.clipRect(0.0f, tnaVar.l2, getMeasuredWidth(), getMeasuredHeight());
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
                tna tnaVar = this.b;
                wma wmaVar = tnaVar.i1;
                float f = tnaVar.m2;
                if (f != 0.0f && f != wmaVar.getTop() + tnaVar.m2) {
                    ValueAnimator valueAnimator = tnaVar.n2;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    float top = tnaVar.m2 - (wmaVar.getTop() + tnaVar.l2);
                    tnaVar.l2 = top;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(top, 0.0f);
                    tnaVar.n2 = ofFloat;
                    ofFloat.addUpdateListener(new daa(this, (byte) 6));
                    tnaVar.n2.setInterpolator(f73.f);
                    tnaVar.n2.setDuration(200L);
                    tnaVar.n2.start();
                    tnaVar.m2 = 0.0f;
                }
                tnaVar.J1[1].setTranslationY((-(wmaVar.getMeasuredHeight() - bm.M(48.0f))) + tnaVar.l2 + tnaVar.k2 + ((1.0f - getAlpha()) * (wmaVar.getMeasuredHeight() - bm.M(48.0f))));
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
                accessibilityNodeInfo.setText(hi6.G(this.b.L1.m(), "AccDescrShareInChats", new Object[0]));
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
