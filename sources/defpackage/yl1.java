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
                view.post((vf7) obj);
                return;
            case 2:
                ((hw1) obj).Uc();
                return;
            case 3:
                dz dzVar = ((b32) obj).b;
                if (dzVar != null) {
                    if (i != i5 || i2 != i6 || i3 != i7 || i4 != i8) {
                        dzVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                d25 d25Var = (d25) obj;
                if (i4 - i2 != i8 - i6) {
                    am.f3(new s15(d25Var, (byte) 2));
                    return;
                }
                return;
            case 5:
                p73 p73Var = (p73) obj;
                if (i4 - i2 != i8 - i6) {
                    p73Var.post(new cb5(p73Var, (byte) 16));
                    return;
                }
                return;
            case 6:
                uz5 uz5Var = (uz5) obj;
                if (uz5Var.G()) {
                    uz5Var.R();
                    return;
                }
                return;
            case 7:
                ((f36) obj).d();
                return;
            case 8:
                ((bl9) obj).k0(i, i3, i5, i7);
                return;
            case 9:
                ((p98) obj).run();
                return;
            case 10:
                ((cv9) obj).c0();
                return;
            case 11:
                ((mja) obj).q0();
                return;
            case 12:
                era eraVar = (era) obj;
                if (i4 - i2 != i8 - i6 && eraVar.S1 != 0) {
                    view.post(new cna(eraVar, (byte) 2));
                    return;
                }
                return;
            case 13:
                ccb ccbVar = (ccb) obj;
                a99 a99Var = ccbVar.h;
                if (a99Var != null && a99Var.getLayout() != null) {
                    ccbVar.G = a99Var.getLayout().getLineWidth(0);
                    return;
                }
                return;
            case 14:
                k1d k1dVar = (k1d) obj;
                if (i3 - i != i7 - i5 || i4 - i2 != i8 - i6) {
                    for (j1d j1dVar : k1dVar.f.values()) {
                        j1dVar.K = false;
                    }
                    k1dVar.h0();
                    return;
                }
                return;
            default:
                n1d n1dVar = (n1d) obj;
                if (i4 - i2 < i8 - i6) {
                    ArrayList arrayList = n1dVar.w;
                    int size = arrayList.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj2 = arrayList.get(i9);
                        i9++;
                        t3d t3dVar = (t3d) obj2;
                        if (t3dVar.hasFocus()) {
                            t3dVar.requestRectangleOnScreen(new Rect(0, 0, t3dVar.getWidth(), t3dVar.getHeight()), true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }
}
