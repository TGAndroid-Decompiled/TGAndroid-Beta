package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
public final class xd implements AdapterView.OnItemClickListener {
    public final be a;
    public final yd b;

    public xd(yd ydVar, be beVar) {
        this.b = ydVar;
        this.a = beVar;
    }

    @Override
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        yd ydVar = this.b;
        DialogInterface.OnClickListener onClickListener = ydVar.j;
        be beVar = this.a;
        onClickListener.onClick(beVar.b, i);
        if (!ydVar.l) {
            beVar.b.dismiss();
        }
    }
}
