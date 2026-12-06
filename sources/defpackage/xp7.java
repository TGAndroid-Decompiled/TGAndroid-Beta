package defpackage;

import android.content.Context;
import android.view.View;
public abstract class xp7 extends kua implements vp7, View.OnLayoutChangeListener {
    public final n79 T;
    public View U;
    public wp7 V;
    public oy0 W;
    public int a0;
    public boolean b0;

    public xp7(Context context) {
        super(context, null);
        this.T = new n79((byte) 3);
    }

    public final void R() {
        View view = this.U;
        if (view != null && this.V != null) {
            this.a0 = (view.getMeasuredHeight() - this.U.getPaddingBottom()) - this.V.getMeasuredHeight();
        }
    }

    @Override
    public final void k(int i, View view) {
        this.T.b = 0;
        oy0 oy0Var = this.W;
        if (oy0Var != null) {
            oy0Var.onStopNestedScroll(view);
        }
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        wp7 wp7Var;
        if (view == this.U && (wp7Var = this.V) != null && ((a91) wp7Var).getListView() != null) {
            ce9 listView = ((a91) this.V).getListView();
            if (this.V.getTop() == this.a0) {
                iArr[1] = i4;
                listView.scrollBy(0, i4);
            }
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if (view.isAttachedToWindow() && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b0 = true;
        wp7 wp7Var = this.V;
        if (wp7Var != null) {
            wp7Var.addOnLayoutChangeListener(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b0 = false;
        wp7 wp7Var = this.V;
        if (wp7Var != null) {
            wp7Var.removeOnLayoutChangeListener(this);
        }
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        R();
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        R();
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.T.b = i;
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        wp7 wp7Var;
        int max;
        if (view == this.U && (wp7Var = this.V) != null && ((a91) wp7Var).getListView() != null) {
            int top = this.V.getTop();
            if (i2 < 0) {
                if (top <= this.a0) {
                    ce9 listView = ((a91) this.V).getListView();
                    int K0 = ((l96) listView.getLayoutManager()).K0();
                    int i4 = -1;
                    if (K0 != -1) {
                        ef9 L = listView.L(K0);
                        if (L != null) {
                            i4 = L.a.getTop();
                        }
                        int paddingTop = listView.getPaddingTop();
                        if (i4 != paddingTop || K0 != 0) {
                            if (K0 != 0) {
                                max = i2;
                            } else {
                                max = Math.max(i2, i4 - paddingTop);
                            }
                            iArr[1] = max;
                            listView.scrollBy(0, i2);
                            return;
                        }
                        return;
                    }
                    return;
                } else if (this.W != null && !this.U.canScrollVertically(i2)) {
                    this.W.onNestedScroll(view, 0, 0, i, i2);
                    return;
                } else {
                    return;
                }
            }
            oy0 oy0Var = this.W;
            if (oy0Var != null) {
                oy0Var.onNestedPreScroll(view, i, i2, iArr);
            }
        }
    }

    public void setBottomSheetContainerView(oy0 oy0Var) {
        this.W = oy0Var;
    }

    public void setChildLayout(wp7 wp7Var) {
        if (this.V != wp7Var) {
            this.V = wp7Var;
            if (this.b0 && wp7Var != null) {
                a91 a91Var = (a91) wp7Var;
                if (a91Var.getListView() != null) {
                    a91Var.getListView().addOnLayoutChangeListener(this);
                }
            }
        }
        R();
    }

    public void setTargetListView(View view) {
        this.U = view;
        R();
    }

    @Override
    public final void onStopNestedScroll(View view) {
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
