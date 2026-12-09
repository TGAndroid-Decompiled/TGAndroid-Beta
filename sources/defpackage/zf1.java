package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zf1 extends gf9 {
    public final gg1 c;

    public zf1(gg1 gg1Var) {
        this.c = gg1Var;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (ig9Var.f == 4) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        int i;
        gg1 gg1Var = this.c;
        hf9 hf9Var = gg1Var.b;
        ArrayList arrayList = gg1Var.w;
        if (hf9Var != null) {
            ArrayList arrayList2 = hf9Var.L2;
            if (arrayList2 != null) {
                arrayList2.clear();
            } else {
                hf9Var.L2 = new ArrayList();
            }
            if (arrayList.size() > 0) {
                gg1Var.b.L2.add(Long.valueOf(bm.x2(3, arrayList.size() + 3)));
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
    public final void t(ig9 ig9Var, int i) {
        int i2;
        int i3;
        boolean z;
        gg1 gg1Var = this.c;
        long j = gg1Var.y;
        int i4 = ig9Var.f;
        View view = ig9Var.a;
        if (i4 != 0) {
            if (i4 != 2) {
                if (i4 != 3) {
                    if (i4 != 4) {
                        return;
                    }
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) gg1Var.w.get(i - 4);
                    cg1 cg1Var = (cg1) view;
                    if (tL_username.editable) {
                        gg1Var.F = cg1Var;
                    } else if (gg1Var.F == cg1Var) {
                        gg1Var.F = null;
                    }
                    if (i < b() - 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    cg1Var.a(tL_username, z, false, gg1Var.y);
                    return;
                }
                gg1Var.n = true;
                ag1 ag1Var = (ag1) view;
                gg1Var.E = ag1Var;
                ag1Var.a.setText(gg1Var.r);
                gg1Var.n = false;
                return;
            }
            wtb wtbVar = (wtb) view;
            if (j != 0) {
                i3 = 2131752911;
            } else {
                i3 = 2131743229;
            }
            wtbVar.setText(kh6.M0(i3, null));
            return;
        }
        zk5 zk5Var = (zk5) view;
        if (i == 0) {
            if (j != 0) {
                i2 = 2131752959;
            } else {
                i2 = 2131745162;
            }
        } else {
            i2 = 2131743230;
        }
        zk5Var.setText(kh6.M0(i2, null));
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        gg1 gg1Var = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return new ig9(new yf1(this, gg1Var.getParentActivity(), gg1Var.getResourceProvider()));
                    }
                    return new ig9(new ag1(gg1Var, gg1Var.getParentActivity()));
                }
                return new ig9(new wtb(gg1Var.getParentActivity()));
            }
            fg1 fg1Var = new fg1(gg1Var, gg1Var.getParentActivity());
            fg1Var.setTag(-33024);
            return new ig9(fg1Var);
        }
        return new ig9(new zk5(gg1Var.getParentActivity()));
    }
}
