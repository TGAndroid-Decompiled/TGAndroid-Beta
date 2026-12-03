package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class z77 extends m95 {
    public final byte S;
    public final KeyEvent.Callback T;

    public z77(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof ld2)) {
                    return false;
                }
                return !((ld2) view).getMessageObject().O3();
            case 1:
                return false;
            default:
                if (!(view instanceof ld2)) {
                    return false;
                }
                return !((ld2) view).getMessageObject().O3();
        }
    }

    @Override
    public final void a0(dj2 dj2Var, ld9 ld9Var) {
        switch (this.S) {
            case 1:
                boolean z = d21.a;
                try {
                    super.a0(dj2Var, ld9Var);
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    ol.d3(new pc6(this, (byte) 27));
                    return;
                }
            default:
                super.a0(dj2Var, ld9Var);
                return;
        }
    }

    @Override
    public final int j(ld9 ld9Var) {
        switch (this.S) {
            case 2:
                return A0(ld9Var);
            default:
                return super.j(ld9Var);
        }
    }

    @Override
    public final int k(ld9 ld9Var) {
        switch (this.S) {
            case 2:
                return B0(ld9Var);
            default:
                return super.k(ld9Var);
        }
    }

    @Override
    public final int l(ld9 ld9Var) {
        switch (this.S) {
            case 2:
                return C0(ld9Var);
            default:
                return super.l(ld9Var);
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
        k87 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                s18 s18Var = (s18) callback;
                ArrayList arrayList = s18Var.u0;
                int size = (arrayList.size() - 1) - i;
                n87 n87Var = s18Var.v0;
                if (n87Var != null && size >= 0 && size < arrayList.size() && (d = n87Var.d((s87) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = n87Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        k87 k87Var = (k87) n87Var.e.get(i2);
                        if (k87Var != d) {
                            byte b5 = k87Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && k87Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                o97 o97Var = (o97) callback;
                s87 s87Var = (s87) o97Var.r.f.get(i);
                n87 c = o97Var.c(s87Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    k87 d2 = c.d(s87Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            k87 k87Var2 = (k87) arrayList2.get(i3);
                            if (k87Var2 != d2) {
                                byte b7 = k87Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && k87Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                sa7 sa7Var = (sa7) callback;
                s87 s87Var2 = (s87) sa7Var.N.get((A() - 1) - i);
                n87 j = sa7Var.j(s87Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    k87 d3 = j.d(s87Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            k87 k87Var3 = (k87) arrayList3.get(i4);
                            if (k87Var3 != d3) {
                                byte b9 = k87Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && k87Var3.d >= b10) {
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
