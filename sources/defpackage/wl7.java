package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class wl7 implements View.OnClickListener {
    public final byte a;
    public final bm7 b;

    public wl7(bm7 bm7Var, byte b) {
        this.a = b;
        this.b = bm7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        bm7 bm7Var = this.b;
        switch (b) {
            case 0:
                am7 am7Var = bm7Var.k2;
                HashSet hashSet = bm7Var.X1;
                if (hashSet.size() != 0 && am7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (s8d s8dVar : bm7Var.c2.values()) {
                        if (hashSet.contains(Long.valueOf(s8dVar.id))) {
                            arrayList.add(Long.valueOf(s8dVar.id));
                        }
                    }
                    am7Var.a(arrayList);
                    bm7Var.dismiss();
                    return;
                }
                return;
            default:
                bm7Var.X1.clear();
                bm7Var.S1.d.b(true);
                bm7Var.X0(true, false);
                return;
        }
    }
}
