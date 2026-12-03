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
public final class xd6 extends FrameLayout implements RendererCommon.RendererEvents, zr7 {
    public long E;
    public z30 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final dl3 b;
    public ysb c;
    public TextureView d;
    public de6 e;
    public y81 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final af0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public xd6(Context context, int i) {
        super(context);
        this.a = i;
        af0 af0Var = new af0(context);
        this.s = af0Var;
        af0Var.setAlpha(0.75f);
        addView(af0Var, sye.e(-1, -1, 119));
        dl3 dl3Var = new dl3(context);
        this.b = dl3Var;
        dl3Var.setAlpha(0.0f);
        dl3Var.setVisibility(8);
        addView(dl3Var, sye.e(-1, -1, 119));
    }

    private void setStreamMode(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                y81 y81Var = new y81(getContext());
                this.f = y81Var;
                addView(y81Var, indexOfChild, sye.e(-1, -1, 119));
                de6 de6Var = new de6(getContext(), new bo4(this, (byte) 12));
                this.e = de6Var;
                addView(de6Var, indexOfChild + 1, sye.e(-1, -1, 119));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, sye.e(-1, -1, 119));
            ysb ysbVar = new ysb(getContext());
            this.c = ysbVar;
            ysbVar.setOpaque(false);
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
        de6 de6Var2 = this.e;
        int i4 = 8;
        if (de6Var2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            de6Var2.setVisibility(i2);
            y81 y81Var2 = this.f;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            y81Var2.setVisibility(i3);
        }
        ysb ysbVar2 = this.c;
        if (ysbVar2 == null) {
            ysbVar2 = null;
        }
        if (ysbVar2 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            ysbVar2.setVisibility(i);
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

    public final void a(wd6 wd6Var) {
        if (wd6Var instanceof tv9) {
            setStreamMode(true);
            ((tv9) wd6Var).L(this.e);
        } else if (wd6Var instanceof mv9) {
            setStreamMode(false);
            ((mv9) wd6Var).L(getSink());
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
        ysb ysbVar = this.c;
        if (ysbVar != null) {
            ysbVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        float f;
        bn3 bn3Var;
        if (this.I == z) {
            return;
        }
        this.I = z;
        dl3 dl3Var = this.b;
        int i = 0;
        dl3Var.setVisibility(0);
        a61 a61Var = (a61) dl3Var.d;
        ViewPropertyAnimator animate = dl3Var.animate();
        if (this.I) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setInterpolator(j63.h).setDuration(320L).withEndAction(new wgc((byte) 23, this, z)).start();
        a61Var.setVisibility((!z || runnable == null) ? 8 : 8);
        if (runnable == null) {
            bn3Var = null;
        } else {
            bn3Var = new bn3(runnable, (byte) 5);
        }
        a61Var.setOnClickListener(bn3Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wd6 wd6Var;
        ud6 ud6Var;
        if (i == ds7.F2) {
            long longValue = ((Long) objArr[0]).longValue();
            z30 z30Var = this.F;
            if (z30Var != null && (wd6Var = (wd6) z30Var.b) != null && wd6Var.j() == longValue) {
                boolean p = ((wd6) this.F.b).p();
                if (((wd6) this.F.b).b()) {
                    wd6 wd6Var2 = (wd6) this.F.b;
                    Objects.requireNonNull(wd6Var2);
                    ud6Var = new ud6(wd6Var2, (byte) 9);
                } else {
                    ud6Var = null;
                }
                d(ud6Var, p);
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
        if (ol.m0) {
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
        if (ol.m0 && (view instanceof TextureView) && view.getVisibility() == 0) {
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

    public final void e(long r27, defpackage.z30 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xd6.e(long, z30):void");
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
            np8.t(animate.alpha(f), j63.h, 320L);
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
                ysb ysbVar = this.c;
                if (ysbVar == null) {
                    ysbVar = null;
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
                this.d.setTranslationY(z00.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
                b(ysbVar, measuredWidth, measuredHeight);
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
        ysb ysbVar = this.c;
        if (ysbVar != null) {
            return ysbVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        ysb ysbVar = this.c;
        if (ysbVar != null) {
            return ysbVar;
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
        ds7.f(this.a).b(this, ds7.F2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        ysb ysbVar = this.c;
        if (ysbVar != null) {
            ysbVar.e();
        }
        ds7.f(this.a).n(this, ds7.F2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onFirstFrameRendered() {
        if (!this.y) {
            z30 z30Var = this.F;
            if (z30Var != null && !z30Var.a) {
                z30Var.a = true;
                z30Var.m();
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
            ysb ysbVar = this.c;
            if (ysbVar == null) {
                ysbVar = null;
            }
            ysbVar.layout(0, 0, ysbVar.getMeasuredWidth(), ysbVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            de6 de6Var = this.e;
            de6Var.layout(0, 0, de6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.r && this.d != null) {
            this.G = true;
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            ysb ysbVar = this.c;
            if (ysbVar != null) {
                ysbVar.setScreenRotation(defaultDisplay.getRotation());
            }
            this.G = false;
            super.onMeasure(i, i2);
            ysb ysbVar2 = this.c;
            if (ysbVar2 == null) {
                ysbVar2 = null;
            }
            this.d.getLayoutParams().width = ysbVar2.getMeasuredWidth();
            this.d.getLayoutParams().height = ysbVar2.getMeasuredHeight();
            super.onMeasure(i, i2);
            ysb ysbVar3 = this.c;
            if (ysbVar3 != null) {
                ysbVar3.f();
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
            ds7 f = ds7.f(this.a);
            int i2 = ds7.F2;
            f.n(this, i2);
            this.a = i;
            ds7.f(i).b(this, i2);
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
