package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class w46 extends an9 {
    public final c56 c;

    public w46(c56 c56Var) {
        this.c = c56Var;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i = co9Var.f;
        if (i == 3 || i == 1) {
            return true;
        }
        return false;
    }

    public final TLObject E(int i) {
        c56 c56Var = this.c;
        if (c56Var.f2 != null) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) c56Var.g2.get(i - c56Var.R1);
            boolean D = gl3.D(dialog.id);
            int i2 = c56Var.a;
            if (D) {
                return ep7.s1(i2).X1(Long.valueOf(dialog.id));
            }
            return ep7.s1(i2).M0(Long.valueOf(-dialog.id));
        }
        return (TLObject) c56Var.X1.get(i - c56Var.R1);
    }

    @Override
    public final int b() {
        return this.c.V1;
    }

    @Override
    public final int d(int i) {
        c56 c56Var = this.c;
        if (i == c56Var.Q1) {
            return 1;
        }
        if (i == 0) {
            return 2;
        }
        if (i >= c56Var.R1 && i < c56Var.S1) {
            return 3;
        }
        if (i == c56Var.U1) {
            return 4;
        }
        if (i == c56Var.T1) {
            return 5;
        }
        return 0;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        long j;
        boolean z;
        long j2;
        boolean z2;
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 2) {
            if (i2 == 3) {
                fo5 fo5Var = (fo5) view;
                TLObject E = E(i);
                Object object = fo5Var.getObject();
                if (object instanceof TLRPC.User) {
                    j = ((TLRPC.User) object).id;
                } else if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = 0;
                }
                c56 c56Var = this.c;
                boolean z3 = false;
                if (i != c56Var.S1) {
                    z = true;
                } else {
                    z = false;
                }
                fo5Var.e(E, null, null, z);
                if (E instanceof TLRPC.User) {
                    j2 = ((TLRPC.User) E).id;
                } else if (E instanceof TLRPC.Chat) {
                    j2 = -((TLRPC.Chat) E).id;
                } else {
                    j2 = 0;
                }
                if (j2 != 0) {
                    cu6 cu6Var = c56Var.M1;
                    if (cu6Var != null && cu6Var.h(j2) >= 0) {
                        fo5Var.c(true, false);
                        fo5Var.setCheckBoxEnabled(false);
                        return;
                    }
                    if (c56Var.Y1.h(j2) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (j == j2) {
                        z3 = true;
                    }
                    fo5Var.c(z2, z3);
                    fo5Var.setCheckBoxEnabled(true);
                    return;
                }
                return;
            }
            return;
        }
        view.requestLayout();
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View wbVar;
        lv6 lv6Var;
        boolean z;
        Context context = viewGroup.getContext();
        if (i != 2) {
            c56 c56Var = this.c;
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        lv6 lv6Var2 = new lv6(context, null);
                        lv6Var2.b(2131232217, 7, on6.M0(2131742908, null), true);
                        int i2 = j6c.h5;
                        lv6Var2.a(i2, i2);
                        lv6Var = lv6Var2;
                    } else {
                        un5 un5Var = new un5(context, null, 0, null, (byte) 1);
                        un5Var.setLayoutParams(new on9(-1, -1));
                        un5Var.e.setVisibility(8);
                        b04 b04Var = c56Var.f2;
                        h7b h7bVar = un5Var.d;
                        if (b04Var != null) {
                            h7bVar.setText(on6.M0(2131750685, null));
                        } else {
                            h7bVar.setText(on6.M0(2131747833, null));
                        }
                        un5Var.setAnimateLayoutChange(true);
                        lv6Var = un5Var;
                    }
                } else {
                    lv6Var = new View(context);
                }
                return new co9(lv6Var);
            }
            if (c56Var.f2 != null) {
                z = true;
            } else {
                z = false;
            }
            wbVar = new fo5(context, 1, 0, z);
        } else {
            wbVar = new wb((byte) 17, context, this);
        }
        lv6Var = wbVar;
        return new co9(lv6Var);
    }
}
