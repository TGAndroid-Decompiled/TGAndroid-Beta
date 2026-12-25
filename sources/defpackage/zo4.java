package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.ui.FiltersSetupActivity;
public final class zo4 extends g76 {
    public final byte e = 0;
    public final Runnable f = new yo4(this, (byte) 0);
    public final Object g;

    public zo4(FiltersSetupActivity filtersSetupActivity) {
        this.g = filtersSetupActivity;
    }

    @Override
    public final void a(RecyclerView recyclerView, vo9 vo9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, vo9Var);
                View view = vo9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(2131296421, null);
                return;
            default:
                super.a(recyclerView, vo9Var);
                View view2 = vo9Var.a;
                view2.setPressed(false);
                view2.setTag(2131296421, null);
                if (view2 instanceof aq4) {
                    ((aq4) view2).setDragging(false);
                    return;
                }
                return;
        }
    }

    @Override
    public final int f(RecyclerView recyclerView, vo9 vo9Var) {
        switch (this.e) {
            case 0:
                ap4 ap4Var = (ap4) this.g;
                if (cq7.w1(yuc.w0).S3() && (!ap4Var.n || (vo9Var.b() == 0 && ((vo4) ap4Var.h.get(0)).e && !yuc.h(yuc.w0).p()))) {
                    return g76.m(0, 0);
                }
                return g76.m(12, 0);
            default:
                if (vo9Var.f != 2) {
                    return g76.m(0, 0);
                }
                return g76.m(3, 0);
        }
    }

    @Override
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((ap4) this.g).n;
            default:
                return true;
        }
    }

    @Override
    public final boolean o(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2) {
        ip7 ip7Var;
        ip7 ip7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (cq7.w1(yuc.w0).S3() && ((vo9Var.b() == 0 || vo9Var2.b() == 0) && !yuc.h(yuc.w0).p())) {
                    return false;
                }
                ra2 ra2Var = ((ap4) obj).M;
                int b2 = vo9Var.b();
                int b3 = vo9Var2.b();
                ap4 ap4Var = (ap4) ra2Var.e;
                ArrayList arrayList = ap4Var.h;
                SparseIntArray sparseIntArray = ap4Var.p0;
                int size = arrayList.size();
                if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                    ArrayList V0 = cq7.w1(yuc.w0).V0();
                    ip7 ip7Var3 = (ip7) V0.get(b2);
                    ip7 ip7Var4 = (ip7) V0.get(b3);
                    int i = ip7Var3.f;
                    ip7Var3.f = ip7Var4.f;
                    ip7Var4.f = i;
                    V0.set(b2, ip7Var4);
                    V0.set(b3, ip7Var3);
                    vo4 vo4Var = (vo4) arrayList.get(b2);
                    vo4 vo4Var2 = (vo4) arrayList.get(b3);
                    int i2 = vo4Var.a;
                    vo4Var.a = vo4Var2.a;
                    vo4Var2.a = i2;
                    int i3 = sparseIntArray.get(b2);
                    sparseIntArray.put(b2, sparseIntArray.get(b3));
                    sparseIntArray.put(b3, i3);
                    ap4Var.N.m(vo4Var2.a, vo4Var.a);
                    int i4 = ap4Var.O;
                    if (i4 == b2) {
                        ap4Var.O = b3;
                        ap4Var.P = vo4Var.a;
                    } else if (i4 == b3) {
                        ap4Var.O = b2;
                        ap4Var.P = vo4Var2.a;
                    }
                    int i5 = ap4Var.v0;
                    if (i5 == b2) {
                        ap4Var.v0 = b3;
                        ap4Var.w0 = vo4Var.a;
                    } else if (i5 == b3) {
                        ap4Var.v0 = b2;
                        ap4Var.w0 = vo4Var2.a;
                    }
                    arrayList.set(b2, vo4Var2);
                    arrayList.set(b3, vo4Var);
                    ap4Var.o();
                    ap4Var.H = true;
                    ap4Var.J.setItemAnimator(ap4Var.x0);
                    ra2Var.j(b2, b3);
                }
                return true;
            default:
                if (vo9Var.f != vo9Var2.f) {
                    return false;
                }
                eq4 eq4Var = ((FiltersSetupActivity) obj).b;
                int b4 = vo9Var.b();
                int b5 = vo9Var2.b();
                FiltersSetupActivity filtersSetupActivity = eq4Var.e;
                int i6 = filtersSetupActivity.r;
                ArrayList arrayList2 = filtersSetupActivity.n;
                if (b4 >= i6 && b5 >= i6) {
                    cq4 cq4Var = (cq4) arrayList2.get(b4);
                    cq4 cq4Var2 = (cq4) arrayList2.get(b5);
                    if (cq4Var != null && cq4Var2 != null && (ip7Var = cq4Var.d) != null && (ip7Var2 = cq4Var2.d) != null) {
                        int i7 = ip7Var.f;
                        ip7Var.f = ip7Var2.f;
                        ip7Var2.f = i7;
                        ArrayList arrayList3 = filtersSetupActivity.getMessagesController().L0;
                        try {
                            arrayList3.set(b4 - filtersSetupActivity.r, cq4Var2.d);
                            arrayList3.set(b5 - filtersSetupActivity.r, cq4Var.d);
                        } catch (Exception unused) {
                        }
                        filtersSetupActivity.e = true;
                        filtersSetupActivity.n0(true);
                    }
                }
                return true;
        }
    }

    @Override
    public final void p(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                return;
            default:
                super.p(recyclerView, vo9Var, vo9Var2, i, i2, i3);
                return;
        }
    }

    @Override
    public final void q(vo9 vo9Var, int i) {
        byte b = this.e;
        Boolean bool = null;
        Object obj = this.g;
        boolean z = false;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                yo4 yo4Var = (yo4) runnable;
                ap4 ap4Var = (ap4) obj;
                if (i != 0) {
                    ap4Var.J.P0(false);
                    vo9Var.a.setPressed(true);
                    f8c.h(ap4Var.g0, ap4Var.a, vo9Var.a);
                } else {
                    cn.r(yo4Var);
                    cn.h3(yo4Var, 320L);
                }
                if (vo9Var != null) {
                    View view = vo9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view.setTag(2131296421, bool);
                    return;
                }
                return;
            default:
                yo4 yo4Var2 = (yo4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.P0(false);
                    vo9Var.a.setPressed(true);
                } else {
                    cn.r(yo4Var2);
                    cn.h3(yo4Var2, 320L);
                }
                if (vo9Var != null) {
                    View view2 = vo9Var.a;
                    if (i == 2) {
                        bool = Boolean.TRUE;
                    }
                    view2.setTag(2131296421, bool);
                    if (view2 instanceof aq4) {
                        aq4 aq4Var = (aq4) view2;
                        if (i == 2) {
                            z = true;
                        }
                        aq4Var.setDragging(z);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void r(vo9 vo9Var) {
        byte b = this.e;
    }

    public zo4(ap4 ap4Var) {
        this.g = ap4Var;
    }

    private final void v(vo9 vo9Var) {
    }

    private final void w(vo9 vo9Var) {
    }

    private final void u(RecyclerView recyclerView, vo9 vo9Var, vo9 vo9Var2, int i, int i2, int i3) {
    }
}
