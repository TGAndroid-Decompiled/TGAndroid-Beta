package defpackage;

import android.graphics.Canvas;
import org.telegram.ui.PhotoViewer;
public final class wf8 implements v25, hm0 {
    public final um0 a;
    public final PhotoViewer b;

    public wf8(PhotoViewer photoViewer) {
        this.b = photoViewer;
        this.a = new um0(photoViewer.c0, photoViewer.f0, 0, false);
    }

    @Override
    public final gm0 b() {
        gm0 gm0Var = new gm0(this, this, this);
        this.b.a0.add(gm0Var);
        return gm0Var;
    }

    @Override
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.save();
        canvas.clipRect(f, f2, f3, f4);
        this.b.Q(canvas, this.a, -14277082, 855638016, false, true, true);
        canvas.drawColor(637534208);
        canvas.restore();
    }

    @Override
    public final void c(gm0 gm0Var) {
    }
}
