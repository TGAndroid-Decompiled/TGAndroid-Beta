package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public final class y18 extends au2 {
    public final byte d;

    public y18(ra6 ra6Var, byte b) {
        this.d = b;
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = ra6Var;
    }

    @Override
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                x = tf9.x(view);
                i = ((ViewGroup.MarginLayoutParams) ((uf9) view.getLayoutParams())).rightMargin;
                break;
            default:
                x = tf9.v(view);
                i = ((ViewGroup.MarginLayoutParams) ((uf9) view.getLayoutParams())).bottomMargin;
                break;
        }
        return x + i;
    }

    @Override
    public final int b(View view) {
        int measuredWidth;
        int i;
        switch (this.d) {
            case 0:
                uf9 uf9Var = (uf9) view.getLayoutParams();
                Rect rect = ((uf9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) uf9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) uf9Var).rightMargin;
                break;
            default:
                uf9 uf9Var2 = (uf9) view.getLayoutParams();
                Rect rect2 = ((uf9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) uf9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) uf9Var2).bottomMargin;
                break;
        }
        return measuredWidth + i;
    }

    @Override
    public final int c(View view) {
        int measuredHeight;
        int i;
        switch (this.d) {
            case 0:
                uf9 uf9Var = (uf9) view.getLayoutParams();
                Rect rect = ((uf9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) uf9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) uf9Var).bottomMargin;
                break;
            default:
                uf9 uf9Var2 = (uf9) view.getLayoutParams();
                Rect rect2 = ((uf9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) uf9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) uf9Var2).rightMargin;
                break;
        }
        return measuredHeight + i;
    }

    @Override
    public final int d(View view) {
        int w;
        int i;
        switch (this.d) {
            case 0:
                w = tf9.w(view);
                i = ((ViewGroup.MarginLayoutParams) ((uf9) view.getLayoutParams())).leftMargin;
                break;
            default:
                w = tf9.y(view);
                i = ((ViewGroup.MarginLayoutParams) ((uf9) view.getLayoutParams())).topMargin;
                break;
        }
        return w - i;
    }

    @Override
    public final int e() {
        switch (this.d) {
            case 0:
                return ((ra6) this.b).m;
            default:
                return ((ra6) this.b).n;
        }
    }

    @Override
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                ra6 ra6Var = (ra6) this.b;
                i = ra6Var.m;
                D = ra6Var.D();
                break;
            default:
                ra6 ra6Var2 = (ra6) this.b;
                i = ra6Var2.n;
                D = ra6Var2.B();
                break;
        }
        return i - D;
    }

    @Override
    public final int g() {
        switch (this.d) {
            case 0:
                return ((ra6) this.b).D();
            default:
                return ((ra6) this.b).B();
        }
    }

    @Override
    public final int h() {
        switch (this.d) {
            case 0:
                return ((ra6) this.b).k;
            default:
                return ((ra6) this.b).l;
        }
    }

    @Override
    public final int i() {
        switch (this.d) {
            case 0:
                return ((ra6) this.b).l;
            default:
                return ((ra6) this.b).k;
        }
    }

    @Override
    public final int j() {
        switch (this.d) {
            case 0:
                return ((ra6) this.b).C();
            default:
                return ((ra6) this.b).I();
        }
    }

    @Override
    public final int k() {
        switch (this.d) {
            case 0:
                ra6 ra6Var = (ra6) this.b;
                return (ra6Var.m - ra6Var.C()) - ra6Var.D();
            default:
                return ((ra6) this.b).J();
        }
    }

    @Override
    public final int l(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((ra6) this.b).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) this.c;
                ((ra6) this.b).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override
    public final int m(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((ra6) this.b).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) this.c;
                ((ra6) this.b).K(view, rect2);
                return rect2.top;
        }
    }

    @Override
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((ra6) this.b).b;
                if (recyclerView != null) {
                    int O = recyclerView.e.O();
                    while (i2 < O) {
                        recyclerView.e.N(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    return;
                }
                return;
            default:
                RecyclerView recyclerView2 = ((ra6) this.b).b;
                if (recyclerView2 != null) {
                    int O2 = recyclerView2.e.O();
                    while (i2 < O2) {
                        recyclerView2.e.N(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    return;
                }
                return;
        }
    }
}
