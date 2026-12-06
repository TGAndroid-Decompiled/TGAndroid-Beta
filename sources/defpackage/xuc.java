package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class xuc extends View {
    public kva a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        kva kvaVar;
        if (!this.b && (kvaVar = this.a) != null) {
            kvaVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
