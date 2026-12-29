package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.s;
public final class vx5 extends ay5 {
    public ImageReceiver a;
    public float b;
    public final s c;

    public vx5(s sVar, Context context) {
        super(context);
        this.c = sVar;
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        s sVar = this.c;
        tx5 tx5Var = sVar.I;
        ly9 ly9Var = sVar.H;
        sx5 sx5Var = sVar.J;
        super.dispatchDraw(canvas);
        if (this.a == null) {
            return;
        }
        float f = this.b;
        if (f < 1.0f) {
            this.b = Math.min(1.0f, f + 0.064f);
            invalidate();
        }
        canvas.save();
        canvas.translate(sx5Var.getLeft() + tx5Var.getLeft() + ly9Var.getLeft(), sx5Var.getTop() + tx5Var.getTop() + ly9Var.getTop());
        if (this.a.Q0 != sx5Var.getWidth()) {
            float width = sx5Var.getWidth() / this.a.Q0;
            canvas.scale(width, width);
        }
        ImageReceiver imageReceiver = this.a;
        canvas.translate(-imageReceiver.O0, -imageReceiver.P0);
        float alpha = this.a.getAlpha();
        this.a.setAlpha(this.b);
        this.a.g(canvas);
        this.a.setAlpha(alpha);
        canvas.restore();
    }

    @Override
    public final void setImageReceiver(ImageReceiver imageReceiver) {
        if (this.a == null) {
            this.b = 0.0f;
        }
        this.a = imageReceiver;
        invalidate();
    }
}
