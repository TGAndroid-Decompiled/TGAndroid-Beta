package defpackage;

import android.view.View;
public final class yo2 extends xsc {
    public final byte a;
    public final Object b;

    public yo2(Object obj, byte b) {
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
                ((gr2) view).getClass();
                return;
            case 2:
                sb3 sb3Var = (sb3) view;
                sb3Var.h3 = i;
                sb3Var.o3.clear();
                if (sb3Var.G1(6) + sb3Var.I1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                sb3Var.v3 = z;
                sb3Var.J1();
                sb3Var.K1(false);
                sb3Var.A0(0);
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
                cj2 cj2Var = (cj2) obj;
                if (i != 1) {
                    if (i != 2) {
                        return (bp2) cj2Var.b;
                    }
                    return (ep2) cj2Var.d;
                }
                return (ap2) cj2Var.c;
            case 1:
                ir2 ir2Var = (ir2) obj;
                if (i == 2) {
                    return ir2Var.s1;
                }
                if (i == 0) {
                    return ir2Var.q1;
                }
                return ir2Var.r1;
            case 2:
                vb3 vb3Var = (vb3) obj;
                sb3 sb3Var = new sb3(vb3Var, vb3Var.getParentActivity());
                vb3Var.e.add(sb3Var);
                return sb3Var;
            case 3:
                return (View) ((hr7) obj).i1.get(i);
            default:
                yc8 yc8Var = (yc8) obj;
                if (i == 1) {
                    return yc8Var.h;
                }
                if (i == 0) {
                    return yc8Var.n;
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
                if (!((ir2) obj).D1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((hr7) obj).i1.size();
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
                        return ii6.M0(2131747311, null).toUpperCase();
                    }
                    return ii6.M0(2131747310, null).toUpperCase();
                }
                return ii6.M0(2131747305, null).toUpperCase();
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
                            return ii6.M0(2131748006, null);
                        }
                        return ii6.M0(2131748004, null);
                    }
                    return ii6.M0(2131748007, null);
                }
                return ii6.M0(2131748008, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((ir2) this.b).D1 || i == 2) {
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
