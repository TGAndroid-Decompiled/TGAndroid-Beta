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
public final class xg6 extends FrameLayout implements RendererCommon.RendererEvents, ax7 {
    public long H;
    public d50 I;
    public boolean J;
    public float K;
    public boolean L;
    public int a;
    public final mm3 b;
    public ble c;
    public TextureView d;
    public dh6 e;
    public u91 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final cg0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public xg6(Context context, int i) {
        super(context);
        this.a = i;
        cg0 cg0Var = new cg0(context);
        this.s = cg0Var;
        cg0Var.setAlpha(0.75f);
        addView(cg0Var, euh.e(-1, -1, 119));
        mm3 mm3Var = new mm3(context);
        this.b = mm3Var;
        mm3Var.setAlpha(0.0f);
        mm3Var.setVisibility(8);
        addView(mm3Var, euh.e(-1, -1, 119));
    }

    private void setStreamMode(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                u91 u91Var = new u91(getContext());
                this.f = u91Var;
                addView(u91Var, indexOfChild, euh.e(-1, -1, 119));
                dh6 dh6Var = new dh6(getContext(), new nk4(this));
                this.e = dh6Var;
                addView(dh6Var, indexOfChild + 1, euh.e(-1, -1, 119));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, euh.e(-1, -1, 119));
            ble bleVar = new ble(getContext());
            this.c = bleVar;
            bleVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, euh.e(-1, -1, 119));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        dh6 dh6Var2 = this.e;
        int i4 = 8;
        if (dh6Var2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            dh6Var2.setVisibility(i2);
            u91 u91Var2 = this.f;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            u91Var2.setVisibility(i3);
        }
        ble bleVar2 = this.c;
        if (bleVar2 == null) {
            bleVar2 = null;
        }
        if (bleVar2 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            bleVar2.setVisibility(i);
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

    public final void a(wg6 wg6Var) {
        if (wg6Var instanceof m0a) {
            setStreamMode(true);
            ((m0a) wg6Var).L(this.e);
        } else if (wg6Var instanceof g0a) {
            setStreamMode(false);
            ((g0a) wg6Var).L(getSink());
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
        ble bleVar = this.c;
        if (bleVar != null) {
            bleVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        float f;
        ko3 ko3Var;
        if (this.L == z) {
            return;
        }
        this.L = z;
        mm3 mm3Var = this.b;
        int i = 0;
        mm3Var.setVisibility(0);
        w61 w61Var = (w61) mm3Var.d;
        ViewPropertyAnimator animate = mm3Var.animate();
        if (this.L) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setInterpolator(i63.h).setDuration(320L).withEndAction(new s9f(this, z, (byte) 23)).start();
        w61Var.setVisibility((!z || runnable == null) ? 8 : 8);
        if (runnable == null) {
            ko3Var = null;
        } else {
            ko3Var = new ko3(runnable, (byte) 7);
        }
        w61Var.setOnClickListener(ko3Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wg6 wg6Var;
        ug6 ug6Var;
        if (i == ex7.H2) {
            long longValue = ((Long) objArr[0]).longValue();
            d50 d50Var = this.I;
            if (d50Var != null && (wg6Var = (wg6) d50Var.b) != null && wg6Var.j() == longValue) {
                boolean p = ((wg6) this.I.b).p();
                if (((wg6) this.I.b).b()) {
                    wg6 wg6Var2 = (wg6) this.I.b;
                    Objects.requireNonNull(wg6Var2);
                    ug6Var = new ug6(wg6Var2, (byte) 9);
                } else {
                    ug6Var = null;
                }
                d(ug6Var, p);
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
        if (nm.n0) {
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
        if (nm.n0 && (view instanceof TextureView) && view.getVisibility() == 0) {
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

    public final void e(long r27, defpackage.d50 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg6.e(long, d50):void");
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
            nu8.u(animate.alpha(f), i63.h, 320L);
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
                ble bleVar = this.c;
                if (bleVar == null) {
                    bleVar = null;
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
                this.d.setTranslationY(h50.c(f4, max, f3, 2.0f) - (this.K / 2.0f));
                b(bleVar, measuredWidth, measuredHeight);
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
            addView(view, euh.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        ble bleVar = this.c;
        if (bleVar != null) {
            return bleVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        ble bleVar = this.c;
        if (bleVar != null) {
            return bleVar;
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
        ex7.f(this.a).b(this, ex7.H2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        ble bleVar = this.c;
        if (bleVar != null) {
            bleVar.e();
        }
        ex7.f(this.a).n(this, ex7.H2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onFirstFrameRendered() {
        if (!this.y) {
            d50 d50Var = this.I;
            if (d50Var != null && !d50Var.a) {
                d50Var.a = true;
                d50Var.m();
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
            ble bleVar = this.c;
            if (bleVar == null) {
                bleVar = null;
            }
            bleVar.layout(0, 0, bleVar.getMeasuredWidth(), bleVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            dh6 dh6Var = this.e;
            dh6Var.layout(0, 0, dh6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.r && this.d != null) {
            this.J = true;
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            ble bleVar = this.c;
            if (bleVar != null) {
                bleVar.setScreenRotation(defaultDisplay.getRotation());
            }
            this.J = false;
            super.onMeasure(i, i2);
            ble bleVar2 = this.c;
            if (bleVar2 == null) {
                bleVar2 = null;
            }
            this.d.getLayoutParams().width = bleVar2.getMeasuredWidth();
            this.d.getLayoutParams().height = bleVar2.getMeasuredHeight();
            super.onMeasure(i, i2);
            ble bleVar3 = this.c;
            if (bleVar3 != null) {
                bleVar3.f();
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
            ex7 f = ex7.f(this.a);
            int i2 = ex7.H2;
            f.n(this, i2);
            this.a = i;
            ex7.f(i).b(this, i2);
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
