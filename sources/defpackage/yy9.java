package defpackage;

import android.view.View;
public final class yy9 implements Runnable {
    public final byte a;
    public final b0a b;
    public final nn0 c;
    public final int d;

    public yy9(b0a b0aVar, nn0 nn0Var, int i, byte b) {
        this.a = b;
        this.b = b0aVar;
        this.c = nn0Var;
        this.d = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = null;
        int i = this.d;
        nn0 nn0Var = this.c;
        b0a b0aVar = this.b;
        switch (b) {
            case 0:
                if (nn0Var != null) {
                    view = b0aVar.K1(nn0Var);
                }
                if (view instanceof w3a) {
                    w3a w3aVar = (w3a) view;
                    w3aVar.A();
                    w3aVar.getEditText().setSelection(Math.min(i, w3aVar.getEditText().length()));
                    return;
                }
                return;
            case 1:
                if (nn0Var != null) {
                    view = b0aVar.K1(nn0Var);
                }
                if (view instanceof w3a) {
                    w3a w3aVar2 = (w3a) view;
                    w3aVar2.A();
                    w3aVar2.getEditText().setSelection(Math.min(i, w3aVar2.getEditText().length()));
                    return;
                }
                return;
            case 2:
                View K1 = b0aVar.K1(nn0Var);
                if (K1 instanceof w3a) {
                    w3a w3aVar3 = (w3a) K1;
                    w3aVar3.A();
                    w3aVar3.getEditText().setSelection(Math.max(0, Math.min(i, w3aVar3.getEditText().length())));
                    return;
                }
                return;
            case 3:
                View K12 = b0aVar.K1(nn0Var);
                if (K12 instanceof w3a) {
                    w3a w3aVar4 = (w3a) K12;
                    w3aVar4.A();
                    w3aVar4.getEditText().setSelection(Math.max(0, Math.min(i, w3aVar4.getEditText().length())));
                    return;
                }
                return;
            case 4:
                View K13 = b0aVar.K1(nn0Var);
                if (K13 instanceof w3a) {
                    w3a w3aVar5 = (w3a) K13;
                    w3aVar5.A();
                    w3aVar5.getEditText().setSelection(Math.max(0, Math.min(i, w3aVar5.getEditText().length())));
                    return;
                }
                return;
            default:
                View K14 = b0aVar.K1(nn0Var);
                if (K14 instanceof w3a) {
                    w3a w3aVar6 = (w3a) K14;
                    w3aVar6.A();
                    w3aVar6.getEditText().setSelection(Math.max(0, Math.min(i, w3aVar6.getEditText().length())));
                    return;
                }
                return;
        }
    }
}
