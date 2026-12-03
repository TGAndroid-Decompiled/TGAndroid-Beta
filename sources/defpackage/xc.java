package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
public final class xc implements AdapterView.OnItemClickListener {
    public final bd a;
    public final yc b;

    public xc(yc ycVar, bd bdVar) {
        this.b = ycVar;
        this.a = bdVar;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        yc ycVar = this.b;
        DialogInterface.OnClickListener onClickListener = ycVar.j;
        bd bdVar = this.a;
        onClickListener.onClick(bdVar.b, i);
        if (!ycVar.l) {
            bdVar.b.dismiss();
        }
    }
}
