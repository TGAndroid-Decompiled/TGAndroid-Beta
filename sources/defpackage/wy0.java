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
public final class wy0 extends fg9 {
    public final byte c;
    public final Object d;

    public wy0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = hh9Var.f;
                if (i != 1 && (i != 0 || ((b15) this.d).n1 != Integer.MAX_VALUE)) {
                    return false;
                }
                return true;
            case 5:
                return true;
            case 6:
                int i2 = hh9Var.f;
                if (i2 != 0 && i2 != 2) {
                    return false;
                }
                return true;
            case 7:
                if (hh9Var.f != 1) {
                    return false;
                }
                return true;
            case 8:
                int i3 = hh9Var.f;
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

    public final db7 E(int i) {
        a5a a5aVar = (a5a) this.d;
        int i2 = a5aVar.w;
        if (i >= i2 && i < a5aVar.x) {
            return (db7) a5aVar.e.get(i - i2);
        }
        int i3 = a5aVar.E;
        if (i >= i3 && i < a5aVar.F) {
            return (db7) a5aVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((v4b) this.d).N2;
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
                return ((kc4) obj).d.size();
            case 3:
                return ((sl4) obj).g3.size();
            case 4:
                ArrayList arrayList = ((b15) obj).j1;
                if (arrayList.isEmpty()) {
                    size = 0;
                } else {
                    size = arrayList.size() + 1;
                }
                return size + 1;
            case 5:
                return ((oc7) obj).c.size();
            case 6:
                return ((ky7) obj).h;
            case 7:
                return ((hu8) obj).W1;
            case 8:
                return ((a5a) obj).r;
            case 9:
                return ((o5a) obj).r.size();
            case 10:
                return ((v4b) obj).N2.length;
            case 11:
                return ((wac) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        iy7 iy7Var;
        switch (this.c) {
            case 6:
                ky7 ky7Var = (ky7) this.d;
                int i2 = ky7Var.E;
                if (i >= i2 && i < ky7Var.F) {
                    iy7Var = (iy7) ky7Var.b.get(i - i2);
                } else {
                    int i3 = ky7Var.n;
                    if (i >= i3 && i < ky7Var.r) {
                        iy7Var = (iy7) ky7Var.a.get(i - i3);
                    } else {
                        iy7Var = null;
                    }
                }
                if (iy7Var != null) {
                    return iy7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == ky7Var.y) {
                    return 2L;
                }
                if (i == ky7Var.s) {
                    return 3L;
                }
                if (i == ky7Var.w) {
                    return 4L;
                }
                if (i == ky7Var.x) {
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
                return ((ic4) ((kc4) obj).d.get(i)).a;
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
                ky7 ky7Var = (ky7) obj;
                if (i < ky7Var.E || i >= ky7Var.F) {
                    if (i == 0 || i == ky7Var.y) {
                        return 1;
                    }
                    if (i == ky7Var.s) {
                        return 2;
                    }
                    if (i == ky7Var.w || i == ky7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                hu8 hu8Var = (hu8) obj;
                if (i != hu8Var.X1) {
                    if (i >= hu8Var.Y1 && i < hu8Var.Z1) {
                        return hu8Var.V0();
                    }
                    if (i >= hu8Var.a2 && i < hu8Var.b2) {
                        return 1;
                    }
                    if (i == hu8Var.c2) {
                        return 2;
                    }
                    if (i == hu8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == hu8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                a5a a5aVar = (a5a) obj;
                if (i == a5aVar.s || i == a5aVar.y) {
                    return 0;
                }
                db7 E = E(i);
                if (E != null && E.K3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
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
        m5a m5aVar;
        u03 u03Var;
        float f4;
        int i2;
        byte b2 = this.c;
        iy7 iy7Var = null;
        boolean z8 = true;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                return;
            case 2:
                kc4 kc4Var = (kc4) obj;
                ArrayList arrayList = kc4Var.d;
                if (((ic4) arrayList.get(i)).a == 1) {
                    jc4 jc4Var = (jc4) hh9Var.a;
                    jc4Var.c.setColorFilter(new PorterDuffColorFilter(kc4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    jc4Var.c.setImageDrawable(kc4Var.getContext().getDrawable(((ic4) arrayList.get(i)).b));
                    jc4Var.a.setText(((ic4) arrayList.get(i)).c);
                    jc4Var.b.setText(((ic4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((rl4) hh9Var).v.setData((ql4) ((sl4) obj).g3.get(i));
                return;
            case 4:
                b15 b15Var = (b15) obj;
                HashSet hashSet = b15Var.p1;
                int i3 = hh9Var.f;
                View view = hh9Var.a;
                if (i3 == 2) {
                    view.requestLayout();
                    return;
                } else if (i == 0) {
                    z05 z05Var = (z05) view;
                    t05 t05Var = z05Var.a;
                    b15 b15Var2 = z05Var.c;
                    Object obj2 = b15.N1;
                    t05Var.setChecked(b15Var2.y0());
                    return;
                } else {
                    x05 x05Var = (x05) b15Var.j1.get(i - 1);
                    y05 y05Var = (y05) view;
                    mf0 mf0Var = y05Var.b;
                    TextView textView2 = y05Var.f;
                    TextView textView3 = y05Var.e;
                    t05 t05Var2 = y05Var.a;
                    b15 b15Var3 = y05Var.h;
                    HashSet hashSet2 = b15Var3.k1;
                    byte b3 = b15Var3.h1;
                    t05Var2.setChecked(hashSet2.contains(Long.valueOf(x05Var.a)));
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = x05Var.e;
                    a15 a15Var = y05Var.c;
                    if (stargiftattributebackdrop != null) {
                        a15Var.setVisibility(0);
                        mf0Var.setVisibility(8);
                        a15Var.c = x05Var.e;
                        a15Var.a.setShader(null);
                        a15Var.invalidate();
                        textView = textView3;
                    } else {
                        a15Var.setVisibility(8);
                        mf0Var.setVisibility(0);
                        TLRPC.Document document = x05Var.d;
                        if (document != null) {
                            textView = textView3;
                            mf0Var.k(vt5.b(document), "56_56_firstframe", vt5.c(xf4.x(document.thumbs, bm.M(56.0f), false, null, false), document), "56_56", ls3.f(document, gyb.U6, 0.3f, null), document);
                        } else {
                            textView = textView3;
                            mf0Var.c();
                        }
                    }
                    String str = x05Var.b;
                    if (str == null) {
                        str = "";
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    if (x05Var.c >= 0 && b3 != 0) {
                        b = b3;
                        if (b != 2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) Integer.toString(x05Var.c));
                            spannableStringBuilder.setSpan(new hic(bm.o()), length, spannableStringBuilder.length(), 33);
                        }
                    } else {
                        b = b3;
                    }
                    y05Var.d.setText(spannableStringBuilder);
                    if (b == 0 && x05Var.j) {
                        textView.setVisibility(0);
                        textView.setText(ki6.M0(2131750043, null).toUpperCase());
                        textView.setTypeface(bm.o());
                        textView.setTextColor(gyb.u0(gyb.Bi, b15Var3.H0));
                        textView.setBackground(gyb.Y(bm.M(4.4f), gyb.u0(gyb.xi, b15Var3.H0)));
                        textView.setTranslationY(bm.M(1.0f));
                    } else if (b == 1 && !TextUtils.isEmpty(x05Var.f)) {
                        textView.setTypeface(null);
                        textView.setTranslationY(0.0f);
                        textView.setVisibility(0);
                        textView.setText(x05Var.f);
                        Integer num = x05Var.g;
                        if (num != null) {
                            u0 = num.intValue();
                        } else {
                            u0 = gyb.u0(gyb.C6, b15Var3.H0);
                        }
                        textView.setTextColor(u0);
                        int M = bm.M(7.0f);
                        if (x05Var.g != null) {
                            f = 0.15f;
                        } else {
                            f = 0.13f;
                        }
                        textView.setBackground(gyb.Y(M, gyb.p1(f, u0)));
                    } else {
                        textView.setVisibility(8);
                    }
                    if (b15Var3.B0()) {
                        textView2.setVisibility(0);
                        double d2 = x05Var.h;
                        if (d2 >= 0.0d) {
                            if (d2 >= 100.0d) {
                                d = ki6.E(Math.round(d2), ',');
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
                    if (b15Var.B0() && x05Var.h < 0.0d && b15Var.l1 != null && !hashSet.contains(Long.valueOf(x05Var.a))) {
                        hashSet.add(Long.valueOf(x05Var.a));
                        xp1 xp1Var = b15Var.l1;
                        km9 km9Var = (km9) xp1Var.c;
                        b15 b15Var4 = (b15) xp1Var.e;
                        long j = xp1Var.b;
                        HashMap hashMap = (HashMap) xp1Var.f;
                        km9Var.getClass();
                        if (!((boolean[]) xp1Var.d)[0]) {
                            b15Var4.p1.remove(Long.valueOf(x05Var.a));
                            return;
                        }
                        TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
                        getresalestargifts.gift_id = j;
                        getresalestargifts.offset = "";
                        getresalestargifts.limit = 1;
                        getresalestargifts.sort_by_price = true;
                        km9Var.d.x(getresalestargifts);
                        getresalestargifts.flags |= 8;
                        TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                        stargiftattributeidmodel.document_id = x05Var.a;
                        getresalestargifts.attributes.add(stargiftattributeidmodel);
                        km9Var.L.add(Integer.valueOf(km9Var.getConnectionsManager().sendRequest(getresalestargifts, new kw8(hashMap, x05Var, b15Var4, (byte) 7))));
                        return;
                    }
                    return;
                }
            case 5:
                oc7 oc7Var = (oc7) obj;
                ((nc7) hh9Var.a).a((TLObject) oc7Var.c.get(i), ((Integer) oc7Var.b.get(i)).intValue(), false);
                return;
            case 6:
                ky7 ky7Var = (ky7) obj;
                cyb cybVar = ky7Var.f;
                int i4 = hh9Var.f;
                View view2 = hh9Var.a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            y43 y43Var = (y43) view2;
                            Drawable drawable = y43Var.getContext().getResources().getDrawable(2131232585);
                            Drawable drawable2 = y43Var.getContext().getResources().getDrawable(2131232586);
                            int i5 = gyb.H6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            izb.x(y43Var, drawable, i5, cybVar, mode);
                            izb.x(y43Var, drawable2, gyb.e7, cybVar, mode);
                            lp2 lp2Var = new lp2(drawable, drawable2);
                            y43Var.a.l(ki6.M0(2131743361, null), false);
                            y43Var.b.setImageDrawable(lp2Var);
                            y43Var.c = false;
                            return;
                        }
                        return;
                    }
                    yl5 yl5Var = (yl5) view2;
                    if (i == 0) {
                        yl5Var.setText(ki6.M0(2131743767, null));
                        return;
                    } else if (i == ky7Var.y) {
                        yl5Var.setText(ki6.M0(2131743845, null));
                        return;
                    } else {
                        return;
                    }
                }
                jy7 jy7Var = (jy7) view2;
                int i6 = ky7Var.E;
                if (i >= i6 && i < ky7Var.F) {
                    iy7Var = (iy7) ky7Var.b.get(i - i6);
                }
                int i7 = ky7Var.n;
                if (i >= i7 && i < ky7Var.r) {
                    iy7Var = (iy7) ky7Var.a.get(i - i7);
                }
                if (iy7Var != null) {
                    if (jy7Var.e == iy7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (iy7Var == ky7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (ky7Var.J.get(iy7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    jy7Var.e = iy7Var;
                    jy7Var.a.setText(iy7Var.f);
                    if (i == ky7Var.F - 1) {
                        z8 = false;
                    }
                    jy7Var.d = z8;
                    jy7Var.b.a(z2, z);
                    jy7Var.c.a(z3, z);
                    return;
                }
                return;
            case 7:
                View view3 = hh9Var.a;
                hu8 hu8Var = (hu8) obj;
                int i8 = hu8Var.a2;
                if (i >= i8 && i < hu8Var.b2) {
                    vt8 vt8Var = (vt8) view3;
                    qu8 qu8Var = (qu8) hu8Var.O1.get(i - i8);
                    if (i == hu8Var.b2 - 1) {
                        z8 = false;
                    }
                    vt8Var.a(qu8Var, z8);
                    return;
                } else if (i >= hu8Var.Y1 && i < hu8Var.Z1) {
                    hu8Var.W0(view3);
                    return;
                } else {
                    return;
                }
            case 8:
                a5a a5aVar = (a5a) obj;
                rk4 rk4Var = a5aVar.K;
                int i9 = hh9Var.f;
                View view4 = hh9Var.a;
                if (i9 == 0) {
                    yb5 yb5Var = (yb5) view4;
                    if (i == a5aVar.s) {
                        String M03 = ki6.M0(2131751303, null);
                        boolean equals = yb5Var.getText().equals(M03);
                        boolean z9 = a5aVar.I;
                        if (equals) {
                            if (z9) {
                                M02 = ki6.M0(2131747075, null);
                            } else {
                                M02 = ki6.M0(2131745692, null);
                            }
                            boolean z10 = a5aVar.I;
                            mj mjVar = yb5Var.b;
                            mjVar.c(M02, true, z10);
                            mjVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M0 = ki6.M0(2131747075, null);
                        } else {
                            M0 = ki6.M0(2131745692, null);
                        }
                        yb5Var.b(M03, M0, new z4a(this));
                        return;
                    } else if (i == a5aVar.y) {
                        yb5Var.b(ki6.M0(2131746004, null), ki6.M0(2131745129, null), new su8(this, (byte) 18));
                        return;
                    } else {
                        return;
                    }
                }
                db7 E = E(i);
                if (E != null) {
                    if (a5aVar.J.u() && i >= a5aVar.w && i < a5aVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        x4a x4aVar = (x4a) view4;
                        izb.h(gyb.X5, null, x4aVar);
                        loa loaVar = x4aVar.a;
                        if (loaVar.getMessage() == null) {
                            f12 = 0;
                        } else {
                            f12 = loaVar.getMessage().f1();
                        }
                        loaVar.c(E, true);
                        int f13 = loaVar.getMessage().f1();
                        rk4Var.a = db7.B0(loaVar.getMessage().k);
                        rk4Var.b = f13;
                        boolean b4 = a5aVar.J.b(rk4Var);
                        if (f12 == E.f1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        loaVar.b(b4, z6);
                        if (f12 != E.f1()) {
                            z8 = false;
                        }
                        if (loaVar.P != z4) {
                            loaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f3 = 1.0f;
                                } else {
                                    f3 = 0.0f;
                                }
                                loaVar.Q = f3;
                            }
                            loaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        hoa hoaVar = (hoa) view4;
                        if (hoaVar.getMessage() == null) {
                            f1 = 0;
                        } else {
                            f1 = hoaVar.getMessage().f1();
                        }
                        hoaVar.f(E, true);
                        int f14 = hoaVar.getMessage().f1();
                        rk4Var.a = db7.B0(hoaVar.getMessage().k);
                        rk4Var.b = f14;
                        boolean b5 = a5aVar.J.b(rk4Var);
                        if (f1 == E.f1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        hoaVar.e(b5, z5);
                        if (f1 != E.f1()) {
                            z8 = false;
                        }
                        if (hoaVar.e0 != z4) {
                            hoaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f2 = 1.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                hoaVar.f0 = f2;
                            }
                            hoaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = hh9Var.a;
                o5a o5aVar = (o5a) obj;
                ArrayList arrayList2 = o5aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    l5a l5aVar = (l5a) arrayList2.get(i);
                    n5a n5aVar = (n5a) view5;
                    ae9 ae9Var = n5aVar.d;
                    if (ae9Var != null && ae9Var.equals(l5aVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = l5aVar.a.g();
                        tL_reactionCount.count = l5aVar.b;
                        o5a o5aVar2 = n5aVar.s;
                        m5a m5aVar2 = new m5a(n5aVar, o5aVar2.a, n5aVar, tL_reactionCount, o5aVar2.c);
                        n5aVar.a = m5aVar2;
                        m5aVar2.E.d(bm.M(29.0f), bm.M(100.0f));
                        m5aVar = n5aVar.a;
                        m5aVar.p = true;
                        m5aVar.R = true;
                    } else {
                        m5aVar = n5aVar.a;
                        m5aVar.v = l5aVar.b;
                    }
                    n5aVar.d = l5aVar.a;
                    if (!z7) {
                        m5aVar.e = m5aVar.z;
                    }
                    m5aVar.z = bm.M(44.33f);
                    n5aVar.a.t = !TextUtils.isEmpty(l5aVar.c);
                    m5a m5aVar3 = n5aVar.a;
                    boolean z11 = m5aVar3.t;
                    io ioVar = m5aVar3.F;
                    if (z11) {
                        ioVar.t(ry3.m(l5aVar.c, ioVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (ioVar != null) {
                        ioVar.t("", !z7, true);
                    }
                    n5aVar.a.getClass();
                    n5aVar.a.E.c(l5aVar.b, !z7);
                    m5a m5aVar4 = n5aVar.a;
                    if (m5aVar4.E != null && (m5aVar4.v > 0 || m5aVar4.t)) {
                        float f5 = m5aVar4.z;
                        int ceil = (int) Math.ceil(u03Var.l);
                        if (n5aVar.a.t) {
                            f4 = 4.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        float M2 = bm.M(f4) + ceil;
                        m5a m5aVar5 = n5aVar.a;
                        m5aVar4.z = (int) (M2 + m5aVar5.F.d + f5);
                        m5aVar4 = m5aVar5;
                    }
                    if (z7) {
                        m5aVar4.e = m5aVar4.z;
                    }
                    m5aVar4.A = bm.M(28.0f);
                    m5a m5aVar6 = n5aVar.a;
                    m5aVar6.o = n5aVar.e;
                    if (n5aVar.r) {
                        m5aVar6.a();
                    }
                    if (!z7) {
                        n5aVar.requestLayout();
                    }
                    n5a n5aVar2 = (n5a) view5;
                    if (l5aVar.a.h != o5aVar.h) {
                        z8 = false;
                    }
                    n5aVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((v4b) obj).N2;
                xy0 xy0Var = (xy0) hh9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (xy0Var.a != i10) {
                    xy0Var.a = i10;
                    xy0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                uac uacVar = (uac) hh9Var.a;
                tac tacVar = (tac) ((wac) obj).U.get(i);
                wac wacVar = uacVar.s;
                mf0 mf0Var2 = uacVar.a;
                tac tacVar2 = uacVar.e;
                if (tacVar2 == null || tacVar2.a != tacVar.a || !Objects.equals(tacVar2.b, tacVar.b)) {
                    z8 = false;
                }
                if (wacVar.a0 >= 1.0f && wacVar.k0 == null) {
                    uacVar.setScaleX(1.0f);
                    uacVar.setScaleY(1.0f);
                    uacVar.setAlpha(1.0f);
                }
                uacVar.e = tacVar;
                if (!z8) {
                    mf0Var2.setAnimatedEmojiDrawable(null);
                    uacVar.h = null;
                    uacVar.n = 0;
                    if (tacVar.a != 0) {
                        uacVar.f = null;
                        mf0Var2.setVisibility(0);
                        qm qmVar = new qm(3, wacVar.a, tacVar.a);
                        uacVar.h = qmVar;
                        mf0Var2.setAnimatedEmojiDrawable(qmVar);
                    } else {
                        if (tacVar.b.booleanValue()) {
                            i2 = 2131743549;
                        } else {
                            i2 = 2131743548;
                        }
                        uacVar.f = ki6.M0(i2, null);
                        mf0Var2.setVisibility(8);
                    }
                    uacVar.setContentDescription(uacVar.f);
                }
                uacVar.a(z8);
                uacVar.requestLayout();
                uacVar.invalidate();
                return;
            default:
                ((c7d) hh9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        View y05Var;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        yl5 yl5Var;
        int intValue;
        int i8;
        gu8 gu8Var;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new hh9(((yy0) obj).O1);
            case 1:
                yh3 yh3Var = (yh3) obj;
                if (i == 0) {
                    linearLayout = yh3Var.U1;
                } else if (i == 2) {
                    View view2 = yh3Var.V1;
                    tg9 tg9Var = new tg9(-1, -2);
                    int i11 = yh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) tg9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) tg9Var).rightMargin = i11;
                    view2.setLayoutParams(tg9Var);
                    linearLayout = view2;
                } else {
                    qvb qvbVar = new qvb(viewGroup.getContext());
                    qvbVar.setFixedSize(12);
                    int i12 = gyb.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(gyb.v0(null, i12, false));
                    izb.x(qvbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    lp2 lp2Var = new lp2(colorDrawable, gyb.W0(viewGroup.getContext(), 2131231236, gyb.V6));
                    lp2Var.x = true;
                    qvbVar.setBackgroundDrawable(lp2Var);
                    linearLayout = qvbVar;
                }
                return new hh9(linearLayout);
            case 2:
                kc4 kc4Var = (kc4) obj;
                cyb cybVar = kc4Var.a;
                if (i == 0) {
                    view = new hc4(kc4Var, kc4Var.getContext());
                } else if (i == 2) {
                    view = new yn4(kc4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = kc4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, l3f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(bm.o());
                    izb.X(textView, gyb.A6, cybVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, l3f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    izb.X(textView2, gyb.s6, cybVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, l3f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return g37.h(view, view, -1, -2);
            case 3:
                pl4 pl4Var = new pl4(viewGroup.getContext(), ((sl4) obj).o2);
                ?? hh9Var = new hh9(pl4Var);
                hh9Var.v = pl4Var;
                pl4Var.setLayoutParams(new tg9(-2, bm.M(30.0f)));
                return hh9Var;
            case 4:
                b15 b15Var = (b15) obj;
                if (i == 2) {
                    w05 w05Var = new w05(b15Var, viewGroup.getContext());
                    w05Var.setLayoutParams(new tg9(-1, -2));
                    return new hh9(w05Var);
                }
                if (i == 0) {
                    y05Var = new z05(b15Var, viewGroup.getContext());
                } else {
                    y05Var = new y05(b15Var, viewGroup.getContext());
                }
                y05Var.setLayoutParams(new tg9(-1, bm.M(44.0f)));
                return new hh9(y05Var);
            case 5:
                nc7 nc7Var = new nc7(viewGroup.getContext());
                nc7Var.setLayoutParams(new tg9(-1, bm.M(50.0f)));
                return new hh9(nc7Var);
            case 6:
                cyb cybVar2 = ((ky7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            yl5 yl5Var2 = new yl5(context2, cybVar2);
                            izb.h(gyb.X5, cybVar2, yl5Var2);
                            yl5Var = yl5Var2;
                        } else {
                            yl5Var = new cma(context2, (ss9) null);
                        }
                    } else {
                        y43 y43Var = new y43(70, cybVar2, context2);
                        y43Var.d = (byte) 61;
                        izb.h(gyb.X5, cybVar2, y43Var);
                        yl5Var = y43Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    izb.O(radioButton, gyb.a7, gyb.b7, cybVar2);
                    boolean z = ki6.a0;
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
                    frameLayout3.addView(radioButton, l3f.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    yi2 yi2Var = new yi2(24, cybVar2, context2);
                    frameLayout3.c = yi2Var;
                    int i15 = gyb.X5;
                    yi2Var.b(-1, i15, gyb.e7);
                    yi2Var.setDrawUnchecked(false);
                    yi2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = ki6.a0;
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
                    frameLayout3.addView(yi2Var, l3f.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    yi2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    izb.X(textView3, gyb.A6, cybVar2);
                    ft8.x(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (ki6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = ki6.a0;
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
                    frameLayout3.addView(textView3, l3f.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    izb.h(i15, cybVar2, frameLayout3);
                    yl5Var = frameLayout3;
                }
                return g37.h(yl5Var, yl5Var, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                hu8 hu8Var = (hu8) obj;
                View X0 = hu8Var.X0(context3, i);
                if (X0 != null) {
                    return g37.h(X0, X0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    gu8Var = new gu8(this, context3, hu8Var.H0);
                                } else {
                                    pvb pvbVar = new pvb(context3, hu8Var.H0);
                                    pvbVar.setBackground(true);
                                    String M0 = ki6.M0(2131749418, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = gyb.Rc;
                                    pvbVar.setText(bm.J2(bm.Q2(M0, i19, 0, new Runnable(this) {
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
                                                    v11.u(((hu8) wy0Var.d).k2.getParentActivity(), ki6.M0(2131743752, null));
                                                    return;
                                                default:
                                                    v11.u(((hu8) wy0Var.d).k2.getParentActivity(), ki6.M0(2131746425, null));
                                                    return;
                                            }
                                        }
                                    }, null), bm.Q2(ki6.M0(2131749419, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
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
                                                    v11.u(((hu8) wy0Var.d).k2.getParentActivity(), ki6.M0(2131743752, null));
                                                    return;
                                                default:
                                                    v11.u(((hu8) wy0Var.d).k2.getParentActivity(), ki6.M0(2131746425, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    gu8Var = pvbVar;
                                }
                            } else {
                                gu8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            gu8Var = new n82(context3, (byte) 20);
                        }
                    } else {
                        int i20 = gyb.U6;
                        cma cmaVar = new cma(context3, gyb.u0(i20, hu8Var.H0), 0);
                        izb.h(i20, hu8Var.H0, cmaVar);
                        gu8Var = cmaVar;
                    }
                } else {
                    uyb uybVar = new uyb((byte) 9, context3, this);
                    hu8Var.j2 = uybVar;
                    uybVar.setOrientation(1);
                    View view3 = hu8Var.s2;
                    if (view3 == null) {
                        hu8Var.i2 = new gc4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = gyb.vk;
                        canvas.drawColor(hp2.f(0.5f, gyb.u0(i21, hu8Var.H0), gyb.u0(gyb.b5, hu8Var.H0)));
                        hu8Var.i2.setBackgroundBitmap(createBitmap);
                        zw4 zw4Var = hu8Var.i2.b;
                        zw4Var.z = i21;
                        zw4Var.A = gyb.uk;
                        zw4Var.b();
                        uybVar.addView(hu8Var.i2, l3f.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) hu8Var.s2.getParent()).removeView(hu8Var.s2);
                        }
                        hu8Var.U0(uybVar);
                    }
                    if (hu8Var.E2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        hu8Var.E2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = hu8Var.l2;
                        if (num == null) {
                            intValue = gyb.u0(gyb.p6, hu8Var.H0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        hu8Var.F2 = new id6[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            hu8Var.F2[i22] = new k31(context3, hu8Var.H0, (byte) 5);
                            id6 id6Var = hu8Var.F2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            id6Var.setVisibility(i8);
                            hu8Var.F2[i22].setTextSize(1, 16.0f);
                            hu8Var.F2[i22].setTypeface(bm.o());
                            hu8Var.F2[i22].setGravity(1);
                            izb.X(hu8Var.F2[i22], gyb.A6, hu8Var.H0);
                            izb.G(hu8Var.F2[i22], gyb.D6, hu8Var.H0);
                            hu8Var.E2.addView(hu8Var.F2[i22], l3f.c(-2.0f, -1));
                        }
                    }
                    if (hu8Var.E2.getParent() != null) {
                        ((ViewGroup) hu8Var.E2.getParent()).removeView(hu8Var.E2);
                    }
                    uybVar.addView(hu8Var.E2, l3f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (hu8Var.G2 == null) {
                        id6 id6Var2 = new id6(hu8Var.getContext(), hu8Var.H0);
                        hu8Var.G2 = id6Var2;
                        id6Var2.setTextSize(1, 14.0f);
                        hu8Var.G2.setGravity(1);
                        izb.X(hu8Var.G2, gyb.A6, hu8Var.H0);
                        izb.G(hu8Var.G2, gyb.D6, hu8Var.H0);
                    }
                    if (hu8Var.G2.getParent() != null) {
                        ((ViewGroup) hu8Var.G2.getParent()).removeView(hu8Var.G2);
                    }
                    uybVar.addView(hu8Var.G2, l3f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    hu8Var.Z0(false);
                    hu8Var.h2 = new yb(context3, (byte) 5);
                    v86 v86Var = new v86((byte) 14, context3, this);
                    v86Var.setClipChildren(false);
                    v86Var.addView(hu8Var.h2);
                    v86Var.addView(uybVar);
                    gc4 gc4Var = hu8Var.i2;
                    gu8Var = v86Var;
                    if (gc4Var != null) {
                        gc4Var.setStarParticlesView(hu8Var.h2);
                        gu8Var = v86Var;
                    }
                }
                gu8Var.setLayoutParams(new tg9(-1, -2));
                hu8Var.T0(i, gu8Var);
                return new hh9(gu8Var);
            case 8:
                if (i == 0) {
                    frameLayout = new yb5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context4);
                    loa loaVar = new loa(2, null, context4);
                    frameLayout5.a = loaVar;
                    loaVar.r.setVisibility(8);
                    frameLayout5.addView(loaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new hoa(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new tg9(-1, -2));
                return new hh9(frameLayout);
            case 9:
                o5a o5aVar = (o5a) obj;
                return new hh9(new n5a(o5aVar, o5aVar.getContext()));
            case 10:
                ?? view4 = new View(((v4b) obj).getContext());
                view4.a = 0;
                return new hh9(view4);
            case 11:
                uac uacVar = new uac((wac) obj, viewGroup.getContext());
                uacVar.setLayoutParams(new tg9(-2, -1));
                return new hh9(uacVar);
            default:
                g7d g7dVar = (g7d) obj;
                return new hh9(new c7d(g7dVar.F, g7dVar.c));
        }
    }

    @Override
    public final void y(hh9 hh9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                o5a o5aVar = (o5a) this.d;
                ArrayList arrayList = o5aVar.r;
                int b = hh9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    n5a n5aVar = (n5a) hh9Var.a;
                    if (((l5a) arrayList.get(b)).a.h == o5aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    n5aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void F(hh9 hh9Var, int i) {
    }

    private final void G(hh9 hh9Var, int i) {
    }
}
