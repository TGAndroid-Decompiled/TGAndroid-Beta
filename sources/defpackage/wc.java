package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
public final class wc implements AdapterView.OnItemClickListener {
    public final ad a;
    public final xc b;

    public wc(xc xcVar, ad adVar) {
        this.b = xcVar;
        this.a = adVar;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        xc xcVar = this.b;
        DialogInterface.OnClickListener onClickListener = xcVar.j;
        ad adVar = this.a;
        onClickListener.onClick(adVar.b, i);
        if (!xcVar.l) {
            adVar.b.dismiss();
        }
    }
}
