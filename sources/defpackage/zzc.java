package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class zzc extends wo2 {
    public final b0d M;

    public zzc(b0d b0dVar) {
        super(2131232853, 0);
        this.M = b0dVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        b0d b0dVar = this.M;
        FrameLayout.LayoutParams layoutParams = b0dVar.Q;
        if (!b0dVar.j0) {
            this.x = 1.0f;
            if (b0dVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, b0dVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * b0dVar.b;
                    float f2 = b0dVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((b0dVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    b0dVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (b0dVar.i0 == null) {
                        b0dVar.i0 = new k0d(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        b0dVar.m();
                    }
                    Drawable drawable = this.c;
                    b0dVar.i0.setBounds(drawable.getBounds());
                    k0d k0dVar = b0dVar.i0;
                    k0dVar.i = b0dVar.g0.c;
                    this.c = k0dVar;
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
