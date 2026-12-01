package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
public final class zvc extends nc9 {
    public va a;
    public va c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final dwc j;
    public final l62 b = new l62(this);
    public final lpc i = new lpc(this, (byte) 15);

    public zvc(dwc dwcVar) {
        this.j = dwcVar;
    }

    public static int d(a86 a86Var, int i) {
        View m = a86Var.m(i);
        if (m != null) {
            return new int[]{0, kc9.y(m) - a86Var.E()}[1];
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
            kc9 layoutManager = this.a.getLayoutManager();
            if (layoutManager != null && this.a.getAdapter() != null && ((Math.abs(i2) > (minFlingVelocity = this.a.getMinFlingVelocity()) || Math.abs(i) > minFlingVelocity) && (layoutManager instanceof a86))) {
                tsa tsaVar = new tsa(this, this.a.getContext());
                if (this.c != null && this.f && Math.abs(i2) >= gl.M(600.0f)) {
                    dwc dwcVar = this.j;
                    if (dwcVar.t0()) {
                        if (i2 > 0) {
                            i4 = 1;
                        } else {
                            i4 = -1;
                        }
                        vec r0 = dwcVar.r0();
                        if (this.c.canScrollVertically(i4) && (i4 >= 0 || r0 == null || !r0.canScrollVertically(-1))) {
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
                    tsaVar.a = i3;
                    layoutManager.v0(tsaVar);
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
                rmb.g("An instance of OnFlingListener already set.");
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

    public final View e(kc9 kc9Var) {
        va vaVar;
        dwc dwcVar;
        vec r0;
        int abs;
        View view = null;
        if (!this.e && (vaVar = this.c) != null && vaVar.getScrollState() == 0 && (((r0 = (dwcVar = this.j).r0()) == null || r0.getScrollState() == 0) && this.d)) {
            this.d = false;
            if (dwcVar.t0()) {
                int i = Integer.MAX_VALUE;
                for (int i2 : h(kc9Var)) {
                    View m = kc9Var.m(i2);
                    if (m != null && (abs = Math.abs(new int[]{0, kc9.y(m) - kc9Var.E()}[1])) < i) {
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
        kc9 layoutManager;
        View e;
        va vaVar = this.a;
        if (vaVar != null && (layoutManager = vaVar.getLayoutManager()) != null && (e = e(layoutManager)) != null) {
            int[] iArr = {0, kc9.y(e) - layoutManager.E()};
            int i = iArr[0];
            if (i == 0 && iArr[1] == 0) {
                return;
            }
            this.a.A0(i, iArr[1], null);
        }
    }

    public final int[] h(kc9 kc9Var) {
        va vaVar;
        int A = kc9Var.A() - 1;
        dwc dwcVar = this.j;
        int i = -1;
        if (dwcVar.d0 && dwcVar.c0 != null && (vaVar = this.c) != null && vaVar.g3 != null) {
            int i2 = 0;
            while (true) {
                if (i2 < this.c.g3.E.size()) {
                    hdc G = this.c.g3.G(i2);
                    if (G != null && G.c == dwcVar.c0) {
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
