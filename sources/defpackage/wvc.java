package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class wvc extends View {
    public final cwc a;

    public wvc(cwc cwcVar, Context context) {
        super(context);
        this.a = cwcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
