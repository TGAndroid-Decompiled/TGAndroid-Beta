package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class xic extends FrameLayout implements e8c {
    public boolean a;
    public yg0 b;
    public TextView c;
    public TextView d;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.W8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(cn.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, l8c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        yg0 yg0Var = this.b;
        if (yg0Var != null) {
            try {
                if (yg0Var.getImageReceiver() != null && (yg0Var.getImageReceiver().s() instanceof ox4)) {
                    ((ox4) yg0Var.getImageReceiver().s()).a(l8c.v0(null, l8c.W8, false));
                    yg0Var.invalidate();
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }
}
