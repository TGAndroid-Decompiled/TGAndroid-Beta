package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.ui.PhotoViewer;
public final class yf8 extends ulc {
    private final Path h0;
    public final im0 i0;
    public final PhotoViewer j0;

    public yf8(Context context, PhotoViewer photoViewer) {
        super(context);
        this.j0 = photoViewer;
        this.h0 = new Path();
        this.i0 = new im0(photoViewer.c0, this, 0, false);
    }

    @Override
    public final void b(Canvas canvas, RectF rectF) {
        canvas.save();
        canvas.clipRect(rectF);
        PhotoViewer photoViewer = this.j0;
        canvas.translate((-getX()) - photoViewer.X7.getX(), (-getY()) - photoViewer.X7.getY());
        photoViewer.Q(canvas, this.i0, -14803426, 855638016, false, true, false);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        byte b;
        if (wja.Z && ((b = this.j0.m4) == 1 || b == 2 || b == 3)) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.j0.f0.invalidate();
        }
    }
}
