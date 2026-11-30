package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class y82 extends gm {
    public final Bitmap a;

    public y82(z82 z82Var) {
        super(-1L, (Paint.FontMetricsInt) null);
        Bitmap createBitmap = Bitmap.createBitmap(gl.M(24.0f), gl.M(24.0f), Bitmap.Config.ARGB_8888);
        this.a = createBitmap;
        Drawable mutate = z82Var.getParentActivity().getResources().getDrawable(2131232778).mutate();
        mutate.setBounds(0, 0, gl.M(24.0f), gl.M(24.0f));
        mutate.draw(new Canvas(createBitmap));
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
        canvas.save();
        canvas.translate(f, ((i3 + i5) / 2.0f) - gl.M(12.0f));
        float f2 = this.extraScale;
        canvas.scale(f2, f2, f + gl.M(12.0f), gl.M(12.0f));
        canvas.drawBitmap(this.a, 0.0f, 0.0f, (Paint) null);
        canvas.restore();
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return gl.M(5.0f) + super.getSize(paint, charSequence, i, i2, fontMetricsInt);
    }
}
