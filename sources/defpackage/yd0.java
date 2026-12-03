package defpackage;

import android.os.Bundle;
import android.view.View;
import java.io.Serializable;
public final class yd0 implements nic, md {
    public final byte a;
    public final ae0 b;

    public yd0(ae0 ae0Var, byte b) {
        this.a = b;
        this.b = ae0Var;
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        bec becVar = (bec) obj;
        final View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        final ae0 ae0Var = this.b;
        if (!ae0Var.c.h(becVar)) {
            int i = becVar.d;
            if (i != 2 && becVar.a != 17) {
                if (i == 1) {
                    ae0Var.r = !ae0Var.r;
                    ae0Var.b.g3.O(true);
                    ae0Var.Z(true);
                    return;
                } else if (i == 6) {
                    s51 s51Var = ae0Var.c;
                    ae0Var.s = true;
                    s51Var.h = true;
                    ae0Var.b.g3.O(true);
                    ae0Var.Z(true);
                    return;
                } else if (i == 7) {
                    s51 s51Var2 = ae0Var.c;
                    ae0Var.s = false;
                    s51Var2.h = false;
                    ae0Var.b.g3.O(true);
                    ae0Var.Z(true);
                    return;
                } else if (i == 3) {
                    ae0Var.x = (byte) 0;
                    ae0Var.b.g3.O(true);
                    ae0Var.Z(true);
                    return;
                } else if (i == 4) {
                    ae0Var.x = (byte) 1;
                    ae0Var.b.g3.O(true);
                    ae0Var.Z(true);
                    return;
                } else if (i == 5) {
                    ae0Var.x = (byte) 2;
                    ae0Var.b.g3.O(true);
                    ae0Var.Z(true);
                    return;
                } else if (i == 8) {
                    qj.x(ae0Var.getParentActivity(), of6.M0(2131752796, null), of6.M0(2131752798, null), ae0Var.F, new oj() {
                        @Override
                        public final void y(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            ae0 ae0Var2 = ae0Var;
                            switch (b) {
                                case 0:
                                    ae0Var2.F = i2;
                                    ((pqb) view2).w(of6.Q(i2), true);
                                    ae0Var2.Z(true);
                                    return;
                                default:
                                    ae0Var2.G = i2;
                                    ((pqb) view2).w(of6.Q(i2), true);
                                    ae0Var2.Z(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 9) {
                    qj.x(ae0Var.getParentActivity(), of6.M0(2131752799, null), of6.M0(2131752798, null), ae0Var.G, new oj() {
                        @Override
                        public final void y(int i2, int i3, boolean z) {
                            byte b = r3;
                            View view2 = view;
                            ae0 ae0Var2 = ae0Var;
                            switch (b) {
                                case 0:
                                    ae0Var2.F = i2;
                                    ((pqb) view2).w(of6.Q(i2), true);
                                    ae0Var2.Z(true);
                                    return;
                                default:
                                    ae0Var2.G = i2;
                                    ((pqb) view2).w(of6.Q(i2), true);
                                    ae0Var2.Z(true);
                                    return;
                            }
                        }
                    });
                    return;
                } else if (i == 10) {
                    boolean z = !ae0Var.w;
                    ae0Var.w = z;
                    ((tqb) view).setChecked(z);
                    ae0Var.Z(true);
                    return;
                } else {
                    return;
                }
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", ae0Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "away");
            ae0Var.presentFragment(new bw1(bundle));
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        ae0 ae0Var = this.b;
        switch (b) {
            case 1:
                ae0Var.c0();
                return;
            default:
                ae0Var.finishFragment();
                return;
        }
    }
}
