package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class zn2 extends e implements ap7 {
    public l05 a;
    public long b;
    public TLRPC.Chat c;
    public TLRPC.User d;
    public FrameLayout e;
    public hcc f;
    public yn2 h;
    public ArrayList n;
    public hba r;

    public final void X(String str, boolean z) {
        if (!fd2.T(this.c) && this.d == null) {
            hd hdVar = new hd(3, null, getParentActivity());
            hdVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new zf(this, hdVar, str, z, (byte) 2), null);
            return;
        }
        ce7 messagesController = getMessagesController();
        long j = this.b;
        vn2 vn2Var = new vn2(this, (byte) 1);
        messagesController.getClass();
        TL_communities.TL_communities_create tL_communities_create = new TL_communities.TL_communities_create();
        tL_communities_create.title = str;
        tL_communities_create.peer = messagesController.j1(j);
        tL_communities_create.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tL_communities_create, new hc((byte) 0), new vu4(vn2Var, (byte) 19));
    }

    public final void Y(long j, boolean z) {
        if (!fd2.T(this.c) && this.d == null) {
            hd hdVar = new hd(3, null, getParentActivity());
            hdVar.q(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new xn2(this, hdVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        ce7.s1(i).Z2(-j2, j, false, z, new jy(this, j2, (byte) 1));
    }

    public final void Z(tac tacVar) {
        zn2 zn2Var;
        if (tacVar.d == 1) {
            zn2Var = this;
            ij.O(getParentActivity(), zn2Var, sc6.M0(2131751863, null), null, sc6.M0(2131751864, null), null, Integer.MAX_VALUE, sc6.M0(2131751710, null), this.resourceProvider, new wn2(this));
        } else {
            zn2Var = this;
        }
        Object obj = tacVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            zn2Var.getMessagesController().M0(Long.valueOf(-zn2Var.b));
            zn2Var.showDialog(new tn2(zn2Var.getParentActivity(), chat, zn2Var.b, new ux1(zn2Var, chat, (byte) 8)));
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 1));
        l05 l05Var = new l05();
        l05Var.a(getThemedColor(pqb.d6));
        this.a = l05Var;
        ll0 ll0Var = new ll0(l05Var, l05Var, l05Var);
        this.actionBar.setBackground(null);
        this.actionBar.P(ll0Var, awd.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        nrb.h(pqb.a7, null, frameLayout);
        yn2 yn2Var = new yn2(context, this.resourceProvider);
        this.h = yn2Var;
        yn2Var.setTitle(sc6.M0(2131751804, null));
        yn2 yn2Var2 = this.h;
        if (this.d != null) {
            i = 2131751890;
        } else if (fd2.V(this.c)) {
            i = 2131751889;
        } else {
            i = 2131751888;
        }
        yn2Var2.setSubtitle(sc6.M0(i, null));
        this.h.setTag(-33024);
        TLRPC.User user = this.d;
        if (user != null) {
            this.h.a.g(user, new rb0(0, this.d));
        } else {
            TLRPC.Chat chat = this.c;
            if (chat != null) {
                this.h.a.g(chat, new rb0(this.c));
            }
        }
        hcc hccVar = new hcc(this, new vn2(this, (byte) 0), new wn2(this), new h22(this, (byte) 25));
        this.f = hccVar;
        hccVar.setClipToPadding(false);
        hcc hccVar2 = this.f;
        ccc cccVar = hccVar2.g3;
        cccVar.r = false;
        cccVar.s = true;
        hccVar2.u1();
        this.e.addView(this.f, que.c(-1.0f, -1));
        this.e.addView(this.actionBar, que.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == ep7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            long j = chatFull.id;
            View E1 = this.f.E1((int) (j ^ (j >>> 32)));
            if (E1 instanceof hx8) {
                hx8 hx8Var = (hx8) E1;
                ArrayList<TL_communities.CommunityPeer> arrayList = chatFull.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                hx8Var.setSubLabel(sc6.G(i3, "Chats", new Object[0]));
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
        this.d = getMessagesController().X1(Long.valueOf(this.b));
        this.n = getMessagesController().G4;
        ce7 messagesController = getMessagesController();
        cf2 cf2Var = new cf2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new TL_communities.TL_communities_getJoinedCommunities(), new hc((byte) 0), new qb7(messagesController, cf2Var, (byte) 0)), i);
        ep7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        hba hbaVar = new hba(notificationCenter, this);
        hbaVar.b(ep7.T);
        this.r = hbaVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        hba hbaVar = this.r;
        if (hbaVar != null) {
            hbaVar.a();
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
            l05 l05Var = this.a;
            if (l05Var != null) {
                l05Var.a(getThemedColor(pqb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
