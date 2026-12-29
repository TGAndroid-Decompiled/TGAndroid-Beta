package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.util.ArrayList;
import java.util.WeakHashMap;
public final class we1 extends z97 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View H;
    public View I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public boolean P;
    public ia7 Q;
    public ViewTreeObserver R;
    public aa7 S;
    public boolean T;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final gr r = new gr(this, (byte) 2);
    public final ge s = new ge(this, (byte) 5);
    public final kq6 w = new kq6(this, (byte) 13);
    public int x = 0;
    public int y = 0;
    public boolean O = false;

    public we1(Context context, View view, int i, boolean z) {
        this.b = context;
        this.H = view;
        this.d = i;
        this.e = z;
        WeakHashMap weakHashMap = cif.a;
        this.J = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131165207));
        this.f = new Handler();
    }

    @Override
    public final boolean a() {
        ArrayList arrayList = this.n;
        if (arrayList.size() <= 0 || !((ve1) arrayList.get(0)).a.S.isShowing()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean b(nob nobVar) {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ve1 ve1Var = (ve1) obj;
            if (nobVar == ve1Var.b) {
                ve1Var.a.c.requestFocus();
                return true;
            }
        }
        if (!nobVar.hasVisibleItems()) {
            return false;
        }
        l(nobVar);
        ia7 ia7Var = this.Q;
        if (ia7Var != null) {
            ia7Var.z0(nobVar);
        }
        return true;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void dismiss() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        if (size > 0) {
            ve1[] ve1VarArr = (ve1[]) arrayList.toArray(new ve1[size]);
            for (int i = size - 1; i >= 0; i--) {
                ve1 ve1Var = ve1VarArr[i];
                if (ve1Var.a.S.isShowing()) {
                    ve1Var.a.dismiss();
                }
            }
        }
    }

    @Override
    public final void e(p97 p97Var, boolean z) {
        int i;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (p97Var == ((ve1) arrayList.get(i2)).b) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            int i3 = i2 + 1;
            if (i3 < arrayList.size()) {
                ((ve1) arrayList.get(i3)).b.c(false);
            }
            ve1 ve1Var = (ve1) arrayList.remove(i2);
            p97 p97Var2 = ve1Var.b;
            ha7 ha7Var = ve1Var.a;
            zq zqVar = ha7Var.S;
            p97Var2.r(this);
            if (this.T) {
                da7.b(zqVar, null);
                zqVar.setAnimationStyle(0);
            }
            ha7Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.J = ((ve1) arrayList.get(size2 - 1)).c;
            } else {
                View view = this.H;
                WeakHashMap weakHashMap = cif.a;
                if (view.getLayoutDirection() == 1) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.J = i;
            }
            if (size2 == 0) {
                dismiss();
                ia7 ia7Var = this.Q;
                if (ia7Var != null) {
                    ia7Var.e(p97Var, true);
                }
                ViewTreeObserver viewTreeObserver = this.R;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.R.removeGlobalOnLayoutListener(this.r);
                    }
                    this.R = null;
                }
                this.I.removeOnAttachStateChangeListener(this.s);
                this.S.onDismiss();
            } else if (z) {
                ((ve1) arrayList.get(0)).b.c(false);
            }
        }
    }

    @Override
    public final lv3 f() {
        ArrayList arrayList = this.n;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((ve1) h50.g(1, arrayList)).a.c;
    }

    @Override
    public final void g() {
        if (!a()) {
            ArrayList arrayList = this.h;
            int size = arrayList.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u((p97) obj);
            }
            arrayList.clear();
            View view = this.H;
            this.I = view;
            if (view != null) {
                if (this.R == null) {
                    z = true;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.R = viewTreeObserver;
                if (z) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.r);
                }
                this.I.addOnAttachStateChangeListener(this.s);
            }
        }
    }

    @Override
    public final void h(ia7 ia7Var) {
        this.Q = ia7Var;
    }

    @Override
    public final void j() {
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((ve1) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((m97) adapter).notifyDataSetChanged();
        }
    }

    @Override
    public final void l(p97 p97Var) {
        p97Var.b(this, this.b);
        if (a()) {
            u(p97Var);
        } else {
            this.h.add(p97Var);
        }
    }

    @Override
    public final void n(View view) {
        if (this.H != view) {
            this.H = view;
            int i = this.x;
            WeakHashMap weakHashMap = cif.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override
    public final void o(boolean z) {
        this.O = z;
    }

    @Override
    public final void onDismiss() {
        ve1 ve1Var;
        ArrayList arrayList = this.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                ve1Var = (ve1) arrayList.get(i);
                if (!ve1Var.a.S.isShowing()) {
                    break;
                }
                i++;
            } else {
                ve1Var = null;
                break;
            }
        }
        if (ve1Var != null) {
            ve1Var.b.c(false);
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
        if (this.x != i) {
            this.x = i;
            View view = this.H;
            WeakHashMap weakHashMap = cif.a;
            this.y = Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
        }
    }

    @Override
    public final void q(int i) {
        this.K = true;
        this.M = i;
    }

    @Override
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.S = (aa7) onDismissListener;
    }

    @Override
    public final void s(boolean z) {
        this.P = z;
    }

    @Override
    public final void t(int i) {
        this.L = true;
        this.N = i;
    }

    public final void u(defpackage.p97 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we1.u(p97):void");
    }
}
