package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.b0;
public final class wp8 extends lp8 {
    public final byte r = 1;
    public final pb9 s;

    public wp8(b0 b0Var, Context context) {
        super(context, null);
        this.s = b0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        vsb vsbVar;
        boolean o;
        vsb vsbVar2;
        byte b = this.r;
        pb9 pb9Var = this.s;
        ImageView imageView = this.c;
        switch (b) {
            case 0:
                RectF rectF = gl.P;
                rectF.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                xp8 xp8Var = (xp8) ((zx0) pb9Var).d;
                xp8Var.g2.d(0, 0.0f, 0, getMeasuredWidth(), -this.f.e, xp8Var.V1);
                canvas.drawRoundRect(rectF, gl.M(8.0f), gl.M(8.0f), xp8Var.g2.f);
                super.dispatchDraw(canvas);
                return;
            default:
                float M = gl.M(10.0f);
                RectF rectF2 = gl.P;
                rectF2.set(imageView.getLeft(), imageView.getTop(), imageView.getRight(), imageView.getBottom());
                PremiumPreviewFragment premiumPreviewFragment = ((b0) pb9Var).c;
                premiumPreviewFragment.T.reset();
                premiumPreviewFragment.T.postScale(1.0f, premiumPreviewFragment.O / 100.0f, 0.0f, 0.0f);
                premiumPreviewFragment.T.postTranslate(0.0f, -this.f.e);
                premiumPreviewFragment.S.setLocalMatrix(premiumPreviewFragment.T);
                canvas.drawRoundRect(rectF2, M, M, premiumPreviewFragment.U);
                vsbVar = ((e) premiumPreviewFragment).resourceProvider;
                if (vsbVar != null) {
                    vsbVar2 = ((e) premiumPreviewFragment).resourceProvider;
                    o = vsbVar2.b();
                } else {
                    o = zsb.I.o();
                }
                if (o) {
                    float M2 = gl.M(1.0f);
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

    public wp8(zx0 zx0Var, Context context, vsb vsbVar) {
        super(context, vsbVar);
        this.s = zx0Var;
    }
}
