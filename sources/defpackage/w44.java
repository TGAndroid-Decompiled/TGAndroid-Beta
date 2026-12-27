package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class w44 extends i54 {
    public final i54 P1;

    public w44(i54 i54Var, e eVar, Context context, krd krdVar, ArrayList arrayList) {
        super(eVar, context, krdVar, arrayList);
        this.P1 = i54Var;
    }

    @Override
    public final void C0() {
        this.P1.dismiss();
    }
}
