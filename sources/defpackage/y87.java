package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
public final class y87 extends su3 {
    public final byte E;
    public k87 F;
    public l87 G;
    public final byte y;

    public y87(Context context, boolean z) {
        super(context, z);
        if (1 == x87.a(context.getResources().getConfiguration())) {
            this.y = (byte) 21;
            this.E = (byte) 22;
            return;
        }
        this.y = (byte) 22;
        this.E = (byte) 21;
    }

    @Override
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        e87 e87Var;
        int i;
        l87 l87Var;
        int pointToPosition;
        int i2;
        if (this.F != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                e87Var = (e87) headerViewListAdapter.getWrappedAdapter();
            } else {
                e87Var = (e87) adapter;
                i = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i2 = pointToPosition - i) >= 0 && i2 < e87Var.getCount()) {
                l87Var = e87Var.getItem(i2);
            } else {
                l87Var = null;
            }
            l87 l87Var2 = this.G;
            if (l87Var2 != l87Var) {
                h87 h87Var = e87Var.a;
                if (l87Var2 != null) {
                    this.F.j(h87Var, l87Var2);
                }
                this.G = l87Var;
                if (l87Var != null) {
                    this.F.t(h87Var, l87Var);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        e87 e87Var;
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null) {
            if (i == this.y) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            } else if (i == this.E) {
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    e87Var = (e87) ((HeaderViewListAdapter) adapter).getWrappedAdapter();
                } else {
                    e87Var = (e87) adapter;
                }
                e87Var.a.c(false);
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public void setHoverListener(k87 k87Var) {
        this.F = k87Var;
    }

    @Override
    public void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
