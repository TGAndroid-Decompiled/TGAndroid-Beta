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
public final class zx0 extends tb9 {
    public final byte c;
    public final Object d;

    public zx0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = zc9Var.f;
                if (i != 0 && i != 2) {
                    return false;
                }
                return true;
            case 6:
                if (zc9Var.f != 1) {
                    return false;
                }
                return true;
            case 7:
                int b = zc9Var.b();
                if (b != 1 && b != 2 && b != 3 && b != 4 && b != 7) {
                    return false;
                }
                return true;
            case 8:
                int i2 = zc9Var.f;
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
        v0a v0aVar = (v0a) this.d;
        int i2 = v0aVar.w;
        if (i >= i2 && i < v0aVar.x) {
            return (z77) v0aVar.e.get(i - i2);
        }
        int i3 = v0aVar.E;
        if (i >= i3 && i < v0aVar.F) {
            return (z77) v0aVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((xza) this.d).J2;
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
                return ((iu7) obj).h;
            case 6:
                return ((bq8) obj).W1;
            case 7:
                return 6;
            case 8:
                return ((v0a) obj).r;
            case 9:
                return ((k1a) obj).r.size();
            case 10:
                return ((xza) obj).J2.length;
            case 11:
                return ((s5c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        gu7 gu7Var;
        switch (this.c) {
            case 5:
                iu7 iu7Var = (iu7) this.d;
                int i2 = iu7Var.E;
                if (i >= i2 && i < iu7Var.F) {
                    gu7Var = (gu7) iu7Var.b.get(i - i2);
                } else {
                    int i3 = iu7Var.n;
                    if (i >= i3 && i < iu7Var.r) {
                        gu7Var = (gu7) iu7Var.a.get(i - i3);
                    } else {
                        gu7Var = null;
                    }
                }
                if (gu7Var != null) {
                    return gu7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == iu7Var.y) {
                    return 2L;
                }
                if (i == iu7Var.s) {
                    return 3L;
                }
                if (i == iu7Var.w) {
                    return 4L;
                }
                if (i == iu7Var.x) {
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
                iu7 iu7Var = (iu7) obj;
                if (i < iu7Var.E || i >= iu7Var.F) {
                    if (i == 0 || i == iu7Var.y) {
                        return 1;
                    }
                    if (i == iu7Var.s) {
                        return 2;
                    }
                    if (i == iu7Var.w || i == iu7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                bq8 bq8Var = (bq8) obj;
                if (i != bq8Var.X1) {
                    if (i >= bq8Var.Y1 && i < bq8Var.Z1) {
                        return bq8Var.V0();
                    }
                    if (i >= bq8Var.a2 && i < bq8Var.b2) {
                        return 1;
                    }
                    if (i == bq8Var.c2) {
                        return 2;
                    }
                    if (i == bq8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == bq8Var.e2) {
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
                v0a v0aVar = (v0a) obj;
                if (i == v0aVar.s || i == v0aVar.y) {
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
    public final void t(zc9 zc9Var, int i) {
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
        i1a i1aVar;
        hz2 hz2Var;
        int i2;
        float f = 0.0f;
        gu7 gu7Var = null;
        boolean z8 = true;
        switch (this.c) {
            case 0:
            case 1:
                return;
            case 2:
                sa4 sa4Var = (sa4) this.d;
                ArrayList arrayList = sa4Var.d;
                if (((qa4) arrayList.get(i)).a == 1) {
                    ra4 ra4Var = (ra4) zc9Var.a;
                    ra4Var.c.setColorFilter(new PorterDuffColorFilter(sa4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    ra4Var.c.setImageDrawable(sa4Var.getContext().getDrawable(((qa4) arrayList.get(i)).b));
                    ra4Var.a.setText(((qa4) arrayList.get(i)).c);
                    ra4Var.b.setText(((qa4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((rj4) zc9Var).v.setData((qj4) ((sj4) this.d).f3.get(i));
                return;
            case 4:
                j97 j97Var = (j97) this.d;
                ((i97) zc9Var.a).a((TLObject) j97Var.c.get(i), ((Integer) j97Var.b.get(i)).intValue(), false);
                return;
            case 5:
                iu7 iu7Var = (iu7) this.d;
                atb atbVar = iu7Var.f;
                int i3 = zc9Var.f;
                View view = zc9Var.a;
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            j33 j33Var = (j33) view;
                            Drawable drawable = j33Var.getContext().getResources().getDrawable(2131232579);
                            Drawable drawable2 = j33Var.getContext().getResources().getDrawable(2131232580);
                            int i4 = etb.N6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            cub.x(j33Var, drawable, i4, atbVar, mode);
                            cub.x(j33Var, drawable2, etb.k7, atbVar, mode);
                            co2 co2Var = new co2(drawable, drawable2);
                            j33Var.a.l(ue6.M0(2131743448, null), false);
                            j33Var.b.setImageDrawable(co2Var);
                            j33Var.c = false;
                            return;
                        }
                        return;
                    }
                    li5 li5Var = (li5) view;
                    if (i == 0) {
                        li5Var.setText(ue6.M0(2131743854, null));
                        return;
                    } else if (i == iu7Var.y) {
                        li5Var.setText(ue6.M0(2131743932, null));
                        return;
                    } else {
                        return;
                    }
                }
                hu7 hu7Var = (hu7) view;
                int i5 = iu7Var.E;
                if (i >= i5 && i < iu7Var.F) {
                    gu7Var = (gu7) iu7Var.b.get(i - i5);
                }
                int i6 = iu7Var.n;
                if (i >= i6 && i < iu7Var.r) {
                    gu7Var = (gu7) iu7Var.a.get(i - i6);
                }
                if (gu7Var != null) {
                    if (hu7Var.e == gu7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (gu7Var == iu7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (iu7Var.J.get(gu7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    hu7Var.e = gu7Var;
                    hu7Var.a.setText(gu7Var.f);
                    if (i == iu7Var.F - 1) {
                        z8 = false;
                    }
                    hu7Var.d = z8;
                    hu7Var.b.a(z2, z);
                    hu7Var.c.a(z3, z);
                    return;
                }
                return;
            case 6:
                View view2 = zc9Var.a;
                bq8 bq8Var = (bq8) this.d;
                int i7 = bq8Var.a2;
                if (i >= i7 && i < bq8Var.b2) {
                    pp8 pp8Var = (pp8) view2;
                    kq8 kq8Var = (kq8) bq8Var.O1.get(i - i7);
                    if (i == bq8Var.b2 - 1) {
                        z8 = false;
                    }
                    pp8Var.a(kq8Var, z8);
                    return;
                } else if (i >= bq8Var.Y1 && i < bq8Var.Z1) {
                    bq8Var.W0(view2);
                    return;
                } else {
                    return;
                }
            case 7:
                int i8 = zc9Var.f;
                if (i8 == 0) {
                    li5 li5Var2 = (li5) zc9Var.a;
                    if (i == 0) {
                        M03 = ue6.M0(2131745705, null);
                    } else {
                        M03 = ue6.M0(2131745709, null);
                    }
                    li5Var2.setText(M03);
                    return;
                }
                View view3 = zc9Var.a;
                if (i8 == 1) {
                    String M06 = ue6.M0(2131745708, null);
                    tm0 tm0Var = lnd.h;
                    tm0Var.a();
                    ((bqb) view3).f(M06, tm0Var.e, false);
                    return;
                } else if (i8 == 2) {
                    vrb vrbVar = (vrb) view3;
                    if (i == 1) {
                        vrbVar.c(ue6.M0(2131745703, null), nm9.k(new StringBuilder(), ((bu9) lnd.d.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M07 = ue6.M0(2131745713, null);
                        xt9 xt9Var = (xt9) lnd.e.a();
                        if (xt9Var == xt9.a) {
                            M02 = ue6.M0(2131745712, null);
                        } else if (xt9Var == xt9.b) {
                            M02 = ue6.M0(2131745710, null);
                        } else {
                            M02 = ue6.M0(2131745711, null);
                        }
                        vrbVar.c(M07, M02, false, true);
                        return;
                    } else if (i == 3) {
                        vrbVar.c(ue6.M0(2131745706, null), nm9.k(new StringBuilder(), ((yt9) lnd.f.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        vrbVar.c(ue6.M0(2131745714, null), eu9.b0(lnd.g.a()), false, false);
                        return;
                    }
                } else {
                    nqb nqbVar = (nqb) view3;
                    if (i == 5) {
                        M0 = ue6.M0(2131745704, null);
                    } else {
                        M0 = ue6.M0(2131745707, null);
                    }
                    nqbVar.setText(M0);
                    return;
                }
            case 8:
                v0a v0aVar = (v0a) this.d;
                ri4 ri4Var = v0aVar.K;
                int i9 = zc9Var.f;
                View view4 = zc9Var.a;
                if (i9 == 0) {
                    m85 m85Var = (m85) view4;
                    if (i == v0aVar.s) {
                        String M08 = ue6.M0(2131751301, null);
                        boolean equals = m85Var.getText().equals(M08);
                        boolean z9 = v0aVar.I;
                        if (equals) {
                            if (z9) {
                                M05 = ue6.M0(2131747150, null);
                            } else {
                                M05 = ue6.M0(2131745770, null);
                            }
                            boolean z10 = v0aVar.I;
                            ri riVar = m85Var.b;
                            riVar.c(M05, true, z10);
                            riVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M04 = ue6.M0(2131747150, null);
                        } else {
                            M04 = ue6.M0(2131745770, null);
                        }
                        m85Var.b(M08, M04, new u0a(this));
                        return;
                    } else if (i == v0aVar.y) {
                        m85Var.b(ue6.M0(2131746079, null), ue6.M0(2131745213, null), new is8(this, (byte) 15));
                        return;
                    } else {
                        return;
                    }
                }
                z77 E = E(i);
                if (E != null) {
                    if (v0aVar.J.j0() && i >= v0aVar.w && i < v0aVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        s0a s0aVar = (s0a) view4;
                        cub.h(etb.d6, null, s0aVar);
                        yja yjaVar = s0aVar.a;
                        if (yjaVar.getMessage() == null) {
                            e12 = 0;
                        } else {
                            e12 = yjaVar.getMessage().e1();
                        }
                        yjaVar.c(E, true);
                        int e13 = yjaVar.getMessage().e1();
                        ri4Var.a = z77.B0(yjaVar.getMessage().k);
                        ri4Var.b = e13;
                        boolean f2 = v0aVar.J.f(ri4Var);
                        if (e12 == E.e1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        yjaVar.b(f2, z6);
                        if (e12 != E.e1()) {
                            z8 = false;
                        }
                        if (yjaVar.P != z4) {
                            yjaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                yjaVar.Q = f;
                            }
                            yjaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        uja ujaVar = (uja) view4;
                        if (ujaVar.getMessage() == null) {
                            e1 = 0;
                        } else {
                            e1 = ujaVar.getMessage().e1();
                        }
                        ujaVar.f(E, true);
                        int e14 = ujaVar.getMessage().e1();
                        ri4Var.a = z77.B0(ujaVar.getMessage().k);
                        ri4Var.b = e14;
                        boolean f3 = v0aVar.J.f(ri4Var);
                        if (e1 == E.e1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ujaVar.e(f3, z5);
                        if (e1 != E.e1()) {
                            z8 = false;
                        }
                        if (ujaVar.e0 != z4) {
                            ujaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f = 1.0f;
                                }
                                ujaVar.f0 = f;
                            }
                            ujaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = zc9Var.a;
                k1a k1aVar = (k1a) this.d;
                ArrayList arrayList2 = k1aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    h1a h1aVar = (h1a) arrayList2.get(i);
                    j1a j1aVar = (j1a) view5;
                    o99 o99Var = j1aVar.d;
                    if (o99Var != null && o99Var.equals(h1aVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = h1aVar.a.g();
                        tL_reactionCount.count = h1aVar.b;
                        k1a k1aVar2 = j1aVar.s;
                        i1a i1aVar2 = new i1a(j1aVar, k1aVar2.a, j1aVar, tL_reactionCount, k1aVar2.c);
                        j1aVar.a = i1aVar2;
                        i1aVar2.E.d(gl.M(29.0f), gl.M(100.0f));
                        i1aVar = j1aVar.a;
                        i1aVar.p = true;
                        i1aVar.R = true;
                    } else {
                        i1aVar = j1aVar.a;
                        i1aVar.v = h1aVar.b;
                    }
                    j1aVar.d = h1aVar.a;
                    if (!z7) {
                        i1aVar.e = i1aVar.z;
                    }
                    i1aVar.z = gl.M(44.33f);
                    j1aVar.a.t = !TextUtils.isEmpty(h1aVar.c);
                    i1a i1aVar3 = j1aVar.a;
                    boolean z11 = i1aVar3.t;
                    gn gnVar = i1aVar3.F;
                    if (z11) {
                        gnVar.t(yw3.m(h1aVar.c, gnVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (gnVar != null) {
                        gnVar.t("", !z7, true);
                    }
                    j1aVar.a.getClass();
                    j1aVar.a.E.c(h1aVar.b, !z7);
                    i1a i1aVar4 = j1aVar.a;
                    if (i1aVar4.E != null && (i1aVar4.v > 0 || i1aVar4.t)) {
                        float f4 = i1aVar4.z;
                        int ceil = (int) Math.ceil(hz2Var.m);
                        if (j1aVar.a.t) {
                            f = 4.0f;
                        }
                        i1a i1aVar5 = j1aVar.a;
                        i1aVar4.z = (int) (gl.M(f) + ceil + i1aVar5.F.d + f4);
                        i1aVar4 = i1aVar5;
                    }
                    if (z7) {
                        i1aVar4.e = i1aVar4.z;
                    }
                    i1aVar4.A = gl.M(28.0f);
                    i1a i1aVar6 = j1aVar.a;
                    i1aVar6.o = j1aVar.e;
                    if (j1aVar.r) {
                        i1aVar6.a();
                    }
                    if (!z7) {
                        j1aVar.requestLayout();
                    }
                    j1a j1aVar2 = (j1a) view5;
                    if (h1aVar.a.h != k1aVar.h) {
                        z8 = false;
                    }
                    j1aVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((xza) this.d).J2;
                ay0 ay0Var = (ay0) zc9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (ay0Var.a != i10) {
                    ay0Var.a = i10;
                    ay0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                q5c q5cVar = (q5c) zc9Var.a;
                p5c p5cVar = (p5c) ((s5c) this.d).U.get(i);
                s5c s5cVar = q5cVar.s;
                ne0 ne0Var = q5cVar.a;
                p5c p5cVar2 = q5cVar.e;
                if (p5cVar2 == null || p5cVar2.a != p5cVar.a || !Objects.equals(p5cVar2.b, p5cVar.b)) {
                    z8 = false;
                }
                if (s5cVar.a0 >= 1.0f && s5cVar.k0 == null) {
                    q5cVar.setScaleX(1.0f);
                    q5cVar.setScaleY(1.0f);
                    q5cVar.setAlpha(1.0f);
                }
                q5cVar.e = p5cVar;
                if (!z8) {
                    ne0Var.setAnimatedEmojiDrawable(null);
                    q5cVar.h = null;
                    q5cVar.n = 0;
                    if (p5cVar.a != 0) {
                        q5cVar.f = null;
                        ne0Var.setVisibility(0);
                        vl vlVar = new vl(3, s5cVar.a, p5cVar.a);
                        q5cVar.h = vlVar;
                        ne0Var.setAnimatedEmojiDrawable(vlVar);
                    } else {
                        if (p5cVar.b.booleanValue()) {
                            i2 = 2131743636;
                        } else {
                            i2 = 2131743635;
                        }
                        q5cVar.f = ue6.M0(i2, null);
                        ne0Var.setVisibility(8);
                    }
                    q5cVar.setContentDescription(q5cVar.f);
                }
                q5cVar.a(z8);
                q5cVar.requestLayout();
                q5cVar.invalidate();
                return;
            default:
                ((o1d) zc9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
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
        aq8 aq8Var;
        vrb vrbVar;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new zc9(((by0) obj).O1);
            case 1:
                ig3 ig3Var = (ig3) obj;
                if (i == 0) {
                    linearLayout = ig3Var.U1;
                } else if (i == 2) {
                    View view2 = ig3Var.V1;
                    lc9 lc9Var = new lc9(-1, -2);
                    int i11 = ig3Var.s0;
                    ((ViewGroup.MarginLayoutParams) lc9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) lc9Var).rightMargin = i11;
                    view2.setLayoutParams(lc9Var);
                    linearLayout = view2;
                } else {
                    nqb nqbVar = new nqb(viewGroup.getContext());
                    nqbVar.setFixedSize(12);
                    int i12 = etb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(etb.w0(null, i12, false));
                    cub.x(nqbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    co2 co2Var = new co2(colorDrawable, etb.W0(viewGroup.getContext(), 2131231236, etb.b7));
                    co2Var.x = true;
                    nqbVar.setBackgroundDrawable(co2Var);
                    linearLayout = nqbVar;
                }
                return new zc9(linearLayout);
            case 2:
                sa4 sa4Var = (sa4) obj;
                atb atbVar = sa4Var.a;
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
                    frameLayout2.addView(imageView, vxe.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(gl.o());
                    cub.X(textView, etb.G6, atbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, vxe.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    cub.X(textView2, etb.y6, atbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, vxe.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return rw6.h(view, view, -1, -2);
            case 3:
                pj4 pj4Var = new pj4(viewGroup.getContext(), ((sj4) obj).o2);
                ?? zc9Var = new zc9(pj4Var);
                zc9Var.v = pj4Var;
                pj4Var.setLayoutParams(new lc9(-2, gl.M(30.0f)));
                return zc9Var;
            case 4:
                i97 i97Var = new i97(viewGroup.getContext());
                i97Var.setLayoutParams(new lc9(-1, gl.M(50.0f)));
                return new zc9(i97Var);
            case 5:
                atb atbVar2 = ((iu7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            li5 li5Var2 = new li5(context2, atbVar2);
                            cub.h(etb.d6, atbVar2, li5Var2);
                            li5Var = li5Var2;
                        } else {
                            li5Var = new pha(context2, (nm9) null);
                        }
                    } else {
                        j33 j33Var = new j33(70, atbVar2, context2);
                        j33Var.d = (byte) 61;
                        cub.h(etb.d6, atbVar2, j33Var);
                        li5Var = j33Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(gl.M(20.0f));
                    cub.O(radioButton, etb.g7, etb.h7, atbVar2);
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
                    frameLayout3.addView(radioButton, vxe.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    qh2 qh2Var = new qh2(24, atbVar2, context2);
                    frameLayout3.c = qh2Var;
                    int i15 = etb.d6;
                    qh2Var.b(-1, i15, etb.k7);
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
                    frameLayout3.addView(qh2Var, vxe.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    qh2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    cub.X(textView3, etb.G6, atbVar2);
                    zo8.w(textView3, 1, 16.0f, 1, 1);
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
                    frameLayout3.addView(textView3, vxe.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    cub.h(i15, atbVar2, frameLayout3);
                    li5Var = frameLayout3;
                }
                return rw6.h(li5Var, li5Var, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                bq8 bq8Var = (bq8) obj;
                View X0 = bq8Var.X0(context3, i);
                if (X0 != null) {
                    return rw6.h(X0, X0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    aq8Var = new aq8(this, context3, bq8Var.H0);
                                } else {
                                    mqb mqbVar = new mqb(context3, bq8Var.H0);
                                    mqbVar.setBackground(true);
                                    String M0 = ue6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = etb.Xc;
                                    mqbVar.setText(gl.H2(gl.O2(M0, i19, 0, new Runnable(this) {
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
                                                    y01.u(((bq8) zx0Var.d).k2.getParentActivity(), ue6.M0(2131743839, null));
                                                    return;
                                                default:
                                                    y01.u(((bq8) zx0Var.d).k2.getParentActivity(), ue6.M0(2131746500, null));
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
                                                    y01.u(((bq8) zx0Var.d).k2.getParentActivity(), ue6.M0(2131743839, null));
                                                    return;
                                                default:
                                                    y01.u(((bq8) zx0Var.d).k2.getParentActivity(), ue6.M0(2131746500, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    aq8Var = mqbVar;
                                }
                            } else {
                                aq8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            aq8Var = new u72(context3, (byte) 20);
                        }
                    } else {
                        int i20 = etb.a7;
                        pha phaVar = new pha(context3, etb.v0(i20, bq8Var.H0), 0);
                        cub.h(i20, bq8Var.H0, phaVar);
                        aq8Var = phaVar;
                    }
                } else {
                    stb stbVar = new stb((byte) 10, context3, this);
                    bq8Var.j2 = stbVar;
                    stbVar.setOrientation(1);
                    View view3 = bq8Var.s2;
                    if (view3 == null) {
                        bq8Var.i2 = new oa4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = etb.Dk;
                        canvas.drawColor(yn2.f(0.5f, etb.v0(i21, bq8Var.H0), etb.v0(etb.h5, bq8Var.H0)));
                        bq8Var.i2.setBackgroundBitmap(createBitmap);
                        wu4 wu4Var = bq8Var.i2.b;
                        wu4Var.z = i21;
                        wu4Var.A = etb.Ck;
                        wu4Var.b();
                        stbVar.addView(bq8Var.i2, vxe.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) bq8Var.s2.getParent()).removeView(bq8Var.s2);
                        }
                        bq8Var.U0(stbVar);
                    }
                    if (bq8Var.E2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        bq8Var.E2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = bq8Var.l2;
                        if (num == null) {
                            intValue = etb.v0(etb.v6, bq8Var.H0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        bq8Var.F2 = new t96[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            bq8Var.F2[i22] = new n21(context3, bq8Var.H0, (byte) 5);
                            t96 t96Var = bq8Var.F2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            t96Var.setVisibility(i8);
                            bq8Var.F2[i22].setTextSize(1, 16.0f);
                            bq8Var.F2[i22].setTypeface(gl.o());
                            bq8Var.F2[i22].setGravity(1);
                            cub.X(bq8Var.F2[i22], etb.G6, bq8Var.H0);
                            cub.G(bq8Var.F2[i22], etb.J6, bq8Var.H0);
                            bq8Var.E2.addView(bq8Var.F2[i22], vxe.c(-2.0f, -1));
                        }
                    }
                    if (bq8Var.E2.getParent() != null) {
                        ((ViewGroup) bq8Var.E2.getParent()).removeView(bq8Var.E2);
                    }
                    stbVar.addView(bq8Var.E2, vxe.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (bq8Var.G2 == null) {
                        t96 t96Var2 = new t96(bq8Var.getContext(), bq8Var.H0);
                        bq8Var.G2 = t96Var2;
                        t96Var2.setTextSize(1, 14.0f);
                        bq8Var.G2.setGravity(1);
                        cub.X(bq8Var.G2, etb.G6, bq8Var.H0);
                        cub.G(bq8Var.G2, etb.J6, bq8Var.H0);
                    }
                    if (bq8Var.G2.getParent() != null) {
                        ((ViewGroup) bq8Var.G2.getParent()).removeView(bq8Var.G2);
                    }
                    stbVar.addView(bq8Var.G2, vxe.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    bq8Var.Z0(false);
                    bq8Var.h2 = new ub(context3, (byte) 5);
                    f56 f56Var = new f56((byte) 14, context3, this);
                    f56Var.setClipChildren(false);
                    f56Var.addView(bq8Var.h2);
                    f56Var.addView(stbVar);
                    oa4 oa4Var = bq8Var.i2;
                    aq8Var = f56Var;
                    if (oa4Var != null) {
                        oa4Var.setStarParticlesView(bq8Var.h2);
                        aq8Var = f56Var;
                    }
                }
                aq8Var.setLayoutParams(new lc9(-1, -2));
                bq8Var.T0(i, aq8Var);
                return new zc9(aq8Var);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    vrbVar = new li5(context4);
                } else if (i == 1) {
                    vrbVar = new bqb(context4);
                } else if (i == 2) {
                    vrb vrbVar2 = new vrb(context4);
                    vrbVar2.setCanDisable(true);
                    vrbVar = vrbVar2;
                } else {
                    vrbVar = new nqb(context4);
                }
                vrbVar.setLayoutParams(new lc9(-1, -2));
                return new zc9(vrbVar);
            case 8:
                if (i == 0) {
                    frameLayout = new m85(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context5);
                    yja yjaVar = new yja(2, null, context5);
                    frameLayout5.a = yjaVar;
                    yjaVar.r.setVisibility(8);
                    frameLayout5.addView(yjaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new uja(viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new lc9(-1, -2));
                return new zc9(frameLayout);
            case 9:
                k1a k1aVar = (k1a) obj;
                return new zc9(new j1a(k1aVar, k1aVar.getContext()));
            case 10:
                ?? view4 = new View(((xza) obj).getContext());
                view4.a = 0;
                return new zc9(view4);
            case 11:
                q5c q5cVar = new q5c((s5c) obj, viewGroup.getContext());
                q5cVar.setLayoutParams(new lc9(-2, -1));
                return new zc9(q5cVar);
            default:
                t1d t1dVar = (t1d) obj;
                return new zc9(new o1d(t1dVar.F, t1dVar.c));
        }
    }

    @Override
    public final void y(zc9 zc9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                k1a k1aVar = (k1a) this.d;
                ArrayList arrayList = k1aVar.r;
                int b = zc9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    j1a j1aVar = (j1a) zc9Var.a;
                    if (((h1a) arrayList.get(b)).a.h == k1aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    j1aVar.a(z, false);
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

    private final void F(zc9 zc9Var, int i) {
    }

    private final void G(zc9 zc9Var, int i) {
    }
}
