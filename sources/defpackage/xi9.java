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
public final class xi9 extends mz0 {
    public static final int b2 = 0;
    public final String O1;
    public final wi9 P1;
    public final HorizontalScrollView Q1;
    public final hi9 R1;
    public final hi9 S1;
    public final hi9 T1;
    public final hi9 U1;
    public final bza V1;
    public b82 W1;
    public final HashSet X1;
    public boolean Y1;
    public wb Z1;
    public boolean a2;

    public xi9(final Context context, String str, final wi9 wi9Var) {
        super(2, (stb) null, context, false);
        this.X1 = new HashSet();
        this.A1 = pl.M(12.0f);
        F();
        this.O1 = str;
        this.P1 = wi9Var;
        this.k1.setTitle(E0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(pl.M(11.0f), pl.M(6.0f), pl.M(11.0f), pl.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.Q1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        hi9 hi9Var = new hi9(this.H0, context, false);
        this.R1 = hi9Var;
        hi9Var.setSorting(wi9Var.c.q);
        linearLayout.addView(hi9Var, sye.t(-2, -2, 16, 0, 0, 6, 0));
        hi9Var.setOnClickListener(new w29(this, wi9Var, (byte) 5));
        hi9 hi9Var2 = new hi9(this.H0, context, false);
        this.S1 = hi9Var2;
        hi9Var2.setValue(qf6.M0(2131750340, null));
        linearLayout.addView(hi9Var2, sye.t(-2, -2, 16, 0, 0, 6, 0));
        hi9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final xi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final wi9 wi9Var2 = wi9Var;
                xi9 xi9Var = this.b;
                switch (b) {
                    case 0:
                        pi9 pi9Var = wi9Var2.c;
                        if (!pi9Var.g.isEmpty()) {
                            final dy5 dy5Var = new dy5(xi9Var.c, xi9Var.H0, xi9Var.S1, false, true, false);
                            dy5Var.t = false;
                            dy5Var.j0 = true;
                            dy5Var.d0(0.0f, pl.M(-8.0f));
                            dy5Var.c0 = true;
                            dy5Var.p = new jo1(dy5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(pi9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    wi9 wi9Var3 = wi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = xi9Var.a;
                            jic jicVar = new jic() {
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
                                    wi9 wi9Var3 = wi9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            lfc lfcVar = (lfc) obj2;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            pi9 pi9Var2 = wi9Var3.c;
                                            boolean isEmpty = pi9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pi9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || ep9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) pi9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ji9.b;
                                                    cec L = cec.L(ji9.class);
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
                                                arrayList3.add(fi9.i(qf6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lfc lfcVar2 = (lfc) obj2;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            pi9 pi9Var3 = wi9Var3.c;
                                            boolean isEmpty2 = pi9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList2.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pi9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!ep9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) pi9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = zh9.b;
                                                cec L2 = cec.L(zh9.class);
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
                                                arrayList4.add(fi9.i(qf6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lfc lfcVar3 = (lfc) obj2;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            pi9 pi9Var4 = wi9Var3.c;
                                            boolean isEmpty3 = pi9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList2.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = pi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !ep9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) pi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i2 = z;
                                                } else {
                                                    i2 = num3.intValue();
                                                }
                                                int i8 = mi9.b;
                                                cec L3 = cec.L(mi9.class);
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
                                                arrayList5.add(fi9.i(qf6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            oic oicVar = new oic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i2 = 0;
                                    dy5 dy5Var2 = dy5Var;
                                    wi9 wi9Var3 = wi9Var2;
                                    cec cecVar = (cec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cecVar.H).document.id;
                                            boolean contains = wi9Var3.c.k.contains(Long.valueOf(j));
                                            pi9 pi9Var2 = wi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = pi9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = pi9Var2.g;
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
                                                pi9Var2.k.remove(Long.valueOf(j));
                                            }
                                            pi9Var2.p();
                                            dy5Var2.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) cecVar.H).backdrop_id;
                                            boolean contains2 = wi9Var3.c.l.contains(Integer.valueOf(i3));
                                            pi9 pi9Var3 = wi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = pi9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = pi9Var3.h;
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
                                                pi9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            pi9Var3.p();
                                            dy5Var2.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cecVar.H).document.id;
                                            boolean contains3 = wi9Var3.c.m.contains(Long.valueOf(j3));
                                            pi9 pi9Var4 = wi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = pi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pi9Var4.i;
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
                                                pi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            pi9Var4.p();
                                            dy5Var2.v();
                                            return;
                                    }
                                }
                            };
                            stb stbVar = xi9Var.H0;
                            Context context2 = context;
                            h54 h54Var = new h54(context2, i, 0, false, jicVar, oicVar, null, stbVar, (byte) 6);
                            h54Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232757);
                            uub.s(imageView, wtb.F8, xi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            aw3 aw3Var = new aw3(context2, xi9Var.H0);
                            aw3Var.setTextSize(1, 16.0f);
                            aw3Var.setInputType(573441);
                            aw3Var.setRawInputType(573441);
                            uub.D(aw3Var, wtb.A6, xi9Var.H0);
                            uub.l(aw3Var, 30, wtb.G6, xi9Var.H0);
                            aw3Var.setCursorSize(pl.M(19.0f));
                            aw3Var.setCursorWidth(1.5f);
                            aw3Var.setHint(qf6.M0(2131749948, null));
                            uub.X(aw3Var, wtb.E8, xi9Var.H0);
                            aw3Var.setBackground(null);
                            frameLayout.addView(aw3Var, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            aw3Var.addTextChangedListener(new qz(strArr, h54Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                dy5Var.r(frameLayout, sye.o(-1, 44));
                                dy5Var.k();
                            }
                            if (!pi9Var.k.isEmpty()) {
                                dy5Var.b(2131232365, qf6.M0(2131745382, null), new ti9(wi9Var2, (byte) 0), false);
                            }
                            dy5Var.q(h54Var);
                            dy5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        pi9 pi9Var2 = wi9Var2.c;
                        if (!pi9Var2.h.isEmpty()) {
                            final dy5 dy5Var2 = new dy5(xi9Var.c, xi9Var.H0, xi9Var.T1, false, true, false);
                            dy5Var2.t = false;
                            dy5Var2.j0 = true;
                            dy5Var2.d0(0.0f, pl.M(-8.0f));
                            dy5Var2.c0 = true;
                            dy5Var2.p = new jo1(dy5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(pi9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    wi9 wi9Var3 = wi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = xi9Var.a;
                            jic jicVar2 = new jic() {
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
                                    wi9 wi9Var3 = wi9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            lfc lfcVar = (lfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            pi9 pi9Var22 = wi9Var3.c;
                                            boolean isEmpty = pi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList22.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || ep9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) pi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ji9.b;
                                                    cec L = cec.L(ji9.class);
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
                                                arrayList3.add(fi9.i(qf6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lfc lfcVar2 = (lfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            pi9 pi9Var3 = wi9Var3.c;
                                            boolean isEmpty2 = pi9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pi9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!ep9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) pi9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = zh9.b;
                                                cec L2 = cec.L(zh9.class);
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
                                                arrayList4.add(fi9.i(qf6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lfc lfcVar3 = (lfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            pi9 pi9Var4 = wi9Var3.c;
                                            boolean isEmpty3 = pi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = pi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !ep9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) pi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = mi9.b;
                                                cec L3 = cec.L(mi9.class);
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
                                                arrayList5.add(fi9.i(qf6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            oic oicVar2 = new oic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    dy5 dy5Var22 = dy5Var2;
                                    wi9 wi9Var3 = wi9Var2;
                                    cec cecVar = (cec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cecVar.H).document.id;
                                            boolean contains = wi9Var3.c.k.contains(Long.valueOf(j));
                                            pi9 pi9Var22 = wi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = pi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pi9Var22.g;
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
                                                pi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            pi9Var22.p();
                                            dy5Var22.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) cecVar.H).backdrop_id;
                                            boolean contains2 = wi9Var3.c.l.contains(Integer.valueOf(i3));
                                            pi9 pi9Var3 = wi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = pi9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = pi9Var3.h;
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
                                                pi9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            pi9Var3.p();
                                            dy5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cecVar.H).document.id;
                                            boolean contains3 = wi9Var3.c.m.contains(Long.valueOf(j3));
                                            pi9 pi9Var4 = wi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = pi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pi9Var4.i;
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
                                                pi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            pi9Var4.p();
                                            dy5Var22.v();
                                            return;
                                    }
                                }
                            };
                            stb stbVar2 = xi9Var.H0;
                            Context context3 = context;
                            h54 h54Var2 = new h54(context3, i2, 0, false, jicVar2, oicVar2, null, stbVar2, (byte) 7);
                            h54Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232757);
                            uub.s(imageView2, wtb.F8, xi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            aw3 aw3Var2 = new aw3(context3, xi9Var.H0);
                            aw3Var2.setTextSize(1, 16.0f);
                            aw3Var2.setInputType(573441);
                            aw3Var2.setRawInputType(573441);
                            uub.D(aw3Var2, wtb.A6, xi9Var.H0);
                            uub.l(aw3Var2, 30, wtb.G6, xi9Var.H0);
                            aw3Var2.setCursorSize(pl.M(19.0f));
                            aw3Var2.setCursorWidth(1.5f);
                            aw3Var2.setHint(qf6.M0(2131749948, null));
                            uub.X(aw3Var2, wtb.E8, xi9Var.H0);
                            aw3Var2.setBackground(null);
                            frameLayout2.addView(aw3Var2, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            aw3Var2.addTextChangedListener(new qz(strArr2, h54Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                dy5Var2.r(frameLayout2, sye.o(-1, 44));
                                dy5Var2.k();
                            }
                            if (!pi9Var2.l.isEmpty()) {
                                dy5Var2.b(2131232365, qf6.M0(2131745382, null), new ti9(wi9Var2, (byte) 1), false);
                            }
                            dy5Var2.q(h54Var2);
                            dy5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        pi9 pi9Var3 = wi9Var2.c;
                        if (!pi9Var3.i.isEmpty()) {
                            final dy5 dy5Var3 = new dy5(xi9Var.c, xi9Var.H0, xi9Var.U1, false, true, false);
                            dy5Var3.t = false;
                            dy5Var3.j0 = true;
                            dy5Var3.d0(0.0f, pl.M(-8.0f));
                            dy5Var3.c0 = true;
                            dy5Var3.p = new jo1(dy5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(pi9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    wi9 wi9Var3 = wi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = xi9Var.a;
                            jic jicVar3 = new jic() {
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
                                    wi9 wi9Var3 = wi9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            lfc lfcVar = (lfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            pi9 pi9Var22 = wi9Var3.c;
                                            boolean isEmpty = pi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || ep9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) pi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ji9.b;
                                                    cec L = cec.L(ji9.class);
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
                                                arrayList32.add(fi9.i(qf6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lfc lfcVar2 = (lfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            pi9 pi9Var32 = wi9Var3.c;
                                            boolean isEmpty2 = pi9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pi9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!ep9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) pi9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = zh9.b;
                                                cec L2 = cec.L(zh9.class);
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
                                                arrayList4.add(fi9.i(qf6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lfc lfcVar3 = (lfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            pi9 pi9Var4 = wi9Var3.c;
                                            boolean isEmpty3 = pi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = pi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !ep9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) pi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = mi9.b;
                                                cec L3 = cec.L(mi9.class);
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
                                                arrayList5.add(fi9.i(qf6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            oic oicVar3 = new oic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    dy5 dy5Var22 = dy5Var3;
                                    wi9 wi9Var3 = wi9Var2;
                                    cec cecVar = (cec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cecVar.H).document.id;
                                            boolean contains = wi9Var3.c.k.contains(Long.valueOf(j));
                                            pi9 pi9Var22 = wi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = pi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pi9Var22.g;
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
                                                pi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            pi9Var22.p();
                                            dy5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) cecVar.H).backdrop_id;
                                            boolean contains2 = wi9Var3.c.l.contains(Integer.valueOf(i32));
                                            pi9 pi9Var32 = wi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = pi9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = pi9Var32.h;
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
                                                pi9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            pi9Var32.p();
                                            dy5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cecVar.H).document.id;
                                            boolean contains3 = wi9Var3.c.m.contains(Long.valueOf(j3));
                                            pi9 pi9Var4 = wi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = pi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pi9Var4.i;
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
                                                pi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            pi9Var4.p();
                                            dy5Var22.v();
                                            return;
                                    }
                                }
                            };
                            stb stbVar3 = xi9Var.H0;
                            Context context4 = context;
                            h54 h54Var3 = new h54(context4, i3, 0, false, jicVar3, oicVar3, null, stbVar3, (byte) 8);
                            h54Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232757);
                            uub.s(imageView3, wtb.F8, xi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            aw3 aw3Var3 = new aw3(context4, xi9Var.H0);
                            aw3Var3.setTextSize(1, 16.0f);
                            aw3Var3.setInputType(573441);
                            aw3Var3.setRawInputType(573441);
                            uub.D(aw3Var3, wtb.A6, xi9Var.H0);
                            uub.l(aw3Var3, 30, wtb.G6, xi9Var.H0);
                            aw3Var3.setCursorSize(pl.M(19.0f));
                            aw3Var3.setCursorWidth(1.5f);
                            aw3Var3.setHint(qf6.M0(2131749948, null));
                            uub.X(aw3Var3, wtb.E8, xi9Var.H0);
                            aw3Var3.setBackground(null);
                            frameLayout3.addView(aw3Var3, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            aw3Var3.addTextChangedListener(new qz(strArr3, h54Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                dy5Var3.r(frameLayout3, sye.o(-1, 44));
                                dy5Var3.k();
                            }
                            if (!pi9Var3.m.isEmpty()) {
                                dy5Var3.b(2131232365, qf6.M0(2131745382, null), new ti9(wi9Var2, (byte) 2), false);
                            }
                            dy5Var3.q(h54Var3);
                            dy5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        hi9 hi9Var3 = new hi9(this.H0, context, false);
        this.T1 = hi9Var3;
        hi9Var3.setValue(qf6.M0(2131750341, null));
        linearLayout.addView(hi9Var3, sye.t(-2, -2, 16, 0, 0, 6, 0));
        hi9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final xi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final wi9 wi9Var2 = wi9Var;
                xi9 xi9Var = this.b;
                switch (b) {
                    case 0:
                        pi9 pi9Var = wi9Var2.c;
                        if (!pi9Var.g.isEmpty()) {
                            final dy5 dy5Var = new dy5(xi9Var.c, xi9Var.H0, xi9Var.S1, false, true, false);
                            dy5Var.t = false;
                            dy5Var.j0 = true;
                            dy5Var.d0(0.0f, pl.M(-8.0f));
                            dy5Var.c0 = true;
                            dy5Var.p = new jo1(dy5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(pi9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    wi9 wi9Var3 = wi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = xi9Var.a;
                            jic jicVar = new jic() {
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
                                    wi9 wi9Var3 = wi9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            lfc lfcVar = (lfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            pi9 pi9Var22 = wi9Var3.c;
                                            boolean isEmpty = pi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || ep9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) pi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ji9.b;
                                                    cec L = cec.L(ji9.class);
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
                                                arrayList32.add(fi9.i(qf6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lfc lfcVar2 = (lfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            pi9 pi9Var32 = wi9Var3.c;
                                            boolean isEmpty2 = pi9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pi9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!ep9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) pi9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = zh9.b;
                                                cec L2 = cec.L(zh9.class);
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
                                                arrayList4.add(fi9.i(qf6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lfc lfcVar3 = (lfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            pi9 pi9Var4 = wi9Var3.c;
                                            boolean isEmpty3 = pi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = pi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !ep9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) pi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = mi9.b;
                                                cec L3 = cec.L(mi9.class);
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
                                                arrayList5.add(fi9.i(qf6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            oic oicVar = new oic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    dy5 dy5Var22 = dy5Var;
                                    wi9 wi9Var3 = wi9Var2;
                                    cec cecVar = (cec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cecVar.H).document.id;
                                            boolean contains = wi9Var3.c.k.contains(Long.valueOf(j));
                                            pi9 pi9Var22 = wi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = pi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pi9Var22.g;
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
                                                pi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            pi9Var22.p();
                                            dy5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) cecVar.H).backdrop_id;
                                            boolean contains2 = wi9Var3.c.l.contains(Integer.valueOf(i32));
                                            pi9 pi9Var32 = wi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = pi9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = pi9Var32.h;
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
                                                pi9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            pi9Var32.p();
                                            dy5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cecVar.H).document.id;
                                            boolean contains3 = wi9Var3.c.m.contains(Long.valueOf(j3));
                                            pi9 pi9Var4 = wi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = pi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pi9Var4.i;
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
                                                pi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            pi9Var4.p();
                                            dy5Var22.v();
                                            return;
                                    }
                                }
                            };
                            stb stbVar = xi9Var.H0;
                            Context context2 = context;
                            h54 h54Var = new h54(context2, i, 0, false, jicVar, oicVar, null, stbVar, (byte) 6);
                            h54Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232757);
                            uub.s(imageView, wtb.F8, xi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            aw3 aw3Var = new aw3(context2, xi9Var.H0);
                            aw3Var.setTextSize(1, 16.0f);
                            aw3Var.setInputType(573441);
                            aw3Var.setRawInputType(573441);
                            uub.D(aw3Var, wtb.A6, xi9Var.H0);
                            uub.l(aw3Var, 30, wtb.G6, xi9Var.H0);
                            aw3Var.setCursorSize(pl.M(19.0f));
                            aw3Var.setCursorWidth(1.5f);
                            aw3Var.setHint(qf6.M0(2131749948, null));
                            uub.X(aw3Var, wtb.E8, xi9Var.H0);
                            aw3Var.setBackground(null);
                            frameLayout.addView(aw3Var, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            aw3Var.addTextChangedListener(new qz(strArr, h54Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                dy5Var.r(frameLayout, sye.o(-1, 44));
                                dy5Var.k();
                            }
                            if (!pi9Var.k.isEmpty()) {
                                dy5Var.b(2131232365, qf6.M0(2131745382, null), new ti9(wi9Var2, (byte) 0), false);
                            }
                            dy5Var.q(h54Var);
                            dy5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        pi9 pi9Var2 = wi9Var2.c;
                        if (!pi9Var2.h.isEmpty()) {
                            final dy5 dy5Var2 = new dy5(xi9Var.c, xi9Var.H0, xi9Var.T1, false, true, false);
                            dy5Var2.t = false;
                            dy5Var2.j0 = true;
                            dy5Var2.d0(0.0f, pl.M(-8.0f));
                            dy5Var2.c0 = true;
                            dy5Var2.p = new jo1(dy5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(pi9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    wi9 wi9Var3 = wi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = xi9Var.a;
                            jic jicVar2 = new jic() {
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
                                    wi9 wi9Var3 = wi9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            lfc lfcVar = (lfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            pi9 pi9Var22 = wi9Var3.c;
                                            boolean isEmpty = pi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || ep9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) pi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ji9.b;
                                                    cec L = cec.L(ji9.class);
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
                                                arrayList32.add(fi9.i(qf6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lfc lfcVar2 = (lfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            pi9 pi9Var32 = wi9Var3.c;
                                            boolean isEmpty2 = pi9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pi9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!ep9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) pi9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = zh9.b;
                                                cec L2 = cec.L(zh9.class);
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
                                                arrayList4.add(fi9.i(qf6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lfc lfcVar3 = (lfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            pi9 pi9Var4 = wi9Var3.c;
                                            boolean isEmpty3 = pi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = pi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !ep9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) pi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = mi9.b;
                                                cec L3 = cec.L(mi9.class);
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
                                                arrayList5.add(fi9.i(qf6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            oic oicVar2 = new oic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    dy5 dy5Var22 = dy5Var2;
                                    wi9 wi9Var3 = wi9Var2;
                                    cec cecVar = (cec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cecVar.H).document.id;
                                            boolean contains = wi9Var3.c.k.contains(Long.valueOf(j));
                                            pi9 pi9Var22 = wi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = pi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pi9Var22.g;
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
                                                pi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            pi9Var22.p();
                                            dy5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) cecVar.H).backdrop_id;
                                            boolean contains2 = wi9Var3.c.l.contains(Integer.valueOf(i32));
                                            pi9 pi9Var32 = wi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = pi9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = pi9Var32.h;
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
                                                pi9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            pi9Var32.p();
                                            dy5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cecVar.H).document.id;
                                            boolean contains3 = wi9Var3.c.m.contains(Long.valueOf(j3));
                                            pi9 pi9Var4 = wi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = pi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pi9Var4.i;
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
                                                pi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            pi9Var4.p();
                                            dy5Var22.v();
                                            return;
                                    }
                                }
                            };
                            stb stbVar2 = xi9Var.H0;
                            Context context3 = context;
                            h54 h54Var2 = new h54(context3, i2, 0, false, jicVar2, oicVar2, null, stbVar2, (byte) 7);
                            h54Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232757);
                            uub.s(imageView2, wtb.F8, xi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            aw3 aw3Var2 = new aw3(context3, xi9Var.H0);
                            aw3Var2.setTextSize(1, 16.0f);
                            aw3Var2.setInputType(573441);
                            aw3Var2.setRawInputType(573441);
                            uub.D(aw3Var2, wtb.A6, xi9Var.H0);
                            uub.l(aw3Var2, 30, wtb.G6, xi9Var.H0);
                            aw3Var2.setCursorSize(pl.M(19.0f));
                            aw3Var2.setCursorWidth(1.5f);
                            aw3Var2.setHint(qf6.M0(2131749948, null));
                            uub.X(aw3Var2, wtb.E8, xi9Var.H0);
                            aw3Var2.setBackground(null);
                            frameLayout2.addView(aw3Var2, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            aw3Var2.addTextChangedListener(new qz(strArr2, h54Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                dy5Var2.r(frameLayout2, sye.o(-1, 44));
                                dy5Var2.k();
                            }
                            if (!pi9Var2.l.isEmpty()) {
                                dy5Var2.b(2131232365, qf6.M0(2131745382, null), new ti9(wi9Var2, (byte) 1), false);
                            }
                            dy5Var2.q(h54Var2);
                            dy5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        pi9 pi9Var3 = wi9Var2.c;
                        if (!pi9Var3.i.isEmpty()) {
                            final dy5 dy5Var3 = new dy5(xi9Var.c, xi9Var.H0, xi9Var.U1, false, true, false);
                            dy5Var3.t = false;
                            dy5Var3.j0 = true;
                            dy5Var3.d0(0.0f, pl.M(-8.0f));
                            dy5Var3.c0 = true;
                            dy5Var3.p = new jo1(dy5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(pi9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    wi9 wi9Var3 = wi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = xi9Var.a;
                            jic jicVar3 = new jic() {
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
                                    wi9 wi9Var3 = wi9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            lfc lfcVar = (lfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            pi9 pi9Var22 = wi9Var3.c;
                                            boolean isEmpty = pi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || ep9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) pi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ji9.b;
                                                    cec L = cec.L(ji9.class);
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
                                                arrayList32.add(fi9.i(qf6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lfc lfcVar2 = (lfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            pi9 pi9Var32 = wi9Var3.c;
                                            boolean isEmpty2 = pi9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pi9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!ep9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) pi9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = zh9.b;
                                                cec L2 = cec.L(zh9.class);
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
                                                arrayList4.add(fi9.i(qf6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lfc lfcVar3 = (lfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            pi9 pi9Var4 = wi9Var3.c;
                                            boolean isEmpty3 = pi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = pi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !ep9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) pi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = mi9.b;
                                                cec L3 = cec.L(mi9.class);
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
                                                arrayList5.add(fi9.i(qf6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            oic oicVar3 = new oic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    dy5 dy5Var22 = dy5Var3;
                                    wi9 wi9Var3 = wi9Var2;
                                    cec cecVar = (cec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cecVar.H).document.id;
                                            boolean contains = wi9Var3.c.k.contains(Long.valueOf(j));
                                            pi9 pi9Var22 = wi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = pi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pi9Var22.g;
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
                                                pi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            pi9Var22.p();
                                            dy5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) cecVar.H).backdrop_id;
                                            boolean contains2 = wi9Var3.c.l.contains(Integer.valueOf(i32));
                                            pi9 pi9Var32 = wi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = pi9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = pi9Var32.h;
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
                                                pi9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            pi9Var32.p();
                                            dy5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cecVar.H).document.id;
                                            boolean contains3 = wi9Var3.c.m.contains(Long.valueOf(j3));
                                            pi9 pi9Var4 = wi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = pi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pi9Var4.i;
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
                                                pi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            pi9Var4.p();
                                            dy5Var22.v();
                                            return;
                                    }
                                }
                            };
                            stb stbVar3 = xi9Var.H0;
                            Context context4 = context;
                            h54 h54Var3 = new h54(context4, i3, 0, false, jicVar3, oicVar3, null, stbVar3, (byte) 8);
                            h54Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232757);
                            uub.s(imageView3, wtb.F8, xi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            aw3 aw3Var3 = new aw3(context4, xi9Var.H0);
                            aw3Var3.setTextSize(1, 16.0f);
                            aw3Var3.setInputType(573441);
                            aw3Var3.setRawInputType(573441);
                            uub.D(aw3Var3, wtb.A6, xi9Var.H0);
                            uub.l(aw3Var3, 30, wtb.G6, xi9Var.H0);
                            aw3Var3.setCursorSize(pl.M(19.0f));
                            aw3Var3.setCursorWidth(1.5f);
                            aw3Var3.setHint(qf6.M0(2131749948, null));
                            uub.X(aw3Var3, wtb.E8, xi9Var.H0);
                            aw3Var3.setBackground(null);
                            frameLayout3.addView(aw3Var3, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            aw3Var3.addTextChangedListener(new qz(strArr3, h54Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                dy5Var3.r(frameLayout3, sye.o(-1, 44));
                                dy5Var3.k();
                            }
                            if (!pi9Var3.m.isEmpty()) {
                                dy5Var3.b(2131232365, qf6.M0(2131745382, null), new ti9(wi9Var2, (byte) 2), false);
                            }
                            dy5Var3.q(h54Var3);
                            dy5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        hi9 hi9Var4 = new hi9(this.H0, context, false);
        this.U1 = hi9Var4;
        hi9Var4.setValue(qf6.M0(2131750333, null));
        linearLayout.addView(hi9Var4, sye.t(-2, -2, 16, 0, 0, 0, 0));
        hi9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final xi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final wi9 wi9Var2 = wi9Var;
                xi9 xi9Var = this.b;
                switch (b) {
                    case 0:
                        pi9 pi9Var = wi9Var2.c;
                        if (!pi9Var.g.isEmpty()) {
                            final dy5 dy5Var = new dy5(xi9Var.c, xi9Var.H0, xi9Var.S1, false, true, false);
                            dy5Var.t = false;
                            dy5Var.j0 = true;
                            dy5Var.d0(0.0f, pl.M(-8.0f));
                            dy5Var.c0 = true;
                            dy5Var.p = new jo1(dy5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(pi9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    wi9 wi9Var3 = wi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = xi9Var.a;
                            jic jicVar = new jic() {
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
                                    wi9 wi9Var3 = wi9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            lfc lfcVar = (lfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            pi9 pi9Var22 = wi9Var3.c;
                                            boolean isEmpty = pi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || ep9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) pi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ji9.b;
                                                    cec L = cec.L(ji9.class);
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
                                                arrayList32.add(fi9.i(qf6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lfc lfcVar2 = (lfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            pi9 pi9Var32 = wi9Var3.c;
                                            boolean isEmpty2 = pi9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pi9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!ep9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) pi9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = zh9.b;
                                                cec L2 = cec.L(zh9.class);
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
                                                arrayList4.add(fi9.i(qf6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lfc lfcVar3 = (lfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            pi9 pi9Var4 = wi9Var3.c;
                                            boolean isEmpty3 = pi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = pi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !ep9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) pi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = mi9.b;
                                                cec L3 = cec.L(mi9.class);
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
                                                arrayList5.add(fi9.i(qf6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            oic oicVar = new oic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    dy5 dy5Var22 = dy5Var;
                                    wi9 wi9Var3 = wi9Var2;
                                    cec cecVar = (cec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cecVar.H).document.id;
                                            boolean contains = wi9Var3.c.k.contains(Long.valueOf(j));
                                            pi9 pi9Var22 = wi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = pi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pi9Var22.g;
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
                                                pi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            pi9Var22.p();
                                            dy5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) cecVar.H).backdrop_id;
                                            boolean contains2 = wi9Var3.c.l.contains(Integer.valueOf(i32));
                                            pi9 pi9Var32 = wi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = pi9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = pi9Var32.h;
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
                                                pi9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            pi9Var32.p();
                                            dy5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cecVar.H).document.id;
                                            boolean contains3 = wi9Var3.c.m.contains(Long.valueOf(j3));
                                            pi9 pi9Var4 = wi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = pi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pi9Var4.i;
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
                                                pi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            pi9Var4.p();
                                            dy5Var22.v();
                                            return;
                                    }
                                }
                            };
                            stb stbVar = xi9Var.H0;
                            Context context2 = context;
                            h54 h54Var = new h54(context2, i, 0, false, jicVar, oicVar, null, stbVar, (byte) 6);
                            h54Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232757);
                            uub.s(imageView, wtb.F8, xi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            aw3 aw3Var = new aw3(context2, xi9Var.H0);
                            aw3Var.setTextSize(1, 16.0f);
                            aw3Var.setInputType(573441);
                            aw3Var.setRawInputType(573441);
                            uub.D(aw3Var, wtb.A6, xi9Var.H0);
                            uub.l(aw3Var, 30, wtb.G6, xi9Var.H0);
                            aw3Var.setCursorSize(pl.M(19.0f));
                            aw3Var.setCursorWidth(1.5f);
                            aw3Var.setHint(qf6.M0(2131749948, null));
                            uub.X(aw3Var, wtb.E8, xi9Var.H0);
                            aw3Var.setBackground(null);
                            frameLayout.addView(aw3Var, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            aw3Var.addTextChangedListener(new qz(strArr, h54Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                dy5Var.r(frameLayout, sye.o(-1, 44));
                                dy5Var.k();
                            }
                            if (!pi9Var.k.isEmpty()) {
                                dy5Var.b(2131232365, qf6.M0(2131745382, null), new ti9(wi9Var2, (byte) 0), false);
                            }
                            dy5Var.q(h54Var);
                            dy5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        pi9 pi9Var2 = wi9Var2.c;
                        if (!pi9Var2.h.isEmpty()) {
                            final dy5 dy5Var2 = new dy5(xi9Var.c, xi9Var.H0, xi9Var.T1, false, true, false);
                            dy5Var2.t = false;
                            dy5Var2.j0 = true;
                            dy5Var2.d0(0.0f, pl.M(-8.0f));
                            dy5Var2.c0 = true;
                            dy5Var2.p = new jo1(dy5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(pi9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    wi9 wi9Var3 = wi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = xi9Var.a;
                            jic jicVar2 = new jic() {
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
                                    wi9 wi9Var3 = wi9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            lfc lfcVar = (lfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            pi9 pi9Var22 = wi9Var3.c;
                                            boolean isEmpty = pi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || ep9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) pi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ji9.b;
                                                    cec L = cec.L(ji9.class);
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
                                                arrayList32.add(fi9.i(qf6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lfc lfcVar2 = (lfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            pi9 pi9Var32 = wi9Var3.c;
                                            boolean isEmpty2 = pi9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pi9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!ep9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) pi9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = zh9.b;
                                                cec L2 = cec.L(zh9.class);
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
                                                arrayList4.add(fi9.i(qf6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lfc lfcVar3 = (lfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            pi9 pi9Var4 = wi9Var3.c;
                                            boolean isEmpty3 = pi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = pi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !ep9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) pi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = mi9.b;
                                                cec L3 = cec.L(mi9.class);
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
                                                arrayList5.add(fi9.i(qf6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            oic oicVar2 = new oic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    dy5 dy5Var22 = dy5Var2;
                                    wi9 wi9Var3 = wi9Var2;
                                    cec cecVar = (cec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cecVar.H).document.id;
                                            boolean contains = wi9Var3.c.k.contains(Long.valueOf(j));
                                            pi9 pi9Var22 = wi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = pi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pi9Var22.g;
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
                                                pi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            pi9Var22.p();
                                            dy5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) cecVar.H).backdrop_id;
                                            boolean contains2 = wi9Var3.c.l.contains(Integer.valueOf(i32));
                                            pi9 pi9Var32 = wi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = pi9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = pi9Var32.h;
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
                                                pi9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            pi9Var32.p();
                                            dy5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cecVar.H).document.id;
                                            boolean contains3 = wi9Var3.c.m.contains(Long.valueOf(j3));
                                            pi9 pi9Var4 = wi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = pi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pi9Var4.i;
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
                                                pi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            pi9Var4.p();
                                            dy5Var22.v();
                                            return;
                                    }
                                }
                            };
                            stb stbVar2 = xi9Var.H0;
                            Context context3 = context;
                            h54 h54Var2 = new h54(context3, i2, 0, false, jicVar2, oicVar2, null, stbVar2, (byte) 7);
                            h54Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232757);
                            uub.s(imageView2, wtb.F8, xi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            aw3 aw3Var2 = new aw3(context3, xi9Var.H0);
                            aw3Var2.setTextSize(1, 16.0f);
                            aw3Var2.setInputType(573441);
                            aw3Var2.setRawInputType(573441);
                            uub.D(aw3Var2, wtb.A6, xi9Var.H0);
                            uub.l(aw3Var2, 30, wtb.G6, xi9Var.H0);
                            aw3Var2.setCursorSize(pl.M(19.0f));
                            aw3Var2.setCursorWidth(1.5f);
                            aw3Var2.setHint(qf6.M0(2131749948, null));
                            uub.X(aw3Var2, wtb.E8, xi9Var.H0);
                            aw3Var2.setBackground(null);
                            frameLayout2.addView(aw3Var2, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            aw3Var2.addTextChangedListener(new qz(strArr2, h54Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                dy5Var2.r(frameLayout2, sye.o(-1, 44));
                                dy5Var2.k();
                            }
                            if (!pi9Var2.l.isEmpty()) {
                                dy5Var2.b(2131232365, qf6.M0(2131745382, null), new ti9(wi9Var2, (byte) 1), false);
                            }
                            dy5Var2.q(h54Var2);
                            dy5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        pi9 pi9Var3 = wi9Var2.c;
                        if (!pi9Var3.i.isEmpty()) {
                            final dy5 dy5Var3 = new dy5(xi9Var.c, xi9Var.H0, xi9Var.U1, false, true, false);
                            dy5Var3.t = false;
                            dy5Var3.j0 = true;
                            dy5Var3.d0(0.0f, pl.M(-8.0f));
                            dy5Var3.c0 = true;
                            dy5Var3.p = new jo1(dy5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(pi9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    wi9 wi9Var3 = wi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) wi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) wi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) wi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = xi9Var.a;
                            jic jicVar3 = new jic() {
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
                                    wi9 wi9Var3 = wi9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            lfc lfcVar = (lfc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            pi9 pi9Var22 = wi9Var3.c;
                                            boolean isEmpty = pi9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = pi9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || ep9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) pi9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ji9.b;
                                                    cec L = cec.L(ji9.class);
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
                                                arrayList32.add(fi9.i(qf6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lfc lfcVar2 = (lfc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            pi9 pi9Var32 = wi9Var3.c;
                                            boolean isEmpty2 = pi9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = pi9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!ep9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) pi9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = zh9.b;
                                                cec L2 = cec.L(zh9.class);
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
                                                arrayList4.add(fi9.i(qf6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lfc lfcVar3 = (lfc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            pi9 pi9Var4 = wi9Var3.c;
                                            boolean isEmpty3 = pi9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = pi9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !ep9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) pi9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = mi9.b;
                                                cec L3 = cec.L(mi9.class);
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
                                                arrayList5.add(fi9.i(qf6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            oic oicVar3 = new oic() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    dy5 dy5Var22 = dy5Var3;
                                    wi9 wi9Var3 = wi9Var2;
                                    cec cecVar = (cec) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cecVar.H).document.id;
                                            boolean contains = wi9Var3.c.k.contains(Long.valueOf(j));
                                            pi9 pi9Var22 = wi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = pi9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = pi9Var22.g;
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
                                                pi9Var22.k.remove(Long.valueOf(j));
                                            }
                                            pi9Var22.p();
                                            dy5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) cecVar.H).backdrop_id;
                                            boolean contains2 = wi9Var3.c.l.contains(Integer.valueOf(i32));
                                            pi9 pi9Var32 = wi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = pi9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = pi9Var32.h;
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
                                                pi9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            pi9Var32.p();
                                            dy5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cecVar.H).document.id;
                                            boolean contains3 = wi9Var3.c.m.contains(Long.valueOf(j3));
                                            pi9 pi9Var4 = wi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = pi9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = pi9Var4.i;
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
                                                pi9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            pi9Var4.p();
                                            dy5Var22.v();
                                            return;
                                    }
                                }
                            };
                            stb stbVar3 = xi9Var.H0;
                            Context context4 = context;
                            h54 h54Var3 = new h54(context4, i3, 0, false, jicVar3, oicVar3, null, stbVar3, (byte) 8);
                            h54Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232757);
                            uub.s(imageView3, wtb.F8, xi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, sye.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            aw3 aw3Var3 = new aw3(context4, xi9Var.H0);
                            aw3Var3.setTextSize(1, 16.0f);
                            aw3Var3.setInputType(573441);
                            aw3Var3.setRawInputType(573441);
                            uub.D(aw3Var3, wtb.A6, xi9Var.H0);
                            uub.l(aw3Var3, 30, wtb.G6, xi9Var.H0);
                            aw3Var3.setCursorSize(pl.M(19.0f));
                            aw3Var3.setCursorWidth(1.5f);
                            aw3Var3.setHint(qf6.M0(2131749948, null));
                            uub.X(aw3Var3, wtb.E8, xi9Var.H0);
                            aw3Var3.setBackground(null);
                            frameLayout3.addView(aw3Var3, sye.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            aw3Var3.addTextChangedListener(new qz(strArr3, h54Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                dy5Var3.r(frameLayout3, sye.o(-1, 44));
                                dy5Var3.k();
                            }
                            if (!pi9Var3.m.isEmpty()) {
                                dy5Var3.b(2131232365, qf6.M0(2131745382, null), new ti9(wi9Var2, (byte) 2), false);
                            }
                            dy5Var3.q(h54Var3);
                            dy5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        n95 n95Var = new n95(3);
        n95Var.O = new bs1(this, (byte) 14);
        this.j1.setLayoutManager(n95Var);
        this.j1.setOnItemClickListener(new md8(this, wi9Var, (byte) 21));
        this.j1.setPadding(pl.M(8.0f) + this.s0, 0, pl.M(8.0f) + this.s0, 0);
        this.j1.setOnScrollListener(new mu7(this, (byte) 13));
        zd3 zd3Var = new zd3();
        zd3Var.m = false;
        zd3Var.C = false;
        zd3Var.o(k63.h);
        zd3Var.n(350L);
        this.j1.setItemAnimator(zd3Var);
        this.j1.setItemSelectorColorProvider(new zf8((byte) 19));
        bza bzaVar = new bza(context);
        this.V1 = bzaVar;
        int M = pl.M(20.0f);
        int M2 = pl.M(9.0f);
        bzaVar.h = M;
        bzaVar.n = M2;
        bzaVar.setRoundRadius(pl.M(22.0f));
        bzaVar.setFullRect(true);
        pl.m2(new bn9(bzaVar, (byte) 8), 12.0f, 12, new ArrayList());
        bzaVar.setPivotY(0.0f);
        this.c.addView(bzaVar, sye.e(-1, -2, 55));
        this.Z1.O(false);
        wi9Var.d = new ui9(this, (byte) 1);
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        wb wbVar = new wb(this, mc9Var, getContext(), this.a, new rn8(this, (byte) 10), this.H0, (byte) 3);
        this.Z1 = wbVar;
        return wbVar;
    }

    @Override
    public final CharSequence E0() {
        String str = this.O1;
        if (str != null) {
            return str;
        }
        return qf6.M0(2131749709, null);
    }

    @Override
    public final void J0(float f) {
        float y = this.b.getY() + f;
        bza bzaVar = this.V1;
        float measuredHeight = y - bzaVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + pl.M(8.0f)) / bzaVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / pl.O(128.0f))));
        }
        bzaVar.setScaleX(l);
        bzaVar.setScaleY(l);
        bzaVar.setAlpha(pl.z1(l, 0.5f, 1.0f));
        bzaVar.setTranslationY(measuredHeight);
    }

    public final void T0() {
        int S;
        cec G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            mc9 mc9Var = this.j1;
            if (i >= mc9Var.getChildCount()) {
                break;
            }
            View childAt = mc9Var.getChildAt(i);
            if ((childAt instanceof mn4) && (S = RecyclerView.S(childAt) - 1) >= 0 && (G = this.Z1.G(S)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        wi9 wi9Var = this.P1;
        if (z) {
            wi9Var.b.a();
        }
        if (z2) {
            wi9Var.c.o(false);
        }
    }
}
