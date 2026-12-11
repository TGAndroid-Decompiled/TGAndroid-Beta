package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xf1 extends xe9 {
    public final eg1 c;

    public xf1(eg1 eg1Var) {
        this.c = eg1Var;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int i;
        eg1 eg1Var = this.c;
        ye9 ye9Var = eg1Var.b;
        ArrayList arrayList = eg1Var.w;
        if (ye9Var != null) {
            ArrayList arrayList2 = ye9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                ye9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                eg1Var.b.L2.add(Long.valueOf(am.x2(3, arrayList.size() + 3)));
            }
        }
        if (arrayList.size() > 0) {
            i = arrayList.size() + 2;
        } else {
            i = 0;
        }
        return i + 3;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 3;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 0;
        }
        if (i == b() - 1) {
            return 2;
        }
        return 4;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        int i2;
        int i3;
        boolean z;
        eg1 eg1Var = this.c;
        long j = eg1Var.y;
        int i4 = zf9Var.f;
        View view = zf9Var.a;
        if (i4 != 0) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        return;
                    }
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) eg1Var.w.get(i - 4);
                    ag1 ag1Var = (ag1) view;
                    if (tL_username.editable) {
                        eg1Var.F = ag1Var;
                    } else if (eg1Var.F == ag1Var) {
                        eg1Var.F = null;
                    }
                    if (i < b() - 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ag1Var.a(tL_username, z, false, eg1Var.y);
                    return;
                }
                eg1Var.n = true;
                yf1 yf1Var = (yf1) view;
                eg1Var.E = yf1Var;
                yf1Var.a.setText(eg1Var.r);
                eg1Var.n = false;
                return;
            }
            rtb rtbVar = (rtb) view;
            if (j != 0) {
                i3 = 2131752912;
            } else {
                i3 = 2131743215;
            }
            rtbVar.setText(jh6.M0(i3, null));
            return;
        }
        yk5 yk5Var = (yk5) view;
        if (i == 0) {
            if (j != 0) {
                i2 = 2131752960;
            } else {
                i2 = 2131745148;
            }
        } else {
            i2 = 2131743216;
        }
        yk5Var.setText(jh6.M0(i2, null));
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        eg1 eg1Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new zf9(new wf1(this, eg1Var.getParentActivity(), eg1Var.getResourceProvider()));
                    }
                    return new zf9(new yf1(eg1Var, eg1Var.getParentActivity()));
                }
                return new zf9(new rtb(eg1Var.getParentActivity()));
            }
            dg1 dg1Var = new dg1(eg1Var, eg1Var.getParentActivity());
            dg1Var.setTag(-33024);
            return new zf9(dg1Var);
        }
        return new zf9(new yk5(eg1Var.getParentActivity()));
    }
}
