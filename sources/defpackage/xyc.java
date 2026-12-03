package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class xyc extends View {
    public final dzc a;

    public xyc(dzc dzcVar, Context context) {
        super(context);
        this.a = dzcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
