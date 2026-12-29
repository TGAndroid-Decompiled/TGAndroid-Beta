package defpackage;

import android.content.Context;
import android.text.Editable;
public final class w51 extends qx3 {
    public final byte I;
    public final y51 J;

    public w51(y51 y51Var, Context context, String str, int i, ule uleVar, byte b) {
        super(context, str, false, false, i, uleVar);
        this.I = b;
        switch (b) {
            case 1:
                this.J = y51Var;
                super(context, str, true, false, i, uleVar);
                return;
            default:
                this.J = y51Var;
                return;
        }
    }

    @Override
    public final void a(boolean z) {
        xa xaVar;
        xa xaVar2;
        byte b = this.I;
        y51 y51Var = this.J;
        switch (b) {
            case 0:
                if (z && (xaVar = y51Var.a) != null) {
                    xaVar.E0(2);
                    return;
                }
                return;
            default:
                if (z && (xaVar2 = y51Var.a) != null) {
                    xaVar2.E0(3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.I;
        y51 y51Var = this.J;
        switch (b) {
            case 0:
                y51Var.n.c(y51Var.s.getText().toString(), y51Var.w.getText().toString());
                y51Var.o0(true);
                return;
            default:
                y51Var.n.c(y51Var.s.getText().toString(), y51Var.w.getText().toString());
                y51Var.o0(true);
                return;
        }
    }
}
