package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class zf6 implements View.OnClickListener {
    public final ag6 a;

    public zf6(ag6 ag6Var) {
        this.a = ag6Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((nb) view.getParent()).getCurrentChannel());
        ig6 ig6Var = this.a.c;
        int i = ig6.Q2;
        ig6Var.j1(arrayList);
    }
}
