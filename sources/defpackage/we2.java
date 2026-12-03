package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;
public final class we2 extends bf0 {
    Path H;
    public final fva I;
    public final xe2 J;

    public we2(xe2 xe2Var, Context context, fva fvaVar) {
        super(context);
        this.J = xe2Var;
        this.I = fvaVar;
        this.H = new Path();
    }

    @Override
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = pl.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), this.a.x());
            this.H.addRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int o = mo2.o(-1, 82);
            fva fvaVar = this.I;
            fvaVar.i(o);
            ImageReceiver imageReceiver2 = this.a;
            fvaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            fvaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
