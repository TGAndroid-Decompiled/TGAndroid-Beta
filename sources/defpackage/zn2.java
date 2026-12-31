package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class zn2 extends e implements ss7 {
    public g45 a;
    public long b;
    public iqb c;
    public s8d d;
    public FrameLayout e;
    public pgf f;
    public yn2 h;
    public ArrayList n;
    public r7g r;

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setBackButtonDrawable(new ze0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 1));
        g45 g45Var = new g45();
        g45Var.a(getThemedColor(ave.X5));
        this.a = g45Var;
        en0 en0Var = new en0(g45Var, g45Var, g45Var);
        this.actionBar.setBackground(null);
        this.actionBar.U(en0Var, u3h.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        bwe.h(ave.U6, null, frameLayout);
        yn2 yn2Var = new yn2(context, this.resourceProvider);
        this.h = yn2Var;
        yn2Var.setTitle(rf6.M0(2131751770, null));
        yn2 yn2Var2 = this.h;
        if (this.d != null) {
            i = 2131751856;
        } else if (gd2.V(this.c)) {
            i = 2131751855;
        } else {
            i = 2131751854;
        }
        yn2Var2.setSubtitle(rf6.M0(i, null));
        this.h.setTag(-33024);
        s8d s8dVar = this.d;
        if (s8dVar != null) {
            this.h.a.g(s8dVar, new nd0(0, this.d));
        } else {
            iqb iqbVar = this.c;
            if (iqbVar != null) {
                this.h.a.g(iqbVar, new nd0(this.c));
            }
        }
        pgf pgfVar = new pgf(this, new un2(this, (byte) 0), new vn2(this), new wn2(this, (byte) 0));
        this.f = pgfVar;
        pgfVar.setClipToPadding(false);
        pgf pgfVar2 = this.f;
        kgf kgfVar = pgfVar2.j3;
        kgfVar.r = false;
        kgfVar.s = true;
        pgfVar2.z1();
        this.e.addView(this.f, g2i.c(-1.0f, -1));
        this.e.addView(this.actionBar, g2i.e(-1, -2, 48));
        FrameLayout frameLayout2 = this.e;
        this.fragmentView = frameLayout2;
        return frameLayout2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            long j = lqbVar.id;
            View K1 = this.f.K1((int) (j ^ (j >>> 32)));
            if (K1 instanceof f09) {
                f09 f09Var = (f09) K1;
                ArrayList<eub> arrayList = lqbVar.linked_peers;
                if (arrayList != null) {
                    i3 = arrayList.size();
                } else {
                    i3 = 0;
                }
                f09Var.setSubLabel(rf6.G(i3, "Chats", new Object[0]));
                return;
            }
            this.f.j3.O(false);
        }
    }

    public final void e0(String str, boolean z) {
        if (!gd2.T(this.c) && this.d == null) {
            bf bfVar = new bf(3, null, getParentActivity());
            bfVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new th(this, bfVar, str, z, (byte) 2), null);
            return;
        }
        gg7 messagesController = getMessagesController();
        long j = this.b;
        un2 un2Var = new un2(this, (byte) 1);
        messagesController.getClass();
        ?? tLMethod = new TLMethod();
        tLMethod.title = str;
        tLMethod.peer = messagesController.n1(j);
        tLMethod.hidden = z;
        messagesController.getConnectionsManager().sendRequestTypedAndProcessUpdates(tLMethod, new mc((byte) 0), new tw4(un2Var, (byte) 20));
    }

    public final void f0(long j, boolean z) {
        if (!gd2.T(this.c) && this.d == null) {
            bf bfVar = new bf(3, null, getParentActivity());
            bfVar.r(250L);
            getMessagesController().R(getParentActivity(), -this.b, this, new xn2(this, bfVar, j, z, (byte) 0), null);
            return;
        }
        int i = this.currentAccount;
        long j2 = -this.b;
        gg7.w1(i).b3(-j2, j, false, z, new f00(this, j2, (byte) 1));
    }

    public final void i0(aff affVar) {
        zn2 zn2Var;
        if (affVar.d == 1) {
            zn2Var = this;
            sk.O(getParentActivity(), zn2Var, rf6.M0(2131751829, null), null, rf6.M0(2131751830, null), null, Integer.MAX_VALUE, rf6.M0(2131751676, null), this.resourceProvider, new vn2(this));
        } else {
            zn2Var = this;
        }
        Object obj = affVar.H;
        if (obj instanceof iqb) {
            iqb iqbVar = (iqb) obj;
            zn2Var.getMessagesController().O0(Long.valueOf(-zn2Var.b));
            zn2Var.showDialog(new sn2(zn2Var.getParentActivity(), iqbVar, zn2Var.b, new mw1(zn2Var, iqbVar, (byte) 9)));
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("dialog_id", 0L);
        this.c = getMessagesController().O0(Long.valueOf(-this.b));
        this.d = getMessagesController().b2(Long.valueOf(this.b));
        this.n = getMessagesController().O4;
        gg7 messagesController = getMessagesController();
        af2 af2Var = new af2(this, (byte) 26);
        int i = this.classGuid;
        messagesController.getClass();
        messagesController.getConnectionsManager().bindRequestToGuid(messagesController.getConnectionsManager().sendRequestTyped(new ewd((byte) 20), new mc((byte) 0), new cd7(messagesController, af2Var, (byte) 1)), i);
        ws7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        r7g r7gVar = new r7g(notificationCenter, this);
        r7gVar.b(ws7.V);
        this.r = r7gVar;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        r7g r7gVar = this.r;
        if (r7gVar != null) {
            r7gVar.a();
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
            g45 g45Var = this.a;
            if (g45Var != null) {
                g45Var.a(getThemedColor(ave.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
