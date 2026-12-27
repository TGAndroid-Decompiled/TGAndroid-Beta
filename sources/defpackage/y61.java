package defpackage;

import android.content.Context;
import android.text.Editable;
public final class y61 extends q04 {
    public final byte I;
    public final a71 J;

    public y61(a71 a71Var, Context context, String str, int i, krd krdVar, byte b) {
        super(context, str, false, false, i, krdVar);
        this.I = b;
        switch (b) {
            case 1:
                this.J = a71Var;
                super(context, str, true, false, i, krdVar);
                return;
            default:
                this.J = a71Var;
                return;
        }
    }

    @Override
    public final void a(boolean z) {
        za zaVar;
        za zaVar2;
        byte b = this.I;
        a71 a71Var = this.J;
        switch (b) {
            case 0:
                if (z && (zaVar = a71Var.a) != null) {
                    zaVar.E0(2);
                    return;
                }
                return;
            default:
                if (z && (zaVar2 = a71Var.a) != null) {
                    zaVar2.E0(3);
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(Editable editable) {
        byte b = this.I;
        a71 a71Var = this.J;
        switch (b) {
            case 0:
                a71Var.n.c(a71Var.s.getText().toString(), a71Var.w.getText().toString());
                a71Var.o0(true);
                return;
            default:
                a71Var.n.c(a71Var.s.getText().toString(), a71Var.w.getText().toString());
                a71Var.o0(true);
                return;
        }
    }
}
