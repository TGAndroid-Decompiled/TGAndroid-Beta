package defpackage;

import android.graphics.Paint;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class wm4 extends e {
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
    public ew4 S;
    public km4 T;
    public final g24 U;
    public esd a;
    public vm4 b;
    public final qp7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public q4b n;
    public int r;
    public long s;
    public long w;
    public qhe x;
    public qhe y;

    public wm4(qp7 qp7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.U = new g24(this, (byte) 26);
        this.c = qp7Var;
        this.d = tL_exportedChatlistInvite;
    }

    @Override
    public final boolean canBeginSlide() {
        return h0(true);
    }

    @Override
    public final android.view.View createView(android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm4.createView(android.content.Context):android.view.View");
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final boolean h0(boolean z) {
        if (this.e.isEmpty() || !this.J) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qo6.M0(2131743284, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131743283, null);
            alertDialog$Builder.j(qo6.M0(2131754169, null), new ve(this) {
                public final wm4 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(df dfVar2, int i) {
                    byte b = r2;
                    wm4 wm4Var = this.b;
                    switch (b) {
                        case 0:
                            wm4Var.p0();
                            return;
                        default:
                            wm4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(qo6.M0(2131747145, null), new ve(this) {
                public final wm4 b;

                {
                    this.b = this;
                }

                @Override
                public final void o(df dfVar2, int i) {
                    byte b = r2;
                    wm4 wm4Var = this.b;
                    switch (b) {
                        case 0:
                            wm4Var.p0();
                            return;
                        default:
                            wm4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(dfVar);
        }
        return false;
    }

    public final void i0() {
        boolean z;
        q4b q4bVar = this.n;
        if (this.J && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        q4bVar.a(z, true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        boolean z;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null && this.J) {
            ArrayList arrayList = this.e;
            boolean z2 = true;
            if (arrayList.size() != tL_exportedChatlistInvite.peers.size()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                for (int i = 0; i < tL_exportedChatlistInvite.peers.size(); i++) {
                    if (!arrayList.contains(Long.valueOf(dm3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                        break;
                    }
                }
            }
            z2 = z;
            if (!z2) {
                this.J = false;
                i0();
            }
        }
    }

    public final void k0(ew4 ew4Var, boolean z) {
        int i;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(l0(), arrayList2.size())));
        }
        if (arrayList.size() >= Math.min(l0(), arrayList2.size())) {
            i = 2131751380;
        } else {
            i = 2131745226;
        }
        ew4Var.a(qo6.M0(i, null), new pn7(this, ew4Var, z, (byte) 20));
        this.J = true;
        j0();
        i0();
        s0(true);
        t0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof dp5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((dp5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int l0() {
        uw2 uw2Var;
        boolean p = getUserConfig().p();
        ft ftVar = getMessagesController().r4;
        if (p) {
            uw2Var = ftVar.t1;
        } else {
            uw2Var = ftVar.s1;
        }
        return uw2Var.f();
    }

    public final String m0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && (str = tL_exportedChatlistInvite.url) != null) {
            return str.substring(str.lastIndexOf(47) + 1);
        }
        return null;
    }

    public final void n0(int i, View view) {
        String M0;
        String str;
        wm4 wm4Var;
        if (getParentActivity() != null && (view instanceof dp5)) {
            Long l = (Long) this.h.get(i - this.P);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.J = true;
                i0();
                ((dp5) view).c(false, true);
                wm4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > l0()) {
                    showDialog(new kh6(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                wm4Var = this;
                arrayList.add(l);
                wm4Var.J = true;
                wm4Var.i0();
                ((dp5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                an.F3(i2, view, null);
                oz0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().b2(l));
                    TLRPC.User b2 = getMessagesController().b2(l);
                    if (b2 != null && b2.bot) {
                        str = qo6.M0(2131750693, null);
                    } else {
                        str = qo6.M0(2131750661, null);
                    }
                } else {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-longValue));
                    if (yg2.V(O0)) {
                        if (yg2.t0(O0)) {
                            M0 = qo6.M0(2131750691, null);
                        } else {
                            M0 = qo6.M0(2131750664, null);
                        }
                    } else if (yg2.t0(O0)) {
                        M0 = qo6.M0(2131750680, null);
                    } else {
                        M0 = qo6.M0(2131750663, null);
                    }
                    arrayList2.add(O0);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    x51.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            wm4Var.j0();
            wm4Var.s0(true);
            wm4Var.t0();
        }
    }

    public final void o0(TLRPC.TL_error tL_error) {
        wm4 wm4Var;
        r0(false);
        this.H = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new kh6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            wm4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                wm4Var.showDialog(new kh6(4, wm4Var.currentAccount, null, wm4Var.getParentActivity(), wm4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                wm4Var.showDialog(new kh6(13, wm4Var.currentAccount, null, wm4Var.getParentActivity(), wm4Var));
                return;
            }
        } else {
            wm4Var = this;
        }
        wm4Var.finishFragment();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return h0(z);
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.I != 0) {
            getConnectionsManager().cancelRequest(this.I, true);
            this.I = 0;
        }
    }

    public final void p0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && !this.H && this.J) {
            r0(true);
            this.H = true;
            tL_exportedChatlistInvite.peers.clear();
            int i = 0;
            while (true) {
                arrayList = this.e;
                if (i >= arrayList.size()) {
                    break;
                }
                tL_exportedChatlistInvite.peers.add(getMessagesController().C1(((Long) arrayList.get(i)).longValue()));
                i++;
            }
            e0d e0dVar = new e0d();
            ?? tLObject = new TLObject();
            e0dVar.chatlist = tLObject;
            tLObject.filter_id = this.c.a;
            e0dVar.slug = m0();
            e0dVar.revoked = tL_exportedChatlistInvite.revoked;
            e0dVar.flags |= 4;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                e0dVar.peers.add(getMessagesController().n1(((Long) arrayList.get(i2)).longValue()));
            }
            getConnectionsManager().sendRequest(e0dVar, new hm4(this, (byte) 1));
            qhe qheVar = this.y;
            if (qheVar != null) {
                qheVar.a(tL_exportedChatlistInvite);
            }
        }
    }

    public final void q0(boolean z) {
        String str;
        String str2;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null) {
            str = null;
        } else {
            str = tL_exportedChatlistInvite.title;
        }
        if (TextUtils.isEmpty(str)) {
            str2 = qo6.M0(2131750627, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        n4b n4bVar = this.simpleActionBar;
        if (z) {
            n4bVar.getClass();
            d93 d93Var = d93.h;
            if (!n4bVar.N()) {
                n4bVar.setTitle(str3);
                return;
            } else {
                n4bVar.c.f(str3, false, 220L, d93Var);
                return;
            }
        }
        n4bVar.setTitle(str3);
    }

    public final void r0(boolean z) {
        if (!z) {
            an.r(this.U);
        }
        q4b q4bVar = this.n;
        if (q4bVar != null) {
            q4bVar.b(z);
        }
    }

    public final void s0(boolean z) {
        String G;
        int i;
        ew4 ew4Var = this.S;
        if (ew4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = qo6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = qo6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            ew4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(l0(), arrayList2.size())) {
                    z2 = true;
                }
                ew4 ew4Var2 = this.S;
                if (!z2) {
                    i = 2131745226;
                } else {
                    i = 2131751380;
                }
                ew4Var2.a(qo6.M0(i, null), new lfe((byte) 19, this, z2));
            } else {
                this.S.a("", null);
            }
            if (z) {
                an.k2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void t0() {
        km4 km4Var = this.T;
        if (km4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = qo6.M0(2131750673, null);
            x8b x8bVar = km4Var.a;
            x8bVar.setText(M0);
            x8bVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = km4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        qp7 qp7Var = this.c;
        Spannable O5 = vh7.O5(p24.m(qp7Var.b, fontMetricsInt, false, null, 0), qp7Var.c, fontMetricsInt, false);
        km4 km4Var2 = this.T;
        SpannableStringBuilder W2 = an.W2(qo6.F("FilterInviteHeader", this.e.size(), O5));
        boolean z = qp7Var.n;
        x8b x8bVar2 = km4Var2.a;
        x8bVar2.setText(W2);
        if (z) {
            b = 26;
        }
        x8bVar2.s = b;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
