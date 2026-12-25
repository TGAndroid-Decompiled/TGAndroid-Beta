package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBusinessAwayMessage;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class xf0 extends e implements r28 {
    public int H;
    public int I;
    public int J;
    public y3b a;
    public ptc b;
    public s71 c;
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
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131752781, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 7));
        this.a = this.simpleActionBar.E(1, uo6.M0(2131745508, null), null, null);
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        s71 s71Var = new s71(this, new h00(this, (byte) 11));
        this.c = s71Var;
        s71Var.h = this.s;
        TL_account.TL_businessAwayMessage tL_businessAwayMessage = this.h;
        if (tL_businessAwayMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessAwayMessage.recipients;
        }
        s71Var.j(tL_businessRecipients);
        ptc ptcVar = new ptc(this, new c(this, (byte) 14), new vf0(this, (byte) 0), null);
        this.b = ptcVar;
        ptcVar.z1();
        this.b.setSectionsDrawBackground(true);
        ptc ptcVar2 = this.b;
        ptcVar2.j3.r = false;
        frameLayout.addView(ptcVar2, eff.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jtc jtcVar;
        if (i == v28.H1) {
            ptc ptcVar = this.b;
            if (ptcVar != null && (jtcVar = ptcVar.j3) != null) {
                jtcVar.O(true);
            }
            g0(true);
        } else if (i == v28.G0) {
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
    public final un9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(ArrayList arrayList, jtc jtcVar) {
        boolean z;
        boolean z2;
        String M0 = uo6.M0(2131752781, null);
        String M02 = uo6.M0(2131752778, null);
        yrc yrcVar = new yrc(2);
        yrcVar.m = M0;
        yrcVar.p = M02;
        yrcVar.n = "RestrictedEmoji";
        yrcVar.o = "💤";
        arrayList.add(yrcVar);
        yrc i = yrc.i(1, uo6.M0(2131752764, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(yrc.E(null));
        if (this.r) {
            uh9 d = vh9.f(this.currentAccount).d("away");
            if (d != null) {
                yrc yrcVar2 = new yrc(17);
                yrcVar2.H = d;
                arrayList.add(yrcVar2);
            } else {
                yrc c = yrc.c(2, 2131232036, uo6.M0(2131752780, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(yrc.E(null));
            arrayList.add(yrc.v(uo6.M0(2131752773, null)));
            yrc y = yrc.y(3, uo6.M0(2131752772, null));
            boolean z3 = false;
            if (this.x == 0) {
                z = true;
            } else {
                z = false;
            }
            y.N(z);
            arrayList.add(y);
            if (this.d) {
                yrc y2 = yrc.y(4, uo6.M0(2131752765, null));
                if (this.x == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y2.N(z2);
                arrayList.add(y2);
            }
            yrc y3 = yrc.y(5, uo6.M0(2131752771, null));
            if (this.x == 2) {
                z3 = true;
            }
            y3.N(z3);
            arrayList.add(y3);
            if (this.x == 2) {
                arrayList.add(yrc.E(null));
                arrayList.add(yrc.v(uo6.M0(2131752773, null)));
                arrayList.add(yrc.f(uo6.M0(2131752767, null), uo6.Q(this.I), 8));
                arrayList.add(yrc.f(uo6.M0(2131752770, null), uo6.Q(this.J), 9));
            }
            arrayList.add(yrc.E(null));
            yrc i2 = yrc.i(10, uo6.M0(2131752775, null));
            i2.N(this.w);
            arrayList.add(i2);
            arrayList.add(yrc.E(uo6.M0(2131752774, null)));
            arrayList.add(yrc.v(uo6.M0(2131752631, null)));
            yrc y4 = yrc.y(6, uo6.M0(2131752724, null));
            y4.N(this.s);
            arrayList.add(y4);
            yrc y5 = yrc.y(7, uo6.M0(2131752719, null));
            y5.N(!this.s);
            arrayList.add(y5);
            arrayList.add(yrc.E(null));
            this.c.a(arrayList, jtcVar, true);
            arrayList.add(yrc.E(null));
        }
    }

    public final boolean i0() {
        boolean z;
        s71 s71Var;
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
                    if (tL_businessAwayMessage.recipients.exclude_selected == this.s && ((s71Var = this.c) == null || !s71Var.g())) {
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
            uh9 d = vh9.f(this.currentAccount).d("away");
            if (this.r) {
                if (d == null) {
                    sz0.APP_ERROR.a();
                    View K1 = this.b.K1(2);
                    int i = -this.f;
                    this.f = i;
                    cn.E3(i, K1, null);
                    ptc ptcVar = this.b;
                    ptcVar.E0(ptcVar.J1(2));
                    return;
                } else if (!this.c.k(this.b)) {
                    return;
                }
            }
            this.a.b(true);
            TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
            TLMethod_account_updateBusinessAwayMessage tLMethod_account_updateBusinessAwayMessage = new TLMethod_account_updateBusinessAwayMessage();
            if (this.r) {
                TL_account.TL_inputBusinessAwayMessage tL_inputBusinessAwayMessage = new TL_account.TL_inputBusinessAwayMessage();
                tLMethod_account_updateBusinessAwayMessage.message = tL_inputBusinessAwayMessage;
                tL_inputBusinessAwayMessage.offline_only = this.w;
                tL_inputBusinessAwayMessage.shortcut_id = d.a;
                tL_inputBusinessAwayMessage.recipients = this.c.e();
                byte b = this.x;
                if (b == 0) {
                    tLMethod_account_updateBusinessAwayMessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleAlways();
                } else if (b == 1) {
                    tLMethod_account_updateBusinessAwayMessage.message.schedule = new TL_account.TL_businessAwayMessageScheduleOutsideWorkHours();
                } else if (b == 2) {
                    TL_account.TL_businessAwayMessageScheduleCustom tL_businessAwayMessageScheduleCustom = new TL_account.TL_businessAwayMessageScheduleCustom();
                    tL_businessAwayMessageScheduleCustom.start_date = this.I;
                    tL_businessAwayMessageScheduleCustom.end_date = this.J;
                    tLMethod_account_updateBusinessAwayMessage.message.schedule = tL_businessAwayMessageScheduleCustom;
                }
                if (c2 != null) {
                    c2.flags2 |= 8;
                    TL_account.TL_businessAwayMessage tL_businessAwayMessage = new TL_account.TL_businessAwayMessage();
                    c2.business_away_message = tL_businessAwayMessage;
                    tL_businessAwayMessage.offline_only = this.w;
                    tL_businessAwayMessage.shortcut_id = d.a;
                    tL_businessAwayMessage.recipients = this.c.f();
                    c2.business_away_message.schedule = tLMethod_account_updateBusinessAwayMessage.message.schedule;
                }
            } else if (c2 != null) {
                c2.flags2 &= -9;
                c2.business_away_message = null;
            }
            getConnectionsManager().sendRequest(tLMethod_account_updateBusinessAwayMessage, new ug(this, (byte) 2));
            getMessagesStorage().p2(c2, false);
        }
    }

    public final void k0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf0.k0():void");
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
                String M0 = uo6.M0(2131743284, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131752763, null);
                alertDialog$Builder.j(uo6.M0(2131754169, null), new vf0(this, (byte) 1));
                alertDialog$Builder.g(uo6.M0(2131747145, null), new vf0(this, (byte) 2));
                showDialog(efVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.H1);
        getNotificationCenter().b(this, v28.G0);
        vh9.f(this.currentAccount).h();
        k0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.H1);
        getNotificationCenter().n(this, v28.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
