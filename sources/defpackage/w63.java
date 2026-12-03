package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class w63 extends Filter {
    public v63 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w63.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        v63 v63Var = this.a;
        Cursor cursor = v63Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            v63Var.b((Cursor) obj);
        }
    }
}
