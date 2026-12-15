package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xjb extends FrameLayout implements View.OnClickListener, qv7 {
    public final yb5 E;
    public final r78 F;
    public boolean G;
    public de H;
    public long I;
    public String J;
    public final ArrayList K;
    public final ArrayList L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public float P;
    public ValueAnimator Q;
    public boolean R;
    public int S;
    public boolean T;
    public int U;
    public boolean V;
    public boolean W;
    public int a;
    public final dkb a0;
    public final wo6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final gg9 f;
    public final qb6 h;
    public final tjb n;
    public final vjb r;
    public final View s;
    public final o61 w;
    public final o61 x;
    public final rjb y;

    public xjb(dkb dkbVar, Context context) {
        super(context);
        this.a0 = dkbVar;
        this.b = new wo6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = dkb.T1;
        yb5 yb5Var = new yb5(context, dkbVar.H0);
        this.E = yb5Var;
        rjb rjbVar = new rjb(this, context, dkbVar.H0, new ojb(this, (byte) 4));
        this.y = rjbVar;
        int i2 = gyb.b5;
        izb.h(i2, dkbVar.H0, rjbVar);
        rjbVar.setOnSearchTextChange(new pjb(this, (byte) 3));
        r78 r78Var = new r78(context, dkbVar.H0);
        this.F = r78Var;
        r78Var.h = new ojb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.M(56.0f) + bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, l3f.e(-1, -1, 119));
        gg9 gg9Var = new gg9(context, dkbVar.H0);
        this.f = gg9Var;
        gg9Var.setClipToPadding(false);
        gg9Var.setTranslateSelector(true);
        tjb tjbVar = new tjb(this, context, dkbVar.H0, rjbVar, new ve8(dkbVar, (byte) 2));
        this.n = tjbVar;
        gg9Var.setAdapter(tjbVar);
        tjbVar.h = gg9Var;
        qb6 qb6Var = new qb6();
        this.h = qb6Var;
        gg9Var.setLayoutManager(qb6Var);
        gg9Var.setOnScrollListener(new e72(this, (byte) 2));
        gg9Var.setOnItemClickListener(new a1a(this, context, (byte) 9));
        frameLayout.addView(gg9Var, l3f.c(-1.0f, -1));
        sjb sjbVar = new sjb(this);
        sjbVar.n(350L);
        sjbVar.o(f73.h);
        sjbVar.C = false;
        sjbVar.m = false;
        gg9Var.setItemAnimator(sjbVar);
        frameLayout.addView(rjbVar, l3f.e(-1, -2, 55));
        frameLayout.addView(yb5Var, l3f.e(-1, 32, 55));
        addView(r78Var, l3f.e(-1, -2, 55));
        vjb vjbVar = new vjb(this, context);
        this.r = vjbVar;
        vjbVar.setClickable(true);
        vjbVar.setOrientation(1);
        vjbVar.setPadding(bm.M(10.0f) + dkbVar.s0, bm.M(10.0f), bm.M(10.0f) + dkbVar.s0, bm.M(10.0f));
        izb.h(i2, dkbVar.H0, vjbVar);
        o61 o61Var = new o61(dkbVar.H0, context, true);
        this.w = o61Var;
        o61Var.setOnClickListener(new qjb(this, (byte) 1));
        o61Var.f();
        vjbVar.addView(o61Var, l3f.r(-1, 48, 87));
        o61 o61Var2 = new o61(dkbVar.H0, context, false);
        this.x = o61Var2;
        o61Var2.setOnClickListener(new qjb(this, (byte) 2));
        o61Var2.f();
        vjbVar.addView(o61Var2, l3f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        izb.h(i2, dkbVar.H0, view);
        addView(view, l3f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(vjbVar, l3f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = bm.L3(wlc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !ss9.s(" ", str, lowerCase)) {
                    String lowerCase2 = bm.L3(wlc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !ss9.s(" ", str, lowerCase2)) {
                        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                TLRPC.TL_username tL_username = arrayList.get(i);
                                if (tL_username.active && bm.L3(tL_username.username).toLowerCase().startsWith(str)) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                } else {
                    return true;
                }
            } else if (tLObject instanceof TLRPC.Chat) {
                TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                String lowerCase3 = bm.L3(chat.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !ss9.s(" ", str, lowerCase3)) {
                    String lowerCase4 = bm.L3(bf2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !ss9.s(" ", str, lowerCase4)) {
                        ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                                if (tL_username2.active && bm.L3(tL_username2.username).toLowerCase().startsWith(str)) {
                                    return true;
                                }
                            }
                        }
                    } else {
                        return true;
                    }
                } else {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void a(boolean z) {
        if (this.a == 6) {
            ArrayList arrayList = this.c;
            arrayList.clear();
            int i = dkb.T1;
            arrayList.addAll(oj7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                wo6 wo6Var = this.b;
                if (i2 >= wo6Var.m()) {
                    break;
                }
                long j = wo6Var.j(i2);
                if (((Boolean) wo6Var.n(i2)).booleanValue()) {
                    if (!arrayList.contains(Long.valueOf(j))) {
                        arrayList.add(Long.valueOf(j));
                    }
                } else {
                    arrayList.remove(Long.valueOf(j));
                }
                i2++;
            }
            if (z) {
                h(true);
                f(true);
                g(true);
            }
        }
    }

    public final void b(int i) {
        int i2;
        this.a = i;
        this.b.b();
        ArrayList arrayList = this.c;
        arrayList.clear();
        HashMap hashMap = this.d;
        hashMap.clear();
        dkb dkbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(dkbVar.j1);
            hashMap.putAll(dkbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(dkbVar.z1);
        } else if (i == 1) {
            int i3 = dkb.T1;
            ArrayList C0 = dkbVar.C0();
            for (int i4 = 0; i4 < C0.size(); i4 = gaf.c(i4, 1, ((TLRPC.User) C0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(dkbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(dkbVar.n1);
            hashMap.putAll(dkbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        rjb rjbVar = this.y;
        rjbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        rjbVar.setVisibility(i2);
        rjbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        gg9 gg9Var = this.f;
        if (i5 != 0) {
            gg9Var.A0(0);
        }
        gg9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -o40.d(150.0f, Math.min(bm.M(150.0f), this.y.L), 0);
        while (true) {
            gg9 gg9Var = this.f;
            if (i < gg9Var.getChildCount()) {
                View childAt = gg9Var.getChildAt(i);
                if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                    return Math.max(f, childAt.getY());
                }
                i++;
            } else {
                return f;
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        de deVar;
        if (i == uv7.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (deVar = this.H) != null && this.I == chatFull.id) {
            deVar.b(350L);
            this.H = null;
            this.I = -1L;
            e(chatFull.id, chatFull.participants);
        }
    }

    public final void e(long j, TLRPC.ChatParticipants chatParticipants) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = this.a;
        int i2 = 0;
        if (i != 1 && i != 2) {
            z = false;
        } else {
            z = true;
        }
        dkb dkbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = dkb.T1;
                TLRPC.User X1 = oj7.s1(dkbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !wlc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
                    if (z && !X1.contact) {
                        arrayList2.add(Long.valueOf(j2));
                    } else {
                        arrayList.add(Long.valueOf(j2));
                    }
                    this.c.remove(Long.valueOf(j2));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            if (arrayList.isEmpty()) {
                Context context = getContext();
                int i5 = dkb.T1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, dkbVar.H0, context);
                alertDialog$Builder.a.U = ki6.M0(2131744095, null);
                ft8.z(null, 2131752564, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = dkb.T1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, dkbVar.H0, context2);
            alertDialog$Builder2.a.U = ki6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(ki6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new yt0(this, j, arrayList, (byte) 10));
            ft8.z(null, 2131752564, alertDialog$Builder2, null);
            return;
        }
        this.d.put(Long.valueOf(j), arrayList);
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            this.b.k(((Long) obj).longValue(), Boolean.TRUE);
        }
        j(true);
        f(true);
        g(true);
        this.y.M = true;
    }

    public final void f(boolean z) {
        boolean z2;
        int i;
        int i2 = this.a;
        dkb dkbVar = this.a0;
        o61 o61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        o61 o61Var2 = this.w;
        if (i2 == 0) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.c(0, z);
            if (dkbVar.B1) {
                o61Var2.i(ki6.M0(2131744111, null), z, true);
            } else if (dkbVar.P1) {
                o61Var2.i(ki6.M0(2131744111, null), z, true);
            } else {
                int i4 = dkbVar.y1;
                if (i4 == 1) {
                    if (dkbVar.A1) {
                        i = 2131744176;
                    } else {
                        i = 2131744115;
                    }
                    o61Var2.i(ki6.M0(i, null), z, true);
                } else {
                    o61Var2.i(ki6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            o61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.i(ki6.M0(2131744110, null), z, true);
            o61Var2.c(arrayList.size(), z);
            o61Var.setVisibility(8);
            return;
        }
        vjb vjbVar = this.r;
        if (i2 == 3) {
            int size = dkb.H0(arrayList, this.d).size();
            dkbVar.p1 = size;
            o61Var2.i(ki6.M0(2131744111, null), z, true);
            o61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            vjbVar.a(z2, z);
            o61Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            o61Var2.setEnabled(z3);
            o61Var.setVisibility(8);
        } else if (i2 == 2) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                o61Var2.i(ki6.M0(2131744111, null), z, true);
                o61Var2.c(0, z);
            } else {
                o61Var2.i(ki6.M0(2131744116, null), z, true);
                o61Var2.c(arrayList.size(), z);
            }
            o61Var.setVisibility(8);
        } else if (i2 == 5) {
            o61Var2.setShowZero(true);
            o61Var2.setEnabled(!arrayList.isEmpty());
            o61Var2.c(arrayList.size(), z);
            o61Var.setVisibility(8);
        } else if (i2 == 6) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.i(ki6.M0(2131744110, null), z, true);
            int i5 = dkb.T1;
            egb O1 = oj7.s1(dkbVar.a).O1();
            if (!O1.O) {
                while (true) {
                    wo6 wo6Var = this.b;
                    if (i3 >= wo6Var.m()) {
                        break;
                    }
                    long j = wo6Var.j(i3);
                    ((Boolean) wo6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                o61Var2.c(arrayList.size(), z);
            }
            o61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = dkb.H0(dkbVar.j1, dkbVar.k1).size();
            dkbVar.l1 = size2;
            o61Var2.i(ki6.M0(2131744111, null), z, true);
            o61Var2.setShowZero(false);
            vjbVar.a(false, z);
            o61Var2.c(size2, z);
            o61Var2.setEnabled(true);
            o61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int T;
        boolean z2;
        dkb dkbVar = this.a0;
        ArrayList arrayList2 = dkbVar.z1;
        HashMap hashMap = dkbVar.o1;
        ArrayList arrayList3 = dkbVar.n1;
        ArrayList arrayList4 = dkbVar.m1;
        HashMap hashMap2 = dkbVar.k1;
        ArrayList arrayList5 = dkbVar.j1;
        int i = this.a;
        HashMap hashMap3 = this.d;
        ArrayList arrayList6 = this.c;
        if (i == 4) {
            arrayList5.clear();
            hashMap2.clear();
            arrayList5.addAll(arrayList6);
            hashMap2.putAll(hashMap3);
        } else if (i == 2) {
            arrayList4.clear();
            arrayList4.addAll(arrayList6);
        } else if (i == 3) {
            arrayList3.clear();
            hashMap.clear();
            arrayList3.addAll(arrayList6);
            hashMap.putAll(hashMap3);
        } else if (i == 0) {
            arrayList2.clear();
            arrayList2.addAll(arrayList6);
        }
        if (this.a == 3 && (dkbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    dkbVar.D1 = i2;
                }
            } else {
                this.S = dkbVar.D1;
                dkbVar.D1 = 3;
            }
        }
        HashSet H0 = dkb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            njb njbVar = (njb) arrayList.get(i3);
            if (njbVar != null) {
                byte b = njbVar.i;
                if (b > 0) {
                    if (dkbVar.D1 != b) {
                        z3 = false;
                    }
                    njbVar.k = z3;
                    njbVar.l = false;
                } else {
                    TLRPC.User user = njbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        njbVar.k = contains;
                        if (contains || !H0.contains(Long.valueOf(njbVar.g.id))) {
                            z3 = false;
                        }
                        njbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = njbVar.h;
                        if (chat != null) {
                            njbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            njbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            gg9 gg9Var = this.f;
            if (i4 < gg9Var.getChildCount()) {
                View childAt = gg9Var.getChildAt(i4);
                if ((childAt instanceof ckb) && (T = RecyclerView.T(childAt)) >= 0 && T < arrayList.size()) {
                    njb njbVar2 = (njb) arrayList.get(T);
                    ckb ckbVar = (ckb) childAt;
                    if (!njbVar2.k && !njbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    ckbVar.c(z2, z);
                    TLRPC.Chat chat2 = njbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (dkbVar.E0(chat2) > 200) {
                            f = 0.3f;
                        }
                        ckbVar.b(z, f);
                    } else {
                        if (njbVar2.l && !njbVar2.k) {
                            f = 0.5f;
                        }
                        ckbVar.b(z, f);
                    }
                }
                i4++;
            } else {
                i(z);
                return;
            }
        }
    }

    public final void h(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xjb.h(boolean):void");
    }

    public final void i(boolean z) {
        yb5 yb5Var = this.E;
        if (yb5Var == null) {
            return;
        }
        if (dkb.H0(this.c, this.d).size() > 0) {
            yb5Var.a(ki6.M0(2131743188, null), new qjb(this, (byte) 0));
        } else if (z) {
            yb5Var.setRightText(null);
        } else {
            mj mjVar = yb5Var.b;
            mjVar.c(null, false, true);
            mjVar.setOnClickListener(null);
            mjVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        rjb rjbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet H0 = dkb.H0(this.c, this.d);
        int i = this.a;
        dkb dkbVar = this.a0;
        if (i == 3) {
            dkbVar.p1 = H0.size();
        } else if (i == 4) {
            dkbVar.l1 = H0.size();
        }
        oj7 s1 = oj7.s1(dkbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            rjbVar = this.y;
            ArrayList arrayList4 = rjbVar.e;
            arrayList = rjbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            lj5 lj5Var = (lj5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(lj5Var.getUid()))) {
                arrayList2.add(lj5Var);
            }
            i2++;
        }
        Iterator it = H0.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 < arrayList.size()) {
                    if (((lj5) arrayList.get(i3)).getUid() != longValue) {
                        i3++;
                    }
                } else {
                    if (longValue >= 0) {
                        M0 = s1.X1(l);
                    } else {
                        M0 = s1.M0(l);
                    }
                    Object obj = M0;
                    if (obj != null) {
                        lj5 lj5Var2 = new lj5(getContext(), obj, null, true, dkbVar.H0);
                        lj5Var2.setOnClickListener(this);
                        arrayList3.add(lj5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        bca bcaVar = rjbVar.d;
        ArrayList arrayList5 = bcaVar.e;
        ArrayList arrayList6 = bcaVar.d;
        ArrayList arrayList7 = bcaVar.f;
        akb akbVar = (akb) bcaVar.n;
        akbVar.I = true;
        ArrayList arrayList8 = akbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = bcaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((lj5) arrayList2.get(i4)).setOnClickListener(null);
        }
        bcaVar.c();
        if (z) {
            bcaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            bcaVar.b = animatorSet;
            animatorSet.addListener(new zjb(bcaVar, arrayList2, (byte) 0));
            arrayList7.clear();
            arrayList6.clear();
            arrayList5.clear();
            int i5 = 0;
            while (true) {
                int size = arrayList2.size();
                property = View.ALPHA;
                property2 = View.SCALE_Y;
                property3 = View.SCALE_X;
                if (i5 >= size) {
                    break;
                }
                lj5 lj5Var3 = (lj5) arrayList2.get(i5);
                arrayList5.add(lj5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(lj5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(lj5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(lj5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                lj5 lj5Var4 = (lj5) arrayList3.get(i6);
                arrayList6.add(lj5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(lj5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(lj5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(lj5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                bcaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            bcaVar.b = null;
            bcaVar.c = false;
            akbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            bcaVar.addView((View) arrayList3.get(i8));
        }
        bcaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        rjb rjbVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = rjbVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new gaa(this, (byte) 29));
                this.Q.addListener(new kcb(this, (byte) 6));
                this.Q.setInterpolator(new LinearInterpolator());
                this.Q.setDuration(180L);
                this.Q.start();
            }
        } else {
            this.O = false;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            rjbVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        r78 r78Var = this.F;
        if (!z3) {
            r78Var.setVisibility(8);
            return;
        }
        r78Var.setVisibility(0);
        float f2 = -r78Var.getHeight();
        int i = 0;
        while (true) {
            gg9 gg9Var = this.f;
            if (i < gg9Var.getChildCount()) {
                View childAt = gg9Var.getChildAt(i);
                if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                    f2 = this.e.getPaddingTop() + childAt.getY();
                    break;
                }
                i++;
            } else {
                z2 = true;
                break;
            }
        }
        if (this.R != z2) {
            this.R = z2;
            pe0 pe0Var = (pe0) r78Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            pe0Var.c(true, f);
        }
        r78Var.setTranslationY(Math.max(bm.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = dkb.T1;
        uv7.f(this.a0.a).b(this, uv7.V);
    }

    @Override
    public final void onClick(View view) {
        rjb rjbVar = this.y;
        if (!rjbVar.e.contains(view)) {
            return;
        }
        lj5 lj5Var = (lj5) view;
        if (lj5Var.E) {
            rjbVar.f = null;
            bca bcaVar = rjbVar.d;
            akb akbVar = (akb) bcaVar.n;
            akbVar.I = true;
            akbVar.e.remove(lj5Var);
            lj5Var.setOnClickListener(null);
            bcaVar.c();
            bcaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            bcaVar.b = animatorSet;
            animatorSet.addListener(new c98((Object) bcaVar, (Object) lj5Var, (byte) 20));
            ArrayList arrayList = bcaVar.h;
            arrayList.clear();
            arrayList.add(lj5Var);
            ArrayList arrayList2 = bcaVar.d;
            arrayList2.clear();
            bcaVar.e.clear();
            arrayList2.add(lj5Var);
            ArrayList arrayList3 = bcaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(lj5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(lj5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(lj5Var, View.ALPHA, 1.0f, 0.0f));
            bcaVar.requestLayout();
            long uid = lj5Var.getUid();
            Iterator it = this.d.entrySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                ArrayList arrayList4 = this.c;
                if (hasNext) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((ArrayList) entry.getValue()).contains(Long.valueOf(uid))) {
                        it.remove();
                        arrayList4.addAll((Collection) entry.getValue());
                        arrayList4.remove(Long.valueOf(uid));
                    }
                } else {
                    arrayList4.remove(Long.valueOf(uid));
                    g(true);
                    f(true);
                    return;
                }
            }
        } else {
            lj5 lj5Var2 = rjbVar.f;
            if (lj5Var2 != null) {
                lj5Var2.a();
                rjbVar.f = null;
            }
            rjbVar.f = lj5Var;
            lj5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = dkb.T1;
        uv7.f(this.a0.a).n(this, uv7.V);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        float f;
        float f2;
        int i3 = dkb.T1;
        dkb dkbVar = this.a0;
        int i4 = dkbVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        int i5 = bm.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = bm.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.W;
        boolean z2 = dkbVar.d;
        vjb vjbVar = this.r;
        gg9 gg9Var = this.f;
        if (z != z2) {
            float c = c();
            if (dkbVar.d && c + Math.min(bm.M(150.0f), this.y.L) > gg9Var.getPaddingTop()) {
                sb6 sb6Var = new sb6(getContext(), 2, 0.7f);
                sb6Var.a = 1;
                sb6Var.p = -bm.M(56.0f);
                this.h.v0(sb6Var);
            }
            int i6 = this.a;
            boolean z3 = dkbVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                vjbVar.setTranslationY(f2);
                if (dkbVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = vjbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    vjbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                vjbVar.d = ofFloat;
                ofFloat.addUpdateListener(new ujb(vjbVar, (byte) 1));
                vjbVar.d.addListener(new kcb(vjbVar, (byte) 7));
                vjbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = vjbVar.d;
                f73 f73Var = kb.w;
                valueAnimator2.setInterpolator(f73Var);
                vjbVar.d.start();
                boolean z4 = dkbVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(f73Var).withEndAction(new ojb(this, (byte) 0)).start();
            }
            this.W = dkbVar.d;
        }
        gg9Var.setPadding(0, 0, 0, vjbVar.getMeasuredHeight());
    }
}
