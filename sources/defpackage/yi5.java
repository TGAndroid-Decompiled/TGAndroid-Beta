package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class yi5 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final Paint d;
    public final rk5 e;

    public yi5(rk5 rk5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.e = rk5Var;
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.d = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        rk5 rk5Var = this.e;
        zi5 zi5Var = rk5Var.x1;
        float y = zi5Var.getY() + zi5Var.getMeasuredHeight();
        ef4 ef4Var = rk5Var.p5;
        RectF rectF = this.a;
        rectF.set(0.0f, y - ef4Var.f, getMeasuredWidth(), getMeasuredHeight());
        RectF rectF2 = this.b;
        rectF2.set(0.0f, zi5Var.getY() + zi5Var.getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight());
        float y2 = zi5Var.getY() + zi5Var.getMeasuredHeight();
        RectF rectF3 = this.c;
        rectF3.set(0.0f, (zi5Var.getY() + zi5Var.getMeasuredHeight()) - ef4Var.f, getMeasuredWidth(), y2);
        int i = Build.VERSION.SDK_INT;
        Paint paint = this.d;
        if (i >= 29 && rk5Var.F4 != null && canvas.isHardwareAccelerated()) {
            paint.setColor(-14933463);
            canvas.drawRect(rectF, paint);
            canvas.save();
            canvas.clipRect(rectF);
            canvas.translate(-getX(), -getY());
            float f = rk5Var.G4;
            canvas.scale(f, f);
            canvas.drawRenderNode(rk5Var.F4);
            canvas.restore();
            paint.setColor(234881023);
            canvas.drawRect(rectF2, paint);
        } else {
            paint.setColor(-14933463);
            canvas.drawRect(rectF3, paint);
            paint.setColor(lq2.k(234881023, -14933463));
            canvas.drawRect(rectF2, paint);
        }
        super.dispatchDraw(canvas);
    }
}
