package defpackage;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class zx1 extends FrameLayout implements fg4, w6c {
    public final ep0 a;
    public final ep0 b;
    public ImageView c;
    public ImageView d;
    public rm2 e;
    public z6c f;
    public float h;
    public int n;
    public ho0 r;

    public zx1(Context context) {
        super(context);
        k93 k93Var = k93.h;
        this.a = new ep0(0, this, k93Var, 320L, false);
        this.b = new ep0(1, this, k93Var, 320L, true);
        this.h = 1.0f;
    }

    public static zx1 c(jo0 jo0Var, it1 it1Var, z6c z6cVar, Context context) {
        int i = d7c.Fl;
        int u0 = d7c.u0(i, z6cVar);
        zx1 zx1Var = new zx1(context);
        zx1Var.f = z6cVar;
        zx1Var.setBlurredBackgroundDrawable(jo0Var.c(zx1Var, it1Var, false));
        zx1Var.setIconColor(u0);
        int M = cn.M(22.0f);
        int q1 = d7c.q1(0.15f, u0);
        int M2 = cn.M(6.0f);
        k3a U = d7c.U(M, q1, M2, M2, M2, M2);
        b8c K = f8c.K(0.15f, i);
        zx1Var.setBackground(U);
        f8c.j(zx1Var, U, null, K, z6cVar);
        return zx1Var;
    }

    public static zx1 d(Context context, jo0 jo0Var, zn0 zn0Var, z6c z6cVar, int i, int i2) {
        int i3 = d7c.Fl;
        int u0 = d7c.u0(i3, z6cVar);
        zx1 zx1Var = new zx1(context);
        zx1Var.f = z6cVar;
        zx1Var.setBlurredBackgroundDrawable(jo0Var.c(zx1Var, zn0Var, false));
        zx1Var.f(i, i2);
        zx1Var.setIconColor(u0);
        int M = cn.M(22.0f);
        int q1 = d7c.q1(0.15f, u0);
        int M2 = cn.M(6.0f);
        k3a U = d7c.U(M, q1, M2, M2, M2, M2);
        b8c K = f8c.K(0.15f, i3);
        zx1Var.setBackground(U);
        f8c.j(zx1Var, U, null, K, z6cVar);
        return zx1Var;
    }

    public final void a() {
        int i;
        float f = 1.0f - this.a.e;
        float V1 = cn.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.c.setScaleX(cn.V1(0.4f, 1.0f, f));
            this.c.setScaleY(cn.V1(0.4f, 1.0f, f) * this.h);
            ImageView imageView2 = this.c;
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            imageView2.setVisibility(i);
        }
    }

    public final void b() {
        int i;
        float f = this.a.e;
        float V1 = cn.V1(f / 2.0f, f, this.b.e);
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setAlpha(V1);
            this.d.setScaleX(cn.V1(0.4f, 1.0f, f));
            this.d.setScaleY(cn.V1(0.4f, 1.0f, f));
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            if (this.d.getVisibility() != i) {
                this.d.setVisibility(i);
                this.e.c = -1L;
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        this.r.draw(canvas);
        super.draw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        super.setEnabled(z);
        this.b.a(z, z2);
    }

    public final void f(int i, int i2) {
        if (this.c == null) {
            if (i == 0) {
                return;
            }
            ImageView imageView = new ImageView(getContext());
            this.c = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            addView(this.c, eff.e(i2, i2, 17));
            a();
        }
        this.c.setImageResource(i);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.r.setBounds(0, 0, i, i2);
    }

    public void setBlurredBackgroundDrawable(ho0 ho0Var) {
        this.r = ho0Var;
        ho0Var.r(cn.M(6.0f));
        this.r.s(cn.M(22.0f));
    }

    @Override
    public void setEnabled(boolean z) {
        e(z, false);
    }

    public void setIcon(int i) {
        f(i, 48);
    }

    public void setIconColor(int i) {
        BlendMode blendMode;
        ImageView imageView = this.c;
        if (imageView == null) {
            return;
        }
        this.n = i;
        if (Build.VERSION.SDK_INT >= 29) {
            yx1.j();
            blendMode = BlendMode.SRC_IN;
            imageView.setColorFilter(new BlendModeColorFilter(i, blendMode));
            return;
        }
        imageView.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
    }

    public void setIconPadding(int i) {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setPadding(0, i, 0, 0);
        }
    }

    @Override
    public final void updateColors() {
        ho0 ho0Var = this.r;
        if (ho0Var != null) {
            ho0Var.updateColors();
            invalidate();
        }
        int u0 = d7c.u0(d7c.Fl, this.f);
        if (this.c != null && u0 != this.n) {
            setIconColor(u0);
        }
        int M = cn.M(22.0f);
        int q1 = d7c.q1(0.15f, u0);
        if (getBackground() instanceof RippleDrawable) {
            d7c.G1(getBackground(), q1, true);
            return;
        }
        int M2 = cn.M(6.0f);
        setBackground(d7c.U(M, q1, M2, M2, M2, M2));
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            a();
            b();
        }
        if (i == 1) {
            a();
            b();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void u0(float f, int i) {
    }
}
