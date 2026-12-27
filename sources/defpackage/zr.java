package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
public final class zr implements AdapterView.OnItemClickListener {
    public final byte a;
    public final Object b;

    public zr(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bs bsVar = (bs) obj;
                es esVar = bsVar.a0;
                esVar.setSelection(i);
                if (esVar.getOnItemClickListener() != null) {
                    esVar.performItemClick(view, i, bsVar.X.getItemId(i));
                }
                bsVar.dismiss();
                return;
            default:
                ((SearchView) obj).m(i);
                return;
        }
    }
}
