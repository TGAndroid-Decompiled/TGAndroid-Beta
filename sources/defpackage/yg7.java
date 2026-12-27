package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
public final class yg7 extends FrameLayout {
    public final Matrix a;
    public final float[] b;
    private final Path c;
    public final kd8 d;

    public yg7(kd8 kd8Var, Context context) {
        super(context);
        this.d = kd8Var;
        this.a = new Matrix();
        this.b = new float[8];
        this.c = new Path();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wf2 cell;
        ImageReceiver photoImage;
        kd8 kd8Var = this.d;
        zg7 zg7Var = kd8Var.w0;
        if (view == kd8Var.B0) {
            cell = kd8Var.getCell();
            int i = 0;
            if (cell == null || (photoImage = cell.getPhotoImage()) == null) {
                return false;
            }
            Matrix matrix = this.a;
            matrix.reset();
            float max = Math.max(photoImage.Q0 / kd8Var.D0, photoImage.R0 / kd8Var.E0);
            matrix.postScale((kd8Var.D0 / kd8Var.B0.getWidth()) * max, (kd8Var.E0 / kd8Var.B0.getHeight()) * max);
            matrix.postTranslate((photoImage.q() + (cell.getX() + zg7Var.getX())) - ((kd8Var.D0 * max) / 2.0f), (photoImage.r() + (cell.getY() + zg7Var.getY())) - ((kd8Var.E0 * max) / 2.0f));
            kd8Var.B0.setTransform(matrix);
            canvas.save();
            this.c.rewind();
            an.P.set(cell.getX() + zg7Var.getX() + photoImage.O0, cell.getY() + zg7Var.getY() + photoImage.P0, photoImage.v() + cell.getX() + zg7Var.getX(), photoImage.w() + cell.getY() + zg7Var.getY());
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
                    this.c.addRoundRect(an.P, fArr, Path.Direction.CW);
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
        kd8 kd8Var = this.d;
        zg7 zg7Var = kd8Var.w0;
        int measuredWidth = zg7Var.getMeasuredWidth();
        for (int i5 = 0; i5 < zg7Var.getChildCount(); i5++) {
            View childAt = zg7Var.getChildAt(i5);
            int left = childAt.getLeft();
            childAt.getRight();
            if (childAt instanceof wf2) {
                wf2 wf2Var = (wf2) childAt;
                left = childAt.getLeft() + wf2Var.getBoundsLeft();
                childAt.getLeft();
                wf2Var.getBoundsRight();
            } else if (childAt instanceof zn1) {
                zn1 zn1Var = (zn1) childAt;
                left = childAt.getLeft() + zn1Var.getBoundsLeft();
                childAt.getLeft();
                zn1Var.getBoundsRight();
            }
            measuredWidth = Math.min(left, measuredWidth);
        }
        zg7Var.layout(-measuredWidth, 0, zg7Var.getMeasuredWidth() - measuredWidth, zg7Var.getMeasuredHeight());
        TextureView textureView = kd8Var.B0;
        if (textureView != null) {
            textureView.layout(0, 0, getMeasuredWidth(), zg7Var.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int left;
        int boundsRight;
        kd8 kd8Var = this.d;
        zg7 zg7Var = kd8Var.w0;
        zg7Var.measure(i, 0);
        TextureView textureView = kd8Var.B0;
        if (textureView != null) {
            textureView.measure(View.MeasureSpec.makeMeasureSpec(zg7Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(zg7Var.getMeasuredHeight(), 1073741824));
        }
        int measuredWidth = zg7Var.getMeasuredWidth();
        int i3 = 0;
        for (int i4 = 0; i4 < zg7Var.getChildCount(); i4++) {
            View childAt = zg7Var.getChildAt(i4);
            int left2 = childAt.getLeft();
            int right = childAt.getRight();
            if (childAt instanceof wf2) {
                wf2 wf2Var = (wf2) childAt;
                left2 = childAt.getLeft() + wf2Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = wf2Var.getBoundsRight();
            } else if (childAt instanceof zn1) {
                zn1 zn1Var = (zn1) childAt;
                left2 = childAt.getLeft() + zn1Var.getBoundsLeft();
                left = childAt.getLeft();
                boundsRight = zn1Var.getBoundsRight();
            } else {
                measuredWidth = Math.min(left2, measuredWidth);
                i3 = Math.max(right, i3);
            }
            right = boundsRight + left;
            measuredWidth = Math.min(left2, measuredWidth);
            i3 = Math.max(right, i3);
        }
        setMeasuredDimension(i3 - measuredWidth, zg7Var.getMeasuredHeight());
    }
}
