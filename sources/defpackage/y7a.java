package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class y7a extends FrameLayout {
    private final Path a;
    public final Paint b;
    public final boolean c;
    public final boolean d;
    public final ewb e;
    public final Integer f;
    public final e9a h;

    public y7a(e9a e9aVar, Context context, boolean z, boolean z2, ewb ewbVar, Integer num) {
        super(context);
        this.h = e9aVar;
        this.c = z;
        this.d = z2;
        this.e = ewbVar;
        this.f = num;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float intValue;
        RectF rectF;
        e9a e9aVar = this.h;
        if (!e9aVar.R0) {
            super.dispatchDraw(canvas);
        } else if (this.c) {
            canvas.save();
            boolean z = this.d;
            Paint paint = this.b;
            if (z) {
                jwb.m(paint);
            }
            paint.setColor(jwb.w0(jwb.G8, this.e));
            paint.setAlpha((int) (getAlpha() * 255.0f));
            Integer num = this.f;
            if (num == null) {
                intValue = getWidth() / 2.0f;
            } else {
                intValue = num.intValue();
            }
            float M = intValue + am.M(20.0f);
            float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            float height = (getHeight() - getPaddingBottom()) - getPaddingTop();
            if (e9aVar.m()) {
                rectF = am.P;
                rectF.set((M - (e9aVar.b1 * M)) + getPaddingLeft(), ah4.A(1.0f, e9aVar.c1, height, getPaddingTop()), ((width - M) * e9aVar.b1) + getPaddingLeft() + M, getPaddingTop() + height);
            } else {
                rectF = am.P;
                rectF.set((M - (e9aVar.b1 * M)) + getPaddingLeft(), getPaddingTop(), ((width - M) * e9aVar.b1) + getPaddingLeft() + M, (height * e9aVar.c1) + getPaddingTop());
            }
            this.a.rewind();
            this.a.addRoundRect(rectF, am.M(12.0f), am.M(12.0f), Path.Direction.CW);
            canvas.drawPath(this.a, paint);
            canvas.clipPath(this.a);
            super.dispatchDraw(canvas);
            canvas.restore();
        } else {
            super.dispatchDraw(canvas);
        }
    }
}
