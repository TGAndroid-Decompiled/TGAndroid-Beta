package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
public final class yq4 {
    public final hc2 a;
    public final a61 d;
    public int f;
    public rq9 g;
    public ge6 h;
    public final Path b = new Path();
    public final Rect c = new Rect();
    public final RectF e = new RectF();

    public yq4(hc2 hc2Var) {
        this.a = hc2Var;
        this.d = new a61(hc2Var, 0.8f, 1.4f);
    }

    public final void a(Canvas canvas, boolean z) {
        canvas.save();
        canvas.clipPath(this.b);
        rq9 rq9Var = this.g;
        Rect rect = this.c;
        if (rq9Var != null) {
            rq9Var.setBounds(rect);
            this.g.draw(canvas);
        }
        ge6 ge6Var = this.h;
        if (z) {
            if (ge6Var == null) {
                ge6 ge6Var2 = new ge6();
                this.h = ge6Var2;
                ge6Var2.D = true;
            } else if (ge6Var.c() || this.h.d()) {
                ge6 ge6Var3 = this.h;
                ge6Var3.b = -1L;
                ge6Var3.c = -1L;
            }
        } else if (ge6Var != null && !ge6Var.d() && !this.h.c()) {
            this.h.a();
        }
        canvas.restore();
        ge6 ge6Var4 = this.h;
        if (ge6Var4 != null && !ge6Var4.c()) {
            this.h.l(this.b);
            this.h.g(ave.q1(0.7f, this.f), ave.q1(1.3f, this.f), ave.q1(1.5f, this.f), ave.q1(2.0f, this.f));
            this.h.setBounds(rect);
            canvas.save();
            this.h.draw(canvas);
            canvas.restore();
            this.a.invalidate();
        }
    }

    public final void b(StaticLayout[] staticLayoutArr, boolean z) {
        float B;
        float f;
        float M;
        int M2 = pm.M(4.0f) + (((int) ave.R2.getTextSize()) << 1);
        float max = Math.max(0, Math.min(6, oia.U0) - 1);
        float min = Math.min(9, oia.U0);
        float min2 = Math.min(3, oia.U0);
        float f2 = -pm.M(c50.B(min, 9.0f, 2.66f, 4.0f));
        float f3 = -pm.M(3.0f);
        float M3 = pm.M(5.0f) + M2;
        float lineWidth = staticLayoutArr[0].getLineWidth(0) + pm.M(B);
        float lineWidth2 = staticLayoutArr[1].getLineWidth(0) + pm.M(B);
        this.b.rewind();
        if (!z) {
            max = oia.U0 / 2.0f;
        }
        float M4 = pm.M(max) << 1;
        RectF rectF = this.e;
        rectF.set(f2, f3, f2 + M4, M4 + f3);
        this.b.arcTo(rectF, 180.0f, 90.0f);
        float f4 = lineWidth - lineWidth2;
        float f5 = min2 + min;
        if (Math.abs(f4) < pm.M(f5)) {
            f = Math.max(lineWidth, lineWidth2);
        } else {
            f = lineWidth;
        }
        if (Math.abs(f4) > pm.M(f5)) {
            float M5 = pm.M(min2) << 1;
            if (lineWidth < lineWidth2) {
                float A = of4.A(M3, f3, 0.45f, f3);
                M = pm.M(min) << 1;
                rectF.set(f - M, f3, f, f3 + M);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                rectF.set(lineWidth, A - M5, M5 + lineWidth, A);
                this.b.arcTo(rectF, 180.0f, -90.0f);
                float f6 = lineWidth2 - (M3 - A);
                rectF.set(f6, A, lineWidth2, M3);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                rectF.set(f6, A, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            } else {
                float A2 = of4.A(M3, f3, 0.55f, f3);
                float f7 = A2 - f3;
                rectF.set(f - f7, f3, f, A2);
                this.b.arcTo(rectF, 270.0f, 90.0f);
                M = pm.M(min) << 1;
                rectF.set(lineWidth - f7, f3, lineWidth, A2);
                this.b.arcTo(rectF, 0.0f, 90.0f);
                rectF.set(lineWidth2, A2, lineWidth2 + M5, M5 + A2);
                this.b.arcTo(rectF, 270.0f, -90.0f);
                rectF.set(lineWidth2 - M, M3 - M, lineWidth2, M3);
                this.b.arcTo(rectF, 0.0f, 90.0f);
            }
        } else {
            M = pm.M(min) << 1;
            float f8 = f - M;
            rectF.set(f8, f3, f, f3 + M);
            this.b.arcTo(rectF, 270.0f, 90.0f);
            rectF.set(f8, M3 - M, f, M3);
            this.b.arcTo(rectF, 0.0f, 90.0f);
        }
        rectF.set(f2, M3 - M, M + f2, M3);
        this.b.arcTo(rectF, 90.0f, 90.0f);
        this.b.close();
        this.c.set((int) f2, (int) f3, (int) Math.max(lineWidth, lineWidth2), (int) M3);
    }

    public final void c(int i) {
        if (this.f != i) {
            rq9 rq9Var = this.g;
            if (rq9Var == null) {
                this.g = ave.d0(i, 2, -1);
            } else {
                ave.G1(rq9Var, i, true);
            }
            this.g.setCallback(this.a);
            this.f = i;
        }
    }

    public final void d(boolean z) {
        rq9 rq9Var;
        Rect rect = this.c;
        float centerX = rect.centerX();
        float centerY = rect.centerY();
        this.d.c(z);
        if (z && (rq9Var = this.g) != null) {
            rq9Var.setHotspot(centerX, centerY);
        }
        rq9 rq9Var2 = this.g;
        if (rq9Var2 != null) {
            rq9Var2.setState(z ? new int[]{16842910, 16842919} : new int[0]);
        }
        this.a.invalidate();
    }
}
