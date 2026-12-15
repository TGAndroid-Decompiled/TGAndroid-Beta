package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class w04 extends j14 {
    public final j14 M1;

    public w04(j14 j14Var, e eVar, Context context, rxb rxbVar, ArrayList arrayList) {
        super(eVar, context, rxbVar, arrayList);
        this.M1 = j14Var;
    }

    @Override
    public final void B0() {
        this.M1.dismiss();
    }
}
