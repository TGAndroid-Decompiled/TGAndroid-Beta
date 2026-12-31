package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class zx1 extends w97 {
    public final lwf H0;
    public final ChatActivityEnterView I0;

    public zx1(ChatActivityEnterView chatActivityEnterView, Context context, wue wueVar, lwf lwfVar) {
        super(context, wueVar);
        this.I0 = chatActivityEnterView;
        this.H0 = lwfVar;
    }

    @Override
    public final void m(long j) {
        this.I0.setEffectId(j);
        lwf lwfVar = this.H0;
        if (lwfVar != null) {
            lwfVar.invalidate();
        }
    }
}
