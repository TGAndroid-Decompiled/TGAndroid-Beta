package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.WallpapersListActivity;
public final class zx0 extends pb9 {
    public final byte c;
    public final Object d;

    public zx0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = vc9Var.f;
                if (i != 0 && i != 2) {
                    return false;
                }
                return true;
            case 6:
                if (vc9Var.f != 1) {
                    return false;
                }
                return true;
            case 7:
                int b = vc9Var.b();
                if (b != 1 && b != 2 && b != 3 && b != 4 && b != 7) {
                    return false;
                }
                return true;
            case 8:
                int i2 = vc9Var.f;
                if (i2 != 1 && i2 != 2) {
                    return false;
                }
                return true;
            case 9:
                return true;
            case 10:
                return false;
            case 11:
            default:
                return true;
        }
    }

    public final z77 E(int i) {
        r0a r0aVar = (r0a) this.d;
        int i2 = r0aVar.w;
        if (i >= i2 && i < r0aVar.x) {
            return (z77) r0aVar.e.get(i - i2);
        }
        int i3 = r0aVar.E;
        if (i >= i3 && i < r0aVar.F) {
            return (z77) r0aVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((tza) this.d).J2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                if (((ig3) obj).X1.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((sa4) obj).d.size();
            case 3:
                return ((sj4) obj).f3.size();
            case 4:
                return ((j97) obj).c.size();
            case 5:
                return ((eu7) obj).h;
            case 6:
                return ((xp8) obj).W1;
            case 7:
                return 6;
            case 8:
                return ((r0a) obj).r;
            case 9:
                return ((g1a) obj).r.size();
            case 10:
                return ((tza) obj).J2.length;
            case 11:
                return ((n5c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        cu7 cu7Var;
        switch (this.c) {
            case 5:
                eu7 eu7Var = (eu7) this.d;
                int i2 = eu7Var.E;
                if (i >= i2 && i < eu7Var.F) {
                    cu7Var = (cu7) eu7Var.b.get(i - i2);
                } else {
                    int i3 = eu7Var.n;
                    if (i >= i3 && i < eu7Var.r) {
                        cu7Var = (cu7) eu7Var.a.get(i - i3);
                    } else {
                        cu7Var = null;
                    }
                }
                if (cu7Var != null) {
                    return cu7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == eu7Var.y) {
                    return 2L;
                }
                if (i == eu7Var.s) {
                    return 3L;
                }
                if (i == eu7Var.w) {
                    return 4L;
                }
                if (i == eu7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((qa4) ((sa4) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                eu7 eu7Var = (eu7) obj;
                if (i < eu7Var.E || i >= eu7Var.F) {
                    if (i == 0 || i == eu7Var.y) {
                        return 1;
                    }
                    if (i == eu7Var.s) {
                        return 2;
                    }
                    if (i == eu7Var.w || i == eu7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                xp8 xp8Var = (xp8) obj;
                if (i != xp8Var.X1) {
                    if (i >= xp8Var.Y1 && i < xp8Var.Z1) {
                        return xp8Var.V0();
                    }
                    if (i >= xp8Var.a2 && i < xp8Var.b2) {
                        return 1;
                    }
                    if (i == xp8Var.c2) {
                        return 2;
                    }
                    if (i == xp8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == xp8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 7:
                if (i == 0 || i == 6) {
                    return 0;
                }
                if (i == 7) {
                    return 1;
                }
                if (i == 5 || i == 8) {
                    return 3;
                }
                return 2;
            case 8:
                r0a r0aVar = (r0a) obj;
                if (i == r0aVar.s || i == r0aVar.y) {
                    return 0;
                }
                z77 E = E(i);
                if (E != null && E.I3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        String M0;
        String M02;
        String M03;
        boolean z4;
        int e1;
        boolean z5;
        int e12;
        boolean z6;
        String M04;
        String M05;
        boolean z7;
        e1a e1aVar;
        hz2 hz2Var;
        int i2;
        float f = 0.0f;
        cu7 cu7Var = null;
        boolean z8 = true;
        switch (this.c) {
            case 0:
            case 1:
                return;
            case 2:
                sa4 sa4Var = (sa4) this.d;
                ArrayList arrayList = sa4Var.d;
                if (((qa4) arrayList.get(i)).a == 1) {
                    ra4 ra4Var = (ra4) vc9Var.a;
                    ra4Var.c.setColorFilter(new PorterDuffColorFilter(sa4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    ra4Var.c.setImageDrawable(sa4Var.getContext().getDrawable(((qa4) arrayList.get(i)).b));
                    ra4Var.a.setText(((qa4) arrayList.get(i)).c);
                    ra4Var.b.setText(((qa4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((rj4) vc9Var).v.setData((qj4) ((sj4) this.d).f3.get(i));
                return;
            case 4:
                j97 j97Var = (j97) this.d;
                ((i97) vc9Var.a).a((TLObject) j97Var.c.get(i), ((Integer) j97Var.b.get(i)).intValue(), false);
                return;
            case 5:
                eu7 eu7Var = (eu7) this.d;
                vsb vsbVar = eu7Var.f;
                int i3 = vc9Var.f;
                View view = vc9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            j33 j33Var = (j33) view;
                            Drawable drawable = j33Var.getContext().getResources().getDrawable(2131232578);
                            Drawable drawable2 = j33Var.getContext().getResources().getDrawable(2131232579);
                            int i4 = zsb.N6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            xtb.x(j33Var, drawable, i4, vsbVar, mode);
                            xtb.x(j33Var, drawable2, zsb.k7, vsbVar, mode);
                            co2 co2Var = new co2(drawable, drawable2);
                            j33Var.a.l(ue6.M0(2131743450, null), false);
                            j33Var.b.setImageDrawable(co2Var);
                            j33Var.c = false;
                            return;
                        }
                        return;
                    }
                    li5 li5Var = (li5) view;
                    if (i == 0) {
                        li5Var.setText(ue6.M0(2131743856, null));
                        return;
                    } else if (i == eu7Var.y) {
                        li5Var.setText(ue6.M0(2131743934, null));
                        return;
                    } else {
                        return;
                    }
                }
                du7 du7Var = (du7) view;
                int i5 = eu7Var.E;
                if (i >= i5 && i < eu7Var.F) {
                    cu7Var = (cu7) eu7Var.b.get(i - i5);
                }
                int i6 = eu7Var.n;
                if (i >= i6 && i < eu7Var.r) {
                    cu7Var = (cu7) eu7Var.a.get(i - i6);
                }
                if (cu7Var != null) {
                    if (du7Var.e == cu7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (cu7Var == eu7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (eu7Var.J.get(cu7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    du7Var.e = cu7Var;
                    du7Var.a.setText(cu7Var.f);
                    if (i == eu7Var.F - 1) {
                        z8 = false;
                    }
                    du7Var.d = z8;
                    du7Var.b.a(z2, z);
                    du7Var.c.a(z3, z);
                    return;
                }
                return;
            case 6:
                View view2 = vc9Var.a;
                xp8 xp8Var = (xp8) this.d;
                int i7 = xp8Var.a2;
                if (i >= i7 && i < xp8Var.b2) {
                    lp8 lp8Var = (lp8) view2;
                    gq8 gq8Var = (gq8) xp8Var.O1.get(i - i7);
                    if (i == xp8Var.b2 - 1) {
                        z8 = false;
                    }
                    lp8Var.a(gq8Var, z8);
                    return;
                } else if (i >= xp8Var.Y1 && i < xp8Var.Z1) {
                    xp8Var.W0(view2);
                    return;
                } else {
                    return;
                }
            case 7:
                int i8 = vc9Var.f;
                if (i8 == 0) {
                    li5 li5Var2 = (li5) vc9Var.a;
                    if (i == 0) {
                        M03 = ue6.M0(2131745707, null);
                    } else {
                        M03 = ue6.M0(2131745711, null);
                    }
                    li5Var2.setText(M03);
                    return;
                }
                View view3 = vc9Var.a;
                if (i8 == 1) {
                    String M06 = ue6.M0(2131745710, null);
                    tm0 tm0Var = hnd.h;
                    tm0Var.a();
                    ((wpb) view3).f(M06, tm0Var.e, false);
                    return;
                } else if (i8 == 2) {
                    qrb qrbVar = (qrb) view3;
                    if (i == 1) {
                        qrbVar.c(ue6.M0(2131745705, null), jm9.k(new StringBuilder(), ((xt9) hnd.d.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M07 = ue6.M0(2131745715, null);
                        tt9 tt9Var = (tt9) hnd.e.a();
                        if (tt9Var == tt9.a) {
                            M02 = ue6.M0(2131745714, null);
                        } else if (tt9Var == tt9.b) {
                            M02 = ue6.M0(2131745712, null);
                        } else {
                            M02 = ue6.M0(2131745713, null);
                        }
                        qrbVar.c(M07, M02, false, true);
                        return;
                    } else if (i == 3) {
                        qrbVar.c(ue6.M0(2131745708, null), jm9.k(new StringBuilder(), ((ut9) hnd.f.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        qrbVar.c(ue6.M0(2131745716, null), au9.a0(hnd.g.a()), false, false);
                        return;
                    }
                } else {
                    iqb iqbVar = (iqb) view3;
                    if (i == 5) {
                        M0 = ue6.M0(2131745706, null);
                    } else {
                        M0 = ue6.M0(2131745709, null);
                    }
                    iqbVar.setText(M0);
                    return;
                }
            case 8:
                r0a r0aVar = (r0a) this.d;
                ri4 ri4Var = r0aVar.K;
                int i9 = vc9Var.f;
                View view4 = vc9Var.a;
                if (i9 == 0) {
                    m85 m85Var = (m85) view4;
                    if (i == r0aVar.s) {
                        String M08 = ue6.M0(2131751301, null);
                        boolean equals = m85Var.getText().equals(M08);
                        boolean z9 = r0aVar.I;
                        if (equals) {
                            if (z9) {
                                M05 = ue6.M0(2131747152, null);
                            } else {
                                M05 = ue6.M0(2131745772, null);
                            }
                            boolean z10 = r0aVar.I;
                            ri riVar = m85Var.b;
                            riVar.c(M05, true, z10);
                            riVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M04 = ue6.M0(2131747152, null);
                        } else {
                            M04 = ue6.M0(2131745772, null);
                        }
                        m85Var.b(M08, M04, new q0a(this));
                        return;
                    } else if (i == r0aVar.y) {
                        m85Var.b(ue6.M0(2131746081, null), ue6.M0(2131745215, null), new ds8(this, (byte) 15));
                        return;
                    } else {
                        return;
                    }
                }
                z77 E = E(i);
                if (E != null) {
                    if (r0aVar.J.j0() && i >= r0aVar.w && i < r0aVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        o0a o0aVar = (o0a) view4;
                        xtb.h(zsb.d6, null, o0aVar);
                        uja ujaVar = o0aVar.a;
                        if (ujaVar.getMessage() == null) {
                            e12 = 0;
                        } else {
                            e12 = ujaVar.getMessage().e1();
                        }
                        ujaVar.c(E, true);
                        int e13 = ujaVar.getMessage().e1();
                        ri4Var.a = z77.B0(ujaVar.getMessage().k);
                        ri4Var.b = e13;
                        boolean f2 = r0aVar.J.f(ri4Var);
                        if (e12 == E.e1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        ujaVar.b(f2, z6);
                        if (e12 != E.e1()) {
                            z8 = false;
                        }
                        if (ujaVar.P != z4) {
                            ujaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                ujaVar.Q = f;
                            }
                            ujaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        qja qjaVar = (qja) view4;
                        if (qjaVar.getMessage() == null) {
                            e1 = 0;
                        } else {
                            e1 = qjaVar.getMessage().e1();
                        }
                        qjaVar.f(E, true);
                        int e14 = qjaVar.getMessage().e1();
                        ri4Var.a = z77.B0(qjaVar.getMessage().k);
                        ri4Var.b = e14;
                        boolean f3 = r0aVar.J.f(ri4Var);
                        if (e1 == E.e1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        qjaVar.e(f3, z5);
                        if (e1 != E.e1()) {
                            z8 = false;
                        }
                        if (qjaVar.e0 != z4) {
                            qjaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                qjaVar.f0 = f;
                            }
                            qjaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = vc9Var.a;
                g1a g1aVar = (g1a) this.d;
                ArrayList arrayList2 = g1aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    d1a d1aVar = (d1a) arrayList2.get(i);
                    f1a f1aVar = (f1a) view5;
                    k99 k99Var = f1aVar.d;
                    if (k99Var != null && k99Var.equals(d1aVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = d1aVar.a.g();
                        tL_reactionCount.count = d1aVar.b;
                        g1a g1aVar2 = f1aVar.s;
                        e1a e1aVar2 = new e1a(f1aVar, g1aVar2.a, f1aVar, tL_reactionCount, g1aVar2.c);
                        f1aVar.a = e1aVar2;
                        e1aVar2.E.d(gl.M(29.0f), gl.M(100.0f));
                        e1aVar = f1aVar.a;
                        e1aVar.p = true;
                        e1aVar.R = true;
                    } else {
                        e1aVar = f1aVar.a;
                        e1aVar.v = d1aVar.b;
                    }
                    f1aVar.d = d1aVar.a;
                    if (!z7) {
                        e1aVar.e = e1aVar.z;
                    }
                    e1aVar.z = gl.M(44.33f);
                    f1aVar.a.t = !TextUtils.isEmpty(d1aVar.c);
                    e1a e1aVar3 = f1aVar.a;
                    boolean z11 = e1aVar3.t;
                    gn gnVar = e1aVar3.F;
                    if (z11) {
                        gnVar.t(yw3.m(d1aVar.c, gnVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (gnVar != null) {
                        gnVar.t("", !z7, true);
                    }
                    f1aVar.a.getClass();
                    f1aVar.a.E.c(d1aVar.b, !z7);
                    e1a e1aVar4 = f1aVar.a;
                    if (e1aVar4.E != null && (e1aVar4.v > 0 || e1aVar4.t)) {
                        float f4 = e1aVar4.z;
                        int ceil = (int) Math.ceil(hz2Var.m);
                        if (f1aVar.a.t) {
                            f = 4.0f;
                        }
                        e1a e1aVar5 = f1aVar.a;
                        e1aVar4.z = (int) (gl.M(f) + ceil + e1aVar5.F.d + f4);
                        e1aVar4 = e1aVar5;
                    }
                    if (z7) {
                        e1aVar4.e = e1aVar4.z;
                    }
                    e1aVar4.A = gl.M(28.0f);
                    e1a e1aVar6 = f1aVar.a;
                    e1aVar6.o = f1aVar.e;
                    if (f1aVar.r) {
                        e1aVar6.a();
                    }
                    if (!z7) {
                        f1aVar.requestLayout();
                    }
                    f1a f1aVar2 = (f1a) view5;
                    if (d1aVar.a.h != g1aVar.h) {
                        z8 = false;
                    }
                    f1aVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((tza) this.d).J2;
                ay0 ay0Var = (ay0) vc9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (ay0Var.a != i10) {
                    ay0Var.a = i10;
                    ay0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                l5c l5cVar = (l5c) vc9Var.a;
                k5c k5cVar = (k5c) ((n5c) this.d).U.get(i);
                n5c n5cVar = l5cVar.s;
                ne0 ne0Var = l5cVar.a;
                k5c k5cVar2 = l5cVar.e;
                if (k5cVar2 == null || k5cVar2.a != k5cVar.a || !Objects.equals(k5cVar2.b, k5cVar.b)) {
                    z8 = false;
                }
                if (n5cVar.a0 >= 1.0f && n5cVar.k0 == null) {
                    l5cVar.setScaleX(1.0f);
                    l5cVar.setScaleY(1.0f);
                    l5cVar.setAlpha(1.0f);
                }
                l5cVar.e = k5cVar;
                if (!z8) {
                    ne0Var.setAnimatedEmojiDrawable(null);
                    l5cVar.h = null;
                    l5cVar.n = 0;
                    if (k5cVar.a != 0) {
                        l5cVar.f = null;
                        ne0Var.setVisibility(0);
                        vl vlVar = new vl(3, n5cVar.a, k5cVar.a);
                        l5cVar.h = vlVar;
                        ne0Var.setAnimatedEmojiDrawable(vlVar);
                    } else {
                        if (k5cVar.b.booleanValue()) {
                            i2 = 2131743638;
                        } else {
                            i2 = 2131743637;
                        }
                        l5cVar.f = ue6.M0(i2, null);
                        ne0Var.setVisibility(8);
                    }
                    l5cVar.setContentDescription(l5cVar.f);
                }
                l5cVar.a(z8);
                l5cVar.requestLayout();
                l5cVar.invalidate();
                return;
            default:
                ((k1d) vc9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        li5 li5Var;
        int intValue;
        int i8;
        wp8 wp8Var;
        qrb qrbVar;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new vc9(((by0) obj).O1);
            case 1:
                ig3 ig3Var = (ig3) obj;
                if (i == 0) {
                    linearLayout = ig3Var.U1;
                } else if (i == 2) {
                    View view2 = ig3Var.V1;
                    hc9 hc9Var = new hc9(-1, -2);
                    int i11 = ig3Var.s0;
                    ((ViewGroup.MarginLayoutParams) hc9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) hc9Var).rightMargin = i11;
                    view2.setLayoutParams(hc9Var);
                    linearLayout = view2;
                } else {
                    iqb iqbVar = new iqb(viewGroup.getContext());
                    iqbVar.setFixedSize(12);
                    int i12 = zsb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(zsb.w0(null, i12, false));
                    xtb.x(iqbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    co2 co2Var = new co2(colorDrawable, zsb.W0(viewGroup.getContext(), 2131231236, zsb.b7));
                    co2Var.x = true;
                    iqbVar.setBackgroundDrawable(co2Var);
                    linearLayout = iqbVar;
                }
                return new vc9(linearLayout);
            case 2:
                sa4 sa4Var = (sa4) obj;
                vsb vsbVar = sa4Var.a;
                if (i == 0) {
                    view = new pa4(sa4Var, sa4Var.getContext());
                } else if (i == 2) {
                    view = new yl4(sa4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = sa4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, rxe.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(gl.o());
                    xtb.X(textView, zsb.G6, vsbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, rxe.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    xtb.X(textView2, zsb.y6, vsbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, rxe.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return rw6.h(view, view, -1, -2);
            case 3:
                pj4 pj4Var = new pj4(viewGroup.getContext(), ((sj4) obj).o2);
                ?? vc9Var = new vc9(pj4Var);
                vc9Var.v = pj4Var;
                pj4Var.setLayoutParams(new hc9(-2, gl.M(30.0f)));
                return vc9Var;
            case 4:
                i97 i97Var = new i97(viewGroup.getContext());
                i97Var.setLayoutParams(new hc9(-1, gl.M(50.0f)));
                return new vc9(i97Var);
            case 5:
                vsb vsbVar2 = ((eu7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            li5 li5Var2 = new li5(context2, vsbVar2);
                            xtb.h(zsb.d6, vsbVar2, li5Var2);
                            li5Var = li5Var2;
                        } else {
                            li5Var = new lha(context2, (jm9) null);
                        }
                    } else {
                        j33 j33Var = new j33(70, vsbVar2, context2);
                        j33Var.d = (byte) 61;
                        xtb.h(zsb.d6, vsbVar2, j33Var);
                        li5Var = j33Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(gl.M(20.0f));
                    xtb.O(radioButton, zsb.g7, zsb.h7, vsbVar2);
                    boolean z = ue6.a0;
                    if (z) {
                        i2 = 5;
                    } else {
                        i2 = 3;
                    }
                    int i14 = i2 | 16;
                    if (z) {
                        i3 = 0;
                    } else {
                        i3 = 20;
                    }
                    float f = i3;
                    if (!z) {
                        i9 = 0;
                    }
                    frameLayout3.addView(radioButton, rxe.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    qh2 qh2Var = new qh2(24, vsbVar2, context2);
                    frameLayout3.c = qh2Var;
                    int i15 = zsb.d6;
                    qh2Var.b(-1, i15, zsb.k7);
                    qh2Var.setDrawUnchecked(false);
                    qh2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = ue6.a0;
                    if (z2) {
                        i4 = 5;
                    } else {
                        i4 = 3;
                    }
                    int i16 = i4 | 16;
                    int i17 = 18;
                    if (z2) {
                        i5 = 0;
                    } else {
                        i5 = 18;
                    }
                    float f2 = i5;
                    if (!z2) {
                        i17 = 0;
                    }
                    frameLayout3.addView(qh2Var, rxe.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    qh2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    xtb.X(textView3, zsb.G6, vsbVar2);
                    vo8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (ue6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = ue6.a0;
                    if (z3) {
                        i10 = 5;
                    }
                    int i18 = i10 | 16;
                    if (z3) {
                        i7 = 23;
                    } else {
                        i7 = 61;
                    }
                    float f3 = i7;
                    if (!z3) {
                        i13 = 23;
                    }
                    frameLayout3.addView(textView3, rxe.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    xtb.h(i15, vsbVar2, frameLayout3);
                    li5Var = frameLayout3;
                }
                return rw6.h(li5Var, li5Var, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                xp8 xp8Var = (xp8) obj;
                View X0 = xp8Var.X0(context3, i);
                if (X0 != null) {
                    return rw6.h(X0, X0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    wp8Var = new wp8(this, context3, xp8Var.H0);
                                } else {
                                    hqb hqbVar = new hqb(context3, xp8Var.H0);
                                    hqbVar.setBackground(true);
                                    String M0 = ue6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = zsb.Xc;
                                    hqbVar.setText(gl.H2(gl.O2(M0, i19, 0, new Runnable(this) {
                                        public final zx0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            zx0 zx0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    y01.u(((xp8) zx0Var.d).k2.getParentActivity(), ue6.M0(2131743841, null));
                                                    return;
                                                default:
                                                    y01.u(((xp8) zx0Var.d).k2.getParentActivity(), ue6.M0(2131746502, null));
                                                    return;
                                            }
                                        }
                                    }, null), gl.O2(ue6.M0(2131749444, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
                                        public final zx0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            zx0 zx0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    y01.u(((xp8) zx0Var.d).k2.getParentActivity(), ue6.M0(2131743841, null));
                                                    return;
                                                default:
                                                    y01.u(((xp8) zx0Var.d).k2.getParentActivity(), ue6.M0(2131746502, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    wp8Var = hqbVar;
                                }
                            } else {
                                wp8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            wp8Var = new u72(context3, (byte) 20);
                        }
                    } else {
                        int i20 = zsb.a7;
                        lha lhaVar = new lha(context3, zsb.v0(i20, xp8Var.H0), 0);
                        xtb.h(i20, xp8Var.H0, lhaVar);
                        wp8Var = lhaVar;
                    }
                } else {
                    ntb ntbVar = new ntb((byte) 10, context3, this);
                    xp8Var.j2 = ntbVar;
                    ntbVar.setOrientation(1);
                    View view3 = xp8Var.s2;
                    if (view3 == null) {
                        xp8Var.i2 = new oa4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = zsb.Dk;
                        canvas.drawColor(yn2.f(0.5f, zsb.v0(i21, xp8Var.H0), zsb.v0(zsb.h5, xp8Var.H0)));
                        xp8Var.i2.setBackgroundBitmap(createBitmap);
                        wu4 wu4Var = xp8Var.i2.b;
                        wu4Var.z = i21;
                        wu4Var.A = zsb.Ck;
                        wu4Var.b();
                        ntbVar.addView(xp8Var.i2, rxe.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) xp8Var.s2.getParent()).removeView(xp8Var.s2);
                        }
                        xp8Var.U0(ntbVar);
                    }
                    if (xp8Var.E2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        xp8Var.E2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = xp8Var.l2;
                        if (num == null) {
                            intValue = zsb.v0(zsb.v6, xp8Var.H0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        xp8Var.F2 = new t96[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            xp8Var.F2[i22] = new n21(context3, xp8Var.H0, (byte) 5);
                            t96 t96Var = xp8Var.F2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            t96Var.setVisibility(i8);
                            xp8Var.F2[i22].setTextSize(1, 16.0f);
                            xp8Var.F2[i22].setTypeface(gl.o());
                            xp8Var.F2[i22].setGravity(1);
                            xtb.X(xp8Var.F2[i22], zsb.G6, xp8Var.H0);
                            xtb.G(xp8Var.F2[i22], zsb.J6, xp8Var.H0);
                            xp8Var.E2.addView(xp8Var.F2[i22], rxe.c(-2.0f, -1));
                        }
                    }
                    if (xp8Var.E2.getParent() != null) {
                        ((ViewGroup) xp8Var.E2.getParent()).removeView(xp8Var.E2);
                    }
                    ntbVar.addView(xp8Var.E2, rxe.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (xp8Var.G2 == null) {
                        t96 t96Var2 = new t96(xp8Var.getContext(), xp8Var.H0);
                        xp8Var.G2 = t96Var2;
                        t96Var2.setTextSize(1, 14.0f);
                        xp8Var.G2.setGravity(1);
                        xtb.X(xp8Var.G2, zsb.G6, xp8Var.H0);
                        xtb.G(xp8Var.G2, zsb.J6, xp8Var.H0);
                    }
                    if (xp8Var.G2.getParent() != null) {
                        ((ViewGroup) xp8Var.G2.getParent()).removeView(xp8Var.G2);
                    }
                    ntbVar.addView(xp8Var.G2, rxe.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    xp8Var.Z0(false);
                    xp8Var.h2 = new ub(context3, (byte) 5);
                    f56 f56Var = new f56((byte) 14, context3, this);
                    f56Var.setClipChildren(false);
                    f56Var.addView(xp8Var.h2);
                    f56Var.addView(ntbVar);
                    oa4 oa4Var = xp8Var.i2;
                    wp8Var = f56Var;
                    if (oa4Var != null) {
                        oa4Var.setStarParticlesView(xp8Var.h2);
                        wp8Var = f56Var;
                    }
                }
                wp8Var.setLayoutParams(new hc9(-1, -2));
                xp8Var.T0(i, wp8Var);
                return new vc9(wp8Var);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    qrbVar = new li5(context4);
                } else if (i == 1) {
                    qrbVar = new wpb(context4);
                } else if (i == 2) {
                    qrb qrbVar2 = new qrb(context4);
                    qrbVar2.setCanDisable(true);
                    qrbVar = qrbVar2;
                } else {
                    qrbVar = new iqb(context4);
                }
                qrbVar.setLayoutParams(new hc9(-1, -2));
                return new vc9(qrbVar);
            case 8:
                if (i == 0) {
                    frameLayout = new m85(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context5);
                    uja ujaVar = new uja(2, null, context5);
                    frameLayout5.a = ujaVar;
                    ujaVar.r.setVisibility(8);
                    frameLayout5.addView(ujaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new qja(viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new hc9(-1, -2));
                return new vc9(frameLayout);
            case 9:
                g1a g1aVar = (g1a) obj;
                return new vc9(new f1a(g1aVar, g1aVar.getContext()));
            case 10:
                ?? view4 = new View(((tza) obj).getContext());
                view4.a = 0;
                return new vc9(view4);
            case 11:
                l5c l5cVar = new l5c((n5c) obj, viewGroup.getContext());
                l5cVar.setLayoutParams(new hc9(-2, -1));
                return new vc9(l5cVar);
            default:
                p1d p1dVar = (p1d) obj;
                return new vc9(new k1d(p1dVar.F, p1dVar.c));
        }
    }

    @Override
    public final void y(vc9 vc9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                g1a g1aVar = (g1a) this.d;
                ArrayList arrayList = g1aVar.r;
                int b = vc9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    f1a f1aVar = (f1a) vc9Var.a;
                    if (((d1a) arrayList.get(b)).a.h == g1aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    f1aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public zx0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(vc9 vc9Var, int i) {
    }

    private final void G(vc9 vc9Var, int i) {
    }
}
