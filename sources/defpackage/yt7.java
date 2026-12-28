package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class yt7 extends q4f {
    public String H;
    public tta I;
    public boolean J;
    public boolean K;
    public final mu7 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public av6 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public yt7(mu7 mu7Var) {
        this.e = mu7Var;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        tta a = this.simpleActionBar.E().a(0, 2131232517);
        a.N();
        a.H0 = new s30(this, (byte) 17);
        this.I = a;
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        r0();
        this.a.l(new rc7(this, (byte) 3));
        return this.fragmentView;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, o4f o4fVar) {
        if (this.h == 0 && TextUtils.isEmpty(this.H)) {
            if (!this.K && this.w) {
                d3f e = d3f.e(-1, ki6.M0(2131747853, null));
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
                iz4 iz4Var = new iz4(this, (byte) 23);
                int i2 = xt7.b;
                d3f M = d3f.M(xt7.class);
                M.y = longValue;
                M.H = iz4Var;
                arrayList.add(M);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                d3f e2 = d3f.e(-1, ki6.M0(2131747736, null));
                e2.g = false;
                arrayList.add(e2);
            }
            if (!this.s && this.w) {
                arrayList.add(d3f.q(-2, 6));
            }
        }
        arrayList.add(d3f.E(ki6.M0(2131747852, null)));
    }

    @Override
    public final CharSequence i0() {
        return ki6.M0(2131747854, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
        long j = d3fVar.y;
        if (j != 0) {
            o0(j);
        }
    }

    @Override
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    public final void l0(String str, TLObject tLObject, boolean z) {
        String str2;
        long j;
        int i = 0;
        this.x = 0;
        this.r = false;
        if (TextUtils.isEmpty(this.H)) {
            str2 = null;
        } else {
            str2 = this.H;
        }
        if (!TextUtils.equals(str, str2)) {
            return;
        }
        if (!(tLObject instanceof b8d)) {
            this.s = true;
            return;
        }
        b8d b8dVar = (b8d) tLObject;
        getMessagesController().q4(b8dVar.users, false);
        getMessagesController().j4(b8dVar.chats, false);
        ArrayList arrayList = this.f;
        if (z) {
            arrayList.clear();
        }
        ArrayList<a8d> arrayList2 = b8dVar.items;
        int size = arrayList2.size();
        while (i < size) {
            a8d a8dVar = arrayList2.get(i);
            i++;
            cic cicVar = a8dVar.peer;
            if (cicVar == null) {
                j = 0;
            } else {
                j = -fj3.n(cicVar);
            }
            if (j > 0 && !arrayList.contains(Long.valueOf(j))) {
                arrayList.add(Long.valueOf(j));
            }
        }
        String str3 = b8dVar.next_offset;
        this.n = str3;
        boolean isEmpty = TextUtils.isEmpty(str3);
        this.s = isEmpty;
        this.w = true;
        if (str == null) {
            this.h = b8dVar.count;
            if (z && isEmpty) {
                ArrayList arrayList3 = ju7.e(this.currentAccount).g;
                arrayList3.clear();
                arrayList3.addAll(arrayList);
            }
        }
        xa xaVar = this.a;
        if (xaVar != null) {
            xaVar.j3.O(true);
        }
        r0();
    }

    public final void m0(int i, long j, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            return;
        }
        ArrayList arrayList = ju7.e(this.currentAccount).g;
        arrayList.remove(Long.valueOf(j));
        arrayList.add(0, Long.valueOf(j));
        if (!isFinishing()) {
            Long valueOf = Long.valueOf(j);
            ArrayList arrayList2 = this.f;
            if (!arrayList2.contains(valueOf)) {
                this.K = false;
                arrayList2.add(Math.min(i, arrayList2.size()), Long.valueOf(j));
                int i2 = this.h + 1;
                this.h = i2;
                mu7 mu7Var = this.e;
                if (mu7Var != null) {
                    qu7 qu7Var = mu7Var.b;
                    qu7Var.f = true;
                    qu7Var.L = i2;
                }
                xa xaVar = this.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                }
                r0();
                u41.b0(this).g0(tL_error, false);
                return;
            }
        }
        u41.e0(tL_error);
    }

    public final void n0(boolean z) {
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
            if (TextUtils.isEmpty(this.H)) {
                str = null;
            } else {
                str = this.H;
            }
            ?? tLMethod = new TLMethod();
            tLMethod.query = str;
            String str3 = this.n;
            if (str3 != null) {
                str2 = str3;
            }
            tLMethod.offset = str2;
            tLMethod.limit = 50;
            this.x = getConnectionsManager().sendRequest(tLMethod, new lk1(this, str, TextUtils.isEmpty(str2), (byte) 11));
        }
    }

    public final void o0(long j) {
        Bundle k = ss6.k(j, "chat_id");
        if (getMessagesController().C(k, this, null, null)) {
            presentFragment(new yv1(k));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        tub R;
        ArrayList arrayList = new ArrayList(ju7.e(this.currentAccount).g);
        ArrayList arrayList2 = this.f;
        arrayList2.addAll(arrayList);
        this.h = arrayList2.size();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Long l = (Long) obj;
            if (getMessagesController().O0(l) == null && (R = getMessagesStorage().R(l.longValue())) != null) {
                getMessagesController().h4(R, true);
            }
        }
        n0(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        av6 av6Var = this.y;
        if (av6Var != null) {
            nm.r(av6Var);
        }
        if (this.x != 0) {
            getConnectionsManager().cancelRequest(this.x, true);
        }
        super.onFragmentDestroy();
    }

    public final void p0(String str) {
        long j;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (TextUtils.equals(str, this.H)) {
            return;
        }
        this.H = str;
        av6 av6Var = this.y;
        if (av6Var != null) {
            nm.r(av6Var);
        }
        av6 av6Var2 = new av6(this, (byte) 27);
        this.y = av6Var2;
        if (str == null) {
            j = 0;
        } else {
            j = 300;
        }
        nm.i3(av6Var2, j);
    }

    public final void q0(long j) {
        SpannableStringBuilder X2;
        Long valueOf = Long.valueOf(j);
        ArrayList arrayList = this.f;
        int indexOf = arrayList.indexOf(valueOf);
        if (arrayList.remove(Long.valueOf(j))) {
            int max = Math.max(0, this.h - 1);
            this.h = max;
            if (max == 0) {
                this.K = true;
            }
            ju7.m(this.currentAccount, j, new wt7(this, j, indexOf, (byte) 0), false);
            mu7 mu7Var = this.e;
            if (mu7Var != null) {
                int i = this.h;
                qu7 qu7Var = mu7Var.b;
                qu7Var.f = true;
                qu7Var.L = i;
            }
            this.a.j3.O(true);
            r0();
            tub O0 = getMessagesController().O0(Long.valueOf(j));
            e eVar = null;
            if (O0 == null) {
                X2 = null;
            } else {
                X2 = nm.X2(ki6.a0(null, null, 2131747840, O0.title));
            }
            if (this.h == 0) {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                nm.i3(new jg7(this, eVar, X2, (byte) 18), 300L);
            } else if (X2 != null) {
                u41.b0(this).Q(2131624127, 36, X2).j();
            }
        }
    }

    public final void r0() {
        int i;
        tta ttaVar = this.I;
        if (ttaVar != null && !this.J) {
            if (this.h >= 7) {
                i = 0;
            } else {
                i = 8;
            }
            ttaVar.setVisibility(i);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
