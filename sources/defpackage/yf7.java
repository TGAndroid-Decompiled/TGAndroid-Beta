package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class yf7 extends bf2 {
    public final xn0 qe;
    public final float[] re;
    private final Path se;
    public final Paint te;
    public final Rect ue;
    public final RectF ve;
    public final zf7 we;

    public yf7(zf7 zf7Var, Context context, int i, bg7 bg7Var) {
        super(context, i, false, null, bg7Var);
        this.we = zf7Var;
        this.qe = new xn0(zf7Var.d, this, 10, false);
        this.re = new float[8];
        this.se = new Path();
        Paint paint = new Paint();
        this.te = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.ue = new Rect();
        this.ve = new RectF();
    }

    @Override
    public final Paint a2(float f, int i) {
        if (i == 1) {
            this.we.h.A0 = true;
            Paint c = this.qe.c(f);
            if (c != null) {
                return c;
            }
        }
        return this.Q.b(f, i);
    }

    @Override
    public final boolean k1(Canvas canvas) {
        f20 f20Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        zf7 zf7Var = this.we;
        zb8 zb8Var = zf7Var.h;
        if (zf7Var.f && photoImage != null && (((f20Var = zf7Var.e) != null && f20Var.g && f20Var.d && zb8Var.C0) || zb8Var.z0 || (zb8Var.B0 != null && zb8Var.R0.m0))) {
            int i = 0;
            while (true) {
                int[] iArr = photoImage.a1;
                int length = iArr.length;
                fArr = this.re;
                if (i >= length) {
                    break;
                }
                int i2 = i << 1;
                float f = iArr[i];
                fArr[i2] = f;
                fArr[i2 + 1] = f;
                i++;
            }
            RectF rectF = cm.P;
            rectF.set(photoImage.O0, photoImage.P0, photoImage.v(), photoImage.w());
            this.se.rewind();
            this.se.addRoundRect(rectF, fArr, Path.Direction.CW);
            TextureView textureView = zb8Var.B0;
            if (textureView != null && zb8Var.R0.m0) {
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.save();
                    canvas.clipPath(this.se);
                    canvas.translate(-getX(), -getY());
                    float max = Math.max(photoImage.Q0 / zb8Var.D0, photoImage.R0 / zb8Var.E0);
                    canvas.translate(photoImage.q() - ((zb8Var.D0 * max) / 2.0f), photoImage.r() - ((zb8Var.E0 * max) / 2.0f));
                    canvas.scale((zb8Var.D0 / zb8Var.B0.getWidth()) * max, (zb8Var.E0 / zb8Var.B0.getHeight()) * max);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = this.ue;
                    rect.set(0, 0, width, height);
                    RectF rectF2 = this.ve;
                    rectF2.set(0.0f, 0.0f, zb8Var.B0.getWidth(), zb8Var.B0.getHeight());
                    canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
                    canvas.restore();
                    return true;
                }
                return super.k1(canvas);
            }
            canvas.drawPath(this.se, this.te);
            return true;
        }
        return super.k1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        zf7 zf7Var = this.we;
        f20 f20Var = zf7Var.e;
        if ((f20Var != null && f20Var.g && f20Var.d) || zf7Var.h.z0) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        c1(canvas2);
        canvas2.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
