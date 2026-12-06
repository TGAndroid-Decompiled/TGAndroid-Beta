package defpackage;

import android.content.Context;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vy1 extends kb7 {
    public final byte E0;
    public final Object F0;

    public vy1(Object obj, Context context, nvb nvbVar, byte b) {
        super(context, nvbVar);
        this.E0 = b;
        this.F0 = obj;
    }

    @Override
    public final void m(long j) {
        byte b = this.E0;
        Object obj = this.F0;
        switch (b) {
            case 0:
                ((ChatActivityEnterView) obj).setEffectId(j);
                return;
            default:
                b32 b32Var = (b32) obj;
                d22 d22Var = b32Var.R1;
                b32Var.W1 = j;
                d22Var.setEffect(j);
                return;
        }
    }
}
