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
import org.telegram.tlgen.TLMethod_messages_search;
public final class wta extends ai9 {
    public int F;
    public final kua H;
    public final Context c;
    public final int d;
    public boolean r;
    public String x;
    public vf9 y;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public boolean s = false;
    public int w = 0;
    public int E = -1;
    public final jha G = new jha(this, (byte) 11);

    public wta(kua kuaVar, Context context) {
        this.H = kuaVar;
        this.c = context;
        this.d = kuaVar.h1.getCurrentAccount();
        C(true);
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    public final void E(vf9 vf9Var, String str) {
        long j;
        String str2;
        if (TextUtils.equals(str, this.x)) {
            vf9 vf9Var2 = this.y;
            if (vf9Var2 == null) {
                if (vf9Var == null) {
                    return;
                }
            } else if (vf9Var2.equals(vf9Var)) {
                return;
            }
        }
        this.x = str;
        this.y = vf9Var;
        int i = this.E;
        int i2 = this.d;
        if (i >= 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.E, true);
            this.E = -1;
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
            h4a H1 = pk7.u1(i2).H1();
            int i4 = H1.a;
            ArrayList arrayList2 = H1.j;
            ArrayList arrayList3 = new ArrayList();
            if (!TextUtils.isEmpty(str)) {
                String M3 = bm.M3(str.toLowerCase());
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    g4a g4aVar = (g4a) arrayList2.get(i5);
                    long j2 = g4aVar.a;
                    String str3 = null;
                    if (j2 == 2666000) {
                        str2 = wi6.M0(2131754237, null);
                    } else if (j2 == znc.h(i4).e()) {
                        str2 = wi6.M0(2131747965, null);
                        str3 = wi6.M0(2131745491, null);
                    } else if (g4aVar.a >= 0) {
                        str2 = moc.r(pk7.u1(i4).Z1(Long.valueOf(g4aVar.a)));
                    } else {
                        TLRPC.Chat M0 = pk7.u1(i4).M0(Long.valueOf(-g4aVar.a));
                        if (M0 != null) {
                            str2 = M0.title;
                        } else {
                            str2 = "";
                        }
                    }
                    if (str2 != null) {
                        String M32 = bm.M3(str2.toLowerCase());
                        if (!M32.startsWith(M3) && !M32.contains(" ".concat(M3))) {
                            if (str3 != null) {
                                String M33 = bm.M3(str3.toLowerCase());
                                if (M33.startsWith(M3) || M33.contains(" ".concat(M3))) {
                                    arrayList3.add(g4aVar);
                                }
                            }
                        } else {
                            arrayList3.add(g4aVar);
                        }
                    }
                }
            }
            arrayList.addAll(arrayList3);
        }
        while (true) {
            gta[] gtaVarArr = this.H.V;
            if (i3 >= gtaVarArr.length) {
                break;
            }
            gta gtaVar = gtaVarArr[i3];
            if (gtaVar.y == 11) {
                gtaVar.r.e(true, true);
            }
            i3++;
        }
        if (this.y == null) {
            f();
        }
        jha jhaVar = this.G;
        bm.r(jhaVar);
        if (this.y != null) {
            j = 60;
        } else {
            j = 600;
        }
        bm.h3(jhaVar, j);
    }

    public final void F() {
        if (TextUtils.isEmpty(this.x) && this.y == null) {
            this.r = false;
            return;
        }
        TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
        int i = this.d;
        tLMethod_messages_search.peer = pk7.u1(i).l1(znc.h(i).e());
        tLMethod_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
        tLMethod_messages_search.q = this.x;
        vf9 vf9Var = this.y;
        if (vf9Var != null) {
            tLMethod_messages_search.flags |= 8;
            tLMethod_messages_search.saved_reaction.add(vf9Var.g());
        }
        ArrayList arrayList = this.h;
        if (arrayList.size() > 0) {
            tLMethod_messages_search.offset_id = ((fc7) o40.h(1, arrayList)).i1();
        }
        tLMethod_messages_search.limit = 10;
        this.s = false;
        int i2 = this.F + 1;
        this.F = i2;
        b29 b29Var = new b29(this, i2, tLMethod_messages_search, (byte) 12);
        if (this.y != null) {
            en7 a0 = en7.a0(i);
            a0.a.b(new qm7(a0, this.x, 0L, this.y.g(), 100, this.n.size(), false, new s85(this, b29Var, (byte) 2)));
            return;
        }
        b29Var.run();
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        CharSequence a0;
        CharSequence charSequence;
        gta[] gtaVarArr = this.H.V;
        ArrayList arrayList2 = this.f;
        arrayList2.clear();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList3 = this.h;
            if (i >= arrayList3.size()) {
                break;
            }
            fc7 fc7Var = (fc7) arrayList3.get(i);
            if (fc7Var != null && !hashSet.contains(Integer.valueOf(fc7Var.i1()))) {
                hashSet.add(Integer.valueOf(fc7Var.i1()));
                arrayList2.add(fc7Var);
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                break;
            }
            fc7 fc7Var2 = (fc7) arrayList.get(i2);
            if (fc7Var2 != null && !hashSet.contains(Integer.valueOf(fc7Var2.i1()))) {
                hashSet.add(Integer.valueOf(fc7Var2.i1()));
                arrayList2.add(fc7Var2);
            }
            i2++;
        }
        if (!z || !arrayList.isEmpty()) {
            for (int i3 = 0; i3 < gtaVarArr.length; i3++) {
                if (gtaVarArr[i3].y == 11 && arrayList2.isEmpty() && this.e.isEmpty()) {
                    j1b j1bVar = gtaVarArr[i3].r.d;
                    if (this.y != null && TextUtils.isEmpty(this.x)) {
                        String M0 = wi6.M0(2131747761, null);
                        vf9 vf9Var = this.y;
                        Paint.FontMetricsInt fontMetricsInt = gtaVarArr[i3].r.d.getPaint().getFontMetricsInt();
                        if (!TextUtils.isEmpty(vf9Var.f)) {
                            charSequence = vf9Var.f;
                        } else {
                            SpannableString spannableString = new SpannableString("😀");
                            spannableString.setSpan(new bn(vf9Var.g, fontMetricsInt), 0, spannableString.length(), 17);
                            charSequence = spannableString;
                        }
                        a0 = bm.K2(M0, charSequence, "%s");
                    } else {
                        a0 = wi6.a0(null, null, 2131747763, this.x);
                    }
                    j1bVar.setText(a0);
                    gtaVarArr[i3].r.f.setVisibility(8);
                    gtaVarArr[i3].r.e(false, true);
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
                hash = Objects.hash(1, Long.valueOf(((g4a) arrayList.get(i)).a));
            } else {
                i -= arrayList.size();
                ArrayList arrayList2 = this.f;
                if (i < arrayList2.size()) {
                    hash = Objects.hash(2, Long.valueOf(((fc7) arrayList2.get(i)).T1()), Integer.valueOf(((fc7) arrayList2.get(i)).i1()));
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
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        if (i >= 0) {
            View view = cj9Var.a;
            if (view instanceof ii3) {
                ii3 ii3Var = (ii3) view;
                if (i + 1 < b()) {
                    z = true;
                } else {
                    z = false;
                }
                ii3Var.s2 = z;
                ArrayList arrayList = this.e;
                if (i < arrayList.size()) {
                    g4a g4aVar = (g4a) arrayList.get(i);
                    ii3Var.c0(g4aVar.a, g4aVar.d, g4aVar.c(), false, false);
                    return;
                }
                int size = i - arrayList.size();
                ArrayList arrayList2 = this.f;
                if (size < arrayList2.size()) {
                    fc7 fc7Var = (fc7) arrayList2.get(size);
                    ii3Var.c0(fc7Var.T1(), fc7Var, fc7Var.k.date, false, false);
                }
            }
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        kua kuaVar = this.H;
        go3 go3Var = new go3(null, this.c, true, kuaVar.h1.getCurrentAccount(), kuaVar.r1);
        go3Var.setDialogCellDelegate(kuaVar);
        go3Var.r0 = true;
        r1c.h(p0c.X5, kuaVar.r1, go3Var);
        return new cj9(go3Var);
    }
}
