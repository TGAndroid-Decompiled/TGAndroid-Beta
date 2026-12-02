package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
public final class yyc extends View {
    public final ezc a;

    public yyc(ezc ezcVar, Context context) {
        super(context);
        this.a = ezcVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        this.a.s(canvas);
    }
}
