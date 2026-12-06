package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public class z31 {
    public static z31 x;
    public int a;
    public int b;
    public m21 c;
    public jxa d;
    public final d31 e;
    public final p21 f;
    public final e g;
    public final FrameLayout h;
    public final Runnable i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public v21 q;
    public c31 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public z31(e eVar, FrameLayout frameLayout, d31 d31Var, int i) {
        this.i = new o21(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = d31Var;
        this.o = !(d31Var instanceof e31);
        this.f = new p21(this, d31Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, v21 v21Var) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, v21Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        z31 z31Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i < childCount) {
                View childAt = frameLayout.getChildAt(i);
                if (childAt instanceof d31) {
                    z31Var = ((d31) childAt).bulletin;
                    break;
                }
                i++;
            } else {
                z31Var = null;
                break;
            }
        }
        if (z31Var != null) {
            z31Var.c(0L, qh7.e1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        z31 z31Var = x;
        if (z31Var != null) {
            z31Var.b();
        }
    }

    public static z31 f(FrameLayout frameLayout, d31 d31Var, int i) {
        if (frameLayout == null) {
            return new z31();
        }
        return new z31(null, frameLayout, d31Var, i);
    }

    public static z31 g(e eVar, d31 d31Var, int i) {
        if (eVar == null) {
            return new z31();
        }
        if (eVar instanceof gw1) {
            yn4 yn4Var = d31.IN_OUT_OFFSET_Y;
            d31Var.e(-2, 1);
        } else if (eVar instanceof xl3) {
            yn4 yn4Var2 = d31.IN_OUT_OFFSET_Y;
            d31Var.e(-1, 0);
        }
        return new z31(eVar, eVar.getBulletinLayoutContainer(), d31Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, null);
        }
    }

    public final void b() {
        c(0L, qh7.e1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        d31 d31Var = this.e;
        if (d31Var != null && this.m) {
            this.m = false;
            if (x == this) {
                x = null;
            }
            WeakHashMap weakHashMap = gpc.a;
            if (d31Var.isLaidOut() || this.u) {
                d31Var.removeCallbacks(this.i);
                if (z) {
                    d31Var.transitionRunningExit = true;
                    d31Var.delegate = this.q;
                    d31Var.invalidate();
                    if (j >= 0 && !this.l) {
                        ?? obj = new Object();
                        obj.a = j;
                        this.r = obj;
                    } else if (d31Var != null && this.r == null) {
                        this.r = d31Var.createTransition();
                    }
                    c31 c31Var = this.r;
                    Objects.requireNonNull(d31Var);
                    c31Var.v(d31Var, new n21(d31Var, (byte) 0), new o21(this, (byte) 0), new yw(this, (byte) 2));
                    return;
                }
            }
            v21 v21Var = this.q;
            if (v21Var != null && !d31Var.top) {
                v21Var.b(0.0f);
                this.q.c(this);
            }
            d31Var.onExitTransitionStart();
            d31Var.onExitTransitionEnd();
            d31Var.onHide();
            if (this.h != null) {
                ul.e3(new o21(this, (byte) 1));
            }
            d31Var.onDetach();
            Runnable runnable = this.w;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        d31 d31Var;
        if (z && this.o) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.n != z2 && (d31Var = this.e) != null) {
            this.n = z2;
            Runnable runnable = this.i;
            if (z2) {
                int i = this.j;
                if (i >= 0) {
                    d31Var.postDelayed(runnable, i);
                    return;
                }
                return;
            }
            d31Var.removeCallbacks(runnable);
        }
    }

    public z31 j() {
        k(false);
        return this;
    }

    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (!this.m && (frameLayout = this.h) != 0) {
            this.m = true;
            d31 d31Var = this.e;
            d31Var.setTop(z);
            CharSequence accessibilityText = d31Var.getAccessibilityText();
            if (accessibilityText != null) {
                ul.i2(accessibilityText);
            }
            ViewParent parent = d31Var.getParent();
            p21 p21Var = this.f;
            if (parent == p21Var) {
                z31 z31Var = x;
                if (z31Var != null) {
                    z31Var.b();
                }
                x = this;
                d31Var.onAttach(this);
                ?? r2 = new View.OnLayoutChangeListener() {
                    @Override
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        int i9;
                        z31 z31Var2 = z31.this;
                        v21 v21Var = z31Var2.q;
                        if ((v21Var == null || v21Var.a()) && !z) {
                            v21 v21Var2 = z31Var2.q;
                            if (v21Var2 != null) {
                                i9 = v21Var2.e(z31Var2.a);
                            } else {
                                i9 = 0;
                            }
                            int i10 = z31Var2.p;
                            if (i10 != i9) {
                                jxa jxaVar = z31Var2.d;
                                if (jxaVar != null && jxaVar.f) {
                                    jxaVar.m.i = i9;
                                } else {
                                    jxa jxaVar2 = new jxa(new ao4(i10));
                                    kxa kxaVar = new kxa();
                                    kxaVar.i = i9;
                                    kxaVar.b(900.0f);
                                    kxaVar.a(1.0f);
                                    jxaVar2.m = kxaVar;
                                    z31Var2.d = jxaVar2;
                                    jxaVar2.b(new l20(z31Var2, (byte) 1));
                                    z31Var2.d.a(new lx0(z31Var2, (byte) 1));
                                }
                                z31Var2.d.h();
                            }
                        }
                    }
                };
                this.c = r2;
                frameLayout.addOnLayoutChangeListener(r2);
                d31Var.addOnLayoutChangeListener(new q21(this, z));
                if (!this.u) {
                    d31Var.addOnAttachStateChangeListener(new jd(this, (byte) 4));
                }
                frameLayout.addView(p21Var);
                return;
            }
            fpb.c("Layout has incorrect parent");
        }
    }

    public final void l() {
        d31 d31Var = this.e;
        if (d31Var != null) {
            d31Var.updatePosition();
        }
    }

    public z31() {
        this.i = new o21(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
