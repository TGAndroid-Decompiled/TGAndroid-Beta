package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class xv3 extends View {
    public boolean a;
    public final Paint b;
    public final krd c;

    public xv3(Context context, krd krdVar) {
        super(context);
        this.b = new Paint();
        this.c = krdVar;
        setPadding(0, an.M(8.0f), 0, an.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        krd krdVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(gr2.f(0.2f, -16777216, ord.u0(ord.dh, krdVar)));
        } else {
            paint.setColor(ord.u0(ord.X6, krdVar));
        }
        canvas.drawLine(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getPaddingTop(), paint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), getPaddingBottom() + getPaddingTop() + 1);
    }

    public void setForceDarkTheme(boolean z) {
        this.a = z;
    }
}
