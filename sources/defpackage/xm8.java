package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class xm8 implements ukc {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public xm8(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                an8 an8Var = (an8) callback;
                ArrayList arrayList = an8Var.n1;
                if (((xn8) arrayList.get(i)).a == 0) {
                    an8Var.H1.setTitle(sc6.M0(2131751306, null));
                    an8Var.H1.requestLayout();
                } else if (((xn8) arrayList.get(i)).a == 14) {
                    an8Var.H1.setTitle(sc6.M0(2131743452, null));
                    an8Var.H1.requestLayout();
                } else if (((xn8) arrayList.get(i)).a == 40) {
                    an8Var.H1.setTitle(sc6.M0(2131750794, null));
                    an8Var.H1.requestLayout();
                } else if (((xn8) arrayList.get(i)).a == 28) {
                    an8Var.H1.setTitle(sc6.M0(2131743897, null));
                    an8Var.H1.requestLayout();
                }
                d();
                return;
            default:
                cfb cfbVar = (cfb) this.b;
                seb sebVar = (seb) callback;
                m88 currentPeerView = sebVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    i88 i88Var = sebVar.C0;
                    teb tebVar = (teb) i88Var;
                    tebVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    sebVar.F();
                    yeb yebVar = cfbVar.u0;
                    if (yebVar != null) {
                        if (i < 3) {
                            yebVar.f(false);
                            return;
                        } else if (i > sebVar.A0.b() - 4) {
                            cfbVar.u0.f(true);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        int i3;
        int i4;
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                zw0 zw0Var = (zw0) this.b;
                zw0Var.b = f;
                zw0Var.c = i;
                zw0Var.invalidate();
                an8 an8Var = (an8) callback;
                an8Var.A1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                an8Var.B1 = i3;
                an8Var.C1 = f;
                d();
                return;
            default:
                seb sebVar = (seb) callback;
                sebVar.J0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                sebVar.K0 = i4;
                sebVar.L0 = f;
                long j = pdc.h(sebVar.z0).n;
                int i5 = sebVar.J0;
                if (i5 >= 0 && (sebVar.y0 != null ? sebVar.x0 == j : !(i5 >= sebVar.B0.size() || ((Long) sebVar.B0.get(sebVar.J0)).longValue() != j))) {
                    ((teb) sebVar.C0).d(1.0f - sebVar.L0);
                    return;
                }
                int i6 = sebVar.K0;
                if (i6 >= 0 && (sebVar.y0 != null ? sebVar.x0 == j : !(i6 >= sebVar.B0.size() || ((Long) sebVar.B0.get(sebVar.K0)).longValue() != j))) {
                    ((teb) sebVar.C0).d(sebVar.L0);
                    return;
                }
                ((teb) sebVar.C0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                seb sebVar = (seb) this.c;
                ((teb) sebVar.C0).d.U();
                Runnable runnable = sebVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    sebVar.H0 = null;
                }
                sebVar.G0 = i;
                cfb cfbVar = sebVar.S0;
                if (cfbVar.o0.G0 == 1) {
                    gl.r(cfbVar.b1);
                    return;
                }
                return;
        }
    }

    public final void d() {
        float f;
        boolean z;
        boolean z2;
        byte b;
        byte b2;
        an8 an8Var = (an8) this.c;
        wm8 wm8Var = an8Var.r1;
        ArrayList arrayList = an8Var.n1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= wm8Var.getChildCount()) {
                break;
            }
            zm8 zm8Var = (zm8) wm8Var.getChildAt(i);
            if (!an8Var.v1 || !(zm8Var.f instanceof nm8)) {
                int i2 = zm8Var.a;
                sw7 sw7Var = zm8Var.e;
                if (i2 == an8Var.A1) {
                    f = (-zm8Var.getMeasuredWidth()) * an8Var.C1;
                    sw7Var.setOffset(f);
                } else if (i2 == an8Var.B1) {
                    f = ((-zm8Var.getMeasuredWidth()) * an8Var.C1) + zm8Var.getMeasuredWidth();
                    sw7Var.setOffset(f);
                } else {
                    sw7Var.setOffset(zm8Var.getMeasuredWidth());
                }
            }
            if (zm8Var.f instanceof nm8) {
                zm8Var.setTranslationX(-f);
                zm8Var.b.setTranslationX(f);
                zm8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = an8Var.A1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((xn8) arrayList.get(an8Var.A1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = an8Var.B1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((xn8) arrayList.get(an8Var.B1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                an8Var.p1 = 1.0f;
                float f2 = an8Var.C1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                an8Var.o1 = f;
                an8Var.q1 = true;
            } else {
                f = 1.0f - an8Var.C1;
                an8Var.o1 = f;
                an8Var.p1 = f;
                an8Var.q1 = true;
            }
        } else if (z2) {
            f = an8Var.C1;
            an8Var.o1 = f;
            an8Var.p1 = f;
            an8Var.q1 = false;
        } else {
            an8Var.o1 = 0.0f;
            an8Var.p1 = 0.0f;
            an8Var.q1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != an8Var.E1) {
            an8Var.E1 = i5;
            an8Var.s1.invalidate();
            gl.d3(new om8(this, (byte) 1));
        }
    }

    private final void e(int i) {
    }
}
