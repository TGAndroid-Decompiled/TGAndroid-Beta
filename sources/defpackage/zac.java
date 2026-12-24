package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class zac extends FrameLayout implements h0c {
    public boolean a;
    public mf0 b;
    public TextView c;
    public TextView d;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.W8));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, p0c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        mf0 mf0Var = this.b;
        if (mf0Var != null) {
            try {
                if (mf0Var.getImageReceiver() != null && (mf0Var.getImageReceiver().s() instanceof os4)) {
                    ((os4) mf0Var.getImageReceiver().s()).a(p0c.v0(null, p0c.W8, false));
                    mf0Var.invalidate();
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
