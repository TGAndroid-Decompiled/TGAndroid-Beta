package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class y04 extends l14 {
    public final l14 M1;

    public y04(l14 l14Var, e eVar, Context context, yxb yxbVar, ArrayList arrayList) {
        super(eVar, context, yxbVar, arrayList);
        this.M1 = l14Var;
    }

    @Override
    public final void B0() {
        this.M1.dismiss();
    }
}
