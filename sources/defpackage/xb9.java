package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public abstract class xb9 extends ub9 {
    public boolean f3;

    @Override
    public final void N0(Canvas canvas, RectF rectF, long j) {
        super.N0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof wb9) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    y7b y7bVar = (y7b) ((wb9) childAt);
                    if (y7bVar.M) {
                        y7bVar.b(canvas, this);
                    }
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        this.f3 = false;
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) instanceof wb9) {
                wb9 wb9Var = (wb9) getChildAt(i);
                canvas.save();
                canvas.translate(wb9Var.getX(), wb9Var.getY());
                y7b y7bVar = (y7b) wb9Var;
                if (y7bVar.M) {
                    y7bVar.b(canvas, this);
                }
                canvas.restore();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void invalidate() {
        if (this.f3) {
            return;
        }
        super.invalidate();
        this.f3 = true;
    }
}
