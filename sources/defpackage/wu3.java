package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
public final class wu3 extends View {
    public boolean a;
    public final Paint b;
    public final e79 c;

    public wu3(Context context, e79 e79Var) {
        super(context);
        this.b = new Paint();
        this.c = e79Var;
        setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z = this.a;
        e79 e79Var = this.c;
        Paint paint = this.b;
        if (z) {
            paint.setColor(lq2.f(0.2f, -16777216, j6c.u0(j6c.dh, e79Var)));
        } else {
            paint.setColor(j6c.u0(j6c.X6, e79Var));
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
