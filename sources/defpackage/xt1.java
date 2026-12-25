package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xt1 extends fo9 {
    public final wx1 a;

    public xt1(wx1 wx1Var) {
        this.a = wx1Var;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, so9 so9Var) {
        float[] fArr;
        wx1 wx1Var;
        ew1 ew1Var;
        qh7 qh7Var;
        boolean z;
        boolean z2;
        int i;
        int i2 = 0;
        rect.bottom = 0;
        rect.top = 0;
        if ((view instanceof do1) && xwa.B0) {
            int M = cn.M(2.0f);
            rect.bottom = M;
            rect.top = M;
        } else if (view instanceof dg2) {
            dg2 dg2Var = (dg2) view;
            if (xwa.B0 && (ew1Var = (wx1Var = this.a).H0) != null) {
                ArrayList G = ew1Var.G();
                int U = RecyclerView.U(view) - wx1Var.H0.N;
                lh7 currentMessagesGroup = dg2Var.getCurrentMessagesGroup();
                ih7 currentPosition = dg2Var.getCurrentPosition();
                if (U >= 0 && currentMessagesGroup != null && currentPosition != null && !currentMessagesGroup.n && !currentMessagesGroup.i && (currentPosition.l & 4) != 0) {
                    U += Math.max(0, currentMessagesGroup.e.indexOf(currentPosition));
                }
                boolean z3 = true;
                if (U >= 0 && (i = U + 1) < G.size()) {
                    qh7Var = (qh7) G.get(i);
                } else {
                    qh7Var = null;
                }
                if (qh7Var != null && !qh7Var.l0 && qh7Var.a4()) {
                    z = true;
                } else {
                    z = false;
                }
                dg2Var.setCompactAfterOwn(z);
                if (qh7Var != null && !qh7Var.l0 && !(qh7Var.k instanceof TLRPC.TL_messageService)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                dg2Var.setCompactAfterService(z2);
                if (qh7Var == null || qh7Var.D != 6) {
                    z3 = false;
                }
                dg2Var.setCompactAfterUnread(z3);
            }
            rect.top = dg2Var.getCompactMessageSpacing();
            lh7 currentMessagesGroup2 = dg2Var.getCurrentMessagesGroup();
            if (currentMessagesGroup2 != null) {
                ArrayList arrayList = currentMessagesGroup2.e;
                ih7 currentPosition2 = dg2Var.getCurrentPosition();
                if (currentPosition2 != null && currentPosition2.m != null) {
                    Point point = cn.q;
                    float max = Math.max(point.x, point.y) * 0.5f;
                    int extraInsetHeight = dg2Var.getExtraInsetHeight();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= currentPosition2.m.length) {
                            break;
                        }
                        extraInsetHeight += (int) Math.ceil(fArr[i3] * max);
                        i3++;
                    }
                    int round = (Math.round(cn.p * 7.0f) * (currentPosition2.d - currentPosition2.c)) + extraInsetHeight;
                    int size = arrayList.size();
                    while (true) {
                        if (i2 < size) {
                            ih7 ih7Var = (ih7) arrayList.get(i2);
                            byte b = ih7Var.c;
                            byte b2 = currentPosition2.c;
                            if (b == b2 && ((ih7Var.a != currentPosition2.a || ih7Var.b != currentPosition2.b || b != b2 || ih7Var.d != currentPosition2.d) && b == b2)) {
                                round = hd9.f(4.0f, (int) Math.ceil(max * ih7Var.f), round);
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
