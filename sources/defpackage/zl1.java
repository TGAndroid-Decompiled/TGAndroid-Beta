package defpackage;

import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class zl1 implements yjf {
    public final byte a;
    public final wu1 b;

    public zl1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.nc(true, false);
                if (((Boolean) obj).booleanValue()) {
                    wu1Var.finishFragment();
                    return;
                }
                return;
            case 1:
                wu1Var.Da((String) obj, false);
                return;
            case 2:
            case 10:
                wu1Var.wc((ha7) obj);
                return;
            case 3:
                osd osdVar = (osd) obj;
                if (osdVar != null) {
                    wu1Var.W1 = osdVar;
                    wu1Var.getMessagesController().I0().G(wu1Var.q6, osdVar, new zl1(wu1Var, (byte) 4));
                    return;
                }
                return;
            case 4:
                wu1Var.X1 = (vh1) obj;
                return;
            case 5:
                View view = (View) obj;
                if (view instanceof hc2) {
                    hc2 hc2Var = (hc2) view;
                    hc2Var.e7 = wu1Var.a8();
                    hc2Var.f7 = wu1Var.p8();
                    boolean o8 = wu1Var.o8();
                    if (hc2Var.g7 != o8) {
                        hc2Var.g7 = o8;
                        wu1Var.E0.getClass();
                        int U = RecyclerView.U(view);
                        hc2Var.L6 = true;
                        hc2Var.forceLayout();
                        if (U >= 0) {
                            wu1Var.H0.g(U);
                        }
                    }
                    hc2Var.h7 = wu1Var.w7();
                    int x7 = wu1Var.x7();
                    if (hc2Var.i7 != x7) {
                        hc2Var.i7 = x7;
                        hc2Var.A4();
                        hc2Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof wl1) {
                    wl1 wl1Var = (wl1) view;
                    wl1Var.H = wu1Var.a8();
                    wl1Var.L = wu1Var.p8();
                    int x72 = wu1Var.x7();
                    if (wl1Var.M != x72) {
                        wl1Var.M = x72;
                        wl1Var.invalidate();
                        return;
                    }
                    return;
                } else if (view instanceof if2) {
                    ((if2) view).getTextView().setTranslationX(wu1Var.x7() / 2.0f);
                    return;
                } else if (view instanceof cq0) {
                    view.invalidate();
                    return;
                } else if (view instanceof sr0) {
                    view.invalidate();
                    return;
                } else {
                    return;
                }
            case 6:
                Long l = (Long) obj;
                z7f z7fVar = wu1Var.k2;
                if (z7fVar != null) {
                    z7fVar.k(l.longValue(), true);
                    return;
                }
                return;
            case 7:
                Uri uri = (Uri) obj;
                if (wu1Var.getParentActivity() != null && wu1Var.fragmentView != null) {
                    j41.b0(wu1Var).o(i41.h, wu1Var.Na).j();
                    return;
                }
                return;
            case 8:
                fr2 fr2Var = wu1Var.j0;
                fr2Var.c.add(((t7) obj).getIconView());
                return;
            case 9:
                ha7 ha7Var = (ha7) obj;
                wu1 wu1Var2 = this.b;
                wu1Var2.D5 = ha7Var;
                wu1Var2.M5.k.suggested_post = ha7Var.c();
                wu1Var2.rc(true, null, wu1Var2.M5, null, null, true, 0, null, false, 0L, null, true);
                return;
            default:
                int intValue = ((Integer) obj).intValue();
                int i = wu1.Yd;
                wu1Var.eb(intValue);
                return;
        }
    }
}
