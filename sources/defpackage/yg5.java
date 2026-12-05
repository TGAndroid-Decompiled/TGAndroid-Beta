package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class yg5 extends sd9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final ah5 f;

    public yg5(ah5 ah5Var, Context context) {
        this.f = ah5Var;
        this.c = context;
    }

    @Override
    public final void A(ue9 ue9Var) {
        if (ue9Var.f == 2) {
            ((dh5) ue9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
        return ((xg5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new ka(0, true));
        ah5 ah5Var = this.f;
        if (ah5Var.Q == 5) {
            arrayList.add(new ka(6, true));
            arrayList.add(new xg5(ag6.M0(2131750540, null)));
        } else {
            arrayList.add(new ka(4, true));
            arrayList.add(new xg5(ag6.M0(2131749201, null)));
        }
        if (ah5Var.U != null) {
            arrayList.add(new ka(1, true));
            arrayList.add(new ka(3, true));
            arrayList.add(new ka(0, true));
        }
        if (ah5Var.L.size() > 0) {
            arrayList.add(new ka(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < ah5Var.L.size(); i++) {
                arrayList.add(new ka(2, true));
            }
            arrayList.add(new ka(7, true));
        }
        super.f();
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        String c0;
        boolean z;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        ah5 ah5Var = this.f;
        switch (i2) {
            case 1:
                pj5 pj5Var = (pj5) view;
                if (ah5Var.U != null && i == 1) {
                    pj5Var.setText(ag6.M0(2131753946, null));
                    return;
                } else {
                    pj5Var.setText(ag6.G(ah5Var.L.size(), "Members", new Object[0]));
                    return;
                }
            case 2:
                dh5 dh5Var = (dh5) view;
                dh5Var.d(ah5Var.getMessagesController().X1((Long) ah5Var.L.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                dh5Var.setDrawDivider(z2);
                return;
            case 3:
                ((bub) view).b(ah5Var.U, false);
                return;
            case 4:
                dsb dsbVar = (dsb) view;
                int i3 = ah5Var.X;
                if (i3 == 0) {
                    c0 = ag6.M0(2131747113, null);
                } else {
                    c0 = ag6.c0(i3);
                }
                String str = c0;
                String M0 = ag6.M0(2131753835, null);
                z = ((e) ah5Var).fragmentBeginToShow;
                dsbVar.u(M0, str, z, 2131232068, false);
                return;
            case 5:
                ((tsb) view).setText(((xg5) arrayList.get(i)).c);
                return;
            case 6:
                dsb dsbVar2 = (dsb) view;
                dsbVar2.n(2131232415, ag6.M0(2131752239, null), true);
                dsbVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        pj5 pj5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    pj5Var = new bub(context);
                                } else {
                                    View view = new View(context);
                                    view.setTag(-33024);
                                    pj5Var = view;
                                }
                            } else {
                                pj5Var = new dsb(23, this.f.getResourceProvider(), context, false, true);
                            }
                        } else {
                            pj5Var = new tsb(context);
                        }
                    } else {
                        pj5Var = new dsb(context);
                    }
                } else {
                    pj5Var = new dh5(context, 0, 3, false);
                }
            } else {
                pj5 pj5Var2 = new pj5(context);
                pj5Var2.setHeight(46);
                pj5Var = pj5Var2;
            }
        } else {
            pj5Var = new mja(context, (io9) null);
        }
        return new ue9(pj5Var);
    }
}
