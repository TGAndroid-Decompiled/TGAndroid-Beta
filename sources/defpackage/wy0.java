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
public final class wy0 extends cg9 {
    public final byte c;
    public final Object d;

    public wy0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = eh9Var.f;
                if (i != 1 && (i != 0 || ((y05) this.d).n1 != Integer.MAX_VALUE)) {
                    return false;
                }
                return true;
            case 5:
                return true;
            case 6:
                int i2 = eh9Var.f;
                if (i2 != 0 && i2 != 2) {
                    return false;
                }
                return true;
            case 7:
                if (eh9Var.f != 1) {
                    return false;
                }
                return true;
            case 8:
                int i3 = eh9Var.f;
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

    public final ab7 E(int i) {
        x4a x4aVar = (x4a) this.d;
        int i2 = x4aVar.w;
        if (i >= i2 && i < x4aVar.x) {
            return (ab7) x4aVar.e.get(i - i2);
        }
        int i3 = x4aVar.E;
        if (i >= i3 && i < x4aVar.F) {
            return (ab7) x4aVar.f.get(i - i3);
        }
        return null;
    }

    public final void H(int i, int i2) {
        int[] iArr = ((s4b) this.d).N2;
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
                return ((jc4) obj).d.size();
            case 3:
                return ((rl4) obj).g3.size();
            case 4:
                ArrayList arrayList = ((y05) obj).j1;
                if (arrayList.isEmpty()) {
                    size = 0;
                } else {
                    size = arrayList.size() + 1;
                }
                return size + 1;
            case 5:
                return ((lc7) obj).c.size();
            case 6:
                return ((hy7) obj).h;
            case 7:
                return ((eu8) obj).W1;
            case 8:
                return ((x4a) obj).r;
            case 9:
                return ((l5a) obj).r.size();
            case 10:
                return ((s4b) obj).N2.length;
            case 11:
                return ((sac) obj).U.size();
            default:
                return 12;
        }
    }

    @Override
    public final long c(int i) {
        fy7 fy7Var;
        switch (this.c) {
            case 6:
                hy7 hy7Var = (hy7) this.d;
                int i2 = hy7Var.E;
                if (i >= i2 && i < hy7Var.F) {
                    fy7Var = (fy7) hy7Var.b.get(i - i2);
                } else {
                    int i3 = hy7Var.n;
                    if (i >= i3 && i < hy7Var.r) {
                        fy7Var = (fy7) hy7Var.a.get(i - i3);
                    } else {
                        fy7Var = null;
                    }
                }
                if (fy7Var != null) {
                    return fy7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == hy7Var.y) {
                    return 2L;
                }
                if (i == hy7Var.s) {
                    return 3L;
                }
                if (i == hy7Var.w) {
                    return 4L;
                }
                if (i == hy7Var.x) {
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
                return ((hc4) ((jc4) obj).d.get(i)).a;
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
                hy7 hy7Var = (hy7) obj;
                if (i < hy7Var.E || i >= hy7Var.F) {
                    if (i == 0 || i == hy7Var.y) {
                        return 1;
                    }
                    if (i == hy7Var.s) {
                        return 2;
                    }
                    if (i == hy7Var.w || i == hy7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                eu8 eu8Var = (eu8) obj;
                if (i != eu8Var.X1) {
                    if (i >= eu8Var.Y1 && i < eu8Var.Z1) {
                        return eu8Var.V0();
                    }
                    if (i >= eu8Var.a2 && i < eu8Var.b2) {
                        return 1;
                    }
                    if (i == eu8Var.c2) {
                        return 2;
                    }
                    if (i == eu8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == eu8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                x4a x4aVar = (x4a) obj;
                if (i == x4aVar.s || i == x4aVar.y) {
                    return 0;
                }
                ab7 E = E(i);
                if (E != null && E.K3()) {
                    return 2;
                }
                return 1;
        }
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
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
        j5a j5aVar;
        u03 u03Var;
        float f4;
        int i2;
        byte b2 = this.c;
        fy7 fy7Var = null;
        boolean z8 = true;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                return;
            case 2:
                jc4 jc4Var = (jc4) obj;
                ArrayList arrayList = jc4Var.d;
                if (((hc4) arrayList.get(i)).a == 1) {
                    ic4 ic4Var = (ic4) eh9Var.a;
                    ic4Var.c.setColorFilter(new PorterDuffColorFilter(jc4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    ic4Var.c.setImageDrawable(jc4Var.getContext().getDrawable(((hc4) arrayList.get(i)).b));
                    ic4Var.a.setText(((hc4) arrayList.get(i)).c);
                    ic4Var.b.setText(((hc4) arrayList.get(i)).d);
                    return;
                }
                return;
            case 3:
                ((ql4) eh9Var).v.setData((pl4) ((rl4) obj).g3.get(i));
                return;
            case 4:
                y05 y05Var = (y05) obj;
                HashSet hashSet = y05Var.p1;
                int i3 = eh9Var.f;
                View view = eh9Var.a;
                if (i3 == 2) {
                    view.requestLayout();
                    return;
                } else if (i == 0) {
                    w05 w05Var = (w05) view;
                    q05 q05Var = w05Var.a;
                    y05 y05Var2 = w05Var.c;
                    Object obj2 = y05.N1;
                    q05Var.setChecked(y05Var2.y0());
                    return;
                } else {
                    u05 u05Var = (u05) y05Var.j1.get(i - 1);
                    v05 v05Var = (v05) view;
                    mf0 mf0Var = v05Var.b;
                    TextView textView2 = v05Var.f;
                    TextView textView3 = v05Var.e;
                    q05 q05Var2 = v05Var.a;
                    y05 y05Var3 = v05Var.h;
                    HashSet hashSet2 = y05Var3.k1;
                    byte b3 = y05Var3.h1;
                    q05Var2.setChecked(hashSet2.contains(Long.valueOf(u05Var.a)));
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = u05Var.e;
                    x05 x05Var = v05Var.c;
                    if (stargiftattributebackdrop != null) {
                        x05Var.setVisibility(0);
                        mf0Var.setVisibility(8);
                        x05Var.c = u05Var.e;
                        x05Var.a.setShader(null);
                        x05Var.invalidate();
                        textView = textView3;
                    } else {
                        x05Var.setVisibility(8);
                        mf0Var.setVisibility(0);
                        TLRPC.Document document = u05Var.d;
                        if (document != null) {
                            textView = textView3;
                            mf0Var.k(st5.b(document), "56_56_firstframe", st5.c(wf4.x(document.thumbs, bm.M(56.0f), false, null, false), document), "56_56", ks3.f(document, cyb.U6, 0.3f, null), document);
                        } else {
                            textView = textView3;
                            mf0Var.c();
                        }
                    }
                    String str = u05Var.b;
                    if (str == null) {
                        str = "";
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    if (u05Var.c >= 0 && b3 != 0) {
                        b = b3;
                        if (b != 2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) Integer.toString(u05Var.c));
                            spannableStringBuilder.setSpan(new dic(bm.o()), length, spannableStringBuilder.length(), 33);
                        }
                    } else {
                        b = b3;
                    }
                    v05Var.d.setText(spannableStringBuilder);
                    if (b == 0 && u05Var.j) {
                        textView.setVisibility(0);
                        textView.setText(hi6.M0(2131750043, null).toUpperCase());
                        textView.setTypeface(bm.o());
                        textView.setTextColor(cyb.u0(cyb.Bi, y05Var3.H0));
                        textView.setBackground(cyb.Y(bm.M(4.4f), cyb.u0(cyb.xi, y05Var3.H0)));
                        textView.setTranslationY(bm.M(1.0f));
                    } else if (b == 1 && !TextUtils.isEmpty(u05Var.f)) {
                        textView.setTypeface(null);
                        textView.setTranslationY(0.0f);
                        textView.setVisibility(0);
                        textView.setText(u05Var.f);
                        Integer num = u05Var.g;
                        if (num != null) {
                            u0 = num.intValue();
                        } else {
                            u0 = cyb.u0(cyb.C6, y05Var3.H0);
                        }
                        textView.setTextColor(u0);
                        int M = bm.M(7.0f);
                        if (u05Var.g != null) {
                            f = 0.15f;
                        } else {
                            f = 0.13f;
                        }
                        textView.setBackground(cyb.Y(M, cyb.p1(f, u0)));
                    } else {
                        textView.setVisibility(8);
                    }
                    if (y05Var3.B0()) {
                        textView2.setVisibility(0);
                        double d2 = u05Var.h;
                        if (d2 >= 0.0d) {
                            if (d2 >= 100.0d) {
                                d = hi6.E(Math.round(d2), ',');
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
                    if (y05Var.B0() && u05Var.h < 0.0d && y05Var.l1 != null && !hashSet.contains(Long.valueOf(u05Var.a))) {
                        hashSet.add(Long.valueOf(u05Var.a));
                        xp1 xp1Var = y05Var.l1;
                        hm9 hm9Var = (hm9) xp1Var.c;
                        y05 y05Var4 = (y05) xp1Var.e;
                        long j = xp1Var.b;
                        HashMap hashMap = (HashMap) xp1Var.f;
                        hm9Var.getClass();
                        if (!((boolean[]) xp1Var.d)[0]) {
                            y05Var4.p1.remove(Long.valueOf(u05Var.a));
                            return;
                        }
                        TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
                        getresalestargifts.gift_id = j;
                        getresalestargifts.offset = "";
                        getresalestargifts.limit = 1;
                        getresalestargifts.sort_by_price = true;
                        hm9Var.d.x(getresalestargifts);
                        getresalestargifts.flags |= 8;
                        TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                        stargiftattributeidmodel.document_id = u05Var.a;
                        getresalestargifts.attributes.add(stargiftattributeidmodel);
                        hm9Var.L.add(Integer.valueOf(hm9Var.getConnectionsManager().sendRequest(getresalestargifts, new hw8(hashMap, u05Var, y05Var4, (byte) 7))));
                        return;
                    }
                    return;
                }
            case 5:
                lc7 lc7Var = (lc7) obj;
                ((kc7) eh9Var.a).a((TLObject) lc7Var.c.get(i), ((Integer) lc7Var.b.get(i)).intValue(), false);
                return;
            case 6:
                hy7 hy7Var = (hy7) obj;
                yxb yxbVar = hy7Var.f;
                int i4 = eh9Var.f;
                View view2 = eh9Var.a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 == 2) {
                            y43 y43Var = (y43) view2;
                            Drawable drawable = y43Var.getContext().getResources().getDrawable(2131232585);
                            Drawable drawable2 = y43Var.getContext().getResources().getDrawable(2131232586);
                            int i5 = cyb.H6;
                            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                            ezb.x(y43Var, drawable, i5, yxbVar, mode);
                            ezb.x(y43Var, drawable2, cyb.e7, yxbVar, mode);
                            lp2 lp2Var = new lp2(drawable, drawable2);
                            y43Var.a.l(hi6.M0(2131743361, null), false);
                            y43Var.b.setImageDrawable(lp2Var);
                            y43Var.c = false;
                            return;
                        }
                        return;
                    }
                    vl5 vl5Var = (vl5) view2;
                    if (i == 0) {
                        vl5Var.setText(hi6.M0(2131743767, null));
                        return;
                    } else if (i == hy7Var.y) {
                        vl5Var.setText(hi6.M0(2131743845, null));
                        return;
                    } else {
                        return;
                    }
                }
                gy7 gy7Var = (gy7) view2;
                int i6 = hy7Var.E;
                if (i >= i6 && i < hy7Var.F) {
                    fy7Var = (fy7) hy7Var.b.get(i - i6);
                }
                int i7 = hy7Var.n;
                if (i >= i7 && i < hy7Var.r) {
                    fy7Var = (fy7) hy7Var.a.get(i - i7);
                }
                if (fy7Var != null) {
                    if (gy7Var.e == fy7Var) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (fy7Var == hy7Var.H) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (hy7Var.J.get(fy7Var.c) != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    gy7Var.e = fy7Var;
                    gy7Var.a.setText(fy7Var.f);
                    if (i == hy7Var.F - 1) {
                        z8 = false;
                    }
                    gy7Var.d = z8;
                    gy7Var.b.a(z2, z);
                    gy7Var.c.a(z3, z);
                    return;
                }
                return;
            case 7:
                View view3 = eh9Var.a;
                eu8 eu8Var = (eu8) obj;
                int i8 = eu8Var.a2;
                if (i >= i8 && i < eu8Var.b2) {
                    st8 st8Var = (st8) view3;
                    nu8 nu8Var = (nu8) eu8Var.O1.get(i - i8);
                    if (i == eu8Var.b2 - 1) {
                        z8 = false;
                    }
                    st8Var.a(nu8Var, z8);
                    return;
                } else if (i >= eu8Var.Y1 && i < eu8Var.Z1) {
                    eu8Var.W0(view3);
                    return;
                } else {
                    return;
                }
            case 8:
                x4a x4aVar = (x4a) obj;
                qk4 qk4Var = x4aVar.K;
                int i9 = eh9Var.f;
                View view4 = eh9Var.a;
                if (i9 == 0) {
                    ub5 ub5Var = (ub5) view4;
                    if (i == x4aVar.s) {
                        String M03 = hi6.M0(2131751303, null);
                        boolean equals = ub5Var.getText().equals(M03);
                        boolean z9 = x4aVar.I;
                        if (equals) {
                            if (z9) {
                                M02 = hi6.M0(2131747075, null);
                            } else {
                                M02 = hi6.M0(2131745692, null);
                            }
                            boolean z10 = x4aVar.I;
                            mj mjVar = ub5Var.b;
                            mjVar.c(M02, true, z10);
                            mjVar.setVisibility(0);
                            return;
                        }
                        if (z9) {
                            M0 = hi6.M0(2131747075, null);
                        } else {
                            M0 = hi6.M0(2131745692, null);
                        }
                        ub5Var.b(M03, M0, new w4a(this));
                        return;
                    } else if (i == x4aVar.y) {
                        ub5Var.b(hi6.M0(2131746004, null), hi6.M0(2131745129, null), new pu8(this, (byte) 18));
                        return;
                    } else {
                        return;
                    }
                }
                ab7 E = E(i);
                if (E != null) {
                    if (x4aVar.J.u() && i >= x4aVar.w && i < x4aVar.x) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i9 == 1) {
                        u4a u4aVar = (u4a) view4;
                        ezb.h(cyb.X5, null, u4aVar);
                        ioa ioaVar = u4aVar.a;
                        if (ioaVar.getMessage() == null) {
                            f12 = 0;
                        } else {
                            f12 = ioaVar.getMessage().f1();
                        }
                        ioaVar.c(E, true);
                        int f13 = ioaVar.getMessage().f1();
                        qk4Var.a = ab7.B0(ioaVar.getMessage().k);
                        qk4Var.b = f13;
                        boolean b4 = x4aVar.J.b(qk4Var);
                        if (f12 == E.f1()) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        ioaVar.b(b4, z6);
                        if (f12 != E.f1()) {
                            z8 = false;
                        }
                        if (ioaVar.P != z4) {
                            ioaVar.P = z4;
                            if (!z8) {
                                if (z4) {
                                    f3 = 1.0f;
                                } else {
                                    f3 = 0.0f;
                                }
                                ioaVar.Q = f3;
                            }
                            ioaVar.invalidate();
                            return;
                        }
                        return;
                    } else if (i9 == 2) {
                        eoa eoaVar = (eoa) view4;
                        if (eoaVar.getMessage() == null) {
                            f1 = 0;
                        } else {
                            f1 = eoaVar.getMessage().f1();
                        }
                        eoaVar.f(E, true);
                        int f14 = eoaVar.getMessage().f1();
                        qk4Var.a = ab7.B0(eoaVar.getMessage().k);
                        qk4Var.b = f14;
                        boolean b5 = x4aVar.J.b(qk4Var);
                        if (f1 == E.f1()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        eoaVar.e(b5, z5);
                        if (f1 != E.f1()) {
                            z8 = false;
                        }
                        if (eoaVar.e0 != z4) {
                            eoaVar.e0 = z4;
                            if (!z8) {
                                if (z4) {
                                    f2 = 1.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                eoaVar.f0 = f2;
                            }
                            eoaVar.invalidate();
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 9:
                View view5 = eh9Var.a;
                l5a l5aVar = (l5a) obj;
                ArrayList arrayList2 = l5aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    i5a i5aVar = (i5a) arrayList2.get(i);
                    k5a k5aVar = (k5a) view5;
                    xd9 xd9Var = k5aVar.d;
                    if (xd9Var != null && xd9Var.equals(i5aVar.a)) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (z7) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = i5aVar.a.g();
                        tL_reactionCount.count = i5aVar.b;
                        l5a l5aVar2 = k5aVar.s;
                        j5a j5aVar2 = new j5a(k5aVar, l5aVar2.a, k5aVar, tL_reactionCount, l5aVar2.c);
                        k5aVar.a = j5aVar2;
                        j5aVar2.E.d(bm.M(29.0f), bm.M(100.0f));
                        j5aVar = k5aVar.a;
                        j5aVar.p = true;
                        j5aVar.R = true;
                    } else {
                        j5aVar = k5aVar.a;
                        j5aVar.v = i5aVar.b;
                    }
                    k5aVar.d = i5aVar.a;
                    if (!z7) {
                        j5aVar.e = j5aVar.z;
                    }
                    j5aVar.z = bm.M(44.33f);
                    k5aVar.a.t = !TextUtils.isEmpty(i5aVar.c);
                    j5a j5aVar3 = k5aVar.a;
                    boolean z11 = j5aVar3.t;
                    io ioVar = j5aVar3.F;
                    if (z11) {
                        ioVar.t(qy3.m(i5aVar.c, ioVar.a.getFontMetricsInt(), false, null, 0), !z7, true);
                    } else if (ioVar != null) {
                        ioVar.t("", !z7, true);
                    }
                    k5aVar.a.getClass();
                    k5aVar.a.E.c(i5aVar.b, !z7);
                    j5a j5aVar4 = k5aVar.a;
                    if (j5aVar4.E != null && (j5aVar4.v > 0 || j5aVar4.t)) {
                        float f5 = j5aVar4.z;
                        int ceil = (int) Math.ceil(u03Var.l);
                        if (k5aVar.a.t) {
                            f4 = 4.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        float M2 = bm.M(f4) + ceil;
                        j5a j5aVar5 = k5aVar.a;
                        j5aVar4.z = (int) (M2 + j5aVar5.F.d + f5);
                        j5aVar4 = j5aVar5;
                    }
                    if (z7) {
                        j5aVar4.e = j5aVar4.z;
                    }
                    j5aVar4.A = bm.M(28.0f);
                    j5a j5aVar6 = k5aVar.a;
                    j5aVar6.o = k5aVar.e;
                    if (k5aVar.r) {
                        j5aVar6.a();
                    }
                    if (!z7) {
                        k5aVar.requestLayout();
                    }
                    k5a k5aVar2 = (k5a) view5;
                    if (i5aVar.a.h != l5aVar.h) {
                        z8 = false;
                    }
                    k5aVar2.a(z8, false);
                    return;
                }
                return;
            case 10:
                int[] iArr = ((s4b) obj).N2;
                xy0 xy0Var = (xy0) eh9Var.a;
                int i10 = iArr[(iArr.length - 1) - i];
                if (xy0Var.a != i10) {
                    xy0Var.a = i10;
                    xy0Var.requestLayout();
                    return;
                }
                return;
            case 11:
                qac qacVar = (qac) eh9Var.a;
                pac pacVar = (pac) ((sac) obj).U.get(i);
                sac sacVar = qacVar.s;
                mf0 mf0Var2 = qacVar.a;
                pac pacVar2 = qacVar.e;
                if (pacVar2 == null || pacVar2.a != pacVar.a || !Objects.equals(pacVar2.b, pacVar.b)) {
                    z8 = false;
                }
                if (sacVar.a0 >= 1.0f && sacVar.k0 == null) {
                    qacVar.setScaleX(1.0f);
                    qacVar.setScaleY(1.0f);
                    qacVar.setAlpha(1.0f);
                }
                qacVar.e = pacVar;
                if (!z8) {
                    mf0Var2.setAnimatedEmojiDrawable(null);
                    qacVar.h = null;
                    qacVar.n = 0;
                    if (pacVar.a != 0) {
                        qacVar.f = null;
                        mf0Var2.setVisibility(0);
                        qm qmVar = new qm(3, sacVar.a, pacVar.a);
                        qacVar.h = qmVar;
                        mf0Var2.setAnimatedEmojiDrawable(qmVar);
                    } else {
                        if (pacVar.b.booleanValue()) {
                            i2 = 2131743549;
                        } else {
                            i2 = 2131743548;
                        }
                        qacVar.f = hi6.M0(i2, null);
                        mf0Var2.setVisibility(8);
                    }
                    qacVar.setContentDescription(qacVar.f);
                }
                qacVar.a(z8);
                qacVar.requestLayout();
                qacVar.invalidate();
                return;
            default:
                ((y6d) eh9Var.a).a = WallpapersListActivity.j0[i];
                return;
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        View view;
        View v05Var;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        vl5 vl5Var;
        int intValue;
        int i8;
        du8 du8Var;
        FrameLayout frameLayout;
        byte b = this.c;
        int i9 = 20;
        int i10 = 3;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new eh9(((yy0) obj).O1);
            case 1:
                yh3 yh3Var = (yh3) obj;
                if (i == 0) {
                    linearLayout = yh3Var.U1;
                } else if (i == 2) {
                    View view2 = yh3Var.V1;
                    qg9 qg9Var = new qg9(-1, -2);
                    int i11 = yh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) qg9Var).leftMargin = i11;
                    ((ViewGroup.MarginLayoutParams) qg9Var).rightMargin = i11;
                    view2.setLayoutParams(qg9Var);
                    linearLayout = view2;
                } else {
                    mvb mvbVar = new mvb(viewGroup.getContext());
                    mvbVar.setFixedSize(12);
                    int i12 = cyb.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(cyb.v0(null, i12, false));
                    ezb.x(mvbVar, colorDrawable, i12, null, PorterDuff.Mode.SRC_IN);
                    lp2 lp2Var = new lp2(colorDrawable, cyb.W0(viewGroup.getContext(), 2131231236, cyb.V6));
                    lp2Var.x = true;
                    mvbVar.setBackgroundDrawable(lp2Var);
                    linearLayout = mvbVar;
                }
                return new eh9(linearLayout);
            case 2:
                jc4 jc4Var = (jc4) obj;
                yxb yxbVar = jc4Var.a;
                if (i == 0) {
                    view = new gc4(jc4Var, jc4Var.getContext());
                } else if (i == 2) {
                    view = new xn4(jc4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = jc4Var.getContext();
                    ?? frameLayout2 = new FrameLayout(context);
                    ImageView imageView = new ImageView(context);
                    frameLayout2.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    frameLayout2.addView(imageView, h3f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    frameLayout2.a = textView;
                    textView.setTypeface(bm.o());
                    ezb.X(textView, cyb.A6, yxbVar);
                    textView.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView, h3f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    frameLayout2.b = textView2;
                    ezb.X(textView2, cyb.s6, yxbVar);
                    textView2.setTextSize(1, 14.0f);
                    frameLayout2.addView(textView2, h3f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view = frameLayout2;
                }
                return d37.h(view, view, -1, -2);
            case 3:
                ol4 ol4Var = new ol4(viewGroup.getContext(), ((rl4) obj).o2);
                ?? eh9Var = new eh9(ol4Var);
                eh9Var.v = ol4Var;
                ol4Var.setLayoutParams(new qg9(-2, bm.M(30.0f)));
                return eh9Var;
            case 4:
                y05 y05Var = (y05) obj;
                if (i == 2) {
                    t05 t05Var = new t05(y05Var, viewGroup.getContext());
                    t05Var.setLayoutParams(new qg9(-1, -2));
                    return new eh9(t05Var);
                }
                if (i == 0) {
                    v05Var = new w05(y05Var, viewGroup.getContext());
                } else {
                    v05Var = new v05(y05Var, viewGroup.getContext());
                }
                v05Var.setLayoutParams(new qg9(-1, bm.M(44.0f)));
                return new eh9(v05Var);
            case 5:
                kc7 kc7Var = new kc7(viewGroup.getContext());
                kc7Var.setLayoutParams(new qg9(-1, bm.M(50.0f)));
                return new eh9(kc7Var);
            case 6:
                yxb yxbVar2 = ((hy7) obj).f;
                Context context2 = viewGroup.getContext();
                int i13 = 61;
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            vl5 vl5Var2 = new vl5(context2, yxbVar2);
                            ezb.h(cyb.X5, yxbVar2, vl5Var2);
                            vl5Var = vl5Var2;
                        } else {
                            vl5Var = new zla(context2, (ps9) null);
                        }
                    } else {
                        y43 y43Var = new y43(70, yxbVar2, context2);
                        y43Var.d = (byte) 61;
                        ezb.h(cyb.X5, yxbVar2, y43Var);
                        vl5Var = y43Var;
                    }
                } else {
                    ?? frameLayout3 = new FrameLayout(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    frameLayout3.b = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    ezb.O(radioButton, cyb.a7, cyb.b7, yxbVar2);
                    boolean z = hi6.a0;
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
                    frameLayout3.addView(radioButton, h3f.d(22, 22.0f, i14, f, 0.0f, i9, 0.0f));
                    yi2 yi2Var = new yi2(24, yxbVar2, context2);
                    frameLayout3.c = yi2Var;
                    int i15 = cyb.X5;
                    yi2Var.b(-1, i15, cyb.e7);
                    yi2Var.setDrawUnchecked(false);
                    yi2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = hi6.a0;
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
                    frameLayout3.addView(yi2Var, h3f.d(26, 26.0f, i16, f2, 0.0f, i17, 0.0f));
                    yi2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    frameLayout3.a = textView3;
                    ezb.X(textView3, cyb.A6, yxbVar2);
                    ct8.x(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    if (hi6.a0) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    textView3.setGravity(i6 | 16);
                    boolean z3 = hi6.a0;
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
                    frameLayout3.addView(textView3, h3f.d(-2, -2.0f, i18, f3, 0.0f, i13, 0.0f));
                    ezb.h(i15, yxbVar2, frameLayout3);
                    vl5Var = frameLayout3;
                }
                return d37.h(vl5Var, vl5Var, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                eu8 eu8Var = (eu8) obj;
                View X0 = eu8Var.X0(context3, i);
                if (X0 != null) {
                    return d37.h(X0, X0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    du8Var = new du8(this, context3, eu8Var.H0);
                                } else {
                                    lvb lvbVar = new lvb(context3, eu8Var.H0);
                                    lvbVar.setBackground(true);
                                    String M0 = hi6.M0(2131749418, "GiftPremiumPrivacyPolicyAndTerms");
                                    int i19 = cyb.Rc;
                                    lvbVar.setText(bm.J2(bm.Q2(M0, i19, 0, new Runnable(this) {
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
                                                    v11.u(((eu8) wy0Var.d).k2.getParentActivity(), hi6.M0(2131743752, null));
                                                    return;
                                                default:
                                                    v11.u(((eu8) wy0Var.d).k2.getParentActivity(), hi6.M0(2131746425, null));
                                                    return;
                                            }
                                        }
                                    }, null), bm.Q2(hi6.M0(2131749419, "GiftPremiumPrivacyPolicy"), i19, 0, new Runnable(this) {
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
                                                    v11.u(((eu8) wy0Var.d).k2.getParentActivity(), hi6.M0(2131743752, null));
                                                    return;
                                                default:
                                                    v11.u(((eu8) wy0Var.d).k2.getParentActivity(), hi6.M0(2131746425, null));
                                                    return;
                                            }
                                        }
                                    }, null), "%1$s"));
                                    du8Var = lvbVar;
                                }
                            } else {
                                du8Var = new u1(context3, (byte) 0);
                            }
                        } else {
                            du8Var = new n82(context3, (byte) 20);
                        }
                    } else {
                        int i20 = cyb.U6;
                        zla zlaVar = new zla(context3, cyb.u0(i20, eu8Var.H0), 0);
                        ezb.h(i20, eu8Var.H0, zlaVar);
                        du8Var = zlaVar;
                    }
                } else {
                    qyb qybVar = new qyb((byte) 9, context3, this);
                    eu8Var.j2 = qybVar;
                    qybVar.setOrientation(1);
                    View view3 = eu8Var.s2;
                    if (view3 == null) {
                        eu8Var.i2 = new fc4(context3, 1, 0, (byte) 3);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i21 = cyb.vk;
                        canvas.drawColor(hp2.f(0.5f, cyb.u0(i21, eu8Var.H0), cyb.u0(cyb.b5, eu8Var.H0)));
                        eu8Var.i2.setBackgroundBitmap(createBitmap);
                        ww4 ww4Var = eu8Var.i2.b;
                        ww4Var.z = i21;
                        ww4Var.A = cyb.uk;
                        ww4Var.b();
                        qybVar.addView(eu8Var.i2, h3f.r(160, 160, 1));
                    } else {
                        if (view3.getParent() != null) {
                            ((ViewGroup) eu8Var.s2.getParent()).removeView(eu8Var.s2);
                        }
                        eu8Var.U0(qybVar);
                    }
                    if (eu8Var.E2 == null) {
                        FrameLayout frameLayout4 = new FrameLayout(context3);
                        eu8Var.E2 = frameLayout4;
                        frameLayout4.setClipChildren(false);
                        Integer num = eu8Var.l2;
                        if (num == null) {
                            intValue = cyb.u0(cyb.p6, eu8Var.H0);
                        } else {
                            intValue = num.intValue();
                        }
                        new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN);
                        eu8Var.F2 = new fd6[2];
                        for (int i22 = 0; i22 < 2; i22++) {
                            eu8Var.F2[i22] = new k31(context3, eu8Var.H0, (byte) 5);
                            fd6 fd6Var = eu8Var.F2[i22];
                            if (i22 == 0) {
                                i8 = 0;
                            } else {
                                i8 = 8;
                            }
                            fd6Var.setVisibility(i8);
                            eu8Var.F2[i22].setTextSize(1, 16.0f);
                            eu8Var.F2[i22].setTypeface(bm.o());
                            eu8Var.F2[i22].setGravity(1);
                            ezb.X(eu8Var.F2[i22], cyb.A6, eu8Var.H0);
                            ezb.G(eu8Var.F2[i22], cyb.D6, eu8Var.H0);
                            eu8Var.E2.addView(eu8Var.F2[i22], h3f.c(-2.0f, -1));
                        }
                    }
                    if (eu8Var.E2.getParent() != null) {
                        ((ViewGroup) eu8Var.E2.getParent()).removeView(eu8Var.E2);
                    }
                    qybVar.addView(eu8Var.E2, h3f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (eu8Var.G2 == null) {
                        fd6 fd6Var2 = new fd6(eu8Var.getContext(), eu8Var.H0);
                        eu8Var.G2 = fd6Var2;
                        fd6Var2.setTextSize(1, 14.0f);
                        eu8Var.G2.setGravity(1);
                        ezb.X(eu8Var.G2, cyb.A6, eu8Var.H0);
                        ezb.G(eu8Var.G2, cyb.D6, eu8Var.H0);
                    }
                    if (eu8Var.G2.getParent() != null) {
                        ((ViewGroup) eu8Var.G2.getParent()).removeView(eu8Var.G2);
                    }
                    qybVar.addView(eu8Var.G2, h3f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    eu8Var.Z0(false);
                    eu8Var.h2 = new yb(context3, (byte) 5);
                    s86 s86Var = new s86((byte) 14, context3, this);
                    s86Var.setClipChildren(false);
                    s86Var.addView(eu8Var.h2);
                    s86Var.addView(qybVar);
                    fc4 fc4Var = eu8Var.i2;
                    du8Var = s86Var;
                    if (fc4Var != null) {
                        fc4Var.setStarParticlesView(eu8Var.h2);
                        du8Var = s86Var;
                    }
                }
                du8Var.setLayoutParams(new qg9(-1, -2));
                eu8Var.T0(i, du8Var);
                return new eh9(du8Var);
            case 8:
                if (i == 0) {
                    frameLayout = new ub5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    ?? frameLayout5 = new FrameLayout(context4);
                    ioa ioaVar = new ioa(2, null, context4);
                    frameLayout5.a = ioaVar;
                    ioaVar.r.setVisibility(8);
                    frameLayout5.addView(ioaVar);
                    frameLayout = frameLayout5;
                } else {
                    frameLayout = new eoa(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new qg9(-1, -2));
                return new eh9(frameLayout);
            case 9:
                l5a l5aVar = (l5a) obj;
                return new eh9(new k5a(l5aVar, l5aVar.getContext()));
            case 10:
                ?? view4 = new View(((s4b) obj).getContext());
                view4.a = 0;
                return new eh9(view4);
            case 11:
                qac qacVar = new qac((sac) obj, viewGroup.getContext());
                qacVar.setLayoutParams(new qg9(-2, -1));
                return new eh9(qacVar);
            default:
                c7d c7dVar = (c7d) obj;
                return new eh9(new y6d(c7dVar.F, c7dVar.c));
        }
    }

    @Override
    public final void y(eh9 eh9Var) {
        boolean z;
        switch (this.c) {
            case 9:
                l5a l5aVar = (l5a) this.d;
                ArrayList arrayList = l5aVar.r;
                int b = eh9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    k5a k5aVar = (k5a) eh9Var.a;
                    if (((i5a) arrayList.get(b)).a.h == l5aVar.h) {
                        z = true;
                    } else {
                        z = false;
                    }
                    k5aVar.a(z, false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    private final void F(eh9 eh9Var, int i) {
    }

    private final void G(eh9 eh9Var, int i) {
    }
}
