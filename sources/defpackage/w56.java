package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class w56 extends no9 {
    public final c66 c;

    public w56(c66 c66Var) {
        this.c = c66Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        c66 c66Var = this.c;
        if (c66Var.f2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) c66Var.g2.get(i - c66Var.R1);
            boolean D = dm3.D(dialog.id);
            int i2 = c66Var.a;
            if (D) {
                return kq7.w1(i2).b2(Long.valueOf(dialog.id));
            }
            return kq7.w1(i2).O0(Long.valueOf(-dialog.id));
        }
        return (TLObject) c66Var.X1.get(i - c66Var.R1);
    }

    @Override
    public final int b() {
        return this.c.V1;
    }

    @Override
    public final int d(int i) {
        c66 c66Var = this.c;
        if (i == c66Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= c66Var.R1 && i < c66Var.S1) {
            return 3;
        }
        if (i == c66Var.U1) {
            return 4;
        }
        if (i == c66Var.T1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                dp5 dp5Var = (dp5) view;
                TLObject E = E(i);
                Object object = dp5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                c66 c66Var = this.c;
                boolean z3 = false;
                if (i != c66Var.S1) {
                    z = true;
                } else {
                    z = false;
                }
                dp5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    fv6 fv6Var = c66Var.M1;
                    if (fv6Var != null && fv6Var.h(j2) >= 0) {
                        dp5Var.c(true, false);
                        dp5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (c66Var.Y1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    dp5Var.c(z2, z3);
                    dp5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View wbVar;
        ow6 ow6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            c66 c66Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        ow6 ow6Var2 = new ow6(context, null);
                        ow6Var2.b(2131232218, 7, qo6.M0(2131742835, null), true);
                        int i2 = ord.h5;
                        ow6Var2.a(i2, i2);
                        ow6Var = ow6Var2;
                    } else {
                        so5 so5Var = new so5(context, null, 0, null, (byte) 1);
                        so5Var.setLayoutParams(new bp9(-1, -1));
                        so5Var.e.setVisibility(8);
                        ux3 ux3Var = c66Var.f2;
                        x8b x8bVar = so5Var.d;
                        if (ux3Var != null) {
                            x8bVar.setText(qo6.M0(2131750649, null));
                        } else {
                            x8bVar.setText(qo6.M0(2131747792, null));
                        }
                        so5Var.setAnimateLayoutChange(true);
                        ow6Var = so5Var;
                    }
                } else {
                    ow6Var = new View(context);
                }
                return new pp9(ow6Var);
            }
            if (c66Var.f2 != null) {
                z = true;
            } else {
                z = false;
            }
            wbVar = new dp5(context, 1, 0, z);
        } else {
            wbVar = new wb((byte) 17, context, this);
        }
        ow6Var = wbVar;
        return new pp9(ow6Var);
    }
}
