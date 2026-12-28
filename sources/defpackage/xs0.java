package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.widget.TextView;
public final class xs0 extends TextView {
    public final byte a;
    public final Paint b;
    public final wie c;

    public xs0(Context context, wie wieVar, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = wieVar;
                super(context);
                this.b = new Paint(1);
                return;
            default:
                this.c = wieVar;
                this.b = new Paint(1);
                return;
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        wie wieVar = this.c;
        switch (b) {
            case 0:
                int M = nm.M(1.0f) + (getHeight() / 2);
                int max = Math.max(1, nm.M(0.66f));
                Layout layout = getLayout();
                if (layout != null) {
                    int q1 = aje.q1(0.45f, aje.u0(aje.s6, wieVar));
                    Paint paint = this.b;
                    paint.setColor(q1);
                    float f = M;
                    float f2 = max / 2.0f;
                    float f3 = f - f2;
                    float f4 = f + f2;
                    canvas.drawRect(0.0f, f3, (getWidth() - (layout.getLineWidth(0) + nm.M(16.0f))) / 2.0f, f4, paint);
                    canvas.drawRect(((layout.getLineWidth(0) + getWidth()) + nm.M(16.0f)) / 2.0f, f3, getWidth(), f4, paint);
                }
                super.dispatchDraw(canvas);
                return;
            default:
                int q12 = aje.q1(0.8f, aje.u0(aje.t6, wieVar));
                Paint paint2 = this.b;
                paint2.setColor(q12);
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeWidth(1.0f);
                float height = getHeight() / 2.0f;
                Layout layout2 = getLayout();
                int i = 0;
                for (int i2 = 0; i2 < layout2.getLineCount(); i2++) {
                    i = Math.max(i, (int) layout2.getLineWidth(i2));
                }
                float f5 = i / 2.0f;
                canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - f5) - nm.M(8.0f), height, paint2);
                canvas.drawLine((getWidth() / 2.0f) + f5 + nm.M(8.0f), height, getWidth(), height, paint2);
                super.dispatchDraw(canvas);
                return;
        }
    }
}
