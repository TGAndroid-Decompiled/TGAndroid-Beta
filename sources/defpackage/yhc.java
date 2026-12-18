package defpackage;

import android.content.Context;
import java.util.ArrayList;
public final class yhc extends jic {
    public final lic t3;

    public yhc(lic licVar, Context context) {
        super(licVar, context);
        this.t3 = licVar;
    }

    @Override
    public final boolean Y0() {
        ArrayList arrayList = this.t3.b;
        if (getAdapter() == null || this.Z1 || (arrayList == null || arrayList.size() != 1 || arrayList.get(0) == null || ((eic) arrayList.get(0)).c == null || ((eic) arrayList.get(0)).c.id != 1 ? getAdapter().b() > 1 : getAdapter().b() > 2)) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.t3.H0();
    }
}
