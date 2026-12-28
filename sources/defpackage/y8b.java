package defpackage;

import android.os.Bundle;
import android.view.View;
public final class y8b implements af9, kc4 {
    public final z9b a;

    public y8b(z9b z9bVar) {
        this.a = z9bVar;
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        this.a.B0();
    }

    @Override
    public final boolean f(int i, View view) {
        final z9b z9bVar = this.a;
        ze[] zeVarArr = z9bVar.k0;
        f9b f9bVar = z9bVar.a0;
        int i2 = f9bVar.M;
        if (i >= i2 && i <= f9bVar.N) {
            final xa7 xa7Var = ((x9b) z9bVar.C0.get(i - i2)).b;
            if (!xa7Var.J4()) {
                g16 K = g16.K(z9bVar, view);
                K.b(2131232393, ki6.M0(2131742995, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        xa7 xa7Var2 = xa7Var;
                        z9b z9bVar2 = z9bVar;
                        switch (b) {
                            case 0:
                                z9bVar2.presentFragment(new dd7(xa7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", z9bVar2.b);
                                bundle.putInt("message_id", xa7Var2.j1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                z9bVar2.presentFragment(new yv1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232270, ki6.M0(2131742996, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        xa7 xa7Var2 = xa7Var;
                        z9b z9bVar2 = z9bVar;
                        switch (b) {
                            case 0:
                                z9bVar2.presentFragment(new dd7(xa7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", z9bVar2.b);
                                bundle.putInt("message_id", xa7Var2.j1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                z9bVar2.presentFragment(new yv1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(z9bVar.W.c1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = f9bVar.Y;
            if (i >= i3 && i <= f9bVar.Z) {
                ((t9b) z9bVar.U.get(i - i3)).c(z9bVar.a, z9bVar, zeVarArr, true);
                return true;
            }
            int i4 = f9bVar.V;
            if (i >= i4 && i <= f9bVar.W) {
                ((t9b) z9bVar.S.get(i - i4)).c(z9bVar.a, z9bVar, zeVarArr, true);
                return true;
            }
            int i5 = f9bVar.b0;
            if (i >= i5 && i <= f9bVar.c0) {
                ((t9b) z9bVar.T.get(i - i5)).c(z9bVar.a, z9bVar, zeVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void a0(float f, int i) {
    }
}
