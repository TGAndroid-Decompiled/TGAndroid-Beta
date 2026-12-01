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
public final class xt1 extends va9 {
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public boolean M;
    public final ArrayList N;
    public boolean O;
    public boolean P;
    public final ArrayList Q;
    public final ov1 R;
    public final Context h;
    public final boolean n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public xt1(ov1 ov1Var, Context context) {
        boolean z;
        this.R = ov1Var;
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.s = -5;
        this.w = -5;
        this.x = -5;
        this.y = -5;
        this.E = -5;
        this.F = -5;
        this.G = -5;
        this.H = -5;
        this.I = -5;
        this.J = -5;
        this.N = new ArrayList();
        this.Q = new ArrayList();
        this.h = context;
        TLRPC.User user = ov1Var.f;
        if (user != null && user.bot) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        C(true);
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    public final void F(boolean z) {
        ov1 ov1Var = this.R;
        if (ogc.w(ov1Var.f)) {
            if (z) {
                ov1Var.md = true;
            }
            if (this.J >= 0 && !I()) {
                super.s(this.J);
                N();
            }
        }
    }

    public final ArrayList G() {
        if (this.M) {
            return this.N;
        }
        if (this.O) {
            return this.Q;
        }
        return this.R.M6;
    }

    public final void H(a87 a87Var) {
        ov1 ov1Var = this.R;
        int childCount = ov1Var.A0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ov1Var.A0.getChildAt(i);
            if (childAt instanceof yc2) {
                yc2 yc2Var = (yc2) childAt;
                if (yc2Var.getMessageObject() == a87Var) {
                    yc2Var.invalidate();
                    return;
                }
            }
        }
    }

    public final boolean I() {
        ov1 ov1Var = this.R;
        if (ogc.x(ov1Var.f) && ov1Var.c() == 0 && !ov1Var.md && ov1Var.g4 == 0) {
            return true;
        }
        return false;
    }

    public final void J(boolean z) {
        boolean z2;
        boolean z3;
        ov1 ov1Var = this.R;
        ArrayList arrayList = ov1Var.M6;
        if (r11.a) {
            ae4.b("notify data set changed fragmentOpened=" + ov1Var.g6);
        }
        if (z && ov1Var.g6) {
            gc9 itemAnimator = ov1Var.A0.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        } else {
            ov1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.f();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            a87 a87Var = (a87) arrayList.get(size);
            if (a87Var.l0) {
                size--;
            } else {
                TLRPC.Message message = a87Var.k;
                if (message != null) {
                    TLRPC.MessageAction messageAction = message.action;
                    if ((messageAction instanceof TLRPC.TL_messageActionTopicCreate) || (messageAction instanceof TLRPC.TL_messageActionChannelCreate)) {
                        z2 = true;
                    }
                }
            }
        }
        z2 = false;
        boolean[] zArr = ov1Var.U6;
        if ((zArr[0] && (ov1Var.d7 == 0 || zArr[1])) || z2) {
            z3 = ((e) ov1Var).fragmentBeginToShow;
            ov1Var.W4(z3);
        }
    }

