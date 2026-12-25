package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class x09 implements w3d {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public x09(KeyEvent.Callback callback, Object obj, byte b) {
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
                a19 a19Var = (a19) callback;
                ArrayList arrayList = a19Var.m1;
                if (((w19) arrayList.get(i)).a == 0) {
                    a19Var.G1.setTitle(uo6.M0(2131751272, null));
                    a19Var.G1.requestLayout();
                } else if (((w19) arrayList.get(i)).a == 14) {
                    a19Var.G1.setTitle(uo6.M0(2131743254, null));
                    a19Var.G1.requestLayout();
                } else if (((w19) arrayList.get(i)).a == 40) {
                    a19Var.G1.setTitle(uo6.M0(2131750760, null));
                    a19Var.G1.requestLayout();
                } else if (((w19) arrayList.get(i)).a == 28) {
                    a19Var.G1.setTitle(uo6.M0(2131743701, null));
                    a19Var.G1.requestLayout();
                }
                d();
                return;
            default:
                nvb nvbVar = (nvb) this.b;
                dvb dvbVar = (dvb) callback;
                jm8 currentPeerView = dvbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    fm8 fm8Var = dvbVar.F0;
                    evb evbVar = (evb) fm8Var;
                    evbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    dvbVar.F();
                    jvb jvbVar = nvbVar.x0;
                    if (jvbVar != null) {
                        if (i < 3) {
                            jvbVar.h(false);
                            return;
                        } else if (i > dvbVar.D0.b() - 4) {
                            nvbVar.x0.h(true);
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
                tz0 tz0Var = (tz0) this.b;
                tz0Var.b = f;
                tz0Var.c = i;
                tz0Var.invalidate();
                a19 a19Var = (a19) callback;
                a19Var.z1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                a19Var.A1 = i3;
                a19Var.B1 = f;
                d();
                return;
            default:
                dvb dvbVar = (dvb) callback;
                dvbVar.M0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                dvbVar.N0 = i4;
                dvbVar.O0 = f;
                long j = yuc.h(dvbVar.C0).n;
                int i5 = dvbVar.M0;
                if (i5 >= 0 && (dvbVar.B0 != null ? dvbVar.A0 == j : !(i5 >= dvbVar.E0.size() || ((Long) dvbVar.E0.get(dvbVar.M0)).longValue() != j))) {
                    ((evb) dvbVar.F0).d(1.0f - dvbVar.O0);
                    return;
                }
                int i6 = dvbVar.N0;
                if (i6 >= 0 && (dvbVar.B0 != null ? dvbVar.A0 == j : !(i6 >= dvbVar.E0.size() || ((Long) dvbVar.E0.get(dvbVar.N0)).longValue() != j))) {
                    ((evb) dvbVar.F0).d(dvbVar.O0);
                    return;
                }
                ((evb) dvbVar.F0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                dvb dvbVar = (dvb) this.c;
                ((evb) dvbVar.F0).d.U();
                Runnable runnable = dvbVar.K0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    dvbVar.K0 = null;
                }
                dvbVar.J0 = i;
                nvb nvbVar = dvbVar.V0;
                if (nvbVar.r0.J0 == 1) {
                    cn.r(nvbVar.e1);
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
        a19 a19Var = (a19) this.c;
        w09 w09Var = a19Var.q1;
        ArrayList arrayList = a19Var.m1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= w09Var.getChildCount()) {
                break;
            }
            z09 z09Var = (z09) w09Var.getChildAt(i);
            if (!a19Var.u1 || !(z09Var.f instanceof n09)) {
                int i2 = z09Var.a;
                oa8 oa8Var = z09Var.e;
                if (i2 == a19Var.z1) {
                    f = (-z09Var.getMeasuredWidth()) * a19Var.B1;
                    oa8Var.setOffset(f);
                } else if (i2 == a19Var.A1) {
                    f = ((-z09Var.getMeasuredWidth()) * a19Var.B1) + z09Var.getMeasuredWidth();
                    oa8Var.setOffset(f);
                } else {
                    oa8Var.setOffset(z09Var.getMeasuredWidth());
                }
            }
            if (z09Var.f instanceof n09) {
                z09Var.setTranslationX(-f);
                z09Var.b.setTranslationX(f);
                z09Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = a19Var.z1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((w19) arrayList.get(a19Var.z1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = a19Var.A1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((w19) arrayList.get(a19Var.A1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                a19Var.o1 = 1.0f;
                float f2 = a19Var.B1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                a19Var.n1 = f;
                a19Var.p1 = true;
            } else {
                f = 1.0f - a19Var.B1;
                a19Var.n1 = f;
                a19Var.o1 = f;
                a19Var.p1 = true;
            }
        } else if (z2) {
            f = a19Var.B1;
            a19Var.n1 = f;
            a19Var.o1 = f;
            a19Var.p1 = false;
        } else {
            a19Var.n1 = 0.0f;
            a19Var.o1 = 0.0f;
            a19Var.p1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != a19Var.D1) {
            a19Var.D1 = i5;
            a19Var.r1.invalidate();
            cn.g3(new uo8(this, (byte) 23));
        }
    }

    private final void e(int i) {
    }
}
