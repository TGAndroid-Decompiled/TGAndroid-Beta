package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ContextThemeWrapper;
import android.view.View;
public abstract class w6b extends View {
    public final Paint a;
    private final Path b;

    public w6b(ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper);
        Paint paint = new Paint();
        this.a = paint;
        this.b = new Path();
        paint.setColor(-1);
        paint.setAlpha(40);
        setLayerType(2, null);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float M = hl.M(10.0f);
        float f = M * 2.0f;
        float measuredWidth = getMeasuredWidth() - f;
        float measuredHeight = getMeasuredHeight() - f;
        canvas.save();
        RectF rectF = hl.P;
        float f2 = M + measuredWidth;
        rectF.set(M, M, f2, f2);
        rectF.offset(0.0f, (measuredHeight - rectF.height()) / 2.0f);
        float f3 = measuredWidth / 7.0f;
        this.b.rewind();
        this.b.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        canvas.clipPath(this.b);
        int M2 = hl.M(10.0f);
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        float f4 = M2;
        int width = ((int) (rectF.width() / f4)) + 1;
        int height = ((int) (rectF.height() / f4)) + 1;
        for (int i = 0; i < height; i++) {
            canvas.save();
            int i2 = 0;
            while (i2 < width) {
                int i3 = i2 % 2;
                if ((i3 == 0 && i % 2 == 0) || (i3 != 0 && i % 2 != 0)) {
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, f4, f4, this.a);
                } else {
                    canvas2 = canvas;
                }
                canvas2.translate(f4, 0.0f);
                i2++;
                canvas = canvas2;
            }
            Canvas canvas3 = canvas;
            canvas3.restore();
            canvas3.translate(0.0f, f4);
        }
        Canvas canvas4 = canvas;
        canvas4.restore();
        canvas4.restore();
    }
}
