package defpackage;

import android.view.View;
public final class wm2 extends mmc {
    public final byte a;
    public final Object b;

    public wm2(Object obj, byte b) {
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
                ((fp2) view).getClass();
                return;
            case 2:
                j93 j93Var = (j93) view;
                j93Var.g3 = i;
                j93Var.n3.clear();
                if (j93Var.C1(6) + j93Var.E1(6) <= 0) {
                    z = true;
                } else {
                    z = false;
                }
                j93Var.u3 = z;
                j93Var.F1();
                j93Var.G1(false);
                j93Var.y0(0);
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
                bh2 bh2Var = (bh2) obj;
                if (i != 1) {
                    if (i != 2) {
                        return (zm2) bh2Var.b;
                    }
                    return (bn2) bh2Var.d;
                }
                return (ym2) bh2Var.c;
            case 1:
                hp2 hp2Var = (hp2) obj;
                if (i == 2) {
                    return hp2Var.w1;
                }
                if (i == 0) {
                    return hp2Var.u1;
                }
                return hp2Var.v1;
            case 2:
                m93 m93Var = (m93) obj;
                j93 j93Var = new j93(m93Var, m93Var.getParentActivity());
                m93Var.e.add(j93Var);
                return j93Var;
            case 3:
                return (View) ((fn7) obj).m1.get(i);
            default:
                n78 n78Var = (n78) obj;
                if (i == 1) {
                    return n78Var.h;
                }
                if (i == 0) {
                    return n78Var.n;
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
                if (!((hp2) obj).H1) {
                    return 3;
                }
                return 1;
            case 2:
                return 4;
            case 3:
                return ((fn7) obj).m1.size();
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
                        return xd6.M0(2131747388, null).toUpperCase();
                    }
                    return xd6.M0(2131747387, null).toUpperCase();
                }
                return xd6.M0(2131747382, null).toUpperCase();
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
                            return xd6.M0(2131748041, null);
                        }
                        return xd6.M0(2131748039, null);
                    }
                    return xd6.M0(2131748042, null);
                }
                return xd6.M0(2131748043, null);
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                return i;
            case 1:
                if (((hp2) this.b).H1 || i == 2) {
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
