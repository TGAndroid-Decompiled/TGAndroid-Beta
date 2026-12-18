package defpackage;

import android.graphics.Paint;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class zl4 extends e {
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
    public gv4 S;
    public nl4 T;
    public final b24 U;
    public a7c a;
    public yl4 b;
    public final ko7 c;
    public final TL_chatlists.TL_exportedChatlistInvite d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public c3b n;
    public int r;
    public long s;
    public long w;
    public yvc x;
    public yvc y;

    public zl4(ko7 ko7Var, TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite) {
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
        this.U = new b24(this, (byte) 23);
        this.c = ko7Var;
        this.d = tL_exportedChatlistInvite;
    }

    @Override
    public final boolean canBeginSlide() {
        return g0(true);
    }

    @Override
    public final android.view.View createView(android.content.Context r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zl4.createView(android.content.Context):android.view.View");
    }

    public final boolean g0(boolean z) {
        if (this.e.isEmpty() || !this.J) {
            return true;
        }
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = on6.M0(2131743357, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131743356, null);
            alertDialog$Builder.j(on6.M0(2131754201, null), new wd(this) {
                public final zl4 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ee eeVar2, int i) {
                    byte b = r2;
                    zl4 zl4Var = this.b;
                    switch (b) {
                        case 0:
                            zl4Var.o0();
                            return;
                        default:
                            zl4Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(on6.M0(2131747186, null), new wd(this) {
                public final zl4 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ee eeVar2, int i) {
                    byte b = r2;
                    zl4 zl4Var = this.b;
                    switch (b) {
                        case 0:
                            zl4Var.o0();
                            return;
                        default:
                            zl4Var.finishFragment();
                            return;
                    }
                }
            });
            showDialog(eeVar);
        }
        return false;
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0() {
        boolean z;
        c3b c3bVar = this.n;
        if (this.J && !this.e.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        c3bVar.a(z, true);
    }

    public final void i0() {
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
                    if (!arrayList.contains(Long.valueOf(gl3.n(tL_exportedChatlistInvite.peers.get(i))))) {
                        break;
                    }
                }
            }
            z2 = z;
            if (!z2) {
                this.J = false;
                h0();
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(gv4 gv4Var, boolean z) {
        int i;
        ArrayList arrayList = this.e;
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        if (!z) {
            arrayList.addAll(arrayList2.subList(0, Math.min(k0(), arrayList2.size())));
        }
        if (arrayList.size() >= Math.min(k0(), arrayList2.size())) {
            i = 2131751416;
        } else {
            i = 2131745268;
        }
        gv4Var.a(on6.M0(i, null), new hm7(this, gv4Var, z, (byte) 20));
        this.J = true;
        i0();
        h0();
        r0(true);
        s0();
        for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
            View childAt = this.a.getChildAt(i2);
            if (childAt instanceof fo5) {
                Object tag = childAt.getTag();
                if (tag instanceof Long) {
                    ((fo5) childAt).c(arrayList.contains((Long) tag), true);
                }
            }
        }
    }

    public final int k0() {
        zv2 zv2Var;
        boolean p = getUserConfig().p();
        hs hsVar = getMessagesController().q4;
        if (p) {
            zv2Var = hsVar.m1;
        } else {
            zv2Var = hsVar.l1;
        }
        return zv2Var.f();
    }

    public final String l0() {
        String str;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && (str = tL_exportedChatlistInvite.url) != null) {
            return str.substring(str.lastIndexOf(47) + 1);
        }
        return null;
    }

    public final void m0(int i, View view) {
        String M0;
        String str;
        zl4 zl4Var;
        if (getParentActivity() != null && (view instanceof fo5)) {
            Long l = (Long) this.h.get(i - this.P);
            long longValue = l.longValue();
            ArrayList arrayList = this.e;
            if (arrayList.contains(l)) {
                arrayList.remove(l);
                this.J = true;
                h0();
                ((fo5) view).c(false, true);
                zl4Var = this;
            } else if (this.f.contains(l)) {
                if (arrayList.size() + 1 > k0()) {
                    showDialog(new ig6(4, this.currentAccount, null, getParentActivity(), this));
                    return;
                }
                zl4Var = this;
                arrayList.add(l);
                zl4Var.J = true;
                zl4Var.h0();
                ((fo5) view).c(true, true);
            } else {
                int i2 = -this.r;
                this.r = i2;
                cm.D3(i2, view, null);
                uy0.APP_ERROR.a();
                ArrayList arrayList2 = new ArrayList();
                if (longValue >= 0) {
                    arrayList2.add(getMessagesController().X1(l));
                    TLRPC.User X1 = getMessagesController().X1(l);
                    if (X1 != null && X1.bot) {
                        str = on6.M0(2131750729, null);
                    } else {
                        str = on6.M0(2131750697, null);
                    }
                } else {
                    TLRPC.Chat M02 = getMessagesController().M0(Long.valueOf(-longValue));
                    if (dg2.V(M02)) {
                        if (dg2.t0(M02)) {
                            M0 = on6.M0(2131750727, null);
                        } else {
                            M0 = on6.M0(2131750700, null);
                        }
                    } else if (dg2.t0(M02)) {
                        M0 = on6.M0(2131750716, null);
                    } else {
                        M0 = on6.M0(2131750699, null);
                    }
                    arrayList2.add(M02);
                    str = M0;
                }
                if (this.s != longValue || System.currentTimeMillis() - this.w > 1500) {
                    this.s = longValue;
                    this.w = System.currentTimeMillis();
                    d51.b0(this).g(str, arrayList2).j();
                    return;
                }
                return;
            }
            zl4Var.i0();
            zl4Var.r0(true);
            zl4Var.s0();
        }
    }

    public final void n0(TLRPC.TL_error tL_error) {
        zl4 zl4Var;
        q0(false);
        this.H = false;
        if (tL_error != null) {
            if ("INVITES_TOO_MUCH".equals(tL_error.text)) {
                showDialog(new ig6(12, this.currentAccount, null, getParentActivity(), this));
                return;
            }
            zl4Var = this;
            if ("INVITE_PEERS_TOO_MUCH".equals(tL_error.text)) {
                zl4Var.showDialog(new ig6(4, zl4Var.currentAccount, null, zl4Var.getParentActivity(), zl4Var));
                return;
            } else if ("CHATLISTS_TOO_MUCH".equals(tL_error.text)) {
                zl4Var.showDialog(new ig6(13, zl4Var.currentAccount, null, zl4Var.getParentActivity(), zl4Var));
                return;
            }
        } else {
            zl4Var = this;
        }
        zl4Var.finishFragment();
    }

    public final void o0() {
        ArrayList arrayList;
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite != null && !this.H && this.J) {
            q0(true);
            this.H = true;
            tL_exportedChatlistInvite.peers.clear();
            int i = 0;
            while (true) {
                arrayList = this.e;
                if (i >= arrayList.size()) {
                    break;
                }
                tL_exportedChatlistInvite.peers.add(getMessagesController().y1(((Long) arrayList.get(i)).longValue()));
                i++;
            }
            TL_chatlists.TL_chatlists_editExportedInvite tL_chatlists_editExportedInvite = new TL_chatlists.TL_chatlists_editExportedInvite();
            TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
            tL_chatlists_editExportedInvite.chatlist = tL_inputChatlistDialogFilter;
            tL_inputChatlistDialogFilter.filter_id = this.c.a;
            tL_chatlists_editExportedInvite.slug = l0();
            tL_chatlists_editExportedInvite.revoked = tL_exportedChatlistInvite.revoked;
            tL_chatlists_editExportedInvite.flags |= 4;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                tL_chatlists_editExportedInvite.peers.add(getMessagesController().j1(((Long) arrayList.get(i2)).longValue()));
            }
            getConnectionsManager().sendRequest(tL_chatlists_editExportedInvite, new kl4(this, (byte) 1));
            yvc yvcVar = this.y;
            if (yvcVar != null) {
                yvcVar.a(tL_exportedChatlistInvite);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return g0(z);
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
        TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = this.d;
        if (tL_exportedChatlistInvite == null) {
            str = null;
        } else {
            str = tL_exportedChatlistInvite.title;
        }
        if (TextUtils.isEmpty(str)) {
            str2 = on6.M0(2131750663, null);
        } else {
            str2 = tL_exportedChatlistInvite.title;
        }
        String str3 = str2;
        z2b z2bVar = this.simpleActionBar;
        if (z) {
            z2bVar.getClass();
            i83 i83Var = i83.h;
            if (!z2bVar.M()) {
                z2bVar.setTitle(str3);
                return;
            } else {
                z2bVar.c.f(str3, false, 220L, i83Var);
                return;
            }
        }
        z2bVar.setTitle(str3);
    }

    public final void q0(boolean z) {
        if (!z) {
            cm.r(this.U);
        }
        c3b c3bVar = this.n;
        if (c3bVar != null) {
            c3bVar.b(z);
        }
    }

    public final void r0(boolean z) {
        String G;
        int i;
        gv4 gv4Var = this.S;
        if (gv4Var != null) {
            ArrayList arrayList = this.e;
            boolean z2 = false;
            if (arrayList.size() <= 0) {
                G = on6.N0("FilterInviteHeaderChatsEmpty");
            } else {
                G = on6.G(arrayList.size(), "FilterInviteHeaderChats", new Object[0]);
            }
            gv4Var.b(G, z);
            ArrayList arrayList2 = this.f;
            if (arrayList2.size() > 1) {
                if (arrayList.size() >= Math.min(k0(), arrayList2.size())) {
                    z2 = true;
                }
                gv4 gv4Var2 = this.S;
                if (!z2) {
                    i = 2131745268;
                } else {
                    i = 2131751416;
                }
                gv4Var2.a(on6.M0(i, null), new ytc((byte) 19, this, z2));
            } else {
                this.S.a("", null);
            }
            if (z) {
                cm.j2(((Object) this.S.a.getText()) + ", " + ((Object) this.S.b.getText()));
            }
        }
    }

    public final void s0() {
        nl4 nl4Var = this.T;
        if (nl4Var == null) {
            return;
        }
        byte b = 0;
        if (this.d == null) {
            String M0 = on6.M0(2131750709, null);
            h7b h7bVar = nl4Var.a;
            h7bVar.setText(M0);
            h7bVar.s = (byte) 0;
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = nl4Var.getSubtitleTextView().getPaint().getFontMetricsInt();
        ko7 ko7Var = this.c;
        Spannable H5 = ug7.H5(m14.m(ko7Var.b, fontMetricsInt, false, null, 0), ko7Var.c, fontMetricsInt, false);
        nl4 nl4Var2 = this.T;
        SpannableStringBuilder U2 = cm.U2(on6.F("FilterInviteHeader", this.e.size(), H5));
        boolean z = ko7Var.n;
        h7b h7bVar2 = nl4Var2.a;
        h7bVar2.setText(U2);
        if (z) {
            b = 26;
        }
        h7bVar2.s = b;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
