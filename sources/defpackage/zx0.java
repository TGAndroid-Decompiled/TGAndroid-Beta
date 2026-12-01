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
public final class zx0 extends sb9 {
    public final byte c;
    public final Object d;

    public zx0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = yc9Var.f;
                if (i != 0 && i != 2) {
                    return false;
                }
                return true;
            case 6:
                if (yc9Var.f != 1) {
                    return false;
                }
                return true;
            case 7:
                int b = yc9Var.b();
                if (b != 1 && b != 2 && b != 3 && b != 4 && b != 7) {
                    return false;
                }
                return true;
            case 8:
                int i2 = yc9Var.f;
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

    public final a87 E(int i) {
        t0a t0aVar = (t0a) this.d;
        int i2 = t0aVar.w;
        if (i >= i2 && i < t0aVar.x) {
            return (a87) t0aVar.e.get(i - i2);
        }
        int i3 = t0aVar.E;
        if (i >= i3 && i < t0aVar.F) {
            return (a87) t0aVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((wza) this.d).J2;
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
                return ((ta4) obj).d.size();
            case 3:
                return ((sj4) obj).f3.size();
            case 4:
                return ((k97) obj).c.size();
            case 5:
                return ((hu7) obj).h;
            case 6:
                return ((aq8) obj).W1;
            case 7:
                return 6;
            case 8:
                return ((t0a) obj).r;
            case 9:
                return ((j1a) obj).r.size();
            case 10:
                return ((wza) obj).J2.length;
            case 11:
                return ((q5c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        fu7 fu7Var;
        switch (this.c) {
            case 5:
                hu7 hu7Var = (hu7) this.d;
                int i2 = hu7Var.E;
                if (i >= i2 && i < hu7Var.F) {
                    fu7Var = (fu7) hu7Var.b.get(i - i2);
                } else {
                    int i3 = hu7Var.n;
                    if (i >= i3 && i < hu7Var.r) {
                        fu7Var = (fu7) hu7Var.a.get(i - i3);
                    } else {
                        fu7Var = null;
                    }
                }
                if (fu7Var != null) {
                    return fu7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == hu7Var.y) {
                    return 2L;
                }
                if (i == hu7Var.s) {
                    return 3L;
                }
                if (i == hu7Var.w) {
                    return 4L;
                }
                if (i == hu7Var.x) {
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
                return ((ra4) ((ta4) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                hu7 hu7Var = (hu7) obj;
                if (i < hu7Var.E || i >= hu7Var.F) {
                    if (i == 0 || i == hu7Var.y) {
                        return 1;
                    }
                    if (i == hu7Var.s) {
                        return 2;
                    }
                    if (i == hu7Var.w || i == hu7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                aq8 aq8Var = (aq8) obj;
                if (i != aq8Var.X1) {
                    if (i >= aq8Var.Y1 && i < aq8Var.Z1) {
                        return aq8Var.V0();
                    }
                    if (i >= aq8Var.a2 && i < aq8Var.b2) {
                        return 1;
                    }
                    if (i == aq8Var.c2) {
                        return 2;
                    }
                    if (i == aq8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == aq8Var.e2) {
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
                t0a t0aVar = (t0a) obj;
                if (i == t0aVar.s || i == t0aVar.y) {
                    return 0;
                }
                a87 E = E(i);
                if (E != null && E.I3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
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
        h1a h1aVar;
        hz2 hz2Var;
        int i2;
        float f = 0.0f;
        fu7 fu7Var = null;
        boolean z8 = true;
        switch (this.c) {
            case 0:
            case 1:
                return;
            case 2:
                ta4 ta4Var = (ta4) this.d;
                ArrayList arrayList = ta4Var.d;
                if (((ra4) arrayList.get(i)).a == 1) {
                    sa4 sa4Var = (sa4) yc9Var.a;
                    sa4Var.c.setColorFilter(new PorterDuffColorFilter(ta4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    sa4Var.c.setImageDrawable(ta4Var.getContext().getDrawable(((ra4) arrayList.get(i)).b));
                    sa4Var.a.setText(((ra4) arrayList.get(i)).c);
                    sa4Var.b.setText(((ra4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((rj4) yc9Var).v.setData((qj4) ((sj4) this.d).f3.get(i));
                return;
            case 4:
                k97 k97Var = (k97) this.d;
                ((j97) yc9Var.a).a((TLObject) k97Var.c.get(i), ((Integer) k97Var.b.get(i)).intValue(), false);
                return;
            case 5:
                hu7 hu7Var = (hu7) this.d;
                ysb ysbVar = hu7Var.f;
                int i3 = yc9Var.f;
                View view = yc9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            j33 j33Var = (j33) view;
                            Drawable drawable = j33Var.getContext().getResources().getDrawable(2131232578);
                            Drawable drawable2 = j33Var.getContext().getResources().getDrawable(2131232579);
                            int i4 = ctb.N6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            aub.x(j33Var, drawable, i4, ysbVar, mode);
                            aub.x(j33Var, drawable2, ctb.k7, ysbVar, mode);
                            co2 co2Var = new co2(drawable, drawable2);
                            j33Var.a.l(ve6.M0(2131743450, null), false);
                            j33Var.b.setImageDrawable(co2Var);
                            j33Var.c = false;
                            return;
                        }
                        return;
                    }
                    mi5 mi5Var = (mi5) view;
                    if (i == 0) {
                        mi5Var.setText(ve6.M0(2131743856, null));
                        return;
                    } else if (i == hu7Var.y) {
                        mi5Var.setText(ve6.M0(2131743934, null));
                        return;
                    } else {
                        return;
                    }
                }
                gu7 gu7Var = (gu7) view;
                int i5 = hu7Var.E;
                if (i >= i5 && i < hu7Var.F) {
                    fu7Var = (fu7) hu7Var.b.get(i - i5);
                }
                int i6 = hu7Var.n;
                if (i >= i6 && i < hu7Var.r) {
                    fu7Var = (fu7) hu7Var.a.get(i - i6);
                }
                if (fu7Var != null) {
                    if (gu7Var.e == fu7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (fu7Var == hu7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (hu7Var.J.get(fu7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    gu7Var.e = fu7Var;
                    gu7Var.a.setText(fu7Var.f);
                    if (i == hu7Var.F - 1) {
                        z8 = false;
                    }
                    gu7Var.d = z8;
                    gu7Var.b.a(z2, z);
                    gu7Var.c.a(z3, z);
                    return;
                }
                return;
            case 6:
                View view2 = yc9Var.a;
                aq8 aq8Var = (aq8) this.d;
                int i7 = aq8Var.a2;
                if (i >= i7 && i < aq8Var.b2) {
                    op8 op8Var = (op8) view2;
                    jq8 jq8Var = (jq8) aq8Var.O1.get(i - i7);
                    if (i == aq8Var.b2 - 1) {
                        z8 = false;
                    }
                    op8Var.a(jq8Var, z8);
                    return;
                } else if (i >= aq8Var.Y1 && i < aq8Var.Z1) {
                    aq8Var.W0(view2);
                    return;
                } else {
                    return;
                }
            case 7:
                int i8 = yc9Var.f;
                if (i8 == 0) {
                    mi5 mi5Var2 = (mi5) yc9Var.a;
                    if (i == 0) {
                        M03 = ve6.M0(2131745707, null);
                    } else {
                        M03 = ve6.M0(2131745711, null);
                    }
                    mi5Var2.setText(M03);
                    return;
                }
                View view3 = yc9Var.a;
                if (i8 == 1) {
                    String M06 = ve6.M0(2131745710, null);
                    tm0 tm0Var = knd.h;
                    tm0Var.a();
                    ((zpb) view3).f(M06, tm0Var.e, false);
                    return;
                } else if (i8 == 2) {
                    trb trbVar = (trb) view3;
                    if (i == 1) {
                        trbVar.c(ve6.M0(2131745705, null), mm9.k(new StringBuilder(), ((au9) knd.d.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M07 = ve6.M0(2131745715, null);
                        wt9 wt9Var = (wt9) knd.e.a();
                        if (wt9Var == wt9.a) {
                            M02 = ve6.M0(2131745714, null);
                        } else if (wt9Var == wt9.b) {
                            M02 = ve6.M0(2131745712, null);
                        } else {
                            M02 = ve6.M0(2131745713, null);
                        }
                        trbVar.c(M07, M02, false, true);
                        return;
                    } else if (i == 3) {
                        trbVar.c(ve6.M0(2131745708, null), mm9.k(new StringBuilder(), ((xt9) knd.f.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        trbVar.c(ve6.M0(2131745716, null), du9.a0(knd.g.a()), false, false);
                        return;
                    }
                } else {
                    lqb lqbVar = (lqb) view3;
                    if (i == 5) {
                        M0 = ve6.M0(2131745706, null);
                    } else {
                        M0 = ve6.M0(2131745709, null);
                    }
                    lqbVar.setText(M0);
                    return;
                }
            case 8:
                t0a t0aVar = (t0a) this.d;
                si4 si4Var = t0aVar.K;
                int i9 = yc9Var.f;
                View view4 = yc9Var.a;
                if (i9 == 0) {
                    n85 n85Var = (n85) view4;
                    if (i == t0aVar.s) {
                        String M08 = ve6.M0(2131751301, null);
                        boolean equals = n85Var.getText().equals(M08);
                        boolean z9 = t0aVar.I;
                        if (equals) {
                            if (z9) {
                                M05 = ve6.M0(2131747152, null);
                            } else {
                                M05 = ve6.M0(2131745772, null);
                            }
                            boolean z10 = t0aVar.I;
                            ri riVar = n85Var.b;
                            riVar.c(M05, true, z10);
                            riVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M04 = ve6.M0(2131747152, null);
                        } else {
                            M04 = ve6.M0(2131745772, null);
                        }
                        n85Var.b(M08, M04, new s0a(this));
                        return;
                    } else if (i == t0aVar.y) {
                        n85Var.b(ve6.M0(2131746081, null), ve6.M0(2131745215, null), new gs8(this, (byte) 15));
                        return;
                    } else {
                        return;
                    }
                }
                a87 E = E(i);
                if (E != null) {
                    if (t0aVar.J.j0() && i >= t0aVar.w && i < t0aVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        q0a q0aVar = (q0a) view4;
                        aub.h(ctb.d6, null, q0aVar);
                        xja xjaVar = q0aVar.a;
                        if (xjaVar.getMessage() == null) {
                            e12 = 0;
                        } else {
                            e12 = xjaVar.getMessage().e1();
                        }
                        xjaVar.c(E, true);
                        int e13 = xjaVar.getMessage().e1();
                        si4Var.a = a87.B0(xjaVar.getMessage().k);
                        si4Var.b = e13;
                        boolean f2 = t0aVar.J.f(si4Var);
                        if (e12 == E.e1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        xjaVar.b(f2, z6);
                        if (e12 != E.e1()) {
                            z8 = false;
                        }
                        if (xjaVar.P != z4) {
                            xjaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                xjaVar.Q = f;
                            }
                            xjaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        tja tjaVar = (tja) view4;
                        if (tjaVar.getMessage() == null) {
                            e1 = 0;
                        } else {
                            e1 = tjaVar.getMessage().e1();
                        }
                        tjaVar.f(E, true);
                        int e14 = tjaVar.getMessage().e1();
                        si4Var.a = a87.B0(tjaVar.getMessage().k);
                        si4Var.b = e14;
                        boolean f3 = t0aVar.J.f(si4Var);
                        if (e1 == E.e1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        tjaVar.e(f3, z5);
                        if (e1 != E.e1()) {
                            z8 = false;
                        }
                        if (tjaVar.e0 != z4) {
                            tjaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                tjaVar.f0 = f;
                            }
                            tjaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = yc9Var.a;
                j1a j1aVar = (j1a) this.d;
                ArrayList arrayList2 = j1aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    g1a g1aVar = (g1a) arrayList2.get(i);
                    i1a i1aVar = (i1a) view5;
                    m99 m99Var = i1aVar.d;
                    if (m99Var != null && m99Var.equals(g1aVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = g1aVar.a.g();
                        tL_reactionCount.count = g1aVar.b;
                        j1a j1aVar2 = i1aVar.s;
                        h1a h1aVar2 = new h1a(i1aVar, j1aVar2.a, i1aVar, tL_reactionCount, j1aVar2.c);
                        i1aVar.a = h1aVar2;
                        h1aVar2.E.d(gl.M(29.0f), gl.M(100.0f));
                        h1aVar = i1aVar.a;
                        h1aVar.p = true;
                        h1aVar.R = true;
                    } else {
                        h1aVar = i1aVar.a;
                        h1aVar.v = g1aVar.b;
                    }
                    i1aVar.d = g1aVar.a;
                    if (!z7) {
                        h1aVar.e = h1aVar.z;
                    }
                    h1aVar.z = gl.M(44.33f);
                    i1aVar.a.t = !TextUtils.isEmpty(g1aVar.c);
                    h1a h1aVar3 = i1aVar.a;
                    boolean z11 = h1aVar3.t;
                    gn gnVar = h1aVar3.F;
                    if (z11) {
                        gnVar.t(zw3.m(g1aVar.c, gnVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (gnVar != null) {
                        gnVar.t("", !z7, true);
                    }
                    i1aVar.a.getClass();
                    i1aVar.a.E.c(g1aVar.b, !z7);
                    h1a h1aVar4 = i1aVar.a;
                    if (h1aVar4.E != null && (h1aVar4.v > 0 || h1aVar4.t)) {
                        float f4 = h1aVar4.z;
                        int ceil = (int) Math.ceil(hz2Var.m);
                        if (i1aVar.a.t) {
                            f = 4.0f;
                        }
                        h1a h1aVar5 = i1aVar.a;
                        h1aVar4.z = (int) (gl.M(f) + ceil + h1aVar5.F.d + f4);
                        h1aVar4 = h1aVar5;
                    }
                    if (z7) {
                        h1aVar4.e = h1aVar4.z;
                    }
                    h1aVar4.A = gl.M(28.0f);
                    h1a h1aVar6 = i1aVar.a;
                    h1aVar6.o = i1aVar.e;
                    if (i1aVar.r) {
                        h1aVar6.a();
                    }
                    if (!z7) {
                        i1aVar.requestLayout();
                    }
                    i1a i1aVar2 = (i1a) view5;
                    if (g1aVar.a.h != j1aVar.h) {
                        z8 = false;
                    }
                    i1aVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((wza) this.d).J2;
                ay0 ay0Var = (ay0) yc9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (ay0Var.a != i10) {
                    ay0Var.a = i10;
                    ay0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                o5c o5cVar = (o5c) yc9Var.a;
                n5c n5cVar = (n5c) ((q5c) this.d).U.get(i);
                q5c q5cVar = o5cVar.s;
                ne0 ne0Var = o5cVar.a;
                n5c n5cVar2 = o5cVar.e;
                if (n5cVar2 == null || n5cVar2.a != n5cVar.a || !Objects.equals(n5cVar2.b, n5cVar.b)) {
                    z8 = false;
                }
                if (q5cVar.a0 >= 1.0f && q5cVar.k0 == null) {
                    o5cVar.setScaleX(1.0f);
                    o5cVar.setScaleY(1.0f);
                    o5cVar.setAlpha(1.0f);
                }
                o5cVar.e = n5cVar;
                if (!z8) {
                    ne0Var.setAnimatedEmojiDrawable(null);
                    o5cVar.h = null;
                    o5cVar.n = 0;
                    if (n5cVar.a != 0) {
                        o5cVar.f = null;
                        ne0Var.setVisibility(0);
                        vl vlVar = new vl(3, q5cVar.a, n5cVar.a);
                        o5cVar.h = vlVar;
                        ne0Var.setAnimatedEmojiDrawable(vlVar);
                    } else {
                        if (n5cVar.b.booleanValue()) {
                            i2 = 2131743638;
                        } else {
                            i2 = 2131743637;
                        }
                        o5cVar.f = ve6.M0(i2, null);
                        ne0Var.setVisibility(8);
                    }
                    o5cVar.setContentDescription(o5cVar.f);
                }
                o5cVar.a(z8);
                o5cVar.requestLayout();
                o5cVar.invalidate();
                return;
            default:
                ((n1d) yc9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        mi5 mi5Var;
        int intValue;
        int i8;
        zp8 zp8Var;
        trb trbVar;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new yc9(((by0) obj).O1);
            case 1:
                ig3 ig3Var = (ig3) obj;
                if (i == 0) {
                    linearLayout = ig3Var.U1;
                } else if (i == 2) {
                    View view2 = ig3Var.V1;
                    kc9 kc9Var = new kc9(-1, -2);
                    int i11 = ig3Var.s0;
                    ((ViewGroup.MarginLayoutParams) kc9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) kc9Var).rightMargin = i11;
                    view2.setLayoutParams(kc9Var);
                    linearLayout = view2;
                } else {
                    lqb lqbVar = new lqb(viewGroup.getContext());
                    lqbVar.setFixedSize(12);
                    int i12 = ctb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(ctb.w0(null, i12, false));
                    aub.x(lqbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    co2 co2Var = new co2(colorDrawable, ctb.W0(viewGroup.getContext(), 2131231236, ctb.b7));
                    co2Var.x = true;
                    lqbVar.setBackgroundDrawable(co2Var);
                    linearLayout = lqbVar;
                }
                return new yc9(linearLayout);
            case 2:
                ta4 ta4Var = (ta4) obj;
                ysb ysbVar = ta4Var.a;
                if (i == 0) {
                    view = new qa4(ta4Var, ta4Var.getContext());
                } else if (i == 2) {
                    view = new zl4(ta4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = ta4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, uxe.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(gl.o());
                    aub.X(textView, ctb.G6, ysbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, uxe.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    aub.X(textView2, ctb.y6, ysbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, uxe.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return sw6.h(view, view, -1, -2);
            case 3:
                pj4 pj4Var = new pj4(viewGroup.getContext(), ((sj4) obj).o2);
                ?? yc9Var = new yc9(pj4Var);
                yc9Var.v = pj4Var;
                pj4Var.setLayoutParams(new kc9(-2, gl.M(30.0f)));
                return yc9Var;
            case 4:
                j97 j97Var = new j97(viewGroup.getContext());
                j97Var.setLayoutParams(new kc9(-1, gl.M(50.0f)));
                return new yc9(j97Var);
            case 5:
                ysb ysbVar2 = ((hu7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            mi5 mi5Var2 = new mi5(context2, ysbVar2);
                            aub.h(ctb.d6, ysbVar2, mi5Var2);
                            mi5Var = mi5Var2;
                        } else {
                            mi5Var = new oha(context2, (mm9) null);
                        }
                    } else {
                        j33 j33Var = new j33(70, ysbVar2, context2);
                        j33Var.d = (byte) 61;
                        aub.h(ctb.d6, ysbVar2, j33Var);
                        mi5Var = j33Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(gl.M(20.0f));
                    aub.O(radioButton, ctb.g7, ctb.h7, ysbVar2);
                    boolean z = ve6.a0;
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
                    frameLayout3.addView(radioButton, uxe.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    qh2 qh2Var = new qh2(24, ysbVar2, context2);
                    frameLayout3.c = qh2Var;
                    int i15 = ctb.d6;
                    qh2Var.b(-1, i15, ctb.k7);
                    qh2Var.setDrawUnchecked(false);
                    qh2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = ve6.a0;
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
                    frameLayout3.addView(qh2Var, uxe.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    qh2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    aub.X(textView3, ctb.G6, ysbVar2);
                    yo8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (ve6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = ve6.a0;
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
                    frameLayout3.addView(textView3, uxe.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    aub.h(i15, ysbVar2, frameLayout3);
                    mi5Var = frameLayout3;
                }
                return sw6.h(mi5Var, mi5Var, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                aq8 aq8Var = (aq8) obj;
                View X0 = aq8Var.X0(context3, i);
                if (X0 != null) {
                    return sw6.h(X0, X0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    zp8Var = new zp8(this, context3, aq8Var.H0);
                                } else {
                                    kqb kqbVar = new kqb(context3, aq8Var.H0);
                                    kqbVar.setBackground(true);
                                    String M0 = ve6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = ctb.Xc;
                                    kqbVar.setText(gl.H2(gl.O2(M0, i19, 0, new Runnable(this) {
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
                                                    y01.u(((aq8) zx0Var.d).k2.getParentActivity(), ve6.M0(2131743841, null));
                                                    return;
                                                default:
                                                    y01.u(((aq8) zx0Var.d).k2.getParentActivity(), ve6.M0(2131746502, null));
                                                    return;
                                            }
                                        }
                                    }, null), gl.O2(ve6.M0(2131749444, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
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
                                                    y01.u(((aq8) zx0Var.d).k2.getParentActivity(), ve6.M0(2131743841, null));
                                                    return;
                                                default:
                                                    y01.u(((aq8) zx0Var.d).k2.getParentActivity(), ve6.M0(2131746502, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    zp8Var = kqbVar;
                                }
                            } else {
                                zp8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            zp8Var = new u72(context3, (byte) 20);
                        }
                    } else {
                        int i20 = ctb.a7;
                        oha ohaVar = new oha(context3, ctb.v0(i20, aq8Var.H0), 0);
                        aub.h(i20, aq8Var.H0, ohaVar);
                        zp8Var = ohaVar;
                    }
                } else {
                    qtb qtbVar = new qtb((byte) 10, context3, this);
                    aq8Var.j2 = qtbVar;
                    qtbVar.setOrientation(1);
                    View view3 = aq8Var.s2;
                    if (view3 == null) {
                        aq8Var.i2 = new pa4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = ctb.Dk;
                        canvas.drawColor(yn2.f(0.5f, ctb.v0(i21, aq8Var.H0), ctb.v0(ctb.h5, aq8Var.H0)));
                        aq8Var.i2.setBackgroundBitmap(createBitmap);
                        xu4 xu4Var = aq8Var.i2.b;
                        xu4Var.z = i21;
                        xu4Var.A = ctb.Ck;
                        xu4Var.b();
                        qtbVar.addView(aq8Var.i2, uxe.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) aq8Var.s2.getParent()).removeView(aq8Var.s2);
                        }
                        aq8Var.U0(qtbVar);
                    }
                    if (aq8Var.E2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        aq8Var.E2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = aq8Var.l2;
                        if (num == null) {
                            intValue = ctb.v0(ctb.v6, aq8Var.H0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        aq8Var.F2 = new t96[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            aq8Var.F2[i22] = new n21(context3, aq8Var.H0, (byte) 5);
                            t96 t96Var = aq8Var.F2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            t96Var.setVisibility(i8);
                            aq8Var.F2[i22].setTextSize(1, 16.0f);
                            aq8Var.F2[i22].setTypeface(gl.o());
                            aq8Var.F2[i22].setGravity(1);
                            aub.X(aq8Var.F2[i22], ctb.G6, aq8Var.H0);
                            aub.G(aq8Var.F2[i22], ctb.J6, aq8Var.H0);
                            aq8Var.E2.addView(aq8Var.F2[i22], uxe.c(-2.0f, -1));
                        }
                    }
                    if (aq8Var.E2.getParent() != null) {
                        ((ViewGroup) aq8Var.E2.getParent()).removeView(aq8Var.E2);
                    }
                    qtbVar.addView(aq8Var.E2, uxe.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (aq8Var.G2 == null) {
                        t96 t96Var2 = new t96(aq8Var.getContext(), aq8Var.H0);
                        aq8Var.G2 = t96Var2;
                        t96Var2.setTextSize(1, 14.0f);
                        aq8Var.G2.setGravity(1);
                        aub.X(aq8Var.G2, ctb.G6, aq8Var.H0);
                        aub.G(aq8Var.G2, ctb.J6, aq8Var.H0);
                    }
                    if (aq8Var.G2.getParent() != null) {
                        ((ViewGroup) aq8Var.G2.getParent()).removeView(aq8Var.G2);
                    }
                    qtbVar.addView(aq8Var.G2, uxe.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    aq8Var.Z0(false);
                    aq8Var.h2 = new ub(context3, (byte) 5);
                    g56 g56Var = new g56((byte) 14, context3, this);
                    g56Var.setClipChildren(false);
                    g56Var.addView(aq8Var.h2);
                    g56Var.addView(qtbVar);
                    pa4 pa4Var = aq8Var.i2;
                    zp8Var = g56Var;
                    if (pa4Var != null) {
                        pa4Var.setStarParticlesView(aq8Var.h2);
                        zp8Var = g56Var;
                    }
                }
                zp8Var.setLayoutParams(new kc9(-1, -2));
                aq8Var.T0(i, zp8Var);
                return new yc9(zp8Var);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    trbVar = new mi5(context4);
                } else if (i == 1) {
                    trbVar = new zpb(context4);
                } else if (i == 2) {
                    trb trbVar2 = new trb(context4);
                    trbVar2.setCanDisable(true);
                    trbVar = trbVar2;
                } else {
                    trbVar = new lqb(context4);
                }
                trbVar.setLayoutParams(new kc9(-1, -2));
                return new yc9(trbVar);
            case 8:
                if (i == 0) {
                    frameLayout = new n85(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context5);
                    xja xjaVar = new xja(2, null, context5);
                    frameLayout5.a = xjaVar;
                    xjaVar.r.setVisibility(8);
                    frameLayout5.addView(xjaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new tja(viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new kc9(-1, -2));
                return new yc9(frameLayout);
            case 9:
                j1a j1aVar = (j1a) obj;
                return new yc9(new i1a(j1aVar, j1aVar.getContext()));
            case 10:
                ?? view4 = new View(((wza) obj).getContext());
                view4.a = 0;
                return new yc9(view4);
            case 11:
                o5c o5cVar = new o5c((q5c) obj, viewGroup.getContext());
                o5cVar.setLayoutParams(new kc9(-2, -1));
                return new yc9(o5cVar);
            default:
                s1d s1dVar = (s1d) obj;
                return new yc9(new n1d(s1dVar.F, s1dVar.c));
        }
    }

    @Override
    public final void y(yc9 yc9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                j1a j1aVar = (j1a) this.d;
                ArrayList arrayList = j1aVar.r;
                int b = yc9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    i1a i1aVar = (i1a) yc9Var.a;
                    if (((g1a) arrayList.get(b)).a.h == j1aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    i1aVar.a(z, false);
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

    private final void F(yc9 yc9Var, int i) {
    }

    private final void G(yc9 yc9Var, int i) {
    }
}
