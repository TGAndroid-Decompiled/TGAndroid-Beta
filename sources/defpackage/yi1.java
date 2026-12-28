package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class yi1 extends jf9 {
    public final byte c;
    public int d;
    public final Context e;
    public final Object f;
    public final Object h;

    public yi1(nj5 nj5Var, Context context) {
        this.c = (byte) 1;
        this.h = nj5Var;
        this.f = new ArrayList();
        this.e = context;
    }

    @Override
    public final void A(kg9 kg9Var) {
        switch (this.c) {
            case 1:
                if (kg9Var.f == 2) {
                    ((qj5) kg9Var.a).a.getImageReceiver().c();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        switch (this.c) {
            case 0:
                return true;
            default:
                int i = kg9Var.f;
                if (i == 3 || i == 4) {
                    return true;
                }
                if (i == 6 && ((nj5) this.h).S) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                l01 l01Var = gj7.w1(this.d).K3;
                if (l01Var == null) {
                    return 0;
                }
                return ((ArrayList) l01Var.d).size();
            default:
                return ((ArrayList) this.f).size();
        }
    }

    @Override
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return ((lj5) ((ArrayList) this.f).get(i)).a;
            default:
                return super.d(i);
        }
    }

    @Override
    public final void f() {
        switch (this.c) {
            case 1:
                ArrayList arrayList = (ArrayList) this.f;
                arrayList.clear();
                arrayList.add(new la(7, true));
                arrayList.add(new la(0, true));
                nj5 nj5Var = (nj5) this.h;
                if (nj5Var.R == 5) {
                    arrayList.add(new la(6, true));
                    arrayList.add(new lj5(5, ki6.M0(2131750506, null)));
                } else {
                    arrayList.add(new la(4, true));
                    arrayList.add(new lj5(5, ki6.M0(2131749097, null)));
                }
                if (nj5Var.V != null) {
                    arrayList.add(new lj5(1, ki6.M0(2131753914, null)));
                    arrayList.add(new la(3, true));
                    arrayList.add(new la(0, true));
                }
                if (nj5Var.M.size() > 0) {
                    arrayList.add(new lj5(1, ki6.G(nj5Var.M.size(), "Members", new Object[0])));
                    this.d = arrayList.size();
                    for (int i = 0; i < nj5Var.M.size(); i++) {
                        arrayList.add(new la(2, true));
                    }
                }
                super.f();
                return;
            default:
                super.f();
                return;
        }
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        String c0;
        boolean z;
        byte b = this.c;
        Object obj = this.h;
        boolean z2 = true;
        boolean z3 = false;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                zi1 zi1Var = (zi1) kg9Var.a;
                cke.h(aje.X5, (wie) obj2, zi1Var);
                if (i == ((aj1) obj).e) {
                    z3 = true;
                }
                zi1Var.s = z3;
                zi1Var.w.g(z3, true);
                zi1Var.invalidate();
                l01 l01Var = gj7.w1(this.d).K3;
                if (l01Var != null) {
                    ArrayList arrayList = (ArrayList) l01Var.d;
                    if (i >= 0 && i < arrayList.size()) {
                        zi1Var.a((xi7) arrayList.get(i));
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj2;
                nj5 nj5Var = (nj5) obj;
                int i2 = kg9Var.f;
                View view = kg9Var.a;
                switch (i2) {
                    case 1:
                        ((zl5) view).setText(((lj5) arrayList2.get(i)).c);
                        return;
                    case 2:
                        qj5 qj5Var = (qj5) view;
                        qj5Var.d(nj5Var.getMessagesController().b2((Long) nj5Var.M.get(i - this.d)), null, null);
                        if (i == arrayList2.size() - 1) {
                            z2 = false;
                        }
                        qj5Var.setDrawDivider(z2);
                        return;
                    case 3:
                        ((rhe) view).b(nj5Var.V, false);
                        return;
                    case 4:
                        tfe tfeVar = (tfe) view;
                        int i3 = nj5Var.Y;
                        if (i3 == 0) {
                            c0 = ki6.M0(2131747004, null);
                        } else {
                            c0 = ki6.c0(i3);
                        }
                        String str = c0;
                        String M0 = ki6.M0(2131753804, null);
                        z = ((e) nj5Var).fragmentBeginToShow;
                        tfeVar.u(M0, str, z, 2131232075, false);
                        return;
                    case 5:
                        ((jge) view).setText(((lj5) arrayList2.get(i)).c);
                        return;
                    case 6:
                        tfe tfeVar2 = (tfe) view;
                        tfeVar2.n(2131232422, ki6.M0(2131752206, null), true);
                        tfeVar2.getCheckBox().setAlpha(0.75f);
                        return;
                    default:
                        return;
                }
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        zl5 zl5Var;
        byte b = this.c;
        Context context = this.e;
        Object obj = this.h;
        switch (b) {
            case 0:
                return new kg9(new zi1((aj1) obj, (Activity) context));
            default:
                nj5 nj5Var = (nj5) obj;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            zl5Var = new rhe(context);
                                        } else {
                                            nm.F2(nj5Var.s);
                                            kg9 kg9Var = new kg9(nj5Var.s);
                                            kg9Var.q(false);
                                            return kg9Var;
                                        }
                                    } else {
                                        zl5Var = new tfe(23, nj5Var.getResourceProvider(), this.e, false, true);
                                    }
                                } else {
                                    zl5Var = new jge(context);
                                }
                            } else {
                                zl5Var = new tfe(context);
                            }
                        } else {
                            zl5Var = new qj5(context, 0, 3, false);
                        }
                    } else {
                        zl5 zl5Var2 = new zl5(context);
                        zl5Var2.setHeight(46);
                        zl5Var = zl5Var2;
                    }
                } else {
                    zl5Var = new yka(context, (g59) null);
                }
                return new kg9(zl5Var);
        }
    }

    public yi1(aj1 aj1Var, Activity activity, wie wieVar, int i) {
        this.c = (byte) 0;
        this.h = aj1Var;
        this.e = activity;
        this.f = wieVar;
        this.d = i;
    }
}
