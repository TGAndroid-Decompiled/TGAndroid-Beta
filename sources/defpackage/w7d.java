package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class w7d extends View {
    public l5b a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        l5b l5bVar;
        if (!this.b && (l5bVar = this.a) != null) {
            l5bVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
