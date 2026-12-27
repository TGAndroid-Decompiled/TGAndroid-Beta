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
public final class x9b extends rf7 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public ag7 H;
    public ViewTreeObserver I;
    public boolean J;
    public boolean K;
    public int L;
    public boolean N;
    public final Context b;
    public final hf7 c;
    public final ef7 d;
    public final boolean e;
    public final int f;
    public final int h;
    public final zf7 n;
    public sf7 w;
    public View x;
    public View y;
    public final tr r = new tr(this, (byte) 6);
    public final ke s = new ke(this, (byte) 19);
    public int M = 0;

    public x9b(Context context, hf7 hf7Var, View view, int i, boolean z) {
        this.b = context;
        this.c = hf7Var;
        this.e = z;
        this.d = new ef7(hf7Var, LayoutInflater.from(context), z, 2131492883);
        this.h = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.x = view;
        this.n = new sk6(context, null, i);
        hf7Var.b(this, context);
    }

    @Override
    public final boolean a() {
        if (!this.J && this.n.S.isShowing()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean b(byb bybVar) {
        boolean z;
        if (bybVar.hasVisibleItems()) {
            uf7 uf7Var = new uf7(this.b, bybVar, this.y, this.e, this.h, 0);
            ag7 ag7Var = this.H;
            uf7Var.h = ag7Var;
            rf7 rf7Var = uf7Var.i;
            if (rf7Var != null) {
                rf7Var.h(ag7Var);
            }
            int size = bybVar.f.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    MenuItem item = bybVar.getItem(i);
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
            uf7Var.g = z;
            rf7 rf7Var2 = uf7Var.i;
            if (rf7Var2 != null) {
                rf7Var2.o(z);
            }
            uf7Var.j = this.w;
            this.w = null;
            this.c.c(false);
            zf7 zf7Var = this.n;
            int i2 = zf7Var.f;
            int n = zf7Var.n();
            int i3 = this.M;
            View view = this.x;
            WeakHashMap weakHashMap = sne.a;
            if ((Gravity.getAbsoluteGravity(i3, view.getLayoutDirection()) & 7) == 5) {
                i2 += this.x.getWidth();
            }
            if (!uf7Var.b()) {
                if (uf7Var.e != null) {
                    uf7Var.d(i2, n, true, true);
                }
            }
            ag7 ag7Var2 = this.H;
            if (ag7Var2 != null) {
                ag7Var2.C0(bybVar);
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
    public final ly3 d() {
        return this.n.c;
    }

    @Override
    public final void dismiss() {
        if (a()) {
            this.n.dismiss();
        }
    }

    @Override
    public final void e(hf7 hf7Var, boolean z) {
        if (hf7Var == this.c) {
            dismiss();
            ag7 ag7Var = this.H;
            if (ag7Var != null) {
                ag7Var.e(hf7Var, z);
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
        if (!this.J && (view = this.x) != null) {
            this.y = view;
            zf7 zf7Var = this.n;
            mr mrVar = zf7Var.S;
            mr mrVar2 = zf7Var.S;
            mrVar.setOnDismissListener(this);
            zf7Var.J = this;
            zf7Var.R = true;
            mrVar2.setFocusable(true);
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
            zf7Var.I = view2;
            zf7Var.x = this.M;
            boolean z2 = this.K;
            Context context = this.b;
            ef7 ef7Var = this.d;
            if (!z2) {
                this.L = rf7.m(ef7Var, context, this.f);
                this.K = true;
            }
            zf7Var.q(this.L);
            mrVar2.setInputMethodMode(2);
            Rect rect2 = this.a;
            if (rect2 != null) {
                rect = new Rect(rect2);
            } else {
                rect = null;
            }
            zf7Var.Q = rect;
            zf7Var.f();
            ly3 ly3Var = zf7Var.c;
            ly3Var.setOnKeyListener(this);
            if (this.N) {
                hf7 hf7Var = this.c;
                if (hf7Var.m != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) ly3Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(16908310);
                    if (textView != null) {
                        textView.setText(hf7Var.m);
                    }
                    frameLayout.setEnabled(false);
                    ly3Var.addHeaderView(frameLayout, null, false);
                }
            }
            zf7Var.o(ef7Var);
            zf7Var.f();
            return;
        }
        dld.b("StandardMenuPopup cannot be used without an anchor");
    }

    @Override
    public final void h(ag7 ag7Var) {
        this.H = ag7Var;
    }

    @Override
    public final void j() {
        this.K = false;
        ef7 ef7Var = this.d;
        if (ef7Var != null) {
            ef7Var.notifyDataSetChanged();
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
        sf7 sf7Var = this.w;
        if (sf7Var != null) {
            sf7Var.onDismiss();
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
        this.w = (sf7) onDismissListener;
    }

    @Override
    public final void s(boolean z) {
        this.N = z;
    }

    @Override
    public final void t(int i) {
        this.n.k(i);
    }
}
