package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class xqb extends FrameLayout {
    public final ImageView a;
    public final ara b;
    public final vsb c;
    public boolean d;

    public xqb(Context context, vsb vsbVar) {
        super(context);
        this.c = vsbVar;
        ara araVar = new ara(context);
        this.b = araVar;
        xtb.W(araVar, zsb.j5, vsbVar);
        araVar.setTextSize(16);
        araVar.setGravity(19);
        addView(araVar, rxe.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        xtb.s(imageView, zsb.C6, vsbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, rxe.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = zsb.h5;
        int i2 = rsb.a;
        int w0 = zsb.w0(null, i, false);
        setBackground(rsb.d(w0, rsb.b(w0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            vsb vsbVar = this.c;
            if (vsbVar != null) {
                paint = vsbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = zsb.j0;
            }
            canvas.drawLine(gl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
