package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import java.util.Arrays;
public final class y25 extends jwe {
    public final RenderNode a = cm1.q();
    public final RuntimeShader b = fc.d();
    public int c = -1;
    public int d = -1;
    public int e;
    public RenderEffect[] f;
    public float[] g;
    public float[] h;
    public final z25 i;

    public y25(z25 z25Var) {
        this.i = z25Var;
    }

    @Override
    public final void a(Rect rect, RectF rectF) {
        int i;
        float f;
        float f2;
        int i2;
        int height;
        u25 u25Var;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        int i6;
        int a;
        int a2;
        int f5;
        int f6;
        z25 z25Var = this.i;
        u25 u25Var2 = z25Var.h;
        if (u25Var2 != null && u25Var2.g() && u25Var2.e() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        if (i != 0) {
            int e = u25Var2.e();
            float f7 = i * e;
            f = z25.k(rectF.left, u25Var2.f(), e) - f7;
            f2 = z25.k(rectF.top, u25Var2.a(), e) - f7;
            i2 = e;
        } else {
            f = rectF.left;
            f2 = rectF.top;
            i2 = 1;
        }
        int i7 = i;
        float f8 = f2;
        float f9 = f - rectF.left;
        float f10 = f8 - rectF.top;
        float f11 = i2;
        int ceil = ((int) Math.ceil((rectF.right - f) / f11)) + i7;
        int ceil2 = ((int) Math.ceil((rectF.bottom - f8) / f11)) + i7;
        if (!z25Var.w && this.c == rect.width() && this.d == rect.height() && this.e == i2) {
            u25Var = u25Var2;
            f4 = f8;
            i3 = ceil;
            f3 = f11;
            i4 = ceil2;
        } else {
            int i8 = z25Var.y;
            if (i8 != 1 && i8 != 4) {
                height = rect.width();
            } else {
                height = rect.height();
            }
            float f12 = height;
            RuntimeShader runtimeShader = this.b;
            a35 a35Var = z25Var.E;
            a35Var.getClass();
            u25Var = u25Var2;
            i3 = ceil;
            f3 = f11;
            f4 = f8;
            i4 = ceil2;
            runtimeShader.setInputShader("alphaMask", z25Var.l(a35Var, f12, 0.0f, -1, i2));
            RuntimeShader runtimeShader2 = this.b;
            a35 a35Var2 = z25Var.F;
            a35Var2.getClass();
            runtimeShader2.setInputShader("overlay", z25Var.l(a35Var2, f12, 0.0f, z25Var.I, i2));
            this.b.setFloatUniform("background_color_premultiplied", Color.red(z25Var.I) / 255.0f, Color.green(z25Var.I) / 255.0f, Color.blue(z25Var.I) / 255.0f, 1.0f);
            this.c = rect.width();
            this.d = rect.height();
            this.e = i2;
            int i9 = i2 * i2;
            RenderEffect[] renderEffectArr = this.f;
            if (renderEffectArr != null && renderEffectArr.length == i9) {
                Arrays.fill(renderEffectArr, (Object) null);
            } else {
                this.f = new RenderEffect[i9];
                this.g = new float[i9];
                this.h = new float[i9];
            }
        }
        if (i7 != 0 && (f6 = (f5 = u25Var.f()) % i2) != 0) {
            if ((((f5 ^ i2) >> 31) | 1) > 0) {
                i5 = f6;
            } else {
                i5 = f6 + i2;
            }
        } else {
            i5 = 0;
        }
        if (i7 != 0 && (a2 = (a = u25Var.a()) % i2) != 0) {
            if ((((a ^ i2) >> 31) | 1) > 0) {
                i6 = a2;
            } else {
                i6 = a2 + i2;
            }
        } else {
            i6 = 0;
        }
        int i10 = (i6 * i2) + i5;
        float f13 = f9 / f3;
        float f14 = f10 / f3;
        RenderEffect renderEffect = this.f[i10];
        if (renderEffect == null || this.g[i10] != f13 || this.h[i10] != f14) {
            this.b.setFloatUniform("shader_offset", f13, f14);
            renderEffect = RenderEffect.createRuntimeShaderEffect(this.b, "content");
            this.f[i10] = renderEffect;
            this.g[i10] = f13;
            this.h[i10] = f14;
        }
        this.a.setPosition(0, 0, i3, i4);
        this.a.setPivotX(0.0f);
        this.a.setPivotY(0.0f);
        this.a.setScaleX(f3);
        this.a.setScaleY(f3);
        this.a.setTranslationX(f9);
        this.a.setTranslationY(f10);
        RecordingCanvas beginRecording = this.a.beginRecording();
        if (i7 != 0) {
            z25Var.h.d(f, f4, i2, beginRecording, rectF);
        } else {
            beginRecording.save();
            beginRecording.translate(-rectF.left, -rectF.top);
            z25Var.f.B(rectF.left, rectF.top, rectF.right, rectF.bottom, beginRecording);
            beginRecording.restore();
        }
        this.a.endRecording();
        this.a.setRenderEffect(renderEffect);
        z25Var.w = false;
    }

    @Override
    public final void b() {
        this.a.discardDisplayList();
        this.c = -1;
    }

    @Override
    public final void c(Canvas canvas) {
        canvas.drawRenderNode(this.a);
    }

    @Override
    public final boolean d() {
        return this.a.hasDisplayList();
    }

    @Override
    public final void e(float f) {
        this.a.setAlpha(f);
    }
}
