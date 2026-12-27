package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class yp0 extends d01 {
    public static yp0 n1;
    public final vp0 k1;
    public final yka l1;
    public boolean m1;

    public yp0(Activity activity, vq0 vq0Var, yka ykaVar, krd krdVar, boolean z) {
        super(1, krdVar, (Context) activity, true);
        boolean z2;
        boolean z3;
        this.l1 = ykaVar;
        this.x0 = false;
        this.w0 = false;
        this.U0 = false;
        p0(0);
        D();
        if (gr2.h(ord.u0(ord.b5, this.K0)) > 0.699999988079071d) {
            z2 = true;
        } else {
            z2 = false;
        }
        an.q3(this, z2);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.m1 = z3;
        vp0 vp0Var = new vp0(this, getContext(), ykaVar, krdVar, vq0Var);
        this.k1 = vp0Var;
        vp0Var.setOverScrollMode(2);
        vp0Var.setClipToPadding(false);
        vp0Var.setAdapter(new wp0(vq0Var, ykaVar));
        vp0Var.setPosition(0);
        this.Q = vp0Var;
        vq0Var.n2 = new up0(this, (byte) 0);
        vq0Var.l2 = new sl2(this, ykaVar, (byte) 9);
        ykaVar.o2 = new xp0(this, vq0Var, krdVar);
        ykaVar.m2 = new up0(this, (byte) 1);
        if (!z) {
            kq7.w1(this.a).S1().T();
        }
        q51.a(this.c, new d10((byte) 1));
    }

    public static void z0(e eVar, krd krdVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        e eVar2;
        if (n1 != null) {
            return;
        }
        boolean z = krdVar instanceof ua3;
        if (z) {
            eVar2 = new hx0(eVar);
        } else {
            eVar2 = eVar;
        }
        yp0 yp0Var = new yp0(eVar.getParentActivity(), new vq0(eVar2, j, prepaidGiveaway), new yka(eVar2, j), eVar2.getResourceProvider(), z);
        yp0Var.show();
        n1 = yp0Var;
    }

    @Override
    public final void C() {
        super.C();
        n1 = null;
    }

    @Override
    public final void W(Configuration configuration) {
        boolean z;
        this.l1.W(configuration);
        if (getContext().getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        this.m1 = z;
    }

    @Override
    public final void onBackPressed() {
        String M0;
        vp0 vp0Var = this.k1;
        if (vp0Var.getCurrentPosition() > 0) {
            yka ykaVar = this.l1;
            HashSet hashSet = ykaVar.Y1;
            int size = hashSet.size();
            HashSet hashSet2 = ykaVar.Z1;
            if (size == hashSet2.size() && hashSet2.containsAll(hashSet) && hashSet.containsAll(hashSet2)) {
                if (this.d) {
                    an.x1(ykaVar.b);
                }
                vp0Var.E(0);
                return;
            }
            byte b = ykaVar.l2;
            Context context = ykaVar.getContext();
            krd krdVar = ykaVar.K0;
            tka tkaVar = new tka(ykaVar, (byte) 0);
            tka tkaVar2 = new tka(ykaVar, (byte) 6);
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
            String M02 = qo6.M0(2131743284, "UnsavedChanges");
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M02;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        M0 = "";
                    } else {
                        M0 = qo6.M0(2131753551, "BoostingApplyChangesCountries");
                    }
                } else {
                    M0 = qo6.M0(2131753552, "BoostingApplyChangesChannels");
                }
            } else {
                M0 = qo6.M0(2131753550, "BoostingApplyChangesUsers");
            }
            dfVar.X = M0;
            alertDialog$Builder.j(qo6.M0(2131754169, "ApplyTheme"), new tg0(tkaVar, (byte) 6));
            alertDialog$Builder.g(qo6.M0(2131751329, "Discard"), new tg0(tkaVar2, (byte) 7));
            alertDialog$Builder.o();
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final boolean z() {
        return false;
    }
}
