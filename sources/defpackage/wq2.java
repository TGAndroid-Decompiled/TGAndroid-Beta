package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class wq2 extends vy0 implements nu7, za4, th3 {
    public static final int L1 = 0;
    public final q65 A1;
    public final View B1;
    public final er2 C1;
    public final boolean D1;
    public final r71 E1;
    public final Paint F1;
    public ArrayList G1;
    public String H1;
    public String I1;
    public xv5 J1;
    public xv5 K1;
    public final on0 h1;
    public final on0 i1;
    public final rs1 j1;
    public final long k1;
    public TLRPC.Chat l1;
    public boolean m1;
    public l61 n1;
    public l61 o1;
    public final e p1;
    public final rq2 q1;
    public final qq2 r1;
    public final qq2 s1;
    public final zt4 t1;
    public final zt4 u1;
    public final kk4 v1;
    public final whc w1;
    public final vb x1;
    public final vb y1;
    public final q65 z1;

    public wq2(e eVar, long j, ArrayList arrayList, r71 r71Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        r63 r63Var = r63.h;
        this.h1 = new on0(1, this, r63Var, 350L, false);
        this.i1 = new on0(2, this, r63Var, 350L, false);
        this.z1 = new q65(2);
        this.A1 = new q65(8);
        Paint paint = new Paint(1);
        this.F1 = paint;
        xv5 xv5Var = xv5.e;
        this.J1 = xv5Var;
        this.K1 = xv5Var;
        am.T(getWindow());
        this.p1 = eVar;
        if (arrayList != null) {
            z = true;
        } else {
            z = false;
        }
        this.D1 = z;
        this.G1 = arrayList;
        this.E1 = r71Var;
        Context context = eVar.getContext();
        ru7.f(this.a).b(this, ru7.V);
        ru7.f(this.a).b(this, 2);
        int i = jwb.a7;
        paint.setColor(jwb.w0(i, this.H0));
        H(i);
        this.b = new sq2(this, context);
        rs1 rs1Var = new rs1((byte) 1, context, this);
        this.j1 = rs1Var;
        int i2 = this.s0;
        rs1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.j1, b1f.e(-1, -1, 119));
        this.x1 = new vb((byte) 9, context, this);
        this.y1 = new vb((byte) 9, context, this);
        zt4 zt4Var = new zt4(context, this.H0);
        this.t1 = zt4Var;
        zt4Var.setCloseButtonVisible(true);
        zt4Var.y = true;
        zt4Var.updateColors();
        String M0 = jh6.M0(2131745492, null);
        n7 n7Var = zt4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new oq2(this, (byte) 0));
        zt4Var.setVisibility(8);
        zt4 zt4Var2 = new zt4(context, this.H0);
        this.u1 = zt4Var2;
        zt4Var2.setCloseButtonVisible(true);
        zt4Var2.y = true;
        zt4Var2.updateColors();
        String M02 = jh6.M0(2131745492, null);
        n7 n7Var2 = zt4Var2.r;
        n7Var2.setHint(M02);
        n7Var2.addTextChangedListener(new oq2(this, (byte) 1));
        zt4Var2.setVisibility(8);
        whc whcVar = new whc(context, this.a, 0, false, new kq2(this, (byte) 0), new lq2(this, (byte) 0), null, this.H0);
        this.w1 = whcVar;
        whcVar.j(new pq2(this, (byte) 0));
        whcVar.setClipToPadding(false);
        whcVar.setVisibility(8);
        whcVar.y1();
        whcVar.h3.r = false;
        whcVar.setPadding(0, am.M(52.0f) + am.m, 0, am.n);
        kk4 kk4Var = new kk4(eVar);
        this.v1 = kk4Var;
        kk4Var.setVisibility(8);
        kk4Var.setBackground(null);
        kk4Var.setChatPreviewDelegate(new wff((byte) 15));
        kk4Var.setUiCallback(new xhd(this));
        kk4Var.b.setClipToPadding(false);
        this.B1 = new View(getContext());
        Context context2 = getContext();
        ewb ewbVar = this.H0;
        er2 er2Var = new er2(context2, ewbVar, new m41((FrameLayout) this.b, ewbVar), this.a, j);
        this.C1 = er2Var;
        er2Var.h = new jj2(this, eVar, false, (byte) 16);
        this.k1 = j;
        this.l1 = li7.s1(this.a).M0(Long.valueOf(j));
        li7.s1(this.a).N0(j);
        TLRPC.Chat chat = this.l1;
        if (chat != null && chat.collapsed_in_dialogs) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.m1 = z2;
        bl4 bl4Var = new bl4(2131232716, 4, fi3.t(chat));
        bl4Var.f = this.l1;
        bl4Var.h = false;
        ArrayList arrayList2 = zt4Var.H;
        arrayList2.add(bl4Var);
        zt4Var.K = arrayList2.size() - 1;
        zt4Var.f();
        o0(jwb.w0(i, this.H0));
        this.r1 = new qq2(this, context, (byte) 1);
        this.q1 = new rq2(this, context);
        this.s1 = new qq2(this, context, (byte) 0);
        this.j1.setAdapter(new mo2(this, (byte) 1));
        zt4Var.setCloseButtonOnClickListener(new mq2(this, (byte) 0));
        zt4Var2.setCloseButtonOnClickListener(new mq2(this, (byte) 1));
        er2Var.d();
        li7.s1(this.a).e3(0, j, true);
        e41.a((FrameLayout) this.b, new yz((byte) 7));
        ViewGroup viewGroup = this.b;
        lq2 lq2Var = new lq2(this, (byte) 1);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(viewGroup, lq2Var);
    }

    @Override
    public final boolean A() {
        if (!this.h1.f && !this.i1.f) {
            View currentView = this.j1.getCurrentView();
            if (currentView instanceof uq2) {
                return ((uq2) currentView).e;
            }
            return true;
        }
        return false;
    }

    public final void A0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = ve2.V(chat);
        if (!ve2.T(chat)) {
            ce ceVar = new ce(3, null, getContext());
            ceVar.r(250L);
            li7.s1(this.a).R(getContext(), -j2, null, new np2(this, ceVar, j, z, (byte) 1), null);
            return;
        }
        li7.s1(this.a).Z2(j2, j, false, z, new nq2(this, V, (byte) 0));
    }

    public final void B0(ggc ggcVar) {
        Object obj = ggcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (this.D1) {
                this.E1.a(chat);
                dismiss();
                return;
            }
            new jp2(getContext(), this.l1, -chat.id, new tx1(this, chat, (byte) 11)).show();
        }
    }

    @Override
    public final void E() {
        ru7.f(this.a).n(this, ru7.V);
        ru7.f(this.a).n(this, 2);
        super.E();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.V;
        long j = this.k1;
        rq2 rq2Var = this.q1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                rq2Var.d.h3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = li7.w5;
            if ((intValue & 8192) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                TLRPC.Chat M0 = li7.s1(this.a).M0(Long.valueOf(j));
                this.l1 = M0;
                rq2Var.a.setTitle(fi3.l(M0));
                rq2Var.h.g(this.l1, rq2Var.n);
            }
        }
    }

    @Override
    public final void k(xh3 xh3Var) {
        if (li7.s1(this.a).O1().J(xh3Var.getDialogId())) {
            e eVar = this.p1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), xh3Var.getDialogId(), ueb.a((ye9) xh3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final void l0() {
        Paint paint = this.F1;
        try {
            super.l0();
            int w0 = jwb.w0(jwb.a7, this.H0);
            if (paint.getColor() != w0) {
                o0(w0);
                paint.setColor(w0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void o(xh3 xh3Var) {
        TLRPC.TL_forumTopic f;
        if (xh3Var.getMessage() != null && (f = li7.s1(this.a).j4.f(-xh3Var.getDialogId(), ca7.c2(this.a, xh3Var.getMessage().k, true, false))) != null) {
            zr4.n(this.p1, -xh3Var.getDialogId(), f, 0);
        }
    }

    @Override
    public final void onBackPressed() {
        rs1 rs1Var = this.j1;
        if (rs1Var.getCurrentPosition() > 0) {
            if (rs1Var.getCurrentPosition() == 2) {
                on0 on0Var = this.i1;
                if (on0Var.f) {
                    this.s1.d.g3.g1(1, this.K1.b);
                    on0Var.a(false, true);
                    this.p0 = true;
                    zt4 zt4Var = this.u1;
                    am.w1(zt4Var.r);
                    zt4Var.r.clearFocus();
                    return;
                }
            }
            rs1Var.C(0);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = 8;
        if (i == 1) {
            float a = aue.a(f);
            float U1 = am.U1(0.9f, 1.0f, a);
            rq2 rq2Var = this.q1;
            rq2Var.a.setAlpha(a);
            rq2Var.a.setScaleX(U1);
            rq2Var.a.setScaleY(U1);
            a aVar = rq2Var.a;
            int i12 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
            if (i12 > 0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            aVar.setVisibility(i6);
            float U12 = am.U1(0.9f, 1.0f, f);
            zt4 zt4Var = this.t1;
            zt4Var.setAlpha(f);
            zt4Var.setScaleX(U12);
            zt4Var.setScaleY(U12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            zt4Var.setVisibility(i7);
            rq2Var.d.setAlpha(a);
            whc whcVar = rq2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            whcVar.setVisibility(i8);
            this.n1.setAlpha(a);
            this.n1.setScaleX(am.U1(0.95f, 1.0f, a));
            this.n1.setScaleY(am.U1(0.95f, 1.0f, a));
            l61 l61Var = this.n1;
            if (i12 > 0) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            l61Var.setVisibility(i9);
            kk4 kk4Var = this.v1;
            kk4Var.setAlpha(f);
            if (i13 > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            kk4Var.setVisibility(i10);
            this.b.invalidate();
            this.x1.invalidate();
        }
        if (i == 2) {
            float a2 = aue.a(f);
            float U13 = am.U1(0.9f, 1.0f, a2);
            qq2 qq2Var = this.s1;
            qq2Var.a.setAlpha(a2);
            qq2Var.a.setScaleX(U13);
            qq2Var.a.setScaleY(U13);
            a aVar2 = qq2Var.a;
            int i14 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
            if (i14 > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            aVar2.setVisibility(i2);
            float U14 = am.U1(0.9f, 1.0f, f);
            zt4 zt4Var2 = this.u1;
            zt4Var2.setAlpha(f);
            zt4Var2.setScaleX(U14);
            zt4Var2.setScaleY(U14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            zt4Var2.setVisibility(i3);
            qq2Var.d.setAlpha(a2);
            whc whcVar2 = qq2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            whcVar2.setVisibility(i4);
            if (!this.D1) {
                this.o1.setAlpha(a2);
                this.o1.setScaleX(am.U1(0.95f, 1.0f, a2));
                this.o1.setScaleY(am.U1(0.95f, 1.0f, a2));
                l61 l61Var2 = this.o1;
                if (i14 > 0) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                l61Var2.setVisibility(i5);
            }
            whc whcVar3 = this.w1;
            whcVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            whcVar3.setVisibility(i11);
            this.b.invalidate();
            this.y1.invalidate();
        }
    }

    public final boolean y0(ggc ggcVar) {
        Object obj = ggcVar.H;
        if (obj instanceof cq2) {
            cq2 cq2Var = (cq2) obj;
            long j = cq2Var.a;
            TLRPC.Chat M0 = li7.s1(this.a).M0(Long.valueOf(-j));
            TLRPC.User X1 = li7.s1(this.a).X1(Long.valueOf(j));
            e eVar = this.p1;
            if (X1 != null) {
                eVar.presentFragment(hw1.ha(X1.id));
                return true;
            } else if (!ve2.t0(M0) && !ve2.j0(M0)) {
                new xp2(getContext(), M0, new bc2(this, cq2Var, (byte) 22)).show();
                return true;
            } else {
                eVar.presentFragment(hw1.ha(-M0.id));
                return true;
            }
        }
        return false;
    }

    public final void z0(ArrayList arrayList, boolean z) {
        String str;
        String str2;
        int i = 0;
        if (!z) {
            arrayList.add(ggc.F(99, (int) (am.q.y * 0.35f)));
            arrayList.add(ggc.F(0, am.M(56.0f)));
        }
        if (this.G1 != null) {
            if (z && (str2 = this.I1) != null) {
                str = str2.toLowerCase();
            } else {
                str = null;
            }
            ArrayList arrayList2 = this.G1;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (z && !TextUtils.isEmpty(str)) {
                    String str3 = chat.title;
                    if (str3 != null && str3.toLowerCase().contains(str)) {
                        arrayList.add(ggc.x(chat));
                    }
                } else {
                    arrayList.add(ggc.x(chat));
                }
            }
        }
    }

    @Override
    public final void s() {
    }

    @Override
    public final void v(xh3 xh3Var) {
    }

    @Override
    public final void w(xh3 xh3Var) {
    }

    @Override
    public final void I(float f, int i) {
    }

    public wq2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
