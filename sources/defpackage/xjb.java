package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xjb extends dz0 implements ax7 {
    public static final int W1 = 0;
    public int A1;
    public int B1;
    public final ArrayList C1;
    public boolean D1;
    public boolean E1;
    public int F1;
    public int G1;
    public boolean H1;
    public HashMap I1;
    public int J1;
    public final Paint K1;
    public ArrayList L1;
    public gjb M1;
    public ubf N1;
    public kjb O1;
    public ubf P1;
    public dkb Q1;
    public final boolean R1;
    public boolean S1;
    public boolean T1;
    public BitmapDrawable U1;
    public bkb V1;
    public os1 k1;
    public g8c l1;
    public final ArrayList m1;
    public final HashMap n1;
    public int o1;
    public final ArrayList p1;
    public final ArrayList q1;
    public final HashMap r1;
    public int s1;
    public final HashSet t1;
    public boolean u1;
    public boolean v1;
    public boolean w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    public xjb(Context context, int i, y73 y73Var) {
        super(1, (ule) y73Var, context, true);
        boolean z;
        char c;
        boolean z2 = true;
        ArrayList arrayList = new ArrayList();
        this.m1 = arrayList;
        HashMap hashMap = new HashMap();
        this.n1 = hashMap;
        char c2 = 0;
        this.o1 = 0;
        ArrayList arrayList2 = new ArrayList();
        this.p1 = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.q1 = arrayList3;
        HashMap hashMap2 = new HashMap();
        this.r1 = hashMap2;
        this.s1 = 0;
        this.t1 = new HashSet();
        this.u1 = true;
        this.v1 = true;
        this.w1 = false;
        this.x1 = true;
        this.y1 = true;
        this.z1 = false;
        this.A1 = 0;
        this.B1 = 1;
        this.C1 = new ArrayList();
        this.F1 = 1;
        this.G1 = 4;
        this.I1 = new HashMap();
        this.J1 = 86400;
        this.K1 = new Paint(1);
        this.R1 = true;
        this.S1 = false;
        this.J1 = i;
        String string = mk7.w1(this.a).d4.getString("story_prv_contacts", null);
        if (string != null) {
            String[] split = string.split(",");
            arrayList3.clear();
            for (String str : split) {
                try {
                    arrayList3.add(Long.valueOf(Long.parseLong(str)));
                } catch (Exception unused) {
                }
            }
        }
        String string2 = mk7.w1(this.a).d4.getString("story_prv_grpcontacts", null);
        if (string2 != null) {
            String[] split2 = string2.split(";");
            hashMap2.clear();
            int i2 = 0;
            while (i2 < split2.length) {
                String[] split3 = split2[i2].split(",");
                if (split3.length > 0) {
                    try {
                        long parseLong = Long.parseLong(split3[c2]);
                        z = z2;
                        ArrayList arrayList4 = new ArrayList();
                        c = c2;
                        for (int i3 = z; i3 < split3.length; i3++) {
                            arrayList4.add(Long.valueOf(Long.parseLong(split3[i3])));
                        }
                        hashMap2.put(Long.valueOf(parseLong), arrayList4);
                    } catch (Exception unused2) {
                    }
                    i2++;
                    c2 = c;
                    z2 = z;
                }
                z = z2;
                c = c2;
                i2++;
                c2 = c;
                z2 = z;
            }
        }
        boolean z3 = z2;
        ?? r23 = c2;
        String string3 = mk7.w1(this.a).d4.getString("story_prv_everyoneexcept", null);
        if (string3 != null) {
            String[] split4 = string3.split(",");
            arrayList.clear();
            for (int i4 = r23 == true ? 1 : 0; i4 < split4.length; i4++) {
                try {
                    arrayList.add(Long.valueOf(Long.parseLong(split4[i4])));
                } catch (Exception unused3) {
                }
            }
        }
        String string4 = mk7.w1(this.a).d4.getString("story_prv_grpeveryoneexcept", null);
        if (string4 != null) {
            String[] split5 = string4.split(";");
            hashMap.clear();
            for (int i5 = r23 == true ? 1 : 0; i5 < split5.length; i5++) {
                String[] split6 = split5[i5].split(",");
                if (split6.length > 0) {
                    try {
                        long parseLong2 = Long.parseLong(split6[r23 == true ? 1 : 0]);
                        ArrayList arrayList5 = new ArrayList();
                        for (int i6 = z3; i6 < split6.length; i6++) {
                            arrayList5.add(Long.valueOf(Long.parseLong(split6[i6])));
                        }
                        hashMap.put(Long.valueOf(parseLong2), arrayList5);
                    } catch (Exception unused4) {
                    }
                }
            }
        }
        String string5 = mk7.w1(this.a).d4.getString("story_prv_excluded", null);
        if (string5 != null) {
            String[] split7 = string5.split(",");
            arrayList2.clear();
            for (int i7 = r23 == true ? 1 : 0; i7 < split7.length; i7++) {
                try {
                    arrayList2.add(Long.valueOf(Long.parseLong(split7[i7])));
                } catch (Exception unused5) {
                }
            }
        }
        this.s1 = I0(arrayList3, hashMap2).size();
        this.o1 = I0(arrayList, hashMap).size();
        this.v1 = !mk7.w1(this.a).d4.getBoolean("story_noforwards", r23);
        this.w1 = mk7.w1(this.a).d4.getBoolean("story_keep", z3);
        G0(context);
        this.k1.setAdapter(new cjb(this, context, (byte) 0));
        cn7 c0 = cn7.c0(this.a);
        c0.a.b(new ufb(this, c0, (byte) 19));
        mk7.w1(this.a).S1().R();
        mk7.w1(this.a).S1().T();
    }

    public static HashSet I0(ArrayList arrayList, HashMap hashMap) {
        HashSet hashSet = new HashSet();
        if (arrayList != null) {
            hashSet.addAll(arrayList);
        }
        if (hashMap != null) {
            for (ArrayList arrayList2 : hashMap.values()) {
                hashSet.addAll(arrayList2);
            }
        }
        return hashSet;
    }

    public final void A0(boolean z) {
        View[] viewPages;
        this.x1 = z;
        os1 os1Var = this.k1;
        if (os1Var != null) {
            for (View view : os1Var.getViewPages()) {
                if (view instanceof sjb) {
                    ((sjb) view).f(false);
                }
            }
        }
    }

    public final void B0() {
        View[] viewPages;
        mjb mjbVar;
        for (View view : this.k1.getViewPages()) {
            if ((view instanceof sjb) && (mjbVar = ((sjb) view).y) != null) {
                nm.x1(mjbVar.b);
            }
        }
    }

    @Override
    public final void C() {
        ex7.f(this.a).n(this, ex7.N);
        ex7.f(this.a).n(this, ex7.d3);
        ex7.f(this.a).n(this, ex7.f3);
        super.C();
    }

    public final void C0(vjb vjbVar, Runnable runnable, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (this.L1 != null) {
            mk7 w1 = mk7.w1(this.a);
            for (int i = 0; i < this.L1.size(); i++) {
                String str = (String) this.L1.get(i);
                TLObject g2 = w1.g2(str);
                if (g2 instanceof k2d) {
                    k2d k2dVar = (k2d) g2;
                    k2d b2 = w1.b2(Long.valueOf(k2dVar.id));
                    if (b2 != null) {
                        k2dVar = b2;
                    }
                    if (!k2dVar.bot && !vjbVar.b(k2dVar)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        w61 w61Var = null;
        if (!arrayList.isEmpty() && !z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i2 = 0; i2 < Math.min(2, arrayList.size()); i2++) {
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) ", ");
                }
                SpannableString spannableString = new SpannableString("@" + ((String) arrayList.get(i2)));
                spannableString.setSpan(new s6f(nm.o()), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = fj6.M0(2131743905, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = nm.L2(fj6.M0(2131743904, null), spannableStringBuilder, "%s");
            alertDialog$Builder.j(fj6.M0(2131746276, null), new ue8(this, vjbVar, runnable, (byte) 16));
            nu8.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        View view = this.k1.getViewPages()[0];
        if (view instanceof sjb) {
            w61Var = ((sjb) view).w;
        }
        if (w61Var != null) {
            w61Var.setLoading(true);
        }
        gjb gjbVar = this.M1;
        if (gjbVar != null) {
            gjbVar.c(vjbVar, this.u1, this.v1, this.w1, this.z1, this.l1, this.A1, new ufb(w61Var, runnable, (byte) 21), new vib(w61Var, (byte) 2));
        } else {
            runnable.run();
        }
    }

    public final ArrayList D0() {
        ArrayList E0 = E0();
        int i = 0;
        while (i < E0.size()) {
            TLObject tLObject = (TLObject) E0.get(i);
            if ((tLObject instanceof k2d) && !((k2d) tLObject).close_friend) {
                E0.remove(i);
                i--;
            }
            i++;
        }
        return E0;
    }

    public final ArrayList E0() {
        k2d b2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = jx2.r(this.a).i0;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            jx2.r(this.a).A(0L, false);
        }
        mk7 w1 = mk7.w1(this.a);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                zzb zzbVar = (zzb) arrayList2.get(i);
                if (zzbVar != null && (b2 = w1.b2(Long.valueOf(zzbVar.user_id))) != null && !faf.D(b2) && !b2.bot && b2.id != 777000) {
                    arrayList.add(b2);
                }
            }
        }
        return arrayList;
    }

    public final int F0(bxb bxbVar) {
        Integer num;
        int i;
        dxb P0 = mk7.w1(this.a).P0(bxbVar.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.I1;
        if (hashMap != null && (num = (Integer) hashMap.get(Long.valueOf(bxbVar.id))) != null) {
            return num.intValue();
        }
        return bxbVar.participants_count;
    }

    public final void G0(Context context) {
        o41.a(this.c, new o00((byte) 14));
        ex7.f(this.a).b(this, ex7.N);
        ex7.f(this.a).b(this, ex7.d3);
        ex7.f(this.a).b(this, ex7.f3);
        int i = yle.b5;
        this.K1.setColor(yle.u0(i, this.K0));
        F(i);
        this.b = new fjb(this, context);
        os1 os1Var = new os1((byte) 9, context, this);
        this.k1 = os1Var;
        int i2 = this.v0;
        os1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.k1, euh.e(-1, -1, 119));
    }

    public final void H0(boolean z) {
        View[] viewPages;
        this.S1 = z;
        os1 os1Var = this.k1;
        if (os1Var != null) {
            for (View view : os1Var.getViewPages()) {
                if (view instanceof sjb) {
                    sjb sjbVar = (sjb) view;
                    sjbVar.h(false);
                    sjbVar.f(false);
                }
            }
        }
    }

    public final void J0(int i) {
        View[] viewPages;
        this.B1 = i;
        os1 os1Var = this.k1;
        if (os1Var != null) {
            for (View view : os1Var.getViewPages()) {
                if (view instanceof sjb) {
                    ((sjb) view).f(false);
                }
            }
        }
    }

    public final void K0(Bitmap bitmap) {
        BitmapDrawable bitmapDrawable;
        View[] viewPages;
        if (bitmap == null) {
            bitmapDrawable = null;
        } else {
            bitmapDrawable = new BitmapDrawable(bitmap);
        }
        this.U1 = bitmapDrawable;
        os1 os1Var = this.k1;
        if (os1Var != null) {
            for (View view : os1Var.getViewPages()) {
                if (view instanceof sjb) {
                    sjb sjbVar = (sjb) view;
                    sjbVar.h(false);
                    sjbVar.f(false);
                }
            }
        }
    }

    public final void L0() {
        this.D1 = true;
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof sjb) {
            sjb sjbVar = (sjb) view;
            sjbVar.b(sjbVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof sjb) {
            sjb sjbVar2 = (sjb) view2;
            sjbVar2.b(sjbVar2.a);
        }
    }

    public final void M0(g8c g8cVar) {
        this.l1 = g8cVar;
        this.t1.clear();
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof sjb) {
            sjb sjbVar = (sjb) view;
            sjbVar.b(sjbVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof sjb) {
            sjb sjbVar2 = (sjb) view2;
            sjbVar2.b(sjbVar2.a);
        }
    }

    public final void N0(vjb vjbVar) {
        if (vjbVar != null) {
            HashMap hashMap = vjbVar.d;
            int i = vjbVar.a;
            ArrayList arrayList = vjbVar.c;
            this.G1 = i;
            if (i == 2) {
                ArrayList arrayList2 = this.p1;
                arrayList2.clear();
                arrayList2.addAll(arrayList);
            } else if (i == 3) {
                ArrayList arrayList3 = this.q1;
                arrayList3.clear();
                arrayList3.addAll(arrayList);
                HashMap hashMap2 = this.r1;
                hashMap2.clear();
                hashMap2.putAll(hashMap);
                this.s1 = I0(arrayList3, hashMap2).size();
            } else if (i == 4) {
                ArrayList arrayList4 = this.m1;
                arrayList4.clear();
                arrayList4.addAll(arrayList);
                HashMap hashMap3 = this.n1;
                hashMap3.clear();
                hashMap3.putAll(hashMap);
                this.o1 = I0(arrayList4, hashMap3).size();
            }
            if (i == 5) {
                this.H1 = true;
                this.F1 = 5;
                ArrayList arrayList5 = this.C1;
                arrayList5.clear();
                arrayList5.addAll(vjbVar.f);
                this.k1.setPosition(1);
            }
            View[] viewPages = this.k1.getViewPages();
            View view = viewPages[0];
            if (view instanceof sjb) {
                sjb sjbVar = (sjb) view;
                sjbVar.b(sjbVar.a);
            }
            View view2 = viewPages[1];
            if (view2 instanceof sjb) {
                sjb sjbVar2 = (sjb) view2;
                sjbVar2.b(sjbVar2.a);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        os1 os1Var = this.k1;
        if (os1Var != null) {
            int i3 = 0;
            if (i == ex7.N) {
                View[] viewPages = os1Var.getViewPages();
                View view = viewPages[0];
                if (view instanceof sjb) {
                    ((sjb) view).h(true);
                }
                View view2 = viewPages[1];
                if (view2 instanceof sjb) {
                    ((sjb) view2).h(true);
                }
            } else if (i == ex7.d3) {
                View[] viewPages2 = os1Var.getViewPages();
                while (i3 < viewPages2.length) {
                    View view3 = viewPages2[i3];
                    if (view3 instanceof sjb) {
                        sjb sjbVar = (sjb) view3;
                        int i4 = sjbVar.a;
                        if (i4 == 6) {
                            sjbVar.a(true);
                        } else if (i4 == 0) {
                            sjbVar.h(true);
                        }
                    }
                    i3++;
                }
            } else if (i == ex7.f3) {
                View[] viewPages3 = os1Var.getViewPages();
                while (i3 < viewPages3.length) {
                    View view4 = viewPages3[i3];
                    if (view4 instanceof sjb) {
                        sjb sjbVar2 = (sjb) view4;
                        if (sjbVar2.a == 0) {
                            sjbVar2.h(true);
                        }
                    }
                    i3++;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        vjb vjbVar;
        vjb vjbVar2;
        ubf ubfVar = this.N1;
        ArrayList arrayList = this.p1;
        HashMap hashMap = this.n1;
        ArrayList arrayList2 = this.m1;
        HashMap hashMap2 = this.r1;
        ArrayList arrayList3 = this.q1;
        if (ubfVar != null) {
            int i = this.G1;
            if (i == 3) {
                vjbVar2 = new vjb(this.G1, this.a, new ArrayList(I0(arrayList3, hashMap2)));
                ArrayList arrayList4 = vjbVar2.c;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                HashMap hashMap3 = vjbVar2.d;
                hashMap3.clear();
                hashMap3.putAll(hashMap2);
            } else if (i == 4) {
                vjbVar2 = new vjb(this.G1, this.a, new ArrayList(I0(arrayList2, hashMap)));
                ArrayList arrayList5 = vjbVar2.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList2);
                HashMap hashMap4 = vjbVar2.d;
                hashMap4.clear();
                hashMap4.putAll(hashMap);
            } else {
                int i2 = this.a;
                if (i == 2) {
                    vjbVar = new vjb(i, i2, arrayList);
                } else {
                    vjbVar = new vjb(i, i2, (ArrayList) null);
                }
                vjbVar2 = vjbVar;
            }
            this.N1.a(vjbVar2);
            this.N1 = null;
        }
        o41.h(this.c);
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : hashMap2.entrySet()) {
            if (sb.length() > 0) {
                sb.append(";");
            }
            sb.append(entry.getKey());
            sb.append(",");
            sb.append(TextUtils.join(",", (Iterable) entry.getValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry2 : hashMap.entrySet()) {
            if (sb2.length() > 0) {
                sb2.append(";");
            }
            sb2.append(entry2.getKey());
            sb2.append(",");
            sb2.append(TextUtils.join(",", (Iterable) entry2.getValue()));
        }
        mk7.w1(this.a).d4.edit().putString("story_prv_everyoneexcept", TextUtils.join(",", arrayList2)).putString("story_prv_grpeveryoneexcept", sb2.toString()).putString("story_prv_contacts", TextUtils.join(",", arrayList3)).putString("story_prv_grpcontacts", sb.toString()).putString("story_prv_excluded", TextUtils.join(",", arrayList)).putBoolean("story_noforwards", !this.v1).putBoolean("story_keep", this.w1).apply();
        super.dismiss();
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            this.K1.setColor(yle.u0(yle.b5, this.K0));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.k1.getCurrentPosition() > 0) {
            B0();
            os1 os1Var = this.k1;
            os1Var.E(os1Var.getCurrentPosition() - 1);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final boolean z() {
        View currentView = this.k1.getCurrentView();
        if (currentView instanceof sjb) {
            return ((sjb) currentView).W;
        }
        return true;
    }

    public xjb(Context context, ule uleVar) {
        super(1, uleVar, context, true);
        this.m1 = new ArrayList();
        this.n1 = new HashMap();
        this.o1 = 0;
        this.p1 = new ArrayList();
        this.q1 = new ArrayList();
        this.r1 = new HashMap();
        this.s1 = 0;
        this.t1 = new HashSet();
        this.u1 = true;
        this.v1 = true;
        this.w1 = false;
        this.x1 = true;
        this.y1 = true;
        this.z1 = false;
        this.A1 = 0;
        this.B1 = 1;
        this.C1 = new ArrayList();
        this.F1 = 1;
        this.G1 = 4;
        this.I1 = new HashMap();
        this.J1 = 86400;
        this.K1 = new Paint(1);
        this.R1 = true;
        this.S1 = false;
        G0(context);
        this.k1.setAdapter(new cjb(this, context, (byte) 1));
    }
}
