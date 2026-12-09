package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class wt1 extends FrameLayout {
    public float a;
    public float b;
    public final kw1 c;

    public wt1(kw1 kw1Var, Activity activity) {
        super(activity);
        this.c = kw1Var;
        setOnLongClickListener(new xt(this, (byte) 2));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        kw1 kw1Var = this.c;
        if (view == kw1Var.O2) {
            canvas.save();
            canvas.clipRect(0, 0, getMeasuredWidth(), bm.M(48.0f));
        }
        qua[] quaVarArr = kw1Var.S2;
        if (view != quaVarArr[0] && view != quaVarArr[1]) {
            boolean drawChild = super.drawChild(canvas, view, j);
            if (view == kw1Var.O2) {
                canvas.restore();
            }
            return drawChild;
        }
        canvas.save();
        canvas.clipRect(0, 0, getMeasuredWidth() - bm.M(38.0f), getMeasuredHeight());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        kw1 kw1Var = this.c;
        if (kw1Var.P2) {
            int i3 = 0;
            while (true) {
                AnimatorSet[] animatorSetArr = kw1Var.W2;
                if (i3 < animatorSetArr.length) {
                    AnimatorSet animatorSet = animatorSetArr[i3];
                    if (animatorSet != null) {
                        animatorSet.start();
                    }
                    i3++;
                } else {
                    kw1Var.P2 = false;
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.a = motionEvent.getY();
        int action = motionEvent.getAction();
        kw1 kw1Var = this.c;
        if (action == 1) {
            kw1Var.finishPreviewFragment();
        } else if (motionEvent.getAction() == 2) {
            float f = this.b - this.a;
            kw1Var.movePreviewFragment(f);
            if (f < 0.0f) {
                this.b = this.a;
            }
        }
        return super.onTouchEvent(motionEvent);
    }
}
