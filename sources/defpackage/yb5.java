package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class yb5 extends e implements ov7 {
    public fva a;
    public yjc b;
    public d61 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public yb5() {
        super(null);
        int[] iArr = {7, 14, 21, 28};
        this.d = iArr;
        this.h = -4;
        this.w = 7;
        this.e = new String[iArr.length];
        int i = 0;
        while (true) {
            int[] iArr2 = this.d;
            if (i < iArr2.length) {
                this.e[i] = ii6.G(iArr2[i], "DaysSchedule", new Object[0]);
                i++;
            } else {
                return;
            }
        }
    }

    public final void a0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(c0(), z);
    }

    public final void b0(ArrayList arrayList, tjc tjcVar) {
        String M0 = ii6.M0(2131752750, null);
        String M02 = ii6.M0(2131752748, null);
        iic iicVar = new iic(2);
        iicVar.m = M0;
        iicVar.p = M02;
        iicVar.n = "RestrictedEmoji";
        iicVar.o = "👋";
        arrayList.add(iicVar);
        iic i = iic.i(1, ii6.M0(2131752744, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(iic.E(null));
        if (this.r) {
            da9 d = ea9.f(this.currentAccount).d("hello");
            if (d != null) {
                iic iicVar2 = new iic(17);
                iicVar2.H = d;
                arrayList.add(iicVar2);
            } else {
                iic c = iic.c(2, 2131232031, ii6.M0(2131752749, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(iic.E(null));
            arrayList.add(iic.v(ii6.M0(2131752663, null)));
            iic y = iic.y(3, ii6.M0(2131752756, null));
            y.N(this.s);
            arrayList.add(y);
            iic y2 = iic.y(4, ii6.M0(2131752751, null));
            y2.N(!this.s);
            arrayList.add(y2);
            arrayList.add(iic.E(null));
            this.c.a(arrayList, tjcVar, true);
            arrayList.add(iic.E(ii6.M0(2131752745, null)));
            arrayList.add(iic.v(ii6.M0(2131752747, null)));
            int i2 = 0;
            while (true) {
                int[] iArr = this.d;
                if (i2 < iArr.length) {
                    if (iArr[i2] == this.w) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            bi3 bi3Var = new bi3(this, (byte) 17);
            iic iicVar3 = new iic(14);
            iicVar3.q = this.e;
            iicVar3.A = i2;
            iicVar3.D = bi3Var;
            iicVar3.C = -1L;
            arrayList.add(iicVar3);
            arrayList.add(iic.E(ii6.M0(2131752746, null)));
        }
    }

    public final boolean c0() {
        boolean z;
        d61 d61Var;
        if (this.f) {
            boolean z2 = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (tL_businessGreetingMessage != null) {
                z = true;
            } else {
                z = false;
            }
            if (z2 != z || (z2 && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((d61Var = this.c) != null && d61Var.g())))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ii6.M0(2131752750, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 23));
        this.a = this.simpleActionBar.C(1, ii6.M0(2131745586, null), null, null);
        a0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        d61 d61Var = new d61(this, new xb5(this, (byte) 0));
        this.c = d61Var;
        d61Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        if (tL_businessGreetingMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessGreetingMessage.recipients;
        }
        d61Var.j(tL_businessRecipients);
        yjc yjcVar = new yjc(this, new hy4(this, (byte) 9), new wb5(this, (byte) 2), null);
        this.b = yjcVar;
        yjcVar.y1();
        this.b.setSectionsDrawBackground(true);
        yjc yjcVar2 = this.b;
        yjcVar2.h3.r = false;
        frameLayout.addView(yjcVar2, j3f.c(-1.0f, -1));
        e0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        if (!this.a.y.f) {
            if (!c0()) {
                finishFragment();
                return;
            }
            da9 d = ea9.f(this.currentAccount).d("hello");
            if (this.r) {
                if (d == null) {
                    gy0.APP_ERROR.a();
                    View I1 = this.b.I1(2);
                    int i = -this.h;
                    this.h = i;
                    bm.D3(i, I1, null);
                    return;
                } else if (!this.c.k(this.b)) {
                    return;
                }
            }
            this.a.b(true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
            TL_account.updateBusinessGreetingMessage updatebusinessgreetingmessage = new TL_account.updateBusinessGreetingMessage();
            if (this.r) {
                TL_account.TL_inputBusinessGreetingMessage tL_inputBusinessGreetingMessage = new TL_account.TL_inputBusinessGreetingMessage();
                updatebusinessgreetingmessage.message = tL_inputBusinessGreetingMessage;
                tL_inputBusinessGreetingMessage.shortcut_id = d.a;
                tL_inputBusinessGreetingMessage.recipients = this.c.e();
                updatebusinessgreetingmessage.message.no_activity_days = this.w;
                updatebusinessgreetingmessage.flags |= 1;
                if (Y1 != null) {
                    Y1.flags2 |= 4;
                    TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = new TL_account.TL_businessGreetingMessage();
                    Y1.business_greeting_message = tL_businessGreetingMessage;
                    tL_businessGreetingMessage.shortcut_id = d.a;
                    tL_businessGreetingMessage.recipients = this.c.f();
                    Y1.business_greeting_message.no_activity_days = this.w;
                }
            } else if (Y1 != null) {
                Y1.flags2 &= -5;
                Y1.business_greeting_message = null;
            }
            getConnectionsManager().sendRequest(updatebusinessgreetingmessage, new s75(this, (byte) 1));
            getMessagesStorage().p2(Y1, false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tjc tjcVar;
        if (i == sv7.H1) {
            yjc yjcVar = this.b;
            if (yjcVar != null && (tjcVar = yjcVar.h3) != null) {
                tjcVar.O(true);
            }
            a0(true);
        } else if (i == sv7.G0) {
            e0();
        }
    }

    public final void e0() {
        boolean z;
        int i;
        boolean z2;
        tjc tjcVar;
        TL_account.TL_businessRecipients tL_businessRecipients;
        if (this.f) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = Y1.business_greeting_message;
        this.n = tL_businessGreetingMessage;
        if (tL_businessGreetingMessage != null) {
            z = true;
        } else {
            z = false;
        }
        this.r = z;
        if (tL_businessGreetingMessage != null) {
            i = tL_businessGreetingMessage.no_activity_days;
        } else {
            i = 7;
        }
        this.w = i;
        if (tL_businessGreetingMessage != null) {
            z2 = tL_businessGreetingMessage.recipients.exclude_selected;
        } else {
            z2 = true;
        }
        this.s = z2;
        d61 d61Var = this.c;
        if (d61Var != null) {
            if (tL_businessGreetingMessage == null) {
                tL_businessRecipients = null;
            } else {
                tL_businessRecipients = tL_businessGreetingMessage.recipients;
            }
            d61Var.j(tL_businessRecipients);
        }
        yjc yjcVar = this.b;
        if (yjcVar != null && (tjcVar = yjcVar.h3) != null) {
            tjcVar.O(true);
        }
        a0(true);
        this.f = true;
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (c0()) {
            if (z) {
                if (!this.r) {
                    d0();
                    return false;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ii6.M0(2131743393, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                deVar.U = ii6.M0(2131752743, null);
                alertDialog$Builder.j(ii6.M0(2131754201, null), new wb5(this, (byte) 0));
                alertDialog$Builder.g(ii6.M0(2131747222, null), new wb5(this, (byte) 1));
                showDialog(deVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, sv7.H1);
        getNotificationCenter().b(this, sv7.G0);
        ea9.f(this.currentAccount).h();
        e0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, sv7.H1);
        getNotificationCenter().n(this, sv7.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
