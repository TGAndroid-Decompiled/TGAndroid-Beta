package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class xc2 {
    public final ld2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public xc2(ld2 ld2Var) {
        this.a = ld2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        ld2 ld2Var = this.a;
        ArrayList arrayList = ld2Var.L5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int P1 = (int) ld2Var.P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = ld2Var.getWidthForButtons();
                if (ld2Var.T5.O3()) {
                    M = (ld2Var.getMeasuredWidth() - widthForButtons) - ol.M(10.0f);
                } else if (ld2Var.v2()) {
                    M = ld2Var.getCompactLeft();
                } else {
                    int i2 = ld2Var.Q6;
                    if (ld2Var.F6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + ol.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    tp0 tp0Var = (tp0) arrayList.get(i3);
                    int M2 = (tp0Var.d + ld2Var.h7) - ol.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (tp0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (tp0Var.e * f3) + f4 && P1 >= M2 && P1 <= tp0Var.f + M2) {
                        ld2Var.Q5 = i3;
                        ld2Var.r2();
                        if (tp0Var.s == null) {
                            eg0 Y = xtb.Y(xtb.v0(xtb.ed, ld2Var.gc), 6, 6);
                            tp0Var.s = Y;
                            Y.setCallback(ld2Var);
                            eg0 eg0Var = tp0Var.s;
                            int i4 = ((int) (tp0Var.c * f3)) + M;
                            eg0Var.setBounds(i4, M2, ((int) (tp0Var.e * f3)) + i4, tp0Var.f + M2);
                        }
                        tp0Var.s.setHotspot(f2, P1);
                        tp0Var.s.setState(ld2Var.N2);
                        tp0Var.c(!tp0Var.m);
                        ld2Var.postDelayed(new ge(this, ld2Var.Q5, (byte) 27), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (ld2Var.Q5 != -1) {
                    ld2Var.playSoundEffect(0);
                    tp0 tp0Var2 = (tp0) arrayList.get(ld2Var.Q5);
                    eg0 eg0Var2 = tp0Var2.s;
                    if (eg0Var2 != null) {
                        eg0Var2.setState(StateSet.NOTHING);
                    }
                    tp0Var2.c(false);
                    if (ld2Var.T5.r1) {
                        Toast.makeText(ld2Var.getContext(), pf6.M0(2131748273, null), 1).show();
                    } else {
                        fd2 fd2Var = ld2Var.ib;
                        if (fd2Var != null && !tp0Var2.m) {
                            fr0 fr0Var = tp0Var2.j;
                            if (fr0Var != null) {
                                fd2Var.y1(ld2Var, fr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = tp0Var2.i;
                                if (keyboardInlineButton != null) {
                                    fd2Var.I0(ld2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    ld2Var.Q5 = -1;
                    ld2Var.r2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = ld2Var.Q5) != -1) {
                tp0 tp0Var3 = (tp0) arrayList.get(i);
                eg0 eg0Var3 = tp0Var3.s;
                if (eg0Var3 != null) {
                    eg0Var3.setState(StateSet.NOTHING);
                }
                tp0Var3.c(false);
                ld2Var.Q5 = -1;
                ld2Var.r2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r22, java.util.ArrayList r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.t87 r32, defpackage.ld r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc2.c(t87, ld, int, boolean):void");
    }
}
