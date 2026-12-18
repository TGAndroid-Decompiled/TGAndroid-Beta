package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class z1c extends l4b {
    public final re3 a0;
    public final x1c b0;

    public z1c(Context context, x1c x1cVar) {
        super(context, null);
        this.b0 = x1cVar;
        this.a0 = new re3((byte) 12);
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.b0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.save();
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, cm.M(45.0f), getHeight());
            this.a0.n(canvas, rectF, 0, 1.0f);
            canvas.restore();
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(cm.q.x, 1073741824);
        x1c x1cVar = this.b0;
        x1cVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), x1cVar.getMeasuredHeight() + cm.M(24.0f));
    }
}
