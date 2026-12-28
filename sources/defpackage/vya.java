package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.WeakHashMap;
public final class vya extends t87 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public c97 H;
    public ViewTreeObserver I;
    public boolean J;
    public boolean K;
    public int L;
    public boolean N;
    public final Context b;
    public final j87 c;
    public final g87 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final b97 n;
    public u87 w;
    public View x;
    public View y;
    public final gr r = new gr(this, (byte) 6);
    public final ge s = new ge(this, (byte) 19);
    public int M = 0;

    public vya(Context context, j87 j87Var, View view, int i, boolean z) {
        this.b = context;
        this.c = j87Var;
        this.e = z;
        this.d = new g87(j87Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new ne6(context, null, i);
        j87Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.J && this.n.S.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(fmb fmbVar) {
        boolean z;
        if (fmbVar.hasVisibleItems()) {
            w87 w87Var = new w87(this.b, fmbVar, this.y, this.e, this.h, 0);
            c97 c97Var = this.H;
            w87Var.h = c97Var;
            t87 t87Var = w87Var.i;
            if (t87Var != null) {
                t87Var.h(c97Var);
            }
            int size = fmbVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = fmbVar.getItem(i);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i++;
                } else {
                    z = false;
                    break;
                }
            }
            w87Var.g = z;
            t87 t87Var2 = w87Var.i;
            if (t87Var2 != null) {
                t87Var2.o(z);
            }
            w87Var.j = this.w;
            this.w = null;
            this.c.c(false);
            b97 b97Var = this.n;
            int i2 = b97Var.f;
            int o = b97Var.o();
            int i3 = this.M;
            View view = this.x;
            WeakHashMap weakHashMap = fef.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!w87Var.b()) {
                if (w87Var.e != null) {
                    w87Var.d(i2, o, true, true);
                }
            }
            c97 c97Var2 = this.H;
            if (c97Var2 != null) {
                c97Var2.A0(fmbVar);
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override
    public final void e(j87 j87Var, boolean z) {
        if (j87Var == this.c) {
            dismiss();
            c97 c97Var = this.H;
            if (c97Var != null) {
                c97Var.e(j87Var, z);
            }
        }
    }

    @Override
    public final kv3 f() {
        return this.n.c;
    }

    @Override
    public final void g() {
        View view;
        boolean z;
        Rect rect;
        if (a()) {
            return;
        }
        if (!this.J && (view = this.x) != null) {
            this.y = view;
            b97 b97Var = this.n;
            zq zqVar = b97Var.S;
            zq zqVar2 = b97Var.S;
            zqVar.setOnDismissListener(this);
            b97Var.J = this;
            b97Var.R = true;
            zqVar2.setFocusable(true);
            View view2 = this.y;
            if (this.I == null) {
                z = true;
            } else {
                z = false;
            }
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            this.I = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.r);
            }
            view2.addOnAttachStateChangeListener(this.s);
            b97Var.I = view2;
            b97Var.x = this.M;
            boolean z2 = this.K;
            Context context = this.b;
            g87 g87Var = this.d;
            if (!z2) {
                this.L = t87.m(g87Var, context, this.f);
                this.K = true;
            }
            b97Var.r(this.L);
            zqVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            b97Var.Q = rect;
            b97Var.g();
            kv3 kv3Var = b97Var.c;
            kv3Var.setOnKeyListener(this);
            if (this.N) {
                j87 j87Var = this.c;
                if (j87Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) kv3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(j87Var.m);
                    }
                    frameLayout.setEnabled(false);
                    kv3Var.addHeaderView(frameLayout, null, false);
                }
            }
            b97Var.p(g87Var);
            b97Var.g();
            return;
        }
        vce.b("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void h(c97 c97Var) {
        this.H = c97Var;
    }

    @Override
    public final void j() {
        this.K = false;
        g87 g87Var = this.d;
        if (g87Var != null) {
            g87Var.notifyDataSetChanged();
        }
    }

    @Override
    public final void n(View view) {
        this.x = view;
    }

    @Override
    public final void o(boolean z) {
        this.d.c = z;
    }

    @Override
    public final void onDismiss() {
        this.J = true;
        this.c.c(true);
        ViewTreeObserver viewTreeObserver = this.I;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.I = this.y.getViewTreeObserver();
            }
            this.I.removeGlobalOnLayoutListener(this.r);
            this.I = null;
        }
        this.y.removeOnAttachStateChangeListener(this.s);
        u87 u87Var = this.w;
        if (u87Var != null) {
            u87Var.onDismiss();
        }
    }

    @Override
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override
    public final void p(int i) {
        this.M = i;
    }

    @Override
    public final void q(int i) {
        this.n.f = i;
    }

    @Override
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (u87) onDismissListener;
    }

    @Override
    public final void s(boolean z) {
        this.N = z;
    }

    @Override
    public final void t(int i) {
        this.n.l(i);
    }
}
