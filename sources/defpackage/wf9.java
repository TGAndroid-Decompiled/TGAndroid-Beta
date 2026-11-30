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
public final class wf9 extends oy0 {
    public static final int f2 = 0;
    public final String S1;
    public final vf9 T1;
    public final HorizontalScrollView U1;
    public final gf9 V1;
    public final gf9 W1;
    public final gf9 X1;
    public final gf9 Y1;
    public final vva Z1;
    public s62 a2;
    public final HashSet b2;
    public boolean c2;
    public vb d2;
    public boolean e2;

    public wf9(final Context context, String str, final vf9 vf9Var) {
        super(2, (kqb) null, context, false);
        this.b2 = new HashSet();
        this.E1 = gl.M(12.0f);
        J();
        this.S1 = str;
        this.T1 = vf9Var;
        this.o1.setTitle(K0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(gl.M(11.0f), gl.M(6.0f), gl.M(11.0f), gl.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.U1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        gf9 gf9Var = new gf9(this.J0, context, false);
        this.V1 = gf9Var;
        gf9Var.setSorting(vf9Var.c.q);
        linearLayout.addView(gf9Var, que.t(-2, -2, 16, 0, 0, 6, 0));
        gf9Var.setOnClickListener(new sz8(this, vf9Var, (byte) 5));
        gf9 gf9Var2 = new gf9(this.J0, context, false);
        this.W1 = gf9Var2;
        gf9Var2.setValue(sc6.M0(2131750340, null));
        linearLayout.addView(gf9Var2, que.t(-2, -2, 16, 0, 0, 6, 0));
        gf9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final wf9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final vf9 vf9Var2 = vf9Var;
                wf9 wf9Var = this.b;
                switch (b) {
                    case 0:
                        of9 of9Var = vf9Var2.c;
                        if (!of9Var.g.isEmpty()) {
                            final gv5 gv5Var = new gv5(wf9Var.c, wf9Var.J0, wf9Var.W1, false, true, false);
                            gv5Var.t = false;
                            gv5Var.j0 = true;
                            gv5Var.d0(0.0f, gl.M(-8.0f));
                            gv5Var.c0 = true;
                            gv5Var.p = new xn1(gv5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(of9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    vf9 vf9Var3 = vf9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = wf9Var.a;
                            zec zecVar = new zec() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i2;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList2 = arrayList;
                                    vf9 vf9Var3 = vf9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            ccc cccVar = (ccc) obj2;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            of9 of9Var2 = vf9Var3.c;
                                            boolean isEmpty = of9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = of9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || ck9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) of9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = if9.b;
                                                    tac K = tac.K(if9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList3.add(K);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                arrayList3.add(ef9.i(sc6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ccc cccVar2 = (ccc) obj2;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            of9 of9Var3 = vf9Var3.c;
                                            boolean isEmpty2 = of9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList2.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = of9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!ck9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) of9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = ye9.b;
                                                tac K2 = tac.K(ye9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ef9.i(sc6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ccc cccVar3 = (ccc) obj2;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            of9 of9Var4 = vf9Var3.c;
                                            boolean isEmpty3 = of9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList2.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = of9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !ck9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) of9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i2 = z;
                                                } else {
                                                    i2 = num3.intValue();
                                                }
                                                int i8 = lf9.b;
                                                tac K3 = tac.K(lf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i2;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ef9.i(sc6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            efc efcVar = new efc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i2 = 0;
                                    gv5 gv5Var2 = gv5Var;
                                    vf9 vf9Var3 = vf9Var2;
                                    tac tacVar = (tac) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) tacVar.H).document.id;
                                            boolean contains = vf9Var3.c.k.contains(Long.valueOf(j));
                                            of9 of9Var2 = vf9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = of9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = of9Var2.g;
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
                                                of9Var2.k.remove(Long.valueOf(j));
                                            }
                                            of9Var2.p();
                                            gv5Var2.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) tacVar.H).backdrop_id;
                                            boolean contains2 = vf9Var3.c.l.contains(Integer.valueOf(i3));
                                            of9 of9Var3 = vf9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = of9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = of9Var3.h;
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
                                                of9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            of9Var3.p();
                                            gv5Var2.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) tacVar.H).document.id;
                                            boolean contains3 = vf9Var3.c.m.contains(Long.valueOf(j3));
                                            of9 of9Var4 = vf9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = of9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = of9Var4.i;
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
                                                of9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            of9Var4.p();
                                            gv5Var2.v();
                                            return;
                                    }
                                }
                            };
                            kqb kqbVar = wf9Var.J0;
                            Context context2 = context;
                            m34 m34Var = new m34(context2, i, 0, false, zecVar, efcVar, null, kqbVar, (byte) 6);
                            m34Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232756);
                            nrb.s(imageView, pqb.F8, wf9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, que.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hu3 hu3Var = new hu3(context2, wf9Var.J0);
                            hu3Var.setTextSize(1, 16.0f);
                            hu3Var.setInputType(573441);
                            hu3Var.setRawInputType(573441);
                            nrb.D(hu3Var, pqb.A6, wf9Var.J0);
                            nrb.l(hu3Var, 30, pqb.G6, wf9Var.J0);
                            hu3Var.setCursorSize(gl.M(19.0f));
                            hu3Var.setCursorWidth(1.5f);
                            hu3Var.setHint(sc6.M0(2131749948, null));
                            nrb.X(hu3Var, pqb.E8, wf9Var.J0);
                            hu3Var.setBackground(null);
                            frameLayout.addView(hu3Var, que.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hu3Var.addTextChangedListener(new qy(strArr, m34Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                gv5Var.r(frameLayout, que.o(-1, 44));
                                gv5Var.k();
                            }
                            if (!of9Var.k.isEmpty()) {
                                gv5Var.b(2131232365, sc6.M0(2131745390, null), new sf9(vf9Var2, (byte) 0), false);
                            }
                            gv5Var.q(m34Var);
                            gv5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        of9 of9Var2 = vf9Var2.c;
                        if (!of9Var2.h.isEmpty()) {
                            final gv5 gv5Var2 = new gv5(wf9Var.c, wf9Var.J0, wf9Var.X1, false, true, false);
                            gv5Var2.t = false;
                            gv5Var2.j0 = true;
                            gv5Var2.d0(0.0f, gl.M(-8.0f));
                            gv5Var2.c0 = true;
                            gv5Var2.p = new xn1(gv5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(of9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    vf9 vf9Var3 = vf9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = wf9Var.a;
                            zec zecVar2 = new zec() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    vf9 vf9Var3 = vf9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            ccc cccVar = (ccc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            of9 of9Var22 = vf9Var3.c;
                                            boolean isEmpty = of9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList22.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = of9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || ck9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) of9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = if9.b;
                                                    tac K = tac.K(if9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList3.add(K);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                arrayList3.add(ef9.i(sc6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ccc cccVar2 = (ccc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            of9 of9Var3 = vf9Var3.c;
                                            boolean isEmpty2 = of9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = of9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!ck9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) of9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = ye9.b;
                                                tac K2 = tac.K(ye9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ef9.i(sc6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ccc cccVar3 = (ccc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            of9 of9Var4 = vf9Var3.c;
                                            boolean isEmpty3 = of9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = of9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !ck9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) of9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = lf9.b;
                                                tac K3 = tac.K(lf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ef9.i(sc6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            efc efcVar2 = new efc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    gv5 gv5Var22 = gv5Var2;
                                    vf9 vf9Var3 = vf9Var2;
                                    tac tacVar = (tac) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) tacVar.H).document.id;
                                            boolean contains = vf9Var3.c.k.contains(Long.valueOf(j));
                                            of9 of9Var22 = vf9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = of9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = of9Var22.g;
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
                                                of9Var22.k.remove(Long.valueOf(j));
                                            }
                                            of9Var22.p();
                                            gv5Var22.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) tacVar.H).backdrop_id;
                                            boolean contains2 = vf9Var3.c.l.contains(Integer.valueOf(i3));
                                            of9 of9Var3 = vf9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = of9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = of9Var3.h;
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
                                                of9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            of9Var3.p();
                                            gv5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) tacVar.H).document.id;
                                            boolean contains3 = vf9Var3.c.m.contains(Long.valueOf(j3));
                                            of9 of9Var4 = vf9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = of9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = of9Var4.i;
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
                                                of9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            of9Var4.p();
                                            gv5Var22.v();
                                            return;
                                    }
                                }
                            };
                            kqb kqbVar2 = wf9Var.J0;
                            Context context3 = context;
                            m34 m34Var2 = new m34(context3, i2, 0, false, zecVar2, efcVar2, null, kqbVar2, (byte) 7);
                            m34Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232756);
                            nrb.s(imageView2, pqb.F8, wf9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, que.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hu3 hu3Var2 = new hu3(context3, wf9Var.J0);
                            hu3Var2.setTextSize(1, 16.0f);
                            hu3Var2.setInputType(573441);
                            hu3Var2.setRawInputType(573441);
                            nrb.D(hu3Var2, pqb.A6, wf9Var.J0);
                            nrb.l(hu3Var2, 30, pqb.G6, wf9Var.J0);
                            hu3Var2.setCursorSize(gl.M(19.0f));
                            hu3Var2.setCursorWidth(1.5f);
                            hu3Var2.setHint(sc6.M0(2131749948, null));
                            nrb.X(hu3Var2, pqb.E8, wf9Var.J0);
                            hu3Var2.setBackground(null);
                            frameLayout2.addView(hu3Var2, que.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hu3Var2.addTextChangedListener(new qy(strArr2, m34Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                gv5Var2.r(frameLayout2, que.o(-1, 44));
                                gv5Var2.k();
                            }
                            if (!of9Var2.l.isEmpty()) {
                                gv5Var2.b(2131232365, sc6.M0(2131745390, null), new sf9(vf9Var2, (byte) 1), false);
                            }
                            gv5Var2.q(m34Var2);
                            gv5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        of9 of9Var3 = vf9Var2.c;
                        if (!of9Var3.i.isEmpty()) {
                            final gv5 gv5Var3 = new gv5(wf9Var.c, wf9Var.J0, wf9Var.Y1, false, true, false);
                            gv5Var3.t = false;
                            gv5Var3.j0 = true;
                            gv5Var3.d0(0.0f, gl.M(-8.0f));
                            gv5Var3.c0 = true;
                            gv5Var3.p = new xn1(gv5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(of9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    vf9 vf9Var3 = vf9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = wf9Var.a;
                            zec zecVar3 = new zec() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    vf9 vf9Var3 = vf9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ccc cccVar = (ccc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            of9 of9Var22 = vf9Var3.c;
                                            boolean isEmpty = of9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = of9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || ck9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) of9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = if9.b;
                                                    tac K = tac.K(if9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ef9.i(sc6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ccc cccVar2 = (ccc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            of9 of9Var32 = vf9Var3.c;
                                            boolean isEmpty2 = of9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = of9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!ck9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) of9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = ye9.b;
                                                tac K2 = tac.K(ye9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ef9.i(sc6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ccc cccVar3 = (ccc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            of9 of9Var4 = vf9Var3.c;
                                            boolean isEmpty3 = of9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = of9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !ck9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) of9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = lf9.b;
                                                tac K3 = tac.K(lf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ef9.i(sc6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            efc efcVar3 = new efc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    gv5 gv5Var22 = gv5Var3;
                                    vf9 vf9Var3 = vf9Var2;
                                    tac tacVar = (tac) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) tacVar.H).document.id;
                                            boolean contains = vf9Var3.c.k.contains(Long.valueOf(j));
                                            of9 of9Var22 = vf9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = of9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = of9Var22.g;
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
                                                of9Var22.k.remove(Long.valueOf(j));
                                            }
                                            of9Var22.p();
                                            gv5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) tacVar.H).backdrop_id;
                                            boolean contains2 = vf9Var3.c.l.contains(Integer.valueOf(i32));
                                            of9 of9Var32 = vf9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = of9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = of9Var32.h;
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
                                                of9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            of9Var32.p();
                                            gv5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) tacVar.H).document.id;
                                            boolean contains3 = vf9Var3.c.m.contains(Long.valueOf(j3));
                                            of9 of9Var4 = vf9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = of9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = of9Var4.i;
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
                                                of9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            of9Var4.p();
                                            gv5Var22.v();
                                            return;
                                    }
                                }
                            };
                            kqb kqbVar3 = wf9Var.J0;
                            Context context4 = context;
                            m34 m34Var3 = new m34(context4, i3, 0, false, zecVar3, efcVar3, null, kqbVar3, (byte) 8);
                            m34Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232756);
                            nrb.s(imageView3, pqb.F8, wf9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, que.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hu3 hu3Var3 = new hu3(context4, wf9Var.J0);
                            hu3Var3.setTextSize(1, 16.0f);
                            hu3Var3.setInputType(573441);
                            hu3Var3.setRawInputType(573441);
                            nrb.D(hu3Var3, pqb.A6, wf9Var.J0);
                            nrb.l(hu3Var3, 30, pqb.G6, wf9Var.J0);
                            hu3Var3.setCursorSize(gl.M(19.0f));
                            hu3Var3.setCursorWidth(1.5f);
                            hu3Var3.setHint(sc6.M0(2131749948, null));
                            nrb.X(hu3Var3, pqb.E8, wf9Var.J0);
                            hu3Var3.setBackground(null);
                            frameLayout3.addView(hu3Var3, que.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hu3Var3.addTextChangedListener(new qy(strArr3, m34Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                gv5Var3.r(frameLayout3, que.o(-1, 44));
                                gv5Var3.k();
                            }
                            if (!of9Var3.m.isEmpty()) {
                                gv5Var3.b(2131232365, sc6.M0(2131745390, null), new sf9(vf9Var2, (byte) 2), false);
                            }
                            gv5Var3.q(m34Var3);
                            gv5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        gf9 gf9Var3 = new gf9(this.J0, context, false);
        this.X1 = gf9Var3;
        gf9Var3.setValue(sc6.M0(2131750341, null));
        linearLayout.addView(gf9Var3, que.t(-2, -2, 16, 0, 0, 6, 0));
        gf9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final wf9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final vf9 vf9Var2 = vf9Var;
                wf9 wf9Var = this.b;
                switch (b) {
                    case 0:
                        of9 of9Var = vf9Var2.c;
                        if (!of9Var.g.isEmpty()) {
                            final gv5 gv5Var = new gv5(wf9Var.c, wf9Var.J0, wf9Var.W1, false, true, false);
                            gv5Var.t = false;
                            gv5Var.j0 = true;
                            gv5Var.d0(0.0f, gl.M(-8.0f));
                            gv5Var.c0 = true;
                            gv5Var.p = new xn1(gv5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(of9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    vf9 vf9Var3 = vf9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = wf9Var.a;
                            zec zecVar = new zec() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList;
                                    vf9 vf9Var3 = vf9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ccc cccVar = (ccc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            of9 of9Var22 = vf9Var3.c;
                                            boolean isEmpty = of9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = of9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || ck9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) of9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = if9.b;
                                                    tac K = tac.K(if9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ef9.i(sc6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ccc cccVar2 = (ccc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            of9 of9Var32 = vf9Var3.c;
                                            boolean isEmpty2 = of9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = of9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!ck9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) of9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = ye9.b;
                                                tac K2 = tac.K(ye9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ef9.i(sc6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ccc cccVar3 = (ccc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            of9 of9Var4 = vf9Var3.c;
                                            boolean isEmpty3 = of9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = of9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !ck9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) of9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = lf9.b;
                                                tac K3 = tac.K(lf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ef9.i(sc6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            efc efcVar = new efc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    gv5 gv5Var22 = gv5Var;
                                    vf9 vf9Var3 = vf9Var2;
                                    tac tacVar = (tac) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) tacVar.H).document.id;
                                            boolean contains = vf9Var3.c.k.contains(Long.valueOf(j));
                                            of9 of9Var22 = vf9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = of9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = of9Var22.g;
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
                                                of9Var22.k.remove(Long.valueOf(j));
                                            }
                                            of9Var22.p();
                                            gv5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) tacVar.H).backdrop_id;
                                            boolean contains2 = vf9Var3.c.l.contains(Integer.valueOf(i32));
                                            of9 of9Var32 = vf9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = of9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = of9Var32.h;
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
                                                of9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            of9Var32.p();
                                            gv5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) tacVar.H).document.id;
                                            boolean contains3 = vf9Var3.c.m.contains(Long.valueOf(j3));
                                            of9 of9Var4 = vf9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = of9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = of9Var4.i;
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
                                                of9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            of9Var4.p();
                                            gv5Var22.v();
                                            return;
                                    }
                                }
                            };
                            kqb kqbVar = wf9Var.J0;
                            Context context2 = context;
                            m34 m34Var = new m34(context2, i, 0, false, zecVar, efcVar, null, kqbVar, (byte) 6);
                            m34Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232756);
                            nrb.s(imageView, pqb.F8, wf9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, que.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hu3 hu3Var = new hu3(context2, wf9Var.J0);
                            hu3Var.setTextSize(1, 16.0f);
                            hu3Var.setInputType(573441);
                            hu3Var.setRawInputType(573441);
                            nrb.D(hu3Var, pqb.A6, wf9Var.J0);
                            nrb.l(hu3Var, 30, pqb.G6, wf9Var.J0);
                            hu3Var.setCursorSize(gl.M(19.0f));
                            hu3Var.setCursorWidth(1.5f);
                            hu3Var.setHint(sc6.M0(2131749948, null));
                            nrb.X(hu3Var, pqb.E8, wf9Var.J0);
                            hu3Var.setBackground(null);
                            frameLayout.addView(hu3Var, que.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hu3Var.addTextChangedListener(new qy(strArr, m34Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                gv5Var.r(frameLayout, que.o(-1, 44));
                                gv5Var.k();
                            }
                            if (!of9Var.k.isEmpty()) {
                                gv5Var.b(2131232365, sc6.M0(2131745390, null), new sf9(vf9Var2, (byte) 0), false);
                            }
                            gv5Var.q(m34Var);
                            gv5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        of9 of9Var2 = vf9Var2.c;
                        if (!of9Var2.h.isEmpty()) {
                            final gv5 gv5Var2 = new gv5(wf9Var.c, wf9Var.J0, wf9Var.X1, false, true, false);
                            gv5Var2.t = false;
                            gv5Var2.j0 = true;
                            gv5Var2.d0(0.0f, gl.M(-8.0f));
                            gv5Var2.c0 = true;
                            gv5Var2.p = new xn1(gv5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(of9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    vf9 vf9Var3 = vf9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = wf9Var.a;
                            zec zecVar2 = new zec() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    vf9 vf9Var3 = vf9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ccc cccVar = (ccc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            of9 of9Var22 = vf9Var3.c;
                                            boolean isEmpty = of9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = of9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || ck9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) of9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = if9.b;
                                                    tac K = tac.K(if9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ef9.i(sc6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ccc cccVar2 = (ccc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            of9 of9Var32 = vf9Var3.c;
                                            boolean isEmpty2 = of9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = of9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!ck9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) of9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = ye9.b;
                                                tac K2 = tac.K(ye9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ef9.i(sc6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ccc cccVar3 = (ccc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            of9 of9Var4 = vf9Var3.c;
                                            boolean isEmpty3 = of9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = of9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !ck9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) of9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = lf9.b;
                                                tac K3 = tac.K(lf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ef9.i(sc6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            efc efcVar2 = new efc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    gv5 gv5Var22 = gv5Var2;
                                    vf9 vf9Var3 = vf9Var2;
                                    tac tacVar = (tac) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) tacVar.H).document.id;
                                            boolean contains = vf9Var3.c.k.contains(Long.valueOf(j));
                                            of9 of9Var22 = vf9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = of9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = of9Var22.g;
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
                                                of9Var22.k.remove(Long.valueOf(j));
                                            }
                                            of9Var22.p();
                                            gv5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) tacVar.H).backdrop_id;
                                            boolean contains2 = vf9Var3.c.l.contains(Integer.valueOf(i32));
                                            of9 of9Var32 = vf9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = of9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = of9Var32.h;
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
                                                of9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            of9Var32.p();
                                            gv5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) tacVar.H).document.id;
                                            boolean contains3 = vf9Var3.c.m.contains(Long.valueOf(j3));
                                            of9 of9Var4 = vf9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = of9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = of9Var4.i;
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
                                                of9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            of9Var4.p();
                                            gv5Var22.v();
                                            return;
                                    }
                                }
                            };
                            kqb kqbVar2 = wf9Var.J0;
                            Context context3 = context;
                            m34 m34Var2 = new m34(context3, i2, 0, false, zecVar2, efcVar2, null, kqbVar2, (byte) 7);
                            m34Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232756);
                            nrb.s(imageView2, pqb.F8, wf9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, que.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hu3 hu3Var2 = new hu3(context3, wf9Var.J0);
                            hu3Var2.setTextSize(1, 16.0f);
                            hu3Var2.setInputType(573441);
                            hu3Var2.setRawInputType(573441);
                            nrb.D(hu3Var2, pqb.A6, wf9Var.J0);
                            nrb.l(hu3Var2, 30, pqb.G6, wf9Var.J0);
                            hu3Var2.setCursorSize(gl.M(19.0f));
                            hu3Var2.setCursorWidth(1.5f);
                            hu3Var2.setHint(sc6.M0(2131749948, null));
                            nrb.X(hu3Var2, pqb.E8, wf9Var.J0);
                            hu3Var2.setBackground(null);
                            frameLayout2.addView(hu3Var2, que.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hu3Var2.addTextChangedListener(new qy(strArr2, m34Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                gv5Var2.r(frameLayout2, que.o(-1, 44));
                                gv5Var2.k();
                            }
                            if (!of9Var2.l.isEmpty()) {
                                gv5Var2.b(2131232365, sc6.M0(2131745390, null), new sf9(vf9Var2, (byte) 1), false);
                            }
                            gv5Var2.q(m34Var2);
                            gv5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        of9 of9Var3 = vf9Var2.c;
                        if (!of9Var3.i.isEmpty()) {
                            final gv5 gv5Var3 = new gv5(wf9Var.c, wf9Var.J0, wf9Var.Y1, false, true, false);
                            gv5Var3.t = false;
                            gv5Var3.j0 = true;
                            gv5Var3.d0(0.0f, gl.M(-8.0f));
                            gv5Var3.c0 = true;
                            gv5Var3.p = new xn1(gv5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(of9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    vf9 vf9Var3 = vf9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = wf9Var.a;
                            zec zecVar3 = new zec() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    vf9 vf9Var3 = vf9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ccc cccVar = (ccc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            of9 of9Var22 = vf9Var3.c;
                                            boolean isEmpty = of9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = of9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || ck9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) of9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = if9.b;
                                                    tac K = tac.K(if9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ef9.i(sc6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ccc cccVar2 = (ccc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            of9 of9Var32 = vf9Var3.c;
                                            boolean isEmpty2 = of9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = of9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!ck9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) of9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = ye9.b;
                                                tac K2 = tac.K(ye9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ef9.i(sc6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ccc cccVar3 = (ccc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            of9 of9Var4 = vf9Var3.c;
                                            boolean isEmpty3 = of9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = of9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !ck9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) of9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = lf9.b;
                                                tac K3 = tac.K(lf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ef9.i(sc6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            efc efcVar3 = new efc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    gv5 gv5Var22 = gv5Var3;
                                    vf9 vf9Var3 = vf9Var2;
                                    tac tacVar = (tac) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) tacVar.H).document.id;
                                            boolean contains = vf9Var3.c.k.contains(Long.valueOf(j));
                                            of9 of9Var22 = vf9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = of9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = of9Var22.g;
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
                                                of9Var22.k.remove(Long.valueOf(j));
                                            }
                                            of9Var22.p();
                                            gv5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) tacVar.H).backdrop_id;
                                            boolean contains2 = vf9Var3.c.l.contains(Integer.valueOf(i32));
                                            of9 of9Var32 = vf9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = of9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = of9Var32.h;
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
                                                of9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            of9Var32.p();
                                            gv5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) tacVar.H).document.id;
                                            boolean contains3 = vf9Var3.c.m.contains(Long.valueOf(j3));
                                            of9 of9Var4 = vf9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = of9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = of9Var4.i;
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
                                                of9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            of9Var4.p();
                                            gv5Var22.v();
                                            return;
                                    }
                                }
                            };
                            kqb kqbVar3 = wf9Var.J0;
                            Context context4 = context;
                            m34 m34Var3 = new m34(context4, i3, 0, false, zecVar3, efcVar3, null, kqbVar3, (byte) 8);
                            m34Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232756);
                            nrb.s(imageView3, pqb.F8, wf9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, que.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hu3 hu3Var3 = new hu3(context4, wf9Var.J0);
                            hu3Var3.setTextSize(1, 16.0f);
                            hu3Var3.setInputType(573441);
                            hu3Var3.setRawInputType(573441);
                            nrb.D(hu3Var3, pqb.A6, wf9Var.J0);
                            nrb.l(hu3Var3, 30, pqb.G6, wf9Var.J0);
                            hu3Var3.setCursorSize(gl.M(19.0f));
                            hu3Var3.setCursorWidth(1.5f);
                            hu3Var3.setHint(sc6.M0(2131749948, null));
                            nrb.X(hu3Var3, pqb.E8, wf9Var.J0);
                            hu3Var3.setBackground(null);
                            frameLayout3.addView(hu3Var3, que.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hu3Var3.addTextChangedListener(new qy(strArr3, m34Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                gv5Var3.r(frameLayout3, que.o(-1, 44));
                                gv5Var3.k();
                            }
                            if (!of9Var3.m.isEmpty()) {
                                gv5Var3.b(2131232365, sc6.M0(2131745390, null), new sf9(vf9Var2, (byte) 2), false);
                            }
                            gv5Var3.q(m34Var3);
                            gv5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        gf9 gf9Var4 = new gf9(this.J0, context, false);
        this.Y1 = gf9Var4;
        gf9Var4.setValue(sc6.M0(2131750333, null));
        linearLayout.addView(gf9Var4, que.t(-2, -2, 16, 0, 0, 0, 0));
        gf9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final wf9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final vf9 vf9Var2 = vf9Var;
                wf9 wf9Var = this.b;
                switch (b) {
                    case 0:
                        of9 of9Var = vf9Var2.c;
                        if (!of9Var.g.isEmpty()) {
                            final gv5 gv5Var = new gv5(wf9Var.c, wf9Var.J0, wf9Var.W1, false, true, false);
                            gv5Var.t = false;
                            gv5Var.j0 = true;
                            gv5Var.d0(0.0f, gl.M(-8.0f));
                            gv5Var.c0 = true;
                            gv5Var.p = new xn1(gv5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(of9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    vf9 vf9Var3 = vf9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = wf9Var.a;
                            zec zecVar = new zec() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList;
                                    vf9 vf9Var3 = vf9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ccc cccVar = (ccc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            of9 of9Var22 = vf9Var3.c;
                                            boolean isEmpty = of9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = of9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || ck9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) of9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = if9.b;
                                                    tac K = tac.K(if9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ef9.i(sc6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ccc cccVar2 = (ccc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            of9 of9Var32 = vf9Var3.c;
                                            boolean isEmpty2 = of9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = of9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!ck9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) of9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = ye9.b;
                                                tac K2 = tac.K(ye9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ef9.i(sc6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ccc cccVar3 = (ccc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            of9 of9Var4 = vf9Var3.c;
                                            boolean isEmpty3 = of9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = of9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !ck9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) of9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = lf9.b;
                                                tac K3 = tac.K(lf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ef9.i(sc6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            efc efcVar = new efc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    gv5 gv5Var22 = gv5Var;
                                    vf9 vf9Var3 = vf9Var2;
                                    tac tacVar = (tac) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) tacVar.H).document.id;
                                            boolean contains = vf9Var3.c.k.contains(Long.valueOf(j));
                                            of9 of9Var22 = vf9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = of9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = of9Var22.g;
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
                                                of9Var22.k.remove(Long.valueOf(j));
                                            }
                                            of9Var22.p();
                                            gv5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) tacVar.H).backdrop_id;
                                            boolean contains2 = vf9Var3.c.l.contains(Integer.valueOf(i32));
                                            of9 of9Var32 = vf9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = of9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = of9Var32.h;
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
                                                of9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            of9Var32.p();
                                            gv5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) tacVar.H).document.id;
                                            boolean contains3 = vf9Var3.c.m.contains(Long.valueOf(j3));
                                            of9 of9Var4 = vf9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = of9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = of9Var4.i;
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
                                                of9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            of9Var4.p();
                                            gv5Var22.v();
                                            return;
                                    }
                                }
                            };
                            kqb kqbVar = wf9Var.J0;
                            Context context2 = context;
                            m34 m34Var = new m34(context2, i, 0, false, zecVar, efcVar, null, kqbVar, (byte) 6);
                            m34Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232756);
                            nrb.s(imageView, pqb.F8, wf9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, que.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hu3 hu3Var = new hu3(context2, wf9Var.J0);
                            hu3Var.setTextSize(1, 16.0f);
                            hu3Var.setInputType(573441);
                            hu3Var.setRawInputType(573441);
                            nrb.D(hu3Var, pqb.A6, wf9Var.J0);
                            nrb.l(hu3Var, 30, pqb.G6, wf9Var.J0);
                            hu3Var.setCursorSize(gl.M(19.0f));
                            hu3Var.setCursorWidth(1.5f);
                            hu3Var.setHint(sc6.M0(2131749948, null));
                            nrb.X(hu3Var, pqb.E8, wf9Var.J0);
                            hu3Var.setBackground(null);
                            frameLayout.addView(hu3Var, que.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hu3Var.addTextChangedListener(new qy(strArr, m34Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                gv5Var.r(frameLayout, que.o(-1, 44));
                                gv5Var.k();
                            }
                            if (!of9Var.k.isEmpty()) {
                                gv5Var.b(2131232365, sc6.M0(2131745390, null), new sf9(vf9Var2, (byte) 0), false);
                            }
                            gv5Var.q(m34Var);
                            gv5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        of9 of9Var2 = vf9Var2.c;
                        if (!of9Var2.h.isEmpty()) {
                            final gv5 gv5Var2 = new gv5(wf9Var.c, wf9Var.J0, wf9Var.X1, false, true, false);
                            gv5Var2.t = false;
                            gv5Var2.j0 = true;
                            gv5Var2.d0(0.0f, gl.M(-8.0f));
                            gv5Var2.c0 = true;
                            gv5Var2.p = new xn1(gv5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(of9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    vf9 vf9Var3 = vf9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = wf9Var.a;
                            zec zecVar2 = new zec() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    vf9 vf9Var3 = vf9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ccc cccVar = (ccc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            of9 of9Var22 = vf9Var3.c;
                                            boolean isEmpty = of9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = of9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || ck9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) of9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = if9.b;
                                                    tac K = tac.K(if9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ef9.i(sc6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ccc cccVar2 = (ccc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            of9 of9Var32 = vf9Var3.c;
                                            boolean isEmpty2 = of9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = of9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!ck9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) of9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = ye9.b;
                                                tac K2 = tac.K(ye9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ef9.i(sc6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ccc cccVar3 = (ccc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            of9 of9Var4 = vf9Var3.c;
                                            boolean isEmpty3 = of9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = of9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !ck9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) of9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = lf9.b;
                                                tac K3 = tac.K(lf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ef9.i(sc6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            efc efcVar2 = new efc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    gv5 gv5Var22 = gv5Var2;
                                    vf9 vf9Var3 = vf9Var2;
                                    tac tacVar = (tac) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) tacVar.H).document.id;
                                            boolean contains = vf9Var3.c.k.contains(Long.valueOf(j));
                                            of9 of9Var22 = vf9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = of9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = of9Var22.g;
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
                                                of9Var22.k.remove(Long.valueOf(j));
                                            }
                                            of9Var22.p();
                                            gv5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) tacVar.H).backdrop_id;
                                            boolean contains2 = vf9Var3.c.l.contains(Integer.valueOf(i32));
                                            of9 of9Var32 = vf9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = of9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = of9Var32.h;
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
                                                of9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            of9Var32.p();
                                            gv5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) tacVar.H).document.id;
                                            boolean contains3 = vf9Var3.c.m.contains(Long.valueOf(j3));
                                            of9 of9Var4 = vf9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = of9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = of9Var4.i;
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
                                                of9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            of9Var4.p();
                                            gv5Var22.v();
                                            return;
                                    }
                                }
                            };
                            kqb kqbVar2 = wf9Var.J0;
                            Context context3 = context;
                            m34 m34Var2 = new m34(context3, i2, 0, false, zecVar2, efcVar2, null, kqbVar2, (byte) 7);
                            m34Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232756);
                            nrb.s(imageView2, pqb.F8, wf9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, que.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hu3 hu3Var2 = new hu3(context3, wf9Var.J0);
                            hu3Var2.setTextSize(1, 16.0f);
                            hu3Var2.setInputType(573441);
                            hu3Var2.setRawInputType(573441);
                            nrb.D(hu3Var2, pqb.A6, wf9Var.J0);
                            nrb.l(hu3Var2, 30, pqb.G6, wf9Var.J0);
                            hu3Var2.setCursorSize(gl.M(19.0f));
                            hu3Var2.setCursorWidth(1.5f);
                            hu3Var2.setHint(sc6.M0(2131749948, null));
                            nrb.X(hu3Var2, pqb.E8, wf9Var.J0);
                            hu3Var2.setBackground(null);
                            frameLayout2.addView(hu3Var2, que.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hu3Var2.addTextChangedListener(new qy(strArr2, m34Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                gv5Var2.r(frameLayout2, que.o(-1, 44));
                                gv5Var2.k();
                            }
                            if (!of9Var2.l.isEmpty()) {
                                gv5Var2.b(2131232365, sc6.M0(2131745390, null), new sf9(vf9Var2, (byte) 1), false);
                            }
                            gv5Var2.q(m34Var2);
                            gv5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        of9 of9Var3 = vf9Var2.c;
                        if (!of9Var3.i.isEmpty()) {
                            final gv5 gv5Var3 = new gv5(wf9Var.c, wf9Var.J0, wf9Var.Y1, false, true, false);
                            gv5Var3.t = false;
                            gv5Var3.j0 = true;
                            gv5Var3.d0(0.0f, gl.M(-8.0f));
                            gv5Var3.c0 = true;
                            gv5Var3.p = new xn1(gv5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(of9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    vf9 vf9Var3 = vf9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) vf9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) vf9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) vf9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = wf9Var.a;
                            zec zecVar3 = new zec() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    vf9 vf9Var3 = vf9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ccc cccVar = (ccc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            of9 of9Var22 = vf9Var3.c;
                                            boolean isEmpty = of9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = of9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || ck9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) of9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = if9.b;
                                                    tac K = tac.K(if9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ef9.i(sc6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ccc cccVar2 = (ccc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            of9 of9Var32 = vf9Var3.c;
                                            boolean isEmpty2 = of9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = of9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!ck9.t(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) of9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = ye9.b;
                                                tac K2 = tac.K(ye9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ef9.i(sc6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ccc cccVar3 = (ccc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            of9 of9Var4 = vf9Var3.c;
                                            boolean isEmpty3 = of9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = of9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !ck9.t(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) of9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = lf9.b;
                                                tac K3 = tac.K(lf9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ef9.i(sc6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            efc efcVar3 = new efc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    gv5 gv5Var22 = gv5Var3;
                                    vf9 vf9Var3 = vf9Var2;
                                    tac tacVar = (tac) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) tacVar.H).document.id;
                                            boolean contains = vf9Var3.c.k.contains(Long.valueOf(j));
                                            of9 of9Var22 = vf9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = of9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = of9Var22.g;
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
                                                of9Var22.k.remove(Long.valueOf(j));
                                            }
                                            of9Var22.p();
                                            gv5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) tacVar.H).backdrop_id;
                                            boolean contains2 = vf9Var3.c.l.contains(Integer.valueOf(i32));
                                            of9 of9Var32 = vf9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = of9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = of9Var32.h;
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
                                                of9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            of9Var32.p();
                                            gv5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) tacVar.H).document.id;
                                            boolean contains3 = vf9Var3.c.m.contains(Long.valueOf(j3));
                                            of9 of9Var4 = vf9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = of9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = of9Var4.i;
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
                                                of9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            of9Var4.p();
                                            gv5Var22.v();
                                            return;
                                    }
                                }
                            };
                            kqb kqbVar3 = wf9Var.J0;
                            Context context4 = context;
                            m34 m34Var3 = new m34(context4, i3, 0, false, zecVar3, efcVar3, null, kqbVar3, (byte) 8);
                            m34Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232756);
                            nrb.s(imageView3, pqb.F8, wf9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, que.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            hu3 hu3Var3 = new hu3(context4, wf9Var.J0);
                            hu3Var3.setTextSize(1, 16.0f);
                            hu3Var3.setInputType(573441);
                            hu3Var3.setRawInputType(573441);
                            nrb.D(hu3Var3, pqb.A6, wf9Var.J0);
                            nrb.l(hu3Var3, 30, pqb.G6, wf9Var.J0);
                            hu3Var3.setCursorSize(gl.M(19.0f));
                            hu3Var3.setCursorWidth(1.5f);
                            hu3Var3.setHint(sc6.M0(2131749948, null));
                            nrb.X(hu3Var3, pqb.E8, wf9Var.J0);
                            hu3Var3.setBackground(null);
                            frameLayout3.addView(hu3Var3, que.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            hu3Var3.addTextChangedListener(new qy(strArr3, m34Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                gv5Var3.r(frameLayout3, que.o(-1, 44));
                                gv5Var3.k();
                            }
                            if (!of9Var3.m.isEmpty()) {
                                gv5Var3.b(2131232365, sc6.M0(2131745390, null), new sf9(vf9Var2, (byte) 2), false);
                            }
                            gv5Var3.q(m34Var3);
                            gv5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        r65 r65Var = new r65(3);
        r65Var.O = new cr1(this, (byte) 14);
        this.n1.setLayoutManager(r65Var);
        this.n1.setOnItemClickListener(new ka8(this, vf9Var, (byte) 21));
        this.n1.setPadding(gl.M(8.0f) + this.u0, 0, gl.M(8.0f) + this.u0, 0);
        this.n1.setOnScrollListener(new cb8(this, (byte) 12));
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.n1.setItemAnimator(ic3Var);
        this.n1.setItemSelectorColorProvider(new q09((byte) 9));
        vva vvaVar = new vva(context);
        this.Z1 = vvaVar;
        int M = gl.M(20.0f);
        int M2 = gl.M(9.0f);
        vvaVar.h = M;
        vvaVar.n = M2;
        vvaVar.setRoundRadius(gl.M(22.0f));
        vvaVar.setFullRect(true);
        gl.l2(new ak9(vvaVar, (byte) 8), 12.0f, 12, new ArrayList());
        vvaVar.setPivotY(0.0f);
        this.c.addView(vvaVar, que.e(-1, -2, 55));
        this.d2.O(false);
        vf9Var.d = new tf9(this, (byte) 1);
    }

    @Override
    public final k99 H0(l99 l99Var) {
        vb vbVar = new vb(this, l99Var, getContext(), this.a, new jl8(this, (byte) 9), this.J0, (byte) 3);
        this.d2 = vbVar;
        return vbVar;
    }

    @Override
    public final CharSequence K0() {
        String str = this.S1;
        if (str != null) {
            return str;
        }
        return sc6.M0(2131749709, null);
    }

    @Override
    public final void P0(float f) {
        float y = this.b.getY() + f;
        vva vvaVar = this.Z1;
        float measuredHeight = y - vvaVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + gl.M(8.0f)) / vvaVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / gl.O(128.0f))));
        }
        vvaVar.setScaleX(l);
        vvaVar.setScaleY(l);
        vvaVar.setAlpha(gl.y1(l, 0.5f, 1.0f));
        vvaVar.setTranslationY(measuredHeight);
    }

    public final void Z0() {
        int S;
        tac G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            l99 l99Var = this.n1;
            if (i >= l99Var.getChildCount()) {
                break;
            }
            View childAt = l99Var.getChildAt(i);
            if ((childAt instanceof pl4) && (S = RecyclerView.S(childAt) - 1) >= 0 && (G = this.d2.G(S)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        vf9 vf9Var = this.T1;
        if (z) {
            vf9Var.b.a();
        }
        if (z2) {
            vf9Var.c.o(false);
        }
    }
}
