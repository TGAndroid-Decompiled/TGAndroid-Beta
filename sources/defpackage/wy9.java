package defpackage;

import android.view.View;
public final class wy9 implements Runnable {
    public final byte a;
    public final b0a b;
    public final nn0 c;

    public wy9(b0a b0aVar, nn0 nn0Var, byte b) {
        this.a = b;
        this.b = b0aVar;
        this.c = nn0Var;
    }

    @Override
    public final void run() {
        int i;
        byte b = this.a;
        nn0 nn0Var = this.c;
        b0a b0aVar = this.b;
        switch (b) {
            case 0:
                b0aVar.h3(nn0Var);
                return;
            case 1:
                View K1 = b0aVar.K1(nn0Var);
                if (K1 instanceof w3a) {
                    w3a w3aVar = (w3a) K1;
                    w3aVar.A();
                    w3aVar.getEditText().setSelection(0);
                    return;
                }
                return;
            case 2:
                b0aVar.h3(nn0Var);
                return;
            case 3:
                b0aVar.g3(nn0Var, true);
                return;
            case 4:
                b0aVar.g3(nn0Var, false);
                return;
            case 5:
                b0aVar.g3(nn0Var, true);
                return;
            case 6:
                b0aVar.h3(nn0Var);
                return;
            case 7:
                b0aVar.f3(nn0Var, false);
                return;
            case 8:
                b0aVar.f3(nn0Var, true);
                return;
            case 9:
                b0aVar.f3(nn0Var, true);
                return;
            case 10:
                b0aVar.h3(nn0Var);
                return;
            case 11:
                b0aVar.g3(nn0Var, false);
                return;
            case 12:
                b0aVar.f3(nn0Var, true);
                return;
            case 13:
                View K12 = b0aVar.K1(nn0Var);
                if (K12 instanceof l6c) {
                    b0aVar.y3.a0(0, 0, (l6c) K12);
                    return;
                }
                return;
            case 14:
                View K13 = b0aVar.K1(nn0Var);
                if (K13 instanceof l6c) {
                    if (K13 instanceof w3a) {
                        i = ((w3a) K13).getEditText().length();
                    } else {
                        i = 0;
                    }
                    b0aVar.y3.a0(0, i, (l6c) K13);
                    return;
                }
                return;
            case 15:
                b0aVar.j3(nn0Var);
                return;
            case 16:
                b0aVar.h3(nn0Var);
                return;
            case 17:
                View K14 = b0aVar.K1(nn0Var);
                if (K14 instanceof w3a) {
                    w3a w3aVar2 = (w3a) K14;
                    w3aVar2.A();
                    w3aVar2.getEditText().setSelection(w3aVar2.getEditText().length());
                    return;
                } else if (K14 instanceof j3a) {
                    j3a j3aVar = (j3a) K14;
                    if (j3aVar.getGrid().getChildCount() > 0) {
                        View childAt = j3aVar.getGrid().getChildAt(0);
                        if (childAt instanceof m3a) {
                            ((m3a) childAt).a.P();
                            return;
                        }
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 18:
                b0aVar.i3(nn0Var);
                return;
            case 19:
                View K15 = b0aVar.K1(nn0Var);
                if (K15 instanceof dx9) {
                    ((dx9) K15).d.P();
                    return;
                }
                return;
            case 20:
                b0aVar.i3(nn0Var);
                return;
            case 21:
                View K16 = b0aVar.K1(nn0Var);
                if (K16 instanceof w3a) {
                    w3a w3aVar3 = (w3a) K16;
                    w3aVar3.A();
                    w3aVar3.getEditText().setSelection(0);
                    return;
                }
                return;
            case 22:
                b0aVar.l5(nn0Var, "");
                return;
            case 23:
                b0aVar.i3(nn0Var);
                return;
            case 24:
                View K17 = b0aVar.K1(nn0Var);
                if (K17 instanceof w3a) {
                    w3a w3aVar4 = (w3a) K17;
                    w3aVar4.A();
                    w3aVar4.getEditText().setSelection(0);
                    return;
                }
                return;
            case 25:
                b0aVar.h3(nn0Var);
                return;
            case 26:
                b0aVar.h3(nn0Var);
                return;
            case 27:
                b0aVar.h3(nn0Var);
                return;
            case 28:
                b0aVar.h3(nn0Var);
                return;
            default:
                b0aVar.h3(nn0Var);
                return;
        }
    }
}
