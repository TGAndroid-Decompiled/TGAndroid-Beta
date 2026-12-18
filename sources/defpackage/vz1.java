package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vz1 extends ui7 {
    public final byte H0;
    public final Object I0;

    public vz1(Object obj, Context context, f6c f6cVar, byte b) {
        super(context, f6cVar);
        this.H0 = b;
        this.I0 = obj;
    }

    @Override
    public final void m(long j) {
        byte b = this.H0;
        Object obj = this.I0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                return;
            default:
                d42 d42Var = (d42) obj;
                f32 f32Var = d42Var.U1;
                d42Var.Z1 = j;
                f32Var.setEffect(j);
                return;
        }
    }
}
