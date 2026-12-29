package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class yra extends yi3 {
    public final zra e5;

    public yra(zra zraVar, Context context, int i, ule uleVar) {
        super(null, context, true, i, uleVar);
        this.e5 = zraVar;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        zra zraVar = this.e5;
        ArrayList arrayList = zraVar.f;
        kqa kqaVar = zraVar.s;
        if (kqaVar != null && kqaVar.getAdapter() == zraVar) {
            zraVar.s.getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U < arrayList.size()) {
                return ((m3a) arrayList.get(U)).b;
            }
            return false;
        }
        return false;
    }
}
