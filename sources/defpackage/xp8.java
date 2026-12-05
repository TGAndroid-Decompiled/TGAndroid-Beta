package defpackage;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class xp8 extends e {
    public final long a;
    public gua b;
    public r96 c;
    public fhc d;
    public qsa e;
    public final boolean f;
    public final long h;
    public boolean n;
    public long r;
    public oa2 s;
    public boolean w;

    public xp8(long j) {
        super(null);
        TLRPC.Chat chat = null;
        boolean z = true;
        this.w = true;
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
        if (M0 != null && M0.linked_monoforum_id != 0) {
            chat = getMessagesController().M0(Long.valueOf(M0.linked_monoforum_id));
        }
        long j2 = chat != null ? chat.send_paid_messages_stars : 0L;
        z = (M0 == null || !M0.broadcast_messages_allowed) ? false : false;
        this.f = z;
        long k = Utilities.k(z ? j2 : getMessagesController().n4.c.f(), getMessagesController().n4.S1.f(), 0L);
        this.h = k;
        this.n = z;
        this.r = k;
    }

    public final void Z(boolean z) {
        boolean b0;
        if (this.e == null || this.w == (b0 = b0())) {
            return;
        }
        this.w = b0;
        this.e.a(b0, z);
    }

    public final String a0() {
        int f = getMessagesController().n4.T1.f();
        return ag6.a0(null, null, 2131746749, cc.J0(f), String.valueOf(((int) (((((float) this.r) * (f / 1000.0f)) / 1000.0d) * getMessagesController().n4.D3.i)) / 100.0d));
    }

    public final boolean b0() {
        if (this.r == this.h && this.n == this.f) {
            return false;
        }
        return true;
    }

    public final void c0(TLRPC.TL_error tL_error, TLObject tLObject, TL_stars.updatePaidMessagesPrice updatepaidmessagesprice) {
        long j;
        if (tL_error != null) {
            this.e.b(false);
            c41.e0(tL_error);
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        getMessagesController().d4(updates.chats, false);
        getMessagesController().Z3(updates, false);
        if (!this.isFinished && !this.finishing) {
            oa2 oa2Var = this.s;
            if (oa2Var != null) {
                if (updatepaidmessagesprice.suggestions_allowed) {
                    j = updatepaidmessagesprice.send_paid_messages_stars;
                } else {
                    j = -1;
                }
                oa2Var.run(j);
            }
            finishFragment();
        }
    }

    @Override
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(ag6.M0(2131746770, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 25));
        this.e = this.simpleActionBar.C(1, ag6.M0(2131745618, null), null, null);
        Z(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        jwb.h(lvb.a7, null, frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
        gua guaVar = new gua(context, this.resourceProvider);
        this.b = guaVar;
        int i = lvb.d6;
        jwb.h(i, getResourceProvider(), guaVar);
        r96 r96Var = new r96(context, this, null, true, true);
        this.c = r96Var;
        r96Var.setPadding(pl.M(16.0f), pl.M(12.0f), pl.M(16.0f), 0);
        jwb.h(i, getResourceProvider(), this.c);
        this.c.b(true);
        this.c.d(0, null, false);
        fhc fhcVar = new fhc(context, this.currentAccount, this.classGuid, false, new zo8(this, (byte) 2), new wp8(this, (byte) 2), null, this.resourceProvider);
        this.d = fhcVar;
        fhcVar.x1();
        frameLayout2.addView(this.d, j0f.e(-1, -1, 51));
        return this.fragmentView;
    }

    public final void d0() {
        long j;
        long j2;
        if (!this.e.y.f) {
            if (!b0()) {
                finishFragment();
                return;
            }
            this.e.b(true);
            TL_stars.updatePaidMessagesPrice updatepaidmessagesprice = new TL_stars.updatePaidMessagesPrice();
            kh7 messagesController = getMessagesController();
            long j3 = this.a;
            updatepaidmessagesprice.channel = messagesController.h1(j3);
            boolean z = this.n;
            if (z) {
                j = this.r;
            } else {
                j = 0;
            }
            updatepaidmessagesprice.send_paid_messages_stars = j;
            updatepaidmessagesprice.suggestions_allowed = z;
            getConnectionsManager().sendRequest(updatepaidmessagesprice, new cq7(this, updatepaidmessagesprice, (byte) 9));
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j3));
            if (M0 != null) {
                boolean z2 = this.n;
                int i = M0.flags2;
                if (z2) {
                    M0.flags2 = i | 65536;
                    M0.broadcast_messages_allowed = true;
                } else {
                    M0.flags2 = i & (-65537);
                    M0.broadcast_messages_allowed = false;
                }
                getMessagesController().b4(M0, true);
                TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(M0.linked_monoforum_id));
                if (M02 != null) {
                    boolean z3 = this.n;
                    int i2 = M02.flags2;
                    if (z3) {
                        M02.flags2 = i2 | 16384;
                        M02.send_paid_messages_stars = this.r;
                    } else {
                        M02.flags2 = i2 & (-16385);
                        M02.send_paid_messages_stars = 0L;
                    }
                    getMessagesController().b4(M02, true);
                }
            }
            oa2 oa2Var = this.s;
            if (oa2Var != null) {
                if (this.n) {
                    j2 = this.r;
                } else {
                    j2 = -1;
                }
                oa2Var.run(j2);
            }
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.d;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !b0();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (b0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ag6.M0(2131743431, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = ag6.M0(2131748213, null);
                alertDialog$Builder.j(ag6.M0(2131754201, null), new wp8(this, (byte) 0));
                alertDialog$Builder.g(ag6.M0(2131751363, null), new wp8(this, (byte) 1));
                showDialog(qdVar);
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        ahc ahcVar;
        super.onFragmentCreate();
        fhc fhcVar = this.d;
        if (fhcVar != null && (ahcVar = fhcVar.g3) != null) {
            ahcVar.O(false);
            return true;
        }
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
