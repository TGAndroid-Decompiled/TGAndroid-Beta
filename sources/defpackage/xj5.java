package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.LaunchActivity;
public final class xj5 extends FrameLayout {
    public final Rect a;
    public final RectF b;
    final Path c;
    public final yl5 d;

    public xj5(yl5 yl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.d = yl5Var;
        this.a = new Rect();
        this.b = new RectF();
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        View view;
        ym5 ym5Var;
        yl5 yl5Var = this.d;
        vj5 vj5Var = yl5Var.k1;
        if (yl5Var.V3 != 1.0f) {
            if (yl5Var.L4 != null && yl5Var.P4) {
                canvas.save();
                float measuredHeight = (yl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / yl5Var.L4.getAvatarImageView().getMeasuredHeight());
                float f = yl5Var.V3;
                int M = (int) ((cn.M(13.0f) * f) + ((1.0f - yl5Var.V3) * measuredHeight));
                int i = (int) ((1.0f - f) * measuredHeight);
                yl5Var.L4.getAvatarWavesDrawable().a(canvas, yl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, yl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2, this);
                yl5Var.L4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                yl5Var.L4.getAvatarImageView().t(M, M, i, i);
                yl5Var.L4.getAvatarImageView().getImageReceiver().g(canvas);
                yl5Var.L4.getAvatarImageView().setRoundRadius(yl5Var.L4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            } else if (yl5Var.O4 != null && yl5Var.N4 == null && yl5Var.D4) {
                canvas.save();
                float measuredHeight2 = (yl5Var.O4.getAvatarImageView().getMeasuredHeight() / 2.0f) * (getMeasuredHeight() / yl5Var.O4.getAvatarImageView().getMeasuredHeight());
                float f2 = yl5Var.V3;
                int M2 = (int) ((cn.M(13.0f) * f2) + ((1.0f - yl5Var.V3) * measuredHeight2));
                int i2 = (int) ((1.0f - f2) * measuredHeight2);
                yl5Var.O4.getAvatarImageView().getImageReceiver().h0(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                yl5Var.O4.getAvatarImageView().t(M2, M2, i2, i2);
                yl5Var.O4.getAvatarImageView().getImageReceiver().g(canvas);
                yl5Var.O4.getAvatarImageView().setRoundRadius(yl5Var.O4.getAvatarImageView().getMeasuredHeight() / 2);
                canvas.restore();
            }
        }
        vj5Var.setAlpha(yl5Var.V3);
        this.c.reset();
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, getMeasuredHeight(), getMeasuredWidth());
        this.c.addRoundRect(rectF, new float[]{cn.M(13.0f), cn.M(13.0f), cn.M(13.0f), cn.M(13.0f), 0.0f, 0.0f, 0.0f, 0.0f}, Path.Direction.CCW);
        canvas.save();
        canvas.clipPath(this.c);
        if (vj5Var.m1) {
            for (int i3 = 0; i3 < vj5Var.getChildCount(); i3++) {
                view = vj5Var.getChildAt(i3);
                if (view instanceof na9) {
                    break;
                }
            }
        }
        view = null;
        if (view != null && (ym5Var = yl5Var.N4) != null && ym5Var.w && !yl5Var.u4) {
            canvas.save();
            Rect rect = this.a;
            rect.setEmpty();
            vj5Var.getChildVisibleRect(view, rect, null);
            int i4 = rect.left;
            if (i4 < (-vj5Var.getMeasuredWidth())) {
                i4 += vj5Var.getMeasuredWidth() << 1;
            } else if (i4 > vj5Var.getMeasuredWidth()) {
                i4 -= vj5Var.getMeasuredWidth() << 1;
            }
            canvas.translate(i4, 0.0f);
            yl5Var.N4.draw(canvas);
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
