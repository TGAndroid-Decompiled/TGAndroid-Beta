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
public final class zm6 extends FrameLayout implements RendererCommon.RendererEvents, a38 {
    public long H;
    public s50 I;
    public boolean J;
    public float K;
    public boolean L;
    public int a;
    public final lp3 b;
    public rqd c;
    public TextureView d;
    public fn6 e;
    public ya1 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final vg0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public zm6(Context context, int i) {
        super(context);
        this.a = i;
        vg0 vg0Var = new vg0(context);
        this.s = vg0Var;
        vg0Var.setAlpha(0.75f);
        addView(vg0Var, tzg.e(-1, -1, 119));
        lp3 lp3Var = new lp3(context);
        this.b = lp3Var;
        lp3Var.setAlpha(0.0f);
        lp3Var.setVisibility(8);
        addView(lp3Var, tzg.e(-1, -1, 119));
    }

    private void setStreamMode(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                ya1 ya1Var = new ya1(getContext());
                this.f = ya1Var;
                addView(ya1Var, indexOfChild, tzg.e(-1, -1, 119));
                fn6 fn6Var = new fn6(getContext(), new zo4(this, (byte) 13));
                this.e = fn6Var;
                addView(fn6Var, indexOfChild + 1, tzg.e(-1, -1, 119));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, tzg.e(-1, -1, 119));
            rqd rqdVar = new rqd(getContext());
            this.c = rqdVar;
            rqdVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, tzg.e(-1, -1, 119));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        fn6 fn6Var2 = this.e;
        int i4 = 8;
        if (fn6Var2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            fn6Var2.setVisibility(i2);
            ya1 ya1Var2 = this.f;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            ya1Var2.setVisibility(i3);
        }
        rqd rqdVar2 = this.c;
        if (rqdVar2 == null) {
            rqdVar2 = null;
        }
        if (rqdVar2 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            rqdVar2.setVisibility(i);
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

    public final void a(ym6 ym6Var) {
        if (ym6Var instanceof e8a) {
            setStreamMode(true);
            ((e8a) ym6Var).L(this.e);
        } else if (ym6Var instanceof x7a) {
            setStreamMode(false);
            ((x7a) ym6Var).L(getSink());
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
        view.setTranslationY(((f2 - (measuredHeight * max)) / 2.0f) - (this.K / 2.0f));
    }

    public final void c() {
        rqd rqdVar = this.c;
        if (rqdVar != null) {
            rqdVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        float f;
        jr3 jr3Var;
        if (this.L == z) {
            return;
        }
        this.L = z;
        lp3 lp3Var = this.b;
        int i = 0;
        lp3Var.setVisibility(0);
        z71 z71Var = (z71) lp3Var.d;
        ViewPropertyAnimator animate = lp3Var.animate();
        if (this.L) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setInterpolator(d93.h).setDuration(320L).withEndAction(new lfe((byte) 23, this, z)).start();
        z71Var.setVisibility((!z || runnable == null) ? 8 : 8);
        if (runnable == null) {
            jr3Var = null;
        } else {
            jr3Var = new jr3(runnable, (byte) 7);
        }
        z71Var.setOnClickListener(jr3Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ym6 ym6Var;
        wm6 wm6Var;
        if (i == e38.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            s50 s50Var = this.I;
            if (s50Var != null && (ym6Var = (ym6) s50Var.b) != null && ym6Var.j() == longValue) {
                boolean p = ((ym6) this.I.b).p();
                if (((ym6) this.I.b).b()) {
                    ym6 ym6Var2 = (ym6) this.I.b;
                    Objects.requireNonNull(ym6Var2);
                    wm6Var = new wm6(ym6Var2, (byte) 9);
                } else {
                    wm6Var = null;
                }
                d(wm6Var, p);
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
        if (an.n0) {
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
        if (an.n0 && (view instanceof TextureView) && view.getVisibility() == 0) {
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

    public final void e(long r27, defpackage.s50 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm6.e(long, s50):void");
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
            g19.u(animate.alpha(f), d93.h, 320L);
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
                    this.f.setTranslationY((-this.K) / 2.0f);
                    b(this.e, measuredWidth, measuredHeight);
                    return;
                }
                return;
            }
            TextureView textureView = this.d;
            if (textureView != null) {
                rqd rqdVar = this.c;
                if (rqdVar == null) {
                    rqdVar = null;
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
                this.d.setTranslationY(w50.c(f4, max, f3, 2.0f) - (this.K / 2.0f));
                b(rqdVar, measuredWidth, measuredHeight);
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
            addView(view, tzg.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        rqd rqdVar = this.c;
        if (rqdVar != null) {
            return rqdVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        rqd rqdVar = this.c;
        if (rqdVar != null) {
            return rqdVar;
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
        e38.f(this.a).b(this, e38.H2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        rqd rqdVar = this.c;
        if (rqdVar != null) {
            rqdVar.e();
        }
        e38.f(this.a).n(this, e38.H2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onFirstFrameRendered() {
        if (!this.y) {
            s50 s50Var = this.I;
            if (s50Var != null && !s50Var.a) {
                s50Var.a = true;
                s50Var.m();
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
            rqd rqdVar = this.c;
            if (rqdVar == null) {
                rqdVar = null;
            }
            rqdVar.layout(0, 0, rqdVar.getMeasuredWidth(), rqdVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            fn6 fn6Var = this.e;
            fn6Var.layout(0, 0, fn6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.r && this.d != null) {
            this.J = true;
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            rqd rqdVar = this.c;
            if (rqdVar != null) {
                rqdVar.setScreenRotation(defaultDisplay.getRotation());
            }
            this.J = false;
            super.onMeasure(i, i2);
            rqd rqdVar2 = this.c;
            if (rqdVar2 == null) {
                rqdVar2 = null;
            }
            this.d.getLayoutParams().width = rqdVar2.getMeasuredWidth();
            this.d.getLayoutParams().height = rqdVar2.getMeasuredHeight();
            super.onMeasure(i, i2);
            rqd rqdVar3 = this.c;
            if (rqdVar3 != null) {
                rqdVar3.f();
                return;
            }
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.J) {
            return;
        }
        super.requestLayout();
    }

    public void setAccount(int i) {
        if (this.a == i) {
            return;
        }
        if (isAttachedToWindow()) {
            e38 f = e38.f(this.a);
            int i2 = e38.H2;
            f.n(this, i2);
            this.a = i;
            e38.f(i).b(this, i2);
            return;
        }
        this.a = i;
    }

    public void setKeyboardOffset(float f) {
        this.K = f;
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
