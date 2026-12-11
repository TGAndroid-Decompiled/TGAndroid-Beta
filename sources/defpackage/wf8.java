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
public final class wf8 extends FrameLayout {
    public final ewb E;
    public final sf8 F;
    public final sf8 G;
    public vf8 a;
    public final i63 b;
    public final a63 c;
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

    public wf8(ContextThemeWrapper contextThemeWrapper, ewb ewbVar) {
        super(contextThemeWrapper);
        this.h = true;
        this.r = 1.0f;
        this.x = 0.0f;
        this.y = new Paint(1);
        this.F = new sf8(this, (byte) 0);
        this.G = new sf8(this, (byte) 1);
        this.E = ewbVar;
        this.d = contextThemeWrapper instanceof BubbleActivity;
        i63 i63Var = new i63(contextThemeWrapper);
        this.b = i63Var;
        i63Var.setListener(new tf8(this, (byte) 0));
        i63Var.setBottomPadding(am.M(64.0f));
        addView(i63Var);
        this.e = new ImageReceiver(this);
        a63 a63Var = new a63(contextThemeWrapper);
        this.c = a63Var;
        a63Var.setListener(new q53(this, (byte) 2));
        addView(a63Var, b1f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a() {
        i63 i63Var = this.b;
        i63Var.b.setVisibility(4);
        CropAreaView cropAreaView = i63Var.a;
        cropAreaView.setDimVisibility(false);
        cropAreaView.f(false, false);
        cropAreaView.invalidate();
    }

    public final void b(Bitmap bitmap, int i, boolean z, boolean z2, b63 b63Var, smc smcVar, nt6 nt6Var) {
        boolean z3;
        nt6 nt6Var2;
        requestLayout();
        int i2 = 0;
        this.f = false;
        Bitmap bitmap2 = null;
        this.e.g0(null);
        i63 i63Var = this.b;
        ImageView imageView = i63Var.b;
        i63Var.y = z;
        i63Var.d = smcVar;
        i63Var.e = b63Var;
        i63Var.L = i;
        i63Var.x = bitmap;
        CropAreaView cropAreaView = i63Var.a;
        boolean z4 = true;
        if (smcVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        cropAreaView.setIsVideo(z3);
        if (bitmap == null && smcVar == null) {
            i63Var.M = null;
            imageView.setImageDrawable(null);
            nt6Var2 = nt6Var;
        } else {
            int currentWidth = i63Var.getCurrentWidth();
            int currentHeight = i63Var.getCurrentHeight();
            g63 g63Var = i63Var.M;
            if (g63Var != null && z2) {
                float f = currentWidth;
                g63Var.e *= g63Var.a / f;
                g63Var.a = f;
                g63Var.b = currentHeight;
                g63Var.h();
                Matrix matrix = g63Var.k;
                i63 i63Var2 = g63Var.l;
                matrix.getValues(i63Var2.I);
                matrix.reset();
                float f2 = g63Var.e;
                matrix.postScale(f2, f2);
                float[] fArr = i63Var2.I;
                matrix.postTranslate(fArr[2], fArr[5]);
                i63Var2.r(false);
                nt6Var2 = nt6Var;
            } else {
                i63Var.M = new g63(i63Var, currentWidth, currentHeight);
                nt6Var2 = nt6Var;
                cropAreaView.getViewTreeObserver().addOnPreDrawListener(new e63(i63Var, nt6Var2, currentHeight, currentWidth, (byte) 1));
            }
            if (smcVar == null) {
                bitmap2 = i63Var.x;
            }
            imageView.setImageBitmap(bitmap2);
        }
        a63 a63Var = this.c;
        a63Var.setFreeform(z);
        a63Var.b(0.0f);
        a63Var.setMirrored(false);
        a63Var.setRotated(false);
        if (nt6Var2 != null) {
            a63Var.b(nt6Var2.d);
            if (nt6Var2.k == 0) {
                z4 = false;
            }
            a63Var.setRotated(z4);
            a63Var.setMirrored(nt6Var2.l);
        } else {
            a63Var.setRotated(false);
            a63Var.setMirrored(false);
        }
        if (!z) {
            i2 = 4;
        }
        a63Var.setVisibility(i2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i63 i63Var;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (this.f && view == (i63Var = this.b)) {
            RectF actualRect = i63Var.getActualRect();
            int M = am.M(32.0f);
            gi8 gi8Var = (gi8) this.a;
            gi8Var.getClass();
            PhotoViewer photoViewer = gi8Var.a;
            float measuredWidth = (photoViewer.Z7.getMeasuredWidth() - am.M(32.0f)) * photoViewer.D8;
            int i = M / 2;
            int M2 = am.M(2.0f) + (((int) (measuredWidth + am.M(16.0f))) - i);
            int measuredHeight = getMeasuredHeight() - am.M(156.0f);
            float f = actualRect.left;
            float f2 = this.r;
            float f3 = ((M2 - f) * f2) + f;
            float f4 = actualRect.top;
            float A = ah4.A(measuredHeight, f4, f2, f4);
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
            paint.setColor(jwb.w0(jwb.og, this.E));
            paint.setAlpha(Math.min(255, (int) (this.r * 255.0f * this.n)));
            canvas.drawCircle(M2 + i, am.M(8.0f) + measuredHeight + M, am.M(3.0f), paint);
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
        return this.b.getCropLeft() - am.M(14.0f);
    }

    public float getRectY() {
        int i;
        float cropTop = this.b.getCropTop() - am.M(14.0f);
        if (!this.d) {
            i = am.m;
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
                    ((gi8) this.a).c();
                }
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        g63 g63Var;
        super.onLayout(z, i, i2, i3, i4);
        i63 i63Var = this.b;
        CropAreaView cropAreaView = i63Var.a;
        float cropWidth = cropAreaView.getCropWidth();
        if (cropWidth != 0.0f && (g63Var = i63Var.M) != null) {
            cropAreaView.a(i63Var.h, g63Var.a / g63Var.b);
            cropAreaView.setActualRect(cropAreaView.getAspectRatio());
            cropAreaView.d(i63Var.f);
            i63Var.M.f(cropAreaView.getCropWidth() / cropWidth, 0.0f, 0.0f);
            i63Var.r(false);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.h && this.f) {
            if (this.e.H(motionEvent.getX(), motionEvent.getY())) {
                if (motionEvent.getAction() == 1) {
                    ((gi8) this.a).c();
                }
                return true;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAspectRatio(float f) {
        this.b.setAspectRatio(f);
    }

    public void setDelegate(vf8 vf8Var) {
        this.a = vf8Var;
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
        this.w.addListener(new uf8(this, (byte) 1));
        this.w.start();
    }
}
