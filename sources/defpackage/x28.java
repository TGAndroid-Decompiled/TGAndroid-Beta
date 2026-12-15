package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public final class x28 extends lu2 {
    public final byte d;

    public x28(qb6 qb6Var, byte b) {
        this.d = b;
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = qb6Var;
    }

    @Override
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                x = sg9.x(view);
                i = ((ViewGroup.MarginLayoutParams) ((tg9) view.getLayoutParams())).rightMargin;
                break;
            default:
                x = sg9.v(view);
                i = ((ViewGroup.MarginLayoutParams) ((tg9) view.getLayoutParams())).bottomMargin;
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
                tg9 tg9Var = (tg9) view.getLayoutParams();
                Rect rect = ((tg9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) tg9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) tg9Var).rightMargin;
                break;
            default:
                tg9 tg9Var2 = (tg9) view.getLayoutParams();
                Rect rect2 = ((tg9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) tg9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) tg9Var2).bottomMargin;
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
                tg9 tg9Var = (tg9) view.getLayoutParams();
                Rect rect = ((tg9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) tg9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) tg9Var).bottomMargin;
                break;
            default:
                tg9 tg9Var2 = (tg9) view.getLayoutParams();
                Rect rect2 = ((tg9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) tg9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) tg9Var2).rightMargin;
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
                w = sg9.w(view);
                i = ((ViewGroup.MarginLayoutParams) ((tg9) view.getLayoutParams())).leftMargin;
                break;
            default:
                w = sg9.y(view);
                i = ((ViewGroup.MarginLayoutParams) ((tg9) view.getLayoutParams())).topMargin;
                break;
        }
        return w - i;
    }

    @Override
    public final int e() {
        switch (this.d) {
            case 0:
                return ((qb6) this.b).m;
            default:
                return ((qb6) this.b).n;
        }
    }

    @Override
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                qb6 qb6Var = (qb6) this.b;
                i = qb6Var.m;
                D = qb6Var.D();
                break;
            default:
                qb6 qb6Var2 = (qb6) this.b;
                i = qb6Var2.n;
                D = qb6Var2.B();
                break;
        }
        return i - D;
    }

    @Override
    public final int g() {
        switch (this.d) {
            case 0:
                return ((qb6) this.b).D();
            default:
                return ((qb6) this.b).B();
        }
    }

    @Override
    public final int h() {
        switch (this.d) {
            case 0:
                return ((qb6) this.b).k;
            default:
                return ((qb6) this.b).l;
        }
    }

    @Override
    public final int i() {
        switch (this.d) {
            case 0:
                return ((qb6) this.b).l;
            default:
                return ((qb6) this.b).k;
        }
    }

    @Override
    public final int j() {
        switch (this.d) {
            case 0:
                return ((qb6) this.b).C();
            default:
                return ((qb6) this.b).I();
        }
    }

    @Override
    public final int k() {
        switch (this.d) {
            case 0:
                qb6 qb6Var = (qb6) this.b;
                return (qb6Var.m - qb6Var.C()) - qb6Var.D();
            default:
                return ((qb6) this.b).J();
        }
    }

    @Override
    public final int l(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((qb6) this.b).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) this.c;
                ((qb6) this.b).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override
    public final int m(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((qb6) this.b).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) this.c;
                ((qb6) this.b).K(view, rect2);
                return rect2.top;
        }
    }

    @Override
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((qb6) this.b).b;
                if (recyclerView != null) {
                    int K = recyclerView.e.K();
                    while (i2 < K) {
                        recyclerView.e.J(i2).offsetLeftAndRight(i);
                        i2++;
                    }
                    return;
                }
                return;
            default:
                RecyclerView recyclerView2 = ((qb6) this.b).b;
                if (recyclerView2 != null) {
                    int K2 = recyclerView2.e.K();
                    while (i2 < K2) {
                        recyclerView2.e.J(i2).offsetTopAndBottom(i);
                        i2++;
                    }
                    return;
                }
                return;
        }
    }
}
