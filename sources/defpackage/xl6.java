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
public final class xl6 extends FrameLayout implements RendererCommon.RendererEvents, r18 {
    public long H;
    public u40 I;
    public boolean J;
    public float K;
    public boolean L;
    public int a;
    public final no3 b;
    public l5c c;
    public TextureView d;
    public dm6 e;
    public ea1 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final xf0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public xl6(Context context, int i) {
        super(context);
        this.a = i;
        xf0 xf0Var = new xf0(context);
        this.s = xf0Var;
        xf0Var.setAlpha(0.75f);
        addView(xf0Var, zdf.e(-1, -1, 119));
        no3 no3Var = new no3(context);
        this.b = no3Var;
        no3Var.setAlpha(0.0f);
        no3Var.setVisibility(8);
        addView(no3Var, zdf.e(-1, -1, 119));
    }

    private void setStreamMode(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                ea1 ea1Var = new ea1(getContext());
                this.f = ea1Var;
                addView(ea1Var, indexOfChild, zdf.e(-1, -1, 119));
                dm6 dm6Var = new dm6(getContext(), new br4(this, (byte) 12));
                this.e = dm6Var;
                addView(dm6Var, indexOfChild + 1, zdf.e(-1, -1, 119));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, zdf.e(-1, -1, 119));
            l5c l5cVar = new l5c(getContext());
            this.c = l5cVar;
            l5cVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, zdf.e(-1, -1, 119));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        dm6 dm6Var2 = this.e;
        int i4 = 8;
        if (dm6Var2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            dm6Var2.setVisibility(i2);
            ea1 ea1Var2 = this.f;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            ea1Var2.setVisibility(i3);
        }
        l5c l5cVar2 = this.c;
        if (l5cVar2 == null) {
            l5cVar2 = null;
        }
        if (l5cVar2 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            l5cVar2.setVisibility(i);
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

    public final void a(wl6 wl6Var) {
        if (wl6Var instanceof x6a) {
            setStreamMode(true);
            ((x6a) wl6Var).L(this.e);
        } else if (wl6Var instanceof q6a) {
            setStreamMode(false);
            ((q6a) wl6Var).L(getSink());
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
        l5c l5cVar = this.c;
        if (l5cVar != null) {
            l5cVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        float f;
        lq3 lq3Var;
        if (this.L == z) {
            return;
        }
        this.L = z;
        no3 no3Var = this.b;
        int i = 0;
        no3Var.setVisibility(0);
        f71 f71Var = (f71) no3Var.d;
        ViewPropertyAnimator animate = no3Var.animate();
        if (this.L) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setInterpolator(i83.h).setDuration(320L).withEndAction(new ytc((byte) 23, this, z)).start();
        f71Var.setVisibility((!z || runnable == null) ? 8 : 8);
        if (runnable == null) {
            lq3Var = null;
        } else {
            lq3Var = new lq3(runnable, (byte) 7);
        }
        f71Var.setOnClickListener(lq3Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wl6 wl6Var;
        ul6 ul6Var;
        if (i == v18.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            u40 u40Var = this.I;
            if (u40Var != null && (wl6Var = (wl6) u40Var.b) != null && wl6Var.j() == longValue) {
                boolean p = ((wl6) this.I.b).p();
                if (((wl6) this.I.b).b()) {
                    wl6 wl6Var2 = (wl6) this.I.b;
                    Objects.requireNonNull(wl6Var2);
                    ul6Var = new ul6(wl6Var2, (byte) 9);
                } else {
                    ul6Var = null;
                }
                d(ul6Var, p);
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
        if (cm.n0) {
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
        if (cm.n0 && (view instanceof TextureView) && view.getVisibility() == 0) {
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

    public final void e(long r27, defpackage.u40 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl6.e(long, u40):void");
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
            wz8.u(animate.alpha(f), i83.h, 320L);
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
                l5c l5cVar = this.c;
                if (l5cVar == null) {
                    l5cVar = null;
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
                this.d.setTranslationY(y40.c(f4, max, f3, 2.0f) - (this.K / 2.0f));
                b(l5cVar, measuredWidth, measuredHeight);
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
            addView(view, zdf.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        l5c l5cVar = this.c;
        if (l5cVar != null) {
            return l5cVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        l5c l5cVar = this.c;
        if (l5cVar != null) {
            return l5cVar;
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
        v18.f(this.a).b(this, v18.H2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        l5c l5cVar = this.c;
        if (l5cVar != null) {
            l5cVar.e();
        }
        v18.f(this.a).n(this, v18.H2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onFirstFrameRendered() {
        if (!this.y) {
            u40 u40Var = this.I;
            if (u40Var != null && !u40Var.a) {
                u40Var.a = true;
                u40Var.m();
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
            l5c l5cVar = this.c;
            if (l5cVar == null) {
                l5cVar = null;
            }
            l5cVar.layout(0, 0, l5cVar.getMeasuredWidth(), l5cVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            dm6 dm6Var = this.e;
            dm6Var.layout(0, 0, dm6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.r && this.d != null) {
            this.J = true;
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            l5c l5cVar = this.c;
            if (l5cVar != null) {
                l5cVar.setScreenRotation(defaultDisplay.getRotation());
            }
            this.J = false;
            super.onMeasure(i, i2);
            l5c l5cVar2 = this.c;
            if (l5cVar2 == null) {
                l5cVar2 = null;
            }
            this.d.getLayoutParams().width = l5cVar2.getMeasuredWidth();
            this.d.getLayoutParams().height = l5cVar2.getMeasuredHeight();
            super.onMeasure(i, i2);
            l5c l5cVar3 = this.c;
            if (l5cVar3 != null) {
                l5cVar3.f();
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
            v18 f = v18.f(this.a);
            int i2 = v18.H2;
            f.n(this, i2);
            this.a = i;
            v18.f(i).b(this, i2);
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
