package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class wf7 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final zb8 d;

    public wf7(zb8 zb8Var, Context context) {
        super(context);
        this.d = zb8Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        bf2 cell;
        ImageReceiver photoImage;
        zb8 zb8Var = this.d;
        xf7 xf7Var = zb8Var.w0;
        if (view == zb8Var.B0) {
            cell = zb8Var.getCell();
            int i = 0;
            if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.Q0 / zb8Var.D0, photoImage.R0 / zb8Var.E0);
            matrix.postScale((zb8Var.D0 / zb8Var.B0.getWidth()) * max, (zb8Var.E0 / zb8Var.B0.getHeight()) * max);
            matrix.postTranslate((photoImage.q() + (cell.getX() + xf7Var.getX())) - ((zb8Var.D0 * max) / 2.0f), (photoImage.r() + (cell.getY() + xf7Var.getY())) - ((zb8Var.E0 * max) / 2.0f));
            zb8Var.B0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            cm.P.set(cell.getX() + xf7Var.getX() + photoImage.O0, cell.getY() + xf7Var.getY() + photoImage.P0, photoImage.v() + cell.getX() + xf7Var.getX(), photoImage.w() + cell.getY() + xf7Var.getY());
            while (true) {
                int[] iArr = photoImage.a1;
                int length = iArr.length;
                float[] fArr = this.b;
                if (i < length) {
                    int i2 = i << 1;
                    float f = iArr[i];
                    fArr[i2] = f;
                    fArr[i2 + 1] = f;
                    i++;
                } else {
                    this.c.addRoundRect(cm.P, fArr, Path.Direction.CW);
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
        zb8 zb8Var = this.d;
        xf7 xf7Var = zb8Var.w0;
        int measuredWidth = xf7Var.getMeasuredWidth();
        for (int i5 = 0; i5 < xf7Var.getChildCount(); i5++) {
            View childAt = xf7Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof bf2) {
                bf2 bf2Var = (bf2) childAt;
                left = childAt.getLeft() + bf2Var.getBoundsLeft();
                childAt.getLeft();
                bf2Var.getBoundsRight();
            } else if (childAt instanceof hn1) {
                hn1 hn1Var = (hn1) childAt;
                left = childAt.getLeft() + hn1Var.getBoundsLeft();
                childAt.getLeft();
                hn1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        xf7Var.layout(-measuredWidth, 0, xf7Var.getMeasuredWidth() - measuredWidth, xf7Var.getMeasuredHeight());
        TextureView textureView = zb8Var.B0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), xf7Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        zb8 zb8Var = this.d;
        xf7 xf7Var = zb8Var.w0;
        xf7Var.measure(i, 0);
        TextureView textureView = zb8Var.B0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(xf7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(xf7Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = xf7Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < xf7Var.getChildCount(); i4++) {
            View childAt = xf7Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof bf2) {
                bf2 bf2Var = (bf2) childAt;
                left2 = childAt.getLeft() + bf2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = bf2Var.getBoundsRight();
            } else if (childAt instanceof hn1) {
                hn1 hn1Var = (hn1) childAt;
                left2 = childAt.getLeft() + hn1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = hn1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, xf7Var.getMeasuredHeight());
    }
}
