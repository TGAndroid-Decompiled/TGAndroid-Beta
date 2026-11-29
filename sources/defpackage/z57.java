package defpackage;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
public final class z57 extends n75 {
    public final byte S;
    public final KeyEvent.Callback T;

    public z57(KeyEvent.Callback callback, byte b) {
        super(true);
        this.S = b;
        this.T = callback;
    }

    @Override
    public final boolean A1(View view) {
        switch (this.S) {
            case 0:
                if (!(view instanceof bd2)) {
                    return false;
                }
                return !((bd2) view).getMessageObject().O3();
            case 1:
                return false;
            default:
                if (!(view instanceof bd2)) {
                    return false;
                }
                return !((bd2) view).getMessageObject().O3();
        }
    }

    @Override
    public final void a0(vi2 vi2Var, ua9 ua9Var) {
        switch (this.S) {
            case 1:
                boolean z = f21.a;
                try {
                    super.a0(vi2Var, ua9Var);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    hm.c3(new z76(this, (byte) 28));
                    return;
                }
            default:
                super.a0(vi2Var, ua9Var);
                return;
        }
    }

    @Override
    public final int j(ua9 ua9Var) {
        switch (this.S) {
            case 2:
                return A0(ua9Var);
            default:
                return super.j(ua9Var);
        }
    }

    @Override
    public final int k(ua9 ua9Var) {
        switch (this.S) {
            case 2:
                return B0(ua9Var);
            default:
                return super.k(ua9Var);
        }
    }

    @Override
    public final int l(ua9 ua9Var) {
        switch (this.S) {
            case 2:
                return C0(ua9Var);
            default:
                return super.l(ua9Var);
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
        k67 d;
        byte b;
        byte b2;
        byte b3;
        byte b4 = this.S;
        KeyEvent.Callback callback = this.T;
        switch (b4) {
            case 0:
                cz7 cz7Var = (cz7) callback;
                ArrayList arrayList = cz7Var.u0;
                int size = (arrayList.size() - 1) - i;
                n67 n67Var = cz7Var.v0;
                if (n67Var != null && size >= 0 && size < arrayList.size() && (d = n67Var.d((s67) arrayList.get(size))) != null && d.a != d.b && (b = d.c) == d.d && b != 0) {
                    int size2 = n67Var.e.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        k67 k67Var = (k67) n67Var.e.get(i2);
                        if (k67Var != d) {
                            byte b5 = k67Var.c;
                            byte b6 = d.c;
                            if (b5 <= b6 && k67Var.d >= b6) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            case 1:
                n77 n77Var = (n77) callback;
                s67 s67Var = (s67) n77Var.r.f.get(i);
                n67 c = n77Var.c(s67Var);
                if (c != null) {
                    ArrayList arrayList2 = c.e;
                    k67 d2 = c.d(s67Var);
                    if (d2.a != d2.b && (b2 = d2.c) == d2.d && b2 != 0) {
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            k67 k67Var2 = (k67) arrayList2.get(i3);
                            if (k67Var2 != d2) {
                                byte b7 = k67Var2.c;
                                byte b8 = d2.c;
                                if (b7 <= b8 && k67Var2.d >= b8) {
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            default:
                r87 r87Var = (r87) callback;
                s67 s67Var2 = (s67) r87Var.N.get((A() - 1) - i);
                n67 j = r87Var.j(s67Var2);
                if (j != null) {
                    ArrayList arrayList3 = j.e;
                    k67 d3 = j.d(s67Var2);
                    if (d3.a != d3.b && (b3 = d3.c) == d3.d && b3 != 0) {
                        int size4 = arrayList3.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            k67 k67Var3 = (k67) arrayList3.get(i4);
                            if (k67Var3 != d3) {
                                byte b9 = k67Var3.c;
                                byte b10 = d3.c;
                                if (b9 <= b10 && k67Var3.d >= b10) {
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