    public final void K(int i, boolean z) {
        boolean z2;
        a87 messageObject;
        String str;
        if (r11.a) {
            StringBuilder sb = new StringBuilder("notify item removed ");
            sb.append(i);
            if (z) {
                str = " with thanos effect";
            } else {
                str = "";
            }
            mm9.r(str, sb);
        }
        ov1 ov1Var = this.R;
        z2 = ((e) ov1Var).fragmentBeginToShow;
        jr1 jr1Var = ov1Var.A0;
        if (!z2) {
            jr1Var.setItemAnimator(null);
        } else {
            gc9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        }
        if (z && ov1Var.B0 != null) {
            gc9 itemAnimator2 = ov1Var.A0.getItemAnimator();
            lr1 lr1Var2 = ov1Var.B0;
            if (itemAnimator2 == lr1Var2) {
                yc9 L = ov1Var.A0.L(i);
                if (L == null) {
                    lr1Var2.getClass();
                } else {
                    lr1Var2.S.add(L);
                    View view = L.a;
                    if ((view instanceof yc2) && (messageObject = ((yc2) view).getMessageObject()) != null) {
                        messageObject.a0 = true;
                    }
                }
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void L(int i) {
        int i2;
        ov1 ov1Var = this.R;
        ArrayList arrayList = ov1Var.M6;
        if (ov1Var.C0 != null && !this.M && !this.O) {
            int i3 = 0;
            if (!ov1Var.R4 && ov1Var.c8 != null) {
                int childCount = ov1Var.A0.getChildCount();
                int i4 = 0;
                while (true) {
                    if (i4 >= childCount) {
                        break;
                    }
                    View childAt = ov1Var.A0.getChildAt(i4);
                    if (childAt instanceof yc2) {
                        a87 messageObject = ((yc2) childAt).getMessageObject();
                        a87 a87Var = ov1Var.c8;
                        if (messageObject == a87Var) {
                            if (arrayList.indexOf(a87Var) >= 0) {
                                i2 = arrayList.indexOf(ov1Var.c8) + this.K;
                                i3 = ov1Var.g7(childAt);
                            }
                        }
                    }
                    i4++;
                }
            }
            i2 = -1;
            g(i);
            if (i2 != -1) {
                ov1Var.C0.g1(i2, i3);
            }
        }
    }

    public final yc2 M(a87 a87Var, boolean z, boolean z2) {
        ArrayList arrayList;
        ov1 ov1Var = this.R;
        if (z) {
            int childCount = ov1Var.A0.getChildCount();
            int i = 0;
            while (i < childCount) {
                View childAt = ov1Var.A0.getChildAt(i);
                if (childAt instanceof yc2) {
                    yc2 yc2Var = (yc2) childAt;
                    if (yc2Var.getMessageObject() == a87Var && TextUtils.equals(yc2Var.z5, yc2Var.Q5.k.post_author)) {
                        yc2Var.z3(a87Var, yc2Var.getCurrentMessagesGroup(), yc2Var.K2(), yc2Var.L2(), yc2Var.C2(), yc2Var.G2());
                        return yc2Var;
                    }
                }
                i++;
                a87Var = a87Var;
            }
        }
        a87 a87Var2 = a87Var;
        if (this.M) {
            arrayList = this.N;
        } else if (this.O) {
            arrayList = this.Q;
        } else {
            arrayList = ov1Var.M6;
        }
        int indexOf = arrayList.indexOf(a87Var2);
        if (indexOf == -1) {
            return null;
        }
        if (z2) {
            int i2 = ov1.Gd;
            ov1.Gd = i2 + 1;
            a87Var2.m1 = i2;
            J(true);
            return null;
        }
        L(this.K + indexOf);
        return null;
    }

    public final void N() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt1.N():void");
    }

    public final void O() {
        int i = this.r;
        int i2 = this.x;
        int i3 = this.E;
        int i4 = this.s;
        int i5 = this.w;
        int i6 = this.F;
        int i7 = this.G;
        int i8 = this.K;
        int i9 = this.L;
        int i10 = this.H;
        int i11 = this.I;
        int i12 = this.J;
        N();
        if (i == this.r && i2 == this.x && i6 == this.F && i7 == this.G && i8 == this.K && i9 == this.L && i4 == this.s && i5 == this.w && i3 == this.E && i10 == this.H && i11 == this.I && i12 == this.J) {
            return;
        }
        J(false);
    }

    @Override
    public final int b() {
        this.y = -5;
        ov1 ov1Var = this.R;
        gl6 gl6Var = ov1Var.w8;
        if (ov1Var.e6.get(ov1Var.s4, 0) != 0) {
            TLRPC.User user = ov1Var.f;
            if (user == null || !user.bot || ov1Var.g4 != 0 || ((gl6Var.m() <= 0 || (((TL_bots.BotInfo) gl6Var.f(ov1Var.f.id)).description == null && ((TL_bots.BotInfo) gl6Var.f(ov1Var.f.id)).description_photo == null && ((TL_bots.BotInfo) gl6Var.f(ov1Var.f.id)).description_document == null)) && !ogc.B(ov1Var.f) && !ogc.w(ov1Var.f))) {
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
        ov1 ov1Var = this.R;
        if (ov1Var.e6.get(ov1Var.s4, 0) == 0 || i != this.y) {
            if (this.M) {
                arrayList = this.N;
            } else if (this.O) {
                arrayList = this.Q;
            } else {
                arrayList = ov1Var.M6;
            }
            int i2 = this.K;
            if (i >= i2 && i < this.L) {
                return ((a87) arrayList.get(i - i2)).m1;
            }
            if (i != this.x && i != this.y) {
                if (i == this.F) {
                    return 2L;
                }
                if (i == this.G) {
                    return 3L;
                }
                if (i == this.s) {
                    return 4L;
                }
                if (i == this.E) {
                    return 6L;
                }
                if (i == this.H) {
                    return 7L;
                }
                if (i == this.I) {
                    return 8L;
                }
                if (i == this.J) {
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
        ov1 ov1Var = this.R;
        if (ov1Var.e6.get(ov1Var.s4, 0) == 0 || i != this.y) {
            if (i != this.s && i != this.w) {
                int i2 = this.K;
                if (i >= i2 && i < this.L) {
                    if (this.M) {
                        arrayList = this.N;
                    } else if (this.O) {
                        arrayList = this.Q;
                    } else {
                        arrayList = ov1Var.M6;
                    }
                    return ((a87) arrayList.get(i - i2)).U;
                } else if (i == this.x) {
                    return 3;
                } else {
                    if (i == this.E) {
                        return 6;
                    }
                    if (i != this.I && i != this.H) {
                        if (i == this.J) {
                            return 8;
                        }
                        return 4;
                    }
                    return 7;
                }
            }
            return 1;
        }
        return 3;
    }

    @Override
    public final void f() {
        J(false);
    }

    @Override
    public final void g(int i) {
        boolean z;
        if (r11.a) {
            ae4.b("notify item changed " + i);
        }
        ov1 ov1Var = this.R;
        z = ((e) ov1Var).fragmentBeginToShow;
        if (z && !ov1Var.c1) {
            gc9 itemAnimator = ov1Var.A0.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        } else {
            ov1Var.A0.setItemAnimator(null);
        }
        N();
        try {
            super.g(i);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void i(int i) {
        boolean z;
        if (r11.a) {
            ae4.b("notify item inserted " + i);
        }
        ov1 ov1Var = this.R;
        z = ((e) ov1Var).fragmentBeginToShow;
        jr1 jr1Var = ov1Var.A0;
        if (!z) {
            jr1Var.setItemAnimator(null);
        } else {
            gc9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        }
        N();
        try {
            super.i(i);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void j(int i, int i2) {
        boolean z;
        if (r11.a) {
            ae4.b("notify item moved" + i + ":" + i2);
        }
        ov1 ov1Var = this.R;
        z = ((e) ov1Var).fragmentBeginToShow;
        jr1 jr1Var = ov1Var.A0;
        if (!z) {
            jr1Var.setItemAnimator(null);
        } else {
            gc9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        }
        N();
        try {
            super.j(i, i2);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void l(int i, int i2) {
        boolean z;
        if (r11.a) {
            ae4.b("notify item range changed " + i + ":" + i2);
        }
        ov1 ov1Var = this.R;
        z = ((e) ov1Var).fragmentBeginToShow;
        jr1 jr1Var = ov1Var.A0;
        if (!z) {
            jr1Var.setItemAnimator(null);
        } else {
            gc9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        }
        N();
        try {
            super.l(i, i2);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void p(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        ov1 ov1Var = this.R;
        ArrayList arrayList = ov1Var.M6;
        if (r11.a) {
            ae4.b("notify item range inserted " + i + ":" + i2);
        }
        z = ((e) ov1Var).fragmentBeginToShow;
        jr1 jr1Var = ov1Var.A0;
        if (!z) {
            jr1Var.setItemAnimator(null);
        } else {
            gc9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        }
        N();
        if (i == 1 && i2 > 0 && (i3 = i + i2) >= (i4 = this.K) && i3 < this.L) {
            a87 a87Var = (a87) arrayList.get(i3 - i4);
            a87 a87Var2 = (a87) arrayList.get((i3 - this.K) - 1);
            if ((ov1Var.e != null && a87Var.Z0() == a87Var2.Z0()) || (ov1Var.f != null && a87Var.O3() == a87Var2.O3())) {
                g(i);
            }
        }
        try {
            super.p(i, i2);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void q(int i, int i2) {
        boolean z;
        if (r11.a) {
            ae4.b("notify item range removed" + i + ":" + i2);
        }
        ov1 ov1Var = this.R;
        z = ((e) ov1Var).fragmentBeginToShow;
        jr1 jr1Var = ov1Var.A0;
        if (!z) {
            jr1Var.setItemAnimator(null);
        } else {
            gc9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        }
        N();
        try {
            super.q(i, i2);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void s(int i) {
        boolean z;
        if (r11.a) {
            ae4.b("notify item removed " + i);
        }
        ov1 ov1Var = this.R;
        z = ((e) ov1Var).fragmentBeginToShow;
        jr1 jr1Var = ov1Var.A0;
        if (!z) {
            jr1Var.setItemAnimator(null);
        } else {
            gc9 itemAnimator = jr1Var.getItemAnimator();
            lr1 lr1Var = ov1Var.B0;
            if (itemAnimator != lr1Var) {
                ov1Var.A0.setItemAnimator(lr1Var);
            }
        }
        N();
        try {
            super.s(i);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void t(defpackage.yc9 r29, int r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt1.t(yc9, int):void");
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        yc2 yc2Var;
        int i2;
        int i3;
        ut1 ut1Var;
        int i4;
        eg2 eg2Var;
        int i5;
        ov1 ov1Var = this.R;
        if (i == 0) {
            i5 = ((e) ov1Var).currentAccount;
            yc2 yc2Var2 = new yc2(this.h, i5, true, ov1Var.bb, ov1Var.Da);
            yc2Var2.setResourcesProvider(ov1Var.Da);
            yu1 yu1Var = ov1Var.od;
            if (yu1Var == null) {
                yu1Var = new yu1(ov1Var);
                ov1Var.od = yu1Var;
            }
            yc2Var2.setDelegate(yu1Var);
            yc2Var2.kc = ov1Var.Ic;
            yc2Var = yc2Var2;
            if (ov1Var.h == null) {
                yc2Var2.setAllowAssistant(true);
                yc2Var = yc2Var2;
            }
        } else {
            Context context = this.h;
            if (i == 1) {
                rl1 rl1Var = new rl1(ov1Var.Da, context, true);
                rl1Var.setInvalidateColors(true);
                rl1Var.setDelegate(new st1(this));
                yc2Var = rl1Var;
            } else {
                if (i == 2) {
                    eg2 eg2Var2 = new eg2(context, ov1Var.Da);
                    eg2Var = eg2Var2;
                    if (!ov1Var.S7()) {
                        aub.X(eg2Var2.getTextView(), ctb.wf, ov1Var.Da);
                        aub.x(eg2Var2.getBackgroundLayout(), eg2Var2.getBackgroundLayout().getBackground(), ctb.xf, ov1Var.Da, PorterDuff.Mode.MULTIPLY);
                        eg2Var = eg2Var2;
                    }
                } else {
                    if (i == 3) {
                        i4 = ((e) ov1Var).currentAccount;
                        ?? tt1Var = new tt1(this, context, i4, ov1Var.Da);
                        tt1Var.setDelegate(new fe1(this, (byte) 11));
                        ut1Var = tt1Var;
                    } else if (i == 4) {
                        eg2Var = new dc2(context, ov1Var.Da);
                    } else if (i == 6) {
                        i3 = ((e) ov1Var).currentAccount;
                        eg2Var = new jgc(i3, ov1Var.Da, context);
                    } else if (i == 7) {
                        eg2Var = new rl1(ov1Var.Da, context, false);
                    } else if (i == 8) {
                        i2 = ((e) ov1Var).currentAccount;
                        ut1Var = new ut1(this, context, i2, ov1Var.Da);
                    } else if (i == 10) {
                        ?? gd2Var = new gd2(context, ov1Var.Da);
                        yu1 yu1Var2 = ov1Var.od;
                        if (yu1Var2 == null) {
                            yu1Var2 = new yu1(ov1Var);
                            ov1Var.od = yu1Var2;
                        }
                        gd2Var.setDelegate(yu1Var2);
                        eg2Var = gd2Var;
                    } else {
                        yc2Var = null;
                    }
                    yc2Var = ut1Var;
                }
                yc2Var = eg2Var;
            }
        }
        return sw6.h(yc2Var, yc2Var, -1, -2);
    }

    @Override
    public final void y(defpackage.yc9 r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt1.y(yc9):void");
    }
}
