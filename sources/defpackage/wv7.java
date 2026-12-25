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
public final class wv7 extends j11 {
    public static wv7 o2;
    public final uv7 R1;
    public final tv7 S1;
    public final wb T1;
    public final sv7 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final HashMap a2;
    public final ArrayList b2;
    public final LinkedHashMap c2;
    public String d2;
    public yja e2;
    public int f2;
    public int g2;
    public float h2;
    public il2 i2;
    public final int j2;
    public final vv7 k2;
    public final Boolean l2;
    public final Boolean m2;
    public final vj7 n2;

    public wv7(e eVar, int i, Boolean bool, Boolean bool2, vv7 vv7Var) {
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
        this.f2 = cn.M(120.0f);
        this.g2 = -1;
        this.n2 = new vj7(this, (byte) 1);
        this.j2 = i;
        this.l2 = bool;
        this.m2 = bool2;
        this.k2 = vv7Var;
        this.n1.setTitle(F0());
        sv7 sv7Var = new sv7(getContext(), this.K0, (byte) 0);
        this.U1 = sv7Var;
        sv7Var.setOnCloseClickListener(new qv7(this, (byte) 0));
        sv7Var.setText(F0());
        sv7Var.setCloseImageVisible(false);
        sv7Var.f.c(false, 0.0f);
        this.i2 = new il2(this, (byte) 2);
        tv7 tv7Var = new tv7(this, getContext(), this.K0, (byte) 0);
        this.S1 = tv7Var;
        int i2 = d7c.b5;
        f8c.h(i2, this.K0, tv7Var);
        tv7Var.setOnSearchTextChange(new bi7(this, (byte) 2));
        tv7Var.b.s(uo6.M0(2131745398, null), false);
        wb wbVar = new wb((byte) 21, getContext(), this);
        this.T1 = wbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(sv7Var, 0, eff.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(tv7Var, eff.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(wbVar, eff.f(1.0f, -1, 55, i5, 0, i5, 0));
        zt0 zt0Var = new zt0(getContext(), this.K0, (un9) null);
        zt0Var.setClickable(true);
        zt0Var.setOrientation(1);
        zt0Var.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(10.0f));
        f8c.h(i2, this.K0, zt0Var);
        uv7 uv7Var = new uv7(this, getContext(), this.K0, (byte) 0);
        this.R1 = uv7Var;
        uv7Var.setOnClickListener(new rv7(this, (byte) 0));
        zt0Var.addView(uv7Var, eff.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.v0;
        viewGroup4.addView(zt0Var, eff.f(-2.0f, -1, 87, i6, 0, i6, 0));
        yja yjaVar = this.e2;
        un9 un9Var = this.m1;
        yjaVar.n = arrayList;
        yjaVar.f = un9Var;
        int i7 = this.v0;
        un9Var.setPadding(i7, 0, i7, cn.M(60.0f));
        this.m1.l(new wj7(this, (byte) 1));
        this.m1.setOnItemClickListener(new ri(this, i, (byte) 15));
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        this.m1.setItemAnimator(rh3Var);
        this.m1.i(new mt(this, (byte) 9));
        tv7Var.setText("");
        tv7Var.d.b(false);
        tv7Var.b(false, hashSet, new qv7(this, (byte) 1), null);
        sv7Var.setText(F0());
        V0(false);
        arrayList2.addAll(h03.r(this.a).i0);
        hashMap.putAll(h03.r(this.a).k0);
        arrayList4.addAll(h03.r(this.a).l0);
        arrayList3.addAll(i57.e0(this.a).m1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(i57.e0(this.a).p1);
        }
        X0(false, true);
        E();
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        yja yjaVar = new yja(this.K0, getContext(), true);
        this.e2 = yjaVar;
        yjaVar.s = true;
        return yjaVar;
    }

    @Override
    public final void D() {
        super.D();
        o2 = null;
        cn.r(this.n2);
    }

    @Override
    public final CharSequence F0() {
        int i;
        Boolean bool = this.l2;
        if (bool != null && bool.booleanValue()) {
            if (this.j2 > 1) {
                i = 2131752059;
            } else {
                i = 2131752060;
            }
            return uo6.M0(i, null);
        }
        return uo6.M0(2131752032, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        sv7 sv7Var = this.U1;
        sv7Var.setTranslationY(Math.max(i, (((sv7Var.getMeasuredHeight() - cn.m) - cn.M(40.0f)) / 2.0f) + cn.m) + cn.M(8.0f));
        float translationY = sv7Var.getTranslationY() + sv7Var.getMeasuredHeight();
        tv7 tv7Var = this.S1;
        tv7Var.setTranslationY(translationY);
        float translationY2 = tv7Var.getTranslationY() + tv7Var.getMeasuredHeight();
        wb wbVar = this.T1;
        wbVar.setTranslationY(translationY2);
        int measuredHeight = tv7Var.getMeasuredHeight() + sv7Var.getMeasuredHeight();
        this.m1.setTranslationY((wbVar.getMeasuredHeight() + measuredHeight) - cn.M(8.0f));
    }

    public final boolean U0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.l2;
        if (bool != null && lvc.v(user) != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = this.m2;
        if (bool2 != null && user.premium != bool2.booleanValue()) {
            return false;
        }
        return true;
    }

    public final void V0(boolean z) {
        int i;
        uv7 uv7Var = this.R1;
        uv7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HashSet hashSet = this.X1;
        if (hashSet.size() == 0) {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.i2, 0, 1, 33);
            Boolean bool = this.l2;
            if (bool != null && bool.booleanValue()) {
                if (this.j2 > 1) {
                    i = 2131752059;
                } else {
                    i = 2131752060;
                }
                spannableStringBuilder.append((CharSequence) uo6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) uo6.M0(2131752032, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) uo6.M0(2131749350, null));
        }
        uv7Var.c(hashSet.size(), true);
        uv7Var.i(spannableStringBuilder, z, false);
        uv7Var.setEnabled(true);
    }

    @Override
    public final void W(Configuration configuration) {
        W0(false, true);
    }

    public final void W0(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        yja yjaVar;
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
                i2 += cn.M(56.0f);
                arrayList2.add(xja.c(user, hashSet.contains(Long.valueOf(user.id))));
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
                    TLRPC.User b2 = cq7.w1(this.a).b2(Long.valueOf(((TLRPC.TL_topPeer) obj2).peer.user_id));
                    if (!b2.self && !b2.bot && !lvc.C(b2.id) && !lvc.z(b2) && U0(b2)) {
                        i += cn.M(56.0f);
                        arrayList5.add(xja.c(b2, hashSet.contains(Long.valueOf(b2.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += cn.M(32.0f);
                    arrayList2.add(xja.b(uo6.M0(2131749361, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = yuc.h(this.a).e();
            Boolean bool = this.l2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = cq7.w1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj3;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User b22 = cq7.w1(this.a).b2(Long.valueOf(dialog.id));
                        if (U0(b22)) {
                            i += cn.M(56.0f);
                            arrayList6.add(xja.c(b22, hashSet.contains(Long.valueOf(b22.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += cn.M(f);
                    arrayList2.add(xja.b(uo6.M0(2131745384, null)));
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
                            TLRPC.User b23 = cq7.w1(this.a).b2(Long.valueOf(tL_contact.user_id));
                            if (U0(b23)) {
                                i2 += cn.M(f4);
                                arrayList9.add(xja.c(b23, hashSet.contains(Long.valueOf(b23.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList9.isEmpty()) {
                        int M = cn.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        xja xjaVar = new xja(7, false);
                        xjaVar.f = upperCase;
                        arrayList2.add(xjaVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new xja(5, false));
            i2 += cn.M(150.0f);
        }
        int max = Math.max(0, ((int) (cn.q.y * 0.6f)) - i2);
        xja xjaVar2 = new xja(-1, false);
        xjaVar2.k = max;
        arrayList2.add(xjaVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            yja yjaVar2 = this.e2;
            if (size5 > 0) {
                rv7 rv7Var = new rv7(this, (byte) 1);
                rh5 rh5Var = yjaVar2.w;
                if (rh5Var != null) {
                    rh5Var.a(uo6.M0(2131743079, null), rv7Var);
                }
            } else {
                rh5 rh5Var2 = yjaVar2.w;
                if (rh5Var2 != null) {
                    rh5Var2.setRightText(null);
                }
            }
        }
        if (z2 && (yjaVar = this.e2) != null) {
            if (z) {
                yjaVar.E(arrayList, arrayList2);
            } else {
                yjaVar.f();
            }
        }
    }

    public final void X0(boolean z, boolean z2) {
        int U;
        W0(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            un9 un9Var = this.m1;
            if (i2 >= un9Var.getChildCount()) {
                break;
            }
            View childAt = un9Var.getChildAt(i2);
            if ((childAt instanceof qka) && (U = RecyclerView.U(childAt)) > 0) {
                if (i == -1) {
                    i = U;
                }
                int i4 = U - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.W1;
                    if (i4 < arrayList.size()) {
                        qka qkaVar = (qka) childAt;
                        qkaVar.c(((xja) arrayList.get(i4)).j, z);
                        qkaVar.i(z, 1.0f);
                    }
                }
                i3 = U;
            }
            i2++;
        }
        if (z) {
            this.e2.m(0, i);
            yja yjaVar = this.e2;
            yjaVar.m(i3, yjaVar.b() - i3);
        }
        V0(z);
    }

    @Override
    public final void dismiss() {
        cn.x1(this.S1.getEditText());
        super.dismiss();
    }
}
