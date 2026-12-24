package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public abstract class wo9 extends uo9 {
    public boolean i3;

    @Override
    public final void Q0(Canvas canvas, RectF rectF, long j) {
        super.Q0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof vo9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    mmb mmbVar = (mmb) ((vo9) childAt);
                    if (mmbVar.P) {
                        mmbVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        this.i3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof vo9) {
                vo9 vo9Var = (vo9) getChildAt(i);
                canvas.save();
                canvas.translate(vo9Var.getX(), vo9Var.getY());
                mmb mmbVar = (mmb) vo9Var;
                if (mmbVar.P) {
                    mmbVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (this.i3) {
            return;
        }
        super.invalidate();
        this.i3 = true;
    }
}
