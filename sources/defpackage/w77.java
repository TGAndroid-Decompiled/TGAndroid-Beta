package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class w77 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final t18 d;

    public w77(t18 t18Var, Context context) {
        super(context);
        this.d = t18Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        md2 cell;
        ImageReceiver photoImage;
        t18 t18Var = this.d;
        x77 x77Var = t18Var.t0;
        if (view == t18Var.y0) {
            cell = t18Var.getCell();
            int i = 0;
            if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.N0 / t18Var.A0, photoImage.O0 / t18Var.B0);
            matrix.postScale((t18Var.A0 / t18Var.y0.getWidth()) * max, (t18Var.B0 / t18Var.y0.getHeight()) * max);
            matrix.postTranslate((photoImage.r() + (cell.getX() + x77Var.getX())) - ((t18Var.A0 * max) / 2.0f), (photoImage.s() + (cell.getY() + x77Var.getY())) - ((t18Var.B0 * max) / 2.0f));
            t18Var.y0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            pl.P.set(cell.getX() + x77Var.getX() + photoImage.L0, cell.getY() + x77Var.getY() + photoImage.M0, photoImage.w() + cell.getX() + x77Var.getX(), photoImage.x() + cell.getY() + x77Var.getY());
            while (true) {
                int[] iArr = photoImage.X0;
                int length = iArr.length;
                float[] fArr = this.b;
                if (i < length) {
                    int i2 = i << 1;
                    float f = iArr[i];
                    fArr[i2] = f;
                    fArr[i2 + 1] = f;
                    i++;
                } else {
                    this.c.addRoundRect(pl.P, fArr, Path.Direction.CW);
                    canvas.clipPath(this.c);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        } else {
            return super.drawChild(canvas, view, j);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        t18 t18Var = this.d;
        x77 x77Var = t18Var.t0;
        int measuredWidth = x77Var.getMeasuredWidth();
        for (int i5 = 0; i5 < x77Var.getChildCount(); i5++) {
            View childAt = x77Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof md2) {
                md2 md2Var = (md2) childAt;
                left = childAt.getLeft() + md2Var.getBoundsLeft();
                childAt.getLeft();
                md2Var.getBoundsRight();
            } else if (childAt instanceof fm1) {
                fm1 fm1Var = (fm1) childAt;
                left = childAt.getLeft() + fm1Var.getBoundsLeft();
                childAt.getLeft();
                fm1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        x77Var.layout(-measuredWidth, 0, x77Var.getMeasuredWidth() - measuredWidth, x77Var.getMeasuredHeight());
        TextureView textureView = t18Var.y0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), x77Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        t18 t18Var = this.d;
        x77 x77Var = t18Var.t0;
        x77Var.measure(i, 0);
        TextureView textureView = t18Var.y0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(x77Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(x77Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = x77Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < x77Var.getChildCount(); i4++) {
            View childAt = x77Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof md2) {
                md2 md2Var = (md2) childAt;
                left2 = childAt.getLeft() + md2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = md2Var.getBoundsRight();
            } else if (childAt instanceof fm1) {
                fm1 fm1Var = (fm1) childAt;
                left2 = childAt.getLeft() + fm1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = fm1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, x77Var.getMeasuredHeight());
    }
}
