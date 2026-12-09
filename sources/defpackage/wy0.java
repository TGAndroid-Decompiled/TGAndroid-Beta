package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.WallpapersListActivity;
public final class wy0 extends gf9 {
    public final byte c;
    public final Object d;

    public wy0(Context context) {
        this.c = (byte) 8;
        this.d = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = ig9Var.f;
                if (i != 1 && (i != 0 || ((g05) this.d).m1 != Integer.MAX_VALUE)) {
                    return false;
                }
                return true;
            case 5:
                return true;
            case 6:
                int i2 = ig9Var.f;
                if (i2 != 0 && i2 != 2) {
                    return false;
                }
                return true;
            case 7:
                if (ig9Var.f != 1) {
                    return false;
                }
                return true;
            case 8:
                int b = ig9Var.b();
                if (b != 1 && b != 2 && b != 3 && b != 4 && b != 7) {
                    return false;
                }
                return true;
            case 9:
                int i3 = ig9Var.f;
                if (i3 != 1 && i3 != 2) {
                    return false;
                }
                return true;
            case 10:
                return true;
            case 11:
                return false;
            case 12:
            default:
                return true;
        }
    }

    public final pa7 E(int i) {
        y3a y3aVar = (y3a) this.d;
        int i2 = y3aVar.w;
        if (i >= i2 && i < y3aVar.x) {
            return (pa7) y3aVar.e.get(i - i2);
        }
        int i3 = y3aVar.E;
        if (i >= i3 && i < y3aVar.F) {
            return (pa7) y3aVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((h3b) this.d).K2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override
    public final int b() {
        int size;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                if (((nh3) obj).X1.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((ub4) obj).d.size();
            case 3:
                return ((dl4) obj).g3.size();
            case 4:
                ArrayList arrayList = ((g05) obj).j1;
                if (arrayList.isEmpty()) {
                    size = 0;
                } else {
                    size = arrayList.size() + 1;
                }
                return size + 1;
            case 5:
                return ((zb7) obj).c.size();
            case 6:
                return ((ux7) obj).h;
            case 7:
                return ((lt8) obj).W1;
            case 8:
                return 6;
            case 9:
                return ((y3a) obj).r;
            case 10:
                return ((m4a) obj).r.size();
            case 11:
                return ((h3b) obj).K2.length;
            case 12:
                return ((z8c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        sx7 sx7Var;
        switch (this.c) {
            case 6:
                ux7 ux7Var = (ux7) this.d;
                int i2 = ux7Var.E;
                if (i >= i2 && i < ux7Var.F) {
                    sx7Var = (sx7) ux7Var.b.get(i - i2);
                } else {
                    int i3 = ux7Var.n;
                    if (i >= i3 && i < ux7Var.r) {
                        sx7Var = (sx7) ux7Var.a.get(i - i3);
                    } else {
                        sx7Var = null;
                    }
                }
                if (sx7Var != null) {
                    return sx7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == ux7Var.y) {
                    return 2L;
                }
                if (i == ux7Var.s) {
                    return 3L;
                }
                if (i == ux7Var.w) {
                    return 4L;
                }
                if (i == ux7Var.x) {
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
                return ((sb4) ((ub4) obj).d.get(i)).a;
            case 3:
            case 5:
            default:
                return super.d(i);
            case 4:
                if (i == b() - 1) {
                    return 2;
                }
                if (i == 0) {
                    return 0;
                }
                return 1;
            case 6:
                ux7 ux7Var = (ux7) obj;
                if (i < ux7Var.E || i >= ux7Var.F) {
                    if (i == 0 || i == ux7Var.y) {
                        return 1;
                    }
                    if (i == ux7Var.s) {
                        return 2;
                    }
                    if (i == ux7Var.w || i == ux7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                lt8 lt8Var = (lt8) obj;
                if (i != lt8Var.X1) {
                    if (i >= lt8Var.Y1 && i < lt8Var.Z1) {
                        return lt8Var.V0();
                    }
                    if (i >= lt8Var.a2 && i < lt8Var.b2) {
                        return 1;
                    }
                    if (i == lt8Var.c2) {
                        return 2;
                    }
                    if (i == lt8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == lt8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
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
            case 9:
                y3a y3aVar = (y3a) obj;
                if (i == y3aVar.s || i == y3aVar.y) {
                    return 0;
                }
                pa7 E = E(i);
                if (E != null && E.J3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        TLRPC.Document document;
        int w0;
        float f;
        String d;
        boolean z;
        boolean z2;
        boolean z3;
        String M0;
        String M02;
        String M03;
        boolean z4;
        int f1;
        boolean z5;
        float f2;
        int f12;
        boolean z6;
        float f3;
        String M04;
        String M05;
        boolean z7;
        k4a k4aVar;
        k03 k03Var;
        float f4;
        int i2;
        sx7 sx7Var = null;
        boolean z8 = true;
        switch (this.c) {
            case 0:
            case 1:
                return;
            case 2:
                ub4 ub4Var = (ub4) this.d;
                ArrayList arrayList = ub4Var.d;
                if (((sb4) arrayList.get(i)).a == 1) {
                    tb4 tb4Var = (tb4) ig9Var.a;
                    tb4Var.c.setColorFilter(new PorterDuffColorFilter(ub4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    tb4Var.c.setImageDrawable(ub4Var.getContext().getDrawable(((sb4) arrayList.get(i)).b));
                    tb4Var.a.setText(((sb4) arrayList.get(i)).c);
                    tb4Var.b.setText(((sb4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((cl4) ig9Var).v.setData((bl4) ((dl4) this.d).g3.get(i));
                return;
            case 4:
                g05 g05Var = (g05) this.d;
                HashSet hashSet = g05Var.o1;
                int i3 = ig9Var.f;
                View view = ig9Var.a;
                if (i3 == 2) {
                    view.requestLayout();
                    return;
                } else if (i == 0) {
                    e05 e05Var = (e05) view;
                    yz4 yz4Var = e05Var.a;
                    g05 g05Var2 = e05Var.c;
                    Object obj = g05.M1;
                    yz4Var.setChecked(g05Var2.y0());
                    return;
                } else {
                    c05 c05Var = (c05) g05Var.j1.get(i - 1);
                    d05 d05Var = (d05) view;
                    lf0 lf0Var = d05Var.b;
                    TextView textView = d05Var.f;
                    TextView textView2 = d05Var.e;
                    yz4 yz4Var2 = d05Var.a;
                    g05 g05Var3 = d05Var.h;
                    HashSet hashSet2 = g05Var3.k1;
                    byte b = g05Var3.h1;
                    yz4Var2.setChecked(hashSet2.contains(Long.valueOf(c05Var.a)));
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = c05Var.e;
                    f05 f05Var = d05Var.c;
                    if (stargiftattributebackdrop != null) {
                        f05Var.setVisibility(0);
                        lf0Var.setVisibility(8);
                        f05Var.c = c05Var.e;
                        f05Var.a.setShader(null);
                        f05Var.invalidate();
                    } else {
                        f05Var.setVisibility(8);
                        lf0Var.setVisibility(0);
                        if (b != 0 || (document = c05Var.k) == null) {
                            document = c05Var.d;
                        }
                        if (document != null) {
                            lf0Var.k(ws5.b(document), "56_56_firstframe", ws5.c(hf4.x(document.thumbs, bm.M(56.0f), false, null, false), document), "56_56", vr3.f(document, nwb.a7, 0.3f, null), document);
                        } else {
                            lf0Var.c();
                        }
                    }
                    String str = c05Var.b;
                    if (str == null) {
                        str = "";
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    if (c05Var.c >= 0 && b != 0 && b != 2) {
                        spannableStringBuilder.append((CharSequence) " ");
                        int length = spannableStringBuilder.length();
                        spannableStringBuilder.append((CharSequence) Integer.toString(c05Var.c));
                        spannableStringBuilder.setSpan(new pgc(bm.o()), length, spannableStringBuilder.length(), 33);
                    }
                    d05Var.d.setText(spannableStringBuilder);
                    if (b == 0 && c05Var.j) {
                        textView2.setVisibility(0);
                        textView2.setText(kh6.M0(2131750046, null).toUpperCase());
                        textView2.setTypeface(bm.o());
                        textView2.setTextColor(nwb.w0(nwb.Hi, g05Var3.H0));
                        textView2.setBackground(nwb.b0(bm.M(4.4f), nwb.w0(nwb.Di, g05Var3.H0)));
                        textView2.setTranslationY(bm.M(1.0f));
                    } else if (b == 1 && !TextUtils.isEmpty(c05Var.f)) {
                        textView2.setTypeface(null);
                        textView2.setTranslationY(0.0f);
                        textView2.setVisibility(0);
                        textView2.setText(c05Var.f);
                        Integer num = c05Var.g;
                        if (num != null) {
                            w0 = num.intValue();
                        } else {
                            w0 = nwb.w0(nwb.I6, g05Var3.H0);
                        }
                        textView2.setTextColor(w0);
                        int M = bm.M(7.0f);
                        if (c05Var.g != null) {
                            f = 0.15f;
                        } else {
                            f = 0.13f;
                        }
                        textView2.setBackground(nwb.b0(M, nwb.r1(f, w0)));
                    } else {
                        textView2.setVisibility(8);
                    }
                    if (g05Var3.B0()) {
                        textView.setVisibility(0);
                        double d2 = c05Var.h;
                        if (d2 >= 0.0d) {
                            if (d2 >= 100.0d) {
                                d = kh6.E(Math.round(d2), ',');
                            } else {
                                double round = Math.round(d2 * 10.0d) / 10.0d;
                                if (round == Math.floor(round)) {
                                    d = Long.toString((long) round);
                                } else {
                                    d = Double.toString(round);
                                }
                            }
                            textView.setText(d);
                            textView.setAlpha(1.0f);
                        } else if (d2 == -2.0d) {
                            textView.setText("—");
                            textView.setAlpha(0.5f);
                        } else {
                            textView.setText("…");
                            textView.setAlpha(0.5f);
                        }
                    } else {
                        textView.setVisibility(8);
                    }
                    if (g05Var.B0() && c05Var.h < 0.0d && g05Var.l1 != null && !hashSet.contains(Long.valueOf(c05Var.a))) {
                        hashSet.add(Long.valueOf(c05Var.a));
                        aq1 aq1Var = g05Var.l1;
                        jl9 jl9Var = (jl9) aq1Var.c;
                        g05 g05Var4 = (g05) aq1Var.e;
                        long j = aq1Var.b;
                        HashMap hashMap = (HashMap) aq1Var.f;
                        jl9Var.getClass();
                        if (!((boolean[]) aq1Var.d)[0]) {
                            g05Var4.o1.remove(Long.valueOf(c05Var.a));
                            return;
                        }
                        TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
                        getresalestargifts.gift_id = j;
                        getresalestargifts.offset = "";
                        getresalestargifts.limit = 1;
                        getresalestargifts.sort_by_price = true;
                        getresalestargifts.flags |= 8;
                        TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                        stargiftattributeidmodel.document_id = c05Var.a;
                        getresalestargifts.attributes.add(stargiftattributeidmodel);
                        jl9Var.getConnectionsManager().sendRequest(getresalestargifts, new ov8(hashMap, c05Var, g05Var4, (byte) 7));
                        return;
                    }
                    return;
                }
            case 5:
                zb7 zb7Var = (zb7) this.d;
                ((yb7) ig9Var.a).a((TLObject) zb7Var.c.get(i), ((Integer) zb7Var.b.get(i)).intValue(), false);
                return;
            case 6:
                ux7 ux7Var = (ux7) this.d;
                iwb iwbVar = ux7Var.f;
                int i4 = ig9Var.f;
                View view2 = ig9Var.a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            n43 n43Var = (n43) view2;
                            Drawable drawable = n43Var.getContext().getResources().getDrawable(2131232585);
                            Drawable drawable2 = n43Var.getContext().getResources().getDrawable(2131232586);
                            int i5 = nwb.N6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            lxb.x(n43Var, drawable, i5, iwbVar, mode);
                            lxb.x(n43Var, drawable2, nwb.k7, iwbVar, mode);
                            zo2 zo2Var = new zo2(drawable, drawable2);
                            n43Var.a.l(kh6.M0(2131743391, null), false);
                            n43Var.b.setImageDrawable(zo2Var);
                            n43Var.c = false;
                            return;
                        }
                        return;
                    }
                    zk5 zk5Var = (zk5) view2;
                    if (i == 0) {
                        zk5Var.setText(kh6.M0(2131743797, null));
                        return;
                    } else if (i == ux7Var.y) {
                        zk5Var.setText(kh6.M0(2131743875, null));
                        return;
                    } else {
                        return;
                    }
                }
                tx7 tx7Var = (tx7) view2;
                int i6 = ux7Var.E;
                if (i >= i6 && i < ux7Var.F) {
                    sx7Var = (sx7) ux7Var.b.get(i - i6);
                }
                int i7 = ux7Var.n;
                if (i >= i7 && i < ux7Var.r) {
                    sx7Var = (sx7) ux7Var.a.get(i - i7);
                }
                if (sx7Var != null) {
                    if (tx7Var.e == sx7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (sx7Var == ux7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (ux7Var.J.get(sx7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    tx7Var.e = sx7Var;
                    tx7Var.a.setText(sx7Var.f);
                    if (i == ux7Var.F - 1) {
                        z8 = false;
                    }
                    tx7Var.d = z8;
                    tx7Var.b.a(z2, z);
                    tx7Var.c.a(z3, z);
                    return;
                }
                return;
            case 7:
                View view3 = ig9Var.a;
                lt8 lt8Var = (lt8) this.d;
                int i8 = lt8Var.a2;
                if (i >= i8 && i < lt8Var.b2) {
                    zs8 zs8Var = (zs8) view3;
                    ut8 ut8Var = (ut8) lt8Var.O1.get(i - i8);
                    if (i == lt8Var.b2 - 1) {
                        z8 = false;
                    }
                    zs8Var.a(ut8Var, z8);
                    return;
                } else if (i >= lt8Var.Y1 && i < lt8Var.Z1) {
                    lt8Var.W0(view3);
                    return;
                } else {
                    return;
                }
            case 8:
                int i9 = ig9Var.f;
                if (i9 == 0) {
                    zk5 zk5Var2 = (zk5) ig9Var.a;
                    if (i == 0) {
                        M03 = kh6.M0(2131745651, null);
                    } else {
                        M03 = kh6.M0(2131745655, null);
                    }
                    zk5Var2.setText(M03);
                    return;
                }
                View view4 = ig9Var.a;
                if (i9 == 1) {
                    String M06 = kh6.M0(2131745654, null);
                    qn0 qn0Var = xqd.g;
                    qn0Var.a();
                    ((ktb) view4).f(M06, qn0Var.d, false);
                    return;
                } else if (i9 == 2) {
                    evb evbVar = (evb) view4;
                    if (i == 1) {
                        evbVar.c(kh6.M0(2131745649, null), op9.l(new StringBuilder(), ((dx9) xqd.c.a()).a, "p"), false, true);
                        return;
                    } else if (i == 2) {
                        String M07 = kh6.M0(2131745659, null);
                        zw9 zw9Var = (zw9) xqd.d.a();
                        if (zw9Var == zw9.a) {
                            M02 = kh6.M0(2131745658, null);
                        } else if (zw9Var == zw9.b) {
                            M02 = kh6.M0(2131745656, null);
                        } else {
                            M02 = kh6.M0(2131745657, null);
                        }
                        evbVar.c(M07, M02, false, true);
                        return;
                    } else if (i == 3) {
                        evbVar.c(kh6.M0(2131745652, null), op9.l(new StringBuilder(), ((ax9) xqd.e.a()).a, " FPS"), false, true);
                        return;
                    } else {
                        evbVar.c(kh6.M0(2131745660, null), ix9.b0(xqd.f.a()), false, false);
                        return;
                    }
                } else {
                    wtb wtbVar = (wtb) view4;
                    if (i == 5) {
                        M0 = kh6.M0(2131745650, null);
                    } else {
                        M0 = kh6.M0(2131745653, null);
                    }
                    wtbVar.setText(M0);
                    return;
                }
            case 9:
                y3a y3aVar = (y3a) this.d;
                ck4 ck4Var = y3aVar.K;
                int i10 = ig9Var.f;
                View view5 = ig9Var.a;
                if (i10 == 0) {
                    bb5 bb5Var = (bb5) view5;
                    if (i == y3aVar.s) {
                        String M08 = kh6.M0(2131751302, null);
                        boolean equals = bb5Var.getText().equals(M08);
                        boolean z9 = y3aVar.I;
                        if (equals) {
                            if (z9) {
                                M05 = kh6.M0(2131747099, null);
                            } else {
                                M05 = kh6.M0(2131745716, null);
                            }
                            boolean z10 = y3aVar.I;
                            mj mjVar = bb5Var.b;
                            mjVar.c(M05, true, z10);
                            mjVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M04 = kh6.M0(2131747099, null);
                        } else {
                            M04 = kh6.M0(2131745716, null);
                        }
                        bb5Var.b(M08, M04, new x3a(this));
                        return;
                    } else if (i == y3aVar.y) {
                        bb5Var.b(kh6.M0(2131746028, null), kh6.M0(2131745159, null), new zt8(this, (byte) 18));
                        return;
                    } else {
                        return;
                    }
                }
                pa7 E = E(i);
                if (E != null) {
                    if (y3aVar.J.x() && i >= y3aVar.w && i < y3aVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i10 == 1) {
                        v3a v3aVar = (v3a) view5;
                        lxb.h(nwb.d6, null, v3aVar);
                        dna dnaVar = v3aVar.a;
                        if (dnaVar.getMessage() == null) {
                            f12 = 0;
                        } else {
                            f12 = dnaVar.getMessage().f1();
                        }
                        dnaVar.c(E, true);
                        int f13 = dnaVar.getMessage().f1();
                        ck4Var.a = pa7.B0(dnaVar.getMessage().k);
                        ck4Var.b = f13;
                        boolean e = y3aVar.J.e(ck4Var);
                        if (f12 == E.f1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        dnaVar.b(e, z6);
                        if (f12 != E.f1()) {
                            z8 = false;
                        }
                        if (dnaVar.P != z4) {
                            dnaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f3 = 1.0f;
                                } else {
                                    f3 = 0.0f;
                                }
                                dnaVar.Q = f3;
                            }
                            dnaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i10 == 2) {
                        yma ymaVar = (yma) view5;
                        if (ymaVar.getMessage() == null) {
                            f1 = 0;
                        } else {
                            f1 = ymaVar.getMessage().f1();
                        }
                        ymaVar.f(E, true);
                        int f14 = ymaVar.getMessage().f1();
                        ck4Var.a = pa7.B0(ymaVar.getMessage().k);
                        ck4Var.b = f14;
                        boolean e2 = y3aVar.J.e(ck4Var);
                        if (f1 == E.f1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ymaVar.e(e2, z5);
                        if (f1 != E.f1()) {
                            z8 = false;
                        }
                        if (ymaVar.e0 != z4) {
                            ymaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f2 = 1.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                ymaVar.f0 = f2;
                            }
                            ymaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 10:
                View view6 = ig9Var.a;
                m4a m4aVar = (m4a) this.d;
                ArrayList arrayList2 = m4aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    j4a j4aVar = (j4a) arrayList2.get(i);
                    l4a l4aVar = (l4a) view6;
                    bd9 bd9Var = l4aVar.d;
                    if (bd9Var != null && bd9Var.equals(j4aVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = j4aVar.a.g();
                        tL_reactionCount.count = j4aVar.b;
                        m4a m4aVar2 = l4aVar.s;
                        k4a k4aVar2 = new k4a(l4aVar, m4aVar2.a, l4aVar, tL_reactionCount, m4aVar2.c);
                        l4aVar.a = k4aVar2;
                        k4aVar2.E.d(bm.M(29.0f), bm.M(100.0f));
                        k4aVar = l4aVar.a;
                        k4aVar.p = true;
                        k4aVar.R = true;
                    } else {
                        k4aVar = l4aVar.a;
                        k4aVar.v = j4aVar.b;
                    }
                    l4aVar.d = j4aVar.a;
                    if (!z7) {
                        k4aVar.e = k4aVar.z;
                    }
                    k4aVar.z = bm.M(44.33f);
                    l4aVar.a.t = !TextUtils.isEmpty(j4aVar.c);
                    k4a k4aVar3 = l4aVar.a;
                    boolean z11 = k4aVar3.t;
                    ho hoVar = k4aVar3.F;
                    if (z11) {
                        hoVar.t(dy3.m(j4aVar.c, hoVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (hoVar != null) {
                        hoVar.t("", !z7, true);
                    }
                    l4aVar.a.getClass();
                    l4aVar.a.E.c(j4aVar.b, !z7);
                    k4a k4aVar4 = l4aVar.a;
                    if (k4aVar4.E != null && (k4aVar4.v > 0 || k4aVar4.t)) {
                        float f5 = k4aVar4.z;
                        int ceil = (int) Math.ceil(k03Var.m);
                        if (l4aVar.a.t) {
                            f4 = 4.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        float M2 = bm.M(f4) + ceil;
                        k4a k4aVar5 = l4aVar.a;
                        k4aVar4.z = (int) (M2 + k4aVar5.F.d + f5);
                        k4aVar4 = k4aVar5;
                    }
                    if (z7) {
                        k4aVar4.e = k4aVar4.z;
                    }
                    k4aVar4.A = bm.M(28.0f);
                    k4a k4aVar6 = l4aVar.a;
                    k4aVar6.o = l4aVar.e;
                    if (l4aVar.r) {
                        k4aVar6.a();
                    }
                    if (!z7) {
                        l4aVar.requestLayout();
                    }
                    l4a l4aVar2 = (l4a) view6;
                    if (j4aVar.a.h != m4aVar.h) {
                        z8 = false;
                    }
                    l4aVar2.a(z8, false);
                    return;
                }
                return;
            case 11:
                int[] iArr = ((h3b) this.d).K2;
                xy0 xy0Var = (xy0) ig9Var.a;
                int i11 = iArr[(iArr.length - 1) - i];
                if (xy0Var.a != i11) {
                    xy0Var.a = i11;
                    xy0Var.requestLayout();
                    return;
                }
                return;
            case 12:
                x8c x8cVar = (x8c) ig9Var.a;
                w8c w8cVar = (w8c) ((z8c) this.d).U.get(i);
                z8c z8cVar = x8cVar.s;
                lf0 lf0Var2 = x8cVar.a;
                w8c w8cVar2 = x8cVar.e;
                if (w8cVar2 == null || w8cVar2.a != w8cVar.a || !Objects.equals(w8cVar2.b, w8cVar.b)) {
                    z8 = false;
                }
                if (z8cVar.a0 >= 1.0f && z8cVar.k0 == null) {
                    x8cVar.setScaleX(1.0f);
                    x8cVar.setScaleY(1.0f);
                    x8cVar.setAlpha(1.0f);
                }
                x8cVar.e = w8cVar;
                if (!z8) {
                    lf0Var2.setAnimatedEmojiDrawable(null);
                    x8cVar.h = null;
                    x8cVar.n = 0;
                    if (w8cVar.a != 0) {
                        x8cVar.f = null;
                        lf0Var2.setVisibility(0);
                        qm qmVar = new qm(3, z8cVar.a, w8cVar.a);
                        x8cVar.h = qmVar;
                        lf0Var2.setAnimatedEmojiDrawable(qmVar);
                    } else {
                        if (w8cVar.b.booleanValue()) {
                            i2 = 2131743579;
                        } else {
                            i2 = 2131743578;
                        }
                        x8cVar.f = kh6.M0(i2, null);
                        lf0Var2.setVisibility(8);
                    }
                    x8cVar.setContentDescription(x8cVar.f);
                }
                x8cVar.a(z8);
                x8cVar.requestLayout();
                x8cVar.invalidate();
                return;
            default:
                ((f5d) ig9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        View d05Var;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        zk5 zk5Var;
        int intValue;
        int i8;
        kt8 kt8Var;
        evb evbVar;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new ig9(((yy0) obj).O1);
            case 1:
                nh3 nh3Var = (nh3) obj;
                if (i == 0) {
                    linearLayout = nh3Var.U1;
                } else if (i == 2) {
                    View view2 = nh3Var.V1;
                    uf9 uf9Var = new uf9(-1, -2);
                    int i11 = nh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) uf9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) uf9Var).rightMargin = i11;
                    view2.setLayoutParams(uf9Var);
                    linearLayout = view2;
                } else {
                    wtb wtbVar = new wtb(viewGroup.getContext());
                    wtbVar.setFixedSize(12);
                    int i12 = nwb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(nwb.x0(null, i12, false));
                    lxb.x(wtbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    zo2 zo2Var = new zo2(colorDrawable, nwb.X0(viewGroup.getContext(), 2131231236, nwb.b7));
                    zo2Var.x = true;
                    wtbVar.setBackgroundDrawable(zo2Var);
                    linearLayout = wtbVar;
                }
                return new ig9(linearLayout);
            case 2:
                ub4 ub4Var = (ub4) obj;
                iwb iwbVar = ub4Var.a;
                if (i == 0) {
                    view = new rb4(ub4Var, ub4Var.getContext());
                } else if (i == 2) {
                    view = new in4(ub4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = ub4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, k1f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(bm.o());
                    lxb.X(textView, nwb.G6, iwbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, k1f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    lxb.X(textView2, nwb.y6, iwbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, k1f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return j07.h(view, view, -1, -2);
            case 3:
                al4 al4Var = new al4(viewGroup.getContext(), ((dl4) obj).o2);
                ?? ig9Var = new ig9(al4Var);
                ig9Var.v = al4Var;
                al4Var.setLayoutParams(new uf9(-2, bm.M(30.0f)));
                return ig9Var;
            case 4:
                g05 g05Var = (g05) obj;
                if (i == 2) {
                    b05 b05Var = new b05(g05Var, viewGroup.getContext());
                    b05Var.setLayoutParams(new uf9(-1, -2));
                    return new ig9(b05Var);
                }
                if (i == 0) {
                    d05Var = new e05(g05Var, viewGroup.getContext());
                } else {
                    d05Var = new d05(g05Var, viewGroup.getContext());
                }
                d05Var.setLayoutParams(new uf9(-1, bm.M(44.0f)));
                return new ig9(d05Var);
            case 5:
                yb7 yb7Var = new yb7(viewGroup.getContext());
                yb7Var.setLayoutParams(new uf9(-1, bm.M(50.0f)));
                return new ig9(yb7Var);
            case 6:
                iwb iwbVar2 = ((ux7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            zk5 zk5Var2 = new zk5(context2, iwbVar2);
                            lxb.h(nwb.d6, iwbVar2, zk5Var2);
                            zk5Var = zk5Var2;
                        } else {
                            zk5Var = new ska(context2, (op9) null);
                        }
                    } else {
                        n43 n43Var = new n43(70, iwbVar2, context2);
                        n43Var.d = (byte) 61;
                        lxb.h(nwb.d6, iwbVar2, n43Var);
                        zk5Var = n43Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    lxb.O(radioButton, nwb.g7, nwb.h7, iwbVar2);
                    boolean z = kh6.a0;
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
                    frameLayout3.addView(radioButton, k1f.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    mi2 mi2Var = new mi2(24, iwbVar2, context2);
                    frameLayout3.c = mi2Var;
                    int i15 = nwb.d6;
                    mi2Var.b(-1, i15, nwb.k7);
                    mi2Var.setDrawUnchecked(false);
                    mi2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = kh6.a0;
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
                    frameLayout3.addView(mi2Var, k1f.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    mi2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    lxb.X(textView3, nwb.G6, iwbVar2);
                    js8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (kh6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = kh6.a0;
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
                    frameLayout3.addView(textView3, k1f.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    lxb.h(i15, iwbVar2, frameLayout3);
                    zk5Var = frameLayout3;
                }
                return j07.h(zk5Var, zk5Var, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                lt8 lt8Var = (lt8) obj;
                View X0 = lt8Var.X0(context3, i);
                if (X0 != null) {
                    return j07.h(X0, X0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    kt8Var = new kt8(this, context3, lt8Var.H0);
                                } else {
                                    vtb vtbVar = new vtb(context3, lt8Var.H0);
                                    vtbVar.setBackground(true);
                                    String M0 = kh6.M0(2131749435, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = nwb.Xc;
                                    vtbVar.setText(bm.J2(bm.Q2(M0, i19, 0, new Runnable(this) {
                                        public final wy0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            wy0 wy0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    v11.u(((lt8) wy0Var.d).k2.getParentActivity(), kh6.M0(2131743782, null));
                                                    return;
                                                default:
                                                    v11.u(((lt8) wy0Var.d).k2.getParentActivity(), kh6.M0(2131746449, null));
                                                    return;
                                            }
                                        }
                                    }, null), bm.Q2(kh6.M0(2131749436, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
                                        public final wy0 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b2 = r2;
                                            wy0 wy0Var = this.b;
                                            switch (b2) {
                                                case 0:
                                                    v11.u(((lt8) wy0Var.d).k2.getParentActivity(), kh6.M0(2131743782, null));
                                                    return;
                                                default:
                                                    v11.u(((lt8) wy0Var.d).k2.getParentActivity(), kh6.M0(2131746449, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    kt8Var = vtbVar;
                                }
                            } else {
                                kt8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            kt8Var = new q82(context3, (byte) 20);
                        }
                    } else {
                        int i20 = nwb.a7;
                        ska skaVar = new ska(context3, nwb.w0(i20, lt8Var.H0), 0);
                        lxb.h(i20, lt8Var.H0, skaVar);
                        kt8Var = skaVar;
                    }
                } else {
                    bxb bxbVar = new bxb((byte) 10, context3, this);
                    lt8Var.j2 = bxbVar;
                    bxbVar.setOrientation(1);
                    View view3 = lt8Var.s2;
                    if (view3 == null) {
                        lt8Var.i2 = new qb4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = nwb.Bk;
                        canvas.drawColor(vo2.f(0.5f, nwb.w0(i21, lt8Var.H0), nwb.w0(nwb.h5, lt8Var.H0)));
                        lt8Var.i2.setBackgroundBitmap(createBitmap);
                        jw4 jw4Var = lt8Var.i2.b;
                        jw4Var.z = i21;
                        jw4Var.A = nwb.Ak;
                        jw4Var.b();
                        bxbVar.addView(lt8Var.i2, k1f.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) lt8Var.s2.getParent()).removeView(lt8Var.s2);
                        }
                        lt8Var.U0(bxbVar);
                    }
                    if (lt8Var.E2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        lt8Var.E2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = lt8Var.l2;
                        if (num == null) {
                            intValue = nwb.w0(nwb.v6, lt8Var.H0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        lt8Var.F2 = new ic6[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            lt8Var.F2[i22] = new k31(context3, lt8Var.H0, (byte) 5);
                            ic6 ic6Var = lt8Var.F2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            ic6Var.setVisibility(i8);
                            lt8Var.F2[i22].setTextSize(1, 16.0f);
                            lt8Var.F2[i22].setTypeface(bm.o());
                            lt8Var.F2[i22].setGravity(1);
                            lxb.X(lt8Var.F2[i22], nwb.G6, lt8Var.H0);
                            lxb.G(lt8Var.F2[i22], nwb.J6, lt8Var.H0);
                            lt8Var.E2.addView(lt8Var.F2[i22], k1f.c(-2.0f, -1));
                        }
                    }
                    if (lt8Var.E2.getParent() != null) {
                        ((ViewGroup) lt8Var.E2.getParent()).removeView(lt8Var.E2);
                    }
                    bxbVar.addView(lt8Var.E2, k1f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (lt8Var.G2 == null) {
                        ic6 ic6Var2 = new ic6(lt8Var.getContext(), lt8Var.H0);
                        lt8Var.G2 = ic6Var2;
                        ic6Var2.setTextSize(1, 14.0f);
                        lt8Var.G2.setGravity(1);
                        lxb.X(lt8Var.G2, nwb.G6, lt8Var.H0);
                        lxb.G(lt8Var.G2, nwb.J6, lt8Var.H0);
                    }
                    if (lt8Var.G2.getParent() != null) {
                        ((ViewGroup) lt8Var.G2.getParent()).removeView(lt8Var.G2);
                    }
                    bxbVar.addView(lt8Var.G2, k1f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    lt8Var.Z0(false);
                    lt8Var.h2 = new yb(context3, (byte) 5);
                    i46 i46Var = new i46((byte) 15, context3, this);
                    i46Var.setClipChildren(false);
                    i46Var.addView(lt8Var.h2);
                    i46Var.addView(bxbVar);
                    qb4 qb4Var = lt8Var.i2;
                    kt8Var = i46Var;
                    if (qb4Var != null) {
                        qb4Var.setStarParticlesView(lt8Var.h2);
                        kt8Var = i46Var;
                    }
                }
                kt8Var.setLayoutParams(new uf9(-1, -2));
                lt8Var.T0(i, kt8Var);
                return new ig9(kt8Var);
            case 8:
                Context context4 = (Context) obj;
                if (i == 0) {
                    evbVar = new zk5(context4);
                } else if (i == 1) {
                    evbVar = new ktb(context4);
                } else if (i == 2) {
                    evb evbVar2 = new evb(context4);
                    evbVar2.setCanDisable(true);
                    evbVar = evbVar2;
                } else {
                    evbVar = new wtb(context4);
                }
                evbVar.setLayoutParams(new uf9(-1, -2));
                return new ig9(evbVar);
            case 9:
                if (i == 0) {
                    frameLayout = new bb5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context5);
                    dna dnaVar = new dna(2, null, context5);
                    frameLayout5.a = dnaVar;
                    dnaVar.r.setVisibility(8);
                    frameLayout5.addView(dnaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new yma(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new uf9(-1, -2));
                return new ig9(frameLayout);
            case 10:
                m4a m4aVar = (m4a) obj;
                return new ig9(new l4a(m4aVar, m4aVar.getContext()));
            case 11:
                ?? view4 = new View(((h3b) obj).getContext());
                view4.a = 0;
                return new ig9(view4);
            case 12:
                x8c x8cVar = new x8c((z8c) obj, viewGroup.getContext());
                x8cVar.setLayoutParams(new uf9(-2, -1));
                return new ig9(x8cVar);
            default:
                j5d j5dVar = (j5d) obj;
                return new ig9(new f5d(j5dVar.F, j5dVar.c));
        }
    }

    @Override
    public final void y(ig9 ig9Var) {
        boolean z;
        switch (this.c) {
            case 10:
                m4a m4aVar = (m4a) this.d;
                ArrayList arrayList = m4aVar.r;
                int b = ig9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    l4a l4aVar = (l4a) ig9Var.a;
                    if (((j4a) arrayList.get(b)).a.h == m4aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    l4aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public wy0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(ig9 ig9Var, int i) {
    }

    private final void G(ig9 ig9Var, int i) {
    }
}
