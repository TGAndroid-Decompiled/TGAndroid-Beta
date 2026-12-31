package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public abstract class wka extends FrameLayout {
    public static final int T = 0;
    public yi8 H;
    public s2a I;
    public boolean J;
    public int K;
    public boolean L;
    public float M;
    public final o12 N;
    public bb5 O;
    public boolean P;
    public final Paint Q;
    public wue R;
    public Drawable S;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public ad3 d;
    public jc9 e;
    public jc9 f;
    public yja h;
    public ms0 n;
    public l32 r;
    public wja s;
    public dka w;
    public vz6 x;
    public int y;

    public wka(Context context) {
        super(context);
        this.N = new o12();
        this.Q = new Paint();
    }

    public static void a(wka wkaVar, boolean z) {
        wkaVar.setDrawPageBackground(z);
    }

    public static void b(wka wkaVar, Drawable drawable) {
        wkaVar.setWallpaper(drawable);
    }

    public void setDrawPageBackground(boolean z) {
        if (this.P != z) {
            this.P = z;
            invalidate();
        }
    }

    public void setWallpaper(Drawable drawable) {
        Drawable drawable2 = this.S;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.S = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
            }
            invalidate();
        }
    }

    public final void c(Canvas canvas) {
        int min = Math.min(0, this.h.getTop());
        int max = Math.max(getHeight(), this.h.getBottom());
        int M = pm.M(2.0f);
        if (this.S != null) {
            canvas.save();
            int i = -M;
            canvas.clipRect(i, min, getWidth() + M, max);
            this.S.setBounds(i, min, getWidth() + M, max);
            this.S.draw(canvas);
            canvas.restore();
        } else if (this.P) {
            int u0 = ave.u0(ave.U6, this.R);
            Paint paint = this.Q;
            paint.setColor(u0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    public final float d() {
        if (e()) {
            db5 db5Var = this.O.c;
            return db5.i(db5Var.a(0), db5Var.a(1), db5Var.G);
        }
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            this.h.getClass();
            if (RecyclerView.U(childAt) == 0) {
                return childAt.getTop();
            }
        }
        return Float.NaN;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yi8 yi8Var;
        c(canvas);
        super.dispatchDraw(canvas);
        yi8 yi8Var2 = this.H;
        if (yi8Var2 != null && yi8Var2.getVisibility() == 0) {
            ya9 fastScroll = this.h.getFastScroll();
            if (fastScroll != null) {
                float M = pm.M(36.0f) + fastScroll.getScrollBarY();
                if (this.y == 9) {
                    M += pm.M(64.0f);
                }
                int i = this.y;
                if (i == 8 || tla.A0(i)) {
                    M += pm.M(42.0f);
                }
                this.H.setPivotX(yi8Var.getMeasuredWidth());
                this.H.setPivotY(0.0f);
                this.H.setTranslationX((getMeasuredWidth() - this.H.getMeasuredWidth()) - pm.M(16.0f));
                this.H.setTranslationY(M);
            }
            if (fastScroll.getProgress() > 0.85f) {
                tla.t1(this, null, false);
            }
        }
    }

    public final boolean e() {
        bb5 bb5Var = this.O;
        if (bb5Var != null && bb5Var.g()) {
            return true;
        }
        return false;
    }

    public final void f(wla wlaVar) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (e()) {
            wlaVar.d0 = false;
            wlaVar.c0 = false;
            wlaVar.e0 = false;
            return;
        }
        this.h.getClass();
        int U = RecyclerView.U(wlaVar);
        int i = this.s.J;
        if (U >= 0 && U < i) {
            z = true;
        } else {
            z = false;
        }
        wlaVar.e0 = z;
        int i2 = U % i;
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        wlaVar.c0 = z2;
        if (i2 == i - 1) {
            z3 = true;
        }
        wlaVar.d0 = z3;
    }

    public final void g() {
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if (childAt instanceof wla) {
                f((wla) childAt);
                childAt.invalidate();
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.S && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
