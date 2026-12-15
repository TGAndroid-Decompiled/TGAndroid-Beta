package defpackage;

import android.content.Context;
import android.view.View;
public final class y0d extends View {
    public final byte a;
    public final m1d b;

    public y0d(m1d m1dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = m1dVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        m1d m1dVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                m1dVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - bm.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, bm.M(36.0f) + m1dVar.f0.getMeasuredHeight());
                return;
            default:
                m1dVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), m1dVar.e.getMeasuredHeight());
                return;
        }
    }
}
