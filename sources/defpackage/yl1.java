package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
public final class yl1 implements View.OnLayoutChangeListener {
    public final byte a;
    public final Object b;

    public yl1(Object obj, byte b) {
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
                zl1 zl1Var = (zl1) obj;
                zl1Var.c.setPivotX(textView.getMeasuredWidth() * 0.7f);
                zl1Var.b.setPivotX(textView2.getMeasuredWidth() * 0.7f);
                return;
            case 1:
                view.post((di7) obj);
                return;
            case 2:
                ((zv1) obj).Vc();
                return;
            case 3:
                ez ezVar = ((u22) obj).b;
                if (ezVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        ezVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                e35 e35Var = (e35) obj;
                if (i4 - i2 != i8 - i6) {
                    bm.g3(new u25(e35Var, (byte) 2));
                    return;
                }
                return;
            case 5:
                y73 y73Var = (y73) obj;
                if (i4 - i2 != i8 - i6) {
                    y73Var.post(new ya5(y73Var, (byte) 18));
                    return;
                }
                return;
            case 6:
                g16 g16Var = (g16) obj;
                if (g16Var.G()) {
                    g16Var.R();
                    return;
                }
                return;
            case 7:
                ((r46) obj).d();
                return;
            case 8:
                ((za9) obj).run();
                return;
            case 9:
                ((ky9) obj).c0();
                return;
            case 10:
                ((bna) obj).q0();
                return;
            case 11:
                kua kuaVar = (kua) obj;
                if (i4 - i2 != i8 - i6 && kuaVar.A1 != 0) {
                    view.post(new qqa(kuaVar, (byte) 1));
                    return;
                }
                return;
            case 12:
                qfb qfbVar = (qfb) obj;
                cc9 cc9Var = qfbVar.h;
                if (cc9Var != null && cc9Var.getLayout() != null) {
                    qfbVar.G = cc9Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 13:
                dpc dpcVar = (dpc) obj;
                if (i4 - i2 != i8 - i6) {
                    bm.g3(new yoc(dpcVar, (byte) 1));
                    return;
                }
                return;
            case 14:
                x6d x6dVar = (x6d) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (w6d w6dVar : x6dVar.f.values()) {
                        w6dVar.K = false;
                    }
                    x6dVar.h0();
                    return;
                }
                return;
            default:
                b7d b7dVar = (b7d) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = b7dVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        h9d h9dVar = (h9d) obj2;
                        if (h9dVar.hasFocus()) {
                            h9dVar.requestRectangleOnScreen(new Rect(0, 0, h9dVar.getWidth(), h9dVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
