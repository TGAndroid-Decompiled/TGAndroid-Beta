package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class xm1 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public xm1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        TextView textView;
        TextView textView2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ym1 ym1Var = (ym1) obj;
                ym1Var.c.setPivotX(textView.getMeasuredWidth() * 0.7f);
                ym1Var.b.setPivotX(textView2.getMeasuredWidth() * 0.7f);
                return;
            case 1:
                view.post((nm7) obj);
                return;
            case 2:
                ((zw1) obj).Yc();
                return;
            case 3:
                jz jzVar = ((d42) obj).b;
                if (jzVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        jzVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                y65 y65Var = (y65) obj;
                if (i4 - i2 != i8 - i6) {
                    cm.f3(new n65(y65Var, (byte) 2));
                    return;
                }
                return;
            case 5:
                g93 g93Var = (g93) obj;
                if (i4 - i2 != i8 - i6) {
                    g93Var.post(new ff5(g93Var, (byte) 18));
                    return;
                }
                return;
            case 6:
                y56 y56Var = (y56) obj;
                if (y56Var.G()) {
                    y56Var.R();
                    return;
                }
                return;
            case 7:
                ((k96) obj).d();
                return;
            case 8:
                ((es9) obj).run();
                return;
            case 9:
                ((o3a) obj).d0();
                return;
            case 10:
                ((ata) obj).w0();
                return;
            case 11:
                m0b m0bVar = (m0b) obj;
                if (i4 - i2 != i8 - i6 && m0bVar.B1 != 0) {
                    view.post(new pwa(m0bVar, (byte) 2));
                    return;
                }
                return;
            case 12:
                nlb nlbVar = (nlb) obj;
                ch9 ch9Var = nlbVar.h;
                if (ch9Var != null && ch9Var.getLayout() != null) {
                    nlbVar.J = ch9Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 13:
                zdd zddVar = (zdd) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (ydd yddVar : zddVar.f.values()) {
                        yddVar.K = false;
                    }
                    zddVar.h0();
                    return;
                }
                return;
            default:
                ced cedVar = (ced) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = cedVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        igd igdVar = (igd) obj2;
                        if (igdVar.hasFocus()) {
                            igdVar.requestRectangleOnScreen(new Rect(0, 0, igdVar.getWidth(), igdVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
