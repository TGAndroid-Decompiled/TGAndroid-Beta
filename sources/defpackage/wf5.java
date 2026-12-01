package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class wf5 extends sb9 {
    public final Context c;
    public int d;
    public final ArrayList e = new ArrayList();
    public final yf5 f;

    public wf5(yf5 yf5Var, Context context) {
        this.f = yf5Var;
        this.c = context;
    }

    @Override
    public final void A(yc9 yc9Var) {
        if (yc9Var.f == 2) {
            ((bg5) yc9Var.a).a.getImageReceiver().c();
        }
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        int i = yc9Var.f;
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
        return ((vf5) this.e.get(i)).a;
    }

    @Override
    public final void f() {
        ArrayList arrayList = this.e;
        arrayList.clear();
        arrayList.add(new ja(0, true));
        yf5 yf5Var = this.f;
        if (yf5Var.Q == 5) {
            arrayList.add(new ja(6, true));
            arrayList.add(new vf5(ve6.M0(2131750540, null)));
        } else {
            arrayList.add(new ja(4, true));
            arrayList.add(new vf5(ve6.M0(2131749201, null)));
        }
        if (yf5Var.U != null) {
            arrayList.add(new ja(1, true));
            arrayList.add(new ja(3, true));
            arrayList.add(new ja(0, true));
        }
        if (yf5Var.L.size() > 0) {
            arrayList.add(new ja(1, true));
            this.d = arrayList.size();
            for (int i = 0; i < yf5Var.L.size(); i++) {
                arrayList.add(new ja(2, true));
            }
            arrayList.add(new ja(7, true));
        }
        super.f();
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        String c0;
        boolean z;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        ArrayList arrayList = this.e;
        boolean z2 = false;
        yf5 yf5Var = this.f;
        switch (i2) {
            case 1:
                mi5 mi5Var = (mi5) view;
                if (yf5Var.U != null && i == 1) {
                    mi5Var.setText(ve6.M0(2131753946, null));
                    return;
                } else {
                    mi5Var.setText(ve6.G(yf5Var.L.size(), "Members", new Object[0]));
                    return;
                }
            case 2:
                bg5 bg5Var = (bg5) view;
                bg5Var.d(yf5Var.getMessagesController().X1((Long) yf5Var.L.get(i - this.d)), null, null);
                if (i != arrayList.size() - 1) {
                    z2 = true;
                }
                bg5Var.setDrawDivider(z2);
                return;
            case 3:
                ((trb) view).b(yf5Var.U, false);
                return;
            case 4:
                vpb vpbVar = (vpb) view;
                int i3 = yf5Var.X;
                if (i3 == 0) {
                    c0 = ve6.M0(2131747158, null);
                } else {
                    c0 = ve6.c0(i3);
                }
                String str = c0;
                String M0 = ve6.M0(2131753835, null);
                z = ((e) yf5Var).fragmentBeginToShow;
                vpbVar.u(M0, str, z, 2131232068, false);
                return;
            case 5:
                ((lqb) view).setText(((vf5) arrayList.get(i)).c);
                return;
            case 6:
                vpb vpbVar2 = (vpb) view;
                vpbVar2.n(2131232415, ve6.M0(2131752239, null), true);
                vpbVar2.getCheckBox().setAlpha(0.75f);
                return;
            default:
                return;
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        mi5 mi5Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i != 6) {
                                if (i != 7) {
                                    mi5Var = new trb(context);
                                } else {
                                    View view = new View(context);
                                    view.setTag(-33024);
                                    mi5Var = view;
                                }
                            } else {
                                mi5Var = new vpb(23, this.f.getResourceProvider(), context, false, true);
                            }
                        } else {
                            mi5Var = new lqb(context);
                        }
                    } else {
                        mi5Var = new vpb(context);
                    }
                } else {
                    mi5Var = new bg5(context, 0, 3, false);
                }
            } else {
                mi5 mi5Var2 = new mi5(context);
                mi5Var2.setHeight(46);
                mi5Var = mi5Var2;
            }
        } else {
            mi5Var = new oha(context, (mm9) null);
        }
        return new yc9(mi5Var);
    }
}
