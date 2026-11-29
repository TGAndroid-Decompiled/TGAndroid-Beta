package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class we5 extends e implements kp7 {
    public ve5 a;
    public u99 b;
    public g44 c;
    public long d;
    public boolean e;
    public TLRPC.TL_chatInviteExported f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;

    public final void Z(boolean z) {
        this.e = true;
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.peer = getMessagesController().k1(-this.d);
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_exportChatInvite, new t91((byte) 5, this, z)), this.classGuid);
        ve5 ve5Var = this.a;
        if (ve5Var != null) {
            ve5Var.f();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.B6));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.d7));
        hashSet.add(Integer.valueOf(brb.i6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        this.simpleActionBar.setTitle(nd6.M0(2131748871, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 26));
        this.a = new ve5(this, context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        g44 g44Var = new g44(context, null);
        this.c = g44Var;
        g44Var.b();
        u99 u99Var = new u99(context, null);
        this.b = u99Var;
        u99Var.t1();
        this.b.setSectionsDrawBackground(true);
        this.b.setLayoutManager(new v66(1, false));
        this.b.setEmptyView(this.c);
        this.b.setVerticalScrollBarEnabled(false);
        frameLayout.addView(this.b, dve.e(-1, -1, 51));
        frameLayout.addView(this.c, dve.e(-1, -1, 51));
        this.b.setAdapter(this.a);
        this.b.setOnItemClickListener(new mh4(this, (byte) 4));
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        long j = this.d;
        if (i == op7.T) {
            int intValue = ((Integer) objArr[1]).intValue();
            if (((TLRPC.ChatFull) objArr[0]).id == j && intValue == this.classGuid) {
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) getMessagesController().r.f(j);
                this.f = tL_chatInviteExported;
                if (tL_chatInviteExported == null) {
                    Z(false);
                    return;
                }
                this.e = false;
                ve5 ve5Var = this.a;
                if (ve5Var != null) {
                    ve5Var.f();
                }
            }
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new csb(this.c, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h6));
        return arrayList;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        op7.f(this.currentAccount).b(this, op7.T);
        getMessagesController().f3(this.classGuid, this.d, true);
        this.e = true;
        this.h = true;
        this.n = 2;
        this.r = 3;
        this.s = 4;
        this.x = 6;
        this.w = 5;
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.T);
    }

    @Override
    public final void onResume() {
        super.onResume();
        ve5 ve5Var = this.a;
        if (ve5Var != null) {
            ve5Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            g44 g44Var = this.c;
            if (g44Var != null) {
                g44Var.setProgressBarColor(brb.w0(null, brb.h6, false));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
