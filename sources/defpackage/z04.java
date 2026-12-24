package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class z04 extends l14 {
    public final l14 M1;

    public z04(l14 l14Var, e eVar, Context context, k0c k0cVar, ArrayList arrayList) {
        super(eVar, context, k0cVar, arrayList);
        this.M1 = l14Var;
    }

    @Override
    public final void C0() {
        this.M1.dismiss();
    }
}
