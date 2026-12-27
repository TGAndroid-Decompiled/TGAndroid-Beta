package defpackage;

import android.view.View;
public final class xq2 extends xoe {
    public final byte a;
    public final Object b;

    public xq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(View view, int i, int i2) {
        boolean z;
        switch (this.a) {
            case 0:
                return;
            case 1:
                ((gt2) view).getClass();
                return;
            case 2:
                ud3 ud3Var = (ud3) view;
                ud3Var.j3 = i;
                ud3Var.q3.clear();
                if (ud3Var.I1(6) + ud3Var.K1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                ud3Var.x3 = z;
                ud3Var.L1();
                ud3Var.M1(false);
                ud3Var.B0(0);
                return;
            case 3:
            default:
                return;
        }
    }

    @Override
    public final View d(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                zk2 zk2Var = (zk2) obj;
                if (i != 1) {
                    if (i != 2) {
                        return (ar2) zk2Var.b;
                    }
                    return (dr2) zk2Var.d;
                }
                return (zq2) zk2Var.c;
            case 1:
                it2 it2Var = (it2) obj;
                if (i == 2) {
                    return it2Var.v1;
                }
                if (i == 0) {
                    return it2Var.t1;
                }
                return it2Var.u1;
            case 2:
                xd3 xd3Var = (xd3) obj;
                ud3 ud3Var = new ud3(xd3Var, xd3Var.getParentActivity());
                xd3Var.e.add(ud3Var);
                return ud3Var;
            case 3:
                return (View) ((uy7) obj).l1.get(i);
            default:
                yk8 yk8Var = (yk8) obj;
                if (i == 1) {
                    return yk8Var.h;
                }
                if (i == 0) {
                    return yk8Var.n;
                }
                return null;
        }
    }

    @Override
    public final int e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return 3;
            case 1:
                if (!((it2) obj).G1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((uy7) obj).l1.size();
            default:
                return 2;
        }
    }

    @Override
    public final CharSequence g(int i) {
        switch (this.a) {
            case 0:
                if (i != 1) {
                    if (i != 2) {
                        return qo6.M0(2131747234, null).toUpperCase();
                    }
                    return qo6.M0(2131747233, null).toUpperCase();
                }
                return qo6.M0(2131747228, null).toUpperCase();
            case 1:
            default:
                return super.g(i);
            case 2:
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                return "";
                            }
                            return qo6.M0(2131747929, null);
                        }
                        return qo6.M0(2131747927, null);
                    }
                    return qo6.M0(2131747930, null);
                }
                return qo6.M0(2131747931, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((it2) this.b).G1 || i == 2) {
                    return 2;
                }
                if (i == 0) {
                    return 0;
                }
                return 1;
            case 2:
            default:
                return super.h(i);
            case 3:
            case 4:
                return i;
        }
    }

    private final void i(View view, int i, int i2) {
    }

    private final void j(View view, int i, int i2) {
    }

    private final void k(View view, int i, int i2) {
    }
}
