package org.telegram.ui;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class d0 extends View {
    public ImageReceiver a;
    public ImageReceiver b;
    public View c;
    public kd8 d;
    Path e;
    public Drawable f;

    @Override
    public final void draw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() >> 1;
        int measuredHeight = getMeasuredHeight() - pl.M(30.0f);
        int M = pl.M(46.0f) + measuredWidth;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0((measuredWidth - pl.M(46.0f)) - pl.M(30.0f), measuredHeight - pl.M(30.0f), pl.M(60.0f), pl.M(60.0f));
        this.b.i0(M - pl.M(30.0f), measuredHeight - pl.M(30.0f), pl.M(60.0f), pl.M(60.0f));
        Drawable drawable = this.f;
        drawable.setBounds(dq1.A(2, measuredWidth, drawable), dq1.y(2, measuredHeight, drawable), dq1.w(2, measuredWidth, drawable), dq1.j(2, measuredHeight, drawable));
        drawable.draw(canvas);
        this.e.reset();
        this.e.addCircle(M, measuredHeight, pl.M(30.0f), Path.Direction.CW);
        imageReceiver.h(canvas, null);
        if (this.c != null) {
            CropAreaView cropAreaView = this.d.b.a;
            float M2 = pl.M(60.0f) / cropAreaView.a;
            float left = (0.0f - this.d.getLeft()) - cropAreaView.b;
            canvas.save();
            canvas.clipPath(this.e);
            canvas.scale(M2, M2, 0.0f, 0.0f);
            canvas.translate(left, (0.0f - this.d.getTop()) - cropAreaView.c);
            canvas.translate((M - pl.M(30.0f)) / M2, (measuredHeight - pl.M(30.0f)) / M2);
            PhotoViewer.r0().g4 = true;
            this.c.draw(canvas);
            PhotoViewer.r0().g4 = false;
            canvas.restore();
        }
        super.draw(canvas);
        this.c.invalidate();
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.I();
        this.b.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        this.b.K();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.q0(pl.M(30.0f));
        this.b.q0(pl.M(30.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(86.0f), 1073741824));
    }
}
