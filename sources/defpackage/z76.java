package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class z76 implements View.OnClickListener {
    public final a86 a;

    public z76(a86 a86Var) {
        this.a = a86Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((kb) view.getParent()).getCurrentChannel());
        i86 i86Var = this.a.c;
        int i = i86.N2;
        i86Var.j1(arrayList);
    }
}
