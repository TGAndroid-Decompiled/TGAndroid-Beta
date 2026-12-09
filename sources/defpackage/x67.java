package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class x67 implements k67 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final n67 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public kbb n;
    public kbb o;
    public hf9 p;
    public bo4 q;
    public TLRPC.TL_chatInviteImporter r;
    public w67 s;
    public String t;
    public o67 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final q67 f = new q67(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final o67 C = new o67(this, (byte) 0);
    public final qq2 D = new qq2(this, (byte) 25);

    public x67(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = we2.U(currentAccount, j);
        this.l = z;
        this.i = n67.a(currentAccount);
    }

    public static void k(View view, boolean z, boolean z2) {
        boolean z3;
        float f;
        if (view != null) {
            int i = 0;
            if (view.getVisibility() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (z == z3 && f == view.getAlpha()) {
                return;
            }
            if (z2) {
                if (z) {
                    view.setAlpha(0.0f);
                }
                view.setVisibility(0);
                view.animate().alpha(f).setDuration(150L).start();
                return;
            }
            if (!z) {
                i = 4;
            }
            view.setVisibility(i);
        }
    }

    public final kbb a() {
        int i;
        int i2;
        if (this.n == null) {
            e eVar = this.g;
            kbb kbbVar = new kbb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = kbbVar;
            boolean z = this.a;
            if (z) {
                i = 2131747816;
            } else {
                i = 2131747865;
            }
            kbbVar.d.setText(kh6.M0(i, null));
            ic6 ic6Var = this.n.e;
            if (z) {
                i2 = 2131747815;
            } else {
                i2 = 2131747864;
            }
            ic6Var.setText(kh6.M0(i2, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final bo4 b() {
        if (this.q == null) {
            e eVar = this.g;
            bo4 bo4Var = new bo4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = bo4Var;
            bo4Var.setAlpha(0.0f);
            if (this.B) {
                lxb.h(nwb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(nwb.d6, nwb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final kbb c() {
        if (this.o == null) {
            e eVar = this.g;
            kbb kbbVar = new kbb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = kbbVar;
            if (this.B) {
                lxb.h(nwb.d6, eVar.getResourceProvider(), kbbVar);
            }
            this.o.d.setText(kh6.M0(2131747837, null));
            this.o.e.setText(kh6.M0(2131745471, null));
            this.o.setAnimateLayoutChange(true);
            this.o.setVisibility(8);
        }
        return this.o;
    }

    public final void d(TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z) {
        TLRPC.User user = (TLRPC.User) this.d.get(tL_chatInviteImporter.user_id);
        if (user == null) {
            return;
        }
        TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = new TLRPC.TL_messages_hideChatJoinRequest();
        tL_messages_hideChatJoinRequest.approved = z;
        int i = this.k;
        tL_messages_hideChatJoinRequest.peer = xi7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = xi7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new fi2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
    }

    public final void e() {
        boolean z = true;
        if (this.A) {
            TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) this.i.a.get(this.j);
            if (tL_messages_chatInviteImporters != null) {
                this.z = true;
                g(tL_messages_chatInviteImporters, null, true, true);
                z = false;
            }
        }
        bm.f3(new mjc((byte) 27, this, z));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        int i;
        int i2;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            if (arrayList.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            kbb kbbVar = this.n;
            if (kbbVar != null) {
                if (z3) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                kbbVar.setVisibility(i2);
            }
            kbb kbbVar2 = this.o;
            if (kbbVar2 != null) {
                kbbVar2.setVisibility(4);
            }
        } else {
            if (this.c.isEmpty() && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            kbb kbbVar3 = this.n;
            if (kbbVar3 != null) {
                kbbVar3.setVisibility(4);
            }
            kbb kbbVar4 = this.o;
            if (kbbVar4 != null) {
                if (z3) {
                    i = 4;
                } else {
                    i = 0;
                }
                kbbVar4.setVisibility(i);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            kbb kbbVar5 = this.n;
            if (kbbVar5 != null) {
                kbbVar5.setVisibility(0);
            }
            kbb kbbVar6 = this.o;
            if (kbbVar6 != null) {
                kbbVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().x().i(true);
            }
        }
    }

    public final void g(org.telegram.tgnet.TLRPC.TL_messages_chatInviteImporters r19, java.lang.String r20, boolean r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x67.g(org.telegram.tgnet.TLRPC$TL_messages_chatInviteImporters, java.lang.String, boolean, boolean):void");
    }

    public final void h(View view) {
        long j;
        if (view instanceof l67) {
            if (this.y) {
                bm.w1(this.g.getParentActivity().getCurrentFocus());
            }
            qn6 qn6Var = new qn6(this, (l67) view, (byte) 21);
            if (this.y) {
                j = 100;
            } else {
                j = 0;
            }
            bm.g3(qn6Var, j);
        }
    }

    public final void i(boolean z) {
        int i;
        hf9 hf9Var = this.p;
        if (hf9Var != null && (i = !this.f.c.B ? 1 : 0) >= 0 && i < hf9Var.getChildCount()) {
            this.p.getChildAt(i).setEnabled(z);
        }
    }

    public final void j(String str) {
        if (this.u != null) {
            Utilities.g.a(this.u);
            this.u = null;
        }
        int i = 0;
        if (this.v != 0) {
            ConnectionsManager.getInstance(this.k).cancelRequest(this.v, false);
            this.v = 0;
        }
        this.t = str;
        if (this.z && this.e.isEmpty()) {
            k(this.q, false, false);
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        q67 q67Var = this.f;
        if (isEmpty) {
            q67Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            kbb kbbVar = this.o;
            if (kbbVar != null) {
                kbbVar.setVisibility(4);
            }
            if (str == null && this.l) {
                t7 j = this.g.getActionBar().x().j(0);
                if (this.e.isEmpty()) {
                    i = 8;
                }
                j.setVisibility(i);
            }
        } else {
            q67Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            dr3 dr3Var = Utilities.g;
            o67 o67Var = new o67(this, (byte) 2);
            this.u = o67Var;
            dr3Var.c(o67Var, 300L);
        }
        if (str != null) {
            kbb kbbVar2 = this.n;
            if (kbbVar2 != null) {
                kbbVar2.setVisibility(4);
            }
            kbb kbbVar3 = this.o;
            if (kbbVar3 != null) {
                kbbVar3.setVisibility(4);
            }
        }
    }
}
