package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class w93 extends Filter {
    public v93 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w93.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        v93 v93Var = this.a;
        Cursor cursor = v93Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            v93Var.b((Cursor) obj);
        }
    }
}
