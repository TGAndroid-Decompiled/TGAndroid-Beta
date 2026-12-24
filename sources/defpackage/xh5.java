package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_updateBusinessGreetingMessage;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class xh5 extends e implements f38 {
    public y4b a;
    public yuc b;
    public u71 c;
    public final int[] d;
    public final String[] e;
    public boolean f;
    public int h;
    public TL_account.TL_businessGreetingMessage n;
    public boolean r;
    public boolean s;
    public int w;

    public xh5() {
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
                this.e[i] = xo6.G(iArr2[i], "DaysSchedule", new Object[0]);
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final View createView(Context context) {
        TL_account.TL_businessRecipients tL_businessRecipients;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131752718, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 23));
        this.a = this.simpleActionBar.D(1, xo6.M0(2131745505, null), null, null);
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        u71 u71Var = new u71(this, new rb5(this, (byte) 7));
        this.c = u71Var;
        u71Var.n = true;
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
        if (tL_businessGreetingMessage == null) {
            tL_businessRecipients = null;
        } else {
            tL_businessRecipients = tL_businessGreetingMessage.recipients;
        }
        u71Var.j(tL_businessRecipients);
        yuc yucVar = new yuc(this, new o35(this, (byte) 9), new wh5(this, (byte) 2), null);
        this.b = yucVar;
        yucVar.z1();
        this.b.setSectionsDrawBackground(true);
        yuc yucVar2 = this.b;
        yucVar2.j3.r = false;
        frameLayout.addView(yucVar2, mgf.c(-1.0f, -1));
        k0();
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        suc sucVar;
        if (i == j38.H1) {
            yuc yucVar = this.b;
            if (yucVar != null && (sucVar = yucVar.j3) != null) {
                sucVar.O(true);
            }
            g0(true);
        } else if (i == j38.G0) {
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
    public final uo9 getListViewForSimpleGlass() {
        return this.b;
    }

    public final void h0(ArrayList arrayList, suc sucVar) {
        String M0 = xo6.M0(2131752718, null);
        String M02 = xo6.M0(2131752716, null);
        htc htcVar = new htc(2);
        htcVar.m = M0;
        htcVar.p = M02;
        htcVar.n = "RestrictedEmoji";
        htcVar.o = "👋";
        arrayList.add(htcVar);
        htc i = htc.i(1, xo6.M0(2131752712, null));
        i.N(this.r);
        arrayList.add(i);
        arrayList.add(htc.E(null));
        if (this.r) {
            ui9 d = vi9.f(this.currentAccount).d("hello");
            if (d != null) {
                htc htcVar2 = new htc(17);
                htcVar2.H = d;
                arrayList.add(htcVar2);
            } else {
                htc c = htc.c(2, 2131232036, xo6.M0(2131752717, null));
                c.r = true;
                arrayList.add(c);
            }
            arrayList.add(htc.E(null));
            arrayList.add(htc.v(xo6.M0(2131752631, null)));
            htc y = htc.y(3, xo6.M0(2131752724, null));
            y.N(this.s);
            arrayList.add(y);
            htc y2 = htc.y(4, xo6.M0(2131752719, null));
            y2.N(!this.s);
            arrayList.add(y2);
            arrayList.add(htc.E(null));
            this.c.a(arrayList, sucVar, true);
            arrayList.add(htc.E(xo6.M0(2131752713, null)));
            arrayList.add(htc.v(xo6.M0(2131752715, null)));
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
            lq3 lq3Var = new lq3(this, (byte) 16);
            htc htcVar3 = new htc(14);
            htcVar3.q = this.e;
            htcVar3.A = i2;
            htcVar3.D = lq3Var;
            htcVar3.C = -1L;
            arrayList.add(htcVar3);
            arrayList.add(htc.E(xo6.M0(2131752714, null)));
        }
    }

    public final boolean i0() {
        boolean z;
        u71 u71Var;
        if (this.f) {
            boolean z2 = this.r;
            TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = this.n;
            if (tL_businessGreetingMessage != null) {
                z = true;
            } else {
                z = false;
            }
            if (z2 != z || (z2 && tL_businessGreetingMessage != null && (tL_businessGreetingMessage.no_activity_days != this.w || tL_businessGreetingMessage.recipients.exclude_selected != this.s || ((u71Var = this.c) != null && u71Var.g())))) {
                return true;
            }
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
            ui9 d = vi9.f(this.currentAccount).d("hello");
            if (this.r) {
                if (d == null) {
                    tz0.APP_ERROR.a();
                    View J1 = this.b.J1(2);
                    int i = -this.h;
                    this.h = i;
                    cn.E3(i, J1, null);
                    return;
                } else if (!this.c.k(this.b)) {
                    return;
                }
            }
            this.a.b(true);
            TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
            TLMethod_account_updateBusinessGreetingMessage tLMethod_account_updateBusinessGreetingMessage = new TLMethod_account_updateBusinessGreetingMessage();
            if (this.r) {
                TL_account.TL_inputBusinessGreetingMessage tL_inputBusinessGreetingMessage = new TL_account.TL_inputBusinessGreetingMessage();
                tLMethod_account_updateBusinessGreetingMessage.message = tL_inputBusinessGreetingMessage;
                tL_inputBusinessGreetingMessage.shortcut_id = d.a;
                tL_inputBusinessGreetingMessage.recipients = this.c.e();
                tLMethod_account_updateBusinessGreetingMessage.message.no_activity_days = this.w;
                if (b2 != null) {
                    b2.flags2 |= 4;
                    TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = new TL_account.TL_businessGreetingMessage();
                    b2.business_greeting_message = tL_businessGreetingMessage;
                    tL_businessGreetingMessage.shortcut_id = d.a;
                    tL_businessGreetingMessage.recipients = this.c.f();
                    b2.business_greeting_message.no_activity_days = this.w;
                }
            } else if (b2 != null) {
                b2.flags2 &= -5;
                b2.business_greeting_message = null;
            }
            getConnectionsManager().sendRequest(tLMethod_account_updateBusinessGreetingMessage, new ug(this, (byte) 29));
            getMessagesStorage().p2(b2, false);
        }
    }

    public final void k0() {
        boolean z;
        int i;
        boolean z2;
        suc sucVar;
        TL_account.TL_businessRecipients tL_businessRecipients;
        if (this.f) {
            return;
        }
        TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
        if (b2 == null) {
            getMessagesController().s3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessGreetingMessage tL_businessGreetingMessage = b2.business_greeting_message;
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
        u71 u71Var = this.c;
        if (u71Var != null) {
            if (tL_businessGreetingMessage == null) {
                tL_businessRecipients = null;
            } else {
                tL_businessRecipients = tL_businessGreetingMessage.recipients;
            }
            u71Var.j(tL_businessRecipients);
        }
        yuc yucVar = this.b;
        if (yucVar != null && (sucVar = yucVar.j3) != null) {
            sucVar.O(true);
        }
        g0(true);
        this.f = true;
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
                String M0 = xo6.M0(2131743281, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = xo6.M0(2131752711, null);
                alertDialog$Builder.j(xo6.M0(2131754169, null), new wh5(this, (byte) 0));
                alertDialog$Builder.g(xo6.M0(2131747142, null), new wh5(this, (byte) 1));
                showDialog(efVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, j38.H1);
        getNotificationCenter().b(this, j38.G0);
        vi9.f(this.currentAccount).h();
        k0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.H1);
        getNotificationCenter().n(this, j38.G0);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
