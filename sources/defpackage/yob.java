package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class yob extends FrameLayout {
    public final ImageView a;
    public final yoa b;
    public final wqb c;
    public boolean d;

    public yob(Context context, wqb wqbVar) {
        super(context);
        this.c = wqbVar;
        yoa yoaVar = new yoa(context);
        this.b = yoaVar;
        asb.W(yoaVar, brb.j5, wqbVar);
        yoaVar.setTextSize(16);
        yoaVar.setGravity(19);
        addView(yoaVar, dve.d(-1, 48.0f, 16, 22.0f, 0.0f, 56.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        asb.s(imageView, brb.C6, wqbVar, PorterDuff.Mode.SRC_IN);
        addView(imageView, dve.d(24, 24.0f, 8388629, 0.0f, 0.0f, 16.0f, 0.0f));
        int i = brb.h5;
        int i2 = sqb.a;
        int w0 = brb.w0(null, i, false);
        setBackground(sqb.d(w0, sqb.b(w0), new float[0]));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        super.dispatchDraw(canvas);
        if (this.d) {
            wqb wqbVar = this.c;
            if (wqbVar != null) {
                paint = wqbVar.d("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = brb.j0;
            }
            canvas.drawLine(hm.L(22.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, paint);
        }
    }

    public void setDivider(boolean z) {
        this.d = z;
    }
}
