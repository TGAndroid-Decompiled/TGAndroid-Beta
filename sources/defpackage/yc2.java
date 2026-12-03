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
    public final md2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public yc2(md2 md2Var) {
        this.a = md2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        float f;
        int M;
        md2 md2Var = this.a;
        ArrayList arrayList = md2Var.L5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int P1 = (int) md2Var.P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = md2Var.getWidthForButtons();
                if (md2Var.T5.P3()) {
                    M = (md2Var.getMeasuredWidth() - widthForButtons) - pl.M(10.0f);
                } else if (md2Var.v2()) {
                    M = md2Var.getCompactLeft();
                } else {
                    int i2 = md2Var.Q6;
                    if (md2Var.F6) {
                        f = 1.0f;
                    } else {
                        f = 7.0f;
                    }
                    M = i2 + pl.M(f);
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    up0 up0Var = (up0) arrayList.get(i3);
                    int M2 = (up0Var.d + md2Var.h7) - pl.M(2.0f);
                    float f2 = x;
                    float f3 = widthForButtons;
                    float f4 = (up0Var.c * f3) + M;
                    if (f2 >= f4 && f2 <= (up0Var.e * f3) + f4 && P1 >= M2 && P1 <= up0Var.f + M2) {
                        md2Var.Q5 = i3;
                        md2Var.r2();
                        if (up0Var.s == null) {
                            fg0 Y = wtb.Y(wtb.v0(wtb.ed, md2Var.gc), 6, 6);
                            up0Var.s = Y;
                            Y.setCallback(md2Var);
                            fg0 fg0Var = up0Var.s;
                            int i4 = ((int) (up0Var.c * f3)) + M;
                            fg0Var.setBounds(i4, M2, ((int) (up0Var.e * f3)) + i4, up0Var.f + M2);
                        }
                        up0Var.s.setHotspot(f2, P1);
                        up0Var.s.setState(md2Var.N2);
                        up0Var.c(!up0Var.m);
                        md2Var.postDelayed(new he(this, md2Var.Q5, (byte) 27), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (md2Var.Q5 != -1) {
                    md2Var.playSoundEffect(0);
                    up0 up0Var2 = (up0) arrayList.get(md2Var.Q5);
                    fg0 fg0Var2 = up0Var2.s;
                    if (fg0Var2 != null) {
                        fg0Var2.setState(StateSet.NOTHING);
                    }
                    up0Var2.c(false);
                    if (md2Var.T5.r1) {
                        Toast.makeText(md2Var.getContext(), qf6.M0(2131748273, null), 1).show();
                    } else {
                        gd2 gd2Var = md2Var.ib;
                        if (gd2Var != null && !up0Var2.m) {
                            gr0 gr0Var = up0Var2.j;
                            if (gr0Var != null) {
                                gd2Var.y1(md2Var, gr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = up0Var2.i;
                                if (keyboardInlineButton != null) {
                                    gd2Var.I0(md2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    md2Var.Q5 = -1;
                    md2Var.r2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = md2Var.Q5) != -1) {
                up0 up0Var3 = (up0) arrayList.get(i);
                fg0 fg0Var3 = up0Var3.s;
                if (fg0Var3 != null) {
                    fg0Var3.setState(StateSet.NOTHING);
                }
                up0Var3.c(false);
                md2Var.Q5 = -1;
                md2Var.r2();
            }
        }
        return false;
    }

    public final void b(android.graphics.Canvas r22, java.util.ArrayList r23, int r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.b(android.graphics.Canvas, java.util.ArrayList, int):void");
    }

    public final void c(defpackage.u87 r32, defpackage.md r33, int r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.c(u87, md, int, boolean):void");
    }
}
