package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class x78 extends FrameLayout {
    public final Paint a;
    public float b;
    public nva c;
    public final p d;

    public x78(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        nva nvaVar = this.c;
        if (nvaVar != null) {
            nvaVar.d();
        }
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        if (z2) {
            float f3 = this.b;
            if (f3 == f) {
                return;
            }
            nva nvaVar2 = new nva(new qn4(f3 * 100.0f));
            ova ovaVar = new ova(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            ovaVar.b(f2);
            ovaVar.a(1.0f);
            nvaVar2.m = ovaVar;
            this.c = nvaVar2;
            nvaVar2.b(new g20(this, (byte) 10));
            this.c.a(new gx0(this, (byte) 7));
            this.c.h();
            return;
        }
        this.b = f;
        TextView textView = this.d.V;
        if (textView != null) {
            textView.setAlpha((f * 0.2f) + 0.8f);
        }
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        super.onDraw(canvas);
        int i = wtb.O6;
        p pVar = this.d;
        canvas.drawColor(pVar.getThemedColor(i));
        int themedColor = pVar.getThemedColor(wtb.Vi);
        Paint paint = this.a;
        paint.setColor(themedColor);
        if (qf6.a0) {
            M = getWidth() - pl.M(28.0f);
        } else {
            M = pl.M(28.0f);
        }
        canvas.drawCircle(M, -pl.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
