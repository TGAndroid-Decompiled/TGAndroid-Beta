package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
public final class zd implements AdapterView.OnItemClickListener {
    public final de a;
    public final ae b;

    public zd(ae aeVar, de deVar) {
        this.b = aeVar;
        this.a = deVar;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ae aeVar = this.b;
        de deVar = this.a;
        ((DialogInterface.OnClickListener) aeVar.m).onClick(deVar.b, i);
        if (!aeVar.b) {
            deVar.b.dismiss();
        }
    }
}
