package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class vuc extends ib9 {
    public wa a;
    public wa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final zuc j;
    public final t52 b = new t52(this);
    public final zoc i = new zoc(this, (byte) 11);

    public vuc(zuc zucVar) {
        this.j = zucVar;
    }

    public static int d(e76 e76Var, int i) {
        View m = e76Var.m(i);
        if (m != null) {
            return new int[]{0, fb9.y(m) - e76Var.E()}[1];
        }
        if (i < e76Var.K0()) {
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
            fb9 layoutManager = this.a.getLayoutManager();
            if (layoutManager != null && this.a.getAdapter() != null && ((Math.abs(i2) > (minFlingVelocity = this.a.getMinFlingVelocity()) || Math.abs(i) > minFlingVelocity) && (layoutManager instanceof e76))) {
                ora oraVar = new ora(this, this.a.getContext());
                if (this.c != null && this.f && Math.abs(i2) >= hl.M(600.0f)) {
                    zuc zucVar = this.j;
                    if (zucVar.s0()) {
                        if (i2 > 0) {
                            i4 = 1;
                        } else {
                            i4 = -1;
                        }
                        odc q0 = zucVar.q0();
                        if (this.c.canScrollVertically(i4) && (i4 >= 0 || q0 == null || !q0.canScrollVertically(-1))) {
                            int[] h = h(layoutManager);
                            if (i4 > 0) {
                                int length = h.length;
                                for (int i5 = 0; i5 < length; i5++) {
                                    i3 = h[i5];
                                    if (d((e76) layoutManager, i3) > hl.M(2.0f)) {
                                        break;
                                    }
                                }
                            } else {
                                for (int length2 = h.length - 1; length2 >= 0; length2--) {
                                    if (d((e76) layoutManager, h[length2]) < (-hl.M(2.0f))) {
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
                    oraVar.a = i3;
                    layoutManager.v0(oraVar);
                    return true;
                }
            }
        }
        return false;
    }

    public final void b(wa waVar) {
        wa waVar2 = this.c;
        if (waVar2 != null) {
            waVar2.removeCallbacks(this.i);
        }
        this.c = waVar;
        wa waVar3 = this.a;
        if (waVar3 != waVar) {
            t52 t52Var = this.b;
            if (waVar3 != null) {
                ArrayList arrayList = waVar3.x0;
                if (arrayList != null) {
                    arrayList.remove(t52Var);
                }
                this.a.setOnFlingListener(null);
            }
            this.a = waVar;
            if (waVar != null) {
                if (waVar.getOnFlingListener() == null) {
                    this.a.j(t52Var);
                    this.a.setOnFlingListener(this);
                    new Scroller(this.a.getContext(), new DecelerateInterpolator());
                    g();
                    return;
                }
                llb.g("An instance of OnFlingListener already set.");
            }
        }
    }

    public final void c() {
        this.e = false;
        this.f = false;
        this.d = false;
        wa waVar = this.c;
        if (waVar != null) {
            waVar.removeCallbacks(this.i);
        }
    }

    public final View e(fb9 fb9Var) {
        wa waVar;
        zuc zucVar;
        odc q0;
        int abs;
        View view = null;
        if (!this.e && (waVar = this.c) != null && waVar.getScrollState() == 0 && (((q0 = (zucVar = this.j).q0()) == null || q0.getScrollState() == 0) && this.d)) {
            this.d = false;
            if (zucVar.s0()) {
                int i = Integer.MAX_VALUE;
                for (int i2 : h(fb9Var)) {
                    View m = fb9Var.m(i2);
                    if (m != null && (abs = Math.abs(new int[]{0, fb9.y(m) - fb9Var.E()}[1])) < i) {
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
        fb9 layoutManager;
        View e;
        wa waVar = this.a;
        if (waVar != null && (layoutManager = waVar.getLayoutManager()) != null && (e = e(layoutManager)) != null) {
            int[] iArr = {0, fb9.y(e) - layoutManager.E()};
            int i = iArr[0];
            if (i == 0 && iArr[1] == 0) {
                return;
            }
            this.a.z0(i, iArr[1], null);
        }
    }

    public final int[] h(fb9 fb9Var) {
        wa waVar;
        int A = fb9Var.A() - 1;
        zuc zucVar = this.j;
        int i = -1;
        if (zucVar.d0 && zucVar.c0 != null && (waVar = this.c) != null && waVar.g3 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.g3.E.size()) {
                    acc G = this.c.g3.G(i2);
                    if (G != null && G.c == zucVar.c0) {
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
