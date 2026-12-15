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
public final class yo7 extends wz0 {
    public static yo7 l2;
    public final vo7 O1;
    public final uo7 P1;
    public final wb Q1;
    public final to7 R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final HashSet U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashMap X1;
    public final ArrayList Y1;
    public final LinkedHashMap Z1;
    public String a2;
    public iba b2;
    public int c2;
    public int d2;
    public float e2;
    public ej2 f2;
    public final int g2;
    public final xo7 h2;
    public final Boolean i2;
    public final Boolean j2;
    public final dd7 k2;

    public yo7(e eVar, int i, Boolean bool, Boolean bool2, xo7 xo7Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        this.S1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.T1 = arrayList;
        HashSet hashSet = new HashSet();
        this.U1 = hashSet;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.V1 = arrayList3;
        this.W1 = new ArrayList();
        HashMap hashMap = new HashMap();
        this.X1 = hashMap;
        ArrayList arrayList4 = new ArrayList();
        this.Y1 = arrayList4;
        this.Z1 = new LinkedHashMap();
        this.c2 = bm.M(120.0f);
        this.d2 = -1;
        this.k2 = new dd7(this, (byte) 1);
        this.g2 = i;
        this.i2 = bool;
        this.j2 = bool2;
        this.h2 = xo7Var;
        this.k1.setTitle(E0());
        to7 to7Var = new to7(getContext(), this.H0, (byte) 0);
        this.R1 = to7Var;
        to7Var.setOnCloseClickListener(new ro7(this, (byte) 0));
        to7Var.setText(E0());
        to7Var.setCloseImageVisible(false);
        to7Var.f.c(false, 0.0f);
        this.f2 = new ej2(this, (byte) 2);
        uo7 uo7Var = new uo7(this, getContext(), this.H0, (byte) 0);
        this.P1 = uo7Var;
        int i2 = vxb.b5;
        xyb.h(i2, this.H0, uo7Var);
        uo7Var.setOnSearchTextChange(new lc7(this, (byte) 1));
        uo7Var.b.s(fi6.M0(2131745476, null), false);
        wb wbVar = new wb((byte) 21, getContext(), this);
        this.Q1 = wbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(to7Var, 0, x2f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(uo7Var, x2f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(wbVar, x2f.f(1.0f, -1, 55, i5, 0, i5, 0));
        ms0 ms0Var = new ms0(getContext(), this.H0, (ag9) null);
        ms0Var.setClickable(true);
        ms0Var.setOrientation(1);
        ms0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        xyb.h(i2, this.H0, ms0Var);
        vo7 vo7Var = new vo7(this, getContext(), this.H0, (byte) 0);
        this.O1 = vo7Var;
        vo7Var.setOnClickListener(new so7(this, (byte) 0));
        ms0Var.addView(vo7Var, x2f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.s0;
        viewGroup4.addView(ms0Var, x2f.f(-2.0f, -1, 87, i6, 0, i6, 0));
        iba ibaVar = this.b2;
        ag9 ag9Var = this.j1;
        ibaVar.n = arrayList;
        ibaVar.f = ag9Var;
        int i7 = this.s0;
        ag9Var.setPadding(i7, 0, i7, bm.M(60.0f));
        this.j1.k(new wo7(this, (byte) 0));
        this.j1.setOnItemClickListener(new qh(this, i, (byte) 14));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.j1.setItemAnimator(ve3Var);
        this.j1.i(new ks(this, (byte) 8));
        uo7Var.setText("");
        uo7Var.d.b(false);
        uo7Var.b(false, hashSet, new ro7(this, (byte) 1), null);
        to7Var.setText(E0());
        U0(false);
        arrayList2.addAll(by2.r(this.a).f0);
        hashMap.putAll(by2.r(this.a).h0);
        arrayList4.addAll(by2.r(this.a).i0);
        arrayList3.addAll(my6.d0(this.a).j1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(my6.d0(this.a).m1);
        }
        W0(false, true);
        G();
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        iba ibaVar = new iba(this.H0, getContext(), true);
        this.b2 = ibaVar;
        ibaVar.s = true;
        return ibaVar;
    }

    @Override
    public final void E() {
        super.E();
        l2 = null;
        bm.r(this.k2);
    }

    @Override
    public final CharSequence E0() {
        int i;
        Boolean bool = this.i2;
        if (bool != null && bool.booleanValue()) {
            if (this.g2 > 1) {
                i = 2131752095;
            } else {
                i = 2131752096;
            }
            return fi6.M0(i, null);
        }
        return fi6.M0(2131752068, null);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        to7 to7Var = this.R1;
        to7Var.setTranslationY(Math.max(i, (((to7Var.getMeasuredHeight() - bm.m) - bm.M(40.0f)) / 2.0f) + bm.m) + bm.M(8.0f));
        float translationY = to7Var.getTranslationY() + to7Var.getMeasuredHeight();
        uo7 uo7Var = this.P1;
        uo7Var.setTranslationY(translationY);
        float translationY2 = uo7Var.getTranslationY() + uo7Var.getMeasuredHeight();
        wb wbVar = this.Q1;
        wbVar.setTranslationY(translationY2);
        int measuredHeight = uo7Var.getMeasuredHeight() + to7Var.getMeasuredHeight();
        this.j1.setTranslationY((wbVar.getMeasuredHeight() + measuredHeight) - bm.M(8.0f));
    }

    public final boolean T0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.i2;
        if (bool != null && klc.v(user) != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = this.j2;
        if (bool2 != null && user.premium != bool2.booleanValue()) {
            return false;
        }
        return true;
    }

    public final void U0(boolean z) {
        int i;
        vo7 vo7Var = this.O1;
        vo7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HashSet hashSet = this.U1;
        if (hashSet.size() == 0) {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.f2, 0, 1, 33);
            Boolean bool = this.i2;
            if (bool != null && bool.booleanValue()) {
                if (this.g2 > 1) {
                    i = 2131752095;
                } else {
                    i = 2131752096;
                }
                spannableStringBuilder.append((CharSequence) fi6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) fi6.M0(2131752068, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) fi6.M0(2131749417, null));
        }
        vo7Var.c(hashSet.size(), true);
        vo7Var.i(spannableStringBuilder, z, false);
        vo7Var.setEnabled(true);
    }

    public final void V0(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        iba ibaVar;
        ArrayList arrayList = this.S1;
        arrayList.clear();
        ArrayList arrayList2 = this.T1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.a2);
        float f3 = 56.0f;
        HashSet hashSet = this.U1;
        if (!isEmpty) {
            ArrayList arrayList3 = this.W1;
            int size = arrayList3.size();
            i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                TLRPC.User user = (TLRPC.User) obj;
                i2 += bm.M(56.0f);
                arrayList2.add(hba.c(user, hashSet.contains(Long.valueOf(user.id))));
            }
        } else {
            ArrayList arrayList4 = this.V1;
            if (!arrayList4.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList4.size();
                i = 0;
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList4.get(i4);
                    i4++;
                    int i5 = size2;
                    TLRPC.User X1 = ij7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_topPeer) obj2).peer.user_id));
                    if (!X1.self && !X1.bot && !klc.C(X1.id) && !klc.z(X1) && T0(X1)) {
                        i += bm.M(56.0f);
                        arrayList5.add(hba.c(X1, hashSet.contains(Long.valueOf(X1.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += bm.M(32.0f);
                    arrayList2.add(hba.b(fi6.M0(2131749428, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = wkc.h(this.a).e();
            Boolean bool = this.i2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = ij7.s1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj3;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User X12 = ij7.s1(this.a).X1(Long.valueOf(dialog.id));
                        if (T0(X12)) {
                            i += bm.M(56.0f);
                            arrayList6.add(hba.c(X12, hashSet.contains(Long.valueOf(X12.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += bm.M(f);
                    arrayList2.add(hba.b(fi6.M0(2131745462, null)));
                    arrayList2.addAll(arrayList6);
                }
            } else {
                j = e;
            }
            ArrayList arrayList8 = this.Y1;
            int size4 = arrayList8.size();
            i2 = i;
            int i7 = 0;
            while (i7 < size4) {
                Object obj4 = arrayList8.get(i7);
                i7++;
                String str = (String) obj4;
                ArrayList arrayList9 = new ArrayList();
                List<TLRPC.TL_contact> list = (List) this.X1.get(str);
                if (list != null) {
                    for (TLRPC.TL_contact tL_contact : list) {
                        float f4 = f3;
                        if (tL_contact.user_id == j) {
                            f2 = f;
                        } else {
                            f2 = f;
                            TLRPC.User X13 = ij7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                            if (T0(X13)) {
                                i2 += bm.M(f4);
                                arrayList9.add(hba.c(X13, hashSet.contains(Long.valueOf(X13.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList9.isEmpty()) {
                        int M = bm.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        hba hbaVar = new hba(7, false);
                        hbaVar.f = upperCase;
                        arrayList2.add(hbaVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new hba(5, false));
            i2 += bm.M(150.0f);
        }
        int max = Math.max(0, ((int) (bm.q.y * 0.6f)) - i2);
        hba hbaVar2 = new hba(-1, false);
        hbaVar2.k = max;
        arrayList2.add(hbaVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            iba ibaVar2 = this.b2;
            if (size5 > 0) {
                so7 so7Var = new so7(this, (byte) 1);
                sb5 sb5Var = ibaVar2.w;
                if (sb5Var != null) {
                    sb5Var.a(fi6.M0(2131743188, null), so7Var);
                }
            } else {
                sb5 sb5Var2 = ibaVar2.w;
                if (sb5Var2 != null) {
                    sb5Var2.setRightText(null);
                }
            }
        }
        if (z2 && (ibaVar = this.b2) != null) {
            if (z) {
                ibaVar.E(arrayList, arrayList2);
            } else {
                ibaVar.f();
            }
        }
    }

    @Override
    public final void W(Configuration configuration) {
        V0(false, true);
    }

    public final void W0(boolean z, boolean z2) {
        int T;
        V0(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ag9 ag9Var = this.j1;
            if (i2 >= ag9Var.getChildCount()) {
                break;
            }
            View childAt = ag9Var.getChildAt(i2);
            if ((childAt instanceof zba) && (T = RecyclerView.T(childAt)) > 0) {
                if (i == -1) {
                    i = T;
                }
                int i4 = T - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.T1;
                    if (i4 < arrayList.size()) {
                        zba zbaVar = (zba) childAt;
                        zbaVar.c(((hba) arrayList.get(i4)).j, z);
                        zbaVar.i(z, 1.0f);
                    }
                }
                i3 = T;
            }
            i2++;
        }
        if (z) {
            this.b2.m(0, i);
            iba ibaVar = this.b2;
            ibaVar.m(i3, ibaVar.b() - i3);
        }
        U0(z);
    }

    @Override
    public final void dismiss() {
        bm.w1(this.P1.getEditText());
        super.dismiss();
    }
}
