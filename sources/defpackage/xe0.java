package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class xe0 extends e implements ss7 {
    public int H;
    public int I;
    public int J;
    public soa a;
    public pgf b;
    public z51 c;
    public boolean d;
    public boolean e;
    public int f;
    public enb h;
    public byte n;
    public boolean r;
    public boolean s;
    public boolean w;
    public byte x;
    public int y;

    @Override
    public final View createView(Context context) {
        pnb pnbVar;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(rf6.M0(2131752781, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 7));
        this.a = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        e0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        z51 z51Var = new z51(this, new mz(this, (byte) 11));
        this.c = z51Var;
        z51Var.h = this.s;
        enb enbVar = this.h;
        if (enbVar == null) {
            pnbVar = null;
        } else {
            pnbVar = enbVar.recipients;
        }
        z51Var.j(pnbVar);
        pgf pgfVar = new pgf(this, new d(this, (byte) 14), new ve0(this, (byte) 0), null);
        this.b = pgfVar;
        pgfVar.z1();
        this.b.setSectionsDrawBackground(true);
        pgf pgfVar2 = this.b;
        pgfVar2.j3.r = false;
        frameLayout.addView(pgfVar2, g2i.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kgf kgfVar;
        if (i == ws7.H1) {
            pgf pgfVar = this.b;
            if (pgfVar != null && (kgfVar = pgfVar.j3) != null) {
                kgfVar.O(true);
            }
            e0(true);
        } else if (i == ws7.G0) {
            k0();
        }
    }

    public final void e0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(i0(), z);
    }

    public final void f0(ArrayList arrayList, kgf kgfVar) {
        boolean z;
        boolean z2;
        String M0 = rf6.M0(2131752781, null);
        String M02 = rf6.M0(2131752778, null);
        aff affVar = new aff(2);
        affVar.m = M0;
        affVar.p = M02;
        affVar.n = "RestrictedEmoji";
        affVar.o = "💤";
        arrayList.add(affVar);
        aff i = aff.i(1, rf6.M0(2131752764, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(aff.E(null));
        if (this.r) {
            b69 d = c69.f(this.currentAccount).d("away");
            if (d != null) {
                aff affVar2 = new aff(17);
                affVar2.H = d;
                arrayList.add(affVar2);
            } else {
                aff c = aff.c(2, 2131232036, rf6.M0(2131752780, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(aff.E(null));
            arrayList.add(aff.v(rf6.M0(2131752773, null)));
            aff y = aff.y(3, rf6.M0(2131752772, null));
            boolean z3 = false;
            if (this.x == 0) {
                z = true;
            } else {
                z = false;
            }
            y.N(z);
            arrayList.add(y);
            if (this.d) {
                aff y2 = aff.y(4, rf6.M0(2131752765, null));
                if (this.x == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y2.N(z2);
                arrayList.add(y2);
            }
            aff y3 = aff.y(5, rf6.M0(2131752771, null));
            if (this.x == 2) {
                z3 = true;
            }
            y3.N(z3);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(aff.E(null));
                arrayList.add(aff.v(rf6.M0(2131752773, null)));
                arrayList.add(aff.f(rf6.M0(2131752767, null), rf6.Q(this.I), 8));
                arrayList.add(aff.f(rf6.M0(2131752770, null), rf6.Q(this.J), 9));
            }
            arrayList.add(aff.E(null));
            aff i2 = aff.i(10, rf6.M0(2131752775, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(aff.E(rf6.M0(2131752774, null)));
            arrayList.add(aff.v(rf6.M0(2131752631, null)));
            aff y4 = aff.y(6, rf6.M0(2131752724, null));
            y4.N(this.s);
            arrayList.add(y4);
            aff y5 = aff.y(7, rf6.M0(2131752719, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(aff.E(null));
            this.c.a(arrayList, kgfVar, true);
            arrayList.add(aff.E(null));
        }
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final boolean i0() {
        boolean z;
        z51 z51Var;
        if (this.e) {
            boolean z2 = this.r;
            enb enbVar = this.h;
            if (enbVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z2 == z) {
                if (z2 && enbVar != null) {
                    if (enbVar.recipients.exclude_selected == this.s && ((z51Var = this.c) == null || !z51Var.g())) {
                        byte b = this.n;
                        byte b2 = this.x;
                        if (b != b2 || this.h.offline_only != this.w || (b2 == 2 && (this.y != this.I || this.H != this.J))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (!this.a.y.f) {
            if (!i0()) {
                finishFragment();
                return;
            }
            b69 d = c69.f(this.currentAccount).d("away");
            if (this.r) {
                if (d == null) {
                    dy0.APP_ERROR.a();
                    View K1 = this.b.K1(2);
                    int i = -this.f;
                    this.f = i;
                    pm.F3(i, K1, null);
                    pgf pgfVar = this.b;
                    pgfVar.E0(pgfVar.J1(2));
                    return;
                } else if (!this.c.k(this.b)) {
                    return;
                }
            }
            this.a.b(true);
            t8d c2 = getMessagesController().c2(getUserConfig().e());
            ?? tLMethod = new TLMethod();
            if (this.r) {
                ?? tLObject = new TLObject();
                tLMethod.message = tLObject;
                tLObject.offline_only = this.w;
                tLObject.shortcut_id = d.a;
                tLObject.recipients = this.c.e();
                byte b = this.x;
                if (b == 0) {
                    tLMethod.message.schedule = new TLObject();
                } else if (b == 1) {
                    tLMethod.message.schedule = new TLObject();
                } else if (b == 2) {
                    ?? tLObject2 = new TLObject();
                    tLObject2.start_date = this.I;
                    tLObject2.end_date = this.J;
                    tLMethod.message.schedule = tLObject2;
                }
                if (c2 != null) {
                    c2.flags2 |= 8;
                    ?? tLObject3 = new TLObject();
                    c2.business_away_message = tLObject3;
                    tLObject3.offline_only = this.w;
                    tLObject3.shortcut_id = d.a;
                    tLObject3.recipients = this.c.f();
                    c2.business_away_message.schedule = tLMethod.message.schedule;
                }
            } else if (c2 != null) {
                c2.flags2 &= -9;
                c2.business_away_message = null;
            }
            getConnectionsManager().sendRequest(tLMethod, new hg(this, (byte) 2));
            getMessagesStorage().r2(c2, false);
        }
    }

    public final void k0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe0.k0():void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (i0()) {
            if (z) {
                if (!this.r) {
                    j0();
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = rf6.M0(2131743248, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = rf6.M0(2131752763, null);
                alertDialog$Builder.j(rf6.M0(2131754169, null), new ve0(this, (byte) 1));
                alertDialog$Builder.g(rf6.M0(2131747112, null), new ve0(this, (byte) 2));
                showDialog(bfVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.H1);
        getNotificationCenter().b(this, ws7.G0);
        c69.f(this.currentAccount).h();
        k0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.H1);
        getNotificationCenter().n(this, ws7.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
