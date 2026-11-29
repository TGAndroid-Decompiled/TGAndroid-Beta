package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public abstract class w99 extends u99 {
    public boolean f3;

    @Override
    public final void L0(Canvas canvas, RectF rectF, long j) {
        super.L0(canvas, rectF, j);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof v99) {
                float x = childAt.getX();
                float y = childAt.getY();
                if (rectF.intersects(x, y, childAt.getWidth() + x, childAt.getHeight() + y)) {
                    canvas.save();
                    canvas.translate(x, y);
                    t5b t5bVar = (t5b) ((v99) childAt);
                    if (t5bVar.M) {
                        t5bVar.b(canvas, this);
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
            if (getChildAt(i) instanceof v99) {
                v99 v99Var = (v99) getChildAt(i);
                canvas.save();
                canvas.translate(v99Var.getX(), v99Var.getY());
                t5b t5bVar = (t5b) v99Var;
                if (t5bVar.M) {
                    t5bVar.b(canvas, this);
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
