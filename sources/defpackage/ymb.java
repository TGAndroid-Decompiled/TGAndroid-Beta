package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
public final class ymb {
    public float A;
    public final vmb B;
    public jn C;
    public jn D;
    private final Path E;
    public float F;
    public float G;
    public float H;
    public int I;
    public StaticLayout J;
    public final Paint K;
    public LinearGradient L;
    public float M;
    public float N;
    public final vmb O;
    public final vmb P;
    public boolean Q;
    public final wmb R;
    public final View a;
    public final TextPaint b;
    public final ao c;
    public final ed6 d;
    public final uh6 e;
    private final Path f;
    public final Paint g;
    public final TextPaint h;
    public final Paint i;
    public final sn j;
    public float k;
    public int l;
    public float m;
    public float n;
    public boolean o;
    public boolean p;
    public CharSequence q;
    public StaticLayout r;
    public final ArrayList s;
    public CharSequence t;
    public StaticLayout u;
    public int v;
    public final vmb w;
    public final vmb x;
    public long y;
    public boolean z;

    public ymb(View view, TextPaint textPaint) {
        ao aoVar = new ao();
        this.c = aoVar;
        ed6 ed6Var = new ed6(true);
        this.d = ed6Var;
        uh6 uh6Var = new uh6();
        this.e = uh6Var;
        Path path = new Path();
        this.f = path;
        Paint paint = new Paint();
        this.g = paint;
        this.h = new TextPaint(1);
        Paint paint2 = new Paint(1);
        this.i = paint2;
        this.k = 0.4f;
        this.m = 0.0f;
        this.n = 1.0f;
        this.p = false;
        this.q = "";
        this.s = new ArrayList();
        this.v = -1;
        this.w = new vmb();
        this.x = new vmb(80L);
        this.B = new vmb();
        this.E = new Path();
        this.F = Float.NaN;
        this.G = Float.NaN;
        this.H = Float.NaN;
        this.I = -2;
        this.K = new Paint(1);
        this.M = Float.NaN;
        this.N = Float.NaN;
        this.O = new vmb();
        this.P = new vmb();
        this.R = new Object();
        this.a = view;
        this.b = textPaint;
        i63 i63Var = i63.h;
        this.j = new sn(view, 0L, 320L, i63Var);
        aoVar.b = textPaint;
        aoVar.l = 0.3f;
        aoVar.i = (short) 420;
        aoVar.n = i63Var;
        aoVar.m = 0.15f;
        aoVar.j = (byte) 7;
        aoVar.k = (short) 160;
        wo woVar = new wo(view, (byte) 12);
        aoVar.setCallback(woVar);
        ed6Var.c = true;
        uh6Var.l(path);
        uh6Var.u = 0.65f;
        uh6Var.h(0.0f);
        paint.setStyle(Paint.Style.FILL);
        paint.setPathEffect(new CornerPathEffect(nm.M(4.0f)));
        uh6Var.setCallback(woVar);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public static float a(StaticLayout staticLayout, int i) {
        int i2;
        int lineBottom = staticLayout.getLineBottom(i);
        if (i == staticLayout.getLineCount() - 1) {
            i2 = staticLayout.getBottomPadding();
        } else {
            i2 = 0;
        }
        return lineBottom - i2;
    }

    public static StaticLayout h(CharSequence charSequence, TextPaint textPaint, int i, float f, float f2, boolean z, int i2) {
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, Math.max(1, i)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(true).setLineSpacing(f, f2).setBreakStrategy(i2).setHyphenationFrequency(0);
        if (Build.VERSION.SDK_INT >= 28) {
            hyphenationFrequency.setUseLineSpacingFromFallbacks(z);
        }
        return hyphenationFrequency.build();
    }

    public final void b(float r34, float r35, float r36, int r37, android.graphics.Canvas r38) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ymb.b(float, float, float, int, android.graphics.Canvas):void");
    }

