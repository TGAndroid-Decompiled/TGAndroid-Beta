package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class wq7 extends mgf {
    public String H;
    public woa I;
    public boolean J;
    public boolean K;
    public final lr7 e;
    public int h;
    public boolean r;
    public boolean s;
    public boolean w;
    public int x;
    public pt6 y;
    public final ArrayList f = new ArrayList();
    public String n = "";

    public wq7(lr7 lr7Var) {
        this.e = lr7Var;
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        woa a = this.simpleActionBar.E().a(0, 2131232517);
        a.O();
        a.H0 = new n30(this, (byte) 17);
        this.I = a;
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        q0();
        this.a.l(new q87(this, (byte) 4));
        return this.fragmentView;
    }

    @Override
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        if (this.h == 0 && TextUtils.isEmpty(this.H)) {
            if (!this.K && this.w) {
                aff e = aff.e(-1, rf6.M0(2131747820, null));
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
                tw4 tw4Var = new tw4(this, (byte) 23);
                int i2 = vq7.b;
                aff M = aff.M(vq7.class);
                M.y = longValue;
                M.H = tw4Var;
                arrayList.add(M);
            }
            if (arrayList2.isEmpty() && this.w && !this.r) {
                aff e2 = aff.e(-1, rf6.M0(2131747703, null));
                e2.g = false;
                arrayList.add(e2);
            }
            if (!this.s && this.w) {
                arrayList.add(aff.q(-2, 6));
            }
        }
        arrayList.add(aff.E(rf6.M0(2131747819, null)));
    }

    @Override
    public final CharSequence f0() {
        return rf6.M0(2131747821, null);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void i0(aff affVar, View view) {
        long j = affVar.y;
        if (j != 0) {
            n0(j);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(aff affVar, View view) {
        return false;
    }

    public final void k0(String str, TLObject tLObject, boolean z) {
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
        if (!(tLObject instanceof yid)) {
            this.s = true;
            return;
        }
        yid yidVar = (yid) tLObject;
        getMessagesController().o4(yidVar.users, false);
        getMessagesController().h4(yidVar.chats, false);
        ArrayList arrayList = this.f;
        if (z) {
            arrayList.clear();
        }
        ArrayList<xid> arrayList2 = yidVar.items;
        int size = arrayList2.size();
        while (i < size) {
            xid xidVar = arrayList2.get(i);
            i++;
            bnc bncVar = xidVar.peer;
            if (bncVar == null) {
                j = 0;
            } else {
                j = -nth.n(bncVar);
            }
            if (j > 0 && !arrayList.contains(Long.valueOf(j))) {
                arrayList.add(Long.valueOf(j));
            }
        }
        String str3 = yidVar.next_offset;
        this.n = str3;
        boolean isEmpty = TextUtils.isEmpty(str3);
        this.s = isEmpty;
        this.w = true;
        if (str == null) {
            this.h = yidVar.count;
            if (z && isEmpty) {
                ArrayList arrayList3 = ir7.e(this.currentAccount).g;
                arrayList3.clear();
                arrayList3.addAll(arrayList);
            }
        }
        za zaVar = this.a;
        if (zaVar != null) {
            zaVar.j3.O(true);
        }
        q0();
    }

    public final void l0(int i, long j, jxb jxbVar) {
        if (jxbVar == null) {
            return;
        }
        ArrayList arrayList = ir7.e(this.currentAccount).g;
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
                lr7 lr7Var = this.e;
                if (lr7Var != null) {
                    pr7 pr7Var = lr7Var.b;
                    pr7Var.f = true;
                    pr7Var.L = i2;
                }
                za zaVar = this.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                }
                q0();
                j41.b0(this).f0(jxbVar, false);
                return;
            }
        }
        j41.c0(jxbVar);
    }

    public final void m0(boolean z) {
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
            this.x = getConnectionsManager().sendRequest(tLMethod, new vj1(this, str, TextUtils.isEmpty(str2), (byte) 11));
        }
    }

    public final void n0(long j) {
        Bundle i = dd8.i(j, "chat_id");
        if (getMessagesController().C(i, this, null, null)) {
            presentFragment(new wu1(i));
        }
    }

    public final void o0(String str) {
        long j;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        if (TextUtils.equals(str, this.H)) {
            return;
        }
        this.H = str;
        pt6 pt6Var = this.y;
        if (pt6Var != null) {
            pm.r(pt6Var);
        }
        pt6 pt6Var2 = new pt6(this, (byte) 26);
        this.y = pt6Var2;
        if (str == null) {
            j = 0;
        } else {
            j = 300;
        }
        pm.i3(pt6Var2, j);
    }

    @Override
    public final boolean onFragmentCreate() {
        iqb S;
        ArrayList arrayList = new ArrayList(ir7.e(this.currentAccount).g);
        ArrayList arrayList2 = this.f;
        arrayList2.addAll(arrayList);
        this.h = arrayList2.size();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Long l = (Long) obj;
            if (getMessagesController().O0(l) == null && (S = getMessagesStorage().S(l.longValue())) != null) {
                getMessagesController().f4(true, S);
            }
        }
        m0(true);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        pt6 pt6Var = this.y;
        if (pt6Var != null) {
            pm.r(pt6Var);
        }
        if (this.x != 0) {
            getConnectionsManager().cancelRequest(this.x, true);
        }
        super.onFragmentDestroy();
    }

    public final void p0(long j) {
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
            ir7.m(this.currentAccount, j, new uq7(this, j, indexOf, (byte) 0), false);
            lr7 lr7Var = this.e;
            if (lr7Var != null) {
                int i = this.h;
                pr7 pr7Var = lr7Var.b;
                pr7Var.f = true;
                pr7Var.L = i;
            }
            this.a.j3.O(true);
            q0();
            iqb O0 = getMessagesController().O0(Long.valueOf(j));
            e eVar = null;
            if (O0 == null) {
                X2 = null;
            } else {
                X2 = pm.X2(rf6.a0(null, null, 2131747807, O0.title));
            }
            if (this.h == 0) {
                if (getParentLayout() != null && getParentLayout().getFragmentStack().size() > 1) {
                    eVar = (e) getParentLayout().getFragmentStack().get(getParentLayout().getFragmentStack().size() - 2);
                }
                pm.i3(new xc7(this, eVar, X2, (byte) 19), 300L);
            } else if (X2 != null) {
                j41.b0(this).Q(2131624127, 36, X2).j();
            }
        }
    }

    public final void q0() {
        int i;
        woa woaVar = this.I;
        if (woaVar != null && !this.J) {
            if (this.h >= 7) {
                i = 0;
            } else {
                i = 8;
            }
            woaVar.setVisibility(i);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
