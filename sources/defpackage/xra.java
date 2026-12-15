package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class xra extends ji3 {
    public final yra a5;

    public xra(yra yraVar, Context context, int i, rxb rxbVar) {
        super(null, context, true, i, rxbVar);
        this.a5 = yraVar;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        yra yraVar = this.a5;
        ArrayList arrayList = yraVar.f;
        qpa qpaVar = yraVar.s;
        if (qpaVar != null && qpaVar.getAdapter() == yraVar) {
            yraVar.s.getClass();
            int T = RecyclerView.T(this);
            if (T >= 0 && T < arrayList.size()) {
                return ((g2a) arrayList.get(T)).b;
            }
            return false;
        }
        return false;
    }
}
