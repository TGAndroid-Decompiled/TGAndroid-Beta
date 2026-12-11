package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class xx extends FrameLayout {
    public final l6a a;
    public final byte b;
    public final byte c;
    public int d;
    public final TextPaint e;
    public final o f;

    public xx(o oVar, Context context) {
        super(context);
        this.f = oVar;
        this.b = (byte) 12;
        this.c = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(am.M(16.0f));
        l6a l6aVar = new l6a(null, context, false);
        this.a = l6aVar;
        l6aVar.setReportChanges(true);
        l6aVar.setSeparatorsCount(19);
        l6aVar.setDelegate(new a55(this));
        addView(l6aVar, b1f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int x0 = jwb.x0(null, jwb.I6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(x0);
        canvas.drawText(String.valueOf(uma.U0), getMeasuredWidth() - am.M(39.0f), am.M(28.0f), textPaint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.d != size) {
            int i3 = uma.U0;
            byte b = this.b;
            this.a.setProgress((i3 - b) / (this.c - b));
            this.d = size;
        }
    }
}
