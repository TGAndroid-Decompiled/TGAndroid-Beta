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
public final class wq4 extends FrameLayout implements b94, hqb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final fm0 a;
    public final fm0 b;
    public final m49 c;
    public final RadialProgressView d;
    public final kqb e;
    public ArrayList f;
    public final boolean h;
    public final l05 n;
    public final jl0 r;
    public final kb1 s;
    public hf0 w;
    public int x;
    public boolean y;

    public wq4(kqb kqbVar, Context context, boolean z) {
        super(context);
        t43 t43Var = t43.h;
        this.a = new fm0(0, this, t43Var, 380L, true);
        this.b = new fm0(1, this, t43Var, 380L, false);
        this.e = kqbVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, que.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(gl.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, que.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        g1f.a(this);
        if (!z) {
            setOutlineProvider(pkc.a);
            setTranslationZ(gl.O(0.5f));
        } else {
            kb1 kb1Var = new kb1(pqb.h5, null);
            this.s = kb1Var;
            l05 l05Var = new l05();
            this.n = l05Var;
            jl0 jl0Var = new jl0(l05Var, l05Var, l05Var);
            this.r = jl0Var;
            jl0Var.q(kb1Var);
            float O = gl.O(0.4f);
            float O2 = gl.O(0.4f);
            il0 il0Var = jl0Var.S;
            il0Var.i = O;
            il0Var.j = O2;
            jl0Var.Q = null;
            km8.r(jl0Var, gl.M(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (sc6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return que.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (sc6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return que.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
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
        jl0 jl0Var = this.r;
        if (jl0Var != null) {
            jl0Var.draw(canvas);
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
        jl0 jl0Var = this.r;
        if (jl0Var != null) {
            jl0Var.setBounds(0, 0, i, i2);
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
    public final void t(int i, float f, float f2, c94 c94Var) {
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
    public final void updateColors() {
        RadialProgressView radialProgressView;
        boolean z;
        m49 m49Var = this.c;
        if (m49Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            kqb kqbVar = this.e;
            if (z2) {
                int i = pqb.v8;
                int v0 = pqb.v0(i, kqbVar);
                if (v0 != this.x || !this.y) {
                    this.x = v0;
                    this.y = true;
                    m49Var.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(pqb.v0(i, kqbVar));
                l05 l05Var = this.n;
                if (l05Var != null) {
                    l05Var.a(pqb.w0(null, pqb.d6, false));
                }
                kb1 kb1Var = this.s;
                if (kb1Var != null) {
                    kb1Var.d();
                }
                jl0 jl0Var = this.r;
                if (jl0Var != null) {
                    jl0Var.updateColors();
                }
                invalidate();
                int M = gl.M(18.0f);
                int v02 = pqb.v0(pqb.i6, kqbVar);
                if (z) {
                    if (v02 != this.F) {
                        this.F = v02;
                        pqb.F1(this.w, v02, true);
                        return;
                    }
                    return;
                }
                this.F = v02;
                int M2 = gl.M(6.0f);
                hf0 W = pqb.W(M, v02, M2, M2, M2, M2);
                this.w = W;
                setBackground(W);
                return;
            }
            int i2 = pqb.O9;
            int v03 = pqb.v0(i2, kqbVar);
            if (v03 != this.x || !this.y) {
                this.x = v03;
                this.y = true;
                m49Var.setColorFilter(v03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(pqb.v0(i2, kqbVar));
            int v04 = pqb.v0(pqb.Fi, kqbVar);
            int v05 = pqb.v0(pqb.Hi, kqbVar);
            if (z) {
                if (v04 != this.E || v05 != this.F) {
                    this.E = v04;
                    this.F = v05;
                    pqb.F1(this.w, v04, false);
                    pqb.F1(this.w, v05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.E = v04;
            this.F = v05;
            hf0 h0 = pqb.h0(gl.M(48.0f), v04, v05);
            this.w = h0;
            setBackground(h0);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void v0(float f, int i) {
    }

    public wq4(Context context, kqb kqbVar) {
        this(kqbVar, context, false);
    }
}
