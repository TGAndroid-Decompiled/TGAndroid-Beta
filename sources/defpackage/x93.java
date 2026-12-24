package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
public abstract class x93 extends BaseAdapter implements Filterable {
    public boolean a;
    public boolean b;
    public Cursor c;
    public int d;
    public v93 e;
    public w93 f;
    public y93 h;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                v93 v93Var = this.e;
                if (v93Var != null) {
                    cursor2.unregisterContentObserver(v93Var);
                }
                w93 w93Var = this.f;
                if (w93Var != null) {
                    cursor2.unregisterDataSetObserver(w93Var);
                }
            }
            this.c = cursor;
            if (cursor != null) {
                v93 v93Var2 = this.e;
                if (v93Var2 != null) {
                    cursor.registerContentObserver(v93Var2);
                }
                w93 w93Var2 = this.f;
                if (w93Var2 != null) {
                    cursor.registerDataSetObserver(w93Var2);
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
                pzb pzbVar = (pzb) this;
                view = pzbVar.s.inflate(pzbVar.r, viewGroup, false);
            }
            a(view, this.c);
            return view;
        }
        return null;
    }

    @Override
    public final Filter getFilter() {
        y93 y93Var = this.h;
        if (y93Var == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.h = filter;
            return filter;
        }
        return y93Var;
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
                    pzb pzbVar = (pzb) this;
                    view = pzbVar.s.inflate(pzbVar.n, viewGroup, false);
                    view.setTag(new ozb(view));
                    ((ImageView) view.findViewById(2131296422)).setImageResource(pzbVar.I);
                }
                a(view, this.c);
                return view;
            }
            w5c.h(dg9.m(i, "couldn't move cursor to position "));
            return null;
        }
        w5c.h("this should only be called when the cursor is valid");
        return null;
    }
}
