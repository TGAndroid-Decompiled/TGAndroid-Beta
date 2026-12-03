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
public final class z77 extends md2 {
    public final vm0 Pd;
    public final float[] Qd;
    private final Path Rd;
    public final Paint Sd;
    public final Rect Td;
    public final RectF Ud;
    public final a87 Vd;

    public z77(a87 a87Var, Context context, int i, c87 c87Var) {
        super(context, i, false, null, c87Var);
        this.Vd = a87Var;
        this.Pd = new vm0(a87Var.d, this, 10, false);
        this.Qd = new float[8];
        this.Rd = new Path();
        Paint paint = new Paint();
        this.Sd = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.Td = new Rect();
        this.Ud = new RectF();
    }

    @Override
    public final Paint c2(String str) {
        if ("paintChatActionBackground".equals(str)) {
            this.Vd.h.x0 = true;
            Paint c = this.Pd.c(1.0f);
            if (c != null) {
                return c;
            }
        }
        return super.c2(str);
    }

    @Override
    public final boolean l1(Canvas canvas) {
        m10 m10Var;
        float[] fArr;
        ImageReceiver photoImage = getPhotoImage();
        a87 a87Var = this.Vd;
        t18 t18Var = a87Var.h;
        if (a87Var.f && photoImage != null && (((m10Var = a87Var.e) != null && m10Var.g && m10Var.d && t18Var.z0) || t18Var.w0 || (t18Var.y0 != null && t18Var.O0.C0))) {
            int i = 0;
            while (true) {
                int[] iArr = photoImage.X0;
                int length = iArr.length;
                fArr = this.Qd;
                if (i >= length) {
                    break;
                }
                int i2 = i << 1;
                float f = iArr[i];
                fArr[i2] = f;
                fArr[i2 + 1] = f;
                i++;
            }
            RectF rectF = pl.P;
            rectF.set(photoImage.L0, photoImage.M0, photoImage.w(), photoImage.x());
            this.Rd.rewind();
            this.Rd.addRoundRect(rectF, fArr, Path.Direction.CW);
            TextureView textureView = t18Var.y0;
            if (textureView != null && t18Var.O0.C0) {
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.save();
                    canvas.clipPath(this.Rd);
                    canvas.translate(-getX(), -getY());
                    float max = Math.max(photoImage.N0 / t18Var.A0, photoImage.O0 / t18Var.B0);
                    canvas.translate(photoImage.r() - ((t18Var.A0 * max) / 2.0f), photoImage.s() - ((t18Var.B0 * max) / 2.0f));
                    canvas.scale((t18Var.A0 / t18Var.y0.getWidth()) * max, (t18Var.B0 / t18Var.y0.getHeight()) * max);
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    Rect rect = this.Td;
                    rect.set(0, 0, width, height);
                    RectF rectF2 = this.Ud;
                    rectF2.set(0.0f, 0.0f, t18Var.y0.getWidth(), t18Var.y0.getHeight());
                    canvas.drawBitmap(bitmap, rect, rectF2, (Paint) null);
                    canvas.restore();
                    return true;
                }
                return super.l1(canvas);
            }
            canvas.drawPath(this.Rd, this.Sd);
            return true;
        }
        return super.l1(canvas);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        a87 a87Var = this.Vd;
        m10 m10Var = a87Var.e;
        if ((m10Var != null && m10Var.g && m10Var.d) || a87Var.h.w0) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), 255, 31);
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        d1(canvas2);
        canvas2.restore();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
