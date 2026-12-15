package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class wq9 implements gv9 {
    public final mr9 a;

    public wq9(mr9 mr9Var) {
        this.a = mr9Var;
    }

    public final int a(wl0 wl0Var) {
        float f;
        int i;
        ArrayList arrayList = this.a.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf >= 0 && (i = indexOf + 1) < arrayList.size() && ((wl0) arrayList.get(i)).c > 0) {
            f = 5.0f;
        } else {
            f = 11.0f;
        }
        return bm.M(f);
    }

    public final int b(wl0 wl0Var) {
        float f;
        ArrayList arrayList = this.a.u3;
        int indexOf = arrayList.indexOf(wl0Var);
        if (indexOf > 0 && ((wl0) arrayList.get(indexOf - 1)).c > 0) {
            f = 2.0f;
        } else {
            f = 8.0f;
        }
        return bm.M(f);
    }

    public final void c(wl0 wl0Var, int i) {
        mr9 mr9Var = this.a;
        kr9 kr9Var = mr9Var.q3;
        if (i == 7) {
            mr9Var.b5(wl0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        mr9Var.k4 = null;
        mr9Var.l4 = wl0Var;
        aq9 aq9Var = mr9Var.S3;
        if (aq9Var != null) {
            aq9Var.d();
        }
        if (wl0Var != null) {
            jv9.c(wl0Var.b, "");
            View J1 = mr9Var.J1(wl0Var);
            if (J1 instanceof jv9) {
                ((jv9) J1).getEditText().setTextSilently("");
            }
        }
        aq9 aq9Var2 = mr9Var.S3;
        if (aq9Var2 != null) {
            aq9Var2.h();
        }
        switch (i) {
            case 1:
                kr9Var.i(3);
                return;
            case 2:
                kr9Var.i(6);
                return;
            case 3:
                q92.p0(mr9Var.getContext(), "", new kp9(mr9Var, (byte) 1), mr9Var.p3);
                return;
            case 4:
            case 5:
                kr9Var.i(1);
                return;
            case 6:
                mr9Var.w3();
                return;
            default:
                return;
        }
    }

    public final void d(wl0 wl0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        mr9 mr9Var = this.a;
        if (z4) {
            if (wl0Var == null) {
                wl0Var = mr9Var.h5();
            }
            if (wl0Var != null) {
                ArrayList arrayList = wl0Var.k;
                if (mr9Var.u3.indexOf(wl0Var) >= 0 && !mr9.A3(wl0Var) && !wl0Var.i) {
                    aq9 aq9Var = mr9Var.S3;
                    if (aq9Var != null) {
                        aq9Var.d();
                    }
                    if (arrayList.isEmpty() && !jv9.n(wl0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        wl0Var.b = pageblockblockquote;
                    } else {
                        if (jv9.n(wl0Var.b)) {
                            long a = ko9.a();
                            TL_iv.RichText h = jv9.h(wl0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                mr9Var.v3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        wl0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(ko9.a()));
                    }
                    mr9Var.A4();
                    if (z3 && (mr9Var.findFocus() instanceof bp9)) {
                        mr9Var.a2();
                        aq9 aq9Var2 = mr9Var.S3;
                        if (aq9Var2 != null) {
                            aq9Var2.h();
                        }
                        mr9Var.g3(wl0Var);
                        return;
                    }
                    mr9Var.h3.O(false);
                    aq9 aq9Var3 = mr9Var.S3;
                    if (aq9Var3 != null) {
                        aq9Var3.h();
                    }
                    mr9Var.post(new rq9(mr9Var, wl0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        mr9Var.b5(wl0Var, pageBlock, i, i2, z, z2);
    }
}
