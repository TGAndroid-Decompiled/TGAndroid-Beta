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
public final class yta extends z57 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public i67 H;
    public ViewTreeObserver I;
    public boolean J;
    public boolean K;
    public int L;
    public boolean N;
    public final Context b;
    public final p57 c;
    public final m57 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final h67 n;
    public a67 w;
    public View x;
    public View y;
    public final ir r = new ir(this, (byte) 6);
    public final ie s = new ie(this, (byte) 19);
    public int M = 0;

    public yta(Context context, p57 p57Var, View view, int i, boolean z) {
        this.b = context;
        this.c = p57Var;
        this.e = z;
        this.d = new m57(p57Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new db6(context, null, i);
        p57Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.J && this.n.S.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(chb chbVar) {
        boolean z;
        if (chbVar.hasVisibleItems()) {
            c67 c67Var = new c67(this.b, chbVar, this.y, this.e, this.h, 0);
            i67 i67Var = this.H;
            c67Var.h = i67Var;
            z57 z57Var = c67Var.i;
            if (z57Var != null) {
                z57Var.h(i67Var);
            }
            int size = chbVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = chbVar.getItem(i);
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
            c67Var.g = z;
            z57 z57Var2 = c67Var.i;
            if (z57Var2 != null) {
                z57Var2.o(z);
            }
            c67Var.j = this.w;
            this.w = null;
            this.c.c(false);
            h67 h67Var = this.n;
            int i2 = h67Var.f;
            int o = h67Var.o();
            int i3 = this.M;
            View view = this.x;
            WeakHashMap weakHashMap = fqf.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!c67Var.b()) {
                if (c67Var.e != null) {
                    c67Var.d(i2, o, true, true);
                }
            }
            i67 i67Var2 = this.H;
            if (i67Var2 != null) {
                i67Var2.l0(chbVar);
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
    public final void d(p57 p57Var, boolean z) {
        if (p57Var == this.c) {
            dismiss();
            i67 i67Var = this.H;
            if (i67Var != null) {
                i67Var.d(p57Var, z);
            }
        }
    }

    @Override
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override
    public final void e() {
        View view;
        boolean z;
        Rect rect;
        if (a()) {
            return;
        }
        if (!this.J && (view = this.x) != null) {
            this.y = view;
            h67 h67Var = this.n;
            br brVar = h67Var.S;
            br brVar2 = h67Var.S;
            brVar.setOnDismissListener(this);
            h67Var.J = this;
            h67Var.R = true;
            brVar2.setFocusable(true);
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
            h67Var.I = view2;
            h67Var.x = this.M;
            boolean z2 = this.K;
            Context context = this.b;
            m57 m57Var = this.d;
            if (!z2) {
                this.L = z57.m(m57Var, context, this.f);
                this.K = true;
            }
            h67Var.r(this.L);
            brVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            h67Var.Q = rect;
            h67Var.e();
            vt3 vt3Var = h67Var.c;
            vt3Var.setOnKeyListener(this);
            if (this.N) {
                p57 p57Var = this.c;
                if (p57Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) vt3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(p57Var.m);
                    }
                    frameLayout.setEnabled(false);
                    vt3Var.addHeaderView(frameLayout, null, false);
                }
            }
            h67Var.p(m57Var);
            h67Var.e();
            return;
        }
        une.b("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final vt3 f() {
        return this.n.c;
    }

    @Override
    public final void h(i67 i67Var) {
        this.H = i67Var;
    }

    @Override
    public final void j() {
        this.K = false;
        m57 m57Var = this.d;
        if (m57Var != null) {
            m57Var.notifyDataSetChanged();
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
        a67 a67Var = this.w;
        if (a67Var != null) {
            a67Var.onDismiss();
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
        this.w = (a67) onDismissListener;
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
