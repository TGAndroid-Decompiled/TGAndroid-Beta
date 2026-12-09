package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;
public final class zq implements AdapterView.OnItemClickListener {
    public final byte a;
    public final Object b;

    public zq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                br brVar = (br) obj;
                er erVar = brVar.X;
                erVar.setSelection(i);
                if (erVar.getOnItemClickListener() != null) {
                    erVar.performItemClick(view, i, brVar.U.getItemId(i));
                }
                brVar.dismiss();
                return;
            default:
                ((SearchView) obj).m(i);
                return;
        }
    }
}
