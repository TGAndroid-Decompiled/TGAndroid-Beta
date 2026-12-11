package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class xc5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final xe5 d;

    public xc5(xe5 xe5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = xe5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        yf5 yf5Var;
        xe5 xe5Var = this.d;
        vc5 vc5Var = xe5Var.h1;
        if (xe5Var.S3 != 1.0f) {
            if (xe5Var.I4 != null && xe5Var.M4) {
                canvas.save();
                float measuredHeight = (xe5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / xe5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = xe5Var.S3;
                int M = (int) ((am.M(13.0f) * f) + ((1.0f - xe5Var.S3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                xe5Var.I4.getAvatarWavesDrawable().a(canvas, xe5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, xe5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                xe5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                xe5Var.I4.getAvatarImageView().t(M, M, i, i);
                xe5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                xe5Var.I4.getAvatarImageView().setRoundRadius(xe5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (xe5Var.L4 != null && xe5Var.K4 == null && xe5Var.A4) {
                canvas.save();
                float measuredHeight2 = (xe5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / xe5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f2 = xe5Var.S3;
                int M2 = (int) ((am.M(13.0f) * f2) + ((1.0f - xe5Var.S3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                xe5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                xe5Var.L4.getAvatarImageView().t(M2, M2, i2, i2);
                xe5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                xe5Var.L4.getAvatarImageView().setRoundRadius(xe5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        vc5Var.setAlpha(xe5Var.S3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{am.M(13.0f), am.M(13.0f), am.M(13.0f), am.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (vc5Var.j1) {
            for (int i3 = 0; i3 < vc5Var.getChildCount(); i3++) {
                view = vc5Var.getChildAt(i3);
                if (view instanceof c19) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (yf5Var = xe5Var.K4) != null && yf5Var.w && !xe5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            vc5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-vc5Var.getMeasuredWidth())) {
                i4 += vc5Var.getMeasuredWidth() << 1;
            } else if (i4 > vc5Var.getMeasuredWidth()) {
                i4 -= vc5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            xe5Var.K4.draw(canvas);
            canvas.restore();
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.d.b.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + min, 1073741824));
    }
}
