package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tlgen.TLMethod_communities_create;
import org.telegram.tlgen.TLMethod_communities_getJoinedCommunities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class zp2 extends e implements tw7 {
    public u55 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public pmc f;
    public yp2 h;
    public ArrayList n;
    public xcd r;

    public final void Z(String str, boolean z) {
        if (!bf2.T(this.c) && this.d == null) {
            de deVar = new de(3, null, getParentActivity());
            deVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new ug(this, deVar, str, z, (byte) 2), null);
            return;
        }
        pk7 messagesController = getMessagesController();
        long j = this.b;
        vp2 vp2Var = new vp2(this, (byte) 1);
        messagesController.getClass();
        TLMethod_communities_create tLMethod_communities_create = new TLMethod_communities_create();
        tLMethod_communities_create.title = str;
        tLMethod_communities_create.peer = messagesController.l1(j);
        tLMethod_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod_communities_create, new tc((byte) 0), new ny4(vp2Var, (byte) 20));
    }

    public final void a0(long j, boolean z) {
        if (!bf2.T(this.c) && this.d == null) {
            de deVar = new de(3, null, getParentActivity());
            deVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new xp2(this, deVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        pk7.u1(i).a3(-j2, j, false, z, new uz(this, j2, (byte) 1));
    }

    public final void b0(ykc ykcVar) {
        zp2 zp2Var;
        if (ykcVar.d == 1) {
            zp2Var = this;
            dk.O(getParentActivity(), zp2Var, wi6.M0(2131751862, null), null, wi6.M0(2131751863, null), null, Integer.MAX_VALUE, wi6.M0(2131751709, null), this.resourceProvider, new wp2(this));
        } else {
            zp2Var = this;
        }
        Object obj = ykcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            zp2Var.getMessagesController().M0(Long.valueOf(-zp2Var.b));
            zp2Var.showDialog(new tp2(zp2Var.getParentActivity(), chat, zp2Var.b, new nx1(zp2Var, chat, (byte) 9)));
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, (byte) 1));
        u55 u55Var = new u55();
        u55Var.a(getThemedColor(p0c.X5));
        this.a = u55Var;
        sm0 sm0Var = new sm0(u55Var, u55Var, u55Var);
        this.actionBar.setBackground(null);
        this.actionBar.S(sm0Var, v7e.p(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        r1c.h(p0c.U6, null, frameLayout);
        yp2 yp2Var = new yp2(context, this.resourceProvider);
        this.h = yp2Var;
        yp2Var.setTitle(wi6.M0(2131751803, null));
        yp2 yp2Var2 = this.h;
        if (this.d != null) {
            i = 2131751889;
        } else if (bf2.V(this.c)) {
            i = 2131751888;
        } else {
            i = 2131751887;
        }
        yp2Var2.setSubtitle(wi6.M0(i, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new ad0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new ad0(this.c));
            }
        }
        pmc pmcVar = new pmc(this, new vp2(this, (byte) 0), new wp2(this), new i32(this, (byte) 27));
        this.f = pmcVar;
        pmcVar.setClipToPadding(false);
        pmc pmcVar2 = this.f;
        jmc jmcVar = pmcVar2.g3;
        jmcVar.r = false;
        jmcVar.s = true;
        pmcVar2.z1();
        this.e.addView(this.f, o6f.c(-1.0f, -1));
        this.e.addView(this.actionBar, o6f.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == xw7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View J1 = this.f.J1((int) (j ^ (j >>> 32)));
            if (J1 instanceof d69) {
                d69 d69Var = (d69) J1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                d69Var.setSubLabel(wi6.G(i3, "Chats", new Object[0]));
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
        this.c = getMessagesController().M0(Long.valueOf(-this.b));
        this.d = getMessagesController().Z1(Long.valueOf(this.b));
        this.n = getMessagesController().K4;
        pk7 messagesController = getMessagesController();
        ah2 ah2Var = new ah2(this, (byte) 27);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TLMethod_communities_getJoinedCommunities(), new tc((byte) 0), new xg2(messagesController, ah2Var, (byte) 29)), i);
        xw7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        xcd xcdVar = new xcd(notificationCenter, this);
        xcdVar.b(xw7.V);
        this.r = xcdVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        xcd xcdVar = this.r;
        if (xcdVar != null) {
            xcdVar.a();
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
            u55 u55Var = this.a;
            if (u55Var != null) {
                u55Var.a(getThemedColor(p0c.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
