package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class ytc extends fn2 {
    public final auc M;

    public ytc(auc aucVar) {
        super(2131232845, 0);
        this.M = aucVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        auc aucVar = this.M;
        FrameLayout.LayoutParams layoutParams = aucVar.Q;
        if (!aucVar.j0) {
            this.x = 1.0f;
            if (aucVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, aucVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * aucVar.b;
                    float f2 = aucVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((aucVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    aucVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (aucVar.i0 == null) {
                        aucVar.i0 = new juc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        aucVar.m();
                    }
                    Drawable drawable = this.c;
                    aucVar.i0.setBounds(drawable.getBounds());
                    juc jucVar = aucVar.i0;
                    jucVar.i = aucVar.g0.c;
                    this.c = jucVar;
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
