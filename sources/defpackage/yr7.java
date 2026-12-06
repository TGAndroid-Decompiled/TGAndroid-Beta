package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.ui.ActionBar.e;
public final class yr7 extends jhc {
    public String E;
    public hta F;
    public boolean G;
    public boolean H;
    public final ns7 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public ub7 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public yr7(ns7 ns7Var) {
        this.e = ns7Var;
    }

    @Override
    public final void Z(ArrayList arrayList, hhc hhcVar) {
        if (this.h == 0 && TextUtils.isEmpty(this.E)) {
            if (!this.H && this.w) {
                yfc e = yfc.e(-1, fg6.M0(2131747963, null));
                e.g = false;
                arrayList.add(e);
            }
        } else {
            ArrayList arrayList2 = this.f;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                long longValue = ((Long) obj).longValue();
                ox4 ox4Var = new ox4(this, (byte) 23);
                int i2 = xr7.b;
                yfc L = yfc.L(xr7.class);
                L.y = longValue;
                L.H = ox4Var;
                arrayList.add(L);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                yfc e2 = yfc.e(-1, fg6.M0(2131747846, null));
                e2.g = false;
                arrayList.add(e2);
            }
            if (!this.s && this.w) {
                arrayList.add(yfc.q(-2, 6));
            }
        }
        arrayList.add(yfc.D(fg6.M0(2131747962, null)));
    }

    @Override
    public final CharSequence a0() {
        return fg6.M0(2131747964, null);
    }

    @Override
    public final void b0(yfc yfcVar, View view) {
        long j = yfcVar.y;
        if (j != 0) {
            g0(j);
        }
    }

    @Override
    public final boolean c0(yfc yfcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        hta a = this.simpleActionBar.D().a(0, 2131232510);
        a.N();
        a.E0 = new u20(this, (byte) 17);
        this.F = a;
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        j0();
        this.a.j(new wr7(this, (byte) 0));
        return this.fragmentView;
    }

    public final void d0(String str, TLObject tLObject, boolean z) {
        String str2;
        long j;
        int i = 0;
        this.x = 0;
        this.r = false;
        if (TextUtils.isEmpty(this.E)) {
            str2 = null;
        } else {
            str2 = this.E;
        }
        if (!TextUtils.equals(str, str2)) {
            return;
        }
        if (!(tLObject instanceof TL_feed.HiddenChannels)) {
            this.s = true;
            return;
        }
        TL_feed.HiddenChannels hiddenChannels = (TL_feed.HiddenChannels) tLObject;
        getMessagesController().k4(hiddenChannels.users, false);
        getMessagesController().d4(hiddenChannels.chats, false);
        ArrayList arrayList = this.f;
        if (z) {
            arrayList.clear();
        }
        ArrayList<TL_feed.HiddenChannel> arrayList2 = hiddenChannels.items;
        int size = arrayList2.size();
        while (i < size) {
            TL_feed.HiddenChannel hiddenChannel = arrayList2.get(i);
            i++;
            TLRPC.Peer peer = hiddenChannel.peer;
            if (peer == null) {
                j = 0;
            } else {
                j = -ai3.n(peer);
            }
            if (j > 0 && !arrayList.contains(Long.valueOf(j))) {
                arrayList.add(Long.valueOf(j));
            }
        }
        String str3 = hiddenChannels.next_offset;
        this.n = str3;
        boolean isEmpty = TextUtils.isEmpty(str3);
        this.s = isEmpty;
        this.w = true;
        if (str == null) {
            this.h = hiddenChannels.count;
            if (z && isEmpty) {
                ArrayList arrayList3 = ks7.e(this.currentAccount).g;
                arrayList3.clear();
                arrayList3.addAll(arrayList);
            }
        }
        ya yaVar = this.a;
        if (yaVar != null) {
            yaVar.h3.O(true);
        }
        j0();
    }

    public final void e0(int i, long j, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            return;
        }
        ArrayList arrayList = ks7.e(this.currentAccount).g;
        arrayList.remove(Long.valueOf(j));
        arrayList.add(0, Long.valueOf(j));
        if (!isFinishing()) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList2 = this.f;
            if (!arrayList2.contains(valueOf)) {
                this.H = false;
                arrayList2.add(Math.min(i, arrayList2.size()), Long.valueOf(j));
                int i2 = this.h + 1;
                this.h = i2;
                ns7 ns7Var = this.e;
                if (ns7Var != null) {
                    ss7 ss7Var = ns7Var.b;
                    ss7Var.f = true;
                    ss7Var.I = i2;
                }
                ya yaVar = this.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                }
                j0();
                h41.b0(this).g0(tL_error, false);
                return;
            }
        }
        h41.e0(tL_error);
    }

    public final void f0(boolean z) {
        String str;
        String str2 = "";
        if (z) {
            if (this.x != 0) {
                getConnectionsManager().cancelRequest(this.x, true);
            }
            this.x = 0;
            this.r = false;
            this.n = "";
            this.s = false;
        }
        if (!this.r && !this.s) {
            this.r = true;
            if (TextUtils.isEmpty(this.E)) {
                str = null;
            } else {
                str = this.E;
            }
            TL_feed.TL_feed_getHiddenChannels tL_feed_getHiddenChannels = new TL_feed.TL_feed_getHiddenChannels();
            tL_feed_getHiddenChannels.query = str;
            String str3 = this.n;
            if (str3 != null) {
                str2 = str3;
            }
            tL_feed_getHiddenChannels.offset = str2;
            tL_feed_getHiddenChannels.limit = 50;
            this.x = getConnectionsManager().sendRequest(tL_feed_getHiddenChannels, new ck1(this, str, TextUtils.isEmpty(str2), (byte) 11));
        }
    }

    public final void g0(long j) {
        Bundle k = ez6.k(j, "chat_id");
        if (getMessagesController().C(k, this, null, null)) {
            presentFragment(new gw1(k));
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(String str) {
        long j;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (TextUtils.equals(str, this.E)) {
            return;
        }
        this.E = str;
        ub7 ub7Var = this.y;
        if (ub7Var != null) {
            ul.r(ub7Var);
        }
        ub7 ub7Var2 = new ub7(this, (byte) 14);
        this.y = ub7Var2;
        if (str == null) {
            j = 0;
        } else {
            j = 300;
        }
        ul.f3(ub7Var2, j);
    }

    public final void i0(long j) {
        SpannableStringBuilder U2;
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.f;
        int indexOf = arrayList.indexOf(valueOf);
        if (arrayList.remove(Long.valueOf(j))) {
            int max = Math.max(0, this.h - 1);
            this.h = max;
            if (max == 0) {
                this.H = true;
            }
            ks7.m(this.currentAccount, j, new vr7(this, j, indexOf, (byte) 0), false);
            ns7 ns7Var = this.e;
            if (ns7Var != null) {
                int i = this.h;
                ss7 ss7Var = ns7Var.b;
                ss7Var.f = true;
                ss7Var.I = i;
            }
            this.a.h3.O(true);
            j0();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
            e eVar = null;
            if (M0 == null) {
                U2 = null;
            } else {
                U2 = ul.U2(fg6.a0(null, null, 2131747950, M0.title));
            }
            if (this.h == 0) {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                ul.f3(new ci7(this, eVar, U2, (byte) 12), 300L);
            } else if (U2 != null) {
                h41.b0(this).Q(2131624110, 36, U2).j();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int i;
        hta htaVar = this.F;
        if (htaVar != null && !this.G) {
            if (this.h >= 7) {
                i = 0;
            } else {
                i = 8;
            }
            htaVar.setVisibility(i);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        TLRPC.Chat Q;
        ArrayList arrayList = new ArrayList(ks7.e(this.currentAccount).g);
        ArrayList arrayList2 = this.f;
        arrayList2.addAll(arrayList);
        this.h = arrayList2.size();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Long l = (Long) obj;
            if (getMessagesController().M0(l) == null && (Q = getMessagesStorage().Q(l.longValue())) != null) {
                getMessagesController().b4(Q, true);
            }
        }
        f0(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ub7 ub7Var = this.y;
        if (ub7Var != null) {
            ul.r(ub7Var);
        }
        if (this.x != 0) {
            getConnectionsManager().cancelRequest(this.x, true);
        }
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
