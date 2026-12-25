package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class x8c extends FrameLayout {
    public final byte a;
    public final RectF b;
    public final oqa c;
    public final y9c d;

    public x8c(y9c y9cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.d = y9cVar;
                super(context);
                this.b = new RectF();
                this.c = new oqa(y9cVar.a);
                return;
            default:
                this.d = y9cVar;
                this.b = new RectF();
                this.c = new oqa(y9cVar.a);
                return;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        oqa oqaVar = this.c;
        y9c y9cVar = this.d;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                d7c.H1(y9cVar.I0, y9cVar.C0, oqaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, oqaVar.b(1.0f, 1));
                return;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                d7c.H1(y9cVar.J0, y9cVar.C0, oqaVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, oqaVar.b(1.0f, 1));
                return;
        }
    }
}
