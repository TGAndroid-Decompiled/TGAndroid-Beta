package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class xd5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final xf5 d;

    public xd5(xf5 xf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = xf5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        yg5 yg5Var;
        xf5 xf5Var = this.d;
        vd5 vd5Var = xf5Var.h1;
        if (xf5Var.S3 != 1.0f) {
            if (xf5Var.I4 != null && xf5Var.M4) {
                canvas.save();
                float measuredHeight = (xf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / xf5Var.I4.getAvatarImageView().getMeasuredHeight());
                float f = xf5Var.S3;
                int M = (int) ((bm.M(13.0f) * f) + ((1.0f - xf5Var.S3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                xf5Var.I4.getAvatarWavesDrawable().a(canvas, xf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, xf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2, this);
                xf5Var.I4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                xf5Var.I4.getAvatarImageView().t(M, M, i, i);
                xf5Var.I4.getAvatarImageView().getImageReceiver().h(canvas, null);
                xf5Var.I4.getAvatarImageView().setRoundRadius(xf5Var.I4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (xf5Var.L4 != null && xf5Var.K4 == null && xf5Var.A4) {
                canvas.save();
                float measuredHeight2 = (xf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / xf5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f2 = xf5Var.S3;
                int M2 = (int) ((bm.M(13.0f) * f2) + ((1.0f - xf5Var.S3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                xf5Var.L4.getAvatarImageView().getImageReceiver().i0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                xf5Var.L4.getAvatarImageView().t(M2, M2, i2, i2);
                xf5Var.L4.getAvatarImageView().getImageReceiver().h(canvas, null);
                xf5Var.L4.getAvatarImageView().setRoundRadius(xf5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        vd5Var.setAlpha(xf5Var.S3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), bm.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (vd5Var.j1) {
            for (int i3 = 0; i3 < vd5Var.getChildCount(); i3++) {
                view = vd5Var.getChildAt(i3);
                if (view instanceof l29) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (yg5Var = xf5Var.K4) != null && yg5Var.w && !xf5Var.r4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            vd5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-vd5Var.getMeasuredWidth())) {
                i4 += vd5Var.getMeasuredWidth() << 1;
            } else if (i4 > vd5Var.getMeasuredWidth()) {
                i4 -= vd5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            xf5Var.K4.draw(canvas);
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
