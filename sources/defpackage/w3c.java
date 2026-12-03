package defpackage;

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class w3c extends FrameLayout implements otb {
    public boolean a;
    public af0 b;
    public TextView c;
    public TextView d;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.c9));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(ol.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, wtb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        af0 af0Var = this.b;
        if (af0Var != null) {
            try {
                if (af0Var.getImageReceiver() != null && (af0Var.getImageReceiver().t() instanceof ir4)) {
                    ((ir4) af0Var.getImageReceiver().t()).a(wtb.w0(null, wtb.c9, false));
                    af0Var.invalidate();
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }
}