    public final void c(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        int height;
        int color;
        int i;
        StaticLayout staticLayout;
        if (f7 <= f6) {
            return;
        }
        int save = canvas.save();
        canvas.clipRect(f4, f6, f5, f7);
        if (f8 > 0.0f) {
            int i2 = (int) (255.0f * f8);
            uh6 uh6Var = this.e;
            if (uh6Var.w.getAlpha() != i2) {
                uh6Var.setAlpha(i2);
            }
            uh6Var.draw(canvas);
        }
        if (f9 > 0.0f) {
            int i3 = this.v;
            StaticLayout staticLayout2 = this.u;
            if (i3 >= 0) {
                height = staticLayout2.getLineTop(i3);
            } else {
                height = staticLayout2.getHeight();
            }
            float f10 = height;
            float min = Math.min(1.0f, Math.max(0.0f, f9));
            TextPaint textPaint = this.h;
            TextPaint textPaint2 = this.b;
            textPaint.set(textPaint2);
            textPaint.setColor((textPaint2.getColor() & 16777215) | (Math.round(Color.alpha(color) * min) << 24));
            textPaint.linkColor = (16777215 & textPaint2.linkColor) | (Math.round(Color.alpha(i) * min) << 24);
            try {
                canvas.save();
                canvas.translate(f, f2);
                canvas.clipRect(-nm.M(4.0f), -nm.M(4.0f), this.l + nm.M(4.0f), f10);
                this.u.draw(canvas);
                nn.drawAnimatedEmojis(canvas, this.u, this.D, 0.0f, null, 0.0f, f10, 0.0f, f9);
                canvas.restore();
                if (this.v >= 0) {
                    canvas.save();
                    canvas.translate(f, f2 + f3);
                    canvas.clipRect(-nm.M(4.0f), f10, this.l + nm.M(4.0f), this.u.getHeight() + nm.M(4.0f));
                    this.u.draw(canvas);
                    nn.drawAnimatedEmojis(canvas, this.u, this.D, 0.0f, null, f10, staticLayout.getHeight(), 0.0f, f9);
                    canvas.restore();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
        canvas.restoreToCount(save);
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8;
        float height = this.u.getHeight() + f2 + f3 + nm.M(4.0f);
        float M = nm.M(48.0f);
        wmb e = e(f, f2, f3);
        float f9 = e.a;
        if (e.b) {
            canvas.saveLayerAlpha(f4, e.c, f5, e.d, 255);
            c(canvas, f, f2, f3, f4, f5, e.c, e.d, f6, f7);
            float M2 = nm.M(10.0f);
            boolean z = e.f;
            Paint paint = this.i;
            if (z) {
                float f10 = e.e - M2;
                paint.setShader(new LinearGradient(f10, 0.0f, f10 - M, 0.0f, -16777216, 0, Shader.TileMode.CLAMP));
                canvas.drawRect(Math.max(f4, (e.e - M2) - M), e.c, f5, e.d, paint);
                f8 = f5;
            } else {
                float f11 = e.e + M2;
                paint.setShader(new LinearGradient(f11, 0.0f, f11 + M, 0.0f, -16777216, 0, Shader.TileMode.CLAMP));
                f8 = f5;
                canvas.drawRect(f4, e.c, Math.min(f8, e.e + M2 + M), e.d, paint);
            }
            canvas.restore();
            f9 = e.d;
        } else {
            f8 = f5;
        }
        float f12 = f9;
        if (f12 < height) {
            c(canvas, f, f2, f3, f4, f8, f12, height, f6, f7);
        }
    }

    public final wmb e(float f, float f2, float f3) {
        boolean z;
        float f4;
        int i;
        int i2;
        float f5;
        float f6 = 4.0f;
        wmb wmbVar = this.R;
        wmbVar.a = f2 - nm.M(4.0f);
        int i3 = 0;
        wmbVar.b = false;
        if (this.r != null && this.u != null) {
            float a = this.x.a();
            if (a > 0.0f) {
                int floor = (int) Math.floor(a);
                float f7 = a - floor;
                int lineCount = this.r.getLineCount();
                if (floor >= lineCount) {
                    floor = lineCount - 1;
                    f7 = 1.0f;
                }
                float lineTop = f2 + this.r.getLineTop(floor);
                float lineBottom = f2 + this.r.getLineBottom(floor);
                if (this.r.getParagraphDirection(floor) == -1) {
                    z = true;
                } else {
                    z = false;
                }
                wmbVar.f = z;
                int lineCount2 = this.u.getLineCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= lineCount2) {
                        break;
                    }
                    int i5 = this.v;
                    if (i5 >= 0 && i4 >= i5) {
                        f4 = f3;
                    } else {
                        f4 = 0.0f;
                    }
                    float f8 = f2 + f4;
                    float lineTop2 = this.u.getLineTop(i4) + f8;
                    if (i4 == 0) {
                        i = nm.M(f6);
                    } else {
                        i = i3;
                    }
                    float f9 = lineTop2 - i;
                    float lineBottom2 = this.u.getLineBottom(i4) + f8;
                    float f10 = f6;
                    if (i4 == lineCount2 - 1) {
                        i2 = nm.M(f10);
                    } else {
                        i2 = i3;
                    }
                    float f11 = lineBottom2 + i2;
                    float lineBottom3 = ((this.u.getLineBottom(i4) + this.u.getLineTop(i4)) / 2.0f) + f8;
                    if (lineBottom3 < lineTop) {
                        wmbVar.a = f11;
                        i4++;
                        f6 = f10;
                        i3 = 0;
                    } else if (lineBottom3 < lineBottom && f7 > 0.0f) {
                        wmbVar.b = true;
                        wmbVar.c = f9;
                        wmbVar.d = f11;
                        boolean z2 = wmbVar.f;
                        float f12 = this.l;
                        if (z2) {
                            f5 = sh4.z(1.0f, f7, f12, f);
                        } else {
                            f5 = (f12 * f7) + f;
                        }
                        wmbVar.e = f5;
                    }
                }
            }
        }
        return wmbVar;
    }

    public final boolean f() {
        if ((this.z || this.u == null) && !this.c.g() && !this.w.b() && !this.x.b() && !this.B.b() && i() >= this.q.length()) {
            ArrayList arrayList = this.s;
            if (!arrayList.isEmpty() && ((xmb) h50.g(1, arrayList)).b == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g() {
        this.J = null;
        if (this.t != null && this.l > 0) {
            TextPaint textPaint = this.b;
            TextPaint textPaint2 = this.h;
            textPaint2.set(textPaint);
            StaticLayout h = h(this.t, textPaint2, this.l, this.m, this.n, this.o, this.p ? 1 : 0);
            this.u = h;
            this.D = nn.update(0, this.a, this.D, h);
            return;
        }
        this.u = null;
    }

    public final int i() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ymb.i():int");
    }

    public final void j(java.lang.CharSequence r18, int r19, java.lang.CharSequence r20, int r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ymb.j(java.lang.CharSequence, int, java.lang.CharSequence, int, boolean):void");
    }

    public final void k(int i) {
        int max = Math.max(1, i);
        if (this.l == max) {
            return;
        }
        this.l = max;
        boolean z = false;
        this.Q = false;
        this.A = 0.0f;
        this.v = -1;
        this.w.c(false, 0.0f);
        StaticLayout h = h(this.q, this.b, this.l, this.m, this.n, this.o, 0);
        this.r = h;
        this.C = nn.update(0, this.a, this.C, h);
        this.c.m(this.r, false);
        g();
        l(false);
        if (this.u != null && !this.z) {
            z = true;
        }
        this.j.g(z, true);
    }

    public final void l(boolean r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ymb.l(boolean):void");
    }
}
