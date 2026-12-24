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
import org.telegram.tlgen.TLMethod_feed_getHiddenChannels;
import org.telegram.ui.ActionBar.e;
public final class yu7 extends lmc {
    public String E;
    public kxa F;
    public boolean G;
    public boolean H;
    public final nv7 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public hb7 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public yu7(nv7 nv7Var) {
        this.e = nv7Var;
    }

    @Override
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        if (this.h == 0 && TextUtils.isEmpty(this.E)) {
            if (!this.H && this.w) {
                ykc e = ykc.e(-1, wi6.M0(2131747881, null));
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
                ny4 ny4Var = new ny4(this, (byte) 23);
                int i2 = xu7.b;
                ykc M = ykc.M(xu7.class);
                M.y = longValue;
                M.H = ny4Var;
                arrayList.add(M);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                ykc e2 = ykc.e(-1, wi6.M0(2131747764, null));
                e2.g = false;
                arrayList.add(e2);
            }
            if (!this.s && this.w) {
                arrayList.add(ykc.q(-2, 6));
            }
        }
        arrayList.add(ykc.E(wi6.M0(2131747880, null)));
    }

    @Override
    public final CharSequence a0() {
        return wi6.M0(2131747882, null);
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
        long j = ykcVar.y;
        if (j != 0) {
            g0(j);
        }
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        kxa a = this.simpleActionBar.D().a(0, 2131232516);
        a.N();
        a.E0 = new y20(this, (byte) 17);
        this.F = a;
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        j0();
        this.a.l(new eq7(this, (byte) 1));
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
        getMessagesController().m4(hiddenChannels.users, false);
        getMessagesController().f4(hiddenChannels.chats, false);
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
                j = -qi3.n(peer);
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
                ArrayList arrayList3 = kv7.e(this.currentAccount).g;
                arrayList3.clear();
                arrayList3.addAll(arrayList);
            }
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.g3.O(true);
        }
        j0();
    }

    public final void e0(int i, long j, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            return;
        }
        ArrayList arrayList = kv7.e(this.currentAccount).g;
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
                nv7 nv7Var = this.e;
                if (nv7Var != null) {
                    rv7 rv7Var = nv7Var.b;
                    rv7Var.f = true;
                    rv7Var.I = i2;
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.g3.O(true);
                }
                j0();
                j41.b0(this).g0(tL_error, false);
                return;
            }
        }
        j41.e0(tL_error);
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
            TLMethod_feed_getHiddenChannels tLMethod_feed_getHiddenChannels = new TLMethod_feed_getHiddenChannels();
            tLMethod_feed_getHiddenChannels.query = str;
            String str3 = this.n;
            if (str3 != null) {
                str2 = str3;
            }
            tLMethod_feed_getHiddenChannels.offset = str2;
            tLMethod_feed_getHiddenChannels.limit = 50;
            this.x = getConnectionsManager().sendRequest(tLMethod_feed_getHiddenChannels, new fk1(this, str, TextUtils.isEmpty(str2), (byte) 11));
        }
    }

    public final void g0(long j) {
        Bundle k = j47.k(j, "chat_id");
        if (getMessagesController().C(k, this, null, null)) {
            presentFragment(new zv1(k));
        }
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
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
        hb7 hb7Var = this.y;
        if (hb7Var != null) {
            bm.r(hb7Var);
        }
        hb7 hb7Var2 = new hb7(this, (byte) 17);
        this.y = hb7Var2;
        if (str == null) {
            j = 0;
        } else {
            j = 300;
        }
        bm.h3(hb7Var2, j);
    }

    public final void i0(long j) {
        SpannableStringBuilder W2;
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.f;
        int indexOf = arrayList.indexOf(valueOf);
        if (arrayList.remove(Long.valueOf(j))) {
            int max = Math.max(0, this.h - 1);
            this.h = max;
            if (max == 0) {
                this.H = true;
            }
            kv7.m(this.currentAccount, j, new wu7(this, j, indexOf, (byte) 0), false);
            nv7 nv7Var = this.e;
            if (nv7Var != null) {
                int i = this.h;
                rv7 rv7Var = nv7Var.b;
                rv7Var.f = true;
                rv7Var.I = i;
            }
            this.a.g3.O(true);
            j0();
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(j));
            e eVar = null;
            if (M0 == null) {
                W2 = null;
            } else {
                W2 = bm.W2(wi6.a0(null, null, 2131747868, M0.title));
            }
            if (this.h == 0) {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                bm.h3(new ki7(this, eVar, W2, (byte) 17), 300L);
            } else if (W2 != null) {
                j41.b0(this).Q(2131624111, 36, W2).j();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        int i;
        kxa kxaVar = this.F;
        if (kxaVar != null && !this.G) {
            if (this.h >= 7) {
                i = 0;
            } else {
                i = 8;
            }
            kxaVar.setVisibility(i);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        TLRPC.Chat Q;
        ArrayList arrayList = new ArrayList(kv7.e(this.currentAccount).g);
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
                getMessagesController().d4(Q, true);
            }
        }
        f0(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        hb7 hb7Var = this.y;
        if (hb7Var != null) {
            bm.r(hb7Var);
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
