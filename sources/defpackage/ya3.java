package defpackage;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
public final class ya3 extends View implements tie {
    Path a;
    public Paint b;
    public boolean c;

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        requestLayout();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.a, this.b);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(13.0f), 1073741824));
        setTop(this.c);
    }

    public void setTop(boolean z) {
        this.a.rewind();
        this.c = z;
        if (z) {
            float M = nm.M(14.0f);
            RectF rectF = nm.P;
            rectF.set(0.0f, nm.M(4.0f), getMeasuredWidth(), nm.M(4.0f) + (getMeasuredHeight() << 1));
            this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
            return;
        }
        float M2 = nm.M(8.0f);
        RectF rectF2 = nm.P;
        rectF2.set(0.0f, ((-getMeasuredHeight()) << 1) - nm.M(4.0f), getMeasuredWidth(), getMeasuredHeight() - nm.M(4.0f));
        this.a.addRoundRect(rectF2, M2, M2, Path.Direction.CW);
    }

    @Override
    public final void updateColors() {
        try {
            this.b.setColor(aje.v0(null, aje.X5, false));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
