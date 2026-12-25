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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ysb extends h01 implements r28 {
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
    public gsb M1;
    public cxc N1;
    public ksb O1;
    public cxc P1;
    public ftb Q1;
    public final boolean R1;
    public boolean S1;
    public boolean T1;
    public BitmapDrawable U1;
    public dtb V1;
    public eu1 k1;
    public TLRPC.InputPeer l1;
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

    public ysb(Context context, int i, ab3 ab3Var) {
        super(1, (z6c) ab3Var, context, true);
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
        String string = cq7.w1(this.a).d4.getString("story_prv_contacts", null);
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
        String string2 = cq7.w1(this.a).d4.getString("story_prv_grpcontacts", null);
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
        String string3 = cq7.w1(this.a).d4.getString("story_prv_everyoneexcept", null);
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
        String string4 = cq7.w1(this.a).d4.getString("story_prv_grpeveryoneexcept", null);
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
        String string5 = cq7.w1(this.a).d4.getString("story_prv_excluded", null);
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
        this.v1 = !cq7.w1(this.a).d4.getBoolean("story_noforwards", r23);
        this.w1 = cq7.w1(this.a).d4.getBoolean("story_keep", z3);
        G0(context);
        this.k1.setAdapter(new zrb(this, context, (byte) 0));
        qs7 a0 = qs7.a0(this.a);
        a0.a.b(new epb(this, a0, (byte) 15));
        cq7.w1(this.a).S1().R();
        cq7.w1(this.a).S1().T();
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

    @Override
    public final boolean A() {
        View currentView = this.k1.getCurrentView();
        if (currentView instanceof ssb) {
            return ((ssb) currentView).W;
        }
        return true;
    }

    public final void A0(boolean z) {
        View[] viewPages;
        this.x1 = z;
        eu1 eu1Var = this.k1;
        if (eu1Var != null) {
            for (View view : eu1Var.getViewPages()) {
                if (view instanceof ssb) {
                    ((ssb) view).f(false);
                }
            }
        }
    }

    public final void B0() {
        View[] viewPages;
        msb msbVar;
        for (View view : this.k1.getViewPages()) {
            if ((view instanceof ssb) && (msbVar = ((ssb) view).y) != null) {
                cn.x1(msbVar.b);
            }
        }
    }

    public final void C0(wsb wsbVar, Runnable runnable, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (this.L1 != null) {
            cq7 w1 = cq7.w1(this.a);
            for (int i = 0; i < this.L1.size(); i++) {
                String str = (String) this.L1.get(i);
                TLObject g2 = w1.g2(str);
                if (g2 instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) g2;
                    TLRPC.User b2 = w1.b2(Long.valueOf(user.id));
                    if (b2 != null) {
                        user = b2;
                    }
                    if (!user.bot && !wsbVar.b(user)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        d81 d81Var = null;
        if (!arrayList.isEmpty() && !z) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i2 = 0; i2 < Math.min(2, arrayList.size()); i2++) {
                if (i2 > 0) {
                    spannableStringBuilder.append((CharSequence) ", ");
                }
                SpannableString spannableString = new SpannableString("@" + ((String) arrayList.get(i2)));
                spannableString.setSpan(new vrc(cn.o()), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = uo6.M0(2131743939, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            efVar.X = cn.K2(uo6.M0(2131743938, null), spannableStringBuilder, "%s");
            alertDialog$Builder.j(uo6.M0(2131746309, null), new jk8(this, wsbVar, runnable, (byte) 16));
            k09.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        View view = this.k1.getViewPages()[0];
        if (view instanceof ssb) {
            d81Var = ((ssb) view).w;
        }
        if (d81Var != null) {
            d81Var.setLoading(true);
        }
        gsb gsbVar = this.M1;
        if (gsbVar != null) {
            gsbVar.c(wsbVar, this.u1, this.v1, this.w1, this.z1, this.l1, this.A1, new epb(d81Var, runnable, (byte) 17), new gab(d81Var, (byte) 29));
        } else {
            runnable.run();
        }
    }

    @Override
    public final void D() {
        v28.f(this.a).n(this, v28.N);
        v28.f(this.a).n(this, v28.d3);
        v28.f(this.a).n(this, v28.f3);
        super.D();
    }

    public final ArrayList D0() {
        ArrayList E0 = E0();
        int i = 0;
        while (i < E0.size()) {
            TLObject tLObject = (TLObject) E0.get(i);
            if ((tLObject instanceof TLRPC.User) && !((TLRPC.User) tLObject).close_friend) {
                E0.remove(i);
                i--;
            }
            i++;
        }
        return E0;
    }

    public final ArrayList E0() {
        TLRPC.User b2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = h03.r(this.a).i0;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            h03.r(this.a).A(0L, false);
        }
        cq7 w1 = cq7.w1(this.a);
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i);
                if (tL_contact != null && (b2 = w1.b2(Long.valueOf(tL_contact.user_id))) != null && !lvc.D(b2) && !b2.bot && b2.id != 777000) {
                    arrayList.add(b2);
                }
            }
        }
        return arrayList;
    }

    public final int F0(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull P0 = cq7.w1(this.a).P0(chat.id);
        if (P0 != null && (i = P0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.I1;
        if (hashMap != null && (num = (Integer) hashMap.get(Long.valueOf(chat.id))) != null) {
            return num.intValue();
        }
        return chat.participants_count;
    }

    public final void G0(Context context) {
        u51.a(this.c, new f10((byte) 13));
        v28.f(this.a).b(this, v28.N);
        v28.f(this.a).b(this, v28.d3);
        v28.f(this.a).b(this, v28.f3);
        int i = d7c.b5;
        this.K1.setColor(d7c.u0(i, this.K0));
        H(i);
        this.b = new fsb(this, context);
        eu1 eu1Var = new eu1((byte) 8, context, this);
        this.k1 = eu1Var;
        int i2 = this.v0;
        eu1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.k1, eff.e(-1, -1, 119));
    }

    public final void H0(boolean z) {
        View[] viewPages;
        this.S1 = z;
        eu1 eu1Var = this.k1;
        if (eu1Var != null) {
            for (View view : eu1Var.getViewPages()) {
                if (view instanceof ssb) {
                    ssb ssbVar = (ssb) view;
                    ssbVar.h(false);
                    ssbVar.f(false);
                }
            }
        }
    }

    public final void J0(int i) {
        View[] viewPages;
        this.B1 = i;
        eu1 eu1Var = this.k1;
        if (eu1Var != null) {
            for (View view : eu1Var.getViewPages()) {
                if (view instanceof ssb) {
                    ((ssb) view).f(false);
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
        eu1 eu1Var = this.k1;
        if (eu1Var != null) {
            for (View view : eu1Var.getViewPages()) {
                if (view instanceof ssb) {
                    ssb ssbVar = (ssb) view;
                    ssbVar.h(false);
                    ssbVar.f(false);
                }
            }
        }
    }

    public final void L0() {
        this.D1 = true;
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ssb) {
            ssb ssbVar = (ssb) view;
            ssbVar.b(ssbVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof ssb) {
            ssb ssbVar2 = (ssb) view2;
            ssbVar2.b(ssbVar2.a);
        }
    }

    public final void M0(TLRPC.InputPeer inputPeer) {
        this.l1 = inputPeer;
        this.t1.clear();
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ssb) {
            ssb ssbVar = (ssb) view;
            ssbVar.b(ssbVar.a);
        }
        View view2 = viewPages[1];
        if (view2 instanceof ssb) {
            ssb ssbVar2 = (ssb) view2;
            ssbVar2.b(ssbVar2.a);
        }
    }

    public final void N0(wsb wsbVar) {
        if (wsbVar != null) {
            HashMap hashMap = wsbVar.d;
            int i = wsbVar.a;
            ArrayList arrayList = wsbVar.c;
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
                arrayList5.addAll(wsbVar.f);
                this.k1.setPosition(1);
            }
            View[] viewPages = this.k1.getViewPages();
            View view = viewPages[0];
            if (view instanceof ssb) {
                ssb ssbVar = (ssb) view;
                ssbVar.b(ssbVar.a);
            }
            View view2 = viewPages[1];
            if (view2 instanceof ssb) {
                ssb ssbVar2 = (ssb) view2;
                ssbVar2.b(ssbVar2.a);
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        eu1 eu1Var = this.k1;
        if (eu1Var != null) {
            int i3 = 0;
            if (i == v28.N) {
                View[] viewPages = eu1Var.getViewPages();
                View view = viewPages[0];
                if (view instanceof ssb) {
                    ((ssb) view).h(true);
                }
                View view2 = viewPages[1];
                if (view2 instanceof ssb) {
                    ((ssb) view2).h(true);
                }
            } else if (i == v28.d3) {
                View[] viewPages2 = eu1Var.getViewPages();
                while (i3 < viewPages2.length) {
                    View view3 = viewPages2[i3];
                    if (view3 instanceof ssb) {
                        ssb ssbVar = (ssb) view3;
                        int i4 = ssbVar.a;
                        if (i4 == 6) {
                            ssbVar.a(true);
                        } else if (i4 == 0) {
                            ssbVar.h(true);
                        }
                    }
                    i3++;
                }
            } else if (i == v28.f3) {
                View[] viewPages3 = eu1Var.getViewPages();
                while (i3 < viewPages3.length) {
                    View view4 = viewPages3[i3];
                    if (view4 instanceof ssb) {
                        ssb ssbVar2 = (ssb) view4;
                        if (ssbVar2.a == 0) {
                            ssbVar2.h(true);
                        }
                    }
                    i3++;
                }
            }
        }
    }

    @Override
    public final void dismiss() {
        wsb wsbVar;
        wsb wsbVar2;
        cxc cxcVar = this.N1;
        ArrayList arrayList = this.p1;
        HashMap hashMap = this.n1;
        ArrayList arrayList2 = this.m1;
        HashMap hashMap2 = this.r1;
        ArrayList arrayList3 = this.q1;
        if (cxcVar != null) {
            int i = this.G1;
            if (i == 3) {
                wsbVar2 = new wsb(this.G1, this.a, new ArrayList(I0(arrayList3, hashMap2)));
                ArrayList arrayList4 = wsbVar2.c;
                arrayList4.clear();
                arrayList4.addAll(arrayList3);
                HashMap hashMap3 = wsbVar2.d;
                hashMap3.clear();
                hashMap3.putAll(hashMap2);
            } else if (i == 4) {
                wsbVar2 = new wsb(this.G1, this.a, new ArrayList(I0(arrayList2, hashMap)));
                ArrayList arrayList5 = wsbVar2.c;
                arrayList5.clear();
                arrayList5.addAll(arrayList2);
                HashMap hashMap4 = wsbVar2.d;
                hashMap4.clear();
                hashMap4.putAll(hashMap);
            } else {
                int i2 = this.a;
                if (i == 2) {
                    wsbVar = new wsb(i, i2, arrayList);
                } else {
                    wsbVar = new wsb(i, i2, (ArrayList) null);
                }
                wsbVar2 = wsbVar;
            }
            this.N1.a(wsbVar2);
            this.N1 = null;
        }
        u51.h(this.c);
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
        cq7.w1(this.a).d4.edit().putString("story_prv_everyoneexcept", TextUtils.join(",", arrayList2)).putString("story_prv_grpeveryoneexcept", sb2.toString()).putString("story_prv_contacts", TextUtils.join(",", arrayList3)).putString("story_prv_grpcontacts", sb.toString()).putString("story_prv_excluded", TextUtils.join(",", arrayList)).putBoolean("story_noforwards", !this.v1).putBoolean("story_keep", this.w1).apply();
        super.dismiss();
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            this.K1.setColor(d7c.u0(d7c.b5, this.K0));
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        if (this.k1.getCurrentPosition() > 0) {
            B0();
            eu1 eu1Var = this.k1;
            eu1Var.E(eu1Var.getCurrentPosition() - 1);
            return;
        }
        super.onBackPressed();
    }

    public ysb(Context context, z6c z6cVar) {
        super(1, z6cVar, context, true);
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
        this.k1.setAdapter(new zrb(this, context, (byte) 1));
    }
}
