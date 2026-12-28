package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.l;
public final class yv extends View {
    public final RectF a;

    public yv(Activity activity) {
        super(activity);
        this.a = new RectF();
        setImportantForAccessibility(2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() / 3;
        RectF rectF = this.a;
        rectF.set(measuredWidth, nm.M(8.0f), measuredWidth << 1, nm.M(10.0f));
        canvas.drawRoundRect(rectF, nm.M(1.0f), nm.M(1.0f), l.w1);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(18.0f));
    }
}
