package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class xe0 extends e implements r18 {
    public int H;
    public int I;
    public int J;
    public c3b a;
    public qsc b;
    public u61 c;
    public boolean d;
    public boolean e;
    public int f;
    public TL_account.TL_businessAwayMessage h;
    public byte n;
    public boolean r;
    public boolean s;
    public boolean w;
    public byte x;
    public int y;

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131752813, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 7));
        this.a = this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        u61 u61Var = new u61(this, new a00(this, (byte) 9));
        this.c = u61Var;
        u61Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        if (tL_businessAwayMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessAwayMessage.recipients;
        }
        u61Var.j(tL_businessRecipients);
        qsc qscVar = new qsc(this, new c(this, (byte) 14), new ve0(this, (byte) 0), null);
        this.b = qscVar;
        qscVar.y1();
        this.b.setSectionsDrawBackground(true);
        qsc qscVar2 = this.b;
        qscVar2.k3.r = false;
        frameLayout.addView(qscVar2, zdf.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ksc kscVar;
        if (i == v18.H1) {
            qsc qscVar = this.b;
            if (qscVar != null && (kscVar = qscVar.k3) != null) {
                kscVar.O(true);
            }
            g0(true);
        } else if (i == v18.G0) {
            k0();
        }
    }

    public final void g0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(i0(), z);
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(ArrayList arrayList, ksc kscVar) {
        boolean z;
        boolean z2;
        String M0 = on6.M0(2131752813, null);
        String M02 = on6.M0(2131752810, null);
        zqc zqcVar = new zqc(2);
        zqcVar.m = M0;
        zqcVar.p = M02;
        zqcVar.n = "RestrictedEmoji";
        zqcVar.o = "💤";
        arrayList.add(zqcVar);
        zqc i = zqc.i(1, on6.M0(2131752796, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(zqc.E(null));
        if (this.r) {
            ah9 d = bh9.f(this.currentAccount).d("away");
            if (d != null) {
                zqc zqcVar2 = new zqc(17);
                zqcVar2.H = d;
                arrayList.add(zqcVar2);
            } else {
                zqc c = zqc.c(2, 2131232035, on6.M0(2131752812, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(zqc.E(null));
            arrayList.add(zqc.v(on6.M0(2131752805, null)));
            zqc y = zqc.y(3, on6.M0(2131752804, null));
            boolean z3 = false;
            if (this.x == 0) {
                z = true;
            } else {
                z = false;
            }
            y.N(z);
            arrayList.add(y);
            if (this.d) {
                zqc y2 = zqc.y(4, on6.M0(2131752797, null));
                if (this.x == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y2.N(z2);
                arrayList.add(y2);
            }
            zqc y3 = zqc.y(5, on6.M0(2131752803, null));
            if (this.x == 2) {
                z3 = true;
            }
            y3.N(z3);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(zqc.E(null));
                arrayList.add(zqc.v(on6.M0(2131752805, null)));
                arrayList.add(zqc.f(on6.M0(2131752799, null), on6.Q(this.I), 8));
                arrayList.add(zqc.f(on6.M0(2131752802, null), on6.Q(this.J), 9));
            }
            arrayList.add(zqc.E(null));
            zqc i2 = zqc.i(10, on6.M0(2131752807, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(zqc.E(on6.M0(2131752806, null)));
            arrayList.add(zqc.v(on6.M0(2131752663, null)));
            zqc y4 = zqc.y(6, on6.M0(2131752756, null));
            y4.N(this.s);
            arrayList.add(y4);
            zqc y5 = zqc.y(7, on6.M0(2131752751, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(zqc.E(null));
            this.c.a(arrayList, kscVar, true);
            arrayList.add(zqc.E(null));
        }
    }

    public final boolean i0() {
        boolean z;
        u61 u61Var;
        if (this.e) {
            boolean z2 = this.r;
            TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
            if (tL_businessAwayMessage != null) {
                z = true;
            } else {
                z = false;
            }
            if (z2 == z) {
                if (z2 && tL_businessAwayMessage != null) {
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((u61Var = this.c) == null || !u61Var.g())) {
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
            ah9 d = bh9.f(this.currentAccount).d("away");
            if (this.r) {
                if (d == null) {
                    uy0.APP_ERROR.a();
                    View I1 = this.b.I1(2);
                    int i = -this.f;
                    this.f = i;
                    cm.D3(i, I1, null);
                    qsc qscVar = this.b;
                    qscVar.E0(qscVar.H1(2));
                    return;
                } else if (!this.c.k(this.b)) {
                    return;
                }
            }
            this.a.b(true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
            TL_account.updateBusinessAwayMessage updatebusinessawaymessage = new TL_account.updateBusinessAwayMessage();
            if (this.r) {
                TL_account.TL_inputBusinessAwayMessage tL_inputBusinessAwayMessage = new TL_account.TL_inputBusinessAwayMessage();
                updatebusinessawaymessage.message = tL_inputBusinessAwayMessage;
                tL_inputBusinessAwayMessage.offline_only = this.w;
                tL_inputBusinessAwayMessage.shortcut_id = d.a;
                tL_inputBusinessAwayMessage.recipients = this.c.e();
                byte b = this.x;
                if (b == 0) {
                    updatebusinessawaymessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleAlways();
                } else if (b == 1) {
                    updatebusinessawaymessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleOutsideWorkHours();
                } else if (b == 2) {
                    TL_account.TL_businessAwayMessageScheduleCustom tL_businessAwayMessageScheduleCustom = new TL_account.TL_businessAwayMessageScheduleCustom();
                    tL_businessAwayMessageScheduleCustom.start_date = this.I;
                    tL_businessAwayMessageScheduleCustom.end_date = this.J;
                    updatebusinessawaymessage.message.schedule = tL_businessAwayMessageScheduleCustom;
                }
                updatebusinessawaymessage.flags |= 1;
                if (Y1 != null) {
                    Y1.flags2 |= 8;
                    TL_account.TL_businessAwayMessage tL_businessAwayMessage = new TL_account.TL_businessAwayMessage();
                    Y1.business_away_message = tL_businessAwayMessage;
                    tL_businessAwayMessage.offline_only = this.w;
                    tL_businessAwayMessage.shortcut_id = d.a;
                    tL_businessAwayMessage.recipients = this.c.f();
                    Y1.business_away_message.schedule = updatebusinessawaymessage.message.schedule;
                }
            } else if (Y1 != null) {
                Y1.flags2 &= -9;
                Y1.business_away_message = null;
            }
            getConnectionsManager().sendRequest(updatebusinessawaymessage, new uf(this, (byte) 2));
            getMessagesStorage().p2(Y1, false);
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
                String M0 = on6.M0(2131743357, null);
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131752795, null);
                alertDialog$Builder.j(on6.M0(2131754201, null), new ve0(this, (byte) 1));
                alertDialog$Builder.g(on6.M0(2131747186, null), new ve0(this, (byte) 2));
                showDialog(eeVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.H1);
        getNotificationCenter().b(this, v18.G0);
        bh9.f(this.currentAccount).h();
        k0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.H1);
        getNotificationCenter().n(this, v18.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
