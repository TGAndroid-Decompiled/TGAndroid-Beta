package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class yza extends an9 {
    public int I;
    public final m0b K;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public vk9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int H = -1;
    public final cla J = new cla(this, (byte) 17);

    public yza(m0b m0bVar, Context context) {
        this.K = m0bVar;
        this.c = context;
        this.d = m0bVar.i1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    public final void E(vk9 vk9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            vk9 vk9Var2 = this.y;
            if (vk9Var2 == null) {
                if (vk9Var == null) {
                    return;
                }
            } else if (vk9Var2.equals(vk9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = vk9Var;
        int i = this.H;
        int i2 = this.d;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.H, true);
            this.H = -1;
        }
        this.n.clear();
        this.h.clear();
        this.f.clear();
        int i3 = 0;
        this.w = 0;
        this.s = false;
        this.r = true;
        ArrayList arrayList = this.e;
        arrayList.clear();
        if (this.y == null) {
            caa F1 = ep7.s1(i2).F1();
            int i4 = F1.a;
            ArrayList arrayList2 = F1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String L3 = cm.L3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    baa baaVar = (baa) arrayList2.get(i5);
                    long j2 = baaVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = on6.M0(2131754237, null);
                    } else if (j2 == ztc.h(i4).e()) {
                        str2 = on6.M0(2131747978, null);
                        str3 = on6.M0(2131745505, null);
                    } else if (baaVar.a >= 0) {
                        str2 = muc.r(ep7.s1(i4).X1(Long.valueOf(baaVar.a)));
                    } else {
                        TLRPC.Chat M0 = ep7.s1(i4).M0(Long.valueOf(-baaVar.a));
                        if (M0 != null) {
                            str2 = M0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String L32 = cm.L3(str2.toLowerCase());
                        if (!L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                            if (str3 != null) {
                                String L33 = cm.L3(str3.toLowerCase());
                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                    arrayList3.add(baaVar);
                                }
                            }
                        } else {
                            arrayList3.add(baaVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            hza[] hzaVarArr = this.K.b0;
            if (i3 >= hzaVarArr.length) {
                break;
            }
            hza hzaVar = hzaVarArr[i3];
            if (hzaVar.y == 11) {
                hzaVar.r.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        cla claVar = this.J;
        cm.r(claVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        cm.g3(claVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
        int i = this.d;
        tL_messages_search.peer = ep7.s1(i).j1(ztc.h(i).e());
        tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tL_messages_search.q = this.x;
        vk9 vk9Var = this.y;
        if (vk9Var != null) {
            tL_messages_search.flags |= 8;
            tL_messages_search.saved_reaction.add(vk9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tL_messages_search.offset_id = ((ug7) y40.g(1, arrayList)).f1();
        }
        tL_messages_search.limit = 10;
        this.s = false;
        int i2 = this.I + 1;
        this.I = i2;
        e59 e59Var = new e59(this, i2, tL_messages_search, (byte) 13);
        if (this.y != null) {
            sr7 a0 = sr7.a0(i);
            a0.a.b(new er7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new yc5(this, e59Var, (byte) 2)));
            return;
        }
        e59Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        hza[] hzaVarArr = this.K.b0;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            ug7 ug7Var = (ug7) arrayList3.get(i);
            if (ug7Var != null && !hashSet.contains(Integer.valueOf(ug7Var.f1()))) {
                hashSet.add(Integer.valueOf(ug7Var.f1()));
                arrayList2.add(ug7Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            ug7 ug7Var2 = (ug7) arrayList.get(i2);
            if (ug7Var2 != null && !hashSet.contains(Integer.valueOf(ug7Var2.f1()))) {
                hashSet.add(Integer.valueOf(ug7Var2.f1()));
                arrayList2.add(ug7Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < hzaVarArr.length; i3++) {
                if (hzaVarArr[i3].y == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    h7b h7bVar = hzaVarArr[i3].r.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = on6.M0(2131747774, null);
                        vk9 vk9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = hzaVarArr[i3].r.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(vk9Var.f)) {
                            charSequence = vk9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new cn(vk9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = cm.J2(M0, charSequence, "%s");
                    } else {
                        a0 = on6.a0(null, null, 2131747776, this.x);
                    }
                    h7bVar.setText(a0);
                    hzaVarArr[i3].r.f.setVisibility(8);
                    hzaVarArr[i3].r.e(false, true);
                }
            }
        }
        f();
    }

    @Override
    public final int b() {
        return this.f.size() + this.e.size();
    }

    @Override
    public final long c(int i) {
        int hash;
        if (i >= 0) {
            ArrayList arrayList = this.e;
            if (i < arrayList.size()) {
                hash = Objects.hash(1, Long.valueOf(((baa) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((ug7) arrayList2.get(i)).S1()), Integer.valueOf(((ug7) arrayList2.get(i)).f1()));
                }
            }
            return hash;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        return 23;
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = co9Var.a;
            if (view instanceof yk3) {
                yk3 yk3Var = (yk3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                yk3Var.v2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    baa baaVar = (baa) arrayList.get(i);
                    yk3Var.c0(baaVar.a, baaVar.d, baaVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    ug7 ug7Var = (ug7) arrayList2.get(size);
                    yk3Var.c0(ug7Var.S1(), ug7Var, ug7Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        m0b m0bVar = this.K;
        uq3 uq3Var = new uq3(null, this.c, true, m0bVar.i1.getCurrentAccount(), m0bVar.s1);
        uq3Var.setDialogCellDelegate(m0bVar);
        uq3Var.u0 = true;
        m7c.h(j6c.X5, m0bVar.s1, uq3Var);
        return new co9(uq3Var);
    }
}
