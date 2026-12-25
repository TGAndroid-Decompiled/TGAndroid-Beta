package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class xg7 extends xh5 {
    public final byte S;
    public final KeyEvent.Callback T;

    public xg7(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof dg2)) {
                    return false;
                }
                return !((dg2) view).getMessageObject().a4();
            case 1:
                return false;
            default:
                if (!(view instanceof dg2)) {
                    return false;
                }
                return !((dg2) view).getMessageObject().a4();
        }
    }

    @Override
    public final void a0(cm2 cm2Var, so9 so9Var) {
        switch (this.S) {
            case 1:
                boolean z = e41.a;
                try {
                    super.a0(cm2Var, so9Var);
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    cn.g3(new r17(this, (byte) 9));
                    return;
                }
            default:
                super.a0(cm2Var, so9Var);
                return;
        }
    }

    @Override
    public final int j(so9 so9Var) {
        switch (this.S) {
            case 2:
                return A0(so9Var);
            default:
                return super.j(so9Var);
        }
    }

    @Override
    public final int k(so9 so9Var) {
        switch (this.S) {
            case 2:
                return B0(so9Var);
            default:
                return super.k(so9Var);
        }
    }

    @Override
    public final int l(so9 so9Var) {
        switch (this.S) {
            case 2:
                return C0(so9Var);
            default:
                return super.l(so9Var);
        }
    }

    @Override
    public final boolean x0() {
        switch (this.S) {
            case 0:
                return false;
            case 1:
            default:
                return super.x0();
            case 2:
                return true;
        }
    }

    @Override
    public final boolean z1(int i) {
        ih7 e;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                pc8 pc8Var = (pc8) callback;
                ArrayList arrayList = pc8Var.x0;
                int size = (arrayList.size() - 1) - i;
                lh7 lh7Var = pc8Var.y0;
                if (lh7Var != null && size >= 0 && size < arrayList.size() && (e = lh7Var.e((qh7) arrayList.get(size))) != null && e.a != e.b && (b = e.c) == e.d && b != 0) {
                    int size2 = lh7Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ih7 ih7Var = (ih7) lh7Var.e.get(i2);
                        if (ih7Var != e) {
                            byte b5 = ih7Var.c;
                            byte b6 = e.c;
                            if (b5 <= b6 && ih7Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                mi7 mi7Var = (mi7) callback;
                qh7 qh7Var = (qh7) mi7Var.r.f.get(i);
                lh7 c = mi7Var.c(qh7Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    ih7 e2 = c.e(qh7Var);
                    if (e2.a != e2.b && (b2 = e2.c) == e2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            ih7 ih7Var2 = (ih7) arrayList2.get(i3);
                            if (ih7Var2 != e2) {
                                byte b7 = ih7Var2.c;
                                byte b8 = e2.c;
                                if (b7 <= b8 && ih7Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                qj7 qj7Var = (qj7) callback;
                qh7 qh7Var2 = (qh7) qj7Var.Q.get((A() - 1) - i);
                lh7 j = qj7Var.j(qh7Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    ih7 e3 = j.e(qh7Var2);
                    if (e3.a != e3.b && (b3 = e3.c) == e3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            ih7 ih7Var3 = (ih7) arrayList3.get(i4);
                            if (ih7Var3 != e3) {
                                byte b9 = ih7Var3.c;
                                byte b10 = e3.c;
                                if (b9 <= b10 && ih7Var3.d >= b10) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
        }
    }
}
