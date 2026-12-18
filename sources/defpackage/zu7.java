package defpackage;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class zu7 extends k01 {
    public static zu7 o2;
    public final wu7 R1;
    public final vu7 S1;
    public final wb T1;
    public final uu7 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final HashMap a2;
    public final ArrayList b2;
    public final LinkedHashMap c2;
    public String d2;
    public hja e2;
    public int f2;
    public int g2;
    public float h2;
    public hk2 i2;
    public final int j2;
    public final yu7 k2;
    public final Boolean l2;
    public final Boolean m2;
    public final zi7 n2;

    public zu7(e eVar, int i, Boolean bool, Boolean bool2, yu7 yu7Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        this.V1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.W1 = arrayList;
        HashSet hashSet = new HashSet();
        this.X1 = hashSet;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.Y1 = arrayList3;
        this.Z1 = new ArrayList();
        HashMap hashMap = new HashMap();
        this.a2 = hashMap;
        ArrayList arrayList4 = new ArrayList();
        this.b2 = arrayList4;
        this.c2 = new LinkedHashMap();
        this.f2 = cm.M(120.0f);
        this.g2 = -1;
        this.n2 = new zi7(this, (byte) 1);
        this.j2 = i;
        this.l2 = bool;
        this.m2 = bool2;
        this.k2 = yu7Var;
        this.n1.setTitle(E0());
        uu7 uu7Var = new uu7(getContext(), this.K0, (byte) 0);
        this.U1 = uu7Var;
        uu7Var.setOnCloseClickListener(new su7(this, (byte) 0));
        uu7Var.setText(E0());
        uu7Var.setCloseImageVisible(false);
        uu7Var.f.c(false, 0.0f);
        this.i2 = new hk2(this, (byte) 2);
        vu7 vu7Var = new vu7(this, getContext(), this.K0, (byte) 0);
        this.S1 = vu7Var;
        int i2 = j6c.b5;
        m7c.h(i2, this.K0, vu7Var);
        vu7Var.setOnSearchTextChange(new hi7(this, (byte) 1));
        vu7Var.b.s(on6.M0(2131745440, null), false);
        wb wbVar = new wb((byte) 21, getContext(), this);
        this.T1 = wbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(uu7Var, 0, zdf.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(vu7Var, zdf.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(wbVar, zdf.f(1.0f, -1, 55, i5, 0, i5, 0));
        at0 at0Var = new at0(getContext(), this.K0, (bn9) null);
        at0Var.setClickable(true);
        at0Var.setOrientation(1);
        at0Var.setPadding(cm.M(10.0f), cm.M(10.0f), cm.M(10.0f), cm.M(10.0f));
        m7c.h(i2, this.K0, at0Var);
        wu7 wu7Var = new wu7(this, getContext(), this.K0, (byte) 0);
        this.R1 = wu7Var;
        wu7Var.setOnClickListener(new tu7(this, (byte) 0));
        at0Var.addView(wu7Var, zdf.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.v0;
        viewGroup4.addView(at0Var, zdf.f(-2.0f, -1, 87, i6, 0, i6, 0));
        hja hjaVar = this.e2;
        bn9 bn9Var = this.m1;
        hjaVar.n = arrayList;
        hjaVar.f = bn9Var;
        int i7 = this.v0;
        bn9Var.setPadding(i7, 0, i7, cm.M(60.0f));
        this.m1.l(new xu7(this, (byte) 0));
        this.m1.setOnItemClickListener(new rh(this, i, (byte) 16));
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        this.m1.setItemAnimator(pg3Var);
        this.m1.i(new ls(this, (byte) 9));
        vu7Var.setText("");
        vu7Var.d.b(false);
        vu7Var.b(false, hashSet, new su7(this, (byte) 1), null);
        uu7Var.setText(E0());
        U0(false);
        arrayList2.addAll(gz2.r(this.a).i0);
        hashMap.putAll(gz2.r(this.a).k0);
        arrayList4.addAll(gz2.r(this.a).l0);
        arrayList3.addAll(l47.d0(this.a).m1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(l47.d0(this.a).p1);
        }
        W0(false, true);
        D();
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        hja hjaVar = new hja(this.K0, getContext(), true);
        this.e2 = hjaVar;
        hjaVar.s = true;
        return hjaVar;
    }

    @Override
    public final void C() {
        super.C();
        o2 = null;
        cm.r(this.n2);
    }

    @Override
    public final CharSequence E0() {
        int i;
        Boolean bool = this.l2;
        if (bool != null && bool.booleanValue()) {
            if (this.j2 > 1) {
                i = 2131752095;
            } else {
                i = 2131752096;
            }
            return on6.M0(i, null);
        }
        return on6.M0(2131752068, null);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        uu7 uu7Var = this.U1;
        uu7Var.setTranslationY(Math.max(i, (((uu7Var.getMeasuredHeight() - cm.m) - cm.M(40.0f)) / 2.0f) + cm.m) + cm.M(8.0f));
        float translationY = uu7Var.getTranslationY() + uu7Var.getMeasuredHeight();
        vu7 vu7Var = this.S1;
        vu7Var.setTranslationY(translationY);
        float translationY2 = vu7Var.getTranslationY() + vu7Var.getMeasuredHeight();
        wb wbVar = this.T1;
        wbVar.setTranslationY(translationY2);
        int measuredHeight = vu7Var.getMeasuredHeight() + uu7Var.getMeasuredHeight();
        this.m1.setTranslationY((wbVar.getMeasuredHeight() + measuredHeight) - cm.M(8.0f));
    }

    public final boolean T0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.l2;
        if (bool != null && muc.v(user) != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = this.m2;
        if (bool2 != null && user.premium != bool2.booleanValue()) {
            return false;
        }
        return true;
    }

    public final void U0(boolean z) {
        int i;
        wu7 wu7Var = this.R1;
        wu7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HashSet hashSet = this.X1;
        if (hashSet.size() == 0) {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.i2, 0, 1, 33);
            Boolean bool = this.l2;
            if (bool != null && bool.booleanValue()) {
                if (this.j2 > 1) {
                    i = 2131752095;
                } else {
                    i = 2131752096;
                }
                spannableStringBuilder.append((CharSequence) on6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) on6.M0(2131752068, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) on6.M0(2131749393, null));
        }
        wu7Var.c(hashSet.size(), true);
        wu7Var.i(spannableStringBuilder, z, false);
        wu7Var.setEnabled(true);
    }

    @Override
    public final void V(Configuration configuration) {
        V0(false, true);
    }

    public final void V0(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        hja hjaVar;
        ArrayList arrayList = this.V1;
        arrayList.clear();
        ArrayList arrayList2 = this.W1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.d2);
        float f3 = 56.0f;
        HashSet hashSet = this.X1;
        if (!isEmpty) {
            ArrayList arrayList3 = this.Z1;
            int size = arrayList3.size();
            i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                TLRPC.User user = (TLRPC.User) obj;
                i2 += cm.M(56.0f);
                arrayList2.add(gja.c(user, hashSet.contains(Long.valueOf(user.id))));
            }
        } else {
            ArrayList arrayList4 = this.Y1;
            if (!arrayList4.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList4.size();
                i = 0;
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList4.get(i4);
                    i4++;
                    int i5 = size2;
                    TLRPC.User X1 = ep7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_topPeer) obj2).peer.user_id));
                    if (!X1.self && !X1.bot && !muc.C(X1.id) && !muc.z(X1) && T0(X1)) {
                        i += cm.M(56.0f);
                        arrayList5.add(gja.c(X1, hashSet.contains(Long.valueOf(X1.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += cm.M(32.0f);
                    arrayList2.add(gja.b(on6.M0(2131749404, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = ztc.h(this.a).e();
            Boolean bool = this.l2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = ep7.s1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj3;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User X12 = ep7.s1(this.a).X1(Long.valueOf(dialog.id));
                        if (T0(X12)) {
                            i += cm.M(56.0f);
                            arrayList6.add(gja.c(X12, hashSet.contains(Long.valueOf(X12.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += cm.M(f);
                    arrayList2.add(gja.b(on6.M0(2131745426, null)));
                    arrayList2.addAll(arrayList6);
                }
            } else {
                j = e;
            }
            ArrayList arrayList8 = this.b2;
            int size4 = arrayList8.size();
            i2 = i;
            int i7 = 0;
            while (i7 < size4) {
                Object obj4 = arrayList8.get(i7);
                i7++;
                String str = (String) obj4;
                ArrayList arrayList9 = new ArrayList();
                List<TLRPC.TL_contact> list = (List) this.a2.get(str);
                if (list != null) {
                    for (TLRPC.TL_contact tL_contact : list) {
                        float f4 = f3;
                        if (tL_contact.user_id == j) {
                            f2 = f;
                        } else {
                            f2 = f;
                            TLRPC.User X13 = ep7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                            if (T0(X13)) {
                                i2 += cm.M(f4);
                                arrayList9.add(gja.c(X13, hashSet.contains(Long.valueOf(X13.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList9.isEmpty()) {
                        int M = cm.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        gja gjaVar = new gja(7, false);
                        gjaVar.f = upperCase;
                        arrayList2.add(gjaVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new gja(5, false));
            i2 += cm.M(150.0f);
        }
        int max = Math.max(0, ((int) (cm.q.y * 0.6f)) - i2);
        gja gjaVar2 = new gja(-1, false);
        gjaVar2.k = max;
        arrayList2.add(gjaVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            hja hjaVar2 = this.e2;
            if (size5 > 0) {
                tu7 tu7Var = new tu7(this, (byte) 1);
                og5 og5Var = hjaVar2.w;
                if (og5Var != null) {
                    og5Var.a(on6.M0(2131743152, null), tu7Var);
                }
            } else {
                og5 og5Var2 = hjaVar2.w;
                if (og5Var2 != null) {
                    og5Var2.setRightText(null);
                }
            }
        }
        if (z2 && (hjaVar = this.e2) != null) {
            if (z) {
                hjaVar.E(arrayList, arrayList2);
            } else {
                hjaVar.f();
            }
        }
    }

    public final void W0(boolean z, boolean z2) {
        int U;
        V0(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            bn9 bn9Var = this.m1;
            if (i2 >= bn9Var.getChildCount()) {
                break;
            }
            View childAt = bn9Var.getChildAt(i2);
            if ((childAt instanceof yja) && (U = RecyclerView.U(childAt)) > 0) {
                if (i == -1) {
                    i = U;
                }
                int i4 = U - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.W1;
                    if (i4 < arrayList.size()) {
                        yja yjaVar = (yja) childAt;
                        yjaVar.c(((gja) arrayList.get(i4)).j, z);
                        yjaVar.i(z, 1.0f);
                    }
                }
                i3 = U;
            }
            i2++;
        }
        if (z) {
            this.e2.m(0, i);
            hja hjaVar = this.e2;
            hjaVar.m(i3, hjaVar.b() - i3);
        }
        U0(z);
    }

    @Override
    public final void dismiss() {
        cm.w1(this.S1.getEditText());
        super.dismiss();
    }
}
