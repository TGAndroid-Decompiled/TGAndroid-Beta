package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class xs3 extends View {
    public boolean a;
    public final Paint b;
    public final ule c;

    public xs3(Context context, ule uleVar) {
        super(context);
        this.b = new Paint();
        this.c = uleVar;
        setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        ule uleVar = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(so2.f(0.2f, -16777216, yle.u0(yle.dh, uleVar)));
        } else {
            paint.setColor(yle.u0(yle.X6, uleVar));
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
