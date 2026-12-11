package defpackage;

import android.os.Bundle;
import android.view.View;
public final class z8b implements oe9, za4 {
    public final cab a;

    public z8b(cab cabVar) {
        this.a = cabVar;
    }

    @Override
    public final boolean d(int i, View view) {
        final cab cabVar = this.a;
        ce[] ceVarArr = cabVar.h0;
        h9b h9bVar = cabVar.X;
        int i2 = h9bVar.J;
        if (i >= i2 && i <= h9bVar.K) {
            final ca7 ca7Var = ((z9b) cabVar.z0.get(i - i2)).b;
            if (!ca7Var.x4()) {
                uz5 K = uz5.K(cabVar, view);
                K.b(2131232388, jh6.M0(2131743120, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        ca7 ca7Var2 = ca7Var;
                        cab cabVar2 = cabVar;
                        switch (b) {
                            case 0:
                                cabVar2.presentFragment(new nc7(ca7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cabVar2.b);
                                bundle.putInt("message_id", ca7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                cabVar2.presentFragment(new hw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.b(2131232265, jh6.M0(2131743121, null), new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r3;
                        ca7 ca7Var2 = ca7Var;
                        cab cabVar2 = cabVar;
                        switch (b) {
                            case 0:
                                cabVar2.presentFragment(new nc7(ca7Var2));
                                return;
                            default:
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", cabVar2.b);
                                bundle.putInt("message_id", ca7Var2.f1());
                                bundle.putBoolean("need_remove_previous_same_chat_activity", false);
                                cabVar2.presentFragment(new hw1(bundle), false);
                                return;
                        }
                    }
                }, false);
                K.Z(cabVar.T.a1(view, false));
                K.c0();
                return true;
            }
        } else {
            int i3 = h9bVar.V;
            if (i >= i3 && i <= h9bVar.W) {
                ((v9b) cabVar.R.get(i - i3)).c(cabVar.a, cabVar, ceVarArr, true);
                return true;
            }
            int i4 = h9bVar.S;
            if (i >= i4 && i <= h9bVar.T) {
                ((v9b) cabVar.P.get(i - i4)).c(cabVar.a, cabVar, ceVarArr, true);
                return true;
            }
            int i5 = h9bVar.Y;
            if (i >= i5 && i <= h9bVar.Z) {
                ((v9b) cabVar.Q.get(i - i5)).c(cabVar.a, cabVar, ceVarArr, true);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        this.a.u0();
    }

    @Override
    public final void I(float f, int i) {
    }
}
