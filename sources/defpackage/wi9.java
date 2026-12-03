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
public final class wi9 extends lz0 {
    public static final int b2 = 0;
    public final String O1;
    public final vi9 P1;
    public final HorizontalScrollView Q1;
    public final gi9 R1;
    public final gi9 S1;
    public final gi9 T1;
    public final gi9 U1;
    public final aza V1;
    public a82 W1;
    public final HashSet X1;
    public boolean Y1;
    public wb Z1;
    public boolean a2;

    public wi9(final Context context, String str, final vi9 vi9Var) {
        super(2, (rtb) null, context, false);
        this.X1 = new HashSet();
        this.A1 = ol.M(12.0f);
        F();
        this.O1 = str;
        this.P1 = vi9Var;
        this.k1.setTitle(E0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(ol.M(11.0f), ol.M(6.0f), ol.M(11.0f), ol.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.Q1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        gi9 gi9Var = new gi9(this.H0, context, false);
        this.R1 = gi9Var;
        gi9Var.setSorting(vi9Var.c.q);
        linearLayout.addView(gi9Var, sye.t(-2, -2, 16, 0, 0, 6, 0));
        gi9Var.setOnClickListener(new v29(this, vi9Var, (byte) 5));
        gi9 gi9Var2 = new gi9(this.H0, context, false);
        this.S1 = gi9Var2;
        gi9Var2.setValue(of6.M0(2131750340, null));
        linearLayout.addView(gi9Var2, sye.t(-2, -2, 16, 0, 0, 6, 0));
        gi9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final wi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final vi9 vi9Var2 = vi9Var;
                wi9 wi9Var = this.b;
                switch (b) {
                    case 0:
                        oi9 oi9Var = vi9Var2.c;
                        if (!oi9Var.g.isEmpty()) {
                            final by5 by5Var = new by5(wi9Var.c, wi9Var.H0, wi9Var.S1, false, true, false);
                            by5Var.t = false;
                            by5Var.j0 = true;
                            by5Var.d0(0.0f, ol.M(-8.0f));
                            by5Var.c0 = true;
                            by5Var.p = new wo1(by5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(oi9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    vi9 vi9Var3 = vi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = wi9Var.a;
                            iic iicVar = new iic() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i2;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList2 = arrayList;
                                    vi9 vi9Var3 = vi9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            kfc kfcVar = (kfc) obj2;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String J3 = ol.J3(lowerCase);
                                            oi9 oi9Var2 = vi9Var3.c;
                                            boolean isEmpty = oi9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = oi9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || cn9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) oi9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ii9.b;
                                                    bec L = bec.L(ii9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList3.add(L);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                arrayList3.add(ei9.i(of6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            kfc kfcVar2 = (kfc) obj2;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String J32 = ol.J3(lowerCase2);
                                            oi9 oi9Var3 = vi9Var3.c;
                                            boolean isEmpty2 = oi9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList2.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = oi9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!cn9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) oi9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = yh9.b;
                                                bec L2 = bec.L(yh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ei9.i(of6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            kfc kfcVar3 = (kfc) obj2;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String J33 = ol.J3(lowerCase3);
                                            oi9 oi9Var4 = vi9Var3.c;
                                            boolean isEmpty3 = oi9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList2.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = oi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !cn9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) oi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i2 = z;
                                                } else {
                                                    i2 = num3.intValue();
                                                }
                                                int i8 = li9.b;
                                                bec L3 = bec.L(li9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i2;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ei9.i(of6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nic nicVar = new nic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i2 = 0;
                                    by5 by5Var2 = by5Var;
                                    vi9 vi9Var3 = vi9Var2;
                                    bec becVar = (bec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) becVar.H).document.id;
                                            boolean contains = vi9Var3.c.k.contains(Long.valueOf(j));
                                            oi9 oi9Var2 = vi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = oi9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = oi9Var2.g;
                                                    int size = arrayList2.size();
                                                    while (i2 < size) {
                                                        Object obj3 = arrayList2.get(i2);
                                                        i2++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                oi9Var2.k.remove(Long.valueOf(j));
                                            }
                                            oi9Var2.p();
                                            by5Var2.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) becVar.H).backdrop_id;
                                            boolean contains2 = vi9Var3.c.l.contains(Integer.valueOf(i3));
                                            oi9 oi9Var3 = vi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = oi9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = oi9Var3.h;
                                                    int size2 = arrayList3.size();
                                                    while (i2 < size2) {
                                                        Object obj4 = arrayList3.get(i2);
                                                        i2++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i3) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i3));
                                                }
                                            } else {
                                                oi9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            oi9Var3.p();
                                            by5Var2.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) becVar.H).document.id;
                                            boolean contains3 = vi9Var3.c.m.contains(Long.valueOf(j3));
                                            oi9 oi9Var4 = vi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = oi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = oi9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i2 < size3) {
                                                        Object obj5 = arrayList4.get(i2);
                                                        i2++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                oi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            oi9Var4.p();
                                            by5Var2.v();
                                            return;
                                    }
                                }
                            };
                            rtb rtbVar = wi9Var.H0;
                            Context context2 = context;
                            g54 g54Var = new g54(context2, i, 0, false, iicVar, nicVar, null, rtbVar, (byte) 6);
                            g54Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232757);
                            uub.s(imageView, wtb.F8, wi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zv3 zv3Var = new zv3(context2, wi9Var.H0);
                            zv3Var.setTextSize(1, 16.0f);
                            zv3Var.setInputType(573441);
                            zv3Var.setRawInputType(573441);
                            uub.D(zv3Var, wtb.A6, wi9Var.H0);
                            uub.l(zv3Var, 30, wtb.G6, wi9Var.H0);
                            zv3Var.setCursorSize(ol.M(19.0f));
                            zv3Var.setCursorWidth(1.5f);
                            zv3Var.setHint(of6.M0(2131749948, null));
                            uub.X(zv3Var, wtb.E8, wi9Var.H0);
                            zv3Var.setBackground(null);
                            frameLayout.addView(zv3Var, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zv3Var.addTextChangedListener(new pz(strArr, g54Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                by5Var.r(frameLayout, sye.o(-1, 44));
                                by5Var.k();
                            }
                            if (!oi9Var.k.isEmpty()) {
                                by5Var.b(2131232365, of6.M0(2131745385, null), new si9(vi9Var2, (byte) 0), false);
                            }
                            by5Var.q(g54Var);
                            by5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        oi9 oi9Var2 = vi9Var2.c;
                        if (!oi9Var2.h.isEmpty()) {
                            final by5 by5Var2 = new by5(wi9Var.c, wi9Var.H0, wi9Var.T1, false, true, false);
                            by5Var2.t = false;
                            by5Var2.j0 = true;
                            by5Var2.d0(0.0f, ol.M(-8.0f));
                            by5Var2.c0 = true;
                            by5Var2.p = new wo1(by5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(oi9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    vi9 vi9Var3 = vi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = wi9Var.a;
                            iic iicVar2 = new iic() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    vi9 vi9Var3 = vi9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            kfc kfcVar = (kfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = ol.J3(lowerCase);
                                            oi9 oi9Var22 = vi9Var3.c;
                                            boolean isEmpty = oi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList22.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = oi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || cn9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) oi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ii9.b;
                                                    bec L = bec.L(ii9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList3.add(L);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                arrayList3.add(ei9.i(of6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            kfc kfcVar2 = (kfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = ol.J3(lowerCase2);
                                            oi9 oi9Var3 = vi9Var3.c;
                                            boolean isEmpty2 = oi9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = oi9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!cn9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) oi9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = yh9.b;
                                                bec L2 = bec.L(yh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ei9.i(of6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            kfc kfcVar3 = (kfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = ol.J3(lowerCase3);
                                            oi9 oi9Var4 = vi9Var3.c;
                                            boolean isEmpty3 = oi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = oi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !cn9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) oi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = li9.b;
                                                bec L3 = bec.L(li9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ei9.i(of6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nic nicVar2 = new nic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    by5 by5Var22 = by5Var2;
                                    vi9 vi9Var3 = vi9Var2;
                                    bec becVar = (bec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) becVar.H).document.id;
                                            boolean contains = vi9Var3.c.k.contains(Long.valueOf(j));
                                            oi9 oi9Var22 = vi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = oi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = oi9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                oi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            oi9Var22.p();
                                            by5Var22.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) becVar.H).backdrop_id;
                                            boolean contains2 = vi9Var3.c.l.contains(Integer.valueOf(i3));
                                            oi9 oi9Var3 = vi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = oi9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = oi9Var3.h;
                                                    int size2 = arrayList3.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList3.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i3) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i3));
                                                }
                                            } else {
                                                oi9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            oi9Var3.p();
                                            by5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) becVar.H).document.id;
                                            boolean contains3 = vi9Var3.c.m.contains(Long.valueOf(j3));
                                            oi9 oi9Var4 = vi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = oi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = oi9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                oi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            oi9Var4.p();
                                            by5Var22.v();
                                            return;
                                    }
                                }
                            };
                            rtb rtbVar2 = wi9Var.H0;
                            Context context3 = context;
                            g54 g54Var2 = new g54(context3, i2, 0, false, iicVar2, nicVar2, null, rtbVar2, (byte) 7);
                            g54Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232757);
                            uub.s(imageView2, wtb.F8, wi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zv3 zv3Var2 = new zv3(context3, wi9Var.H0);
                            zv3Var2.setTextSize(1, 16.0f);
                            zv3Var2.setInputType(573441);
                            zv3Var2.setRawInputType(573441);
                            uub.D(zv3Var2, wtb.A6, wi9Var.H0);
                            uub.l(zv3Var2, 30, wtb.G6, wi9Var.H0);
                            zv3Var2.setCursorSize(ol.M(19.0f));
                            zv3Var2.setCursorWidth(1.5f);
                            zv3Var2.setHint(of6.M0(2131749948, null));
                            uub.X(zv3Var2, wtb.E8, wi9Var.H0);
                            zv3Var2.setBackground(null);
                            frameLayout2.addView(zv3Var2, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zv3Var2.addTextChangedListener(new pz(strArr2, g54Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                by5Var2.r(frameLayout2, sye.o(-1, 44));
                                by5Var2.k();
                            }
                            if (!oi9Var2.l.isEmpty()) {
                                by5Var2.b(2131232365, of6.M0(2131745385, null), new si9(vi9Var2, (byte) 1), false);
                            }
                            by5Var2.q(g54Var2);
                            by5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        oi9 oi9Var3 = vi9Var2.c;
                        if (!oi9Var3.i.isEmpty()) {
                            final by5 by5Var3 = new by5(wi9Var.c, wi9Var.H0, wi9Var.U1, false, true, false);
                            by5Var3.t = false;
                            by5Var3.j0 = true;
                            by5Var3.d0(0.0f, ol.M(-8.0f));
                            by5Var3.c0 = true;
                            by5Var3.p = new wo1(by5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(oi9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    vi9 vi9Var3 = vi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = wi9Var.a;
                            iic iicVar3 = new iic() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    vi9 vi9Var3 = vi9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            kfc kfcVar = (kfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = ol.J3(lowerCase);
                                            oi9 oi9Var22 = vi9Var3.c;
                                            boolean isEmpty = oi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = oi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || cn9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) oi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ii9.b;
                                                    bec L = bec.L(ii9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ei9.i(of6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            kfc kfcVar2 = (kfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = ol.J3(lowerCase2);
                                            oi9 oi9Var32 = vi9Var3.c;
                                            boolean isEmpty2 = oi9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = oi9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!cn9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) oi9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = yh9.b;
                                                bec L2 = bec.L(yh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ei9.i(of6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            kfc kfcVar3 = (kfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = ol.J3(lowerCase3);
                                            oi9 oi9Var4 = vi9Var3.c;
                                            boolean isEmpty3 = oi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = oi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !cn9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) oi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = li9.b;
                                                bec L3 = bec.L(li9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ei9.i(of6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nic nicVar3 = new nic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    by5 by5Var22 = by5Var3;
                                    vi9 vi9Var3 = vi9Var2;
                                    bec becVar = (bec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) becVar.H).document.id;
                                            boolean contains = vi9Var3.c.k.contains(Long.valueOf(j));
                                            oi9 oi9Var22 = vi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = oi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = oi9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                oi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            oi9Var22.p();
                                            by5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) becVar.H).backdrop_id;
                                            boolean contains2 = vi9Var3.c.l.contains(Integer.valueOf(i32));
                                            oi9 oi9Var32 = vi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = oi9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = oi9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            } else {
                                                oi9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            oi9Var32.p();
                                            by5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) becVar.H).document.id;
                                            boolean contains3 = vi9Var3.c.m.contains(Long.valueOf(j3));
                                            oi9 oi9Var4 = vi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = oi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = oi9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                oi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            oi9Var4.p();
                                            by5Var22.v();
                                            return;
                                    }
                                }
                            };
                            rtb rtbVar3 = wi9Var.H0;
                            Context context4 = context;
                            g54 g54Var3 = new g54(context4, i3, 0, false, iicVar3, nicVar3, null, rtbVar3, (byte) 8);
                            g54Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232757);
                            uub.s(imageView3, wtb.F8, wi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zv3 zv3Var3 = new zv3(context4, wi9Var.H0);
                            zv3Var3.setTextSize(1, 16.0f);
                            zv3Var3.setInputType(573441);
                            zv3Var3.setRawInputType(573441);
                            uub.D(zv3Var3, wtb.A6, wi9Var.H0);
                            uub.l(zv3Var3, 30, wtb.G6, wi9Var.H0);
                            zv3Var3.setCursorSize(ol.M(19.0f));
                            zv3Var3.setCursorWidth(1.5f);
                            zv3Var3.setHint(of6.M0(2131749948, null));
                            uub.X(zv3Var3, wtb.E8, wi9Var.H0);
                            zv3Var3.setBackground(null);
                            frameLayout3.addView(zv3Var3, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zv3Var3.addTextChangedListener(new pz(strArr3, g54Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                by5Var3.r(frameLayout3, sye.o(-1, 44));
                                by5Var3.k();
                            }
                            if (!oi9Var3.m.isEmpty()) {
                                by5Var3.b(2131232365, of6.M0(2131745385, null), new si9(vi9Var2, (byte) 2), false);
                            }
                            by5Var3.q(g54Var3);
                            by5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        gi9 gi9Var3 = new gi9(this.H0, context, false);
        this.T1 = gi9Var3;
        gi9Var3.setValue(of6.M0(2131750341, null));
        linearLayout.addView(gi9Var3, sye.t(-2, -2, 16, 0, 0, 6, 0));
        gi9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final wi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final vi9 vi9Var2 = vi9Var;
                wi9 wi9Var = this.b;
                switch (b) {
                    case 0:
                        oi9 oi9Var = vi9Var2.c;
                        if (!oi9Var.g.isEmpty()) {
                            final by5 by5Var = new by5(wi9Var.c, wi9Var.H0, wi9Var.S1, false, true, false);
                            by5Var.t = false;
                            by5Var.j0 = true;
                            by5Var.d0(0.0f, ol.M(-8.0f));
                            by5Var.c0 = true;
                            by5Var.p = new wo1(by5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(oi9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    vi9 vi9Var3 = vi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = wi9Var.a;
                            iic iicVar = new iic() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList;
                                    vi9 vi9Var3 = vi9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            kfc kfcVar = (kfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = ol.J3(lowerCase);
                                            oi9 oi9Var22 = vi9Var3.c;
                                            boolean isEmpty = oi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = oi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || cn9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) oi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ii9.b;
                                                    bec L = bec.L(ii9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ei9.i(of6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            kfc kfcVar2 = (kfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = ol.J3(lowerCase2);
                                            oi9 oi9Var32 = vi9Var3.c;
                                            boolean isEmpty2 = oi9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = oi9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!cn9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) oi9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = yh9.b;
                                                bec L2 = bec.L(yh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ei9.i(of6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            kfc kfcVar3 = (kfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = ol.J3(lowerCase3);
                                            oi9 oi9Var4 = vi9Var3.c;
                                            boolean isEmpty3 = oi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = oi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !cn9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) oi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = li9.b;
                                                bec L3 = bec.L(li9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ei9.i(of6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nic nicVar = new nic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    by5 by5Var22 = by5Var;
                                    vi9 vi9Var3 = vi9Var2;
                                    bec becVar = (bec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) becVar.H).document.id;
                                            boolean contains = vi9Var3.c.k.contains(Long.valueOf(j));
                                            oi9 oi9Var22 = vi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = oi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = oi9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                oi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            oi9Var22.p();
                                            by5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) becVar.H).backdrop_id;
                                            boolean contains2 = vi9Var3.c.l.contains(Integer.valueOf(i32));
                                            oi9 oi9Var32 = vi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = oi9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = oi9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            } else {
                                                oi9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            oi9Var32.p();
                                            by5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) becVar.H).document.id;
                                            boolean contains3 = vi9Var3.c.m.contains(Long.valueOf(j3));
                                            oi9 oi9Var4 = vi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = oi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = oi9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                oi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            oi9Var4.p();
                                            by5Var22.v();
                                            return;
                                    }
                                }
                            };
                            rtb rtbVar = wi9Var.H0;
                            Context context2 = context;
                            g54 g54Var = new g54(context2, i, 0, false, iicVar, nicVar, null, rtbVar, (byte) 6);
                            g54Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232757);
                            uub.s(imageView, wtb.F8, wi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zv3 zv3Var = new zv3(context2, wi9Var.H0);
                            zv3Var.setTextSize(1, 16.0f);
                            zv3Var.setInputType(573441);
                            zv3Var.setRawInputType(573441);
                            uub.D(zv3Var, wtb.A6, wi9Var.H0);
                            uub.l(zv3Var, 30, wtb.G6, wi9Var.H0);
                            zv3Var.setCursorSize(ol.M(19.0f));
                            zv3Var.setCursorWidth(1.5f);
                            zv3Var.setHint(of6.M0(2131749948, null));
                            uub.X(zv3Var, wtb.E8, wi9Var.H0);
                            zv3Var.setBackground(null);
                            frameLayout.addView(zv3Var, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zv3Var.addTextChangedListener(new pz(strArr, g54Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                by5Var.r(frameLayout, sye.o(-1, 44));
                                by5Var.k();
                            }
                            if (!oi9Var.k.isEmpty()) {
                                by5Var.b(2131232365, of6.M0(2131745385, null), new si9(vi9Var2, (byte) 0), false);
                            }
                            by5Var.q(g54Var);
                            by5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        oi9 oi9Var2 = vi9Var2.c;
                        if (!oi9Var2.h.isEmpty()) {
                            final by5 by5Var2 = new by5(wi9Var.c, wi9Var.H0, wi9Var.T1, false, true, false);
                            by5Var2.t = false;
                            by5Var2.j0 = true;
                            by5Var2.d0(0.0f, ol.M(-8.0f));
                            by5Var2.c0 = true;
                            by5Var2.p = new wo1(by5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(oi9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    vi9 vi9Var3 = vi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = wi9Var.a;
                            iic iicVar2 = new iic() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    vi9 vi9Var3 = vi9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            kfc kfcVar = (kfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = ol.J3(lowerCase);
                                            oi9 oi9Var22 = vi9Var3.c;
                                            boolean isEmpty = oi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = oi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || cn9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) oi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ii9.b;
                                                    bec L = bec.L(ii9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ei9.i(of6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            kfc kfcVar2 = (kfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = ol.J3(lowerCase2);
                                            oi9 oi9Var32 = vi9Var3.c;
                                            boolean isEmpty2 = oi9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = oi9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!cn9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) oi9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = yh9.b;
                                                bec L2 = bec.L(yh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ei9.i(of6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            kfc kfcVar3 = (kfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = ol.J3(lowerCase3);
                                            oi9 oi9Var4 = vi9Var3.c;
                                            boolean isEmpty3 = oi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = oi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !cn9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) oi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = li9.b;
                                                bec L3 = bec.L(li9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ei9.i(of6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nic nicVar2 = new nic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    by5 by5Var22 = by5Var2;
                                    vi9 vi9Var3 = vi9Var2;
                                    bec becVar = (bec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) becVar.H).document.id;
                                            boolean contains = vi9Var3.c.k.contains(Long.valueOf(j));
                                            oi9 oi9Var22 = vi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = oi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = oi9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                oi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            oi9Var22.p();
                                            by5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) becVar.H).backdrop_id;
                                            boolean contains2 = vi9Var3.c.l.contains(Integer.valueOf(i32));
                                            oi9 oi9Var32 = vi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = oi9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = oi9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            } else {
                                                oi9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            oi9Var32.p();
                                            by5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) becVar.H).document.id;
                                            boolean contains3 = vi9Var3.c.m.contains(Long.valueOf(j3));
                                            oi9 oi9Var4 = vi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = oi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = oi9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                oi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            oi9Var4.p();
                                            by5Var22.v();
                                            return;
                                    }
                                }
                            };
                            rtb rtbVar2 = wi9Var.H0;
                            Context context3 = context;
                            g54 g54Var2 = new g54(context3, i2, 0, false, iicVar2, nicVar2, null, rtbVar2, (byte) 7);
                            g54Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232757);
                            uub.s(imageView2, wtb.F8, wi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zv3 zv3Var2 = new zv3(context3, wi9Var.H0);
                            zv3Var2.setTextSize(1, 16.0f);
                            zv3Var2.setInputType(573441);
                            zv3Var2.setRawInputType(573441);
                            uub.D(zv3Var2, wtb.A6, wi9Var.H0);
                            uub.l(zv3Var2, 30, wtb.G6, wi9Var.H0);
                            zv3Var2.setCursorSize(ol.M(19.0f));
                            zv3Var2.setCursorWidth(1.5f);
                            zv3Var2.setHint(of6.M0(2131749948, null));
                            uub.X(zv3Var2, wtb.E8, wi9Var.H0);
                            zv3Var2.setBackground(null);
                            frameLayout2.addView(zv3Var2, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zv3Var2.addTextChangedListener(new pz(strArr2, g54Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                by5Var2.r(frameLayout2, sye.o(-1, 44));
                                by5Var2.k();
                            }
                            if (!oi9Var2.l.isEmpty()) {
                                by5Var2.b(2131232365, of6.M0(2131745385, null), new si9(vi9Var2, (byte) 1), false);
                            }
                            by5Var2.q(g54Var2);
                            by5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        oi9 oi9Var3 = vi9Var2.c;
                        if (!oi9Var3.i.isEmpty()) {
                            final by5 by5Var3 = new by5(wi9Var.c, wi9Var.H0, wi9Var.U1, false, true, false);
                            by5Var3.t = false;
                            by5Var3.j0 = true;
                            by5Var3.d0(0.0f, ol.M(-8.0f));
                            by5Var3.c0 = true;
                            by5Var3.p = new wo1(by5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(oi9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    vi9 vi9Var3 = vi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = wi9Var.a;
                            iic iicVar3 = new iic() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    vi9 vi9Var3 = vi9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            kfc kfcVar = (kfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = ol.J3(lowerCase);
                                            oi9 oi9Var22 = vi9Var3.c;
                                            boolean isEmpty = oi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = oi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || cn9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) oi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ii9.b;
                                                    bec L = bec.L(ii9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ei9.i(of6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            kfc kfcVar2 = (kfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = ol.J3(lowerCase2);
                                            oi9 oi9Var32 = vi9Var3.c;
                                            boolean isEmpty2 = oi9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = oi9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!cn9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) oi9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = yh9.b;
                                                bec L2 = bec.L(yh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ei9.i(of6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            kfc kfcVar3 = (kfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = ol.J3(lowerCase3);
                                            oi9 oi9Var4 = vi9Var3.c;
                                            boolean isEmpty3 = oi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = oi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !cn9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) oi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = li9.b;
                                                bec L3 = bec.L(li9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ei9.i(of6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nic nicVar3 = new nic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    by5 by5Var22 = by5Var3;
                                    vi9 vi9Var3 = vi9Var2;
                                    bec becVar = (bec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) becVar.H).document.id;
                                            boolean contains = vi9Var3.c.k.contains(Long.valueOf(j));
                                            oi9 oi9Var22 = vi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = oi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = oi9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                oi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            oi9Var22.p();
                                            by5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) becVar.H).backdrop_id;
                                            boolean contains2 = vi9Var3.c.l.contains(Integer.valueOf(i32));
                                            oi9 oi9Var32 = vi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = oi9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = oi9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            } else {
                                                oi9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            oi9Var32.p();
                                            by5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) becVar.H).document.id;
                                            boolean contains3 = vi9Var3.c.m.contains(Long.valueOf(j3));
                                            oi9 oi9Var4 = vi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = oi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = oi9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                oi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            oi9Var4.p();
                                            by5Var22.v();
                                            return;
                                    }
                                }
                            };
                            rtb rtbVar3 = wi9Var.H0;
                            Context context4 = context;
                            g54 g54Var3 = new g54(context4, i3, 0, false, iicVar3, nicVar3, null, rtbVar3, (byte) 8);
                            g54Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232757);
                            uub.s(imageView3, wtb.F8, wi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zv3 zv3Var3 = new zv3(context4, wi9Var.H0);
                            zv3Var3.setTextSize(1, 16.0f);
                            zv3Var3.setInputType(573441);
                            zv3Var3.setRawInputType(573441);
                            uub.D(zv3Var3, wtb.A6, wi9Var.H0);
                            uub.l(zv3Var3, 30, wtb.G6, wi9Var.H0);
                            zv3Var3.setCursorSize(ol.M(19.0f));
                            zv3Var3.setCursorWidth(1.5f);
                            zv3Var3.setHint(of6.M0(2131749948, null));
                            uub.X(zv3Var3, wtb.E8, wi9Var.H0);
                            zv3Var3.setBackground(null);
                            frameLayout3.addView(zv3Var3, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zv3Var3.addTextChangedListener(new pz(strArr3, g54Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                by5Var3.r(frameLayout3, sye.o(-1, 44));
                                by5Var3.k();
                            }
                            if (!oi9Var3.m.isEmpty()) {
                                by5Var3.b(2131232365, of6.M0(2131745385, null), new si9(vi9Var2, (byte) 2), false);
                            }
                            by5Var3.q(g54Var3);
                            by5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        gi9 gi9Var4 = new gi9(this.H0, context, false);
        this.U1 = gi9Var4;
        gi9Var4.setValue(of6.M0(2131750333, null));
        linearLayout.addView(gi9Var4, sye.t(-2, -2, 16, 0, 0, 0, 0));
        gi9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final wi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final vi9 vi9Var2 = vi9Var;
                wi9 wi9Var = this.b;
                switch (b) {
                    case 0:
                        oi9 oi9Var = vi9Var2.c;
                        if (!oi9Var.g.isEmpty()) {
                            final by5 by5Var = new by5(wi9Var.c, wi9Var.H0, wi9Var.S1, false, true, false);
                            by5Var.t = false;
                            by5Var.j0 = true;
                            by5Var.d0(0.0f, ol.M(-8.0f));
                            by5Var.c0 = true;
                            by5Var.p = new wo1(by5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(oi9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    vi9 vi9Var3 = vi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = wi9Var.a;
                            iic iicVar = new iic() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList;
                                    vi9 vi9Var3 = vi9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            kfc kfcVar = (kfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = ol.J3(lowerCase);
                                            oi9 oi9Var22 = vi9Var3.c;
                                            boolean isEmpty = oi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = oi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || cn9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) oi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ii9.b;
                                                    bec L = bec.L(ii9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ei9.i(of6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            kfc kfcVar2 = (kfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = ol.J3(lowerCase2);
                                            oi9 oi9Var32 = vi9Var3.c;
                                            boolean isEmpty2 = oi9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = oi9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!cn9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) oi9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = yh9.b;
                                                bec L2 = bec.L(yh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ei9.i(of6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            kfc kfcVar3 = (kfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = ol.J3(lowerCase3);
                                            oi9 oi9Var4 = vi9Var3.c;
                                            boolean isEmpty3 = oi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = oi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !cn9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) oi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = li9.b;
                                                bec L3 = bec.L(li9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ei9.i(of6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nic nicVar = new nic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    by5 by5Var22 = by5Var;
                                    vi9 vi9Var3 = vi9Var2;
                                    bec becVar = (bec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) becVar.H).document.id;
                                            boolean contains = vi9Var3.c.k.contains(Long.valueOf(j));
                                            oi9 oi9Var22 = vi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = oi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = oi9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                oi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            oi9Var22.p();
                                            by5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) becVar.H).backdrop_id;
                                            boolean contains2 = vi9Var3.c.l.contains(Integer.valueOf(i32));
                                            oi9 oi9Var32 = vi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = oi9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = oi9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            } else {
                                                oi9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            oi9Var32.p();
                                            by5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) becVar.H).document.id;
                                            boolean contains3 = vi9Var3.c.m.contains(Long.valueOf(j3));
                                            oi9 oi9Var4 = vi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = oi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = oi9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                oi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            oi9Var4.p();
                                            by5Var22.v();
                                            return;
                                    }
                                }
                            };
                            rtb rtbVar = wi9Var.H0;
                            Context context2 = context;
                            g54 g54Var = new g54(context2, i, 0, false, iicVar, nicVar, null, rtbVar, (byte) 6);
                            g54Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232757);
                            uub.s(imageView, wtb.F8, wi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zv3 zv3Var = new zv3(context2, wi9Var.H0);
                            zv3Var.setTextSize(1, 16.0f);
                            zv3Var.setInputType(573441);
                            zv3Var.setRawInputType(573441);
                            uub.D(zv3Var, wtb.A6, wi9Var.H0);
                            uub.l(zv3Var, 30, wtb.G6, wi9Var.H0);
                            zv3Var.setCursorSize(ol.M(19.0f));
                            zv3Var.setCursorWidth(1.5f);
                            zv3Var.setHint(of6.M0(2131749948, null));
                            uub.X(zv3Var, wtb.E8, wi9Var.H0);
                            zv3Var.setBackground(null);
                            frameLayout.addView(zv3Var, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zv3Var.addTextChangedListener(new pz(strArr, g54Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                by5Var.r(frameLayout, sye.o(-1, 44));
                                by5Var.k();
                            }
                            if (!oi9Var.k.isEmpty()) {
                                by5Var.b(2131232365, of6.M0(2131745385, null), new si9(vi9Var2, (byte) 0), false);
                            }
                            by5Var.q(g54Var);
                            by5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        oi9 oi9Var2 = vi9Var2.c;
                        if (!oi9Var2.h.isEmpty()) {
                            final by5 by5Var2 = new by5(wi9Var.c, wi9Var.H0, wi9Var.T1, false, true, false);
                            by5Var2.t = false;
                            by5Var2.j0 = true;
                            by5Var2.d0(0.0f, ol.M(-8.0f));
                            by5Var2.c0 = true;
                            by5Var2.p = new wo1(by5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(oi9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    vi9 vi9Var3 = vi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = wi9Var.a;
                            iic iicVar2 = new iic() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    vi9 vi9Var3 = vi9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            kfc kfcVar = (kfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = ol.J3(lowerCase);
                                            oi9 oi9Var22 = vi9Var3.c;
                                            boolean isEmpty = oi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = oi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || cn9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) oi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ii9.b;
                                                    bec L = bec.L(ii9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ei9.i(of6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            kfc kfcVar2 = (kfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = ol.J3(lowerCase2);
                                            oi9 oi9Var32 = vi9Var3.c;
                                            boolean isEmpty2 = oi9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = oi9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!cn9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) oi9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = yh9.b;
                                                bec L2 = bec.L(yh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ei9.i(of6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            kfc kfcVar3 = (kfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = ol.J3(lowerCase3);
                                            oi9 oi9Var4 = vi9Var3.c;
                                            boolean isEmpty3 = oi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = oi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !cn9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) oi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = li9.b;
                                                bec L3 = bec.L(li9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ei9.i(of6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nic nicVar2 = new nic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    by5 by5Var22 = by5Var2;
                                    vi9 vi9Var3 = vi9Var2;
                                    bec becVar = (bec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) becVar.H).document.id;
                                            boolean contains = vi9Var3.c.k.contains(Long.valueOf(j));
                                            oi9 oi9Var22 = vi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = oi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = oi9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                oi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            oi9Var22.p();
                                            by5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) becVar.H).backdrop_id;
                                            boolean contains2 = vi9Var3.c.l.contains(Integer.valueOf(i32));
                                            oi9 oi9Var32 = vi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = oi9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = oi9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            } else {
                                                oi9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            oi9Var32.p();
                                            by5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) becVar.H).document.id;
                                            boolean contains3 = vi9Var3.c.m.contains(Long.valueOf(j3));
                                            oi9 oi9Var4 = vi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = oi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = oi9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                oi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            oi9Var4.p();
                                            by5Var22.v();
                                            return;
                                    }
                                }
                            };
                            rtb rtbVar2 = wi9Var.H0;
                            Context context3 = context;
                            g54 g54Var2 = new g54(context3, i2, 0, false, iicVar2, nicVar2, null, rtbVar2, (byte) 7);
                            g54Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232757);
                            uub.s(imageView2, wtb.F8, wi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zv3 zv3Var2 = new zv3(context3, wi9Var.H0);
                            zv3Var2.setTextSize(1, 16.0f);
                            zv3Var2.setInputType(573441);
                            zv3Var2.setRawInputType(573441);
                            uub.D(zv3Var2, wtb.A6, wi9Var.H0);
                            uub.l(zv3Var2, 30, wtb.G6, wi9Var.H0);
                            zv3Var2.setCursorSize(ol.M(19.0f));
                            zv3Var2.setCursorWidth(1.5f);
                            zv3Var2.setHint(of6.M0(2131749948, null));
                            uub.X(zv3Var2, wtb.E8, wi9Var.H0);
                            zv3Var2.setBackground(null);
                            frameLayout2.addView(zv3Var2, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zv3Var2.addTextChangedListener(new pz(strArr2, g54Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                by5Var2.r(frameLayout2, sye.o(-1, 44));
                                by5Var2.k();
                            }
                            if (!oi9Var2.l.isEmpty()) {
                                by5Var2.b(2131232365, of6.M0(2131745385, null), new si9(vi9Var2, (byte) 1), false);
                            }
                            by5Var2.q(g54Var2);
                            by5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        oi9 oi9Var3 = vi9Var2.c;
                        if (!oi9Var3.i.isEmpty()) {
                            final by5 by5Var3 = new by5(wi9Var.c, wi9Var.H0, wi9Var.U1, false, true, false);
                            by5Var3.t = false;
                            by5Var3.j0 = true;
                            by5Var3.d0(0.0f, ol.M(-8.0f));
                            by5Var3.c0 = true;
                            by5Var3.p = new wo1(by5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(oi9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    vi9 vi9Var3 = vi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = wi9Var.a;
                            iic iicVar3 = new iic() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    vi9 vi9Var3 = vi9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            kfc kfcVar = (kfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = ol.J3(lowerCase);
                                            oi9 oi9Var22 = vi9Var3.c;
                                            boolean isEmpty = oi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = oi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || cn9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) oi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ii9.b;
                                                    bec L = bec.L(ii9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ei9.i(of6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            kfc kfcVar2 = (kfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = ol.J3(lowerCase2);
                                            oi9 oi9Var32 = vi9Var3.c;
                                            boolean isEmpty2 = oi9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = oi9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!cn9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) oi9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = yh9.b;
                                                bec L2 = bec.L(yh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ei9.i(of6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            kfc kfcVar3 = (kfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = ol.J3(lowerCase3);
                                            oi9 oi9Var4 = vi9Var3.c;
                                            boolean isEmpty3 = oi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = oi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !cn9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) oi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = li9.b;
                                                bec L3 = bec.L(li9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ei9.i(of6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nic nicVar3 = new nic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    by5 by5Var22 = by5Var3;
                                    vi9 vi9Var3 = vi9Var2;
                                    bec becVar = (bec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) becVar.H).document.id;
                                            boolean contains = vi9Var3.c.k.contains(Long.valueOf(j));
                                            oi9 oi9Var22 = vi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = oi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = oi9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                oi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            oi9Var22.p();
                                            by5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) becVar.H).backdrop_id;
                                            boolean contains2 = vi9Var3.c.l.contains(Integer.valueOf(i32));
                                            oi9 oi9Var32 = vi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = oi9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = oi9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            } else {
                                                oi9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            oi9Var32.p();
                                            by5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) becVar.H).document.id;
                                            boolean contains3 = vi9Var3.c.m.contains(Long.valueOf(j3));
                                            oi9 oi9Var4 = vi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = oi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = oi9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                oi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            oi9Var4.p();
                                            by5Var22.v();
                                            return;
                                    }
                                }
                            };
                            rtb rtbVar3 = wi9Var.H0;
                            Context context4 = context;
                            g54 g54Var3 = new g54(context4, i3, 0, false, iicVar3, nicVar3, null, rtbVar3, (byte) 8);
                            g54Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232757);
                            uub.s(imageView3, wtb.F8, wi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            zv3 zv3Var3 = new zv3(context4, wi9Var.H0);
                            zv3Var3.setTextSize(1, 16.0f);
                            zv3Var3.setInputType(573441);
                            zv3Var3.setRawInputType(573441);
                            uub.D(zv3Var3, wtb.A6, wi9Var.H0);
                            uub.l(zv3Var3, 30, wtb.G6, wi9Var.H0);
                            zv3Var3.setCursorSize(ol.M(19.0f));
                            zv3Var3.setCursorWidth(1.5f);
                            zv3Var3.setHint(of6.M0(2131749948, null));
                            uub.X(zv3Var3, wtb.E8, wi9Var.H0);
                            zv3Var3.setBackground(null);
                            frameLayout3.addView(zv3Var3, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            zv3Var3.addTextChangedListener(new pz(strArr3, g54Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                by5Var3.r(frameLayout3, sye.o(-1, 44));
                                by5Var3.k();
                            }
                            if (!oi9Var3.m.isEmpty()) {
                                by5Var3.b(2131232365, of6.M0(2131745385, null), new si9(vi9Var2, (byte) 2), false);
                            }
                            by5Var3.q(g54Var3);
                            by5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        l95 l95Var = new l95(3);
        l95Var.O = new as1(this, (byte) 14);
        this.j1.setLayoutManager(l95Var);
        this.j1.setOnItemClickListener(new ld8(this, vi9Var, (byte) 21));
        this.j1.setPadding(ol.M(8.0f) + this.s0, 0, ol.M(8.0f) + this.s0, 0);
        this.j1.setOnScrollListener(new lu7(this, (byte) 13));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        this.j1.setItemSelectorColorProvider(new yf8((byte) 19));
        aza azaVar = new aza(context);
        this.V1 = azaVar;
        int M = ol.M(20.0f);
        int M2 = ol.M(9.0f);
        azaVar.h = M;
        azaVar.n = M2;
        azaVar.setRoundRadius(ol.M(22.0f));
        azaVar.setFullRect(true);
        ol.l2(new an9(azaVar, (byte) 8), 12.0f, 12, new ArrayList());
        azaVar.setPivotY(0.0f);
        this.c.addView(azaVar, sye.e(-1, -2, 55));
        this.Z1.O(false);
        vi9Var.d = new ti9(this, (byte) 1);
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        wb wbVar = new wb(this, lc9Var, getContext(), this.a, new qn8(this, (byte) 10), this.H0, (byte) 3);
        this.Z1 = wbVar;
        return wbVar;
    }

    @Override
    public final CharSequence E0() {
        String str = this.O1;
        if (str != null) {
            return str;
        }
        return of6.M0(2131749709, null);
    }

    @Override
    public final void J0(float f) {
        float y = this.b.getY() + f;
        aza azaVar = this.V1;
        float measuredHeight = y - azaVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + ol.M(8.0f)) / azaVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / ol.O(128.0f))));
        }
        azaVar.setScaleX(l);
        azaVar.setScaleY(l);
        azaVar.setAlpha(ol.y1(l, 0.5f, 1.0f));
        azaVar.setTranslationY(measuredHeight);
    }

    public final void T0() {
        int S;
        bec G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            lc9 lc9Var = this.j1;
            if (i >= lc9Var.getChildCount()) {
                break;
            }
            View childAt = lc9Var.getChildAt(i);
            if ((childAt instanceof kn4) && (S = RecyclerView.S(childAt) - 1) >= 0 && (G = this.Z1.G(S)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        vi9 vi9Var = this.P1;
        if (z) {
            vi9Var.b.a();
        }
        if (z2) {
            vi9Var.c.o(false);
        }
    }
}
