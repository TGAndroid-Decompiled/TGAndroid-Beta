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
    public tn8 d;
    Path e;
    public Drawable f;

    @Override
    public final void draw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth() >> 1;
        int measuredHeight = getMeasuredHeight() - cm.M(30.0f);
        int M = cm.M(46.0f) + measuredWidth;
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0((measuredWidth - cm.M(46.0f)) - cm.M(30.0f), measuredHeight - cm.M(30.0f), cm.M(60.0f), cm.M(60.0f));
        this.b.h0(M - cm.M(30.0f), measuredHeight - cm.M(30.0f), cm.M(60.0f), cm.M(60.0f));
        Drawable drawable = this.f;
        drawable.setBounds(fr1.z(2, measuredWidth, drawable), fr1.y(2, measuredHeight, drawable), fr1.w(2, measuredWidth, drawable), fr1.j(2, measuredHeight, drawable));
        drawable.draw(canvas);
        this.e.reset();
        this.e.addCircle(M, measuredHeight, cm.M(30.0f), Path.Direction.CW);
        imageReceiver.g(canvas);
        if (this.c != null) {
            CropAreaView cropAreaView = this.d.b.a;
            float M2 = cm.M(60.0f) / cropAreaView.a;
            float left = (0.0f - this.d.getLeft()) - cropAreaView.b;
            canvas.save();
            canvas.clipPath(this.e);
            canvas.scale(M2, M2, 0.0f, 0.0f);
            canvas.translate(left, (0.0f - this.d.getTop()) - cropAreaView.c);
            canvas.translate((M - cm.M(30.0f)) / M2, (measuredHeight - cm.M(30.0f)) / M2);
            PhotoViewer.q0().j4 = true;
            this.c.draw(canvas);
            PhotoViewer.q0().j4 = false;
            canvas.restore();
        }
        super.draw(canvas);
        this.c.invalidate();
        invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.H();
        this.b.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.J();
        this.b.J();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.a.p0(cm.M(30.0f));
        this.b.p0(cm.M(30.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(86.0f), 1073741824));
    }
}
