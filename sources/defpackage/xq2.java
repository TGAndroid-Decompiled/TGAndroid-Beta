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
public final class xq2 extends vy0 implements zu7, ab4, uh3 {
    public static final int L1 = 0;
    public final q65 A1;
    public final View B1;
    public final fr2 C1;
    public final boolean D1;
    public final r71 E1;
    public final Paint F1;
    public ArrayList G1;
    public String H1;
    public String I1;
    public yv5 J1;
    public yv5 K1;
    public final nn0 h1;
    public final nn0 i1;
    public final ts1 j1;
    public final long k1;
    public TLRPC.Chat l1;
    public boolean m1;
    public l61 n1;
    public l61 o1;
    public final e p1;
    public final sq2 q1;
    public final rq2 r1;
    public final rq2 s1;
    public final bu4 t1;
    public final bu4 u1;
    public final kk4 v1;
    public final gic w1;
    public final wb x1;
    public final wb y1;
    public final q65 z1;

    public xq2(e eVar, long j, ArrayList arrayList, r71 r71Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        t63 t63Var = t63.h;
        this.h1 = new nn0(1, this, t63Var, 350L, false);
        this.i1 = new nn0(2, this, t63Var, 350L, false);
        this.z1 = new q65(2);
        this.A1 = new q65(8);
        Paint paint = new Paint(1);
        this.F1 = paint;
        yv5 yv5Var = yv5.e;
        this.J1 = yv5Var;
        this.K1 = yv5Var;
        bm.T(getWindow());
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
        dv7.f(this.a).b(this, dv7.V);
        dv7.f(this.a).b(this, 2);
        int i = nwb.a7;
        paint.setColor(nwb.w0(i, this.H0));
        I(i);
        this.b = new tq2(this, context);
        ts1 ts1Var = new ts1((byte) 1, context, this);
        this.j1 = ts1Var;
        int i2 = this.s0;
        ts1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.j1, k1f.e(-1, -1, 119));
        this.x1 = new wb((byte) 9, context, this);
        this.y1 = new wb((byte) 9, context, this);
        bu4 bu4Var = new bu4(context, this.H0);
        this.t1 = bu4Var;
        bu4Var.setCloseButtonVisible(true);
        bu4Var.y = true;
        bu4Var.updateColors();
        String M0 = kh6.M0(2131745500, null);
        n7 n7Var = bu4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new pq2(this, (byte) 0));
        bu4Var.setVisibility(8);
        bu4 bu4Var2 = new bu4(context, this.H0);
        this.u1 = bu4Var2;
        bu4Var2.setCloseButtonVisible(true);
        bu4Var2.y = true;
        bu4Var2.updateColors();
        String M02 = kh6.M0(2131745500, null);
        n7 n7Var2 = bu4Var2.r;
        n7Var2.setHint(M02);
        n7Var2.addTextChangedListener(new pq2(this, (byte) 1));
        bu4Var2.setVisibility(8);
        gic gicVar = new gic(context, this.a, 0, false, new lq2(this, (byte) 0), new mq2(this, (byte) 0), null, this.H0);
        this.w1 = gicVar;
        gicVar.j(new qq2(this, (byte) 0));
        gicVar.setClipToPadding(false);
        gicVar.setVisibility(8);
        gicVar.y1();
        gicVar.h3.r = false;
        gicVar.setPadding(0, bm.M(52.0f) + bm.m, 0, bm.n);
        kk4 kk4Var = new kk4(eVar);
        this.v1 = kk4Var;
        kk4Var.setVisibility(8);
        kk4Var.setBackground(null);
        kk4Var.setChatPreviewDelegate(new egf((byte) 15));
        kk4Var.setUiCallback(new oo6(this));
        kk4Var.b.setClipToPadding(false);
        this.B1 = new View(getContext());
        Context context2 = getContext();
        iwb iwbVar = this.H0;
        fr2 fr2Var = new fr2(context2, iwbVar, new m41((FrameLayout) this.b, iwbVar), this.a, j);
        this.C1 = fr2Var;
        fr2Var.h = new jj2(this, eVar, false, (byte) 16);
        this.k1 = j;
        this.l1 = xi7.s1(this.a).M0(Long.valueOf(j));
        xi7.s1(this.a).N0(j);
        TLRPC.Chat chat = this.l1;
        if (chat != null && chat.collapsed_in_dialogs) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.m1 = z2;
        bl4 bl4Var = new bl4(2131232716, 4, gi3.t(chat));
        bl4Var.f = this.l1;
        bl4Var.h = false;
        ArrayList arrayList2 = bu4Var.H;
        arrayList2.add(bl4Var);
        bu4Var.K = arrayList2.size() - 1;
        bu4Var.f();
        o0(nwb.w0(i, this.H0));
        this.r1 = new rq2(this, context, (byte) 1);
        this.q1 = new sq2(this, context);
        this.s1 = new rq2(this, context, (byte) 0);
        this.j1.setAdapter(new mo2(this, (byte) 1));
        bu4Var.setCloseButtonOnClickListener(new nq2(this, (byte) 0));
        bu4Var2.setCloseButtonOnClickListener(new nq2(this, (byte) 1));
        fr2Var.d();
        xi7.s1(this.a).e3(0, j, true);
        e41.a((FrameLayout) this.b, new zz((byte) 7));
        ViewGroup viewGroup = this.b;
        mq2 mq2Var = new mq2(this, (byte) 1);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(viewGroup, mq2Var);
    }

    @Override
    public final boolean A() {
        if (!this.h1.f && !this.i1.f) {
            View currentView = this.j1.getCurrentView();
            if (currentView instanceof vq2) {
                return ((vq2) currentView).e;
            }
            return true;
        }
        return false;
    }

    public final void A0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = we2.V(chat);
        if (!we2.T(chat)) {
            de deVar = new de(3, null, getContext());
            deVar.r(250L);
            xi7.s1(this.a).R(getContext(), -j2, null, new np2(this, deVar, j, z, (byte) 1), null);
            return;
        }
        xi7.s1(this.a).Z2(j2, j, false, z, new oq2(this, V, (byte) 0));
    }

    public final void B0(sgc sgcVar) {
        Object obj = sgcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (this.D1) {
                this.E1.a(chat);
                dismiss();
                return;
            }
            new jp2(getContext(), this.l1, -chat.id, new xx1(this, chat, (byte) 11)).show();
        }
    }

    @Override
    public final void F() {
        dv7.f(this.a).n(this, dv7.V);
        dv7.f(this.a).n(this, 2);
        super.F();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.V;
        long j = this.k1;
        sq2 sq2Var = this.q1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                sq2Var.d.h3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = xi7.w5;
            if ((intValue & 8192) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                TLRPC.Chat M0 = xi7.s1(this.a).M0(Long.valueOf(j));
                this.l1 = M0;
                sq2Var.a.setTitle(gi3.l(M0));
                sq2Var.h.g(this.l1, sq2Var.n);
            }
        }
    }

    @Override
    public final void k(yh3 yh3Var) {
        if (xi7.s1(this.a).O1().J(yh3Var.getDialogId())) {
            e eVar = this.p1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), yh3Var.getDialogId(), zeb.a((hf9) yh3Var.getParent()));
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
            int w0 = nwb.w0(nwb.a7, this.H0);
            if (paint.getColor() != w0) {
                o0(w0);
                paint.setColor(w0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void o(yh3 yh3Var) {
        TLRPC.TL_forumTopic f;
        if (yh3Var.getMessage() != null && (f = xi7.s1(this.a).j4.f(-yh3Var.getDialogId(), pa7.c2(this.a, yh3Var.getMessage().k, true, false))) != null) {
            bs4.n(this.p1, -yh3Var.getDialogId(), f, 0);
        }
    }

    @Override
    public final void onBackPressed() {
        ts1 ts1Var = this.j1;
        if (ts1Var.getCurrentPosition() > 0) {
            if (ts1Var.getCurrentPosition() == 2) {
                nn0 nn0Var = this.i1;
                if (nn0Var.f) {
                    this.s1.d.g3.g1(1, this.K1.b);
                    nn0Var.a(false, true);
                    this.p0 = true;
                    bu4 bu4Var = this.u1;
                    bm.w1(bu4Var.r);
                    bu4Var.r.clearFocus();
                    return;
                }
            }
            ts1Var.E(0);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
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
            float a = iue.a(f);
            float U1 = bm.U1(0.9f, 1.0f, a);
            sq2 sq2Var = this.q1;
            sq2Var.a.setAlpha(a);
            sq2Var.a.setScaleX(U1);
            sq2Var.a.setScaleY(U1);
            a aVar = sq2Var.a;
            int i12 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
            if (i12 > 0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            aVar.setVisibility(i6);
            float U12 = bm.U1(0.9f, 1.0f, f);
            bu4 bu4Var = this.t1;
            bu4Var.setAlpha(f);
            bu4Var.setScaleX(U12);
            bu4Var.setScaleY(U12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            bu4Var.setVisibility(i7);
            sq2Var.d.setAlpha(a);
            gic gicVar = sq2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            gicVar.setVisibility(i8);
            this.n1.setAlpha(a);
            this.n1.setScaleX(bm.U1(0.95f, 1.0f, a));
            this.n1.setScaleY(bm.U1(0.95f, 1.0f, a));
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
            float a2 = iue.a(f);
            float U13 = bm.U1(0.9f, 1.0f, a2);
            rq2 rq2Var = this.s1;
            rq2Var.a.setAlpha(a2);
            rq2Var.a.setScaleX(U13);
            rq2Var.a.setScaleY(U13);
            a aVar2 = rq2Var.a;
            int i14 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
            if (i14 > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            aVar2.setVisibility(i2);
            float U14 = bm.U1(0.9f, 1.0f, f);
            bu4 bu4Var2 = this.u1;
            bu4Var2.setAlpha(f);
            bu4Var2.setScaleX(U14);
            bu4Var2.setScaleY(U14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            bu4Var2.setVisibility(i3);
            rq2Var.d.setAlpha(a2);
            gic gicVar2 = rq2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            gicVar2.setVisibility(i4);
            if (!this.D1) {
                this.o1.setAlpha(a2);
                this.o1.setScaleX(bm.U1(0.95f, 1.0f, a2));
                this.o1.setScaleY(bm.U1(0.95f, 1.0f, a2));
                l61 l61Var2 = this.o1;
                if (i14 > 0) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                l61Var2.setVisibility(i5);
            }
            gic gicVar3 = this.w1;
            gicVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            gicVar3.setVisibility(i11);
            this.b.invalidate();
            this.y1.invalidate();
        }
    }

    public final boolean y0(sgc sgcVar) {
        Object obj = sgcVar.H;
        if (obj instanceof dq2) {
            dq2 dq2Var = (dq2) obj;
            long j = dq2Var.a;
            TLRPC.Chat M0 = xi7.s1(this.a).M0(Long.valueOf(-j));
            TLRPC.User X1 = xi7.s1(this.a).X1(Long.valueOf(j));
            e eVar = this.p1;
            if (X1 != null) {
                eVar.presentFragment(kw1.ga(X1.id));
                return true;
            } else if (!we2.t0(M0) && !we2.j0(M0)) {
                new yp2(getContext(), M0, new dc2(this, dq2Var, (byte) 22)).show();
                return true;
            } else {
                eVar.presentFragment(kw1.ga(-M0.id));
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
            arrayList.add(sgc.F(99, (int) (bm.q.y * 0.35f)));
            arrayList.add(sgc.F(0, bm.M(56.0f)));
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
                        arrayList.add(sgc.x(chat));
                    }
                } else {
                    arrayList.add(sgc.x(chat));
                }
            }
        }
    }

    @Override
    public final void r() {
    }

    @Override
    public final void v(yh3 yh3Var) {
    }

    @Override
    public final void w(yh3 yh3Var) {
    }

    @Override
    public final void D(float f, int i) {
    }

    public xq2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
