package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.p;
public final class w78 extends FrameLayout {
    public final Paint a;
    public float b;
    public mva c;
    public final p d;

    public w78(p pVar, Context context) {
        super(context);
        this.d = pVar;
        this.a = new Paint(1);
        setWillNotDraw(false);
    }

    public final void a(boolean z, boolean z2) {
        float f;
        float f2;
        mva mvaVar = this.c;
        if (mvaVar != null) {
            mvaVar.d();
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
            mva mvaVar2 = new mva(new on4(f3 * 100.0f));
            nva nvaVar = new nva(f * 100.0f);
            if (z) {
                f2 = 500.0f;
            } else {
                f2 = 650.0f;
            }
            nvaVar.b(f2);
            nvaVar.a(1.0f);
            mvaVar2.m = nvaVar;
            this.c = mvaVar2;
            mvaVar2.b(new f20(this, (byte) 10));
            this.c.a(new fx0(this, (byte) 7));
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
        if (of6.a0) {
            M = getWidth() - ol.M(28.0f);
        } else {
            M = ol.M(28.0f);
        }
        canvas.drawCircle(M, -ol.M(28.0f), Math.max(getWidth(), getHeight()) * this.b, paint);
    }
}
