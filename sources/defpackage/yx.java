package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class yx extends FrameLayout {
    public final q9a a;
    public final byte b;
    public final byte c;
    public int d;
    public final TextPaint e;
    public final o f;

    public yx(o oVar, Context context) {
        super(context);
        this.f = oVar;
        this.b = (byte) 12;
        this.c = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(bm.M(16.0f));
        q9a q9aVar = new q9a(null, context, false);
        this.a = q9aVar;
        q9aVar.setReportChanges(true);
        q9aVar.setSeparatorsCount(19);
        q9aVar.setDelegate(new d65(this));
        addView(q9aVar, n6f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = p0c.v0(null, p0c.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(hqa.W0), getMeasuredWidth() - bm.M(39.0f), bm.M(28.0f), textPaint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.d != size) {
            int i3 = hqa.W0;
            byte b = this.b;
            this.a.setProgress((i3 - b) / (this.c - b));
            this.d = size;
        }
    }
}
