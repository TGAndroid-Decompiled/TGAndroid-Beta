package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zt1 extends fp9 {
    public final yx1 a;

    public zt1(yx1 yx1Var) {
        this.a = yx1Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        float[] fArr;
        yx1 yx1Var;
        gw1 gw1Var;
        fi7 fi7Var;
        boolean z;
        boolean z2;
        int i;
        int i2 = 0;
        rect.bottom = 0;
        rect.top = 0;
        if ((view instanceof fo1) && yxa.B0) {
            int M = cn.M(2.0f);
            rect.bottom = M;
            rect.top = M;
        } else if (view instanceof eg2) {
            eg2 eg2Var = (eg2) view;
            if (yxa.B0 && (gw1Var = (yx1Var = this.a).H0) != null) {
                ArrayList G = gw1Var.G();
                int U = RecyclerView.U(view) - yx1Var.H0.N;
                boolean z3 = true;
                if (U >= 0 && (i = U + 1) < G.size()) {
                    fi7Var = (fi7) G.get(i);
                } else {
                    fi7Var = null;
                }
                if (fi7Var != null && !fi7Var.l0 && fi7Var.a4()) {
                    z = true;
                } else {
                    z = false;
                }
                eg2Var.setCompactAfterOwn(z);
                if (fi7Var != null && !fi7Var.l0 && !(fi7Var.k instanceof TLRPC.TL_messageService)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                eg2Var.setCompactAfterService(z2);
                if (fi7Var == null || fi7Var.D != 6) {
                    z3 = false;
                }
                eg2Var.setCompactAfterUnread(z3);
            }
            rect.top = eg2Var.getCompactMessageSpacing();
            ai7 currentMessagesGroup = eg2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup != null) {
                ArrayList arrayList = currentMessagesGroup.e;
                xh7 currentPosition = eg2Var.getCurrentPosition();
                if (currentPosition != null && currentPosition.m != null) {
                    Point point = cn.q;
                    float max = Math.max(point.x, point.y) * 0.5f;
                    int extraInsetHeight = eg2Var.getExtraInsetHeight();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= currentPosition.m.length) {
                            break;
                        }
                        extraInsetHeight += (int) Math.ceil(fArr[i3] * max);
                        i3++;
                    }
                    int round = (Math.round(cn.p * 7.0f) * (currentPosition.d - currentPosition.c)) + extraInsetHeight;
                    int size = arrayList.size();
                    while (true) {
                        if (i2 < size) {
                            xh7 xh7Var = (xh7) arrayList.get(i2);
                            byte b = xh7Var.c;
                            byte b2 = currentPosition.c;
                            if (b == b2 && ((xh7Var.a != currentPosition.a || xh7Var.b != currentPosition.b || b != b2 || xh7Var.d != currentPosition.d) && b == b2)) {
                                round = dg9.f(4.0f, (int) Math.ceil(max * xh7Var.f), round);
                                break;
                            }
                            i2++;
                        } else {
                            break;
                        }
                    }
                    rect.bottom = -round;
                }
            }
        }
    }
}
