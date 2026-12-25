package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stars;
public final class yt9 extends j11 {
    public static final int i2 = 0;
    public final String R1;
    public final xt9 S1;
    public final HorizontalScrollView T1;
    public final ft9 U1;
    public final ft9 V1;
    public final ft9 W1;
    public final ft9 X1;
    public final xbb Y1;
    public boolean Z1;
    public cab a2;
    public u9b b2;
    public ea2 c2;
    public er1 d2;
    public final HashSet e2;
    public boolean f2;
    public zb g2;
    public boolean h2;

    public yt9(final Context context, String str, final xt9 xt9Var) {
        super(2, (z6c) null, context, false);
        this.e2 = new HashSet();
        this.D1 = cn.M(12.0f);
        E();
        this.R1 = str;
        this.S1 = xt9Var;
        this.n1.setTitle(F0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(cn.M(11.0f), cn.M(6.0f), cn.M(11.0f), cn.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.T1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        ft9 ft9Var = new ft9(context, this.K0);
        this.U1 = ft9Var;
        ft9Var.setSorting(xt9Var.d.r);
        linearLayout.addView(ft9Var, eff.t(-2, -2, 16, 0, 0, 6, 0));
        ft9Var.setOnClickListener(new t59(this, xt9Var, (byte) 7));
        ft9 ft9Var2 = new ft9(context, this.K0);
        this.V1 = ft9Var2;
        ft9Var2.setValue(uo6.M0(2131750267, null));
        linearLayout.addView(ft9Var2, eff.t(-2, -2, 16, 0, 0, 6, 0));
        ft9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final yt9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final xt9 xt9Var2 = xt9Var;
                yt9 yt9Var = this.b;
                switch (b) {
                    case 0:
                        ot9 ot9Var = xt9Var2.d;
                        if (!ot9Var.h.isEmpty()) {
                            final d76 d76Var = new d76(yt9Var.c, yt9Var.K0, yt9Var.V1, false, true, false);
                            d76Var.t = false;
                            d76Var.q0 = true;
                            d76Var.d0(0.0f, cn.M(-8.0f));
                            d76Var.i0 = true;
                            d76Var.p = new wq1(d76Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(ot9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    xt9 xt9Var3 = xt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i = yt9Var.a;
                            vwc vwcVar = new vwc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i3;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList2 = arrayList;
                                    xt9 xt9Var3 = xt9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            jtc jtcVar = (jtc) obj2;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            ot9 ot9Var2 = xt9Var3.d;
                                            boolean isEmpty = ot9Var2.l.isEmpty();
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj3 = arrayList2.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ot9Var2.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || hd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) ot9Var2.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = it9.b;
                                                    yrc M = yrc.M(it9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList3.add(M);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = uo6.M0(2131749876, null);
                                                int i6 = dt9.b;
                                                yrc M2 = yrc.M(dt9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jtc jtcVar2 = (jtc) obj2;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            ot9 ot9Var3 = xt9Var3.d;
                                            boolean isEmpty2 = ot9Var3.m.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList2.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ot9Var3.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || hd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) ot9Var3.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = at9.b;
                                                    yrc M4 = yrc.M(at9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = uo6.M0(2131749882, null);
                                                int i9 = dt9.b;
                                                yrc M5 = yrc.M(dt9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jtc jtcVar3 = (jtc) obj2;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            ot9 ot9Var4 = xt9Var3.d;
                                            boolean isEmpty3 = ot9Var4.n.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList2.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ot9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || hd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) ot9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i3 = z4;
                                                    } else {
                                                        i3 = num3.intValue();
                                                    }
                                                    int i11 = lt9.b;
                                                    yrc M6 = yrc.M(lt9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = i3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = uo6.M0(2131749874, null);
                                                int i12 = dt9.b;
                                                yrc M7 = yrc.M(dt9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            axc axcVar = new axc() {
                                @Override
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i3 = 0;
                                    d76 d76Var2 = d76Var;
                                    xt9 xt9Var3 = xt9Var2;
                                    yrc yrcVar = (yrc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yrcVar.H).document.id;
                                            boolean contains = xt9Var3.d.l.contains(Long.valueOf(j));
                                            ot9 ot9Var2 = xt9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ot9Var2.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = ot9Var2.h;
                                                    int size = arrayList2.size();
                                                    while (i3 < size) {
                                                        Object obj3 = arrayList2.get(i3);
                                                        i3++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ot9Var2.l.remove(Long.valueOf(j));
                                            }
                                            ot9Var2.r();
                                            d76Var2.v();
                                            return;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) yrcVar.H).backdrop_id;
                                            boolean contains2 = xt9Var3.d.m.contains(Integer.valueOf(i4));
                                            ot9 ot9Var3 = xt9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ot9Var3.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = ot9Var3.i;
                                                    int size2 = arrayList3.size();
                                                    while (i3 < size2) {
                                                        Object obj4 = arrayList3.get(i3);
                                                        i3++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            } else {
                                                ot9Var3.m.remove(Integer.valueOf(i4));
                                            }
                                            ot9Var3.r();
                                            d76Var2.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yrcVar.H).document.id;
                                            boolean contains3 = xt9Var3.d.n.contains(Long.valueOf(j3));
                                            ot9 ot9Var4 = xt9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ot9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ot9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i3 < size3) {
                                                        Object obj5 = arrayList4.get(i3);
                                                        i3++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ot9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ot9Var4.r();
                                            d76Var2.v();
                                            return;
                                    }
                                }
                            };
                            z6c z6cVar = yt9Var.K0;
                            Context context2 = context;
                            ca4 ca4Var = new ca4(context2, i, 0, false, vwcVar, axcVar, null, z6cVar, (byte) 1);
                            ca4Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            f8c.s(imageView, d7c.z8, yt9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, eff.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            r04 r04Var = new r04(context2, yt9Var.K0);
                            r04Var.setTextSize(1, 16.0f);
                            r04Var.setInputType(573441);
                            r04Var.setRawInputType(573441);
                            f8c.D(r04Var, d7c.u6, yt9Var.K0);
                            f8c.l(r04Var, 30, d7c.A6, yt9Var.K0);
                            r04Var.setCursorSize(cn.M(19.0f));
                            r04Var.setCursorWidth(1.5f);
                            r04Var.setHint(uo6.M0(2131749875, null));
                            f8c.X(r04Var, d7c.y8, yt9Var.K0);
                            r04Var.setBackground(null);
                            frameLayout.addView(r04Var, eff.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            r04Var.addTextChangedListener(new h10(strArr, ca4Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                d76Var.r(frameLayout, eff.o(-1, 44));
                                d76Var.k();
                            }
                            if (!ot9Var.l.isEmpty()) {
                                d76Var.b(2131232372, uo6.M0(2131745226, null), new st9(xt9Var2, (byte) 0), false);
                            }
                            d76Var.q(ca4Var);
                            d76Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        ot9 ot9Var2 = xt9Var2.d;
                        if (!ot9Var2.i.isEmpty()) {
                            final d76 d76Var2 = new d76(yt9Var.c, yt9Var.K0, yt9Var.W1, false, true, false);
                            d76Var2.t = false;
                            d76Var2.q0 = true;
                            d76Var2.d0(0.0f, cn.M(-8.0f));
                            d76Var2.i0 = true;
                            d76Var2.p = new wq1(d76Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(ot9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    xt9 xt9Var3 = xt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i3 = yt9Var.a;
                            vwc vwcVar2 = new vwc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    xt9 xt9Var3 = xt9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            jtc jtcVar = (jtc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            ot9 ot9Var22 = xt9Var3.d;
                                            boolean isEmpty = ot9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj3 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ot9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || hd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) ot9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = it9.b;
                                                    yrc M = yrc.M(it9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList3.add(M);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = uo6.M0(2131749876, null);
                                                int i6 = dt9.b;
                                                yrc M2 = yrc.M(dt9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jtc jtcVar2 = (jtc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            ot9 ot9Var3 = xt9Var3.d;
                                            boolean isEmpty2 = ot9Var3.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ot9Var3.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || hd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) ot9Var3.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = at9.b;
                                                    yrc M4 = yrc.M(at9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = uo6.M0(2131749882, null);
                                                int i9 = dt9.b;
                                                yrc M5 = yrc.M(dt9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jtc jtcVar3 = (jtc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            ot9 ot9Var4 = xt9Var3.d;
                                            boolean isEmpty3 = ot9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ot9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || hd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) ot9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = lt9.b;
                                                    yrc M6 = yrc.M(lt9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = uo6.M0(2131749874, null);
                                                int i12 = dt9.b;
                                                yrc M7 = yrc.M(dt9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            axc axcVar2 = new axc() {
                                @Override
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    d76 d76Var22 = d76Var2;
                                    xt9 xt9Var3 = xt9Var2;
                                    yrc yrcVar = (yrc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yrcVar.H).document.id;
                                            boolean contains = xt9Var3.d.l.contains(Long.valueOf(j));
                                            ot9 ot9Var22 = xt9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ot9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ot9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ot9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ot9Var22.r();
                                            d76Var22.v();
                                            return;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) yrcVar.H).backdrop_id;
                                            boolean contains2 = xt9Var3.d.m.contains(Integer.valueOf(i4));
                                            ot9 ot9Var3 = xt9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ot9Var3.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = ot9Var3.i;
                                                    int size2 = arrayList3.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList3.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            } else {
                                                ot9Var3.m.remove(Integer.valueOf(i4));
                                            }
                                            ot9Var3.r();
                                            d76Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yrcVar.H).document.id;
                                            boolean contains3 = xt9Var3.d.n.contains(Long.valueOf(j3));
                                            ot9 ot9Var4 = xt9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ot9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ot9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ot9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ot9Var4.r();
                                            d76Var22.v();
                                            return;
                                    }
                                }
                            };
                            z6c z6cVar2 = yt9Var.K0;
                            Context context3 = context;
                            ca4 ca4Var2 = new ca4(context3, i3, 0, false, vwcVar2, axcVar2, null, z6cVar2, (byte) 2);
                            ca4Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            f8c.s(imageView2, d7c.z8, yt9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, eff.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            r04 r04Var2 = new r04(context3, yt9Var.K0);
                            r04Var2.setTextSize(1, 16.0f);
                            r04Var2.setInputType(573441);
                            r04Var2.setRawInputType(573441);
                            f8c.D(r04Var2, d7c.u6, yt9Var.K0);
                            f8c.l(r04Var2, 30, d7c.A6, yt9Var.K0);
                            r04Var2.setCursorSize(cn.M(19.0f));
                            r04Var2.setCursorWidth(1.5f);
                            r04Var2.setHint(uo6.M0(2131749875, null));
                            f8c.X(r04Var2, d7c.y8, yt9Var.K0);
                            r04Var2.setBackground(null);
                            frameLayout2.addView(r04Var2, eff.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            r04Var2.addTextChangedListener(new h10(strArr2, ca4Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                d76Var2.r(frameLayout2, eff.o(-1, 44));
                                d76Var2.k();
                            }
                            if (!ot9Var2.m.isEmpty()) {
                                d76Var2.b(2131232372, uo6.M0(2131745226, null), new st9(xt9Var2, (byte) 1), false);
                            }
                            d76Var2.q(ca4Var2);
                            d76Var2.c0();
                            return;
                        }
                        return;
                    default:
                        ot9 ot9Var3 = xt9Var2.d;
                        if (!ot9Var3.j.isEmpty()) {
                            final d76 d76Var3 = new d76(yt9Var.c, yt9Var.K0, yt9Var.X1, false, true, false);
                            d76Var3.t = false;
                            d76Var3.q0 = true;
                            d76Var3.d0(0.0f, cn.M(-8.0f));
                            d76Var3.i0 = true;
                            d76Var3.p = new wq1(d76Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(ot9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    xt9 xt9Var3 = xt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i4 = yt9Var.a;
                            vwc vwcVar3 = new vwc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    xt9 xt9Var3 = xt9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            jtc jtcVar = (jtc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            ot9 ot9Var22 = xt9Var3.d;
                                            boolean isEmpty = ot9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ot9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || hd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) ot9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = it9.b;
                                                    yrc M = yrc.M(it9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = uo6.M0(2131749876, null);
                                                int i6 = dt9.b;
                                                yrc M2 = yrc.M(dt9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jtc jtcVar2 = (jtc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            ot9 ot9Var32 = xt9Var3.d;
                                            boolean isEmpty2 = ot9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ot9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || hd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) ot9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = at9.b;
                                                    yrc M4 = yrc.M(at9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = uo6.M0(2131749882, null);
                                                int i9 = dt9.b;
                                                yrc M5 = yrc.M(dt9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jtc jtcVar3 = (jtc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            ot9 ot9Var4 = xt9Var3.d;
                                            boolean isEmpty3 = ot9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ot9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || hd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) ot9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = lt9.b;
                                                    yrc M6 = yrc.M(lt9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = uo6.M0(2131749874, null);
                                                int i12 = dt9.b;
                                                yrc M7 = yrc.M(dt9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            axc axcVar3 = new axc() {
                                @Override
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    d76 d76Var22 = d76Var3;
                                    xt9 xt9Var3 = xt9Var2;
                                    yrc yrcVar = (yrc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yrcVar.H).document.id;
                                            boolean contains = xt9Var3.d.l.contains(Long.valueOf(j));
                                            ot9 ot9Var22 = xt9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ot9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ot9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ot9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ot9Var22.r();
                                            d76Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) yrcVar.H).backdrop_id;
                                            boolean contains2 = xt9Var3.d.m.contains(Integer.valueOf(i42));
                                            ot9 ot9Var32 = xt9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ot9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ot9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                ot9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ot9Var32.r();
                                            d76Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yrcVar.H).document.id;
                                            boolean contains3 = xt9Var3.d.n.contains(Long.valueOf(j3));
                                            ot9 ot9Var4 = xt9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ot9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ot9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ot9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ot9Var4.r();
                                            d76Var22.v();
                                            return;
                                    }
                                }
                            };
                            z6c z6cVar3 = yt9Var.K0;
                            Context context4 = context;
                            ca4 ca4Var3 = new ca4(context4, i4, 0, false, vwcVar3, axcVar3, null, z6cVar3, (byte) 3);
                            ca4Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            f8c.s(imageView3, d7c.z8, yt9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, eff.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            r04 r04Var3 = new r04(context4, yt9Var.K0);
                            r04Var3.setTextSize(1, 16.0f);
                            r04Var3.setInputType(573441);
                            r04Var3.setRawInputType(573441);
                            f8c.D(r04Var3, d7c.u6, yt9Var.K0);
                            f8c.l(r04Var3, 30, d7c.A6, yt9Var.K0);
                            r04Var3.setCursorSize(cn.M(19.0f));
                            r04Var3.setCursorWidth(1.5f);
                            r04Var3.setHint(uo6.M0(2131749875, null));
                            f8c.X(r04Var3, d7c.y8, yt9Var.K0);
                            r04Var3.setBackground(null);
                            frameLayout3.addView(r04Var3, eff.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            r04Var3.addTextChangedListener(new h10(strArr3, ca4Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                d76Var3.r(frameLayout3, eff.o(-1, 44));
                                d76Var3.k();
                            }
                            if (!ot9Var3.n.isEmpty()) {
                                d76Var3.b(2131232372, uo6.M0(2131745226, null), new st9(xt9Var2, (byte) 2), false);
                            }
                            d76Var3.q(ca4Var3);
                            d76Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        ft9 ft9Var3 = new ft9(context, this.K0);
        this.W1 = ft9Var3;
        ft9Var3.setValue(uo6.M0(2131750268, null));
        linearLayout.addView(ft9Var3, eff.t(-2, -2, 16, 0, 0, 6, 0));
        ft9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final yt9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final xt9 xt9Var2 = xt9Var;
                yt9 yt9Var = this.b;
                switch (b) {
                    case 0:
                        ot9 ot9Var = xt9Var2.d;
                        if (!ot9Var.h.isEmpty()) {
                            final d76 d76Var = new d76(yt9Var.c, yt9Var.K0, yt9Var.V1, false, true, false);
                            d76Var.t = false;
                            d76Var.q0 = true;
                            d76Var.d0(0.0f, cn.M(-8.0f));
                            d76Var.i0 = true;
                            d76Var.p = new wq1(d76Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(ot9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    xt9 xt9Var3 = xt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i = yt9Var.a;
                            vwc vwcVar = new vwc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    xt9 xt9Var3 = xt9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            jtc jtcVar = (jtc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            ot9 ot9Var22 = xt9Var3.d;
                                            boolean isEmpty = ot9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ot9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || hd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) ot9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = it9.b;
                                                    yrc M = yrc.M(it9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = uo6.M0(2131749876, null);
                                                int i6 = dt9.b;
                                                yrc M2 = yrc.M(dt9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jtc jtcVar2 = (jtc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            ot9 ot9Var32 = xt9Var3.d;
                                            boolean isEmpty2 = ot9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ot9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || hd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) ot9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = at9.b;
                                                    yrc M4 = yrc.M(at9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = uo6.M0(2131749882, null);
                                                int i9 = dt9.b;
                                                yrc M5 = yrc.M(dt9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jtc jtcVar3 = (jtc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            ot9 ot9Var4 = xt9Var3.d;
                                            boolean isEmpty3 = ot9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ot9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || hd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) ot9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = lt9.b;
                                                    yrc M6 = yrc.M(lt9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = uo6.M0(2131749874, null);
                                                int i12 = dt9.b;
                                                yrc M7 = yrc.M(dt9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            axc axcVar = new axc() {
                                @Override
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    d76 d76Var22 = d76Var;
                                    xt9 xt9Var3 = xt9Var2;
                                    yrc yrcVar = (yrc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yrcVar.H).document.id;
                                            boolean contains = xt9Var3.d.l.contains(Long.valueOf(j));
                                            ot9 ot9Var22 = xt9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ot9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ot9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ot9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ot9Var22.r();
                                            d76Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) yrcVar.H).backdrop_id;
                                            boolean contains2 = xt9Var3.d.m.contains(Integer.valueOf(i42));
                                            ot9 ot9Var32 = xt9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ot9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ot9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                ot9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ot9Var32.r();
                                            d76Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yrcVar.H).document.id;
                                            boolean contains3 = xt9Var3.d.n.contains(Long.valueOf(j3));
                                            ot9 ot9Var4 = xt9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ot9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ot9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ot9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ot9Var4.r();
                                            d76Var22.v();
                                            return;
                                    }
                                }
                            };
                            z6c z6cVar = yt9Var.K0;
                            Context context2 = context;
                            ca4 ca4Var = new ca4(context2, i, 0, false, vwcVar, axcVar, null, z6cVar, (byte) 1);
                            ca4Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            f8c.s(imageView, d7c.z8, yt9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, eff.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            r04 r04Var = new r04(context2, yt9Var.K0);
                            r04Var.setTextSize(1, 16.0f);
                            r04Var.setInputType(573441);
                            r04Var.setRawInputType(573441);
                            f8c.D(r04Var, d7c.u6, yt9Var.K0);
                            f8c.l(r04Var, 30, d7c.A6, yt9Var.K0);
                            r04Var.setCursorSize(cn.M(19.0f));
                            r04Var.setCursorWidth(1.5f);
                            r04Var.setHint(uo6.M0(2131749875, null));
                            f8c.X(r04Var, d7c.y8, yt9Var.K0);
                            r04Var.setBackground(null);
                            frameLayout.addView(r04Var, eff.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            r04Var.addTextChangedListener(new h10(strArr, ca4Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                d76Var.r(frameLayout, eff.o(-1, 44));
                                d76Var.k();
                            }
                            if (!ot9Var.l.isEmpty()) {
                                d76Var.b(2131232372, uo6.M0(2131745226, null), new st9(xt9Var2, (byte) 0), false);
                            }
                            d76Var.q(ca4Var);
                            d76Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        ot9 ot9Var2 = xt9Var2.d;
                        if (!ot9Var2.i.isEmpty()) {
                            final d76 d76Var2 = new d76(yt9Var.c, yt9Var.K0, yt9Var.W1, false, true, false);
                            d76Var2.t = false;
                            d76Var2.q0 = true;
                            d76Var2.d0(0.0f, cn.M(-8.0f));
                            d76Var2.i0 = true;
                            d76Var2.p = new wq1(d76Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(ot9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    xt9 xt9Var3 = xt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i3 = yt9Var.a;
                            vwc vwcVar2 = new vwc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    xt9 xt9Var3 = xt9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            jtc jtcVar = (jtc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            ot9 ot9Var22 = xt9Var3.d;
                                            boolean isEmpty = ot9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ot9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || hd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) ot9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = it9.b;
                                                    yrc M = yrc.M(it9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = uo6.M0(2131749876, null);
                                                int i6 = dt9.b;
                                                yrc M2 = yrc.M(dt9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jtc jtcVar2 = (jtc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            ot9 ot9Var32 = xt9Var3.d;
                                            boolean isEmpty2 = ot9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ot9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || hd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) ot9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = at9.b;
                                                    yrc M4 = yrc.M(at9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = uo6.M0(2131749882, null);
                                                int i9 = dt9.b;
                                                yrc M5 = yrc.M(dt9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jtc jtcVar3 = (jtc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            ot9 ot9Var4 = xt9Var3.d;
                                            boolean isEmpty3 = ot9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ot9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || hd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) ot9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = lt9.b;
                                                    yrc M6 = yrc.M(lt9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = uo6.M0(2131749874, null);
                                                int i12 = dt9.b;
                                                yrc M7 = yrc.M(dt9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            axc axcVar2 = new axc() {
                                @Override
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    d76 d76Var22 = d76Var2;
                                    xt9 xt9Var3 = xt9Var2;
                                    yrc yrcVar = (yrc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yrcVar.H).document.id;
                                            boolean contains = xt9Var3.d.l.contains(Long.valueOf(j));
                                            ot9 ot9Var22 = xt9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ot9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ot9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ot9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ot9Var22.r();
                                            d76Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) yrcVar.H).backdrop_id;
                                            boolean contains2 = xt9Var3.d.m.contains(Integer.valueOf(i42));
                                            ot9 ot9Var32 = xt9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ot9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ot9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                ot9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ot9Var32.r();
                                            d76Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yrcVar.H).document.id;
                                            boolean contains3 = xt9Var3.d.n.contains(Long.valueOf(j3));
                                            ot9 ot9Var4 = xt9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ot9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ot9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ot9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ot9Var4.r();
                                            d76Var22.v();
                                            return;
                                    }
                                }
                            };
                            z6c z6cVar2 = yt9Var.K0;
                            Context context3 = context;
                            ca4 ca4Var2 = new ca4(context3, i3, 0, false, vwcVar2, axcVar2, null, z6cVar2, (byte) 2);
                            ca4Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            f8c.s(imageView2, d7c.z8, yt9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, eff.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            r04 r04Var2 = new r04(context3, yt9Var.K0);
                            r04Var2.setTextSize(1, 16.0f);
                            r04Var2.setInputType(573441);
                            r04Var2.setRawInputType(573441);
                            f8c.D(r04Var2, d7c.u6, yt9Var.K0);
                            f8c.l(r04Var2, 30, d7c.A6, yt9Var.K0);
                            r04Var2.setCursorSize(cn.M(19.0f));
                            r04Var2.setCursorWidth(1.5f);
                            r04Var2.setHint(uo6.M0(2131749875, null));
                            f8c.X(r04Var2, d7c.y8, yt9Var.K0);
                            r04Var2.setBackground(null);
                            frameLayout2.addView(r04Var2, eff.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            r04Var2.addTextChangedListener(new h10(strArr2, ca4Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                d76Var2.r(frameLayout2, eff.o(-1, 44));
                                d76Var2.k();
                            }
                            if (!ot9Var2.m.isEmpty()) {
                                d76Var2.b(2131232372, uo6.M0(2131745226, null), new st9(xt9Var2, (byte) 1), false);
                            }
                            d76Var2.q(ca4Var2);
                            d76Var2.c0();
                            return;
                        }
                        return;
                    default:
                        ot9 ot9Var3 = xt9Var2.d;
                        if (!ot9Var3.j.isEmpty()) {
                            final d76 d76Var3 = new d76(yt9Var.c, yt9Var.K0, yt9Var.X1, false, true, false);
                            d76Var3.t = false;
                            d76Var3.q0 = true;
                            d76Var3.d0(0.0f, cn.M(-8.0f));
                            d76Var3.i0 = true;
                            d76Var3.p = new wq1(d76Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(ot9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    xt9 xt9Var3 = xt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i4 = yt9Var.a;
                            vwc vwcVar3 = new vwc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    xt9 xt9Var3 = xt9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            jtc jtcVar = (jtc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            ot9 ot9Var22 = xt9Var3.d;
                                            boolean isEmpty = ot9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ot9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || hd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) ot9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = it9.b;
                                                    yrc M = yrc.M(it9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = uo6.M0(2131749876, null);
                                                int i6 = dt9.b;
                                                yrc M2 = yrc.M(dt9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jtc jtcVar2 = (jtc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            ot9 ot9Var32 = xt9Var3.d;
                                            boolean isEmpty2 = ot9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ot9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || hd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) ot9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = at9.b;
                                                    yrc M4 = yrc.M(at9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = uo6.M0(2131749882, null);
                                                int i9 = dt9.b;
                                                yrc M5 = yrc.M(dt9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jtc jtcVar3 = (jtc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            ot9 ot9Var4 = xt9Var3.d;
                                            boolean isEmpty3 = ot9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ot9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || hd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) ot9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = lt9.b;
                                                    yrc M6 = yrc.M(lt9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = uo6.M0(2131749874, null);
                                                int i12 = dt9.b;
                                                yrc M7 = yrc.M(dt9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            axc axcVar3 = new axc() {
                                @Override
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    d76 d76Var22 = d76Var3;
                                    xt9 xt9Var3 = xt9Var2;
                                    yrc yrcVar = (yrc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yrcVar.H).document.id;
                                            boolean contains = xt9Var3.d.l.contains(Long.valueOf(j));
                                            ot9 ot9Var22 = xt9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ot9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ot9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ot9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ot9Var22.r();
                                            d76Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) yrcVar.H).backdrop_id;
                                            boolean contains2 = xt9Var3.d.m.contains(Integer.valueOf(i42));
                                            ot9 ot9Var32 = xt9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ot9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ot9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                ot9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ot9Var32.r();
                                            d76Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yrcVar.H).document.id;
                                            boolean contains3 = xt9Var3.d.n.contains(Long.valueOf(j3));
                                            ot9 ot9Var4 = xt9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ot9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ot9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ot9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ot9Var4.r();
                                            d76Var22.v();
                                            return;
                                    }
                                }
                            };
                            z6c z6cVar3 = yt9Var.K0;
                            Context context4 = context;
                            ca4 ca4Var3 = new ca4(context4, i4, 0, false, vwcVar3, axcVar3, null, z6cVar3, (byte) 3);
                            ca4Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            f8c.s(imageView3, d7c.z8, yt9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, eff.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            r04 r04Var3 = new r04(context4, yt9Var.K0);
                            r04Var3.setTextSize(1, 16.0f);
                            r04Var3.setInputType(573441);
                            r04Var3.setRawInputType(573441);
                            f8c.D(r04Var3, d7c.u6, yt9Var.K0);
                            f8c.l(r04Var3, 30, d7c.A6, yt9Var.K0);
                            r04Var3.setCursorSize(cn.M(19.0f));
                            r04Var3.setCursorWidth(1.5f);
                            r04Var3.setHint(uo6.M0(2131749875, null));
                            f8c.X(r04Var3, d7c.y8, yt9Var.K0);
                            r04Var3.setBackground(null);
                            frameLayout3.addView(r04Var3, eff.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            r04Var3.addTextChangedListener(new h10(strArr3, ca4Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                d76Var3.r(frameLayout3, eff.o(-1, 44));
                                d76Var3.k();
                            }
                            if (!ot9Var3.n.isEmpty()) {
                                d76Var3.b(2131232372, uo6.M0(2131745226, null), new st9(xt9Var2, (byte) 2), false);
                            }
                            d76Var3.q(ca4Var3);
                            d76Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        ft9 ft9Var4 = new ft9(context, this.K0);
        this.X1 = ft9Var4;
        ft9Var4.setValue(uo6.M0(2131750260, null));
        linearLayout.addView(ft9Var4, eff.t(-2, -2, 16, 0, 0, 0, 0));
        ft9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final yt9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final xt9 xt9Var2 = xt9Var;
                yt9 yt9Var = this.b;
                switch (b) {
                    case 0:
                        ot9 ot9Var = xt9Var2.d;
                        if (!ot9Var.h.isEmpty()) {
                            final d76 d76Var = new d76(yt9Var.c, yt9Var.K0, yt9Var.V1, false, true, false);
                            d76Var.t = false;
                            d76Var.q0 = true;
                            d76Var.d0(0.0f, cn.M(-8.0f));
                            d76Var.i0 = true;
                            d76Var.p = new wq1(d76Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(ot9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    xt9 xt9Var3 = xt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i = yt9Var.a;
                            vwc vwcVar = new vwc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    xt9 xt9Var3 = xt9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            jtc jtcVar = (jtc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            ot9 ot9Var22 = xt9Var3.d;
                                            boolean isEmpty = ot9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ot9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || hd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) ot9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = it9.b;
                                                    yrc M = yrc.M(it9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = uo6.M0(2131749876, null);
                                                int i6 = dt9.b;
                                                yrc M2 = yrc.M(dt9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jtc jtcVar2 = (jtc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            ot9 ot9Var32 = xt9Var3.d;
                                            boolean isEmpty2 = ot9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ot9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || hd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) ot9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = at9.b;
                                                    yrc M4 = yrc.M(at9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = uo6.M0(2131749882, null);
                                                int i9 = dt9.b;
                                                yrc M5 = yrc.M(dt9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jtc jtcVar3 = (jtc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            ot9 ot9Var4 = xt9Var3.d;
                                            boolean isEmpty3 = ot9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ot9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || hd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) ot9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = lt9.b;
                                                    yrc M6 = yrc.M(lt9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = uo6.M0(2131749874, null);
                                                int i12 = dt9.b;
                                                yrc M7 = yrc.M(dt9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            axc axcVar = new axc() {
                                @Override
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    d76 d76Var22 = d76Var;
                                    xt9 xt9Var3 = xt9Var2;
                                    yrc yrcVar = (yrc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yrcVar.H).document.id;
                                            boolean contains = xt9Var3.d.l.contains(Long.valueOf(j));
                                            ot9 ot9Var22 = xt9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ot9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ot9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ot9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ot9Var22.r();
                                            d76Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) yrcVar.H).backdrop_id;
                                            boolean contains2 = xt9Var3.d.m.contains(Integer.valueOf(i42));
                                            ot9 ot9Var32 = xt9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ot9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ot9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                ot9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ot9Var32.r();
                                            d76Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yrcVar.H).document.id;
                                            boolean contains3 = xt9Var3.d.n.contains(Long.valueOf(j3));
                                            ot9 ot9Var4 = xt9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ot9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ot9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ot9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ot9Var4.r();
                                            d76Var22.v();
                                            return;
                                    }
                                }
                            };
                            z6c z6cVar = yt9Var.K0;
                            Context context2 = context;
                            ca4 ca4Var = new ca4(context2, i, 0, false, vwcVar, axcVar, null, z6cVar, (byte) 1);
                            ca4Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            f8c.s(imageView, d7c.z8, yt9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, eff.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            r04 r04Var = new r04(context2, yt9Var.K0);
                            r04Var.setTextSize(1, 16.0f);
                            r04Var.setInputType(573441);
                            r04Var.setRawInputType(573441);
                            f8c.D(r04Var, d7c.u6, yt9Var.K0);
                            f8c.l(r04Var, 30, d7c.A6, yt9Var.K0);
                            r04Var.setCursorSize(cn.M(19.0f));
                            r04Var.setCursorWidth(1.5f);
                            r04Var.setHint(uo6.M0(2131749875, null));
                            f8c.X(r04Var, d7c.y8, yt9Var.K0);
                            r04Var.setBackground(null);
                            frameLayout.addView(r04Var, eff.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            r04Var.addTextChangedListener(new h10(strArr, ca4Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                d76Var.r(frameLayout, eff.o(-1, 44));
                                d76Var.k();
                            }
                            if (!ot9Var.l.isEmpty()) {
                                d76Var.b(2131232372, uo6.M0(2131745226, null), new st9(xt9Var2, (byte) 0), false);
                            }
                            d76Var.q(ca4Var);
                            d76Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        ot9 ot9Var2 = xt9Var2.d;
                        if (!ot9Var2.i.isEmpty()) {
                            final d76 d76Var2 = new d76(yt9Var.c, yt9Var.K0, yt9Var.W1, false, true, false);
                            d76Var2.t = false;
                            d76Var2.q0 = true;
                            d76Var2.d0(0.0f, cn.M(-8.0f));
                            d76Var2.i0 = true;
                            d76Var2.p = new wq1(d76Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(ot9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    xt9 xt9Var3 = xt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i3 = yt9Var.a;
                            vwc vwcVar2 = new vwc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    xt9 xt9Var3 = xt9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            jtc jtcVar = (jtc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            ot9 ot9Var22 = xt9Var3.d;
                                            boolean isEmpty = ot9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ot9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || hd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) ot9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = it9.b;
                                                    yrc M = yrc.M(it9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = uo6.M0(2131749876, null);
                                                int i6 = dt9.b;
                                                yrc M2 = yrc.M(dt9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jtc jtcVar2 = (jtc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            ot9 ot9Var32 = xt9Var3.d;
                                            boolean isEmpty2 = ot9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ot9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || hd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) ot9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = at9.b;
                                                    yrc M4 = yrc.M(at9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = uo6.M0(2131749882, null);
                                                int i9 = dt9.b;
                                                yrc M5 = yrc.M(dt9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jtc jtcVar3 = (jtc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            ot9 ot9Var4 = xt9Var3.d;
                                            boolean isEmpty3 = ot9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ot9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || hd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) ot9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = lt9.b;
                                                    yrc M6 = yrc.M(lt9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = uo6.M0(2131749874, null);
                                                int i12 = dt9.b;
                                                yrc M7 = yrc.M(dt9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            axc axcVar2 = new axc() {
                                @Override
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    d76 d76Var22 = d76Var2;
                                    xt9 xt9Var3 = xt9Var2;
                                    yrc yrcVar = (yrc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yrcVar.H).document.id;
                                            boolean contains = xt9Var3.d.l.contains(Long.valueOf(j));
                                            ot9 ot9Var22 = xt9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ot9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ot9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ot9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ot9Var22.r();
                                            d76Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) yrcVar.H).backdrop_id;
                                            boolean contains2 = xt9Var3.d.m.contains(Integer.valueOf(i42));
                                            ot9 ot9Var32 = xt9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ot9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ot9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                ot9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ot9Var32.r();
                                            d76Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yrcVar.H).document.id;
                                            boolean contains3 = xt9Var3.d.n.contains(Long.valueOf(j3));
                                            ot9 ot9Var4 = xt9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ot9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ot9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ot9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ot9Var4.r();
                                            d76Var22.v();
                                            return;
                                    }
                                }
                            };
                            z6c z6cVar2 = yt9Var.K0;
                            Context context3 = context;
                            ca4 ca4Var2 = new ca4(context3, i3, 0, false, vwcVar2, axcVar2, null, z6cVar2, (byte) 2);
                            ca4Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            f8c.s(imageView2, d7c.z8, yt9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, eff.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            r04 r04Var2 = new r04(context3, yt9Var.K0);
                            r04Var2.setTextSize(1, 16.0f);
                            r04Var2.setInputType(573441);
                            r04Var2.setRawInputType(573441);
                            f8c.D(r04Var2, d7c.u6, yt9Var.K0);
                            f8c.l(r04Var2, 30, d7c.A6, yt9Var.K0);
                            r04Var2.setCursorSize(cn.M(19.0f));
                            r04Var2.setCursorWidth(1.5f);
                            r04Var2.setHint(uo6.M0(2131749875, null));
                            f8c.X(r04Var2, d7c.y8, yt9Var.K0);
                            r04Var2.setBackground(null);
                            frameLayout2.addView(r04Var2, eff.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            r04Var2.addTextChangedListener(new h10(strArr2, ca4Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                d76Var2.r(frameLayout2, eff.o(-1, 44));
                                d76Var2.k();
                            }
                            if (!ot9Var2.m.isEmpty()) {
                                d76Var2.b(2131232372, uo6.M0(2131745226, null), new st9(xt9Var2, (byte) 1), false);
                            }
                            d76Var2.q(ca4Var2);
                            d76Var2.c0();
                            return;
                        }
                        return;
                    default:
                        ot9 ot9Var3 = xt9Var2.d;
                        if (!ot9Var3.j.isEmpty()) {
                            final d76 d76Var3 = new d76(yt9Var.c, yt9Var.K0, yt9Var.X1, false, true, false);
                            d76Var3.t = false;
                            d76Var3.q0 = true;
                            d76Var3.d0(0.0f, cn.M(-8.0f));
                            d76Var3.i0 = true;
                            d76Var3.p = new wq1(d76Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(ot9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    xt9 xt9Var3 = xt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) xt9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) xt9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) xt9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i4 = yt9Var.a;
                            vwc vwcVar3 = new vwc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    xt9 xt9Var3 = xt9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            jtc jtcVar = (jtc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String M3 = cn.M3(lowerCase);
                                            ot9 ot9Var22 = xt9Var3.d;
                                            boolean isEmpty = ot9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ot9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(M3) || hd9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(M3))) {
                                                    Integer num = (Integer) ot9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = it9.b;
                                                    yrc M = yrc.M(it9.class);
                                                    M.H = stargiftattributemodel;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = uo6.M0(2131749876, null);
                                                int i6 = dt9.b;
                                                yrc M2 = yrc.M(dt9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jtc jtcVar2 = (jtc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String M32 = cn.M3(lowerCase2);
                                            ot9 ot9Var32 = xt9Var3.d;
                                            boolean isEmpty2 = ot9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ot9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(M32) || hd9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(M32))) {
                                                    Integer num2 = (Integer) ot9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = at9.b;
                                                    yrc M4 = yrc.M(at9.class);
                                                    M4.H = stargiftattributebackdrop;
                                                    M4.m = lowerCase2;
                                                    M4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M4.N(z3);
                                                    arrayList4.add(M4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = uo6.M0(2131749882, null);
                                                int i9 = dt9.b;
                                                yrc M5 = yrc.M(dt9.class);
                                                M5.m = M02;
                                                arrayList4.add(M5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jtc jtcVar3 = (jtc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String M33 = cn.M3(lowerCase3);
                                            ot9 ot9Var4 = xt9Var3.d;
                                            boolean isEmpty3 = ot9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ot9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(M33) || hd9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(M33))) {
                                                    Integer num3 = (Integer) ot9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = lt9.b;
                                                    yrc M6 = yrc.M(lt9.class);
                                                    M6.H = stargiftattributepattern;
                                                    M6.m = lowerCase3;
                                                    M6.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M6.N(z5);
                                                    arrayList5.add(M6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = uo6.M0(2131749874, null);
                                                int i12 = dt9.b;
                                                yrc M7 = yrc.M(dt9.class);
                                                M7.m = M03;
                                                arrayList5.add(M7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            axc axcVar3 = new axc() {
                                @Override
                                public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    d76 d76Var22 = d76Var3;
                                    xt9 xt9Var3 = xt9Var2;
                                    yrc yrcVar = (yrc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) yrcVar.H).document.id;
                                            boolean contains = xt9Var3.d.l.contains(Long.valueOf(j));
                                            ot9 ot9Var22 = xt9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ot9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ot9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ot9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ot9Var22.r();
                                            d76Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) yrcVar.H).backdrop_id;
                                            boolean contains2 = xt9Var3.d.m.contains(Integer.valueOf(i42));
                                            ot9 ot9Var32 = xt9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ot9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ot9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                ot9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ot9Var32.r();
                                            d76Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) yrcVar.H).document.id;
                                            boolean contains3 = xt9Var3.d.n.contains(Long.valueOf(j3));
                                            ot9 ot9Var4 = xt9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ot9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ot9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ot9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ot9Var4.r();
                                            d76Var22.v();
                                            return;
                                    }
                                }
                            };
                            z6c z6cVar3 = yt9Var.K0;
                            Context context4 = context;
                            ca4 ca4Var3 = new ca4(context4, i4, 0, false, vwcVar3, axcVar3, null, z6cVar3, (byte) 3);
                            ca4Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            f8c.s(imageView3, d7c.z8, yt9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, eff.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            r04 r04Var3 = new r04(context4, yt9Var.K0);
                            r04Var3.setTextSize(1, 16.0f);
                            r04Var3.setInputType(573441);
                            r04Var3.setRawInputType(573441);
                            f8c.D(r04Var3, d7c.u6, yt9Var.K0);
                            f8c.l(r04Var3, 30, d7c.A6, yt9Var.K0);
                            r04Var3.setCursorSize(cn.M(19.0f));
                            r04Var3.setCursorWidth(1.5f);
                            r04Var3.setHint(uo6.M0(2131749875, null));
                            f8c.X(r04Var3, d7c.y8, yt9Var.K0);
                            r04Var3.setBackground(null);
                            frameLayout3.addView(r04Var3, eff.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            r04Var3.addTextChangedListener(new h10(strArr3, ca4Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                d76Var3.r(frameLayout3, eff.o(-1, 44));
                                d76Var3.k();
                            }
                            if (!ot9Var3.n.isEmpty()) {
                                d76Var3.b(2131232372, uo6.M0(2131745226, null), new st9(xt9Var2, (byte) 2), false);
                            }
                            d76Var3.q(ca4Var3);
                            d76Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        wh5 wh5Var = new wh5(3);
        wh5Var.O = new vt0(this, (byte) 15);
        this.m1.setLayoutManager(wh5Var);
        this.m1.setOnItemClickListener(new nk8(this, xt9Var, (byte) 24));
        this.m1.setPadding(cn.M(8.0f) + this.v0, 0, cn.M(8.0f) + this.v0, 0);
        this.m1.setOnScrollListener(new wj7(this, (byte) 16));
        rh3 rh3Var = new rh3();
        rh3Var.m = false;
        rh3Var.C = false;
        rh3Var.o(k93.h);
        rh3Var.n(350L);
        this.m1.setItemAnimator(rh3Var);
        this.m1.setItemSelectorColorProvider(new qe8((byte) 29));
        xbb xbbVar = new xbb(context);
        this.Y1 = xbbVar;
        int M = cn.M(20.0f);
        int M2 = cn.M(9.0f);
        xbbVar.h = M;
        xbbVar.n = M2;
        xbbVar.setRoundRadius(cn.M(22.0f));
        xbbVar.setFullRect(true);
        cn.o2(new yw9(xbbVar, (byte) 12), 12.0f, 12, new ArrayList());
        xbbVar.setPivotY(0.0f);
        this.c.addView(xbbVar, eff.e(-1, -2, 55));
        this.g2.O(false);
        xt9Var.h = new tt9(this, (byte) 1);
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        zb zbVar = new zb(this, un9Var, getContext(), this.a, new my8(this, (byte) 11), this.K0, (byte) 3);
        this.g2 = zbVar;
        return zbVar;
    }

    @Override
    public final CharSequence F0() {
        String str = this.R1;
        if (str != null) {
            return str;
        }
        return uo6.M0(2131749634, null);
    }

    @Override
    public final void K0(float f) {
        float y = this.b.getY() + f;
        xbb xbbVar = this.Y1;
        float measuredHeight = y - xbbVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + cn.M(8.0f)) / xbbVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / cn.O(128.0f))));
        }
        xbbVar.setScaleX(l);
        xbbVar.setScaleY(l);
        xbbVar.setAlpha(cn.B1(l, 0.5f, 1.0f));
        xbbVar.setTranslationY(measuredHeight);
    }

    public final void U0() {
        int U;
        yrc G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            un9 un9Var = this.m1;
            if (i >= un9Var.getChildCount()) {
                break;
            }
            View childAt = un9Var.getChildAt(i);
            if ((childAt instanceof nt4) && (U = RecyclerView.U(childAt) - 1) >= 0 && (G = this.g2.G(U)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        xt9 xt9Var = this.S1;
        if (z) {
            xt9Var.c.a();
        }
        if (z2) {
            xt9Var.d.q(false);
        }
    }
}
