package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
public final class zc implements AdapterView.OnItemClickListener {
    public final dd a;
    public final ad b;

    public zc(ad adVar, dd ddVar) {
        this.b = adVar;
        this.a = ddVar;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ad adVar = this.b;
        DialogInterface.OnClickListener onClickListener = adVar.j;
        dd ddVar = this.a;
        onClickListener.onClick(ddVar.b, i);
        if (!adVar.l) {
            ddVar.b.dismiss();
        }
    }
}
