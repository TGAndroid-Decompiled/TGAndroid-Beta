package defpackage;

import android.database.Cursor;
import android.widget.Filter;
public final class z63 extends Filter {
    public y63 a;

    @Override
    public final CharSequence convertResultToString(Object obj) {
        return this.a.c((Cursor) obj);
    }

    @Override
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z63.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        y63 y63Var = this.a;
        Cursor cursor = y63Var.c;
        Object obj = filterResults.values;
        if (obj != null && obj != cursor) {
            y63Var.b((Cursor) obj);
        }
    }
}
