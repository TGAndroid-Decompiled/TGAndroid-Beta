package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class yo9 implements ht9 {
    public final op9 a;

    public yo9(op9 op9Var) {
        this.a = op9Var;
    }

    public final int a(ql0 ql0Var) {
        float f;
        int i;
        ArrayList arrayList = this.a.u3;
        int indexOf = arrayList.indexOf(ql0Var);
        if (indexOf >= 0 && (i = indexOf + 1) < arrayList.size() && ((ql0) arrayList.get(i)).c > 0) {
            f = 5.0f;
        } else {
            f = 11.0f;
        }
        return ul.M(f);
    }

    public final int b(ql0 ql0Var) {
        float f;
        ArrayList arrayList = this.a.u3;
        int indexOf = arrayList.indexOf(ql0Var);
        if (indexOf > 0 && ((ql0) arrayList.get(indexOf - 1)).c > 0) {
            f = 2.0f;
        } else {
            f = 8.0f;
        }
        return ul.M(f);
    }

    public final void c(ql0 ql0Var, int i) {
        op9 op9Var = this.a;
        mp9 mp9Var = op9Var.q3;
        if (i == 7) {
            op9Var.b5(ql0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        op9Var.k4 = null;
        op9Var.l4 = ql0Var;
        co9 co9Var = op9Var.S3;
        if (co9Var != null) {
            co9Var.d();
        }
        if (ql0Var != null) {
            kt9.c(ql0Var.b, "");
            View J1 = op9Var.J1(ql0Var);
            if (J1 instanceof kt9) {
                ((kt9) J1).getEditText().setTextSilently("");
            }
        }
        co9 co9Var2 = op9Var.S3;
        if (co9Var2 != null) {
            co9Var2.h();
        }
        switch (i) {
            case 1:
                mp9Var.c(3);
                return;
            case 2:
                mp9Var.c(6);
                return;
            case 3:
                o92.o0(op9Var.getContext(), "", new cn7(op9Var, (byte) 29), op9Var.p3);
                return;
            case 4:
            case 5:
                mp9Var.c(1);
                return;
            case 6:
                op9Var.w3();
                return;
            default:
                return;
        }
    }

    public final void d(ql0 ql0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        op9 op9Var = this.a;
        if (z4) {
            if (ql0Var == null) {
                ql0Var = op9Var.h5();
            }
            if (ql0Var != null) {
                ArrayList arrayList = ql0Var.k;
                if (op9Var.u3.indexOf(ql0Var) >= 0 && !op9.A3(ql0Var) && !ql0Var.i) {
                    co9 co9Var = op9Var.S3;
                    if (co9Var != null) {
                        co9Var.d();
                    }
                    if (arrayList.isEmpty() && !kt9.n(ql0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        ql0Var.b = pageblockblockquote;
                    } else {
                        if (kt9.n(ql0Var.b)) {
                            long a = om9.a();
                            TL_iv.RichText h = kt9.h(ql0Var.b);
                            if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                op9Var.v3.put(Long.valueOf(a), h);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        ql0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(om9.a()));
                    }
                    op9Var.A4();
                    if (z3 && (op9Var.findFocus() instanceof en9)) {
                        op9Var.a2();
                        co9 co9Var2 = op9Var.S3;
                        if (co9Var2 != null) {
                            co9Var2.h();
                        }
                        op9Var.g3(ql0Var);
                        return;
                    }
                    op9Var.h3.O(false);
                    co9 co9Var3 = op9Var.S3;
                    if (co9Var3 != null) {
                        co9Var3.h();
                    }
                    op9Var.post(new so9(op9Var, ql0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        op9Var.b5(ql0Var, pageBlock, i, i2, z, z2);
    }
}
