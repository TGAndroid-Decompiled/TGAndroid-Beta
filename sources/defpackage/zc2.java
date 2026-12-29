package defpackage;

import android.graphics.Path;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_keyboard;
public final class zc2 {
    public final pd2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public zc2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        pd2 pd2Var = this.a;
        ArrayList arrayList = pd2Var.O5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int V1 = (int) pd2Var.V1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = pd2Var.getWidthForButtons();
                if (pd2Var.W5.c4()) {
                    M = (pd2Var.getMeasuredWidth() - widthForButtons) - nm.M(10.0f);
                } else if (pd2Var.E2()) {
                    M = pd2Var.getCompactLeft();
                } else {
                    int i2 = pd2Var.V6;
                    if (pd2Var.I6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + nm.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    sq0 sq0Var = (sq0) arrayList.get(i3);
                    int M2 = (sq0Var.d + pd2Var.m7) - nm.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (sq0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (sq0Var.e * f3) + f4 && V1 >= M2 && V1 <= sq0Var.f + M2) {
                        pd2Var.T5 = i3;
                        pd2Var.B2();
                        if (sq0Var.s == null) {
                            qw9 W = yle.W(yle.u0(yle.Yc, pd2Var.Dc), 6, 6);
                            sq0Var.s = W;
                            W.setCallback(pd2Var);
                            qw9 qw9Var = sq0Var.s;
                            int i4 = ((int) (sq0Var.c * f3)) + M;
                            qw9Var.setBounds(i4, M2, ((int) (sq0Var.e * f3)) + i4, sq0Var.f + M2);
                        }
                        sq0Var.s.setHotspot(f2, V1);
                        sq0Var.s.setState(pd2Var.Q2);
                        sq0Var.c(!sq0Var.m);
                        pd2Var.postDelayed(new xe(this, pd2Var.T5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (pd2Var.T5 != -1) {
                    pd2Var.playSoundEffect(0);
                    sq0 sq0Var2 = (sq0) arrayList.get(pd2Var.T5);
                    qw9 qw9Var2 = sq0Var2.s;
                    if (qw9Var2 != null) {
                        qw9Var2.setState(StateSet.NOTHING);
                    }
                    sq0Var2.c(false);
                    if (pd2Var.W5.r1) {
                        Toast.makeText(pd2Var.getContext(), fj6.M0(2131748136, null), 1).show();
                    } else {
                        id2 id2Var = pd2Var.Eb;
                        if (id2Var != null && !sq0Var2.m) {
                            es0 es0Var = sq0Var2.j;
                            if (es0Var != null) {
                                id2Var.G1(pd2Var, es0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = sq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    id2Var.P0(pd2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    pd2Var.T5 = -1;
                    pd2Var.B2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = pd2Var.T5) != -1) {
                sq0 sq0Var3 = (sq0) arrayList.get(i);
                qw9 qw9Var3 = sq0Var3.s;
                if (qw9Var3 != null) {
                    qw9Var3.setState(StateSet.NOTHING);
                }
                sq0Var3.c(false);
                pd2Var.T5 = -1;
                pd2Var.B2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r24, java.util.ArrayList r25, int r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.dc7 r32, defpackage.ne r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc2.c(dc7, ne, int, boolean):void");
    }
}
