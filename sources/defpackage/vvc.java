package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
public final class vvc extends jc9 {
    public va a;
    public va c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final zvc j;
    public final l62 b = new l62(this);
    public final gpc i = new gpc(this, (byte) 14);

    public vvc(zvc zvcVar) {
        this.j = zvcVar;
    }

    public static int d(a86 a86Var, int i) {
        View m = a86Var.m(i);
        if (m != null) {
            return new int[]{0, gc9.y(m) - a86Var.E()}[1];
        }
        if (i < a86Var.K0()) {
            return -1073741824;
        }
        return 1073741823;
    }

    @Override
    public final boolean a(int i, int i2) {
        int minFlingVelocity;
        int i3;
        int i4;
        boolean z = this.f;
        if (z) {
            if (z) {
                this.d = true;
            }
            gc9 layoutManager = this.a.getLayoutManager();
            if (layoutManager != null && this.a.getAdapter() != null && ((Math.abs(i2) > (minFlingVelocity = this.a.getMinFlingVelocity()) || Math.abs(i) > minFlingVelocity) && (layoutManager instanceof a86))) {
                psa psaVar = new psa(this, this.a.getContext());
                if (this.c != null && this.f && Math.abs(i2) >= gl.M(600.0f)) {
                    zvc zvcVar = this.j;
                    if (zvcVar.s0()) {
                        if (i2 > 0) {
                            i4 = 1;
                        } else {
                            i4 = -1;
                        }
                        qec q0 = zvcVar.q0();
                        if (this.c.canScrollVertically(i4) && (i4 >= 0 || q0 == null || !q0.canScrollVertically(-1))) {
                            int[] h = h(layoutManager);
                            if (i4 > 0) {
                                int length = h.length;
                                for (int i5 = 0; i5 < length; i5++) {
                                    i3 = h[i5];
                                    if (d((a86) layoutManager, i3) > gl.M(2.0f)) {
                                        break;
                                    }
                                }
                            } else {
                                for (int length2 = h.length - 1; length2 >= 0; length2--) {
                                    if (d((a86) layoutManager, h[length2]) < (-gl.M(2.0f))) {
                                        i3 = h[length2];
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                i3 = -1;
                if (i3 != -1) {
                    psaVar.a = i3;
                    layoutManager.v0(psaVar);
                    return true;
                }
            }
        }
        return false;
    }

    public final void b(va vaVar) {
        va vaVar2 = this.c;
        if (vaVar2 != null) {
            vaVar2.removeCallbacks(this.i);
        }
        this.c = vaVar;
        va vaVar3 = this.a;
        if (vaVar3 != vaVar) {
            l62 l62Var = this.b;
            if (vaVar3 != null) {
                vaVar3.u0(l62Var);
                this.a.setOnFlingListener(null);
            }
            this.a = vaVar;
            if (vaVar != null) {
                if (vaVar.getOnFlingListener() == null) {
                    this.a.j(l62Var);
                    this.a.setOnFlingListener(this);
                    new Scroller(this.a.getContext(), new DecelerateInterpolator());
                    g();
                    return;
                }
                nmb.g("An instance of OnFlingListener already set.");
            }
        }
    }

    public final void c() {
        this.e = false;
        this.f = false;
        this.d = false;
        va vaVar = this.c;
        if (vaVar != null) {
            vaVar.removeCallbacks(this.i);
        }
    }

    public final View e(gc9 gc9Var) {
        va vaVar;
        zvc zvcVar;
        qec q0;
        int abs;
        View view = null;
        if (!this.e && (vaVar = this.c) != null && vaVar.getScrollState() == 0 && (((q0 = (zvcVar = this.j).q0()) == null || q0.getScrollState() == 0) && this.d)) {
            this.d = false;
            if (zvcVar.s0()) {
                int i = Integer.MAX_VALUE;
                for (int i2 : h(gc9Var)) {
                    View m = gc9Var.m(i2);
                    if (m != null && (abs = Math.abs(new int[]{0, gc9.y(m) - gc9Var.E()}[1])) < i) {
                        view = m;
                        i = abs;
                    }
                }
            }
        }
        return view;
    }

    public final void f(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            c();
            this.e = true;
            this.g = motionEvent.getX();
            this.h = motionEvent.getY();
        } else if (actionMasked == 3) {
            c();
        } else if (actionMasked == 2 || actionMasked == 1) {
            float abs = Math.abs(motionEvent.getX() - this.g);
            float abs2 = Math.abs(motionEvent.getY() - this.h);
            if (abs2 > ViewConfiguration.get(this.c.getContext()).getScaledTouchSlop() && abs2 > abs * 1.5f) {
                z = true;
            } else {
                z = false;
            }
            this.f = z;
            if (!z) {
                this.d = false;
            }
            if (actionMasked == 1) {
                this.e = false;
            }
        }
    }

    public final void g() {
        gc9 layoutManager;
        View e;
        va vaVar = this.a;
        if (vaVar != null && (layoutManager = vaVar.getLayoutManager()) != null && (e = e(layoutManager)) != null) {
            int[] iArr = {0, gc9.y(e) - layoutManager.E()};
            int i = iArr[0];
            if (i == 0 && iArr[1] == 0) {
                return;
            }
            this.a.A0(i, iArr[1], null);
        }
    }

    public final int[] h(gc9 gc9Var) {
        va vaVar;
        int A = gc9Var.A() - 1;
        zvc zvcVar = this.j;
        int i = -1;
        if (zvcVar.d0 && zvcVar.c0 != null && (vaVar = this.c) != null && vaVar.g3 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.g3.E.size()) {
                    cdc G = this.c.g3.G(i2);
                    if (G != null && G.c == zvcVar.c0) {
                        i = i2;
                        break;
                    }
                    i2++;
                } else {
                    break;
                }
            }
        }
        if (i > 0 && i < A) {
            return new int[]{0, i, A};
        }
        return new int[]{0, A};
    }
}
