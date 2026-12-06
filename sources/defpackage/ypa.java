package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class ypa extends sh3 {
    public final zpa a5;

    public ypa(zpa zpaVar, Context context, int i, nvb nvbVar) {
        super(null, context, true, i, nvbVar);
        this.a5 = zpaVar;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        zpa zpaVar = this.a5;
        ArrayList arrayList = zpaVar.f;
        tna tnaVar = zpaVar.s;
        if (tnaVar != null && tnaVar.getAdapter() == zpaVar) {
            zpaVar.s.getClass();
            int S = RecyclerView.S(this);
            if (S >= 0 && S < arrayList.size()) {
                return ((o0a) arrayList.get(S)).b;
            }
            return false;
        }
        return false;
    }
}
