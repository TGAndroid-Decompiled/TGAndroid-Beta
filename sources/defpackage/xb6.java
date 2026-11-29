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
public final class xb6 extends FrameLayout implements RendererCommon.RendererEvents, kp7 {
    public long E;
    public c40 F;
    public boolean G;
    public float H;
    public boolean I;
    public int a;
    public final mk3 b;
    public cqb c;
    public TextureView d;
    public dc6 e;
    public b91 f;
    public Bitmap h;
    public long n;
    public boolean r;
    public final df0 s;
    public View w;
    public Runnable x;
    public boolean y;

    public xb6(Context context, int i) {
        super(context);
        this.a = i;
        df0 df0Var = new df0(context);
        this.s = df0Var;
        df0Var.setAlpha(0.75f);
        addView(df0Var, dve.e(-1, -1, 119));
        mk3 mk3Var = new mk3(context);
        this.b = mk3Var;
        mk3Var.setAlpha(0.0f);
        mk3Var.setVisibility(8);
        addView(mk3Var, dve.e(-1, -1, 119));
    }

    private void setStreamMode(boolean z) {
        int i;
        int i2;
        int i3;
        View view = this.b;
        if (z) {
            if (this.e == null) {
                int indexOfChild = indexOfChild(view);
                b91 b91Var = new b91(getContext());
                this.f = b91Var;
                addView(b91Var, indexOfChild, dve.e(-1, -1, 119));
                dc6 dc6Var = new dc6(getContext(), new dj4(this, (byte) 12));
                this.e = dc6Var;
                addView(dc6Var, indexOfChild + 1, dve.e(-1, -1, 119));
                this.e.setAlpha(0.0f);
            }
        } else if (this.d == null) {
            int indexOfChild2 = indexOfChild(view);
            TextureView textureView = new TextureView(getContext());
            this.d = textureView;
            addView(textureView, indexOfChild2, dve.e(-1, -1, 119));
            cqb cqbVar = new cqb(getContext());
            this.c = cqbVar;
            cqbVar.setOpaque(false);
            this.c.setEnableHardwareScaler(true);
            this.c.setIsCamera(true);
            this.c.setRotateTextureWithScreen(true);
            this.c.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
            addView(this.c, indexOfChild2 + 1, dve.e(-1, -1, 119));
            this.c.setAlpha(1.0f);
            if (isAttachedToWindow()) {
                c();
            }
        }
        dc6 dc6Var2 = this.e;
        int i4 = 8;
        if (dc6Var2 != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            dc6Var2.setVisibility(i2);
            b91 b91Var2 = this.f;
            if (z) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            b91Var2.setVisibility(i3);
        }
        cqb cqbVar2 = this.c;
        if (cqbVar2 == null) {
            cqbVar2 = null;
        }
        if (cqbVar2 != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            cqbVar2.setVisibility(i);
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

    public final void a(wb6 wb6Var) {
        if (wb6Var instanceof ct9) {
            setStreamMode(true);
            ((ct9) wb6Var).L(this.e);
        } else if (wb6Var instanceof vs9) {
            setStreamMode(false);
            ((vs9) wb6Var).L(getSink());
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
        cqb cqbVar = this.c;
        if (cqbVar != null) {
            cqbVar.b(VideoCapturerDevice.getEglBase().getEglBaseContext(), this);
            this.c.setBackgroundRenderer(this.d);
        }
    }

    public final void d(Runnable runnable, boolean z) {
        float f;
        lm3 lm3Var;
        if (this.I == z) {
            return;
        }
        this.I = z;
        mk3 mk3Var = this.b;
        int i = 0;
        mk3Var.setVisibility(0);
        c61 c61Var = (c61) mk3Var.d;
        ViewPropertyAnimator animate = mk3Var.animate();
        if (this.I) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        animate.alpha(f).setInterpolator(r53.h).setDuration(320L).withEndAction(new zdc((byte) 23, this, z)).start();
        c61Var.setVisibility((!z || runnable == null) ? 8 : 8);
        if (runnable == null) {
            lm3Var = null;
        } else {
            lm3Var = new lm3(runnable, (byte) 5);
        }
        c61Var.setOnClickListener(lm3Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wb6 wb6Var;
        ub6 ub6Var;
        if (i == op7.F2) {
            long longValue = ((Long) objArr[0]).longValue();
            c40 c40Var = this.F;
            if (c40Var != null && (wb6Var = (wb6) c40Var.b) != null && wb6Var.j() == longValue) {
                boolean p = ((wb6) this.F.b).p();
                if (((wb6) this.F.b).b()) {
                    wb6 wb6Var2 = (wb6) this.F.b;
                    Objects.requireNonNull(wb6Var2);
                    ub6Var = new ub6(wb6Var2, (byte) 9);
                } else {
                    ub6Var = null;
                }
                d(ub6Var, p);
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
        if (hm.m0) {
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
        if (hm.m0 && (view instanceof TextureView) && view.getVisibility() == 0) {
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

    public final void e(long r27, defpackage.c40 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xb6.e(long, c40):void");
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
            um8.t(animate.alpha(f), r53.h, 320L);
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
                cqb cqbVar = this.c;
                if (cqbVar == null) {
                    cqbVar = null;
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
                this.d.setTranslationY(b10.c(f4, max, f3, 2.0f) - (this.H / 2.0f));
                b(cqbVar, measuredWidth, measuredHeight);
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
            addView(view, dve.g());
        }
        return this.w;
    }

    public VideoSink getSink() {
        setStreamMode(false);
        cqb cqbVar = this.c;
        if (cqbVar != null) {
            return cqbVar;
        }
        return null;
    }

    public View getTextureView() {
        if (this.r) {
            return this.e;
        }
        cqb cqbVar = this.c;
        if (cqbVar != null) {
            return cqbVar;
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
        op7.f(this.a).b(this, op7.F2);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y = false;
        f(false, false);
        cqb cqbVar = this.c;
        if (cqbVar != null) {
            cqbVar.e();
        }
        op7.f(this.a).n(this, op7.F2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override
    public final void onFirstFrameRendered() {
        if (!this.y) {
            c40 c40Var = this.F;
            if (c40Var != null && !c40Var.a) {
                c40Var.a = true;
                c40Var.m();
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
            cqb cqbVar = this.c;
            if (cqbVar == null) {
                cqbVar = null;
            }
            cqbVar.layout(0, 0, cqbVar.getMeasuredWidth(), cqbVar.getMeasuredHeight());
        }
        if (this.e != null) {
            this.f.layout(0, 0, i5, i6);
            dc6 dc6Var = this.e;
            dc6Var.layout(0, 0, dc6Var.getMeasuredWidth(), this.e.getMeasuredHeight());
        }
        g();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.r && this.d != null) {
            this.G = true;
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            cqb cqbVar = this.c;
            if (cqbVar != null) {
                cqbVar.setScreenRotation(defaultDisplay.getRotation());
            }
            this.G = false;
            super.onMeasure(i, i2);
            cqb cqbVar2 = this.c;
            if (cqbVar2 == null) {
                cqbVar2 = null;
            }
            this.d.getLayoutParams().width = cqbVar2.getMeasuredWidth();
            this.d.getLayoutParams().height = cqbVar2.getMeasuredHeight();
            super.onMeasure(i, i2);
            cqb cqbVar3 = this.c;
            if (cqbVar3 != null) {
                cqbVar3.f();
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
            op7 f = op7.f(this.a);
            int i2 = op7.F2;
            f.n(this, i2);
            this.a = i;
            op7.f(i).b(this, i2);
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
