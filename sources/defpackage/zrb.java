package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
public final class zrb extends bva {
    public final wo3 T;
    public final xrb U;

    public zrb(Context context, xrb xrbVar) {
        super(context, null);
        this.U = xrbVar;
        this.T = new wo3((byte) 8);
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
        if (view == this.U) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.save();
            RectF rectF = am.P;
            rectF.set(0.0f, 0.0f, am.M(45.0f), getHeight());
            this.T.r(canvas, rectF, 0, 1.0f);
            canvas.restore();
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(am.q.x, 1073741824);
        xrb xrbVar = this.U;
        xrbVar.measure(makeMeasureSpec, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), xrbVar.getMeasuredHeight() + am.M(24.0f));
    }
}
