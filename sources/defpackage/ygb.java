package defpackage;

import android.view.View;
public final class ygb implements View.OnClickListener {
    public final byte a;
    public final ehb b;

    public ygb(ehb ehbVar, byte b) {
        this.a = b;
        this.b = ehbVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ehb ehbVar = this.b;
        switch (b) {
            case 0:
                ehbVar.U0();
                return;
            default:
                ehbVar.X0();
                return;
        }
    }
}
