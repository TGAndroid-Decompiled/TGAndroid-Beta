package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
public final class wy8 extends hy8 {
    public final hp d;
    public final vj9 e;
    public final bp0 f;
    public float h;

    public wy8(View view, krd krdVar) {
        super(krdVar);
        vj9 vj9Var = new vj9(view);
        this.e = vj9Var;
        vj9Var.d(null, true, false);
        vj9Var.t = 650.0f;
        vj9Var.e(false, 0.69f);
        vj9Var.p.setStrokeWidth(an.M(1.5f));
        this.f = new bp0(260L, view, d93.h);
        hp hpVar = new hp(true, false, false);
        this.d = hpVar;
        hpVar.x(an.o());
        hpVar.w(an.M(13.0f));
        hpVar.b = 17;
        int u0 = ord.u0(ord.c6, krdVar);
        if (this.b != u0) {
            ord.G1(this.a, u0, false);
            this.b = u0;
        }
    }

    @Override
    public final void a(int i) {
        this.a.setAlpha(i);
        this.d.C = i;
    }

    public final float b() {
        return this.f.e;
    }

    public final void c(int i) {
        this.d.u(i);
        this.e.o = i;
    }

    public final void d(float f) {
        if (this.h != f) {
            this.h = f;
            Rect bounds = getBounds();
            int i = (int) this.h;
            this.d.setBounds(bounds.left, bounds.top + i, bounds.right, bounds.bottom + i);
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        float f = this.f.e;
        if (f < 1.0f) {
            sx3.b(canvas, this.d, 1.0f - f);
        }
        if (f > 0.0f) {
            float exactCenterX = getBounds().exactCenterX();
            float exactCenterY = getBounds().exactCenterY();
            canvas.save();
            canvas.scale(f, f, exactCenterX, exactCenterY);
            this.e.a(canvas);
            canvas.restore();
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Rect bounds = getBounds();
        int i = (int) this.h;
        this.d.setBounds(bounds.left, bounds.top + i, bounds.right, bounds.bottom + i);
        int M = an.M(11.0f);
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        this.e.f(centerX - M, centerY - M, centerX + M, centerY + M);
    }
}
