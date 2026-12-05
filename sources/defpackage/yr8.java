package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class yr8 extends nr8 {
    public final byte r = 0;
    public final sd9 s;

    public yr8(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        hvb hvbVar;
        boolean o;
        hvb hvbVar2;
        byte b = this.r;
        sd9 sd9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = pl.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                zr8 zr8Var = (zr8) ((my0) sd9Var).d;
                zr8Var.g2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, zr8Var.V1);
                canvas.drawRoundRect(rectF, pl.M(8.0f), pl.M(8.0f), zr8Var.g2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = pl.M(10.0f);
                RectF rectF2 = pl.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) sd9Var).c;
                premiumPreviewFragment.T.reset();
                premiumPreviewFragment.T.postScale(1.0f, premiumPreviewFragment.O / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.T.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.S.setLocalMatrix(premiumPreviewFragment.T);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                hvbVar = ((e) premiumPreviewFragment).resourceProvider;
                if (hvbVar != null) {
                    hvbVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = hvbVar2.b();
                } else {
                    o = lvb.I.o();
                }
                if (o) {
                    float M2 = pl.M(1.0f);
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

    public yr8(my0 my0Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.s = my0Var;
    }
}
