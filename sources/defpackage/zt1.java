package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class zt1 extends fpe {
    public final byte c0;
    public final Object d0;

    public zt1(byte b, Context context, Object obj) {
        super(context, null);
        this.c0 = b;
        this.d0 = obj;
    }

    @Override
    public final void A(int i) {
        switch (this.c0) {
            case 0:
                if (i == 0) {
                    rx1 rx1Var = (rx1) this.d0;
                    if (rx1Var.L1) {
                        rx1Var.L1 = false;
                        rx1Var.J1.h.clear();
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final int H() {
        switch (this.c0) {
            case 10:
                return 12;
            default:
                return super.H();
        }
    }

    @Override
    public final boolean canScrollHorizontally(int i) {
        switch (this.c0) {
            case 4:
                return false;
            default:
                return super.canScrollHorizontally(i);
        }
    }

    @Override
    public final boolean f(android.view.MotionEvent r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt1.f(android.view.MotionEvent):boolean");
    }

    @Override
    public final boolean g(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() != 2) {
                    return true;
                }
                return false;
            case 4:
                y08 y08Var = (y08) this.d0;
                u08[] u08VarArr = y08Var.b;
                int length = u08VarArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        t08 t08Var = u08VarArr[i].h;
                        if (!g19.B(t08Var) || !t08Var.x3) {
                            i++;
                        }
                    } else if (!y08Var.f1(false)) {
                        return true;
                    }
                }
                return false;
            default:
                return super.g(motionEvent);
        }
    }

    @Override
    public final boolean h(MotionEvent motionEvent) {
        switch (this.c0) {
            case 1:
            case 4:
            case 7:
                return false;
            default:
                return super.h(motionEvent);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.c0) {
            case 0:
                return false;
            default:
                return super.onTouchEvent(motionEvent);
        }
    }

    @Override
    public final void s(View view, View view2, int i, int i2) {
        switch (this.c0) {
            case 8:
                ptb ptbVar = (ptb) this.d0;
                if (ptbVar.d) {
                    ptbVar.B0();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void t() {
        switch (this.c0) {
            case 1:
                if (getCurrentPosition() == 1) {
                    ((it2) this.d0).t1.d.j3.O(false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void u() {
        hh1 hh1Var;
        switch (this.c0) {
            case 4:
                y08 y08Var = (y08) this.d0;
                if (y08Var.Q && TextUtils.isEmpty(y08Var.U)) {
                    y08Var.E0();
                    return;
                }
                return;
            case 7:
                if ((getCurrentView() instanceof ys9) && (hh1Var = ((ys9) getCurrentView()).n) != null) {
                    an.x1(hh1Var);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void v(boolean z) {
        boolean z2;
        zt1 zt1Var;
        int i;
        byte b = this.c0;
        Object obj = this.d0;
        switch (b) {
            case 0:
                ((rx1) obj).E5();
                return;
            case 1:
                ((it2) obj).b.invalidate();
                return;
            case 2:
                y34 y34Var = (y34) obj;
                zt1 zt1Var2 = y34Var.o1;
                x34 x34Var = y34Var.p1;
                if (x34Var != null) {
                    x34Var.J = zt1Var2.getPositionAnimated();
                    x34Var.invalidate();
                }
                y34Var.b.invalidate();
                invalidate();
                y34.B1 = zt1Var2.getCurrentPosition();
                return;
            case 3:
                ((uy7) obj).b.invalidate();
                return;
            case 4:
                y08 y08Var = (y08) obj;
                m08 m08Var = y08Var.y;
                if (m08Var != null && (zt1Var = y08Var.x) != null && !m08Var.T) {
                    int currentPosition = zt1Var.getCurrentPosition();
                    float positionAnimated = y08Var.x.getPositionAnimated();
                    float f = currentPosition;
                    float abs = Math.abs(positionAnimated - f);
                    int i2 = (abs > 0.001f ? 1 : (abs == 0.001f ? 0 : -1));
                    m08 m08Var2 = y08Var.y;
                    if (i2 < 0) {
                        m08Var2.j(1.0f, currentPosition);
                    } else {
                        if (positionAnimated > f) {
                            i = currentPosition + 1;
                        } else {
                            i = currentPosition - 1;
                        }
                        m08Var2.j(abs, i);
                    }
                }
                y08Var.m2();
                int currentPosition2 = getCurrentPosition();
                y08Var.J1(currentPosition2);
                if (currentPosition2 != y08Var.k0 && (currentPosition2 == 0 || currentPosition2 == 1)) {
                    y08Var.k0 = currentPosition2;
                    if (!y08Var.l0) {
                        y08Var.m0 = true;
                        int h0 = y08.h0(y08Var);
                        if (currentPosition2 == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        p18 e = p18.e(h0);
                        if (e.c != z2) {
                            e.c = z2;
                            e.q(h0);
                            ?? tLMethod = new TLMethod();
                            tLMethod.open_added = z2;
                            ConnectionsManager.getInstance(h0).sendRequest(tLMethod, new vy0(h0, (byte) 4));
                        }
                    }
                }
                if (currentPosition2 != y08Var.h0) {
                    y08Var.h0 = currentPosition2;
                    y08Var.A1(currentPosition2);
                    y08Var.d2(currentPosition2);
                    y08Var.j2(currentPosition2, true);
                    y08Var.h2(true);
                    return;
                }
                return;
            case 5:
                yk8 yk8Var = (yk8) obj;
                float positionAnimated2 = yk8Var.M.getPositionAnimated();
                yk8Var.Q.setSelected(positionAnimated2);
                yk8Var.e.setProgressToGradient(1.0f - x0h.a((positionAnimated2 - 0.333333f) / 0.333333f, 0.0f, 1.0f));
                yk8Var.S0();
                rk8 N0 = yk8Var.N0();
                z71 z71Var = yk8Var.U;
                if (z71Var != null && N0 != null && N0 != yk8Var.V) {
                    yk8Var.V = N0;
                    ti4 ti4Var = N0.e;
                    z71Var.i((CharSequence) ti4Var.b, true, true);
                    yk8Var.U.g((SpannableStringBuilder) ti4Var.c, true);
                    return;
                }
                return;
            case 6:
                ((fz8) obj).e();
                return;
            case 7:
                ((zs9) obj).b.invalidate();
                return;
            case 8:
                ((ptb) obj).b.invalidate();
                return;
            case 9:
                ((nxd) obj).e();
                return;
            default:
                pxe pxeVar = (pxe) obj;
                pxeVar.u1();
                uze uzeVar = pxeVar.s0;
                if (uzeVar != null && uzeVar.l1) {
                    uzeVar.h0();
                    return;
                }
                return;
        }
    }

    @Override
    public final void x(int i) {
        k0f k0fVar;
        switch (this.c0) {
            case 10:
                pxe pxeVar = (pxe) this.d0;
                pxeVar.n0 = i;
                if (i != 1 && (k0fVar = pxeVar.r0) != null) {
                    k0fVar.b(false);
                }
                if (i == 1) {
                    pxeVar.A0.post(new xve(pxeVar, (byte) 9));
                    return;
                }
                return;
            default:
                return;
        }
    }

    public zt1(e eVar, Context context, krd krdVar, byte b) {
        super(context, krdVar);
        this.c0 = b;
        this.d0 = eVar;
    }
}
