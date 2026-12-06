package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class y6c extends j7c {
    public final l7c q3;

    public y6c(l7c l7cVar, Context context) {
        super(l7cVar, context);
        this.q3 = l7cVar;
    }

    @Override
    public final boolean X0() {
        ArrayList arrayList = this.q3.b;
        if (getAdapter() == null || this.W1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((e7c) arrayList.get(0)).c == null || ((e7c) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.q3.z0();
    }
}
