package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.RendererCommon;
import org.webrtc.VideoSink;
public final class zd6 extends FrameLayout implements RendererCommon.RendererEvents, as7 {
    public long E;
    public a40 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final el3 b;
    public zsb c;
    public TextureView d;
    public fe6 e;
    public z81 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final bf0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public zd6(Context context, int i) {
        super(context);
        this.a = i;
        bf0 bf0Var = new bf0(context);
        this.s = bf0Var;
        bf0Var.setAlpha(0.75f);
        addView(bf0Var, sye.e(-1, -1, 119));
        el3 el3Var = new el3(context);
        this.b = el3Var;
        el3Var.setAlpha(0.0f);
        el3Var.setVisibility(8);
        addView(el3Var, sye.e(-1, -1, 119));
    }

    private void setStreamMode(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                z81 z81Var = new z81(getContext());
                this.f = z81Var;
                addView(z81Var, indexOfChild, sye.e(-1, -1, 119));
                fe6 fe6Var = new fe6(getContext(), new do4(this, (byte) 12));
                this.e = fe6Var;
                addView(fe6Var, indexOfChild + 1, sye.e(-1, -1, 119));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, sye.e(-1, -1, 119));
            zsb zsbVar = new zsb(getContext());
            this.c = zsbVar;
            zsbVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, sye.e(-1, -1, 119));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        fe6 fe6Var2 = this.e;
        int i4 = 8;
        if (fe6Var2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            fe6Var2.setVisibility(i2);
            z81 z81Var2 = this.f;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            z81Var2.setVisibility(i3);
        }
        zsb zsbVar2 = this.c;
        if (zsbVar2 == null) {
            zsbVar2 = null;
        }
        if (zsbVar2 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            zsbVar2.setVisibility(i);
            TextureView textureView2 = this.d;
            if (!z) {
                i4 = 0;
            }
            textureView2.setVisibility(i4);
        }
        if (this.r != z) {
            this.r = z;
            this.y = false;
            f(false, false);
            requestLayout();
        }
    }

    public final void a(yd6 yd6Var) {
        if (yd6Var instanceof uv9) {
            setStreamMode(true);
            ((uv9) yd6Var).L(this.e);
        } else if (yd6Var instanceof nv9) {
            setStreamMode(false);
            ((nv9) yd6Var).L(getSink());
        }
    }

    public final void b(View view, int i, int i2) {
        float measuredWidth = view.getMeasuredWidth();
        float f = i;
        float measuredHeight = view.getMeasuredHeight();
        float f2 = i2;
        float max = Math.max(measuredWidth / f, measuredHeight / f2);
        view.setScaleX(max);
        view.setScaleY(max);
        view.setTranslationX((f - (measuredWidth * max)) / 2.0f);
        view.setTranslationY(((f2 - (measuredHeight * max)) / 2.0f) - (this.H / 2.0f));
    }

    public final void c() {
        zsb zsbVar = this.c;
        if (zsbVar != null) {
            zsbVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        float f;
        cn3 cn3Var;
        if (this.I == z) {
            return;
        }
        this.I = z;
        el3 el3Var = this.b;
        int i = 0;
        el3Var.setVisibility(0);
        b61 b61Var = (b61) el3Var.d;
        ViewPropertyAnimator animate = el3Var.animate();
        if (this.I) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setInterpolator(k63.h).setDuration(320L).withEndAction(new xgc((byte) 23, this, z)).start();
        b61Var.setVisibility((!z || runnable == null) ? 8 : 8);
        if (runnable == null) {
            cn3Var = null;
        } else {
            cn3Var = new cn3(runnable, (byte) 5);
        }
        b61Var.setOnClickListener(cn3Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yd6 yd6Var;
        wd6 wd6Var;
        if (i == es7.F2) {
            long longValue = ((Long) objArr[0]).longValue();
            a40 a40Var = this.F;
            if (a40Var != null && (yd6Var = (yd6) a40Var.b) != null && yd6Var.j() == longValue) {
                boolean p = ((yd6) this.F.b).p();
                if (((yd6) this.F.b).b()) {
                    yd6 yd6Var2 = (yd6) this.F.b;
                    Objects.requireNonNull(yd6Var2);
                    wd6Var = new wd6(yd6Var2, (byte) 9);
                } else {
                    wd6Var = null;
                }
                d(wd6Var, p);
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        Bitmap bitmap;
        if (pl.n0) {
            if (this.r) {
                if (this.f != null) {
                    canvas.save();
                    canvas.translate(this.f.getX(), this.f.getY());
                    this.f.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            }
            TextureView textureView = this.d;
            if (textureView != null && (bitmap = textureView.getBitmap()) != null) {
                canvas.save();
                canvas.translate(this.d.getX(), this.d.getY());
                canvas.scale((this.d.getScaleX() * this.d.getWidth()) / bitmap.getWidth(), (this.d.getScaleY() * this.d.getHeight()) / bitmap.getHeight());
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                canvas.restore();
                return;
            }
            return;
        }
        super.draw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (pl.n0 && (view instanceof TextureView) && view.getVisibility() == 0) {
            TextureView textureView = (TextureView) view;
            Bitmap bitmap = textureView.getBitmap();
            if (bitmap != null) {
                canvas.save();
                canvas.translate(textureView.getX(), textureView.getY());
                canvas.scale((textureView.getScaleX() * textureView.getWidth()) / bitmap.getWidth(), (textureView.getScaleY() * textureView.getHeight()) / bitmap.getHeight());
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                canvas.restore();
                return true;
            }
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(long r27, defpackage.a40 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd6.e(long, a40):void");
    }

    public final void f(boolean z, boolean z2) {
        View textureView;
        if ((!z && z2) || (textureView = getTextureView()) == null) {
            return;
        }
        float f = 0.0f;
        if (z2) {
            ViewPropertyAnimator animate = textureView.animate();
            if (z) {
                f = 1.0f;
            }
            op8.t(animate.alpha(f), k63.h, 320L);
            return;
        }
        textureView.animate().cancel();
        if (z) {
            f = 1.0f;
        }
        textureView.setAlpha(f);
    }

    public final void g() {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (isAttachedToWindow() && measuredWidth > 0 && measuredHeight > 0) {
            if (this.r) {
                if (this.e != null) {
                    this.f.setTranslationY((-this.H) / 2.0f);
                    b(this.e, measuredWidth, measuredHeight);
                    return;
                }
                return;
            }
            TextureView textureView = this.d;
            if (textureView != null) {
                zsb zsbVar = this.c;
                if (zsbVar == null) {
                    zsbVar = null;
                }
                int measuredWidth2 = textureView.getMeasuredWidth();
                int measuredHeight2 = this.d.getMeasuredHeight();
                this.d.setPivotX(0.0f);
                this.d.setPivotY(0.0f);
                float f = measuredWidth;
                float f2 = measuredWidth2;
                float f3 = measuredHeight;
                float f4 = measuredHeight2;
                float max = Math.max(f / f2, f3 / f4);
                this.d.setScaleX(max);
                this.d.setScaleY(max);
                this.d.setTranslationX((f - (f2 * max)) / 2.0f);
                this.d.setTranslationY(a10.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
                b(zsbVar, measuredWidth, measuredHeight);
            }
        }
    }

    public Bitmap getBitmap() {
        TextureView videoTextureView = getVideoTextureView();
        if (videoTextureView != null) {
            return videoTextureView.getBitmap();
        }
        return null;
    }

    public View getPlaceholderView() {
        if (this.w == null) {
            View view = new View(getContext());
            this.w = view;
            addView(view, sye.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        zsb zsbVar = this.c;
        if (zsbVar != null) {
            return zsbVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        zsb zsbVar = this.c;
        if (zsbVar != null) {
            return zsbVar;
        }
        return null;
    }

    public TextureView getVideoTextureView() {
        if (this.r) {
            return this.e;
        }
        return this.c;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
        es7.f(this.a).b(this, es7.F2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        zsb zsbVar = this.c;
        if (zsbVar != null) {
            zsbVar.e();
        }
        es7.f(this.a).n(this, es7.F2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onFirstFrameRendered() {
        if (!this.y) {
            a40 a40Var = this.F;
            if (a40Var != null && !a40Var.a) {
                a40Var.a = true;
                a40Var.m();
            }
            this.y = true;
        }
        f(true, true);
        Runnable runnable = this.x;
        if (runnable != null) {
            runnable.run();
            this.x = null;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        this.s.layout(0, 0, i5, i6);
        this.b.layout(0, 0, i5, i6);
        View view = this.w;
        if (view != null) {
            view.layout(0, 0, i5, i6);
        }
        TextureView textureView = this.d;
        if (textureView != null) {
            textureView.layout(0, 0, textureView.getMeasuredWidth(), this.d.getMeasuredHeight());
            zsb zsbVar = this.c;
            if (zsbVar == null) {
                zsbVar = null;
            }
            zsbVar.layout(0, 0, zsbVar.getMeasuredWidth(), zsbVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            fe6 fe6Var = this.e;
            fe6Var.layout(0, 0, fe6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.r && this.d != null) {
            this.G = true;
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            zsb zsbVar = this.c;
            if (zsbVar != null) {
                zsbVar.setScreenRotation(defaultDisplay.getRotation());
            }
            this.G = false;
            super.onMeasure(i, i2);
            zsb zsbVar2 = this.c;
            if (zsbVar2 == null) {
                zsbVar2 = null;
            }
            this.d.getLayoutParams().width = zsbVar2.getMeasuredWidth();
            this.d.getLayoutParams().height = zsbVar2.getMeasuredHeight();
            super.onMeasure(i, i2);
            zsb zsbVar3 = this.c;
            if (zsbVar3 != null) {
                zsbVar3.f();
                return;
            }
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.G) {
            return;
        }
        super.requestLayout();
    }

    public void setAccount(int i) {
        if (this.a == i) {
            return;
        }
        if (isAttachedToWindow()) {
            es7 f = es7.f(this.a);
            int i2 = es7.F2;
            f.n(this, i2);
            this.a = i;
            es7.f(i).b(this, i2);
            return;
        }
        this.a = i;
    }

    public void setKeyboardOffset(float f) {
        this.H = f;
        g();
    }

    public void setOnFirstFrameCallback(Runnable runnable) {
        this.x = runnable;
    }

    public void setSecure(boolean z) {
    }

    @Override
    public final void onFrameResolutionChanged(int i, int i2, int i3) {
    }
}
