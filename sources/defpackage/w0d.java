package defpackage;

import android.content.Context;
import android.view.View;
public final class w0d extends View {
    public final byte a;
    public final k1d b;

    public w0d(k1d k1dVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = k1dVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        k1d k1dVar = this.b;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                k1dVar.f0.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, size - bm.M(24.0f)), 1073741824), 0);
                setMeasuredDimension(size, bm.M(36.0f) + k1dVar.f0.getMeasuredHeight());
                return;
            default:
                k1dVar.e.measure(i, 0);
                setMeasuredDimension(View.MeasureSpec.getSize(i), k1dVar.e.getMeasuredHeight());
                return;
        }
    }
}
