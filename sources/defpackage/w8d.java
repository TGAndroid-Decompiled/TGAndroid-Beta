package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class w8d extends View {
    public i6b a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        i6b i6bVar;
        if (!this.b && (i6bVar = this.a) != null) {
            i6bVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
