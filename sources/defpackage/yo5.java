package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class yo5 extends no9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final ap5 f;

    public yo5(ap5 ap5Var, Context context) {
        this.f = ap5Var;
        this.c = context;
    }

    @Override
    public final void A(pp9 pp9Var) {
        if (pp9Var.f == 2) {
            ((dp5) pp9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 3 && i != 4) {
            if (i != 6 || !this.f.S) {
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
        return ((xo5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new na(7, true));
        arrayList.add(new na(0, true));
        ap5 ap5Var = this.f;
        if (ap5Var.R == 5) {
            arrayList.add(new na(6, true));
            arrayList.add(new xo5(5, qo6.M0(2131750506, null)));
        } else {
            arrayList.add(new na(4, true));
            arrayList.add(new xo5(5, qo6.M0(2131749097, null)));
        }
        if (ap5Var.V != null) {
            arrayList.add(new xo5(1, qo6.M0(2131753914, null)));
            arrayList.add(new na(3, true));
            arrayList.add(new na(0, true));
        }
        if (ap5Var.M.size() > 0) {
            arrayList.add(new xo5(1, qo6.G(ap5Var.M.size(), "Members", new Object[0])));
            this.d = arrayList.size();
            for (int i = 0; i < ap5Var.M.size(); i++) {
                arrayList.add(new na(2, true));
            }
        }
        super.f();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        String c0;
        boolean z;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        ap5 ap5Var = this.f;
        switch (i2) {
            case 1:
                ((or5) view).setText(((xo5) arrayList.get(i)).c);
                return;
            case 2:
                dp5 dp5Var = (dp5) view;
                dp5Var.d(ap5Var.getMessagesController().b2((Long) ap5Var.M.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                dp5Var.setDrawDivider(z2);
                return;
            case 3:
                ((fqd) view).b(ap5Var.V, false);
                return;
            case 4:
                hod hodVar = (hod) view;
                int i3 = ap5Var.Y;
                if (i3 == 0) {
                    c0 = qo6.M0(2131747004, null);
                } else {
                    c0 = qo6.c0(i3);
                }
                String str = c0;
                String M0 = qo6.M0(2131753804, null);
                z = ((e) ap5Var).fragmentBeginToShow;
                hodVar.u(M0, str, z, 2131232075, false);
                return;
            case 5:
                ((xod) view).setText(((xo5) arrayList.get(i)).c);
                return;
            case 6:
                hod hodVar2 = (hod) view;
                hodVar2.n(2131232422, qo6.M0(2131752206, null), true);
                hodVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        or5 or5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            ap5 ap5Var = this.f;
                            if (i != 6) {
                                if (i != 7) {
                                    or5Var = new fqd(context);
                                } else {
                                    an.F2(ap5Var.s);
                                    pp9 pp9Var = new pp9(ap5Var.s);
                                    pp9Var.q(false);
                                    return pp9Var;
                                }
                            } else {
                                or5Var = new hod(23, ap5Var.getResourceProvider(), this.c, false, true);
                            }
                        } else {
                            or5Var = new xod(context);
                        }
                    } else {
                        or5Var = new hod(context);
                    }
                } else {
                    or5Var = new dp5(context, 0, 3, false);
                }
            } else {
                or5 or5Var2 = new or5(context);
                or5Var2.setHeight(46);
                or5Var = or5Var2;
            }
        } else {
            or5Var = new iva(context, (de9) null);
        }
        return new pp9(or5Var);
    }
}
