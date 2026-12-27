package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.o;
public final class zy extends FrameLayout {
    public final vga a;
    public final byte b;
    public final byte c;
    public int d;
    public final TextPaint e;
    public final o f;

    public zy(o oVar, Context context) {
        super(context);
        this.f = oVar;
        this.b = (byte) 12;
        this.c = (byte) 30;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.e = textPaint;
        textPaint.setTextSize(an.M(16.0f));
        vga vgaVar = new vga(null, context, false);
        this.a = vgaVar;
        vgaVar.setReportChanges(true);
        vgaVar.setSeparatorsCount(19);
        vgaVar.setDelegate(new kb5(this));
        addView(vgaVar, tzg.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = ord.v0(null, ord.C6, false);
        TextPaint textPaint = this.e;
        textPaint.setColor(v0);
        canvas.drawText(String.valueOf(pxa.V0), getMeasuredWidth() - an.M(39.0f), an.M(28.0f), textPaint);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        if (this.d != size) {
            int i3 = pxa.V0;
            byte b = this.b;
            this.a.setProgress((i3 - b) / (this.c - b));
            this.d = size;
        }
    }
}
