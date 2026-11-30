package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class xe5 extends qa9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final ze5 f;

    public xe5(ze5 ze5Var, Context context) {
        this.f = ze5Var;
        this.c = context;
    }

    @Override
    public final void A(ub9 ub9Var) {
        if (ub9Var.f == 2) {
            ((df5) ub9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 3 && i != 4) {
            if (i != 6 || !this.f.R) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.e.size();
    }

    @Override
    public final int d(int i) {
        return ((we5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new ka(0, true));
        ze5 ze5Var = this.f;
        if (ze5Var.Q == 5) {
            arrayList.add(new ka(6, true));
            arrayList.add(new we5(xd6.M0(2131750540, null)));
        } else {
            arrayList.add(new ka(4, true));
            arrayList.add(new we5(xd6.M0(2131749201, null)));
        }
        if (ze5Var.U != null) {
            arrayList.add(new ka(1, true));
            arrayList.add(new ka(3, true));
            arrayList.add(new ka(0, true));
        }
        if (ze5Var.L.size() > 0) {
            arrayList.add(new ka(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < ze5Var.L.size(); i++) {
                arrayList.add(new ka(2, true));
            }
            arrayList.add(new ka(7, true));
        }
        super.f();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        String c0;
        boolean z;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        ze5 ze5Var = this.f;
        switch (i2) {
            case 1:
                oh5 oh5Var = (oh5) view;
                if (ze5Var.U != null && i == 1) {
                    oh5Var.setText(xd6.M0(2131753946, null));
                    return;
                } else {
                    oh5Var.setText(xd6.G(ze5Var.L.size(), "Members", new Object[0]));
                    return;
                }
            case 2:
                df5 df5Var = (df5) view;
                df5Var.d(ze5Var.getMessagesController().X1((Long) ze5Var.L.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                df5Var.setDrawDivider(z2);
                return;
            case 3:
                ((oqb) view).b(ze5Var.U, false);
                return;
            case 4:
                pob pobVar = (pob) view;
                int i3 = ze5Var.X;
                if (i3 == 0) {
                    c0 = xd6.M0(2131747158, null);
                } else {
                    c0 = xd6.c0(i3);
                }
                String str = c0;
                String M0 = xd6.M0(2131753835, null);
                z = ((e) ze5Var).fragmentBeginToShow;
                pobVar.u(M0, str, z, 2131232068, false);
                return;
            case 5:
                ((fpb) view).setText(((we5) arrayList.get(i)).c);
                return;
            case 6:
                pob pobVar2 = (pob) view;
                pobVar2.n(2131232415, xd6.M0(2131752239, null), true);
                pobVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        oh5 oh5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    oh5Var = new oqb(context);
                                } else {
                                    View view = new View(context);
                                    view.setTag(-33024);
                                    oh5Var = view;
                                }
                            } else {
                                oh5Var = new pob(23, this.f.getResourceProvider(), context, false, true);
                            }
                        } else {
                            oh5Var = new fpb(context);
                        }
                    } else {
                        oh5Var = new pob(context);
                    }
                } else {
                    oh5Var = new df5(context, 0, 3, false);
                }
            } else {
                oh5 oh5Var2 = new oh5(context);
                oh5Var2.setHeight(46);
                oh5Var = oh5Var2;
            }
        } else {
            oh5Var = new kga(context, (jl9) null);
        }
        return new ub9(oh5Var);
    }
}
