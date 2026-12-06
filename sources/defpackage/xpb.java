package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TableLayout;
import android.widget.TextView;
public final class xpb extends TableLayout {
    public final nvb a;
    public final zpb b;

    public xpb(zpb zpbVar, Context context, nvb nvbVar) {
        super(context);
        this.b = zpbVar;
        this.a = nvbVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Path path2;
        float f;
        int left;
        Path path3;
        zpb zpbVar = this.b;
        RectF rectF = zpbVar.w;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        path = zpbVar.s;
        path.rewind();
        path2 = zpbVar.s;
        path2.addRoundRect(rectF, ul.M(6.0f), ul.M(6.0f), Path.Direction.CW);
        super.dispatchDraw(canvas);
        Paint paint = zpbVar.r;
        paint.setColor(qo2.f(0.1f, svb.w0(svb.d7, this.a), -1));
        paint.setStrokeWidth(ul.M(1.0f));
        float height = getHeight();
        if (zpbVar.E.getVisibility() == 0) {
            f = 5.0f;
        } else {
            f = 4.0f;
        }
        float f2 = height / f;
        for (int i = 1; i <= 4; i++) {
            float f3 = f2 * i;
            canvas.drawLine(0.0f, f3, getWidth(), f3, paint);
        }
        boolean z = fg6.a0;
        TextView textView = zpbVar.e;
        if (z) {
            left = textView.getRight();
        } else {
            left = textView.getLeft();
        }
        float f4 = left;
        canvas.drawLine(f4, 0.0f, f4, getHeight(), paint);
        paint.setStrokeWidth(ul.M(2.0f));
        path3 = zpbVar.s;
        canvas.drawPath(path3, paint);
    }
}
