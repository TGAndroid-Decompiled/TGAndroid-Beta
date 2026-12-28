package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class ws3 extends View {
    public boolean a;
    public final Paint b;
    public final wie c;

    public ws3(Context context, wie wieVar) {
        super(context);
        this.b = new Paint();
        this.c = wieVar;
        setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        wie wieVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(ro2.f(0.2f, -16777216, aje.u0(aje.dh, wieVar)));
        } else {
            paint.setColor(aje.u0(aje.X6, wieVar));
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
