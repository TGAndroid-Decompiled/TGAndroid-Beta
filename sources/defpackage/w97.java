package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class w97 extends hb5 {
    public final byte S;
    public final KeyEvent.Callback T;

    public w97(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof vd2)) {
                    return false;
                }
                return !((vd2) view).getMessageObject().P3();
            case 1:
                return false;
            default:
                if (!(view instanceof vd2)) {
                    return false;
                }
                return !((vd2) view).getMessageObject().P3();
        }
    }

    @Override
    public final void a0(mj2 mj2Var, fg9 fg9Var) {
        switch (this.S) {
            case 1:
                boolean z = o21.a;
                try {
                    super.a0(mj2Var, fg9Var);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    bm.f3(new o97(this, (byte) 2));
                    return;
                }
            default:
                super.a0(mj2Var, fg9Var);
                return;
        }
    }

    @Override
    public final int j(fg9 fg9Var) {
        switch (this.S) {
            case 2:
                return A0(fg9Var);
            default:
                return super.j(fg9Var);
        }
    }

    @Override
    public final int k(fg9 fg9Var) {
        switch (this.S) {
            case 2:
                return B0(fg9Var);
            default:
                return super.k(fg9Var);
        }
    }

    @Override
    public final int l(fg9 fg9Var) {
        switch (this.S) {
            case 2:
                return C0(fg9Var);
            default:
                return super.l(fg9Var);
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
        ha7 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                o48 o48Var = (o48) callback;
                ArrayList arrayList = o48Var.u0;
                int size = (arrayList.size() - 1) - i;
                ka7 ka7Var = o48Var.v0;
                if (ka7Var != null && size >= 0 && size < arrayList.size() && (d = ka7Var.d((pa7) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = ka7Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ha7 ha7Var = (ha7) ka7Var.e.get(i2);
                        if (ha7Var != d) {
                            byte b5 = ha7Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && ha7Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                lb7 lb7Var = (lb7) callback;
                pa7 pa7Var = (pa7) lb7Var.r.f.get(i);
                ka7 c = lb7Var.c(pa7Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    ha7 d2 = c.d(pa7Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            ha7 ha7Var2 = (ha7) arrayList2.get(i3);
                            if (ha7Var2 != d2) {
                                byte b7 = ha7Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && ha7Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                pc7 pc7Var = (pc7) callback;
                pa7 pa7Var2 = (pa7) pc7Var.N.get((A() - 1) - i);
                ka7 j = pc7Var.j(pa7Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    ha7 d3 = j.d(pa7Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            ha7 ha7Var3 = (ha7) arrayList3.get(i4);
                            if (ha7Var3 != d3) {
                                byte b9 = ha7Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && ha7Var3.d >= b10) {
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
