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
public final class wy4 extends FrameLayout implements hg4, e8c {
    public int H;
    public int I;
    public float J;
    public float K;
    public boolean L;
    public final fp0 a;
    public final fp0 b;
    public final yj9 c;
    public final RadialProgressView d;
    public final h8c e;
    public ArrayList f;
    public final boolean h;
    public final hb5 n;
    public final io0 r;
    public final me1 s;
    public l4a w;
    public int x;
    public boolean y;

    public wy4(h8c h8cVar, Context context, boolean z) {
        super(context);
        m93 m93Var = m93.h;
        this.a = new fp0(0, this, m93Var, 380L, true);
        this.b = new fp0(1, this, m93Var, 380L, false);
        this.e = h8cVar;
        this.h = z;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, mgf.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(cn.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, mgf.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        anf.a(this);
        if (!z) {
            setOutlineProvider(d5d.a);
            setTranslationZ(cn.O(0.5f));
        } else {
            me1 me1Var = new me1(l8c.b5, null);
            this.s = me1Var;
            hb5 hb5Var = new hb5();
            this.n = hb5Var;
            io0 io0Var = new io0(hb5Var, hb5Var, hb5Var);
            this.r = io0Var;
            io0Var.q(me1Var);
            float O = cn.O(0.4f);
            float O2 = cn.O(0.4f);
            ho0 ho0Var = io0Var.V;
            ho0Var.i = O;
            ho0Var.j = O2;
            io0Var.T = null;
            j19.s(io0Var, cn.M(18.0f), 5.66f);
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        int i;
        if (xo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return mgf.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        int i;
        if (xo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        return mgf.d(48, 48.0f, i | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        int i;
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(cn.V1(0.4f, 1.0f, f));
        view.setScaleY(cn.V1(0.4f, 1.0f, f));
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    private void setAdditionalTranslationY(float f) {
        if (this.J != f) {
            this.L = true;
            super.setTranslationY(this.K + f);
            this.L = false;
            this.J = f;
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
        io0 io0Var = this.r;
        if (io0Var != null) {
            io0Var.draw(canvas);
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
        if (this.L) {
            return super.getTranslationY();
        }
        return this.K;
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        io0 io0Var = this.r;
        if (io0Var != null) {
            io0Var.setBounds(0, 0, i, i2);
        }
    }

    public void setImageResource(int i) {
        this.c.setImageResource(i);
    }

    @Override
    public void setTranslationY(float f) {
        if (this.K != f) {
            this.L = true;
            super.setTranslationY(this.J + f);
            this.L = false;
            this.K = f;
        }
    }

    @Override
    public final void updateColors() {
        RadialProgressView radialProgressView;
        boolean z;
        yj9 yj9Var = this.c;
        if (yj9Var != null && (radialProgressView = this.d) != null) {
            if (this.w != null && getBackground() == this.w) {
                z = true;
            } else {
                z = false;
            }
            boolean z2 = this.h;
            h8c h8cVar = this.e;
            if (z2) {
                int i = l8c.p8;
                int u0 = l8c.u0(i, h8cVar);
                if (u0 != this.x || !this.y) {
                    this.x = u0;
                    this.y = true;
                    yj9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
                radialProgressView.setProgressColor(l8c.u0(i, h8cVar));
                hb5 hb5Var = this.n;
                if (hb5Var != null) {
                    hb5Var.a(l8c.v0(null, l8c.X5, false));
                }
                me1 me1Var = this.s;
                if (me1Var != null) {
                    me1Var.d();
                }
                io0 io0Var = this.r;
                if (io0Var != null) {
                    io0Var.updateColors();
                }
                invalidate();
                int M = cn.M(18.0f);
                int u02 = l8c.u0(l8c.c6, h8cVar);
                if (z) {
                    if (u02 != this.I) {
                        this.I = u02;
                        l8c.G1(this.w, u02, true);
                        return;
                    }
                    return;
                }
                this.I = u02;
                int M2 = cn.M(6.0f);
                l4a U = l8c.U(M, u02, M2, M2, M2, M2);
                this.w = U;
                setBackground(U);
                return;
            }
            int i2 = l8c.I9;
            int u03 = l8c.u0(i2, h8cVar);
            if (u03 != this.x || !this.y) {
                this.x = u03;
                this.y = true;
                yj9Var.setColorFilter(u03, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(l8c.u0(i2, h8cVar));
            int u04 = l8c.u0(l8c.xi, h8cVar);
            int u05 = l8c.u0(l8c.zi, h8cVar);
            if (z) {
                if (u04 != this.H || u05 != this.I) {
                    this.H = u04;
                    this.I = u05;
                    l8c.G1(this.w, u04, false);
                    l8c.G1(this.w, u05, true);
                    this.w.invalidateSelf();
                    return;
                }
                return;
            }
            this.H = u04;
            this.I = u05;
            l4a g0 = l8c.g0(cn.M(48.0f), u04, u05);
            this.w = g0;
            setBackground(g0);
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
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
            setAdditionalTranslationY((1.0f - f) * cn.M(f3));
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
    public final void v0(float f, int i) {
    }

    public wy4(Context context, h8c h8cVar) {
        this(h8cVar, context, false);
    }
}
