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
public final class wy0 extends zf9 {
    public final byte c;
    public final Object d;

    public wy0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = bh9Var.f;
                if (i != 1 && (i != 0 || ((w05) this.d).n1 != Integer.MAX_VALUE)) {
                    return false;
                }
                return true;
            case 5:
                return true;
            case 6:
                int i2 = bh9Var.f;
                if (i2 != 0 && i2 != 2) {
                    return false;
                }
                return true;
            case 7:
                if (bh9Var.f != 1) {
                    return false;
                }
                return true;
            case 8:
                int i3 = bh9Var.f;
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

    public final xa7 E(int i) {
        u4a u4aVar = (u4a) this.d;
        int i2 = u4aVar.w;
        if (i >= i2 && i < u4aVar.x) {
            return (xa7) u4aVar.e.get(i - i2);
        }
        int i3 = u4aVar.E;
        if (i >= i3 && i < u4aVar.F) {
            return (xa7) u4aVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((p4b) this.d).N2;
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
                if (((yh3) obj).X1.h()) {
                    return 1;
                }
                return 3;
            case 2:
                return ((hc4) obj).d.size();
            case 3:
                return ((pl4) obj).g3.size();
            case 4:
                ArrayList arrayList = ((w05) obj).j1;
                if (arrayList.isEmpty()) {
                    size = 0;
                } else {
                    size = arrayList.size() + 1;
                }
                return size + 1;
            case 5:
                return ((hc7) obj).c.size();
            case 6:
                return ((ey7) obj).h;
            case 7:
                return ((bu8) obj).W1;
            case 8:
                return ((u4a) obj).r;
            case 9:
                return ((i5a) obj).r.size();
            case 10:
                return ((p4b) obj).N2.length;
            case 11:
                return ((lac) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        cy7 cy7Var;
        switch (this.c) {
            case 6:
                ey7 ey7Var = (ey7) this.d;
                int i2 = ey7Var.E;
                if (i >= i2 && i < ey7Var.F) {
                    cy7Var = (cy7) ey7Var.b.get(i - i2);
                } else {
                    int i3 = ey7Var.n;
                    if (i >= i3 && i < ey7Var.r) {
                        cy7Var = (cy7) ey7Var.a.get(i - i3);
                    } else {
                        cy7Var = null;
                    }
                }
                if (cy7Var != null) {
                    return cy7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == ey7Var.y) {
                    return 2L;
                }
                if (i == ey7Var.s) {
                    return 3L;
                }
                if (i == ey7Var.w) {
                    return 4L;
                }
                if (i == ey7Var.x) {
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
                return ((fc4) ((hc4) obj).d.get(i)).a;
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
                ey7 ey7Var = (ey7) obj;
                if (i < ey7Var.E || i >= ey7Var.F) {
                    if (i == 0 || i == ey7Var.y) {
                        return 1;
                    }
                    if (i == ey7Var.s) {
                        return 2;
                    }
                    if (i == ey7Var.w || i == ey7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                bu8 bu8Var = (bu8) obj;
                if (i != bu8Var.X1) {
                    if (i >= bu8Var.Y1 && i < bu8Var.Z1) {
                        return bu8Var.V0();
                    }
                    if (i >= bu8Var.a2 && i < bu8Var.b2) {
                        return 1;
                    }
                    if (i == bu8Var.c2) {
                        return 2;
                    }
                    if (i == bu8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == bu8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                u4a u4aVar = (u4a) obj;
                if (i == u4aVar.s || i == u4aVar.y) {
                    return 0;
                }
                xa7 E = E(i);
                if (E != null && E.K3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        TextView textView;
        byte b;
        int u0;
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
        g5a g5aVar;
        u03 u03Var;
        float f4;
        int i2;
        byte b2 = this.c;
        cy7 cy7Var = null;
        boolean z8 = true;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                return;
            case 2:
                hc4 hc4Var = (hc4) obj;
                ArrayList arrayList = hc4Var.d;
                if (((fc4) arrayList.get(i)).a == 1) {
                    gc4 gc4Var = (gc4) bh9Var.a;
                    gc4Var.c.setColorFilter(new PorterDuffColorFilter(hc4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    gc4Var.c.setImageDrawable(hc4Var.getContext().getDrawable(((fc4) arrayList.get(i)).b));
                    gc4Var.a.setText(((fc4) arrayList.get(i)).c);
                    gc4Var.b.setText(((fc4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((ol4) bh9Var).v.setData((nl4) ((pl4) obj).g3.get(i));
                return;
            case 4:
                w05 w05Var = (w05) obj;
                HashSet hashSet = w05Var.p1;
                int i3 = bh9Var.f;
                View view = bh9Var.a;
                if (i3 == 2) {
                    view.requestLayout();
                    return;
                } else if (i == 0) {
                    u05 u05Var = (u05) view;
                    o05 o05Var = u05Var.a;
                    w05 w05Var2 = u05Var.c;
                    Object obj2 = w05.N1;
                    o05Var.setChecked(w05Var2.y0());
                    return;
                } else {
                    s05 s05Var = (s05) w05Var.j1.get(i - 1);
                    t05 t05Var = (t05) view;
                    mf0 mf0Var = t05Var.b;
                    TextView textView2 = t05Var.f;
                    TextView textView3 = t05Var.e;
                    o05 o05Var2 = t05Var.a;
                    w05 w05Var3 = t05Var.h;
                    HashSet hashSet2 = w05Var3.k1;
                    byte b3 = w05Var3.h1;
                    o05Var2.setChecked(hashSet2.contains(Long.valueOf(s05Var.a)));
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = s05Var.e;
                    v05 v05Var = t05Var.c;
                    if (stargiftattributebackdrop != null) {
                        v05Var.setVisibility(0);
                        mf0Var.setVisibility(8);
                        v05Var.c = s05Var.e;
                        v05Var.a.setShader(null);
                        v05Var.invalidate();
                        textView = textView3;
                    } else {
                        v05Var.setVisibility(8);
                        mf0Var.setVisibility(0);
                        TLRPC.Document document = s05Var.d;
                        if (document != null) {
                            textView = textView3;
                            mf0Var.k(qt5.b(document), "56_56_firstframe", qt5.c(uf4.x(document.thumbs, bm.M(56.0f), false, null, false), document), "56_56", is3.f(document, vxb.U6, 0.3f, null), document);
                        } else {
                            textView = textView3;
                            mf0Var.c();
                        }
                    }
                    String str = s05Var.b;
                    if (str == null) {
                        str = "";
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    if (s05Var.c >= 0 && b3 != 0) {
                        b = b3;
                        if (b != 2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) Integer.toString(s05Var.c));
                            spannableStringBuilder.setSpan(new whc(bm.o()), length, spannableStringBuilder.length(), 33);
                        }
                    } else {
                        b = b3;
                    }
                    t05Var.d.setText(spannableStringBuilder);
                    if (b == 0 && s05Var.j) {
                        textView.setVisibility(0);
                        textView.setText(fi6.M0(2131750043, null).toUpperCase());
                        textView.setTypeface(bm.o());
                        textView.setTextColor(vxb.u0(vxb.Bi, w05Var3.H0));
                        textView.setBackground(vxb.Y(bm.M(4.4f), vxb.u0(vxb.xi, w05Var3.H0)));
                        textView.setTranslationY(bm.M(1.0f));
                    } else if (b == 1 && !TextUtils.isEmpty(s05Var.f)) {
                        textView.setTypeface(null);
                        textView.setTranslationY(0.0f);
                        textView.setVisibility(0);
                        textView.setText(s05Var.f);
                        Integer num = s05Var.g;
                        if (num != null) {
                            u0 = num.intValue();
                        } else {
                            u0 = vxb.u0(vxb.C6, w05Var3.H0);
                        }
                        textView.setTextColor(u0);
                        int M = bm.M(7.0f);
                        if (s05Var.g != null) {
                            f = 0.15f;
                        } else {
                            f = 0.13f;
                        }
                        textView.setBackground(vxb.Y(M, vxb.p1(f, u0)));
                    } else {
                        textView.setVisibility(8);
                    }
                    if (w05Var3.B0()) {
                        textView2.setVisibility(0);
                        double d2 = s05Var.h;
                        if (d2 >= 0.0d) {
                            if (d2 >= 100.0d) {
                                d = fi6.E(Math.round(d2), ',');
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
                    if (w05Var.B0() && s05Var.h < 0.0d && w05Var.l1 != null && !hashSet.contains(Long.valueOf(s05Var.a))) {
                        hashSet.add(Long.valueOf(s05Var.a));
                        xp1 xp1Var = w05Var.l1;
                        em9 em9Var = (em9) xp1Var.c;
                        w05 w05Var4 = (w05) xp1Var.e;
                        long j = xp1Var.b;
                        HashMap hashMap = (HashMap) xp1Var.f;
                        em9Var.getClass();
                        if (!((boolean[]) xp1Var.d)[0]) {
                            w05Var4.p1.remove(Long.valueOf(s05Var.a));
                            return;
                        }
                        TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
                        getresalestargifts.gift_id = j;
                        getresalestargifts.offset = "";
                        getresalestargifts.limit = 1;
                        getresalestargifts.sort_by_price = true;
                        em9Var.d.x(getresalestargifts);
                        getresalestargifts.flags |= 8;
                        TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                        stargiftattributeidmodel.document_id = s05Var.a;
                        getresalestargifts.attributes.add(stargiftattributeidmodel);
                        em9Var.L.add(Integer.valueOf(em9Var.getConnectionsManager().sendRequest(getresalestargifts, new ew8(hashMap, s05Var, w05Var4, (byte) 7))));
                        return;
                    }
                    return;
                }
            case 5:
                hc7 hc7Var = (hc7) obj;
                ((gc7) bh9Var.a).a((TLObject) hc7Var.c.get(i), ((Integer) hc7Var.b.get(i)).intValue(), false);
                return;
            case 6:
                ey7 ey7Var = (ey7) obj;
                rxb rxbVar = ey7Var.f;
                int i4 = bh9Var.f;
                View view2 = bh9Var.a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            y43 y43Var = (y43) view2;
                            Drawable drawable = y43Var.getContext().getResources().getDrawable(2131232585);
                            Drawable drawable2 = y43Var.getContext().getResources().getDrawable(2131232586);
                            int i5 = vxb.H6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            xyb.x(y43Var, drawable, i5, rxbVar, mode);
                            xyb.x(y43Var, drawable2, vxb.e7, rxbVar, mode);
                            lp2 lp2Var = new lp2(drawable, drawable2);
                            y43Var.a.l(fi6.M0(2131743361, null), false);
                            y43Var.b.setImageDrawable(lp2Var);
                            y43Var.c = false;
                            return;
                        }
                        return;
                    }
                    tl5 tl5Var = (tl5) view2;
                    if (i == 0) {
                        tl5Var.setText(fi6.M0(2131743767, null));
                        return;
                    } else if (i == ey7Var.y) {
                        tl5Var.setText(fi6.M0(2131743845, null));
                        return;
                    } else {
                        return;
                    }
                }
                dy7 dy7Var = (dy7) view2;
                int i6 = ey7Var.E;
                if (i >= i6 && i < ey7Var.F) {
                    cy7Var = (cy7) ey7Var.b.get(i - i6);
                }
                int i7 = ey7Var.n;
                if (i >= i7 && i < ey7Var.r) {
                    cy7Var = (cy7) ey7Var.a.get(i - i7);
                }
                if (cy7Var != null) {
                    if (dy7Var.e == cy7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (cy7Var == ey7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (ey7Var.J.get(cy7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    dy7Var.e = cy7Var;
                    dy7Var.a.setText(cy7Var.f);
                    if (i == ey7Var.F - 1) {
                        z8 = false;
                    }
                    dy7Var.d = z8;
                    dy7Var.b.a(z2, z);
                    dy7Var.c.a(z3, z);
                    return;
                }
                return;
            case 7:
                View view3 = bh9Var.a;
                bu8 bu8Var = (bu8) obj;
                int i8 = bu8Var.a2;
                if (i >= i8 && i < bu8Var.b2) {
                    pt8 pt8Var = (pt8) view3;
                    ku8 ku8Var = (ku8) bu8Var.O1.get(i - i8);
                    if (i == bu8Var.b2 - 1) {
                        z8 = false;
                    }
                    pt8Var.a(ku8Var, z8);
                    return;
                } else if (i >= bu8Var.Y1 && i < bu8Var.Z1) {
                    bu8Var.W0(view3);
                    return;
                } else {
                    return;
                }
            case 8:
                u4a u4aVar = (u4a) obj;
                ok4 ok4Var = u4aVar.K;
                int i9 = bh9Var.f;
                View view4 = bh9Var.a;
                if (i9 == 0) {
                    sb5 sb5Var = (sb5) view4;
                    if (i == u4aVar.s) {
                        String M03 = fi6.M0(2131751303, null);
                        boolean equals = sb5Var.getText().equals(M03);
                        boolean z9 = u4aVar.I;
                        if (equals) {
                            if (z9) {
                                M02 = fi6.M0(2131747075, null);
                            } else {
                                M02 = fi6.M0(2131745692, null);
                            }
                            boolean z10 = u4aVar.I;
                            mj mjVar = sb5Var.b;
                            mjVar.c(M02, true, z10);
                            mjVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M0 = fi6.M0(2131747075, null);
                        } else {
                            M0 = fi6.M0(2131745692, null);
                        }
                        sb5Var.b(M03, M0, new t4a(this));
                        return;
                    } else if (i == u4aVar.y) {
                        sb5Var.b(fi6.M0(2131746004, null), fi6.M0(2131745129, null), new mu8(this, (byte) 18));
                        return;
                    } else {
                        return;
                    }
                }
                xa7 E = E(i);
                if (E != null) {
                    if (u4aVar.J.u() && i >= u4aVar.w && i < u4aVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        r4a r4aVar = (r4a) view4;
                        xyb.h(vxb.X5, null, r4aVar);
                        foa foaVar = r4aVar.a;
                        if (foaVar.getMessage() == null) {
                            f12 = 0;
                        } else {
                            f12 = foaVar.getMessage().f1();
                        }
                        foaVar.c(E, true);
                        int f13 = foaVar.getMessage().f1();
                        ok4Var.a = xa7.B0(foaVar.getMessage().k);
                        ok4Var.b = f13;
                        boolean b4 = u4aVar.J.b(ok4Var);
                        if (f12 == E.f1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        foaVar.b(b4, z6);
                        if (f12 != E.f1()) {
                            z8 = false;
                        }
                        if (foaVar.P != z4) {
                            foaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f3 = 1.0f;
                                } else {
                                    f3 = 0.0f;
                                }
                                foaVar.Q = f3;
                            }
                            foaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        boa boaVar = (boa) view4;
                        if (boaVar.getMessage() == null) {
                            f1 = 0;
                        } else {
                            f1 = boaVar.getMessage().f1();
                        }
                        boaVar.f(E, true);
                        int f14 = boaVar.getMessage().f1();
                        ok4Var.a = xa7.B0(boaVar.getMessage().k);
                        ok4Var.b = f14;
                        boolean b5 = u4aVar.J.b(ok4Var);
                        if (f1 == E.f1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        boaVar.e(b5, z5);
                        if (f1 != E.f1()) {
                            z8 = false;
                        }
                        if (boaVar.e0 != z4) {
                            boaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f2 = 1.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                boaVar.f0 = f2;
                            }
                            boaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = bh9Var.a;
                i5a i5aVar = (i5a) obj;
                ArrayList arrayList2 = i5aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    f5a f5aVar = (f5a) arrayList2.get(i);
                    h5a h5aVar = (h5a) view5;
                    ud9 ud9Var = h5aVar.d;
                    if (ud9Var != null && ud9Var.equals(f5aVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = f5aVar.a.g();
                        tL_reactionCount.count = f5aVar.b;
                        i5a i5aVar2 = h5aVar.s;
                        g5a g5aVar2 = new g5a(h5aVar, i5aVar2.a, h5aVar, tL_reactionCount, i5aVar2.c);
                        h5aVar.a = g5aVar2;
                        g5aVar2.E.d(bm.M(29.0f), bm.M(100.0f));
                        g5aVar = h5aVar.a;
                        g5aVar.p = true;
                        g5aVar.R = true;
                    } else {
                        g5aVar = h5aVar.a;
                        g5aVar.v = f5aVar.b;
                    }
                    h5aVar.d = f5aVar.a;
                    if (!z7) {
                        g5aVar.e = g5aVar.z;
                    }
                    g5aVar.z = bm.M(44.33f);
                    h5aVar.a.t = !TextUtils.isEmpty(f5aVar.c);
                    g5a g5aVar3 = h5aVar.a;
                    boolean z11 = g5aVar3.t;
                    io ioVar = g5aVar3.F;
                    if (z11) {
                        ioVar.t(oy3.m(f5aVar.c, ioVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (ioVar != null) {
                        ioVar.t("", !z7, true);
                    }
                    h5aVar.a.getClass();
                    h5aVar.a.E.c(f5aVar.b, !z7);
                    g5a g5aVar4 = h5aVar.a;
                    if (g5aVar4.E != null && (g5aVar4.v > 0 || g5aVar4.t)) {
                        float f5 = g5aVar4.z;
                        int ceil = (int) Math.ceil(u03Var.l);
                        if (h5aVar.a.t) {
                            f4 = 4.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        float M2 = bm.M(f4) + ceil;
                        g5a g5aVar5 = h5aVar.a;
                        g5aVar4.z = (int) (M2 + g5aVar5.F.d + f5);
                        g5aVar4 = g5aVar5;
                    }
                    if (z7) {
                        g5aVar4.e = g5aVar4.z;
                    }
                    g5aVar4.A = bm.M(28.0f);
                    g5a g5aVar6 = h5aVar.a;
                    g5aVar6.o = h5aVar.e;
                    if (h5aVar.r) {
                        g5aVar6.a();
                    }
                    if (!z7) {
                        h5aVar.requestLayout();
                    }
                    h5a h5aVar2 = (h5a) view5;
                    if (f5aVar.a.h != i5aVar.h) {
                        z8 = false;
                    }
                    h5aVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((p4b) obj).N2;
                xy0 xy0Var = (xy0) bh9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (xy0Var.a != i10) {
                    xy0Var.a = i10;
                    xy0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                jac jacVar = (jac) bh9Var.a;
                iac iacVar = (iac) ((lac) obj).U.get(i);
                lac lacVar = jacVar.s;
                mf0 mf0Var2 = jacVar.a;
                iac iacVar2 = jacVar.e;
                if (iacVar2 == null || iacVar2.a != iacVar.a || !Objects.equals(iacVar2.b, iacVar.b)) {
                    z8 = false;
                }
                if (lacVar.a0 >= 1.0f && lacVar.k0 == null) {
                    jacVar.setScaleX(1.0f);
                    jacVar.setScaleY(1.0f);
                    jacVar.setAlpha(1.0f);
                }
                jacVar.e = iacVar;
                if (!z8) {
                    mf0Var2.setAnimatedEmojiDrawable(null);
                    jacVar.h = null;
                    jacVar.n = 0;
                    if (iacVar.a != 0) {
                        jacVar.f = null;
                        mf0Var2.setVisibility(0);
                        qm qmVar = new qm(3, lacVar.a, iacVar.a);
                        jacVar.h = qmVar;
                        mf0Var2.setAnimatedEmojiDrawable(qmVar);
                    } else {
                        if (iacVar.b.booleanValue()) {
                            i2 = 2131743549;
                        } else {
                            i2 = 2131743548;
                        }
                        jacVar.f = fi6.M0(i2, null);
                        mf0Var2.setVisibility(8);
                    }
                    jacVar.setContentDescription(jacVar.f);
                }
                jacVar.a(z8);
                jacVar.requestLayout();
                jacVar.invalidate();
                return;
            default:
                ((o6d) bh9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        View t05Var;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        tl5 tl5Var;
        int intValue;
        int i8;
        au8 au8Var;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new bh9(((yy0) obj).O1);
            case 1:
                yh3 yh3Var = (yh3) obj;
                if (i == 0) {
                    linearLayout = yh3Var.U1;
                } else if (i == 2) {
                    View view2 = yh3Var.V1;
                    ng9 ng9Var = new ng9(-1, -2);
                    int i11 = yh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) ng9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) ng9Var).rightMargin = i11;
                    view2.setLayoutParams(ng9Var);
                    linearLayout = view2;
                } else {
                    fvb fvbVar = new fvb(viewGroup.getContext());
                    fvbVar.setFixedSize(12);
                    int i12 = vxb.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(vxb.v0(null, i12, false));
                    xyb.x(fvbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    lp2 lp2Var = new lp2(colorDrawable, vxb.W0(viewGroup.getContext(), 2131231236, vxb.V6));
                    lp2Var.x = true;
                    fvbVar.setBackgroundDrawable(lp2Var);
                    linearLayout = fvbVar;
                }
                return new bh9(linearLayout);
            case 2:
                hc4 hc4Var = (hc4) obj;
                rxb rxbVar = hc4Var.a;
                if (i == 0) {
                    view = new ec4(hc4Var, hc4Var.getContext());
                } else if (i == 2) {
                    view = new vn4(hc4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = hc4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, x2f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(bm.o());
                    xyb.X(textView, vxb.A6, rxbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, x2f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    xyb.X(textView2, vxb.s6, rxbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, x2f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return a37.h(view, view, -1, -2);
            case 3:
                ml4 ml4Var = new ml4(viewGroup.getContext(), ((pl4) obj).o2);
                ?? bh9Var = new bh9(ml4Var);
                bh9Var.v = ml4Var;
                ml4Var.setLayoutParams(new ng9(-2, bm.M(30.0f)));
                return bh9Var;
            case 4:
                w05 w05Var = (w05) obj;
                if (i == 2) {
                    r05 r05Var = new r05(w05Var, viewGroup.getContext());
                    r05Var.setLayoutParams(new ng9(-1, -2));
                    return new bh9(r05Var);
                }
                if (i == 0) {
                    t05Var = new u05(w05Var, viewGroup.getContext());
                } else {
                    t05Var = new t05(w05Var, viewGroup.getContext());
                }
                t05Var.setLayoutParams(new ng9(-1, bm.M(44.0f)));
                return new bh9(t05Var);
            case 5:
                gc7 gc7Var = new gc7(viewGroup.getContext());
                gc7Var.setLayoutParams(new ng9(-1, bm.M(50.0f)));
                return new bh9(gc7Var);
            case 6:
                rxb rxbVar2 = ((ey7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            tl5 tl5Var2 = new tl5(context2, rxbVar2);
                            xyb.h(vxb.X5, rxbVar2, tl5Var2);
                            tl5Var = tl5Var2;
                        } else {
                            tl5Var = new wla(context2, (ms9) null);
                        }
                    } else {
                        y43 y43Var = new y43(70, rxbVar2, context2);
                        y43Var.d = (byte) 61;
                        xyb.h(vxb.X5, rxbVar2, y43Var);
                        tl5Var = y43Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    xyb.O(radioButton, vxb.a7, vxb.b7, rxbVar2);
                    boolean z = fi6.a0;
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
                    frameLayout3.addView(radioButton, x2f.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    yi2 yi2Var = new yi2(24, rxbVar2, context2);
                    frameLayout3.c = yi2Var;
                    int i15 = vxb.X5;
                    yi2Var.b(-1, i15, vxb.e7);
                    yi2Var.setDrawUnchecked(false);
                    yi2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = fi6.a0;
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
                    frameLayout3.addView(yi2Var, x2f.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    yi2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    xyb.X(textView3, vxb.A6, rxbVar2);
                    zs8.x(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (fi6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = fi6.a0;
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
                    frameLayout3.addView(textView3, x2f.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    xyb.h(i15, rxbVar2, frameLayout3);
                    tl5Var = frameLayout3;
                }
                return a37.h(tl5Var, tl5Var, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                bu8 bu8Var = (bu8) obj;
                View X0 = bu8Var.X0(context3, i);
                if (X0 != null) {
                    return a37.h(X0, X0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    au8Var = new au8(this, context3, bu8Var.H0);
                                } else {
                                    evb evbVar = new evb(context3, bu8Var.H0);
                                    evbVar.setBackground(true);
                                    String M0 = fi6.M0(2131749418, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = vxb.Rc;
                                    evbVar.setText(bm.J2(bm.Q2(M0, i19, 0, new Runnable(this) {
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
                                                    v11.u(((bu8) wy0Var.d).k2.getParentActivity(), fi6.M0(2131743752, null));
                                                    return;
                                                default:
                                                    v11.u(((bu8) wy0Var.d).k2.getParentActivity(), fi6.M0(2131746425, null));
                                                    return;
                                            }
                                        }
                                    }, null), bm.Q2(fi6.M0(2131749419, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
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
                                                    v11.u(((bu8) wy0Var.d).k2.getParentActivity(), fi6.M0(2131743752, null));
                                                    return;
                                                default:
                                                    v11.u(((bu8) wy0Var.d).k2.getParentActivity(), fi6.M0(2131746425, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    au8Var = evbVar;
                                }
                            } else {
                                au8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            au8Var = new n82(context3, (byte) 20);
                        }
                    } else {
                        int i20 = vxb.U6;
                        wla wlaVar = new wla(context3, vxb.u0(i20, bu8Var.H0), 0);
                        xyb.h(i20, bu8Var.H0, wlaVar);
                        au8Var = wlaVar;
                    }
                } else {
                    jyb jybVar = new jyb((byte) 9, context3, this);
                    bu8Var.j2 = jybVar;
                    jybVar.setOrientation(1);
                    View view3 = bu8Var.s2;
                    if (view3 == null) {
                        bu8Var.i2 = new dc4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = vxb.vk;
                        canvas.drawColor(hp2.f(0.5f, vxb.u0(i21, bu8Var.H0), vxb.u0(vxb.b5, bu8Var.H0)));
                        bu8Var.i2.setBackgroundBitmap(createBitmap);
                        uw4 uw4Var = bu8Var.i2.b;
                        uw4Var.z = i21;
                        uw4Var.A = vxb.uk;
                        uw4Var.b();
                        jybVar.addView(bu8Var.i2, x2f.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) bu8Var.s2.getParent()).removeView(bu8Var.s2);
                        }
                        bu8Var.U0(jybVar);
                    }
                    if (bu8Var.E2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        bu8Var.E2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = bu8Var.l2;
                        if (num == null) {
                            intValue = vxb.u0(vxb.p6, bu8Var.H0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        bu8Var.F2 = new dd6[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            bu8Var.F2[i22] = new k31(context3, bu8Var.H0, (byte) 5);
                            dd6 dd6Var = bu8Var.F2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            dd6Var.setVisibility(i8);
                            bu8Var.F2[i22].setTextSize(1, 16.0f);
                            bu8Var.F2[i22].setTypeface(bm.o());
                            bu8Var.F2[i22].setGravity(1);
                            xyb.X(bu8Var.F2[i22], vxb.A6, bu8Var.H0);
                            xyb.G(bu8Var.F2[i22], vxb.D6, bu8Var.H0);
                            bu8Var.E2.addView(bu8Var.F2[i22], x2f.c(-2.0f, -1));
                        }
                    }
                    if (bu8Var.E2.getParent() != null) {
                        ((ViewGroup) bu8Var.E2.getParent()).removeView(bu8Var.E2);
                    }
                    jybVar.addView(bu8Var.E2, x2f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (bu8Var.G2 == null) {
                        dd6 dd6Var2 = new dd6(bu8Var.getContext(), bu8Var.H0);
                        bu8Var.G2 = dd6Var2;
                        dd6Var2.setTextSize(1, 14.0f);
                        bu8Var.G2.setGravity(1);
                        xyb.X(bu8Var.G2, vxb.A6, bu8Var.H0);
                        xyb.G(bu8Var.G2, vxb.D6, bu8Var.H0);
                    }
                    if (bu8Var.G2.getParent() != null) {
                        ((ViewGroup) bu8Var.G2.getParent()).removeView(bu8Var.G2);
                    }
                    jybVar.addView(bu8Var.G2, x2f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    bu8Var.Z0(false);
                    bu8Var.h2 = new yb(context3, (byte) 5);
                    q86 q86Var = new q86((byte) 14, context3, this);
                    q86Var.setClipChildren(false);
                    q86Var.addView(bu8Var.h2);
                    q86Var.addView(jybVar);
                    dc4 dc4Var = bu8Var.i2;
                    au8Var = q86Var;
                    if (dc4Var != null) {
                        dc4Var.setStarParticlesView(bu8Var.h2);
                        au8Var = q86Var;
                    }
                }
                au8Var.setLayoutParams(new ng9(-1, -2));
                bu8Var.T0(i, au8Var);
                return new bh9(au8Var);
            case 8:
                if (i == 0) {
                    frameLayout = new sb5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context4);
                    foa foaVar = new foa(2, null, context4);
                    frameLayout5.a = foaVar;
                    foaVar.r.setVisibility(8);
                    frameLayout5.addView(foaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new boa(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new ng9(-1, -2));
                return new bh9(frameLayout);
            case 9:
                i5a i5aVar = (i5a) obj;
                return new bh9(new h5a(i5aVar, i5aVar.getContext()));
            case 10:
                ?? view4 = new View(((p4b) obj).getContext());
                view4.a = 0;
                return new bh9(view4);
            case 11:
                jac jacVar = new jac((lac) obj, viewGroup.getContext());
                jacVar.setLayoutParams(new ng9(-2, -1));
                return new bh9(jacVar);
            default:
                s6d s6dVar = (s6d) obj;
                return new bh9(new o6d(s6dVar.F, s6dVar.c));
        }
    }

    @Override
    public final void y(bh9 bh9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                i5a i5aVar = (i5a) this.d;
                ArrayList arrayList = i5aVar.r;
                int b = bh9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    h5a h5aVar = (h5a) bh9Var.a;
                    if (((f5a) arrayList.get(b)).a.h == i5aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    h5aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void F(bh9 bh9Var, int i) {
    }

    private final void G(bh9 bh9Var, int i) {
    }
}
