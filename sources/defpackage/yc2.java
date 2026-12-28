package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class yc2 {
    public final od2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public yc2(od2 od2Var) {
        this.a = od2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        od2 od2Var = this.a;
        ArrayList arrayList = od2Var.O5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int T1 = (int) od2Var.T1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = od2Var.getWidthForButtons();
                if (od2Var.W5.b4()) {
                    M = (od2Var.getMeasuredWidth() - widthForButtons) - nm.M(10.0f);
                } else if (od2Var.C2()) {
                    M = od2Var.getCompactLeft();
                } else {
                    int i2 = od2Var.V6;
                    if (od2Var.I6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + nm.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    sq0 sq0Var = (sq0) arrayList.get(i3);
                    int M2 = (sq0Var.d + od2Var.m7) - nm.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (sq0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (sq0Var.e * f3) + f4 && T1 >= M2 && T1 <= sq0Var.f + M2) {
                        od2Var.T5 = i3;
                        od2Var.z2();
                        if (sq0Var.s == null) {
                            wu9 W = aje.W(aje.u0(aje.Yc, od2Var.pc), 6, 6);
                            sq0Var.s = W;
                            W.setCallback(od2Var);
                            wu9 wu9Var = sq0Var.s;
                            int i4 = ((int) (sq0Var.c * f3)) + M;
                            wu9Var.setBounds(i4, M2, ((int) (sq0Var.e * f3)) + i4, sq0Var.f + M2);
                        }
                        sq0Var.s.setHotspot(f2, T1);
                        sq0Var.s.setState(od2Var.Q2);
                        sq0Var.c(!sq0Var.m);
                        od2Var.postDelayed(new xe(this, od2Var.T5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (od2Var.T5 != -1) {
                    od2Var.playSoundEffect(0);
                    sq0 sq0Var2 = (sq0) arrayList.get(od2Var.T5);
                    wu9 wu9Var2 = sq0Var2.s;
                    if (wu9Var2 != null) {
                        wu9Var2.setState(StateSet.NOTHING);
                    }
                    sq0Var2.c(false);
                    if (od2Var.W5.r1) {
                        Toast.makeText(od2Var.getContext(), ki6.M0(2131748169, null), 1).show();
                    } else {
                        hd2 hd2Var = od2Var.rb;
                        if (hd2Var != null && !sq0Var2.m) {
                            es0 es0Var = sq0Var2.j;
                            if (es0Var != null) {
                                hd2Var.G1(od2Var, es0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = sq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    hd2Var.P0(od2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    od2Var.T5 = -1;
                    od2Var.z2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = od2Var.T5) != -1) {
                sq0 sq0Var3 = (sq0) arrayList.get(i);
                wu9 wu9Var3 = sq0Var3.s;
                if (wu9Var3 != null) {
                    wu9Var3.setState(StateSet.NOTHING);
                }
                sq0Var3.c(false);
                od2Var.T5 = -1;
                od2Var.z2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r24, java.util.ArrayList r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.xa7 r32, defpackage.ne r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.c(xa7, ne, int, boolean):void");
    }
}
