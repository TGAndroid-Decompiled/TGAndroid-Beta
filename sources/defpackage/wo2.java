package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class wo2 extends e implements kp7 {
    public h15 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public scc f;
    public vo2 h;
    public ArrayList n;
    public nba r;

    public final void Z(String str, boolean z) {
        if (!de2.T(this.c) && this.d == null) {
            ie ieVar = new ie(3, null, getParentActivity());
            ieVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new ah(this, ieVar, str, z, (byte) 2), null);
            return;
        }
        ye7 messagesController = getMessagesController();
        long j = this.b;
        so2 so2Var = new so2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.k1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new lc((byte) 0), new iv4(so2Var, (byte) 19));
    }

    public final void a0(long j, boolean z) {
        if (!de2.T(this.c) && this.d == null) {
            ie ieVar = new ie(3, null, getParentActivity());
            ieVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new uo2(this, ieVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        ye7.t1(i).a3(-j2, j, false, z, new jz(this, j2, (byte) 1));
    }

    public final void b0(ebc ebcVar) {
        wo2 wo2Var;
        if (ebcVar.d == 1) {
            wo2Var = this;
            jk.O(getParentActivity(), wo2Var, nd6.M0(2131751839, null), null, nd6.M0(2131751840, null), null, Integer.MAX_VALUE, nd6.M0(2131751686, null), this.resourceProvider, new to2(this));
        } else {
            wo2Var = this;
        }
        Object obj = ebcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            wo2Var.getMessagesController().N0(Long.valueOf(-wo2Var.b));
            wo2Var.showDialog(new qo2(wo2Var.getParentActivity(), chat, wo2Var.b, new ox1(wo2Var, chat, (byte) 9)));
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new ge0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 1));
        h15 h15Var = new h15();
        h15Var.a(getThemedColor(brb.d6));
        this.a = h15Var;
        lm0 lm0Var = new lm0(h15Var, h15Var, h15Var);
        this.actionBar.setBackground(null);
        this.actionBar.Q(lm0Var, swd.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        asb.h(brb.a7, null, frameLayout);
        vo2 vo2Var = new vo2(context, this.resourceProvider);
        this.h = vo2Var;
        vo2Var.setTitle(nd6.M0(2131751780, null));
        vo2 vo2Var2 = this.h;
        if (this.d != null) {
            i = 2131751866;
        } else if (de2.V(this.c)) {
            i = 2131751865;
        } else {
            i = 2131751864;
        }
        vo2Var2.setSubtitle(nd6.M0(i, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new rc0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new rc0(this.c));
            }
        }
        scc sccVar = new scc(this, new so2(this, (byte) 0), new to2(this), new d32(this, (byte) 27));
        this.f = sccVar;
        sccVar.setClipToPadding(false);
        scc sccVar2 = this.f;
        ncc nccVar = sccVar2.g3;
        nccVar.r = false;
        nccVar.s = true;
        sccVar2.t1();
        this.e.addView(this.f, dve.c(-1.0f, -1));
        this.e.addView(this.actionBar, dve.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == op7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View D1 = this.f.D1((int) (j ^ (j >>> 32)));
            if (D1 instanceof rx8) {
                rx8 rx8Var = (rx8) D1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                rx8Var.setSubLabel(nd6.G(i3, "Chats", new Object[0]));
                return;
            }
            this.f.g3.O(false);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("dialog_id", 0L);
        this.c = getMessagesController().N0(Long.valueOf(-this.b));
        this.d = getMessagesController().Y1(Long.valueOf(this.b));
        this.n = getMessagesController().H4;
        ye7 messagesController = getMessagesController();
        zf2 zf2Var = new zf2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new lc((byte) 0), new yb7(messagesController, zf2Var, (byte) 2)), i);
        op7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        nba nbaVar = new nba(notificationCenter, this);
        nbaVar.b(op7.T);
        this.r = nbaVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        nba nbaVar = this.r;
        if (nbaVar != null) {
            nbaVar.a();
            this.r = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        super.onInsets(i, i2, i3, i4);
        this.f.setPadding(0, i2, 0, i4);
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            h15 h15Var = this.a;
            if (h15Var != null) {
                h15Var.a(getThemedColor(brb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
