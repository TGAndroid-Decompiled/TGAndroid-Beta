package defpackage;

import android.graphics.Paint;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class zg4 extends e {
    public boolean H;
    public int I;
    public boolean J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public sp4 S;
    public og4 T;
    public final xx3 U;
    public pve a;
    public xc b;
    public final mf7 c;
    public final oxb d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public soa n;
    public int r;
    public long s;
    public long w;
    public yjf x;
    public yjf y;

    public zg4(mf7 mf7Var, oxb oxbVar) {
        super(null);
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.r = -5;
        this.H = false;
        this.K = 0;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.U = new xx3(this, (byte) 25);
        this.c = mf7Var;
        this.d = oxbVar;
    }

    @Override
    public final boolean canBeginSlide() {
        return e0(true);
    }

    @Override
    public final android.view.View createView(android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zg4.createView(android.content.Context):android.view.View");
    }

    public final boolean e0(boolean z) {
        if (this.e.isEmpty() || !this.J) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131743248, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131743247, null);
            alertDialog$Builder.j(rf6.M0(2131754169, null), new te(this) {
                public final zg4 b;

                {
                    this.b = this;
                }

                @Override
                public final void q(bf bfVar2, int i) {
                    byte b = r2;
                    zg4 zg4Var = this.b;
                    switch (b) {
                        case 0:
                            zg4Var.o0();
                            return;
                        default:
                            zg4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(rf6.M0(2131747112, null), new te(this) {
                public final zg4 b;

                {
                    this.b = this;
                }

                @Override
                public final void q(bf bfVar2, int i) {
                    byte b = r2;
                    zg4 zg4Var = this.b;
                    switch (b) {
                        case 0:
                            zg4Var.o0();
                            return;
                        default:
                            zg4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(bfVar);
        }
        return false;
    }

    public final void f0() {
        boolean z;
        soa soaVar = this.n;
        if (this.J && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        soaVar.a(z, true);
    }

    @Override
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0() {
        boolean z;
        oxb oxbVar = this.d;
        if (oxbVar != null && oxbVar.url != null && this.J) {
            ArrayList arrayList = this.e;
            boolean z2 = true;
            if (arrayList.size() != oxbVar.peers.size()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                for (int i = 0; i < oxbVar.peers.size(); i++) {
                    if (!arrayList.contains(Long.valueOf(nth.n(oxbVar.peers.get(i))))) {
                        break;
                    }
                }
            }
            z2 = z;
            if (!z2) {
                this.J = false;
                f0();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(sp4 sp4Var, boolean z) {
        int i;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(k0(), arrayList2.size())));
        }
        if (arrayList.size() >= Math.min(k0(), arrayList2.size())) {
            i = 2131751380;
        } else {
            i = 2131745193;
        }
        sp4Var.a(rf6.M0(i, null), new kd7(this, sp4Var, z, (byte) 20));
        this.J = true;
        i0();
        f0();
        r0(true);
        s0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof tg5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((tg5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int k0() {
        qs2 qs2Var;
        boolean p = getUserConfig().p();
        us usVar = getMessagesController().r4;
        if (p) {
            qs2Var = usVar.u1;
        } else {
            qs2Var = usVar.t1;
        }
        return qs2Var.f();
    }

    public final String l0() {
        String str;
        oxb oxbVar = this.d;
        if (oxbVar != null && (str = oxbVar.url) != null) {
            return str.substring(str.lastIndexOf(47) + 1);
        }
        return null;
    }

    public final void m0(int i, View view) {
        String M0;
        String str;
        zg4 zg4Var;
        if (getParentActivity() != null && (view instanceof tg5)) {
            Long l = (Long) this.h.get(i - this.P);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.J = true;
                f0();
                ((tg5) view).c(false, true);
                zg4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > k0()) {
                    showDialog(new z76(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                zg4Var = this;
                arrayList.add(l);
                zg4Var.J = true;
                zg4Var.f0();
                ((tg5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                pm.F3(i2, view, null);
                dy0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().b2(l));
                    s8d b2 = getMessagesController().b2(l);
                    if (b2 != null && b2.bot) {
                        str = rf6.M0(2131750693, null);
                    } else {
                        str = rf6.M0(2131750661, null);
                    }
                } else {
                    iqb O0 = getMessagesController().O0(Long.valueOf(-longValue));
                    if (gd2.V(O0)) {
                        if (gd2.t0(O0)) {
                            M0 = rf6.M0(2131750691, null);
                        } else {
                            M0 = rf6.M0(2131750664, null);
                        }
                    } else if (gd2.t0(O0)) {
                        M0 = rf6.M0(2131750680, null);
                    } else {
                        M0 = rf6.M0(2131750663, null);
                    }
                    arrayList2.add(O0);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    j41.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            zg4Var.i0();
            zg4Var.r0(true);
            zg4Var.s0();
        }
    }

    public final void n0(jxb jxbVar) {
        zg4 zg4Var;
        q0(false);
        this.H = false;
        if (jxbVar != null) {
            if ("INVITES_TOO_MUCH".equals(jxbVar.text)) {
                showDialog(new z76(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            zg4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(jxbVar.text)) {
                zg4Var.showDialog(new z76(4, zg4Var.currentAccount, null, zg4Var.getParentActivity(), zg4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(jxbVar.text)) {
                zg4Var.showDialog(new z76(13, zg4Var.currentAccount, null, zg4Var.getParentActivity(), zg4Var));
                return;
            }
        } else {
            zg4Var = this;
        }
        zg4Var.finishFragment();
    }

    public final void o0() {
        ArrayList arrayList;
        oxb oxbVar = this.d;
        if (oxbVar != null && !this.H && this.J) {
            q0(true);
            this.H = true;
            oxbVar.peers.clear();
            int i = 0;
            while (true) {
                arrayList = this.e;
                if (i >= arrayList.size()) {
                    break;
                }
                oxbVar.peers.add(getMessagesController().C1(((Long) arrayList.get(i)).longValue()));
                i++;
            }
            e4e e4eVar = new e4e();
            ?? tLObject = new TLObject();
            e4eVar.chatlist = tLObject;
            tLObject.filter_id = this.c.a;
            e4eVar.slug = l0();
            e4eVar.revoked = oxbVar.revoked;
            e4eVar.flags |= 4;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                e4eVar.peers.add(getMessagesController().n1(((Long) arrayList.get(i2)).longValue()));
            }
            getConnectionsManager().sendRequest(e4eVar, new lg4(this, (byte) 1));
            yjf yjfVar = this.y;
            if (yjfVar != null) {
                yjfVar.a(oxbVar);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return e0(z);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.I != 0) {
            getConnectionsManager().cancelRequest(this.I, true);
            this.I = 0;
        }
    }

    public final void p0(boolean z) {
        String str;
        String str2;
        oxb oxbVar = this.d;
        if (oxbVar == null) {
            str = null;
        } else {
            str = oxbVar.title;
        }
        if (TextUtils.isEmpty(str)) {
            str2 = rf6.M0(2131750627, null);
        } else {
            str2 = oxbVar.title;
        }
        String str3 = str2;
        poa poaVar = this.simpleActionBar;
        if (z) {
            poaVar.getClass();
            t43 t43Var = t43.h;
            if (!poaVar.N()) {
                poaVar.setTitle(str3);
                return;
            } else {
                poaVar.c.f(str3, false, 220L, t43Var);
                return;
            }
        }
        poaVar.setTitle(str3);
    }

    public final void q0(boolean z) {
        if (!z) {
            pm.r(this.U);
        }
        soa soaVar = this.n;
        if (soaVar != null) {
            soaVar.b(z);
        }
    }

    public final void r0(boolean z) {
        String G;
        int i;
        sp4 sp4Var = this.S;
        if (sp4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = rf6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = rf6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            sp4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(k0(), arrayList2.size())) {
                    z2 = true;
                }
                sp4 sp4Var2 = this.S;
                if (!z2) {
                    i = 2131745193;
                } else {
                    i = 2131751380;
                }
                sp4Var2.a(rf6.M0(i, null), new yhf(this, z2, (byte) 19));
            } else {
                this.S.a("", null);
            }
            if (z) {
                pm.k2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void s0() {
        og4 og4Var = this.T;
        if (og4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = rf6.M0(2131750673, null);
            ysa ysaVar = og4Var.a;
            ysaVar.setText(M0);
            ysaVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = og4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        mf7 mf7Var = this.c;
        Spannable Q5 = z77.Q5(wx3.m(mf7Var.b, fontMetricsInt, false, null, 0), mf7Var.c, fontMetricsInt, false);
        og4 og4Var2 = this.T;
        SpannableStringBuilder W2 = pm.W2(rf6.F("FilterInviteHeader", this.e.size(), Q5));
        boolean z = mf7Var.n;
        ysa ysaVar2 = og4Var2.a;
        ysaVar2.setText(W2);
        if (z) {
            b = 26;
        }
        ysaVar2.s = b;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
