package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class y29 extends FrameLayout implements hrd {
    public static final int f = 0;
    public final vg0 a;
    public final x29 b;
    public final Paint c;
    public boolean d;
    public final je0 e;

    public y29(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new je0((krd) null);
        vg0 vg0Var = new vg0(getContext());
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(f2));
        ?? view = new View(context);
        TextPaint textPaint = new TextPaint(1);
        view.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = ord.U6;
        textPaint.setColor(ord.v0(null, i, false));
        de9.o(textPaint, an.M(11.5f));
        this.b = view;
        view.setAlpha(0.0f);
        addView(vg0Var, tzg.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView((View) view, tzg.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(ord.v0(null, i, false));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - an.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void updateColors() {
        try {
            this.c.setColor(ord.v0(null, ord.U6, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
