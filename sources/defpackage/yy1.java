package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yy1 extends fe7 {
    public final h1d E0;
    public final ChatActivityEnterView F0;

    public yy1(ChatActivityEnterView chatActivityEnterView, Context context, k0c k0cVar, h1d h1dVar) {
        super(context, k0cVar);
        this.F0 = chatActivityEnterView;
        this.E0 = h1dVar;
    }

    @Override
    public final void m(long j) {
        this.F0.setEffectId(j);
        h1d h1dVar = this.E0;
        if (h1dVar != null) {
            h1dVar.invalidate();
        }
    }
}
