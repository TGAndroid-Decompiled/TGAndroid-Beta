package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;
public final class xr4 extends FrameLayout implements y94, ssb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final qm0 a;
    public final qm0 b;
    public final r69 c;
    public final RadialProgressView d;
    public final vsb e;
    public ArrayList f;
    public final boolean h;
    public final d25 n;
    public final ul0 r;
    public final wb1 s;
    public rf0 w;
    public int x;
    public boolean y;

    public xr4(vsb vsbVar, Context context, boolean z) {
        super(context);
        q53 q53Var = q53.h;
        this.a = new qm0(0, this, q53Var, 380L, true);
        this.b = new qm0(1, this, q53Var, 380L, false);
        this.e = vsbVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, rxe.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(gl.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, rxe.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        c4f.a(this);
        if (!z) {
            setOutlineProvider(ymc.a);
            setTranslationZ(gl.O(0.5f));
        } else {
            wb1 wb1Var = new wb1(zsb.h5, null);
            this.s = wb1Var;
            d25 d25Var = new d25();
            this.n = d25Var;
            ul0 ul0Var = new ul0(d25Var, d25Var, d25Var);
            this.r = ul0Var;
            ul0Var.q(wb1Var);
            float O = gl.O(0.4f);
            float O2 = gl.O(0.4f);
            tl0 tl0Var = ul0Var.S;
            tl0Var.i = O;
            tl0Var.j = O2;
            ul0Var.Q = null;
            vo8.r(ul0Var, gl.M(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (ue6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return rxe.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (ue6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return rxe.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        int i;
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(gl.S1(0.4f, 1.0f, f));
        view.setScaleY(gl.S1(0.4f, 1.0f, f));
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    private void setAdditionalTranslationY(float f) {
        if (this.G != f) {
            this.I = true;
            super.setTranslationY(this.H + f);
            this.I = false;
            this.G = f;
        }
    }

    public final void a(View view) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(view);
        d(view, 1.0f - this.b.e);
    }

    @Override
    public final void draw(Canvas canvas) {
        ul0 ul0Var = this.r;
        if (ul0Var != null) {
            ul0Var.draw(canvas);
        }
        super.draw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public final void f(boolean z, boolean z2) {
        this.b.a(z, z2);
    }

    public boolean getButtonVisible() {
        return this.a.f;
    }

    public boolean getProgressVisible() {
        return this.b.f;
    }

    @Override
    public float getTranslationY() {
        if (this.I) {
            return super.getTranslationY();
        }
        return this.H;
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ul0 ul0Var = this.r;
        if (ul0Var != null) {
            ul0Var.setBounds(0, 0, i, i2);
        }
    }

    public void setImageResource(int i) {
        this.c.setImageResource(i);
    }

    @Override
    public void setTranslationY(float f) {
        if (this.H != f) {
            this.I = true;
            super.setTranslationY(this.G + f);
            this.I = false;
            this.H = f;
        }
    }

    @Override
    public final void updateColors() {
        RadialProgressView radialProgressView;
        boolean z;
        r69 r69Var = this.c;
        if (r69Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            vsb vsbVar = this.e;
            if (z2) {
                int i = zsb.v8;
                int v0 = zsb.v0(i, vsbVar);
                if (v0 != this.x || !this.y) {
                    this.x = v0;
                    this.y = true;
                    r69Var.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(zsb.v0(i, vsbVar));
                d25 d25Var = this.n;
                if (d25Var != null) {
                    d25Var.a(zsb.w0(null, zsb.d6, false));
                }
                wb1 wb1Var = this.s;
                if (wb1Var != null) {
                    wb1Var.d();
                }
                ul0 ul0Var = this.r;
                if (ul0Var != null) {
                    ul0Var.updateColors();
                }
                invalidate();
                int M = gl.M(18.0f);
                int v02 = zsb.v0(zsb.i6, vsbVar);
                if (z) {
                    if (v02 != this.F) {
                        this.F = v02;
                        zsb.F1(this.w, v02, true);
                        return;
                    }
                    return;
                }
                this.F = v02;
                int M2 = gl.M(6.0f);
                rf0 W = zsb.W(M, v02, M2, M2, M2, M2);
                this.w = W;
                setBackground(W);
                return;
            }
            int i2 = zsb.O9;
            int v03 = zsb.v0(i2, vsbVar);
            if (v03 != this.x || !this.y) {
                this.x = v03;
                this.y = true;
                r69Var.setColorFilter(v03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(zsb.v0(i2, vsbVar));
            int v04 = zsb.v0(zsb.Fi, vsbVar);
            int v05 = zsb.v0(zsb.Hi, vsbVar);
            if (z) {
                if (v04 != this.E || v05 != this.F) {
                    this.E = v04;
                    this.F = v05;
                    zsb.F1(this.w, v04, false);
                    zsb.F1(this.w, v05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.E = v04;
            this.F = v05;
            rf0 h0 = zsb.h0(gl.M(48.0f), v04, v05);
            this.w = h0;
            setBackground(h0);
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        float f3;
        int i2 = 0;
        boolean z = false;
        if (i == 0) {
            d(this, f);
            if (f >= 0.99f) {
                z = true;
            }
            setClickable(z);
            if (this.h) {
                f3 = 64.0f;
            } else {
                f3 = 40.0f;
            }
            setAdditionalTranslationY((1.0f - f) * gl.M(f3));
        } else if (i == 1) {
            d(this.d, f);
            float f4 = 1.0f - f;
            d(this.c, f4);
            ArrayList arrayList = this.f;
            if (arrayList != null) {
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    d((View) obj, f4);
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void D(float f, int i) {
    }

    public xr4(Context context, vsb vsbVar) {
        this(vsbVar, context, false);
    }
}
