package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class z02 extends qj7 {
    public final j9d H0;
    public final ChatActivityEnterView I0;

    public z02(ChatActivityEnterView chatActivityEnterView, Context context, z6c z6cVar, j9d j9dVar) {
        super(context, z6cVar);
        this.I0 = chatActivityEnterView;
        this.H0 = j9dVar;
    }

    @Override
    public final void m(long j) {
        this.I0.setEffectId(j);
        j9d j9dVar = this.H0;
        if (j9dVar != null) {
            j9dVar.invalidate();
        }
    }
}
