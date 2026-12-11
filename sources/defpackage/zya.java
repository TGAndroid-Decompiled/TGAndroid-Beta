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
public final class zya extends w77 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public f87 E;
    public ViewTreeObserver F;
    public boolean G;
    public boolean H;
    public int I;
    public boolean K;
    public final Context b;
    public final m77 c;
    public final j77 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final e87 n;
    public x77 w;
    public View x;
    public View y;
    public final tq r = new tq(this, (byte) 6);
    public final hd s = new hd(this, (byte) 19);
    public int J = 0;

    public zya(Context context, m77 m77Var, View view, int i, boolean z) {
        this.b = context;
        this.c = m77Var;
        this.e = z;
        this.d = new j77(m77Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new kd6(context, null, i);
        m77Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.G && this.n.P.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(imb imbVar) {
        boolean z;
        if (imbVar.hasVisibleItems()) {
            z77 z77Var = new z77(this.b, imbVar, this.y, this.e, this.h, 0);
            f87 f87Var = this.E;
            z77Var.h = f87Var;
            w77 w77Var = z77Var.i;
            if (w77Var != null) {
                w77Var.h(f87Var);
            }
            int size = imbVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = imbVar.getItem(i);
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
            z77Var.g = z;
            w77 w77Var2 = z77Var.i;
            if (w77Var2 != null) {
                w77Var2.o(z);
            }
            z77Var.j = this.w;
            this.w = null;
            this.c.c(false);
            e87 e87Var = this.n;
            int i2 = e87Var.f;
            int n = e87Var.n();
            int i3 = this.J;
            View view = this.x;
            WeakHashMap weakHashMap = qpc.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!z77Var.b()) {
                if (z77Var.e != null) {
                    z77Var.d(i2, n, true, true);
                }
            }
            f87 f87Var2 = this.E;
            if (f87Var2 != null) {
                f87Var2.K(imbVar);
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
    public final eu3 d() {
        return this.n.c;
    }

    @Override
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override
    public final void e(m77 m77Var, boolean z) {
        if (m77Var == this.c) {
            dismiss();
            f87 f87Var = this.E;
            if (f87Var != null) {
                f87Var.e(m77Var, z);
            }
        }
    }

    @Override
    public final void f() {
        View view;
        boolean z;
        Rect rect;
        if (a()) {
            return;
        }
        if (!this.G && (view = this.x) != null) {
            this.y = view;
            e87 e87Var = this.n;
            mq mqVar = e87Var.P;
            mq mqVar2 = e87Var.P;
            mqVar.setOnDismissListener(this);
            e87Var.G = this;
            e87Var.O = true;
            mqVar2.setFocusable(true);
            View view2 = this.y;
            if (this.F == null) {
                z = true;
            } else {
                z = false;
            }
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            this.F = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.r);
            }
            view2.addOnAttachStateChangeListener(this.s);
            e87Var.F = view2;
            e87Var.x = this.J;
            boolean z2 = this.H;
            Context context = this.b;
            j77 j77Var = this.d;
            if (!z2) {
                this.I = w77.m(j77Var, context, this.f);
                this.H = true;
            }
            e87Var.r(this.I);
            mqVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            e87Var.N = rect;
            e87Var.f();
            eu3 eu3Var = e87Var.c;
            eu3Var.setOnKeyListener(this);
            if (this.K) {
                m77 m77Var = this.c;
                if (m77Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) eu3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(m77Var.m);
                    }
                    frameLayout.setEnabled(false);
                    eu3Var.addHeaderView(frameLayout, null, false);
                }
            }
            e87Var.o(j77Var);
            e87Var.f();
            return;
        }
        xpb.d("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void h(f87 f87Var) {
        this.E = f87Var;
    }

    @Override
    public final void j() {
        this.H = false;
        j77 j77Var = this.d;
        if (j77Var != null) {
            j77Var.notifyDataSetChanged();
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
        this.G = true;
        this.c.c(true);
        ViewTreeObserver viewTreeObserver = this.F;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.F = this.y.getViewTreeObserver();
            }
            this.F.removeGlobalOnLayoutListener(this.r);
            this.F = null;
        }
        this.y.removeOnAttachStateChangeListener(this.s);
        x77 x77Var = this.w;
        if (x77Var != null) {
            x77Var.onDismiss();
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
        this.J = i;
    }

    @Override
    public final void q(int i) {
        this.n.f = i;
    }

    @Override
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.w = (x77) onDismissListener;
    }

    @Override
    public final void s(boolean z) {
        this.K = z;
    }

    @Override
    public final void t(int i) {
        this.n.k(i);
    }
}
