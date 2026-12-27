package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class zx9 extends ImageView implements hrd {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final krd h;
    public boolean n;
    public boolean r;
    public boolean s;

    public zx9(int i, krd krdVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = ord.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = krdVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        m6h.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.xi));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.c6));
        hashSet.add(Integer.valueOf(this.f));
    }

    public final void b() {
        if (!this.s) {
            return;
        }
        this.s = false;
        updateColors();
    }

    public final void c(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        updateColors();
    }

    public final void d() {
        this.c = true;
        cy9 cy9Var = new cy9(getContext(), this.b);
        cy9Var.d = this.f;
        cy9Var.a(this.d);
        setImageDrawable(cy9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            cy9 cy9Var = new cy9(getContext(), i);
            cy9Var.d = this.f;
            cy9Var.a(this.d);
            an.R3(this, cy9Var);
            return;
        }
        an.Q3(this, i);
    }

    @Override
    public void setEnabled(boolean z) {
        float f;
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        animate.alpha(f).setDuration(320L).setInterpolator(d93.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof cy9) {
            ((cy9) getDrawable()).a(z);
        }
    }

    @Override
    public void setSelected(boolean z) {
        if (this.r == z) {
            return;
        }
        this.r = z;
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        boolean z = this.r;
        krd krdVar = this.h;
        if (z) {
            if (this.s) {
                i = ord.xi;
            } else {
                i = ord.A6;
            }
            int v0 = ord.v0(null, i, false);
            setBackground(ord.X(ord.s(ord.u0(this.f, krdVar), ord.q1(0.1f, v0)), ord.q1(0.1f, v0), an.M(this.e), an.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(ord.X(ord.u0(this.f, krdVar), ord.u0(ord.c6, krdVar), an.M(this.e), an.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(ord.u0(ord.A6, krdVar), PorterDuff.Mode.SRC_IN));
    }
}
