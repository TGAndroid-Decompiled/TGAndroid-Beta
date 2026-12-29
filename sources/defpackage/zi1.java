package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class zi1 extends bh9 {
    public final byte c;
    public int d;
    public final Context e;
    public final Object f;
    public final Object h;

    public zi1(pj5 pj5Var, Context context) {
        this.c = (byte) 1;
        this.h = pj5Var;
        this.f = new ArrayList();
        this.e = context;
    }

    @Override
    public final void A(ci9 ci9Var) {
        switch (this.c) {
            case 1:
                if (ci9Var.f == 2) {
                    ((sj5) ci9Var.a).a.getImageReceiver().c();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        switch (this.c) {
            case 0:
                return true;
            default:
                int i = ci9Var.f;
                if (i == 3 || i == 4) {
                    return true;
                }
                if (i == 6 && ((pj5) this.h).S) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                l01 l01Var = mk7.w1(this.d).K3;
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
                return ((nj5) ((ArrayList) this.f).get(i)).a;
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
                pj5 pj5Var = (pj5) this.h;
                if (pj5Var.R == 5) {
                    arrayList.add(new la(6, true));
                    arrayList.add(new nj5(5, fj6.M0(2131750506, null)));
                } else {
                    arrayList.add(new la(4, true));
                    arrayList.add(new nj5(5, fj6.M0(2131749097, null)));
                }
                if (pj5Var.V != null) {
                    arrayList.add(new nj5(1, fj6.M0(2131753914, null)));
                    arrayList.add(new la(3, true));
                    arrayList.add(new la(0, true));
                }
                if (pj5Var.M.size() > 0) {
                    arrayList.add(new nj5(1, fj6.G(pj5Var.M.size(), "Members", new Object[0])));
                    this.d = arrayList.size();
                    for (int i = 0; i < pj5Var.M.size(); i++) {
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
    public final void t(ci9 ci9Var, int i) {
        String c0;
        boolean z;
        byte b = this.c;
        Object obj = this.h;
        boolean z2 = true;
        boolean z3 = false;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                aj1 aj1Var = (aj1) ci9Var.a;
                ane.h(yle.X5, (ule) obj2, aj1Var);
                if (i == ((bj1) obj).e) {
                    z3 = true;
                }
                aj1Var.s = z3;
                aj1Var.w.g(z3, true);
                aj1Var.invalidate();
                l01 l01Var = mk7.w1(this.d).K3;
                if (l01Var != null) {
                    ArrayList arrayList = (ArrayList) l01Var.d;
                    if (i >= 0 && i < arrayList.size()) {
                        aj1Var.a((ck7) arrayList.get(i));
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList2 = (ArrayList) obj2;
                pj5 pj5Var = (pj5) obj;
                int i2 = ci9Var.f;
                View view = ci9Var.a;
                switch (i2) {
                    case 1:
                        ((bm5) view).setText(((nj5) arrayList2.get(i)).c);
                        return;
                    case 2:
                        sj5 sj5Var = (sj5) view;
                        sj5Var.d(pj5Var.getMessagesController().b2((Long) pj5Var.M.get(i - this.d)), null, null);
                        if (i == arrayList2.size() - 1) {
                            z2 = false;
                        }
                        sj5Var.setDrawDivider(z2);
                        return;
                    case 3:
                        ((nke) view).b(pj5Var.V, false);
                        return;
                    case 4:
                        pie pieVar = (pie) view;
                        int i3 = pj5Var.Y;
                        if (i3 == 0) {
                            c0 = fj6.M0(2131746971, null);
                        } else {
                            c0 = fj6.c0(i3);
                        }
                        String str = c0;
                        String M0 = fj6.M0(2131753804, null);
                        z = ((e) pj5Var).fragmentBeginToShow;
                        pieVar.u(M0, str, z, 2131232075, false);
                        return;
                    case 5:
                        ((fje) view).setText(((nj5) arrayList2.get(i)).c);
                        return;
                    case 6:
                        pie pieVar2 = (pie) view;
                        pieVar2.n(2131232422, fj6.M0(2131752206, null), true);
                        pieVar2.getCheckBox().setAlpha(0.75f);
                        return;
                    default:
                        return;
                }
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        bm5 bm5Var;
        byte b = this.c;
        Context context = this.e;
        Object obj = this.h;
        switch (b) {
            case 0:
                return new ci9(new aj1((bj1) obj, (Activity) context));
            default:
                pj5 pj5Var = (pj5) obj;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            bm5Var = new nke(context);
                                        } else {
                                            nm.F2(pj5Var.s);
                                            ci9 ci9Var = new ci9(pj5Var.s);
                                            ci9Var.q(false);
                                            return ci9Var;
                                        }
                                    } else {
                                        bm5Var = new pie(23, pj5Var.getResourceProvider(), this.e, false, true);
                                    }
                                } else {
                                    bm5Var = new fje(context);
                                }
                            } else {
                                bm5Var = new pie(context);
                            }
                        } else {
                            bm5Var = new sj5(context, 0, 3, false);
                        }
                    } else {
                        bm5 bm5Var2 = new bm5(context);
                        bm5Var2.setHeight(46);
                        bm5Var = bm5Var2;
                    }
                } else {
                    bm5Var = new tma(context, (y69) null);
                }
                return new ci9(bm5Var);
        }
    }

    public zi1(bj1 bj1Var, Activity activity, ule uleVar, int i) {
        this.c = (byte) 0;
        this.h = bj1Var;
        this.e = activity;
        this.f = uleVar;
        this.d = i;
    }
}
