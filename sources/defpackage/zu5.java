package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.r;
public final class zu5 extends dv5 {
    public ImageReceiver a;
    public float b;
    public final r c;

    public zu5(r rVar, Context context) {
        super(context);
        this.c = rVar;
        setWillNotDraw(false);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        r rVar = this.c;
        FrameLayout frameLayout = rVar.y;
        bv9 bv9Var = rVar.x;
        yu5 yu5Var = rVar.E;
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
        canvas.translate(yu5Var.getLeft() + frameLayout.getLeft() + bv9Var.getLeft(), yu5Var.getTop() + frameLayout.getTop() + bv9Var.getTop());
        if (this.a.N0 != yu5Var.getWidth()) {
            float width = yu5Var.getWidth() / this.a.N0;
            canvas.scale(width, width);
        }
        ImageReceiver imageReceiver = this.a;
        canvas.translate(-imageReceiver.L0, -imageReceiver.M0);
        float alpha = this.a.getAlpha();
        this.a.setAlpha(this.b);
        this.a.h(canvas, null);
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
