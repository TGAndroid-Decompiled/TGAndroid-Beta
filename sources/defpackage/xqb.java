package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class xqb extends Drawable {
    public final float[] b;
    private Path a = new Path();
    public boolean c = true;

    public xqb(float f, float f2, float f3, float f4) {
        this.b = r0;
        float L = hm.L(f);
        float L2 = hm.L(f2);
        float L3 = hm.L(f3);
        float L4 = hm.L(f4);
        float[] fArr = {L, L, L2, L2, L3, L3, L4, L4};
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.c) {
            this.c = false;
            this.a.reset();
            RectF rectF = hm.P;
            rectF.set(getBounds());
            this.a.addRoundRect(rectF, this.b, Path.Direction.CW);
        }
        canvas.drawPath(this.a, brb.z);
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        this.c = true;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public xqb(float f, float f2) {
        this.b = r0;
        float L = hm.L(f);
        float L2 = hm.L(f2);
        float[] fArr = {L, L, L, L, L2, L2, L2, L2};
    }
}
