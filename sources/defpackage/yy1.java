package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yy1 extends r87 {
    public final oqc E0;
    public final ChatActivityEnterView F0;

    public yy1(ChatActivityEnterView chatActivityEnterView, Context context, wqb wqbVar, oqc oqcVar) {
        super(context, wqbVar);
        this.F0 = chatActivityEnterView;
        this.E0 = oqcVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        oqc oqcVar = this.E0;
        if (oqcVar != null) {
            oqcVar.invalidate();
        }
    }
}
