package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class x98 extends de0 {
    public final Paint H;
    public long I;
    public Drawable J;
    public Drawable K;
    public final ba8 L;

    public x98(ba8 ba8Var, Context context) {
        super(context);
        this.L = ba8Var;
        this.H = new Paint(1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver;
        rp6 rp6Var;
        Drawable drawable;
        float floatValue;
        vl vlVar = this.e;
        if (vlVar != null) {
            imageReceiver = vlVar.k;
        } else {
            imageReceiver = this.a;
        }
        if (imageReceiver != null) {
            if (this.c != -1 && this.d != -1) {
                int height = getHeight();
                int i = this.d;
                imageReceiver.i0((getWidth() - this.c) / 2, (height - i) / 2, this.c, i);
                int height2 = getHeight();
                int i2 = this.d;
                this.b.i0((getWidth() - this.c) / 2, (height2 - i2) / 2, this.c, i2);
            } else {
                imageReceiver.i0(0.0f, 0.0f, getWidth(), getHeight());
                this.b.i0(0.0f, 0.0f, getWidth(), getHeight());
            }
            imageReceiver.h(canvas, null);
            ba8 ba8Var = this.L;
            if (ba8Var.P) {
                this.b.h(canvas, null);
                if (ba8Var.O == null) {
                    if (ba8Var.N == null) {
                        zra zraVar = new zra();
                        ba8Var.N = zraVar;
                        zraVar.i(en2.o(-1, 82));
                    }
                    ba8Var.N.setBounds(0, 0, getWidth(), getHeight());
                    ba8Var.N.draw(canvas);
                }
                invalidate();
            }
            float f = ba8Var.W;
            int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            Bitmap bitmap = ba8Var.U;
            if (i3 != 0) {
                if (bitmap != null) {
                    Paint paint = this.H;
                    paint.setAlpha((int) (t43.f.getInterpolation(1.0f - f) * 255.0f));
                    canvas.drawBitmap(ba8Var.U, 0.0f, 0.0f, paint);
                    long min = Math.min(16L, System.currentTimeMillis() - this.I);
                    Float f2 = ba8Var.V;
                    if (f2 == null) {
                        floatValue = 250.0f;
                    } else {
                        floatValue = f2.floatValue();
                    }
                    ba8Var.W = uv6.z((float) min, floatValue, ba8Var.W, 1.0f);
                    this.I = System.currentTimeMillis();
                    invalidate();
                    if (ba8Var.O != null) {
                        ba8Var.b.invalidate();
                    }
                }
            } else if (bitmap != null) {
                bitmap.recycle();
                ba8Var.U = null;
                ba8Var.V = null;
                invalidate();
            }
            if (ba8Var.s) {
                z98 z98Var = ba8Var.a0;
                if ((z98Var == null || !((a62) ((td1) z98Var).b).s) && (rp6Var = ba8Var.I) != null && rp6Var.i() && ba8Var.I.d()) {
                    if (ba8Var.I.j()) {
                        drawable = this.K;
                        if (drawable == null) {
                            drawable = getContext().getResources().getDrawable(2131231753).mutate();
                            this.K = drawable;
                        }
                    } else {
                        drawable = this.J;
                        if (drawable == null) {
                            drawable = getContext().getResources().getDrawable(2131231754).mutate();
                            this.J = drawable;
                        }
                    }
                    drawable.setBounds((int) (imageReceiver.L0 + gl.M(8.0f)), (int) (imageReceiver.M0 + gl.M(8.0f)), (int) (imageReceiver.L0 + gl.M(30.0f)), (int) (imageReceiver.M0 + gl.M(26.0f)));
                    drawable.draw(canvas);
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        ba8 ba8Var = this.L;
        rp6 rp6Var = ba8Var.I;
        if (rp6Var != null && rp6Var.M) {
            z = true;
        } else {
            z = false;
        }
        ba8Var.h(z);
    }
}
