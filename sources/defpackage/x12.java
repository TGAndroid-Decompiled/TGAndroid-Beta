package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
public final class x12 extends View {
    public final byte a;
    public final f32 b;

    public x12(f32 f32Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = f32Var;
    }

    @Override
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                super.draw(canvas);
                f32 f32Var = this.b;
                e45 e45Var = f32Var.c1;
                if (e45Var != null) {
                    canvas.save();
                    canvas.translate(-getLeft(), -getTop());
                    f32Var.b4.a(canvas, f32Var.f3);
                    canvas.translate(getLeft(), getTop());
                    e45Var.draw(canvas);
                    f32Var.d1.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override
    public final boolean hasOverlappingRendering() {
        switch (this.a) {
            case 0:
                return false;
            default:
                return super.hasOverlappingRendering();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                f32 f32Var = this.b;
                String format = String.format("%d", Integer.valueOf(Math.max(1, f32Var.H1.getSelectedItemsCount())));
                TextPaint textPaint = f32Var.S1;
                int ceil = (int) Math.ceil(textPaint.measureText(format));
                int max = Math.max(bm.M(16.0f) + ceil, bm.M(24.0f));
                int measuredWidth = getMeasuredWidth() / 2;
                int i = nwb.C5;
                iwb iwbVar = f32Var.a;
                int w0 = nwb.w0(i, iwbVar);
                textPaint.setColor(vo2.o(w0, (int) (((f32Var.e2 * 0.42d) + 0.58d) * Color.alpha(w0))));
                Paint paint = f32Var.U1;
                paint.setColor(nwb.w0(nwb.h5, iwbVar));
                RectF rectF = f32Var.T1;
                int i2 = max / 2;
                int i3 = measuredWidth - i2;
                int i4 = i2 + measuredWidth;
                rectF.set(i3, 0.0f, i4, getMeasuredHeight());
                canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
                paint.setColor(nwb.w0(nwb.W9, iwbVar));
                rectF.set(bm.M(2.0f) + i3, bm.M(2.0f), i4 - bm.M(2.0f), getMeasuredHeight() - bm.M(2.0f));
                canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
                canvas.drawText(format, measuredWidth - (ceil / 2), bm.M(16.2f), textPaint);
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }
}
