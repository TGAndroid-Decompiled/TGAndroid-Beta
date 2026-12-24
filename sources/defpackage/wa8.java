package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
public final class wa8 extends uw2 {
    public final byte d;

    public wa8(di6 di6Var, byte b) {
        this.d = b;
        this.a = Integer.MIN_VALUE;
        this.c = new Rect();
        this.b = di6Var;
    }

    @Override
    public final int a(View view) {
        int x;
        int i;
        switch (this.d) {
            case 0:
                x = gp9.x(view);
                i = ((ViewGroup.MarginLayoutParams) ((hp9) view.getLayoutParams())).rightMargin;
                break;
            default:
                x = gp9.v(view);
                i = ((ViewGroup.MarginLayoutParams) ((hp9) view.getLayoutParams())).bottomMargin;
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
                hp9 hp9Var = (hp9) view.getLayoutParams();
                Rect rect = ((hp9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) hp9Var).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) hp9Var).rightMargin;
                break;
            default:
                hp9 hp9Var2 = (hp9) view.getLayoutParams();
                Rect rect2 = ((hp9) view.getLayoutParams()).b;
                measuredWidth = view.getMeasuredHeight() + rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) hp9Var2).topMargin;
                i = ((ViewGroup.MarginLayoutParams) hp9Var2).bottomMargin;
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
                hp9 hp9Var = (hp9) view.getLayoutParams();
                Rect rect = ((hp9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) hp9Var).topMargin;
                i = ((ViewGroup.MarginLayoutParams) hp9Var).bottomMargin;
                break;
            default:
                hp9 hp9Var2 = (hp9) view.getLayoutParams();
                Rect rect2 = ((hp9) view.getLayoutParams()).b;
                measuredHeight = view.getMeasuredWidth() + rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) hp9Var2).leftMargin;
                i = ((ViewGroup.MarginLayoutParams) hp9Var2).rightMargin;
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
                w = gp9.w(view);
                i = ((ViewGroup.MarginLayoutParams) ((hp9) view.getLayoutParams())).leftMargin;
                break;
            default:
                w = gp9.y(view);
                i = ((ViewGroup.MarginLayoutParams) ((hp9) view.getLayoutParams())).topMargin;
                break;
        }
        return w - i;
    }

    @Override
    public final int e() {
        switch (this.d) {
            case 0:
                return ((di6) this.b).m;
            default:
                return ((di6) this.b).n;
        }
    }

    @Override
    public final int f() {
        int i;
        int D;
        switch (this.d) {
            case 0:
                di6 di6Var = (di6) this.b;
                i = di6Var.m;
                D = di6Var.D();
                break;
            default:
                di6 di6Var2 = (di6) this.b;
                i = di6Var2.n;
                D = di6Var2.B();
                break;
        }
        return i - D;
    }

    @Override
    public final int g() {
        switch (this.d) {
            case 0:
                return ((di6) this.b).D();
            default:
                return ((di6) this.b).B();
        }
    }

    @Override
    public final int h() {
        switch (this.d) {
            case 0:
                return ((di6) this.b).k;
            default:
                return ((di6) this.b).l;
        }
    }

    @Override
    public final int i() {
        switch (this.d) {
            case 0:
                return ((di6) this.b).l;
            default:
                return ((di6) this.b).k;
        }
    }

    @Override
    public final int j() {
        switch (this.d) {
            case 0:
                return ((di6) this.b).C();
            default:
                return ((di6) this.b).I();
        }
    }

    @Override
    public final int k() {
        switch (this.d) {
            case 0:
                di6 di6Var = (di6) this.b;
                return (di6Var.m - di6Var.C()) - di6Var.D();
            default:
                return ((di6) this.b).J();
        }
    }

    @Override
    public final int l(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((di6) this.b).K(view, rect);
                return rect.right;
            default:
                Rect rect2 = (Rect) this.c;
                ((di6) this.b).K(view, rect2);
                return rect2.bottom;
        }
    }

    @Override
    public final int m(View view) {
        switch (this.d) {
            case 0:
                Rect rect = (Rect) this.c;
                ((di6) this.b).K(view, rect);
                return rect.left;
            default:
                Rect rect2 = (Rect) this.c;
                ((di6) this.b).K(view, rect2);
                return rect2.top;
        }
    }

    @Override
    public final void p(int i) {
        int i2 = 0;
        switch (this.d) {
            case 0:
                RecyclerView recyclerView = ((di6) this.b).b;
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
                RecyclerView recyclerView2 = ((di6) this.b).b;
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
