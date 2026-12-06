package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class ze8 extends FrameLayout {
    public final nvb E;
    public final we8 F;
    public final we8 G;
    public ye8 a;
    public final e63 b;
    public final w53 c;
    public final boolean d;
    public final ImageReceiver e;
    public boolean f;
    public boolean h;
    public float n;
    public float r;
    public AnimatorSet s;
    public AnimatorSet w;
    public float x;
    public final Paint y;

    public ze8(ContextThemeWrapper contextThemeWrapper, nvb nvbVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.F = new we8(this, (byte) 0);
        this.G = new we8(this, (byte) 1);
        this.E = nvbVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        e63 e63Var = new e63(contextThemeWrapper);
        this.b = e63Var;
        e63Var.setListener(new kt4(this, (byte) 22));
        e63Var.setBottomPadding(ul.M(64.0f));
        addView(e63Var);
        this.e = new ImageReceiver(this);
        w53 w53Var = new w53(contextThemeWrapper);
        this.c = w53Var;
        w53Var.setListener(new m53(this, (byte) 2));
        addView(w53Var, n0f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        e63 e63Var = this.b;
        e63Var.b.setVisibility(4);
        CropAreaView cropAreaView = e63Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, x53 x53Var, hmc hmcVar, us6 us6Var) {
        boolean z3;
        us6 us6Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.g0(null);
        e63 e63Var = this.b;
        ImageView imageView = e63Var.b;
        e63Var.y = z;
        e63Var.d = hmcVar;
        e63Var.e = x53Var;
        e63Var.L = i;
        e63Var.x = bitmap;
        CropAreaView cropAreaView = e63Var.a;
        boolean z4 = true;
        if (hmcVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && hmcVar == null) {
            e63Var.M = null;
            imageView.setImageDrawable(null);
            us6Var2 = us6Var;
        } else {
            int currentWidth = e63Var.getCurrentWidth();
            int currentHeight = e63Var.getCurrentHeight();
            c63 c63Var = e63Var.M;
            if (c63Var != null && z2) {
                float f = currentWidth;
                c63Var.e *= c63Var.a / f;
                c63Var.a = f;
                c63Var.b = currentHeight;
                c63Var.h();
                Matrix matrix = c63Var.k;
                e63 e63Var2 = c63Var.l;
                matrix.getValues(e63Var2.I);
                matrix.reset();
                float f2 = c63Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = e63Var2.I;
                matrix.postTranslate(fArr[2], fArr[5]);
                e63Var2.r(false);
                us6Var2 = us6Var;
            } else {
                e63Var.M = new c63(e63Var, currentWidth, currentHeight);
                us6Var2 = us6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new a63(e63Var, us6Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (hmcVar == null) {
                bitmap2 = e63Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        w53 w53Var = this.c;
        w53Var.setFreeform(z);
        w53Var.b(0.0f);
        w53Var.setMirrored(false);
        w53Var.setRotated(false);
        if (us6Var2 != null) {
            w53Var.b(us6Var2.d);
            if (us6Var2.k == 0) {
                z4 = false;
            }
            w53Var.setRotated(z4);
            w53Var.setMirrored(us6Var2.l);
        } else {
            w53Var.setRotated(false);
            w53Var.setMirrored(false);
        }
        if (!z) {
            i2 = 4;
        }
        w53Var.setVisibility(i2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        e63 e63Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (e63Var = this.b)) {
            RectF actualRect = e63Var.getActualRect();
            int M = ul.M(32.0f);
            kh8 kh8Var = (kh8) this.a;
            kh8Var.getClass();
            PhotoViewer photoViewer = kh8Var.a;
            float measuredWidth = (photoViewer.Y7.getMeasuredWidth() - ul.M(32.0f)) * photoViewer.C8;
            int i = M / 2;
            int M2 = ul.M(2.0f) + (((int) (measuredWidth + ul.M(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - ul.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float A = xg4.A(measuredHeight, f4, f2, f4);
            float width = ((M - actualRect.width()) * this.r) + actualRect.width();
            ImageReceiver imageReceiver = this.e;
            imageReceiver.q0((int) (width / 2.0f));
            imageReceiver.i0(f3, A, width, width);
            imageReceiver.setAlpha(this.n);
            imageReceiver.h(canvas, null);
            int i2 = (this.x > 0.0f ? 1 : (this.x == 0.0f ? 0 : -1));
            Paint paint = this.y;
            if (i2 > 0) {
                paint.setColor(-1);
                paint.setAlpha((int) (this.x * 255.0f));
                canvas.drawCircle(actualRect.centerX(), actualRect.centerY(), actualRect.width() / 2.0f, paint);
            }
            paint.setColor(svb.w0(svb.og, this.E));
            paint.setAlpha(Math.min(255, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + i, ul.M(8.0f) + measuredHeight + M, ul.M(3.0f), paint);
        }
        return drawChild;
    }

    public float getRectSizeX() {
        return this.b.getCropWidth();
    }

    public float getRectSizeY() {
        return this.b.getCropHeight();
    }

    public float getRectX() {
        return this.b.getCropLeft() - ul.M(14.0f);
    }

    public float getRectY() {
        int i;
        float cropTop = this.b.getCropTop() - ul.M(14.0f);
        if (!this.d) {
            i = ul.m;
        } else {
            i = 0;
        }
        return cropTop - i;
    }

    public Bitmap getVideoThumb() {
        if (this.f && this.h) {
            return this.e.n();
        }
        return null;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.b.invalidate();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((kh8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        c63 c63Var;
        super.onLayout(z, i, i2, i3, i4);
        e63 e63Var = this.b;
        CropAreaView cropAreaView = e63Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth != 0.0f && (c63Var = e63Var.M) != null) {
            cropAreaView.a(e63Var.h, c63Var.a / c63Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(e63Var.f);
            e63Var.M.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            e63Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((kh8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(ye8 ye8Var) {
        this.a = ye8Var;
    }

    public void setFreeform(boolean z) {
        this.b.setFreeform(z);
    }

    public void setSubtitle(String str) {
        this.b.setSubtitle(str);
    }

    public void setVideoThumbFlashAlpha(float f) {
        this.x = f;
        invalidate();
    }

    public void setVideoThumbVisible(boolean z) {
        float f;
        if (this.h == z) {
            return;
        }
        this.h = z;
        AnimatorSet animatorSet = this.w;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.w = animatorSet2;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this, this.G, f));
        this.w.setDuration(180L);
        this.w.addListener(new xe8(this, (byte) 1));
        this.w.start();
    }
}
