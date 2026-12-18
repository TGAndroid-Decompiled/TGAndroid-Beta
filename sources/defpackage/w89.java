package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RecordingCanvas;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class w89 extends View {
    public int H;
    public int I;
    public boolean J;
    public boolean K;
    public boolean L;
    public RenderNode M;
    public final mw5[] N;
    public final hn O;
    public final kw P;
    public boolean a;
    public final Object b;
    public final ra9[] c;
    public final ra9[] d;
    public volatile boolean e;
    public final Paint[] f;
    public f99 h;
    public int n;
    public int r;
    public final v89 s;
    public final v89 w;
    public int x;
    public int y;

    public w89(Context context) {
        super(context);
        boolean z;
        if (Build.VERSION.SDK_INT >= 31) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        this.b = new Object();
        this.c = new ra9[3];
        this.d = new ra9[3];
        this.e = false;
        Paint[] paintArr = {new Paint(), new Paint()};
        this.f = paintArr;
        this.s = new v89(this, (byte) 0);
        this.w = new v89(this, (byte) 1);
        this.x = -1;
        this.J = false;
        this.K = false;
        this.L = false;
        this.N = new mw5[3];
        hn hnVar = new hn(this, 0L, 350L, i83.f);
        this.O = hnVar;
        this.P = new kw(this, (byte) 3);
        hnVar.e(true, 1.0f);
        if (this.a) {
            setLayerType(2, null);
            return;
        }
        setLayerType(1, paintArr[0]);
        setLayerType(1, paintArr[1]);
    }

    public static void e(ImageReceiver imageReceiver, Canvas canvas, float f, float f2) {
        if (imageReceiver == null) {
            return;
        }
        int i = imageReceiver.a1[0];
        imageReceiver.p0(0);
        canvas.save();
        canvas.translate(0.0f, f - f2);
        imageReceiver.g(canvas);
        canvas.restore();
        canvas.save();
        canvas.scale(1.0f, -1.0f);
        canvas.translate(0.0f, (-f2) - f);
        canvas.scale(1.0f, 2.0f, 0.0f, f2);
        imageReceiver.g(canvas);
        canvas.restore();
        imageReceiver.p0(i);
    }

    private float getBlurRadius() {
        int o = hwa.o();
        if (o != 1) {
            if (o != 2) {
                return 8.0f;
            }
            return 20.0f;
        }
        return 12.0f;
    }

    private float getRenderNodeScale() {
        return cm.M(1.0f);
    }

    public final void a(int i, Bitmap bitmap) {
        if (i < 2 && bitmap != null && !bitmap.isRecycled()) {
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.r / 6.0f, new int[]{0, -1}, new float[]{0.0f, cm.O(56.0f) / this.r}, Shader.TileMode.CLAMP);
            Shader.TileMode tileMode = Shader.TileMode.MIRROR;
            this.f[i].setShader(new ComposeShader(new BitmapShader(bitmap, tileMode, tileMode), linearGradient, PorterDuff.Mode.DST_IN));
        }
    }

    public final boolean b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w89.b():boolean");
    }

    public final void c() {
        RenderNode renderNode;
        f99 f99Var = this.h;
        if (f99Var != null) {
            kw kwVar = this.P;
            ArrayList arrayList = f99Var.o0;
            if (arrayList != null) {
                arrayList.remove(kwVar);
            }
            this.h = null;
        }
        this.e = false;
        sa9.a.cancelRunnable(this.s);
        if (Build.VERSION.SDK_INT >= 29 && (renderNode = this.M) != null) {
            renderNode.discardDisplayList();
            this.M = null;
        }
        synchronized (this.b) {
            for (int i = 0; i < 3; i++) {
                ra9 ra9Var = this.c[i];
                if (ra9Var != null) {
                    ra9Var.a();
                    this.c[i] = null;
                }
                ra9 ra9Var2 = this.d[i];
                if (ra9Var2 != null) {
                    ra9Var2.a();
                    this.d[i] = null;
                }
                mw5 mw5Var = this.N[i];
                if (mw5Var != null) {
                    mw5Var.a(null);
                    this.N[i] = null;
                }
            }
            this.f[0].setShader(null);
            this.f[1].setShader(null);
        }
    }

    public final void d(Canvas canvas, c79 c79Var, float f, float f2, boolean z, float f3, float f4) {
        float f5;
        float f6;
        ImageReceiver imageReceiver;
        Canvas canvas2 = canvas;
        f99 f99Var = this.h;
        if (f99Var != null && f99Var.isAttachedToWindow() && this.h.getVisibility() != 8) {
            if (this.a && Build.VERSION.SDK_INT >= 31) {
                if (canvas2.isHardwareAccelerated()) {
                    if (c79Var == null && getVisibility() == 0 && getAlpha() > 0.0f) {
                        h();
                        mw5[] mw5VarArr = this.N;
                        mw5 mw5Var = mw5VarArr[0];
                        if (mw5Var != null) {
                            mw5Var.a(null);
                        }
                        mw5 mw5Var2 = mw5VarArr[1];
                        if (mw5Var2 != null) {
                            mw5Var2.a(null);
                        }
                        float renderNodeScale = getRenderNodeScale();
                        this.M.setPosition(0, 0, (int) Math.ceil(f / renderNodeScale), (int) Math.ceil((this.r + this.n) / renderNodeScale));
                        RecordingCanvas beginRecording = this.M.beginRecording();
                        float f7 = 1.0f / renderNodeScale;
                        beginRecording.scale(f7, f7);
                        beginRecording.save();
                        beginRecording.translate(-this.y, 0.0f);
                        g(beginRecording, 0);
                        beginRecording.restore();
                        if (this.y != 0) {
                            beginRecording.save();
                            beginRecording.translate((-this.y) + f, 0.0f);
                            g(beginRecording, 1);
                            beginRecording.restore();
                        }
                        this.M.endRecording();
                        this.M.setAlpha(this.O.e(false, 1.0f));
                        canvas2.save();
                        canvas2.scale(renderNodeScale, renderNodeScale);
                        canvas2.drawRenderNode(this.M);
                        canvas2.restore();
                        return;
                    } else if (c79Var != null) {
                        float measuredWidth = f / this.h.getMeasuredWidth();
                        float f8 = this.r * (1.0f - f3) * measuredWidth;
                        float renderNodeScale2 = getRenderNodeScale() * measuredWidth;
                        h();
                        this.M.setPosition(0, 0, (int) Math.ceil(f / renderNodeScale2), (int) Math.ceil((f6 + this.n) / renderNodeScale2));
                        RecordingCanvas beginRecording2 = this.M.beginRecording();
                        float f9 = 1.0f / renderNodeScale2;
                        beginRecording2.scale(f9, f9);
                        rm rmVar = c79Var.e;
                        if (rmVar != null) {
                            imageReceiver = rmVar.k;
                        } else {
                            imageReceiver = c79Var.a;
                        }
                        e(imageReceiver, beginRecording2, f8, f2);
                        if (c79Var.e0 && c79Var.c0 > 0.0f) {
                            e(c79Var.b0, beginRecording2, f8, f2);
                        }
                        this.M.endRecording();
                        this.M.setAlpha(f4);
                        canvas2.translate(0.0f, -f8);
                        canvas2.scale(renderNodeScale2, renderNodeScale2);
                        canvas2.drawRenderNode(this.M);
                        return;
                    } else {
                        return;
                    }
                } else if (c79Var == null && !cm.n0) {
                    this.a = false;
                    setLayerType(1, this.f[0]);
                    setLayerType(1, this.f[1]);
                } else {
                    return;
                }
            }
            if (this.L || this.K || this.J || (this.f[0].getShader() == null && this.f[1].getShader() == null && !this.e)) {
                boolean b = b();
                if (!this.e && b) {
                    this.e = true;
                    ju3 ju3Var = sa9.a;
                    ju3Var.cancelRunnable(this.s);
                    ju3Var.postRunnable(this.s);
                }
            }
            if (this.f[0].getShader() != null || this.f[1].getShader() != null) {
                synchronized (this.b) {
                    float f10 = f / this.H;
                    if (z) {
                        canvas2.translate(0.0f, (-f10) * this.I);
                    }
                    canvas2.scale(f10, f10);
                    float f11 = this.n / f10;
                    if (this.f[0].getShader() != null) {
                        canvas2.save();
                        canvas2.translate((-this.y) / f10, 0.0f);
                        canvas2.save();
                        canvas2.scale(1.0f, 2.0f, 0.0f, this.I);
                        float f12 = this.I;
                        f5 = 2.0f;
                        canvas2.drawRect(0.0f, f12, this.H, f12 + f11, this.f[0]);
                        canvas.restore();
                        this.f[0].setAlpha((int) (f4 * 255.0f));
                        float f13 = this.I;
                        canvas2 = canvas;
                        canvas2.drawRect(0.0f, f13 * f3, this.H, f13, this.f[0]);
                        this.f[0].setAlpha(255);
                        canvas2.restore();
                    } else {
                        f5 = 2.0f;
                    }
                    if (this.y != 0 && this.f[1].getShader() != null) {
                        canvas2.save();
                        canvas2.translate(((-this.y) + f) / f10, 0.0f);
                        canvas2.save();
                        canvas2.scale(1.0f, f5, 0.0f, this.I);
                        float f14 = this.I;
                        canvas2.drawRect(0.0f, f14, this.H, f14 + f11, this.f[1]);
                        canvas.restore();
                        this.f[1].setAlpha((int) (f4 * 255.0f));
                        float f15 = this.I;
                        canvas.drawRect(0.0f, f15 * f3, this.H, f15, this.f[1]);
                        this.f[1].setAlpha(255);
                        canvas.restore();
                    }
                }
            }
        }
    }

    public final void f(int i, View view) {
        ra9 ra9Var = this.c[i];
        if (view != null && !ra9Var.e) {
            Canvas canvas = ra9Var.a;
            canvas.save();
            canvas.scale(0.16666667f, 0.16666667f);
            canvas.translate(0.0f, this.r - view.getMeasuredHeight());
            view.draw(canvas);
            canvas.restore();
            ra9Var.f = true;
        }
        if (i != 0 && (this.y == 0 || i != 1)) {
            return;
        }
        boolean z = view instanceof mw5;
        mw5[] mw5VarArr = this.N;
        if (z) {
            mw5VarArr[i] = (mw5) view;
        } else {
            mw5VarArr[i] = null;
        }
    }

    public final void g(Canvas canvas, int i) {
        View E = this.h.E(this.x + i);
        if (E != null) {
            int measuredHeight = E.getMeasuredHeight();
            canvas.save();
            canvas.translate(0.0f, this.r - measuredHeight);
            E.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.scale(1.0f, -1.0f);
            canvas.translate(0.0f, (-measuredHeight) - this.r);
            canvas.scale(1.0f, 2.0f, 0.0f, measuredHeight);
            E.draw(canvas);
            canvas.restore();
        }
        boolean z = E instanceof mw5;
        mw5[] mw5VarArr = this.N;
        if (z) {
            mw5 mw5Var = (mw5) E;
            mw5VarArr[i] = mw5Var;
            mw5Var.a(this.w);
            return;
        }
        mw5VarArr[i] = null;
    }

    public final void h() {
        BlendMode blendMode;
        if (this.M == null) {
            float renderNodeScale = getRenderNodeScale();
            this.M = new RenderNode("profileBlurNode");
            float[] fArr = {0.0f, cm.O(56.0f) / this.r};
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.r / renderNodeScale, new int[]{0, -1}, fArr, tileMode);
            float blurRadius = getBlurRadius();
            RenderNode renderNode = this.M;
            RenderEffect createBlurEffect = RenderEffect.createBlurEffect(blurRadius, blurRadius, tileMode);
            RenderEffect createShaderEffect = RenderEffect.createShaderEffect(linearGradient);
            blendMode = BlendMode.DST_IN;
            renderNode.setRenderEffect(RenderEffect.createBlendModeEffect(createBlurEffect, createShaderEffect, blendMode));
        }
    }

    public final void i(int i, int i2, int i3) {
        synchronized (this.b) {
            ra9[] ra9VarArr = this.c;
            ra9 ra9Var = ra9VarArr[i];
            ra9VarArr[i] = ra9VarArr[i2];
            ra9VarArr[i2] = ra9Var;
            ra9[] ra9VarArr2 = this.d;
            ra9 ra9Var2 = ra9VarArr2[i];
            ra9VarArr2[i] = ra9VarArr2[i2];
            ra9VarArr2[i2] = ra9Var2;
            if (i == 2) {
                if (ra9Var2.f) {
                    a(i2, ra9Var2.b);
                }
            } else {
                Paint[] paintArr = this.f;
                Paint paint = paintArr[i];
                paintArr[i] = paintArr[i2];
                paintArr[i2] = paint;
            }
            if (i3 != -1) {
                this.f[i3].setShader(null);
                ra9 ra9Var3 = this.c[i3];
                if (ra9Var3 != null && !ra9Var3.e && !ra9Var3.d) {
                    ra9Var3.f = false;
                    ra9Var3.b.eraseColor(0);
                }
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        d(canvas, null, this.h.getMeasuredWidth(), this.h.getMeasuredHeight(), false, 0.0f, 1.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), this.r + this.n);
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        if (f != 0.0f && this.a) {
            invalidate();
        }
    }

    public void setSize(int i) {
        if (this.n != i) {
            invalidate();
        }
        this.n = i;
        this.r = (int) (cm.M(64.0f) * 1.5f);
    }

    public void setView(f99 f99Var) {
        c();
        this.h = f99Var;
        this.x = f99Var.getCurrentItem();
        this.y = 0;
        f99Var.b(this.P);
    }
}
