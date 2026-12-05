package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class xg6 extends View {
    public final Drawable a;
    public final ImageReceiver b;

    public xg6(fh6 fh6Var, Context context) {
        super(context);
        this.a = getContext().getResources().getDrawable(2131231658).mutate();
        pc0 pc0Var = new pc0((hvb) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        pc0Var.q(fh6Var.getUserConfig().f());
        imageReceiver.U(fh6Var.getUserConfig().f(), pc0Var, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = pl.M(62.0f);
        int M2 = pl.M(85.0f);
        Drawable drawable = this.a;
        drawable.setBounds(0, 0, M, M2);
        drawable.draw(canvas);
        int M3 = pl.M(62.0f);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.q0(M3);
        imageReceiver.i0(pl.M(6.0f), pl.M(6.0f), pl.M(50.0f), pl.M(50.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pl.M(62.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(85.0f), 1073741824));
    }
}
