package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class w96 implements View.OnClickListener {
    public final x96 a;

    public w96(x96 x96Var) {
        this.a = x96Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((nb) view.getParent()).getCurrentChannel());
        fa6 fa6Var = this.a.c;
        int i = fa6.N2;
        fa6Var.j1(arrayList);
    }
}
