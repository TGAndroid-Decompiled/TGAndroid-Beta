package defpackage;

import android.view.View;
public final class wo2 extends gwc {
    public final byte a;
    public final Object b;

    public wo2(Object obj, byte b) {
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
                ((er2) view).getClass();
                return;
            case 2:
                nb3 nb3Var = (nb3) view;
                nb3Var.g3 = i;
                nb3Var.n3.clear();
                if (nb3Var.H1(6) + nb3Var.J1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                nb3Var.u3 = z;
                nb3Var.K1();
                nb3Var.L1(false);
                nb3Var.B0(0);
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
                        return (zo2) cj2Var.b;
                    }
                    return (cp2) cj2Var.d;
                }
                return (yo2) cj2Var.c;
            case 1:
                gr2 gr2Var = (gr2) obj;
                if (i == 2) {
                    return gr2Var.s1;
                }
                if (i == 0) {
                    return gr2Var.q1;
                }
                return gr2Var.r1;
            case 2:
                qb3 qb3Var = (qb3) obj;
                nb3 nb3Var = new nb3(qb3Var, qb3Var.getParentActivity());
                qb3Var.e.add(nb3Var);
                return nb3Var;
            case 3:
                return (View) ((ls7) obj).i1.get(i);
            default:
                oe8 oe8Var = (oe8) obj;
                if (i == 1) {
                    return oe8Var.h;
                }
                if (i == 0) {
                    return oe8Var.n;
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
                if (!((gr2) obj).D1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((ls7) obj).i1.size();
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
                        return wi6.M0(2131747262, null).toUpperCase();
                    }
                    return wi6.M0(2131747261, null).toUpperCase();
                }
                return wi6.M0(2131747256, null).toUpperCase();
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
                            return wi6.M0(2131747957, null);
                        }
                        return wi6.M0(2131747955, null);
                    }
                    return wi6.M0(2131747958, null);
                }
                return wi6.M0(2131747959, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((gr2) this.b).D1 || i == 2) {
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
