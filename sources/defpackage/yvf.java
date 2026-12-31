package defpackage;

import android.graphics.Canvas;
import android.view.View;
public final class yvf extends View {
    public bra a;
    public boolean b;

    @Override
    public final void onDraw(Canvas canvas) {
        bra braVar;
        if (!this.b && (braVar = this.a) != null) {
            braVar.b(canvas, this);
        }
    }

    public void setState(boolean z) {
        this.b = z;
        invalidate();
    }
}
