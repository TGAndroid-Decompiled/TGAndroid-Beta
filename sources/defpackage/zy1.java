package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class zy1 extends vc7 {
    public final nkf H0;
    public final ChatActivityEnterView I0;

    public zy1(ChatActivityEnterView chatActivityEnterView, Context context, wie wieVar, nkf nkfVar) {
        super(context, wieVar);
        this.I0 = chatActivityEnterView;
        this.H0 = nkfVar;
    }

    @Override
    public final void m(long j) {
        this.I0.setEffectId(j);
        nkf nkfVar = this.H0;
        if (nkfVar != null) {
            nkfVar.invalidate();
        }
    }
}
