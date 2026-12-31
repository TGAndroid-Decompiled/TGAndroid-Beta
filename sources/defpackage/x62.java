package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class x62 implements o32 {
    public final yjf a;
    public final l51 b;
    public final e c;

    public x62(yjf yjfVar, l51 l51Var, e eVar) {
        this.a = yjfVar;
        this.b = l51Var;
        this.c = eVar;
    }

    @Override
    public final void E() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.c.getParentActivity().startActivityForResult(intent, 28);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.a(new mm8((String) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
        if (!arrayList.isEmpty()) {
            this.a.a(new nm8((gba) arrayList.get(0)));
        }
        this.b.V(true);
    }

    @Override
    public final void Z() {
    }
}
