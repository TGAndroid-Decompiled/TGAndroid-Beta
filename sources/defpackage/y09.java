package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class y09 extends n09 {
    public final byte r = 0;
    public final an9 s;

    public y09(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        f6c f6cVar;
        boolean o;
        f6c f6cVar2;
        byte b = this.r;
        an9 an9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = cm.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                z09 z09Var = (z09) ((kz0) an9Var).d;
                z09Var.j2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, z09Var.Y1);
                canvas.drawRoundRect(rectF, cm.M(8.0f), cm.M(8.0f), z09Var.j2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = cm.M(10.0f);
                RectF rectF2 = cm.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) an9Var).c;
                premiumPreviewFragment.W.reset();
                premiumPreviewFragment.W.postScale(1.0f, premiumPreviewFragment.R / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.W.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.V.setLocalMatrix(premiumPreviewFragment.W);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.X);
                f6cVar = ((e) premiumPreviewFragment).resourceProvider;
                if (f6cVar != null) {
                    f6cVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = f6cVar2.a();
                } else {
                    o = j6c.I.o();
                }
                if (o) {
                    float M2 = cm.M(1.0f);
                    premiumPreviewFragment.U.setStrokeWidth(M2);
                    canvas.save();
                    canvas.translate(rectF2.left, rectF2.top);
                    rectF2.offset(-rectF2.left, -rectF2.top);
                    float f = M2 / 2.0f;
                    rectF2.inset(f, f);
                    canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    public y09(kz0 kz0Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.s = kz0Var;
    }
}
