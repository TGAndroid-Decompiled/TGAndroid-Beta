package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class wp9 implements eu9 {
    public final mq9 a;

    public wp9(mq9 mq9Var) {
        this.a = mq9Var;
    }

    public final int a(nm0 nm0Var) {
        float f;
        int i;
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(nm0Var);
        if (indexOf >= 0 && (i = indexOf + 1) < arrayList.size() && ((nm0) arrayList.get(i)).c > 0) {
            f = 5.0f;
        } else {
            f = 11.0f;
        }
        return nm.M(f);
    }

    public final int b(nm0 nm0Var) {
        float f;
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(nm0Var);
        if (indexOf > 0 && ((nm0) arrayList.get(indexOf - 1)).c > 0) {
            f = 2.0f;
        } else {
            f = 8.0f;
        }
        return nm.M(f);
    }

    public final void c(nm0 nm0Var, int i) {
        mq9 mq9Var = this.a;
        kq9 kq9Var = mq9Var.s3;
        if (i == 7) {
            mq9Var.d5(nm0Var, new TL_iv.pageBlockButtonRow(), 0, 0, false, false);
            return;
        }
        mq9Var.m4 = null;
        mq9Var.n4 = nm0Var;
        bp9 bp9Var = mq9Var.U3;
        if (bp9Var != null) {
            bp9Var.d();
        }
        if (nm0Var != null) {
            hu9.c(nm0Var.b, "");
            View L1 = mq9Var.L1(nm0Var);
            if (L1 instanceof hu9) {
                ((hu9) L1).getEditText().setTextSilently("");
            }
        }
        bp9 bp9Var2 = mq9Var.U3;
        if (bp9Var2 != null) {
            bp9Var2.h();
        }
        switch (i) {
            case 1:
                kq9Var.t(3);
                return;
            case 2:
                kq9Var.t(6);
                return;
            case 3:
                h92.p0(mq9Var.getContext(), "", new mo9(mq9Var, (byte) 1), mq9Var.r3);
                return;
            case 4:
            case 5:
                kq9Var.t(1);
                return;
            case 6:
                mq9Var.y3();
                return;
            default:
                return;
        }
    }

    public final void d(nm0 nm0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = pageBlock instanceof TL_iv.pageBlockBlockquote;
        mq9 mq9Var = this.a;
        if (z4) {
            if (nm0Var == null) {
                nm0Var = mq9Var.j5();
            }
            if (nm0Var != null) {
                ArrayList arrayList = nm0Var.k;
                if (mq9Var.w3.indexOf(nm0Var) >= 0 && !mq9.C3(nm0Var) && !nm0Var.i) {
                    bp9 bp9Var = mq9Var.U3;
                    if (bp9Var != null) {
                        bp9Var.d();
                    }
                    if (arrayList.isEmpty() && !hu9.n(nm0Var.b)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.caption = new TL_iv.textEmpty();
                        nm0Var.b = pageblockblockquote;
                    } else {
                        if (hu9.n(nm0Var.b)) {
                            long a = nn9.a();
                            TL_iv.RichText i3 = hu9.i(nm0Var.b);
                            if (i3 != null && !(i3 instanceof TL_iv.textEmpty)) {
                                mq9Var.x3.put(Long.valueOf(a), i3);
                            }
                            arrayList.add(Long.valueOf(a));
                        }
                        nm0Var.b = new TL_iv.pageBlockParagraph();
                        arrayList.add(Long.valueOf(nn9.a()));
                    }
                    mq9Var.C4();
                    if (z3 && (mq9Var.findFocus() instanceof do9)) {
                        mq9Var.c2();
                        bp9 bp9Var2 = mq9Var.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.h();
                        }
                        mq9Var.i3(nm0Var);
                        return;
                    }
                    mq9Var.j3.O(false);
                    bp9 bp9Var3 = mq9Var.U3;
                    if (bp9Var3 != null) {
                        bp9Var3.h();
                    }
                    mq9Var.post(new rp9(mq9Var, nm0Var, (byte) 5));
                    return;
                }
                return;
            }
            return;
        }
        mq9Var.d5(nm0Var, pageBlock, i, i2, z, z2);
    }
}
