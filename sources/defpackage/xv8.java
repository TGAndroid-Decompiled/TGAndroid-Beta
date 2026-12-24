package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class xv8 extends mv8 {
    public final byte r = 1;
    public final ai9 s;

    public xv8(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        k0c k0cVar;
        boolean o;
        k0c k0cVar2;
        byte b = this.r;
        ai9 ai9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = bm.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                yv8 yv8Var = (yv8) ((sy0) ai9Var).d;
                yv8Var.g2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, yv8Var.V1);
                canvas.drawRoundRect(rectF, bm.M(8.0f), bm.M(8.0f), yv8Var.g2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = bm.M(10.0f);
                RectF rectF2 = bm.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) ai9Var).c;
                premiumPreviewFragment.T.reset();
                premiumPreviewFragment.T.postScale(1.0f, premiumPreviewFragment.O / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.T.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.S.setLocalMatrix(premiumPreviewFragment.T);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                k0cVar = ((e) premiumPreviewFragment).resourceProvider;
                if (k0cVar != null) {
                    k0cVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = k0cVar2.a();
                } else {
                    o = p0c.I.o();
                }
                if (o) {
                    float M2 = bm.M(1.0f);
                    premiumPreviewFragment.R.setStrokeWidth(M2);
                    canvas.save();
                    canvas.translate(rectF2.left, rectF2.top);
                    rectF2.offset(-rectF2.left, -rectF2.top);
                    float f = M2 / 2.0f;
                    rectF2.inset(f, f);
                    canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.R);
                    canvas.restore();
                }
                super.dispatchDraw(canvas);
                return;
        }
    }

    public xv8(sy0 sy0Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.s = sy0Var;
    }
}
