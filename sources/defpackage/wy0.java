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
public final class wy0 extends xe9 {
    public final byte c;
    public final Object d;

    public wy0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = zf9Var.f;
                if (i != 1 && (i != 0 || ((g05) this.d).n1 != Integer.MAX_VALUE)) {
                    return false;
                }
                return true;
            case 5:
                return true;
            case 6:
                int i2 = zf9Var.f;
                if (i2 != 0 && i2 != 2) {
                    return false;
                }
                return true;
            case 7:
                if (zf9Var.f != 1) {
                    return false;
                }
                return true;
            case 8:
                int i3 = zf9Var.f;
                if (i3 != 1 && i3 != 2) {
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

    public final ca7 E(int i) {
        p3a p3aVar = (p3a) this.d;
        int i2 = p3aVar.w;
        if (i >= i2 && i < p3aVar.x) {
            return (ca7) p3aVar.e.get(i - i2);
        }
        int i3 = p3aVar.E;
        if (i >= i3 && i < p3aVar.F) {
            return (ca7) p3aVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((d3b) this.d).N2;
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
                if (((mh3) obj).X1.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((tb4) obj).d.size();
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
                return ((nb7) obj).c.size();
            case 6:
                return ((hx7) obj).h;
            case 7:
                return ((bt8) obj).W1;
            case 8:
                return ((p3a) obj).r;
            case 9:
                return ((d4a) obj).r.size();
            case 10:
                return ((d3b) obj).N2.length;
            case 11:
                return ((s8c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        fx7 fx7Var;
        switch (this.c) {
            case 6:
                hx7 hx7Var = (hx7) this.d;
                int i2 = hx7Var.E;
                if (i >= i2 && i < hx7Var.F) {
                    fx7Var = (fx7) hx7Var.b.get(i - i2);
                } else {
                    int i3 = hx7Var.n;
                    if (i >= i3 && i < hx7Var.r) {
                        fx7Var = (fx7) hx7Var.a.get(i - i3);
                    } else {
                        fx7Var = null;
                    }
                }
                if (fx7Var != null) {
                    return fx7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == hx7Var.y) {
                    return 2L;
                }
                if (i == hx7Var.s) {
                    return 3L;
                }
                if (i == hx7Var.w) {
                    return 4L;
                }
                if (i == hx7Var.x) {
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
                return ((rb4) ((tb4) obj).d.get(i)).a;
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
                hx7 hx7Var = (hx7) obj;
                if (i < hx7Var.E || i >= hx7Var.F) {
                    if (i == 0 || i == hx7Var.y) {
                        return 1;
                    }
                    if (i == hx7Var.s) {
                        return 2;
                    }
                    if (i == hx7Var.w || i == hx7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                bt8 bt8Var = (bt8) obj;
                if (i != bt8Var.X1) {
                    if (i >= bt8Var.Y1 && i < bt8Var.Z1) {
                        return bt8Var.V0();
                    }
                    if (i >= bt8Var.a2 && i < bt8Var.b2) {
                        return 1;
                    }
                    if (i == bt8Var.c2) {
                        return 2;
                    }
                    if (i == bt8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == bt8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                p3a p3aVar = (p3a) obj;
                if (i == p3aVar.s || i == p3aVar.y) {
                    return 0;
                }
                ca7 E = E(i);
                if (E != null && E.J3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        TextView textView;
        byte b;
        int w0;
        float f;
        String d;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int f1;
        boolean z5;
        float f2;
        int f12;
        boolean z6;
        float f3;
        String M0;
        String M02;
        boolean z7;
        b4a b4aVar;
        h03 h03Var;
        float f4;
        int i2;
        byte b2 = this.c;
        fx7 fx7Var = null;
        boolean z8 = true;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                return;
            case 2:
                tb4 tb4Var = (tb4) obj;
                ArrayList arrayList = tb4Var.d;
                if (((rb4) arrayList.get(i)).a == 1) {
                    sb4 sb4Var = (sb4) zf9Var.a;
                    sb4Var.c.setColorFilter(new PorterDuffColorFilter(tb4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    sb4Var.c.setImageDrawable(tb4Var.getContext().getDrawable(((rb4) arrayList.get(i)).b));
                    sb4Var.a.setText(((rb4) arrayList.get(i)).c);
                    sb4Var.b.setText(((rb4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((cl4) zf9Var).v.setData((bl4) ((dl4) obj).g3.get(i));
                return;
            case 4:
                g05 g05Var = (g05) obj;
                HashSet hashSet = g05Var.p1;
                int i3 = zf9Var.f;
                View view = zf9Var.a;
                if (i3 == 2) {
                    view.requestLayout();
                    return;
                } else if (i == 0) {
                    e05 e05Var = (e05) view;
                    yz4 yz4Var = e05Var.a;
                    g05 g05Var2 = e05Var.c;
                    Object obj2 = g05.N1;
                    yz4Var.setChecked(g05Var2.y0());
                    return;
                } else {
                    c05 c05Var = (c05) g05Var.j1.get(i - 1);
                    d05 d05Var = (d05) view;
                    lf0 lf0Var = d05Var.b;
                    TextView textView2 = d05Var.f;
                    TextView textView3 = d05Var.e;
                    yz4 yz4Var2 = d05Var.a;
                    g05 g05Var3 = d05Var.h;
                    HashSet hashSet2 = g05Var3.k1;
                    byte b3 = g05Var3.h1;
                    yz4Var2.setChecked(hashSet2.contains(Long.valueOf(c05Var.a)));
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = c05Var.e;
                    f05 f05Var = d05Var.c;
                    if (stargiftattributebackdrop != null) {
                        f05Var.setVisibility(0);
                        lf0Var.setVisibility(8);
                        f05Var.c = c05Var.e;
                        f05Var.a.setShader(null);
                        f05Var.invalidate();
                        textView = textView3;
                    } else {
                        f05Var.setVisibility(8);
                        lf0Var.setVisibility(0);
                        TLRPC.Document document = c05Var.d;
                        if (document != null) {
                            textView = textView3;
                            lf0Var.k(vs5.b(document), "56_56_firstframe", vs5.c(gf4.x(document.thumbs, am.M(56.0f), false, null, false), document), "56_56", ur3.f(document, jwb.a7, 0.3f, null), document);
                        } else {
                            textView = textView3;
                            lf0Var.c();
                        }
                    }
                    String str = c05Var.b;
                    if (str == null) {
                        str = "";
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    if (c05Var.c >= 0 && b3 != 0) {
                        b = b3;
                        if (b != 2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) Integer.toString(c05Var.c));
                            spannableStringBuilder.setSpan(new dgc(am.o()), length, spannableStringBuilder.length(), 33);
                        }
                    } else {
                        b = b3;
                    }
                    d05Var.d.setText(spannableStringBuilder);
                    if (b == 0 && c05Var.j) {
                        textView.setVisibility(0);
                        textView.setText(jh6.M0(2131750047, null).toUpperCase());
                        textView.setTypeface(am.o());
                        textView.setTextColor(jwb.w0(jwb.Hi, g05Var3.H0));
                        textView.setBackground(jwb.b0(am.M(4.4f), jwb.w0(jwb.Di, g05Var3.H0)));
                        textView.setTranslationY(am.M(1.0f));
                    } else if (b == 1 && !TextUtils.isEmpty(c05Var.f)) {
                        textView.setTypeface(null);
                        textView.setTranslationY(0.0f);
                        textView.setVisibility(0);
                        textView.setText(c05Var.f);
                        Integer num = c05Var.g;
                        if (num != null) {
                            w0 = num.intValue();
                        } else {
                            w0 = jwb.w0(jwb.I6, g05Var3.H0);
                        }
                        textView.setTextColor(w0);
                        int M = am.M(7.0f);
                        if (c05Var.g != null) {
                            f = 0.15f;
                        } else {
                            f = 0.13f;
                        }
                        textView.setBackground(jwb.b0(M, jwb.r1(f, w0)));
                    } else {
                        textView.setVisibility(8);
                    }
                    if (g05Var3.B0()) {
                        textView2.setVisibility(0);
                        double d2 = c05Var.h;
                        if (d2 >= 0.0d) {
                            if (d2 >= 100.0d) {
                                d = jh6.E(Math.round(d2), ',');
                            } else {
                                double round = Math.round(d2 * 10.0d) / 10.0d;
                                if (round == Math.floor(round)) {
                                    d = Long.toString((long) round);
                                } else {
                                    d = Double.toString(round);
                                }
                            }
                            textView2.setText(d);
                            textView2.setAlpha(1.0f);
                        } else if (d2 == -2.0d) {
                            textView2.setText("—");
                            textView2.setAlpha(0.5f);
                        } else {
                            textView2.setText("…");
                            textView2.setAlpha(0.5f);
                        }
                    } else {
                        textView2.setVisibility(8);
                    }
                    if (g05Var.B0() && c05Var.h < 0.0d && g05Var.l1 != null && !hashSet.contains(Long.valueOf(c05Var.a))) {
                        hashSet.add(Long.valueOf(c05Var.a));
                        yp1 yp1Var = g05Var.l1;
                        bl9 bl9Var = (bl9) yp1Var.c;
                        g05 g05Var4 = (g05) yp1Var.e;
                        long j = yp1Var.b;
                        HashMap hashMap = (HashMap) yp1Var.f;
                        bl9Var.getClass();
                        if (!((boolean[]) yp1Var.d)[0]) {
                            g05Var4.p1.remove(Long.valueOf(c05Var.a));
                            return;
                        }
                        TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
                        getresalestargifts.gift_id = j;
                        getresalestargifts.offset = "";
                        getresalestargifts.limit = 1;
                        getresalestargifts.sort_by_price = true;
                        bl9Var.d.w(getresalestargifts);
                        getresalestargifts.flags |= 8;
                        TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                        stargiftattributeidmodel.document_id = c05Var.a;
                        getresalestargifts.attributes.add(stargiftattributeidmodel);
                        bl9Var.J.add(Integer.valueOf(bl9Var.getConnectionsManager().sendRequest(getresalestargifts, new fv8(hashMap, c05Var, g05Var4, (byte) 7))));
                        return;
                    }
                    return;
                }
            case 5:
                nb7 nb7Var = (nb7) obj;
                ((mb7) zf9Var.a).a((TLObject) nb7Var.c.get(i), ((Integer) nb7Var.b.get(i)).intValue(), false);
                return;
            case 6:
                hx7 hx7Var = (hx7) obj;
                ewb ewbVar = hx7Var.f;
                int i4 = zf9Var.f;
                View view2 = zf9Var.a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            l43 l43Var = (l43) view2;
                            Drawable drawable = l43Var.getContext().getResources().getDrawable(2131232585);
                            Drawable drawable2 = l43Var.getContext().getResources().getDrawable(2131232586);
                            int i5 = jwb.N6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            hxb.x(l43Var, drawable, i5, ewbVar, mode);
                            hxb.x(l43Var, drawable2, jwb.k7, ewbVar, mode);
                            zo2 zo2Var = new zo2(drawable, drawable2);
                            l43Var.a.l(jh6.M0(2131743377, null), false);
                            l43Var.b.setImageDrawable(zo2Var);
                            l43Var.c = false;
                            return;
                        }
                        return;
                    }
                    yk5 yk5Var = (yk5) view2;
                    if (i == 0) {
                        yk5Var.setText(jh6.M0(2131743783, null));
                        return;
                    } else if (i == hx7Var.y) {
                        yk5Var.setText(jh6.M0(2131743861, null));
                        return;
                    } else {
                        return;
                    }
                }
                gx7 gx7Var = (gx7) view2;
                int i6 = hx7Var.E;
                if (i >= i6 && i < hx7Var.F) {
                    fx7Var = (fx7) hx7Var.b.get(i - i6);
                }
                int i7 = hx7Var.n;
                if (i >= i7 && i < hx7Var.r) {
                    fx7Var = (fx7) hx7Var.a.get(i - i7);
                }
                if (fx7Var != null) {
                    if (gx7Var.e == fx7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (fx7Var == hx7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (hx7Var.J.get(fx7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    gx7Var.e = fx7Var;
                    gx7Var.a.setText(fx7Var.f);
                    if (i == hx7Var.F - 1) {
                        z8 = false;
                    }
                    gx7Var.d = z8;
                    gx7Var.b.a(z2, z);
                    gx7Var.c.a(z3, z);
                    return;
                }
                return;
            case 7:
                View view3 = zf9Var.a;
                bt8 bt8Var = (bt8) obj;
                int i8 = bt8Var.a2;
                if (i >= i8 && i < bt8Var.b2) {
                    ps8 ps8Var = (ps8) view3;
                    kt8 kt8Var = (kt8) bt8Var.O1.get(i - i8);
                    if (i == bt8Var.b2 - 1) {
                        z8 = false;
                    }
                    ps8Var.a(kt8Var, z8);
                    return;
                } else if (i >= bt8Var.Y1 && i < bt8Var.Z1) {
                    bt8Var.W0(view3);
                    return;
                } else {
                    return;
                }
            case 8:
                p3a p3aVar = (p3a) obj;
                ck4 ck4Var = p3aVar.K;
                int i9 = zf9Var.f;
                View view4 = zf9Var.a;
                if (i9 == 0) {
                    ab5 ab5Var = (ab5) view4;
                    if (i == p3aVar.s) {
                        String M03 = jh6.M0(2131751303, null);
                        boolean equals = ab5Var.getText().equals(M03);
                        boolean z9 = p3aVar.I;
                        if (equals) {
                            if (z9) {
                                M02 = jh6.M0(2131747091, null);
                            } else {
                                M02 = jh6.M0(2131745708, null);
                            }
                            boolean z10 = p3aVar.I;
                            lj ljVar = ab5Var.b;
                            ljVar.c(M02, true, z10);
                            ljVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M0 = jh6.M0(2131747091, null);
                        } else {
                            M0 = jh6.M0(2131745708, null);
                        }
                        ab5Var.b(M03, M0, new o3a(this));
                        return;
                    } else if (i == p3aVar.y) {
                        ab5Var.b(jh6.M0(2131746020, null), jh6.M0(2131745145, null), new mt8(this, (byte) 19));
                        return;
                    } else {
                        return;
                    }
                }
                ca7 E = E(i);
                if (E != null) {
                    if (p3aVar.J.U() && i >= p3aVar.w && i < p3aVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        m3a m3aVar = (m3a) view4;
                        hxb.h(jwb.d6, null, m3aVar);
                        wma wmaVar = m3aVar.a;
                        if (wmaVar.getMessage() == null) {
                            f12 = 0;
                        } else {
                            f12 = wmaVar.getMessage().f1();
                        }
                        wmaVar.c(E, true);
                        int f13 = wmaVar.getMessage().f1();
                        ck4Var.a = ca7.B0(wmaVar.getMessage().k);
                        ck4Var.b = f13;
                        boolean e = p3aVar.J.e(ck4Var);
                        if (f12 == E.f1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        wmaVar.b(e, z6);
                        if (f12 != E.f1()) {
                            z8 = false;
                        }
                        if (wmaVar.P != z4) {
                            wmaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f3 = 1.0f;
                                } else {
                                    f3 = 0.0f;
                                }
                                wmaVar.Q = f3;
                            }
                            wmaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        rma rmaVar = (rma) view4;
                        if (rmaVar.getMessage() == null) {
                            f1 = 0;
                        } else {
                            f1 = rmaVar.getMessage().f1();
                        }
                        rmaVar.f(E, true);
                        int f14 = rmaVar.getMessage().f1();
                        ck4Var.a = ca7.B0(rmaVar.getMessage().k);
                        ck4Var.b = f14;
                        boolean e2 = p3aVar.J.e(ck4Var);
                        if (f1 == E.f1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        rmaVar.e(e2, z5);
                        if (f1 != E.f1()) {
                            z8 = false;
                        }
                        if (rmaVar.e0 != z4) {
                            rmaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f2 = 1.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                rmaVar.f0 = f2;
                            }
                            rmaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = zf9Var.a;
                d4a d4aVar = (d4a) obj;
                ArrayList arrayList2 = d4aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    a4a a4aVar = (a4a) arrayList2.get(i);
                    c4a c4aVar = (c4a) view5;
                    sc9 sc9Var = c4aVar.d;
                    if (sc9Var != null && sc9Var.equals(a4aVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = a4aVar.a.g();
                        tL_reactionCount.count = a4aVar.b;
                        d4a d4aVar2 = c4aVar.s;
                        b4a b4aVar2 = new b4a(c4aVar, d4aVar2.a, c4aVar, tL_reactionCount, d4aVar2.c);
                        c4aVar.a = b4aVar2;
                        b4aVar2.E.d(am.M(29.0f), am.M(100.0f));
                        b4aVar = c4aVar.a;
                        b4aVar.p = true;
                        b4aVar.R = true;
                    } else {
                        b4aVar = c4aVar.a;
                        b4aVar.v = a4aVar.b;
                    }
                    c4aVar.d = a4aVar.a;
                    if (!z7) {
                        b4aVar.e = b4aVar.z;
                    }
                    b4aVar.z = am.M(44.33f);
                    c4aVar.a.t = !TextUtils.isEmpty(a4aVar.c);
                    b4a b4aVar3 = c4aVar.a;
                    boolean z11 = b4aVar3.t;
                    ho hoVar = b4aVar3.F;
                    if (z11) {
                        hoVar.t(ay3.m(a4aVar.c, hoVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (hoVar != null) {
                        hoVar.t("", !z7, true);
                    }
                    c4aVar.a.getClass();
                    c4aVar.a.E.c(a4aVar.b, !z7);
                    b4a b4aVar4 = c4aVar.a;
                    if (b4aVar4.E != null && (b4aVar4.v > 0 || b4aVar4.t)) {
                        float f5 = b4aVar4.z;
                        int ceil = (int) Math.ceil(h03Var.m);
                        if (c4aVar.a.t) {
                            f4 = 4.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        float M2 = am.M(f4) + ceil;
                        b4a b4aVar5 = c4aVar.a;
                        b4aVar4.z = (int) (M2 + b4aVar5.F.d + f5);
                        b4aVar4 = b4aVar5;
                    }
                    if (z7) {
                        b4aVar4.e = b4aVar4.z;
                    }
                    b4aVar4.A = am.M(28.0f);
                    b4a b4aVar6 = c4aVar.a;
                    b4aVar6.o = c4aVar.e;
                    if (c4aVar.r) {
                        b4aVar6.a();
                    }
                    if (!z7) {
                        c4aVar.requestLayout();
                    }
                    c4a c4aVar2 = (c4a) view5;
                    if (a4aVar.a.h != d4aVar.h) {
                        z8 = false;
                    }
                    c4aVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((d3b) obj).N2;
                xy0 xy0Var = (xy0) zf9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (xy0Var.a != i10) {
                    xy0Var.a = i10;
                    xy0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                q8c q8cVar = (q8c) zf9Var.a;
                p8c p8cVar = (p8c) ((s8c) obj).U.get(i);
                s8c s8cVar = q8cVar.s;
                lf0 lf0Var2 = q8cVar.a;
                p8c p8cVar2 = q8cVar.e;
                if (p8cVar2 == null || p8cVar2.a != p8cVar.a || !Objects.equals(p8cVar2.b, p8cVar.b)) {
                    z8 = false;
                }
                if (s8cVar.a0 >= 1.0f && s8cVar.k0 == null) {
                    q8cVar.setScaleX(1.0f);
                    q8cVar.setScaleY(1.0f);
                    q8cVar.setAlpha(1.0f);
                }
                q8cVar.e = p8cVar;
                if (!z8) {
                    lf0Var2.setAnimatedEmojiDrawable(null);
                    q8cVar.h = null;
                    q8cVar.n = 0;
                    if (p8cVar.a != 0) {
                        q8cVar.f = null;
                        lf0Var2.setVisibility(0);
                        pm pmVar = new pm(3, s8cVar.a, p8cVar.a);
                        q8cVar.h = pmVar;
                        lf0Var2.setAnimatedEmojiDrawable(pmVar);
                    } else {
                        if (p8cVar.b.booleanValue()) {
                            i2 = 2131743565;
                        } else {
                            i2 = 2131743564;
                        }
                        q8cVar.f = jh6.M0(i2, null);
                        lf0Var2.setVisibility(8);
                    }
                    q8cVar.setContentDescription(q8cVar.f);
                }
                q8cVar.a(z8);
                q8cVar.requestLayout();
                q8cVar.invalidate();
                return;
            default:
                ((v4d) zf9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        View d05Var;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        yk5 yk5Var;
        int intValue;
        int i8;
        at8 at8Var;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new zf9(((yy0) obj).O1);
            case 1:
                mh3 mh3Var = (mh3) obj;
                if (i == 0) {
                    linearLayout = mh3Var.U1;
                } else if (i == 2) {
                    View view2 = mh3Var.V1;
                    lf9 lf9Var = new lf9(-1, -2);
                    int i11 = mh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) lf9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) lf9Var).rightMargin = i11;
                    view2.setLayoutParams(lf9Var);
                    linearLayout = view2;
                } else {
                    rtb rtbVar = new rtb(viewGroup.getContext());
                    rtbVar.setFixedSize(12);
                    int i12 = jwb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(jwb.x0(null, i12, false));
                    hxb.x(rtbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    zo2 zo2Var = new zo2(colorDrawable, jwb.X0(viewGroup.getContext(), 2131231236, jwb.b7));
                    zo2Var.x = true;
                    rtbVar.setBackgroundDrawable(zo2Var);
                    linearLayout = rtbVar;
                }
                return new zf9(linearLayout);
            case 2:
                tb4 tb4Var = (tb4) obj;
                ewb ewbVar = tb4Var.a;
                if (i == 0) {
                    view = new qb4(tb4Var, tb4Var.getContext());
                } else if (i == 2) {
                    view = new hn4(tb4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = tb4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, b1f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(am.o());
                    hxb.X(textView, jwb.G6, ewbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, b1f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    hxb.X(textView2, jwb.y6, ewbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, b1f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return xz6.h(view, view, -1, -2);
            case 3:
                al4 al4Var = new al4(viewGroup.getContext(), ((dl4) obj).o2);
                ?? zf9Var = new zf9(al4Var);
                zf9Var.v = al4Var;
                al4Var.setLayoutParams(new lf9(-2, am.M(30.0f)));
                return zf9Var;
            case 4:
                g05 g05Var = (g05) obj;
                if (i == 2) {
                    b05 b05Var = new b05(g05Var, viewGroup.getContext());
                    b05Var.setLayoutParams(new lf9(-1, -2));
                    return new zf9(b05Var);
                }
                if (i == 0) {
                    d05Var = new e05(g05Var, viewGroup.getContext());
                } else {
                    d05Var = new d05(g05Var, viewGroup.getContext());
                }
                d05Var.setLayoutParams(new lf9(-1, am.M(44.0f)));
                return new zf9(d05Var);
            case 5:
                mb7 mb7Var = new mb7(viewGroup.getContext());
                mb7Var.setLayoutParams(new lf9(-1, am.M(50.0f)));
                return new zf9(mb7Var);
            case 6:
                ewb ewbVar2 = ((hx7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            yk5 yk5Var2 = new yk5(context2, ewbVar2);
                            hxb.h(jwb.d6, ewbVar2, yk5Var2);
                            yk5Var = yk5Var2;
                        } else {
                            yk5Var = new mka(context2, (gp9) null);
                        }
                    } else {
                        l43 l43Var = new l43(70, ewbVar2, context2);
                        l43Var.d = (byte) 61;
                        hxb.h(jwb.d6, ewbVar2, l43Var);
                        yk5Var = l43Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(am.M(20.0f));
                    hxb.O(radioButton, jwb.g7, jwb.h7, ewbVar2);
                    boolean z = jh6.a0;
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
                    frameLayout3.addView(radioButton, b1f.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    mi2 mi2Var = new mi2(24, ewbVar2, context2);
                    frameLayout3.c = mi2Var;
                    int i15 = jwb.d6;
                    mi2Var.b(-1, i15, jwb.k7);
                    mi2Var.setDrawUnchecked(false);
                    mi2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = jh6.a0;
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
                    frameLayout3.addView(mi2Var, b1f.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    mi2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    hxb.X(textView3, jwb.G6, ewbVar2);
                    zr8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (jh6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = jh6.a0;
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
                    frameLayout3.addView(textView3, b1f.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    hxb.h(i15, ewbVar2, frameLayout3);
                    yk5Var = frameLayout3;
                }
                return xz6.h(yk5Var, yk5Var, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                bt8 bt8Var = (bt8) obj;
                View X0 = bt8Var.X0(context3, i);
                if (X0 != null) {
                    return xz6.h(X0, X0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    at8Var = new at8(this, context3, bt8Var.H0);
                                } else {
                                    qtb qtbVar = new qtb(context3, bt8Var.H0);
                                    qtbVar.setBackground(true);
                                    String M0 = jh6.M0(2131749427, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = jwb.Xc;
                                    qtbVar.setText(am.J2(am.Q2(M0, i19, 0, new Runnable(this) {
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
                                                    v11.u(((bt8) wy0Var.d).k2.getParentActivity(), jh6.M0(2131743768, null));
                                                    return;
                                                default:
                                                    v11.u(((bt8) wy0Var.d).k2.getParentActivity(), jh6.M0(2131746441, null));
                                                    return;
                                            }
                                        }
                                    }, null), am.Q2(jh6.M0(2131749428, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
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
                                                    v11.u(((bt8) wy0Var.d).k2.getParentActivity(), jh6.M0(2131743768, null));
                                                    return;
                                                default:
                                                    v11.u(((bt8) wy0Var.d).k2.getParentActivity(), jh6.M0(2131746441, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    at8Var = qtbVar;
                                }
                            } else {
                                at8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            at8Var = new n82(context3, (byte) 20);
                        }
                    } else {
                        int i20 = jwb.a7;
                        mka mkaVar = new mka(context3, jwb.w0(i20, bt8Var.H0), 0);
                        hxb.h(i20, bt8Var.H0, mkaVar);
                        at8Var = mkaVar;
                    }
                } else {
                    xwb xwbVar = new xwb((byte) 9, context3, this);
                    bt8Var.j2 = xwbVar;
                    xwbVar.setOrientation(1);
                    View view3 = bt8Var.s2;
                    if (view3 == null) {
                        bt8Var.i2 = new pb4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = jwb.Bk;
                        canvas.drawColor(vo2.f(0.5f, jwb.w0(i21, bt8Var.H0), jwb.w0(jwb.h5, bt8Var.H0)));
                        bt8Var.i2.setBackgroundBitmap(createBitmap);
                        hw4 hw4Var = bt8Var.i2.b;
                        hw4Var.z = i21;
                        hw4Var.A = jwb.Ak;
                        hw4Var.b();
                        xwbVar.addView(bt8Var.i2, b1f.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) bt8Var.s2.getParent()).removeView(bt8Var.s2);
                        }
                        bt8Var.U0(xwbVar);
                    }
                    if (bt8Var.E2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        bt8Var.E2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = bt8Var.l2;
                        if (num == null) {
                            intValue = jwb.w0(jwb.v6, bt8Var.H0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        bt8Var.F2 = new hc6[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            bt8Var.F2[i22] = new k31(context3, bt8Var.H0, (byte) 5);
                            hc6 hc6Var = bt8Var.F2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            hc6Var.setVisibility(i8);
                            bt8Var.F2[i22].setTextSize(1, 16.0f);
                            bt8Var.F2[i22].setTypeface(am.o());
                            bt8Var.F2[i22].setGravity(1);
                            hxb.X(bt8Var.F2[i22], jwb.G6, bt8Var.H0);
                            hxb.G(bt8Var.F2[i22], jwb.J6, bt8Var.H0);
                            bt8Var.E2.addView(bt8Var.F2[i22], b1f.c(-2.0f, -1));
                        }
                    }
                    if (bt8Var.E2.getParent() != null) {
                        ((ViewGroup) bt8Var.E2.getParent()).removeView(bt8Var.E2);
                    }
                    xwbVar.addView(bt8Var.E2, b1f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (bt8Var.G2 == null) {
                        hc6 hc6Var2 = new hc6(bt8Var.getContext(), bt8Var.H0);
                        bt8Var.G2 = hc6Var2;
                        hc6Var2.setTextSize(1, 14.0f);
                        bt8Var.G2.setGravity(1);
                        hxb.X(bt8Var.G2, jwb.G6, bt8Var.H0);
                        hxb.G(bt8Var.G2, jwb.J6, bt8Var.H0);
                    }
                    if (bt8Var.G2.getParent() != null) {
                        ((ViewGroup) bt8Var.G2.getParent()).removeView(bt8Var.G2);
                    }
                    xwbVar.addView(bt8Var.G2, b1f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    bt8Var.Z0(false);
                    bt8Var.h2 = new xb(context3, (byte) 5);
                    u76 u76Var = new u76((byte) 14, context3, this);
                    u76Var.setClipChildren(false);
                    u76Var.addView(bt8Var.h2);
                    u76Var.addView(xwbVar);
                    pb4 pb4Var = bt8Var.i2;
                    at8Var = u76Var;
                    if (pb4Var != null) {
                        pb4Var.setStarParticlesView(bt8Var.h2);
                        at8Var = u76Var;
                    }
                }
                at8Var.setLayoutParams(new lf9(-1, -2));
                bt8Var.T0(i, at8Var);
                return new zf9(at8Var);
            case 8:
                if (i == 0) {
                    frameLayout = new ab5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context4);
                    wma wmaVar = new wma(2, null, context4);
                    frameLayout5.a = wmaVar;
                    wmaVar.r.setVisibility(8);
                    frameLayout5.addView(wmaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new rma(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new lf9(-1, -2));
                return new zf9(frameLayout);
            case 9:
                d4a d4aVar = (d4a) obj;
                return new zf9(new c4a(d4aVar, d4aVar.getContext()));
            case 10:
                ?? view4 = new View(((d3b) obj).getContext());
                view4.a = 0;
                return new zf9(view4);
            case 11:
                q8c q8cVar = new q8c((s8c) obj, viewGroup.getContext());
                q8cVar.setLayoutParams(new lf9(-2, -1));
                return new zf9(q8cVar);
            default:
                z4d z4dVar = (z4d) obj;
                return new zf9(new v4d(z4dVar.F, z4dVar.c));
        }
    }

    @Override
    public final void y(zf9 zf9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                d4a d4aVar = (d4a) this.d;
                ArrayList arrayList = d4aVar.r;
                int b = zf9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    c4a c4aVar = (c4a) zf9Var.a;
                    if (((a4a) arrayList.get(b)).a.h == d4aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c4aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void F(zf9 zf9Var, int i) {
    }

    private final void G(zf9 zf9Var, int i) {
    }
}
