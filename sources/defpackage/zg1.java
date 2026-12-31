package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class zg1 implements yjf {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object g;

    public zg1(int i, long j, sy0 sy0Var, iub iubVar, wue wueVar, Context context) {
        this.d = i;
        this.f = iubVar;
        this.g = sy0Var;
        this.c = context;
        this.b = j;
        this.e = wueVar;
    }

    @Override
    public final void a(Object obj) {
        int i;
        SpannableStringBuilder X2;
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                iub iubVar = (iub) obj5;
                sy0 sy0Var = (sy0) obj4;
                Context context = (Context) obj3;
                wue wueVar = (wue) obj2;
                iub iubVar2 = (iub) obj;
                int i2 = this.d;
                long j2 = this.b;
                if (iubVar2 == null) {
                    s8d b2 = gg7.w1(i2).b2(Long.valueOf(iubVar.bot_id));
                    if (b2 != null) {
                        gg7.w1(i2).i3(b2, 0, true, new xg1(sy0Var, context, i2, j2, wueVar, (byte) 1));
                        return;
                    }
                    return;
                }
                sy0Var.dismiss();
                mh1.S0(context, i2, iubVar2, j2, wueVar);
                return;
            case 1:
                ky7 ky7Var = (ky7) obj5;
                Context context2 = (Context) obj3;
                wue wueVar2 = (wue) obj2;
                j41 j41Var = (j41) obj4;
                String str = (String) obj;
                if (str != null) {
                    uy7.g(j);
                    ky7Var.run();
                    mz7.w(context2, this.d, wueVar2, j41Var, str, null);
                    return;
                }
                return;
            case 2:
                zxa zxaVar = (zxa) obj5;
                nxc nxcVar = (nxc) obj3;
                av6 av6Var = (av6) obj2;
                Boolean bool = (Boolean) obj;
                ((hp2) obj4).a(bool);
                if (!bool.booleanValue()) {
                    j41 U0 = zxaVar.U0();
                    StringBuilder sb = new StringBuilder();
                    sb.append(nxcVar.title);
                    sb.append(" #");
                    U0.Q(2131624012, 36, rf6.a0(null, null, 2131749484, zo6.m(nxcVar.num, ',', sb))).j();
                    av6Var.a(Boolean.FALSE);
                    return;
                }
                int i3 = this.d;
                l0b.v(i3, false).M(j);
                mz7.z(i3, nxcVar.slug, false, new hp2(zxaVar, av6Var, i3, nxcVar, (byte) 8));
                return;
            default:
                lnd lndVar = (lnd) obj4;
                int[] iArr = (int[]) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                lnd lndVar2 = (lnd) obj;
                l6f l6fVar = (l6f) ((aa2) obj5).c;
                if (lndVar2 != null) {
                    lndVar.missing_invitees.addAll(lndVar2.missing_invitees);
                }
                int i4 = iArr[0] + 1;
                iArr[0] = i4;
                if (i4 == this.d) {
                    if (lndVar.missing_invitees.isEmpty()) {
                        j41 b0 = j41.b0(l6fVar);
                        iqb O0 = l6fVar.getMessagesController().O0(Long.valueOf(j));
                        b0.getClass();
                        if (arrayList.size() == 0) {
                            X2 = null;
                        } else if (arrayList.size() == 1) {
                            if (gd2.V(O0)) {
                                X2 = pm.X2(rf6.a0("HasBeenAddedToChannel", null, 2131749006, "**" + iif.k((s8d) arrayList.get(0), true) + "**"));
                            } else {
                                X2 = pm.X2(rf6.a0("HasBeenAddedToGroup", null, 2131749005, "**" + iif.k((s8d) arrayList.get(0), true) + "**"));
                            }
                        } else if (gd2.V(O0)) {
                            X2 = pm.X2(rf6.G(arrayList.size(), "AddedMembersToChannel", new Object[0]));
                        } else {
                            X2 = pm.X2(rf6.G(arrayList.size(), "AddedSubscribersToChannel", new Object[0]));
                        }
                        b0.V(arrayList, X2, null, null).j();
                        return;
                    }
                    iqb O02 = l6fVar.getMessagesController().O0(Long.valueOf(j));
                    i = ((e) l6fVar).currentAccount;
                    sk.f(i, O02, lndVar);
                    return;
                }
                return;
        }
    }

    public zg1(long j, ky7 ky7Var, Context context, int i, wue wueVar, j41 j41Var) {
        this.b = j;
        this.f = ky7Var;
        this.c = context;
        this.d = i;
        this.e = wueVar;
        this.g = j41Var;
    }

    public zg1(aa2 aa2Var, lnd lndVar, int[] iArr, int i, ArrayList arrayList, long j) {
        this.f = aa2Var;
        this.g = lndVar;
        this.c = iArr;
        this.d = i;
        this.e = arrayList;
        this.b = j;
    }

    public zg1(zxa zxaVar, hp2 hp2Var, nxc nxcVar, av6 av6Var, int i, long j) {
        this.f = zxaVar;
        this.g = hp2Var;
        this.c = nxcVar;
        this.e = av6Var;
        this.d = i;
        this.b = j;
    }
}
