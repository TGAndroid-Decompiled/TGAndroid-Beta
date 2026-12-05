package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class x2a extends TextView {
    private final Path a;
    public final RectF b;
    public final Paint c;
    public final g3a d;

    public x2a(g3a g3aVar, Context context) {
        super(context);
        this.d = g3aVar;
        this.a = new Path();
        this.b = new RectF();
        this.c = new Paint();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int p1 = lvb.p1(0.15f, lvb.v0(lvb.o6, this.d.c));
        Paint paint = this.c;
        paint.setColor(p1);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        Path path = this.a;
        Paint paint2 = ob9.S;
        ob9.h(rectF, pl.P, path);
        canvas.drawPath(this.a, paint);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            g3a g3aVar = this.d;
            if (i5 < g3aVar.getChildCount()) {
                width = Math.min(width, g3aVar.getChildAt(i5).getLeft());
                i6 = Math.max(i6, g3aVar.getChildAt(i5).getRight());
                i5++;
            } else {
                setPivotX((width + i6) / 2.0f);
                return;
            }
        }
    }
}
