package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
public class xb8 extends View {
    public final Paint H;
    public boolean I;
    public boolean J;
    public int a;
    public final wie b;
    public float c;
    public boolean d;
    public int e;
    public int f;
    public final rm h;
    public final rm n;
    public int r;
    public int s;
    public int w;
    public int x;
    public RadialGradient y;

    public xb8(Context context, wie wieVar) {
        super(context);
        this.c = 0.0f;
        h63 h63Var = h63.h;
        this.h = new rm(this, 350L, h63Var);
        this.n = new rm(this, 350L, h63Var);
        this.H = new Paint(1);
        this.b = wieVar;
        this.a = aje.u0(aje.m8, wieVar);
        b(-1, -1, false);
    }

    public final void b(int i, int i2, boolean z) {
        l01 l01Var;
        xi7 xi7Var = null;
        if (i2 >= 0 && i >= 0 && (l01Var = gj7.w1(i).L3) != null) {
            xi7Var = l01Var.g(i2);
        }
        c(xi7Var, z);
    }

    public final void c(xi7 xi7Var, boolean z) {
        boolean o;
        this.d = false;
        wie wieVar = this.b;
        if (xi7Var == null) {
            this.d = true;
            int u0 = aje.u0(aje.m8, wieVar);
            this.f = u0;
            this.e = u0;
        } else {
            if (wieVar != null) {
                o = wieVar.a();
            } else {
                o = aje.I.o();
            }
            this.e = xi7Var.c(o);
            this.f = xi7Var.d(o);
        }
        if (!z) {
            this.h.a(this.e, true);
            this.n.a(this.f, true);
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i;
        int u0;
        boolean z = this.d;
        rm rmVar = this.n;
        rm rmVar2 = this.h;
        if (z && (this.e != (u0 = aje.u0(aje.m8, this.b)) || this.f != u0)) {
            this.f = u0;
            this.e = u0;
            rmVar2.a(u0, true);
            rmVar.a(u0, true);
        }
        int a = rmVar2.a(this.e, false);
        int a2 = rmVar.a(this.f, false);
        RadialGradient radialGradient = this.y;
        Paint paint = this.H;
        if (radialGradient == null || this.r != a || this.s != a2 || this.w != getWidth() || this.x != getHeight()) {
            this.w = getWidth();
            this.x = getHeight();
            float f = this.w;
            float f2 = f / 2.0f;
            float f3 = this.x;
            float f4 = f3 * 0.4f;
            Typeface typeface = nm.a;
            float f5 = f - 0.0f;
            float f6 = f3 - 0.0f;
            this.s = a2;
            this.r = a;
            RadialGradient radialGradient2 = new RadialGradient(f2, f4, ((float) Math.sqrt((f6 * f6) + (f5 * f5))) * 0.75f, new int[]{a2, a}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            this.y = radialGradient2;
            paint.setShader(radialGradient2);
            a();
        }
        if (this.c < 1.0f && !this.I) {
            canvas2 = canvas;
            canvas2.drawColor(this.a);
        } else {
            canvas2 = canvas;
        }
        if (this.I) {
            i = 255;
        } else {
            i = (int) (this.c * 255.0f);
        }
        paint.setAlpha(i);
        canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
    }

    public int getActionBarButtonColor() {
        int i;
        int i2 = aje.p8;
        wie wieVar = this.b;
        int u0 = aje.u0(i2, wieVar);
        if (this.d) {
            i = aje.u0(i2, wieVar);
        } else {
            i = -1;
        }
        return ro2.f(this.c, u0, i);
    }

    public int getColor() {
        return ro2.f(this.c, aje.u0(aje.m8, this.b), ro2.f(0.75f, this.h.c, this.n.c));
    }

    public int getTabsViewBackgroundColor() {
        int a;
        int a2;
        int i = aje.m8;
        wie wieVar = this.b;
        if (nm.B(aje.u0(i, wieVar)) > 0.721f) {
            a = aje.u0(aje.p8, wieVar);
        } else {
            a = aje.a(0.08f, -0.08f, aje.u0(i, wieVar));
        }
        rm rmVar = this.h;
        int i2 = rmVar.c;
        rm rmVar2 = this.n;
        if (nm.B(ro2.f(0.75f, i2, rmVar2.c)) > 0.721f) {
            a2 = aje.u0(aje.p6, wieVar);
        } else {
            a2 = aje.a(0.08f, -0.08f, ro2.f(0.75f, rmVar.c, rmVar2.c));
        }
        return ro2.f(this.c, a, a2);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (!this.J) {
            i2 = View.MeasureSpec.makeMeasureSpec(nm.M(230.0f) + nm.m, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    public void setProgressToGradient(float f) {
        if (Math.abs(this.c - f) > 0.001f) {
            this.c = f;
            a();
            invalidate();
        }
    }

    public void a() {
    }
}
