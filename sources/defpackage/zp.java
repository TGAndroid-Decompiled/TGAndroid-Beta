package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
public final class zp implements AdapterView.OnItemClickListener {
    public final byte a;
    public final Object b;

    public zp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bq bqVar = (bq) obj;
                eq eqVar = bqVar.X;
                eqVar.setSelection(i);
                if (eqVar.getOnItemClickListener() != null) {
                    eqVar.performItemClick(view, i, bqVar.U.getItemId(i));
                }
                bqVar.dismiss();
                return;
            default:
                ((SearchView) obj).m(i);
                return;
        }
    }
}
