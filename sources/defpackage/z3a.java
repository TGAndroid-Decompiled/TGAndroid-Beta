package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class z3a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final trb e;
    public final Integer f;
    public final f5a h;

    public z3a(f5a f5aVar, Context context, boolean z, boolean z2, trb trbVar, Integer num) {
        super(context);
        this.h = f5aVar;
        this.c = z;
        this.d = z2;
        this.e = trbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        f5a f5aVar = this.h;
        if (!f5aVar.R0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                xrb.m(paint);
            }
            paint.setColor(xrb.v0(xrb.G8, this.e));
            paint.setAlpha((int) (getAlpha() * 255.0f));
            Integer num = this.f;
            if (num == null) {
                intValue = getWidth() / 2.0f;
            } else {
                intValue = num.intValue();
            }
            float M = intValue + hl.M(20.0f);
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            if (f5aVar.m()) {
                rectF = hl.P;
                rectF.set((M - (f5aVar.b1 * M)) + getPaddingLeft(), se4.A(1.0f, f5aVar.c1, height, getPaddingTop()), ((width - M) * f5aVar.b1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = hl.P;
                rectF.set((M - (f5aVar.b1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * f5aVar.b1) + getPaddingLeft() + M, (height * f5aVar.c1) + getPaddingTop());
            }
            this.a.rewind();
            this.a.addRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), Path.Direction.CW);
            canvas.drawPath(this.a, paint);
            canvas.clipPath(this.a);
            super.dispatchDraw(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
        }
    }
}
