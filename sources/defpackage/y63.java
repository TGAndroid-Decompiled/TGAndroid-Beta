package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class y63 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public w63 e;
    public x63 f;
    public z63 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                w63 w63Var = this.e;
                if (w63Var != null) {
                    cursor2.unregisterContentObserver(w63Var);
                }
                x63 x63Var = this.f;
                if (x63Var != null) {
                    cursor2.unregisterDataSetObserver(x63Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                w63 w63Var2 = this.e;
                if (w63Var2 != null) {
                    cursor.registerContentObserver(w63Var2);
                }
                x63 x63Var2 = this.f;
                if (x63Var2 != null) {
                    cursor.registerDataSetObserver(x63Var2);
                }
                this.d = cursor.getColumnIndexOrThrow("_id");
                this.a = true;
                notifyDataSetChanged();
            } else {
                this.d = -1;
                this.a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    @Override
    public final int getCount() {
        Cursor cursor;
        if (this.a && (cursor = this.c) != null) {
            return cursor.getCount();
        }
        return 0;
    }

    @Override
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (this.a) {
            this.c.moveToPosition(i);
            if (view == null) {
                xmb xmbVar = (xmb) this;
                view = xmbVar.s.inflate(xmbVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        z63 z63Var = this.h;
        if (z63Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return z63Var;
    }

    @Override
    public final Object getItem(int i) {
        Cursor cursor;
        if (this.a && (cursor = this.c) != null) {
            cursor.moveToPosition(i);
            return this.c;
        }
        return null;
    }

    @Override
    public final long getItemId(int i) {
        Cursor cursor;
        if (!this.a || (cursor = this.c) == null || !cursor.moveToPosition(i)) {
            return 0L;
        }
        return this.c.getLong(this.d);
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (this.a) {
            if (this.c.moveToPosition(i)) {
                if (view == null) {
                    xmb xmbVar = (xmb) this;
                    view = xmbVar.s.inflate(xmbVar.n, viewGroup, false);
                    view.setTag(new wmb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(xmbVar.F);
                }
                a(view, this.c);
                return view;
            }
            fpb.c(to9.k(i, "couldn't move cursor to position "));
            return null;
        }
        fpb.c("this should only be called when the cursor is valid");
        return null;
    }
}
