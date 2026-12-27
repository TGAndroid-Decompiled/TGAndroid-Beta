package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class yw9 extends View implements hrd {
    public final krd a;
    public final Paint b;
    public jn0 c;

    public yw9(Context context, krd krdVar) {
        super(context);
        this.b = new Paint();
        this.a = krdVar;
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.ol));
    }

    public jn0 getRow() {
        return this.c;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        canvas.drawRect(0.0f, an.M(6.0f), getMeasuredWidth(), an.M(6.0f) + 1, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(6.0f) + 1);
    }

    @Override
    public final void updateColors() {
        this.b.setColor(ord.u0(ord.ol, this.a));
    }
}
