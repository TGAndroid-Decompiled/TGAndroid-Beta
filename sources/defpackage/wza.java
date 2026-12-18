package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class wza extends yk3 {
    public final xza d5;

    public wza(xza xzaVar, Context context, int i, f6c f6cVar) {
        super(null, context, true, i, f6cVar);
        this.d5 = xzaVar;
    }

    @Override
    public final boolean W() {
        return false;
    }

    @Override
    public final boolean getIsPinned() {
        xza xzaVar = this.d5;
        ArrayList arrayList = xzaVar.f;
        txa txaVar = xzaVar.s;
        if (txaVar != null && txaVar.getAdapter() == xzaVar) {
            xzaVar.s.getClass();
            int U = RecyclerView.U(this);
            if (U >= 0 && U < arrayList.size()) {
                return ((baa) arrayList.get(U)).b;
            }
            return false;
        }
        return false;
    }
}
