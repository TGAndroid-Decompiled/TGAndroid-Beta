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
public final class wt4 extends FrameLayout implements nb4, h0c {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final mn0 a;
    public final mn0 b;
    public final fd9 c;
    public final RadialProgressView d;
    public final k0c e;
    public ArrayList f;
    public final boolean h;
    public final u55 n;
    public final qm0 r;
    public final tc1 s;
    public tx9 w;
    public int x;
    public boolean y;

    public wt4(k0c k0cVar, Context context, boolean z) {
        super(context);
        a73 a73Var = a73.h;
        this.a = new mn0(0, this, a73Var, 380L, true);
        this.b = new mn0(1, this, a73Var, 380L, false);
        this.e = k0cVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, o6f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(bm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, o6f.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        cdf.a(this);
        if (!z) {
            setOutlineProvider(svc.a);
            setTranslationZ(bm.O(0.5f));
        } else {
            tc1 tc1Var = new tc1(p0c.b5, null);
            this.s = tc1Var;
            u55 u55Var = new u55();
            this.n = u55Var;
            qm0 qm0Var = new qm0(u55Var, u55Var, u55Var);
            this.r = qm0Var;
            qm0Var.q(tc1Var);
            float O = bm.O(0.4f);
            float O2 = bm.O(0.4f);
            pm0 pm0Var = qm0Var.S;
            pm0Var.i = O;
            pm0Var.j = O2;
            qm0Var.Q = null;
            vu8.s(qm0Var, bm.M(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (wi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return o6f.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (wi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return o6f.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        int i;
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(bm.V1(0.4f, 1.0f, f));
        view.setScaleY(bm.V1(0.4f, 1.0f, f));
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
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.draw(canvas);
        }
        super.draw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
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
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.setBounds(0, 0, i, i2);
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
        fd9 fd9Var = this.c;
        if (fd9Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            k0c k0cVar = this.e;
            if (z2) {
                int i = p0c.p8;
                int u0 = p0c.u0(i, k0cVar);
                if (u0 != this.x || !this.y) {
                    this.x = u0;
                    this.y = true;
                    fd9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(p0c.u0(i, k0cVar));
                u55 u55Var = this.n;
                if (u55Var != null) {
                    u55Var.a(p0c.v0(null, p0c.X5, false));
                }
                tc1 tc1Var = this.s;
                if (tc1Var != null) {
                    tc1Var.d();
                }
                qm0 qm0Var = this.r;
                if (qm0Var != null) {
                    qm0Var.updateColors();
                }
                invalidate();
                int M = bm.M(18.0f);
                int u02 = p0c.u0(p0c.c6, k0cVar);
                if (z) {
                    if (u02 != this.F) {
                        this.F = u02;
                        p0c.F1(this.w, u02, true);
                        return;
                    }
                    return;
                }
                this.F = u02;
                int M2 = bm.M(6.0f);
                tx9 U = p0c.U(M, u02, M2, M2, M2, M2);
                this.w = U;
                setBackground(U);
                return;
            }
            int i2 = p0c.I9;
            int u03 = p0c.u0(i2, k0cVar);
            if (u03 != this.x || !this.y) {
                this.x = u03;
                this.y = true;
                fd9Var.setColorFilter(u03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(p0c.u0(i2, k0cVar));
            int u04 = p0c.u0(p0c.xi, k0cVar);
            int u05 = p0c.u0(p0c.zi, k0cVar);
            if (z) {
                if (u04 != this.E || u05 != this.F) {
                    this.E = u04;
                    this.F = u05;
                    p0c.F1(this.w, u04, false);
                    p0c.F1(this.w, u05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.E = u04;
            this.F = u05;
            tx9 g0 = p0c.g0(bm.M(48.0f), u04, u05);
            this.w = g0;
            setBackground(g0);
        }
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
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
            setAdditionalTranslationY((1.0f - f) * bm.M(f3));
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
    public final void o0(float f, int i) {
    }

    public wt4(Context context, k0c k0cVar) {
        this(k0cVar, context, false);
    }
}
