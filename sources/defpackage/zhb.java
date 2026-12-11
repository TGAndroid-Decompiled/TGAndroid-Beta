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
public final class zhb extends FrameLayout implements View.OnClickListener, nu7 {
    public final ab5 E;
    public final l68 F;
    public boolean G;
    public ce H;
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
    public final eib a0;
    public final vn6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final ye9 f;
    public final pa6 h;
    public final vhb n;
    public final xhb r;
    public final View s;
    public final l61 w;
    public final l61 x;
    public final thb y;

    public zhb(eib eibVar, Context context) {
        super(context);
        this.a0 = eibVar;
        this.b = new vn6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = eib.T1;
        ab5 ab5Var = new ab5(context, eibVar.H0);
        this.E = ab5Var;
        thb thbVar = new thb(this, context, eibVar.H0, new qhb(this, (byte) 4));
        this.y = thbVar;
        int i2 = jwb.h5;
        hxb.h(i2, eibVar.H0, thbVar);
        thbVar.setOnSearchTextChange(new rhb(this, (byte) 3));
        l68 l68Var = new l68(context, eibVar.H0);
        this.F = l68Var;
        l68Var.h = new qhb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, am.M(56.0f) + am.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, b1f.e(-1, -1, 119));
        ye9 ye9Var = new ye9(context, eibVar.H0);
        this.f = ye9Var;
        ye9Var.setClipToPadding(false);
        ye9Var.setTranslateSelector(true);
        vhb vhbVar = new vhb(this, context, eibVar.H0, thbVar, new nd8(eibVar, (byte) 2));
        this.n = vhbVar;
        ye9Var.setAdapter(vhbVar);
        vhbVar.h = ye9Var;
        pa6 pa6Var = new pa6();
        this.h = pa6Var;
        ye9Var.setLayoutManager(pa6Var);
        ye9Var.setOnScrollListener(new e72(this, (byte) 2));
        ye9Var.setOnItemClickListener(new n4a(this, context, (byte) 8));
        frameLayout.addView(ye9Var, b1f.c(-1.0f, -1));
        uhb uhbVar = new uhb(this);
        uhbVar.n(350L);
        uhbVar.o(r63.h);
        uhbVar.C = false;
        uhbVar.m = false;
        ye9Var.setItemAnimator(uhbVar);
        frameLayout.addView(thbVar, b1f.e(-1, -2, 55));
        frameLayout.addView(ab5Var, b1f.e(-1, 32, 55));
        addView(l68Var, b1f.e(-1, -2, 55));
        xhb xhbVar = new xhb(this, context);
        this.r = xhbVar;
        xhbVar.setClickable(true);
        xhbVar.setOrientation(1);
        xhbVar.setPadding(am.M(10.0f) + eibVar.s0, am.M(10.0f), am.M(10.0f) + eibVar.s0, am.M(10.0f));
        hxb.h(i2, eibVar.H0, xhbVar);
        l61 l61Var = new l61(eibVar.H0, context, true);
        this.w = l61Var;
        l61Var.setOnClickListener(new shb(this, (byte) 1));
        l61Var.f();
        xhbVar.addView(l61Var, b1f.r(-1, 48, 87));
        l61 l61Var2 = new l61(eibVar.H0, context, false);
        this.x = l61Var2;
        l61Var2.setOnClickListener(new shb(this, (byte) 2));
        l61Var2.f();
        xhbVar.addView(l61Var2, b1f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        hxb.h(i2, eibVar.H0, view);
        addView(view, b1f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(xhbVar, b1f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (!TextUtils.isEmpty(str)) {
            if (tLObject instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) tLObject;
                String lowerCase = am.L3(rjc.r(user)).toLowerCase();
                if (!lowerCase.startsWith(str) && !gp9.t(" ", str, lowerCase)) {
                    String lowerCase2 = am.L3(rjc.p(user)).toLowerCase();
                    if (!lowerCase2.startsWith(str) && !gp9.t(" ", str, lowerCase2)) {
                        ArrayList<TLRPC.TL_username> arrayList = user.usernames;
                        if (arrayList != null) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                TLRPC.TL_username tL_username = arrayList.get(i);
                                if (tL_username.active && am.L3(tL_username.username).toLowerCase().startsWith(str)) {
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
                String lowerCase3 = am.L3(chat.title).toLowerCase();
                if (!lowerCase3.startsWith(str) && !gp9.t(" ", str, lowerCase3)) {
                    String lowerCase4 = am.L3(ve2.K(chat, false)).toLowerCase();
                    if (!lowerCase4.startsWith(str) && !gp9.t(" ", str, lowerCase4)) {
                        ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
                        if (arrayList2 != null) {
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                                if (tL_username2.active && am.L3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = eib.T1;
            arrayList.addAll(li7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                vn6 vn6Var = this.b;
                if (i2 >= vn6Var.m()) {
                    break;
                }
                long j = vn6Var.j(i2);
                if (((Boolean) vn6Var.n(i2)).booleanValue()) {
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
        eib eibVar = this.a0;
        if (i == 4) {
            arrayList.addAll(eibVar.j1);
            hashMap.putAll(eibVar.k1);
        } else if (i == 5) {
            arrayList.addAll(eibVar.z1);
        } else if (i == 1) {
            int i3 = eib.T1;
            ArrayList C0 = eibVar.C0();
            for (int i4 = 0; i4 < C0.size(); i4 = z7f.c(i4, 1, ((TLRPC.User) C0.get(i4)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(eibVar.m1);
        } else if (i == 3) {
            arrayList.addAll(eibVar.n1);
            hashMap.putAll(eibVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        thb thbVar = this.y;
        thbVar.setText("");
        if (i == 0) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        thbVar.setVisibility(i2);
        thbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i5 = this.a;
        ye9 ye9Var = this.f;
        if (i5 != 0) {
            ye9Var.z0(0);
        }
        ye9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -j10.d(150.0f, Math.min(am.M(150.0f), this.y.L), 0);
        while (true) {
            ye9 ye9Var = this.f;
            if (i < ye9Var.getChildCount()) {
                View childAt = ye9Var.getChildAt(i);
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
        ce ceVar;
        if (i == ru7.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (ceVar = this.H) != null && this.I == chatFull.id) {
            ceVar.b(350L);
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
        eib eibVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = eib.T1;
                TLRPC.User X1 = li7.s1(eibVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !rjc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
                int i5 = eib.T1;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eibVar.H0, context);
                alertDialog$Builder.a.U = jh6.M0(2131744111, null);
                zr8.y(null, 2131752564, alertDialog$Builder, null);
                return;
            }
            Context context2 = getContext();
            int i6 = eib.T1;
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, eibVar.H0, context2);
            alertDialog$Builder2.a.U = jh6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
            alertDialog$Builder2.j(jh6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new yt0(this, j, arrayList, (byte) 10));
            zr8.y(null, 2131752564, alertDialog$Builder2, null);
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
        eib eibVar = this.a0;
        l61 l61Var = this.x;
        int i3 = 0;
        boolean z3 = false;
        l61 l61Var2 = this.w;
        if (i2 == 0) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.c(0, z);
            if (eibVar.B1) {
                l61Var2.i(jh6.M0(2131744127, null), z, true);
            } else if (eibVar.P1) {
                l61Var2.i(jh6.M0(2131744127, null), z, true);
            } else {
                int i4 = eibVar.y1;
                if (i4 == 1) {
                    if (eibVar.A1) {
                        i = 2131744192;
                    } else {
                        i = 2131744131;
                    }
                    l61Var2.i(jh6.M0(i, null), z, true);
                } else {
                    l61Var2.i(jh6.H(',', "StoryPrivacyButtonPostMultiple", i4), z, true);
                }
            }
            l61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i2 == 1) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.i(jh6.M0(2131744126, null), z, true);
            l61Var2.c(arrayList.size(), z);
            l61Var.setVisibility(8);
            return;
        }
        xhb xhbVar = this.r;
        if (i2 == 3) {
            int size = eib.H0(arrayList, this.d).size();
            eibVar.p1 = size;
            l61Var2.i(jh6.M0(2131744127, null), z, true);
            l61Var2.setShowZero(false);
            if (size <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            xhbVar.a(z2, z);
            l61Var2.c(size, z);
            if (size > 0) {
                z3 = true;
            }
            l61Var2.setEnabled(z3);
            l61Var.setVisibility(8);
        } else if (i2 == 2) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                l61Var2.i(jh6.M0(2131744127, null), z, true);
                l61Var2.c(0, z);
            } else {
                l61Var2.i(jh6.M0(2131744132, null), z, true);
                l61Var2.c(arrayList.size(), z);
            }
            l61Var.setVisibility(8);
        } else if (i2 == 5) {
            l61Var2.setShowZero(true);
            l61Var2.setEnabled(!arrayList.isEmpty());
            l61Var2.c(arrayList.size(), z);
            l61Var.setVisibility(8);
        } else if (i2 == 6) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.i(jh6.M0(2131744126, null), z, true);
            int i5 = eib.T1;
            meb O1 = li7.s1(eibVar.a).O1();
            if (!O1.O) {
                while (true) {
                    vn6 vn6Var = this.b;
                    if (i3 >= vn6Var.m()) {
                        break;
                    }
                    long j = vn6Var.j(i3);
                    ((Boolean) vn6Var.n(i3)).getClass();
                    O1.L.contains(Long.valueOf(j));
                    i3++;
                }
            } else {
                l61Var2.c(arrayList.size(), z);
            }
            l61Var.setVisibility(8);
        } else if (i2 == 4) {
            int size2 = eib.H0(eibVar.j1, eibVar.k1).size();
            eibVar.l1 = size2;
            l61Var2.i(jh6.M0(2131744127, null), z, true);
            l61Var2.setShowZero(false);
            xhbVar.a(false, z);
            l61Var2.c(size2, z);
            l61Var2.setEnabled(true);
            l61Var.setVisibility(8);
        }
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        boolean z2;
        eib eibVar = this.a0;
        ArrayList arrayList2 = eibVar.z1;
        HashMap hashMap = eibVar.o1;
        ArrayList arrayList3 = eibVar.n1;
        ArrayList arrayList4 = eibVar.m1;
        HashMap hashMap2 = eibVar.k1;
        ArrayList arrayList5 = eibVar.j1;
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
        if (this.a == 3 && (eibVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    eibVar.D1 = i2;
                }
            } else {
                this.S = eibVar.D1;
                eibVar.D1 = 3;
            }
        }
        HashSet H0 = eib.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            boolean z3 = true;
            if (i3 >= arrayList.size()) {
                break;
            }
            phb phbVar = (phb) arrayList.get(i3);
            if (phbVar != null) {
                byte b = phbVar.i;
                if (b > 0) {
                    if (eibVar.D1 != b) {
                        z3 = false;
                    }
                    phbVar.k = z3;
                    phbVar.l = false;
                } else {
                    TLRPC.User user = phbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        phbVar.k = contains;
                        if (contains || !H0.contains(Long.valueOf(phbVar.g.id))) {
                            z3 = false;
                        }
                        phbVar.l = z3;
                    } else {
                        TLRPC.Chat chat = phbVar.h;
                        if (chat != null) {
                            phbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            phbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            ye9 ye9Var = this.f;
            if (i4 < ye9Var.getChildCount()) {
                View childAt = ye9Var.getChildAt(i4);
                if ((childAt instanceof dib) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                    phb phbVar2 = (phb) arrayList.get(S);
                    dib dibVar = (dib) childAt;
                    if (!phbVar2.k && !phbVar2.l) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    dibVar.c(z2, z);
                    TLRPC.Chat chat2 = phbVar2.h;
                    float f = 1.0f;
                    if (chat2 != null) {
                        if (eibVar.E0(chat2) > 200) {
                            f = 0.3f;
                        }
                        dibVar.b(z, f);
                    } else {
                        if (phbVar2.l && !phbVar2.k) {
                            f = 0.5f;
                        }
                        dibVar.b(z, f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zhb.h(boolean):void");
    }

    public final void i(boolean z) {
        ab5 ab5Var = this.E;
        if (ab5Var == null) {
            return;
        }
        if (eib.H0(this.c, this.d).size() > 0) {
            ab5Var.a(jh6.M0(2131743204, null), new shb(this, (byte) 0));
        } else if (z) {
            ab5Var.setRightText(null);
        } else {
            lj ljVar = ab5Var.b;
            ljVar.c(null, false, true);
            ljVar.setOnClickListener(null);
            ljVar.setVisibility(0);
        }
    }

    public final void j(boolean z) {
        thb thbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        Object M0;
        HashSet H0 = eib.H0(this.c, this.d);
        int i = this.a;
        eib eibVar = this.a0;
        if (i == 3) {
            eibVar.p1 = H0.size();
        } else if (i == 4) {
            eibVar.l1 = H0.size();
        }
        li7 s1 = li7.s1(eibVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = 0;
        while (true) {
            thbVar = this.y;
            ArrayList arrayList4 = thbVar.e;
            arrayList = thbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            li5 li5Var = (li5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(li5Var.getUid()))) {
                arrayList2.add(li5Var);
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
                    if (((li5) arrayList.get(i3)).getUid() != longValue) {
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
                        li5 li5Var2 = new li5(getContext(), obj, null, true, eibVar.H0);
                        li5Var2.setOnClickListener(this);
                        arrayList3.add(li5Var2);
                    }
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        raa raaVar = thbVar.d;
        ArrayList arrayList5 = raaVar.e;
        ArrayList arrayList6 = raaVar.d;
        ArrayList arrayList7 = raaVar.f;
        bib bibVar = (bib) raaVar.n;
        bibVar.I = true;
        ArrayList arrayList8 = bibVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = raaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((li5) arrayList2.get(i4)).setOnClickListener(null);
        }
        raaVar.c();
        if (z) {
            raaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            raaVar.b = animatorSet;
            animatorSet.addListener(new aib(raaVar, arrayList2, (byte) 0));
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
                li5 li5Var3 = (li5) arrayList2.get(i5);
                arrayList5.add(li5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(li5Var3, property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(li5Var3, property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(li5Var3, property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                li5 li5Var4 = (li5) arrayList3.get(i6);
                arrayList6.add(li5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(li5Var4, property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(li5Var4, property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(li5Var4, property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                raaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            raaVar.b = null;
            raaVar.c = false;
            bibVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            raaVar.addView((View) arrayList3.get(i8));
        }
        raaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        float f = 1.0f;
        thb thbVar = this.y;
        if (!z && !this.V && getTranslationX() == 0.0f) {
            if (!this.O || Math.abs(this.P - c) > 1.0f) {
                this.O = true;
                ValueAnimator valueAnimator = this.Q;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.Q = null;
                }
                float translationY = thbVar.getTranslationY();
                this.P = c;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
                this.Q = ofFloat;
                ofFloat.addUpdateListener(new oaa(this, (byte) 28));
                this.Q.addListener(new ocb(this, (byte) 5));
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
            thbVar.setTranslationY(c);
        }
        boolean z3 = this.G;
        l68 l68Var = this.F;
        if (!z3) {
            l68Var.setVisibility(8);
            return;
        }
        l68Var.setVisibility(0);
        float f2 = -l68Var.getHeight();
        int i = 0;
        while (true) {
            ye9 ye9Var = this.f;
            if (i < ye9Var.getChildCount()) {
                View childAt = ye9Var.getChildAt(i);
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
            oe0 oe0Var = (oe0) l68Var.e;
            if (z2 || this.a != 0) {
                f = 0.0f;
            }
            oe0Var.c(true, f);
        }
        l68Var.setTranslationY(Math.max(am.m, f2));
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = eib.T1;
        ru7.f(this.a0.a).b(this, ru7.V);
    }

    @Override
    public final void onClick(View view) {
        thb thbVar = this.y;
        if (!thbVar.e.contains(view)) {
            return;
        }
        li5 li5Var = (li5) view;
        if (li5Var.E) {
            thbVar.f = null;
            raa raaVar = thbVar.d;
            bib bibVar = (bib) raaVar.n;
            bibVar.I = true;
            bibVar.e.remove(li5Var);
            li5Var.setOnClickListener(null);
            raaVar.c();
            raaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            raaVar.b = animatorSet;
            animatorSet.addListener(new hj8((Object) raaVar, (Object) li5Var, (byte) 19));
            ArrayList arrayList = raaVar.h;
            arrayList.clear();
            arrayList.add(li5Var);
            ArrayList arrayList2 = raaVar.d;
            arrayList2.clear();
            raaVar.e.clear();
            arrayList2.add(li5Var);
            ArrayList arrayList3 = raaVar.f;
            arrayList3.clear();
            arrayList3.add(ObjectAnimator.ofFloat(li5Var, View.SCALE_X, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(li5Var, View.SCALE_Y, 1.0f, 0.01f));
            arrayList3.add(ObjectAnimator.ofFloat(li5Var, View.ALPHA, 1.0f, 0.0f));
            raaVar.requestLayout();
            long uid = li5Var.getUid();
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
            li5 li5Var2 = thbVar.f;
            if (li5Var2 != null) {
                li5Var2.a();
                thbVar.f = null;
            }
            thbVar.f = li5Var;
            li5Var.b();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = eib.T1;
        ru7.f(this.a0.a).n(this, ru7.V);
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
        int i3 = eib.T1;
        eib eibVar = this.a0;
        int i4 = eibVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        int i5 = am.m;
        if (this.a == 0) {
            M = 0;
        } else {
            M = am.M(56.0f);
        }
        this.e.setPadding(0, i5 + M, 0, 0);
        boolean z = this.W;
        boolean z2 = eibVar.d;
        xhb xhbVar = this.r;
        ye9 ye9Var = this.f;
        if (z != z2) {
            float c = c();
            if (eibVar.d && c + Math.min(am.M(150.0f), this.y.L) > ye9Var.getPaddingTop()) {
                ra6 ra6Var = new ra6(getContext(), 2, 0.7f);
                ra6Var.a = 1;
                ra6Var.p = -am.M(56.0f);
                this.h.v0(ra6Var);
            }
            int i6 = this.a;
            boolean z3 = eibVar.d;
            View view = this.s;
            float f3 = 0.0f;
            if (i6 == 0) {
                if (z3) {
                    f2 = this.U;
                } else {
                    f2 = 0.0f;
                }
                xhbVar.setTranslationY(f2);
                if (eibVar.d) {
                    f3 = this.U;
                }
                view.setTranslationY(f3);
            } else {
                int i7 = this.U;
                if (!z3) {
                    i7 = -i7;
                }
                float f4 = i7;
                ValueAnimator valueAnimator = xhbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    xhbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f4, 0.0f);
                xhbVar.d = ofFloat;
                ofFloat.addUpdateListener(new whb(xhbVar, (byte) 1));
                xhbVar.d.addListener(new ocb(xhbVar, (byte) 6));
                xhbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = xhbVar.d;
                r63 r63Var = jb.w;
                valueAnimator2.setInterpolator(r63Var);
                xhbVar.d.start();
                boolean z4 = eibVar.d;
                int i8 = this.U;
                if (z4) {
                    f = i8;
                } else {
                    f = -i8;
                }
                view.setTranslationY(f);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(r63Var).withEndAction(new qhb(this, (byte) 0)).start();
            }
            this.W = eibVar.d;
        }
        ye9Var.setPadding(0, 0, 0, xhbVar.getMeasuredHeight());
    }
}
