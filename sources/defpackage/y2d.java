package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class y2d extends View {
    public final e3d a;

    public y2d(e3d e3dVar, Context context) {
        super(context);
        this.a = e3dVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
