package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
public final class zv1 extends rn9 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final ArrayList Q;
    public boolean R;
    public boolean S;
    public final ArrayList T;
    public final rx1 U;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public zv1(rx1 rx1Var, Context context) {
        boolean z;
        this.U = rx1Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.s = -5;
        this.w = -5;
        this.x = -5;
        this.y = -5;
        this.H = -5;
        this.I = -5;
        this.J = -5;
        this.K = -5;
        this.L = -5;
        this.M = -5;
        this.Q = new ArrayList();
        this.T = new ArrayList();
        this.h = context;
        TLRPC.User user = rx1Var.f;
        if (user != null && user.bot) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C(true);
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return false;
    }

    public final void F(boolean z) {
        rx1 rx1Var = this.U;
        if (zfe.w(rx1Var.f)) {
            if (z) {
                rx1Var.Dd = true;
            }
            if (this.M >= 0 && !I()) {
                super.s(this.M);
                N();
            }
        }
    }

    public final ArrayList G() {
        if (this.P) {
            return this.Q;
        }
        if (this.R) {
            return this.T;
        }
        return this.U.R6;
    }

    public final void H(vh7 vh7Var) {
        rx1 rx1Var = this.U;
        int childCount = rx1Var.E0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = rx1Var.E0.getChildAt(i);
            if (childAt instanceof wf2) {
                wf2 wf2Var = (wf2) childAt;
                if (wf2Var.getMessageObject() == vh7Var) {
                    wf2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        rx1 rx1Var = this.U;
        if (zfe.x(rx1Var.f) && rx1Var.c() == 0 && !rx1Var.Dd && rx1Var.k4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        rx1 rx1Var = this.U;
        ArrayList arrayList = rx1Var.R6;
        if (a41.a) {
            mk4.b("notify data set changed fragmentOpened=" + rx1Var.l6);
        }
        if (z && rx1Var.l6) {
            yo9 itemAnimator = rx1Var.E0.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        } else {
            rx1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            vh7 vh7Var = (vh7) arrayList.get(size);
            if (vh7Var.l0) {
                size--;
            } else {
                TLRPC.Message message = vh7Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = rx1Var.Z6;
        if ((zArr[0] && (rx1Var.i7 == 0 || zArr[1])) || z2) {
            z3 = ((e) rx1Var).fragmentBeginToShow;
            rx1Var.e5(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        vh7 messageObject;
        String str;
        if (a41.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            de9.r(str, sb);
        }
        rx1 rx1Var = this.U;
        z2 = ((e) rx1Var).fragmentBeginToShow;
        pt1 pt1Var = rx1Var.E0;
        if (!z2) {
            pt1Var.setItemAnimator(null);
        } else {
            yo9 itemAnimator = pt1Var.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        }
        if (z && rx1Var.F0 != null) {
            yo9 itemAnimator2 = rx1Var.E0.getItemAnimator();
            rt1 rt1Var2 = rx1Var.F0;
            if (itemAnimator2 == rt1Var2) {
                pp9 N = rx1Var.E0.N(i);
                if (N == null) {
                    rt1Var2.getClass();
                } else {
                    rt1Var2.S.add(N);
                    View view = N.a;
                    if ((view instanceof wf2) && (messageObject = ((wf2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        rx1 rx1Var = this.U;
        ArrayList arrayList = rx1Var.R6;
        if (rx1Var.G0 != null && !this.P && !this.R) {
            int i3 = 0;
            if (!rx1Var.W4 && rx1Var.i8 != null) {
                int childCount = rx1Var.E0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = rx1Var.E0.getChildAt(i4);
                    if (childAt instanceof wf2) {
                        vh7 messageObject = ((wf2) childAt).getMessageObject();
                        vh7 vh7Var = rx1Var.i8;
                        if (messageObject == vh7Var) {
                            if (arrayList.indexOf(vh7Var) >= 0) {
                                i2 = arrayList.indexOf(rx1Var.i8) + this.N;
                                i3 = rx1Var.r7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                rx1Var.G0.g1(i2, i3);
            }
        }
    }

    public final wf2 M(vh7 vh7Var, boolean z, boolean z2) {
        ArrayList arrayList;
        rx1 rx1Var = this.U;
        if (z) {
            int childCount = rx1Var.E0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = rx1Var.E0.getChildAt(i);
                if (childAt instanceof wf2) {
                    wf2 wf2Var = (wf2) childAt;
                    if (wf2Var.getMessageObject() == vh7Var && TextUtils.equals(wf2Var.F5, wf2Var.W5.k.post_author)) {
                        wf2Var.N3(vh7Var, wf2Var.getCurrentMessagesGroup(), wf2Var.V2(), wf2Var.W2(), wf2Var.M2(), wf2Var.Q2());
                        return wf2Var;
                    }
                }
                i++;
                vh7Var = vh7Var;
            }
        }
        vh7 vh7Var2 = vh7Var;
        if (this.P) {
            arrayList = this.Q;
        } else if (this.R) {
            arrayList = this.T;
        } else {
            arrayList = rx1Var.R6;
        }
        int indexOf = arrayList.indexOf(vh7Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = rx1.ae;
            rx1.ae = i2 + 1;
            vh7Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.N + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.N():void");
    }

    public final void O() {
        int i = this.r;
        int i2 = this.x;
        int i3 = this.H;
        int i4 = this.s;
        int i5 = this.w;
        int i6 = this.I;
        int i7 = this.J;
        int i8 = this.N;
        int i9 = this.O;
        int i10 = this.K;
        int i11 = this.L;
        int i12 = this.M;
        N();
        if (i == this.r && i2 == this.x && i6 == this.I && i7 == this.J && i8 == this.N && i9 == this.O && i4 == this.s && i5 == this.w && i3 == this.H && i10 == this.K && i11 == this.L && i12 == this.M) {
            return;
        }
        J(false);
    }

    @Override
    public final int b() {
        this.y = -5;
        rx1 rx1Var = this.U;
        fv6 fv6Var = rx1Var.C8;
        if (rx1Var.j6.get(rx1Var.w4, 0) != 0) {
            TLRPC.User user = rx1Var.f;
            if (user == null || !user.bot || rx1Var.k4 != 0 || ((fv6Var.m() <= 0 || (((TL_bots.BotInfo) fv6Var.f(rx1Var.f.id)).description == null && ((TL_bots.BotInfo) fv6Var.f(rx1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) fv6Var.f(rx1Var.f.id)).description_document == null)) && !zfe.B(rx1Var.f) && !zfe.w(rx1Var.f))) {
                return 0;
            }
            this.y = 0;
            return 1;
        }
        return this.r;
    }

    @Override
    public final long c(int i) {
        ArrayList arrayList;
        rx1 rx1Var = this.U;
        if (rx1Var.j6.get(rx1Var.w4, 0) == 0 || i != this.y) {
            if (this.P) {
                arrayList = this.Q;
            } else if (this.R) {
                arrayList = this.T;
            } else {
                arrayList = rx1Var.R6;
            }
            int i2 = this.N;
            if (i >= i2 && i < this.O) {
                return ((vh7) arrayList.get(i - i2)).m1;
            }
            if (i != this.x && i != this.y) {
                if (i == this.I) {
                    return 2L;
                }
                if (i == this.J) {
                    return 3L;
                }
                if (i == this.s) {
                    return 4L;
                }
                if (i == this.H) {
                    return 6L;
                }
                if (i == this.K) {
                    return 7L;
                }
                if (i == this.L) {
                    return 8L;
                }
                if (i == this.M) {
                    return 9L;
                }
                if (i == this.w) {
                    return 10L;
                }
                return 5L;
            }
            return 1L;
        }
        return 1L;
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList;
        rx1 rx1Var = this.U;
        if (rx1Var.j6.get(rx1Var.w4, 0) != 0 && i == this.y) {
            xd2 xd2Var = xd2.a;
            return 3;
        } else if (i != this.s && i != this.w) {
            int i2 = this.N;
            if (i >= i2 && i < this.O) {
                if (this.P) {
                    arrayList = this.Q;
                } else if (this.R) {
                    arrayList = this.T;
                } else {
                    arrayList = rx1Var.R6;
                }
                return xd2.c((vh7) arrayList.get(i - i2)).ordinal();
            } else if (i == this.x) {
                xd2 xd2Var2 = xd2.a;
                return 3;
            } else if (i == this.H) {
                xd2 xd2Var3 = xd2.a;
                return 6;
            } else if (i != this.L && i != this.K) {
                if (i == this.M) {
                    xd2 xd2Var4 = xd2.a;
                    return 8;
                }
                xd2 xd2Var5 = xd2.a;
                return 4;
            } else {
                xd2 xd2Var6 = xd2.a;
                return 7;
            }
        } else {
            xd2 xd2Var7 = xd2.a;
            return 1;
        }
    }

    @Override
    public final void f() {
        J(false);
    }

    @Override
    public final void g(int i) {
        boolean z;
        if (a41.a) {
            mk4.b("notify item changed " + i);
        }
        rx1 rx1Var = this.U;
        z = ((e) rx1Var).fragmentBeginToShow;
        if (z && !rx1Var.g1) {
            yo9 itemAnimator = rx1Var.E0.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        } else {
            rx1Var.E0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (a41.a) {
            mk4.b("notify item inserted " + i);
        }
        rx1 rx1Var = this.U;
        z = ((e) rx1Var).fragmentBeginToShow;
        pt1 pt1Var = rx1Var.E0;
        if (!z) {
            pt1Var.setItemAnimator(null);
        } else {
            yo9 itemAnimator = pt1Var.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (a41.a) {
            mk4.b("notify item moved" + i + ":" + i2);
        }
        rx1 rx1Var = this.U;
        z = ((e) rx1Var).fragmentBeginToShow;
        pt1 pt1Var = rx1Var.E0;
        if (!z) {
            pt1Var.setItemAnimator(null);
        } else {
            yo9 itemAnimator = pt1Var.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void m(int i, int i2) {
        boolean z;
        if (a41.a) {
            mk4.b("notify item range changed " + i + ":" + i2);
        }
        rx1 rx1Var = this.U;
        z = ((e) rx1Var).fragmentBeginToShow;
        pt1 pt1Var = rx1Var.E0;
        if (!z) {
            pt1Var.setItemAnimator(null);
        } else {
            yo9 itemAnimator = pt1Var.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        }
        N();
        try {
            super.m(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        rx1 rx1Var = this.U;
        ArrayList arrayList = rx1Var.R6;
        if (a41.a) {
            mk4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) rx1Var).fragmentBeginToShow;
        pt1 pt1Var = rx1Var.E0;
        if (!z) {
            pt1Var.setItemAnimator(null);
        } else {
            yo9 itemAnimator = pt1Var.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.N) && i3 < this.O) {
            vh7 vh7Var = (vh7) arrayList.get(i3 - i4);
            vh7 vh7Var2 = (vh7) arrayList.get((i3 - this.N) - 1);
            if ((rx1Var.e != null && vh7Var.d1() == vh7Var2.d1()) || (rx1Var.f != null && vh7Var.a4() == vh7Var2.a4())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (a41.a) {
            mk4.b("notify item range removed" + i + ":" + i2);
        }
        rx1 rx1Var = this.U;
        z = ((e) rx1Var).fragmentBeginToShow;
        pt1 pt1Var = rx1Var.E0;
        if (!z) {
            pt1Var.setItemAnimator(null);
        } else {
            yo9 itemAnimator = pt1Var.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (a41.a) {
            mk4.b("notify item removed " + i);
        }
        rx1 rx1Var = this.U;
        z = ((e) rx1Var).fragmentBeginToShow;
        pt1 pt1Var = rx1Var.E0;
        if (!z) {
            pt1Var.setItemAnimator(null);
        } else {
            yo9 itemAnimator = pt1Var.getItemAnimator();
            rt1 rt1Var = rx1Var.F0;
            if (itemAnimator != rt1Var) {
                rx1Var.E0.setItemAnimator(rt1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.pp9 r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        wf2 wf2Var;
        int i2;
        int i3;
        vv1 vv1Var;
        int i4;
        hj2 hj2Var;
        int i5;
        xd2 xd2Var = xd2.P[i];
        xd2 xd2Var2 = xd2.a;
        rx1 rx1Var = this.U;
        if (xd2Var == xd2Var2) {
            i5 = ((e) rx1Var).currentAccount;
            wf2 wf2Var2 = new wf2(this.h, i5, true, rx1Var.lb, rx1Var.Na);
            wf2Var2.setResourcesProvider(rx1Var.Na);
            bx1 bx1Var = rx1Var.Fd;
            if (bx1Var == null) {
                bx1Var = new bx1(rx1Var);
                rx1Var.Fd = bx1Var;
            }
            wf2Var2.setDelegate(bx1Var);
            wf2Var2.vc = rx1Var.Zc;
            wf2Var = wf2Var2;
            if (rx1Var.h == null) {
                wf2Var2.setAllowAssistant(true);
                wf2Var = wf2Var2;
            }
        } else {
            boolean b = xd2Var.b();
            Context context = this.h;
            if (b) {
                zn1 x = zn1.x(context, xd2Var, true, rx1Var.Na);
                x.setAlwaysVisibleToUser(true);
                x.setInvalidateColors(true);
                x.setDelegate(new tv1(this));
                wf2Var = x;
            } else {
                if (xd2Var == xd2.c) {
                    hj2 hj2Var2 = new hj2(context, rx1Var.Na);
                    hj2Var = hj2Var2;
                    if (!pxa.B0) {
                        qsd.X(hj2Var2.getTextView(), ord.qf, rx1Var.Na);
                        qsd.x(hj2Var2.getBackgroundLayout(), hj2Var2.getBackgroundLayout().getBackground(), ord.rf, rx1Var.Na, PorterDuff.Mode.MULTIPLY);
                        hj2Var = hj2Var2;
                    }
                } else {
                    if (xd2Var == xd2.d) {
                        i4 = ((e) rx1Var).currentAccount;
                        ?? uv1Var = new uv1(this, context, i4, rx1Var.Na);
                        uv1Var.setDelegate(new ue1(this, (byte) 12));
                        vv1Var = uv1Var;
                    } else if (xd2Var == xd2.e) {
                        hj2Var = new ze2(context, rx1Var.Na);
                    } else if (xd2Var == xd2.h) {
                        i3 = ((e) rx1Var).currentAccount;
                        hj2Var = new ufe(i3, rx1Var.Na, context);
                    } else if (xd2Var == xd2.n) {
                        hj2Var = new zn1(rx1Var.Na, context, false);
                    } else if (xd2Var == xd2.r) {
                        i2 = ((e) rx1Var).currentAccount;
                        vv1Var = new vv1(this, context, i2, rx1Var.Na);
                    } else if (xd2Var == xd2.s) {
                        ?? eg2Var = new eg2(context, rx1Var.Na);
                        bx1 bx1Var2 = rx1Var.Fd;
                        if (bx1Var2 == null) {
                            bx1Var2 = new bx1(rx1Var);
                            rx1Var.Fd = bx1Var2;
                        }
                        eg2Var.setDelegate(bx1Var2);
                        hj2Var = eg2Var;
                    } else {
                        wf2Var = null;
                    }
                    wf2Var = vv1Var;
                }
                wf2Var = hj2Var;
            }
        }
        return qz6.h(wf2Var, wf2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.pp9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zv1.y(pp9):void");
    }
}
