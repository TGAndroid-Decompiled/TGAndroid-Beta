package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class z5b extends bf0 {
    public rwa H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public z5b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = a10.e(context2, 2131231617);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        z5b z5bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        rwa rwaVar = this.H;
        if (rwaVar == null) {
            rwaVar = rwa.e(this);
            this.H = rwaVar;
        }
        if (rwaVar != null) {
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.I.rewind();
            this.I.addRoundRect(rectF, pl.M(24.0f), pl.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            z5bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, z5bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            z5bVar = this;
            canvas2 = canvas;
        }
        int width = z5bVar.getWidth();
        Drawable drawable = z5bVar.K;
        drawable.setBounds((width - drawable.getIntrinsicWidth()) / 2, (z5bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + z5bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + z5bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override
    public final void onAttachedToWindow() {
        rwa rwaVar = this.H;
        if (rwaVar != null) {
            rwaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        rwa rwaVar = this.H;
        if (rwaVar != null) {
            rwaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
