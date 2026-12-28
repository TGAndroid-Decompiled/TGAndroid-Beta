package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.y;
public final class wt8 extends mt8 {
    public final byte r = 1;
    public final jf9 s;

    public wt8(y yVar, Context context) {
        super(context, null);
        this.s = yVar;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        wie wieVar;
        boolean o;
        wie wieVar2;
        byte b = this.r;
        jf9 jf9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = nm.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                xt8 xt8Var = (xt8) ((vc) jf9Var).d;
                xt8Var.j2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, xt8Var.Y1);
                canvas.drawRoundRect(rectF, nm.M(8.0f), nm.M(8.0f), xt8Var.j2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = nm.M(10.0f);
                RectF rectF2 = nm.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((y) jf9Var).c;
                premiumPreviewFragment.W.reset();
                premiumPreviewFragment.W.postScale(1.0f, premiumPreviewFragment.R / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.W.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.V.setLocalMatrix(premiumPreviewFragment.W);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.X);
                wieVar = ((e) premiumPreviewFragment).resourceProvider;
                if (wieVar != null) {
                    wieVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = wieVar2.a();
                } else {
                    o = aje.I.o();
                }
                if (o) {
                    float M2 = nm.M(1.0f);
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

    public wt8(vc vcVar, Context context, wie wieVar) {
        super(context, wieVar);
        this.s = vcVar;
    }
}
