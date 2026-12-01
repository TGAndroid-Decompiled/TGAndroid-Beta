package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class xya extends View {
    public final lza a;
    public final ImageReceiver b;
    public final Drawable c;

    public xya(Context context, TL_stars.StarGift starGift, TLObject tLObject) {
        super(context);
        lza lzaVar = new lza(this, starGift, 60, 0.27f);
        this.a = lzaVar;
        lzaVar.L = (byte) 3;
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.k(tLObject);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.b = imageReceiver;
        imageReceiver.q0(gl.M(30.0f));
        imageReceiver.U(tLObject, bc0Var, null);
        Drawable mutate = context.getDrawable(2131231006).mutate();
        this.c = mutate;
        cub.x(this, mutate, etb.z6, null, PorterDuff.Mode.MULTIPLY);
        mutate.setBounds(gl.M(-12.0f), gl.M(-12.0f), gl.M(12.0f), gl.M(12.0f));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int width = (getWidth() / 2) - (gl.M(156.0f) / 2);
        int height = (getHeight() / 2) - gl.M(30.0f);
        lza lzaVar = this.a;
        lzaVar.setBounds(width, height, gl.M(60.0f) + width, gl.M(60.0f) + height);
        lzaVar.draw(canvas);
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        this.c.draw(canvas);
        canvas.restore();
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(gl.M(96.0f) + width, height, gl.M(60.0f), gl.M(60.0f));
        imageReceiver.h(canvas, null);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(100.0f), 1073741824));
    }
}
