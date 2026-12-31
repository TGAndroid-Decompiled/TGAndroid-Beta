package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class y03 implements Runnable {
    public final boolean[] H;
    public final yjf I;
    public final sy0 J;
    public final w03 K;
    public final wue L;
    public final hse M;
    public final Context N;
    public final boolean[] a;
    public final int[] b;
    public final zv3 c;
    public final TreeSet d;
    public final String[] e;
    public final x03 f;
    public final zv3 h;
    public final int[] n;
    public final jt6 r;
    public final k61 s;
    public final boolean w;
    public final int x;
    public final s8d y;

    public y03(boolean[] zArr, int[] iArr, zv3 zv3Var, TreeSet treeSet, String[] strArr, x03 x03Var, zv3 zv3Var2, int[] iArr2, jt6 jt6Var, k61 k61Var, boolean z, int i, s8d s8dVar, boolean[] zArr2, yjf yjfVar, sy0 sy0Var, w03 w03Var, wue wueVar, hse hseVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = zv3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = x03Var;
        this.h = zv3Var2;
        this.n = iArr2;
        this.r = jt6Var;
        this.s = k61Var;
        this.w = z;
        this.x = i;
        this.y = s8dVar;
        this.H = zArr2;
        this.I = yjfVar;
        this.J = sy0Var;
        this.K = w03Var;
        this.L = wueVar;
        this.M = hseVar;
        this.N = context;
    }

    @Override
    public final void run() {
        final zv3 zv3Var = this.h;
        yv3 yv3Var = zv3Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final zv3 zv3Var2 = this.c;
                String charSequence = zv3Var2.getText().toString();
                StringBuilder t = of4.t(charSequence);
                String str = "bot";
                boolean a = b13.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                t.append((a || b13.c(charSequence, treeSet) != null) ? "" : "");
                String sb = t.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = yv3Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    pm.F3(i, zv3Var, null);
                    return;
                }
                this.r.run();
                final k61 k61Var = this.s;
                k61Var.setLoading(true);
                k61Var.setEnabled(false);
                yv3Var.setEnabled(false);
                zv3Var2.d.setEnabled(false);
                final ?? tLMethod = new TLMethod();
                tLMethod.via_deeplink = this.w;
                tLMethod.username = strArr[0];
                tLMethod.name = trim;
                final int i2 = this.x;
                gg7 w1 = gg7.w1(i2);
                final s8d s8dVar = this.y;
                tLMethod.manager_id = w1.u1(s8dVar);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                mc mcVar = new mc((byte) 0);
                final boolean[] zArr2 = this.H;
                final yjf yjfVar = this.I;
                final sy0 sy0Var = this.J;
                final w03 w03Var = this.K;
                final wue wueVar = this.L;
                final hse hseVar = this.M;
                final Context context = this.N;
                iArr[0] = connectionsManager.sendRequestTyped(tLMethod, mcVar, new rjf() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String r;
                        String a0;
                        s8d s8dVar2 = (s8d) obj;
                        jxb jxbVar = (jxb) obj2;
                        if (!zArr[0]) {
                            iArr[0] = -1;
                            k61 k61Var2 = k61Var;
                            k61Var2.setLoading(false);
                            k61Var2.setEnabled(true);
                            zv3Var.d.setEnabled(true);
                            zv3Var2.d.setEnabled(true);
                            int i3 = i2;
                            sy0 sy0Var2 = sy0Var;
                            if (s8dVar2 != null) {
                                zArr2[0] = true;
                                gg7.w1(i3).n4(s8dVar2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(s8dVar2);
                                wi7.c0(i3).s1(arrayList, null, false, false);
                                yjfVar.a(s8dVar2);
                                sy0Var2.dismiss();
                            } else if (jxbVar != null) {
                                String str2 = tLMethod.username;
                                String str3 = jxbVar.text;
                                TreeSet treeSet2 = treeSet;
                                w03 w03Var2 = w03Var;
                                wue wueVar2 = wueVar;
                                CharSequence d = b13.d(i3, str2, treeSet2, str3, w03Var2, wueVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    k61Var2.setEnabled(false);
                                    hse hseVar2 = hseVar;
                                    hseVar2.setText(d);
                                    bwe.X(hseVar2.getTextView(), ave.k7, wueVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    pm.F3(i4, hseVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(jxbVar.text)) {
                                    us usVar = gg7.w1(i3).r4;
                                    boolean p = zhf.h(i3).p();
                                    j41 j41Var = new j41(sy0Var2.H, wueVar2);
                                    String M0 = rf6.M0(2131751658, null);
                                    if (p) {
                                        a0 = rf6.a0(null, null, 2131751661, Integer.valueOf(usVar.e0.f()));
                                    } else {
                                        a0 = rf6.a0(null, null, 2131751660, Integer.valueOf(usVar.e0.f()), Integer.valueOf(usVar.d0.f()));
                                    }
                                    SpannableStringBuilder P2 = pm.P2(a0, ave.u0(ave.pj, wueVar2), new fy0(sy0Var2, (byte) 3));
                                    kv2 kv2Var = new kv2(sy0Var2, context, (byte) 8);
                                    int t2 = pm.t(P2, "@BotFather");
                                    if (t2 >= 0) {
                                        P2.setSpan(new q1((Object) wueVar2, (Runnable) kv2Var, (byte) 6), t2, t2 + 10, 33);
                                    }
                                    c41 I = j41Var.I(2131624012, M0, P2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = jxbVar.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new j41(sy0Var2.H, wueVar2).I(2131624012, rf6.M0(2131751658, null), rf6.a0(null, null, 2131751659, rf6.z(Integer.parseInt(jxbVar.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(jxbVar.text)) {
                                        s8d s8dVar3 = s8dVar;
                                        if (!TextUtils.isEmpty(iif.p(s8dVar3))) {
                                            r = "@" + iif.p(s8dVar3);
                                        } else {
                                            r = iif.r(s8dVar3);
                                        }
                                        new j41(sy0Var2.H, wueVar2).Q(2131624012, 36, pm.Q2(ave.u0(ave.pj, wueVar2), rf6.a0(null, null, 2131751653, r))).j();
                                    } else {
                                        qp8.v(sy0Var2.H, wueVar2, jxbVar, false);
                                    }
                                }
                                pm.x1(sy0Var2.getCurrentFocus());
                            }
                        }
                    }
                }, 1024);
            }
        }
    }
}
