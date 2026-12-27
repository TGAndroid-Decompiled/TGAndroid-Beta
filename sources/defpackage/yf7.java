package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class yf7 extends ly3 {
    public final byte H;
    public kf7 I;
    public lf7 J;
    public final byte y;

    public yf7(Context context, boolean z) {
        super(context, z);
        if (1 == xf7.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.H = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.H = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        ef7 ef7Var;
        int i;
        lf7 lf7Var;
        int pointToPosition;
        int i2;
        if (this.I != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                ef7Var = (ef7) headerViewListAdapter.getWrappedAdapter();
            } else {
                ef7Var = (ef7) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < ef7Var.getCount()) {
                lf7Var = ef7Var.getItem(i2);
            } else {
                lf7Var = null;
            }
            lf7 lf7Var2 = this.J;
            if (lf7Var2 != lf7Var) {
                hf7 hf7Var = ef7Var.a;
                if (lf7Var2 != null) {
                    this.I.j(hf7Var, lf7Var2);
                }
                this.J = lf7Var;
                if (lf7Var != null) {
                    this.I.t(hf7Var, lf7Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ef7 ef7Var;
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null) {
            if (i == this.y) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            } else if (i == this.H) {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    ef7Var = (ef7) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    ef7Var = (ef7) adapter;
                }
                ef7Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(kf7 kf7Var) {
        this.I = kf7Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
