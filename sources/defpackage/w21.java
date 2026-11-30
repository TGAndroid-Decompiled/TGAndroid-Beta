package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public class w21 {
    public static w21 x;
    public int a;
    public int b;
    public j11 c;
    public hsa d;
    public final a21 e;
    public final m11 f;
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
    public s11 q;
    public z11 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public Runnable w;

    public w21(e eVar, FrameLayout frameLayout, a21 a21Var, int i) {
        this.i = new l11(this, (byte) 2);
        this.s = true;
        this.v = true;
        this.e = a21Var;
        this.o = !(a21Var instanceof b21);
        this.f = new m11(this, a21Var, frameLayout);
        this.g = eVar;
        this.h = frameLayout;
        this.j = i;
    }

    public static void a(FrameLayout frameLayout, s11 s11Var) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, s11Var);
        }
    }

    public static void d(FrameLayout frameLayout) {
        w21 w21Var;
        int childCount = frameLayout.getChildCount();
        int i = 0;
        while (true) {
            if (i < childCount) {
                View childAt = frameLayout.getChildAt(i);
                if (childAt instanceof a21) {
                    w21Var = ((a21) childAt).bulletin;
                    break;
                }
                i++;
            } else {
                w21Var = null;
                break;
            }
        }
        if (w21Var != null) {
            w21Var.c(0L, ce7.e1().getBoolean("view_animations", true));
        }
    }

    public static void e() {
        w21 w21Var = x;
        if (w21Var != null) {
            w21Var.b();
        }
    }

    public static w21 f(FrameLayout frameLayout, a21 a21Var, int i) {
        if (frameLayout == null) {
            return new w21();
        }
        return new w21(null, frameLayout, a21Var, i);
    }

    public static w21 g(e eVar, a21 a21Var, int i) {
        if (eVar == null) {
            return new w21();
        }
        if (eVar instanceof cv1) {
            rl4 rl4Var = a21.IN_OUT_OFFSET_Y;
            a21Var.e(-2, 1);
        } else if (eVar instanceof dk3) {
            rl4 rl4Var2 = a21.IN_OUT_OFFSET_Y;
            a21Var.e(-1, 0);
        }
        return new w21(eVar, eVar.getBulletinLayoutContainer(), a21Var, i);
    }

    public static void h(FrameLayout frameLayout) {
        if (frameLayout != null) {
            frameLayout.setTag(2131296353, null);
        }
    }

    public final void b() {
        c(0L, ce7.e1().getBoolean("view_animations", true));
    }

    public final void c(long j, boolean z) {
        a21 a21Var = this.e;
        if (a21Var != null && this.m) {
            this.m = false;
            if (x == this) {
                x = null;
            }
            WeakHashMap weakHashMap = zjc.a;
            if (a21Var.isLaidOut() || this.u) {
                a21Var.removeCallbacks(this.i);
                if (z) {
                    a21Var.transitionRunningExit = true;
                    a21Var.delegate = this.q;
                    a21Var.invalidate();
                    if (j >= 0 && !this.l) {
                        ?? obj = new Object();
                        obj.a = j;
                        this.r = obj;
                    } else if (a21Var != null && this.r == null) {
                        this.r = a21Var.createTransition();
                    }
                    z11 z11Var = this.r;
                    Objects.requireNonNull(a21Var);
                    z11Var.q(a21Var, new k11(a21Var, (byte) 0), new l11(this, (byte) 0), new gw(this, (byte) 2));
                    return;
                }
            }
            s11 s11Var = this.q;
            if (s11Var != null && !a21Var.top) {
                s11Var.b(0.0f);
                this.q.c(this);
            }
            a21Var.onExitTransitionStart();
            a21Var.onExitTransitionEnd();
            a21Var.onHide();
            if (this.h != null) {
                gl.d3(new l11(this, (byte) 1));
            }
            a21Var.onDetach();
            Runnable runnable = this.w;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void i(boolean z) {
        boolean z2;
        a21 a21Var;
        if (z && this.o) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.n != z2 && (a21Var = this.e) != null) {
            this.n = z2;
            Runnable runnable = this.i;
            if (z2) {
                int i = this.j;
                if (i >= 0) {
                    a21Var.postDelayed(runnable, i);
                    return;
                }
                return;
            }
            a21Var.removeCallbacks(runnable);
        }
    }

    public w21 j() {
        k(false);
        return this;
    }

    public final void k(final boolean z) {
        FrameLayout frameLayout;
        if (!this.m && (frameLayout = this.h) != 0) {
            this.m = true;
            a21 a21Var = this.e;
            a21Var.setTop(z);
            CharSequence accessibilityText = a21Var.getAccessibilityText();
            if (accessibilityText != null) {
                gl.h2(accessibilityText);
            }
            ViewParent parent = a21Var.getParent();
            m11 m11Var = this.f;
            if (parent == m11Var) {
                w21 w21Var = x;
                if (w21Var != null) {
                    w21Var.b();
                }
                x = this;
                a21Var.onAttach(this);
                ?? r2 = new View.OnLayoutChangeListener() {
                    @Override
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        int i9;
                        w21 w21Var2 = w21.this;
                        s11 s11Var = w21Var2.q;
                        if ((s11Var == null || s11Var.a()) && !z) {
                            s11 s11Var2 = w21Var2.q;
                            if (s11Var2 != null) {
                                i9 = s11Var2.e(w21Var2.a);
                            } else {
                                i9 = 0;
                            }
                            int i10 = w21Var2.p;
                            if (i10 != i9) {
                                hsa hsaVar = w21Var2.d;
                                if (hsaVar != null && hsaVar.f) {
                                    hsaVar.m.i = i9;
                                } else {
                                    hsa hsaVar2 = new hsa(new tl4(i10));
                                    isa isaVar = new isa();
                                    isaVar.i = i9;
                                    isaVar.b(900.0f);
                                    isaVar.a(1.0f);
                                    hsaVar2.m = isaVar;
                                    w21Var2.d = hsaVar2;
                                    hsaVar2.b(new h10(w21Var2, (byte) 1));
                                    w21Var2.d.a(new iw0(w21Var2, (byte) 1));
                                }
                                w21Var2.d.h();
                            }
                        }
                    }
                };
                this.c = r2;
                frameLayout.addOnLayoutChangeListener(r2);
                a21Var.addOnLayoutChangeListener(new n11(this, z));
                if (!this.u) {
                    a21Var.addOnAttachStateChangeListener(new wc(this, (byte) 4));
                }
                frameLayout.addView(m11Var);
                return;
            }
            wtb.i("Layout has incorrect parent");
        }
    }

    public final void l() {
        a21 a21Var = this.e;
        if (a21Var != null) {
            a21Var.updatePosition();
        }
    }

    public w21() {
        this.i = new l11(this, (byte) 2);
        this.o = true;
        this.s = true;
        this.v = true;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
    }
}
