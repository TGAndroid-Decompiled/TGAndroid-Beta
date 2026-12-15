package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class w1d extends ip2 {
    public final y1d M;

    public w1d(y1d y1dVar) {
        super(2131232853, 0);
        this.M = y1dVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        y1d y1dVar = this.M;
        FrameLayout.LayoutParams layoutParams = y1dVar.Q;
        if (!y1dVar.j0) {
            this.x = 1.0f;
            if (y1dVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, y1dVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * y1dVar.b;
                    float f2 = y1dVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((y1dVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    y1dVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (y1dVar.i0 == null) {
                        y1dVar.i0 = new h2d(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        y1dVar.m();
                    }
                    Drawable drawable = this.c;
                    y1dVar.i0.setBounds(drawable.getBounds());
                    h2d h2dVar = y1dVar.i0;
                    h2dVar.i = y1dVar.g0.c;
                    this.c = h2dVar;
                    this.d = false;
                    this.x = 1.0f - max;
                    super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
                    this.c = drawable;
                    this.d = true;
                }
                this.x = max;
                if (i6 == 0) {
                    return;
                }
            }
            super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
        }
    }
}
