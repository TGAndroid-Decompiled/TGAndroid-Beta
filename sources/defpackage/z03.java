package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class z03 implements Runnable {
    public final boolean[] E;
    public final gfc F;
    public final nx0 G;
    public final yd H;
    public final kqb I;
    public final xnb J;
    public final Context K;
    public final boolean[] a;
    public final int[] b;
    public final ju3 c;
    public final TreeSet d;
    public final String[] e;
    public final y03 f;
    public final ju3 h;
    public final int[] n;
    public final kq6 r;
    public final d51 s;
    public final boolean w;
    public final int x;
    public final TLRPC.User y;

    public z03(boolean[] zArr, int[] iArr, ju3 ju3Var, TreeSet treeSet, String[] strArr, y03 y03Var, ju3 ju3Var2, int[] iArr2, kq6 kq6Var, d51 d51Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, gfc gfcVar, nx0 nx0Var, yd ydVar, kqb kqbVar, xnb xnbVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = ju3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = y03Var;
        this.h = ju3Var2;
        this.n = iArr2;
        this.r = kq6Var;
        this.s = d51Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.E = zArr2;
        this.F = gfcVar;
        this.G = nx0Var;
        this.H = ydVar;
        this.I = kqbVar;
        this.J = xnbVar;
        this.K = context;
    }

    @Override
    public final void run() {
        final ju3 ju3Var = this.h;
        iu3 iu3Var = ju3Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final ju3 ju3Var2 = this.c;
                String charSequence = ju3Var2.getText().toString();
                StringBuilder r = me4.r(charSequence);
                String str = "bot";
                boolean a = c13.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                r.append((a || c13.c(charSequence, treeSet) != null) ? "" : "");
                String sb = r.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = iu3Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    gl.B3(i, ju3Var, null);
                    return;
                }
                this.r.run();
                final d51 d51Var = this.s;
                d51Var.setLoading(true);
                d51Var.setEnabled(false);
                iu3Var.setEnabled(false);
                ju3Var2.d.setEnabled(false);
                final TL_bots.createBot createbot = new TL_bots.createBot();
                createbot.via_deeplink = this.w;
                createbot.username = strArr[0];
                createbot.name = trim;
                final int i2 = this.x;
                ce7 s1 = ce7.s1(i2);
                final TLRPC.User user = this.y;
                createbot.manager_id = s1.q1(user);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                hc hcVar = new hc((byte) 0);
                final boolean[] zArr2 = this.E;
                final gfc gfcVar = this.F;
                final nx0 nx0Var = this.G;
                final yd ydVar = this.H;
                final kqb kqbVar = this.I;
                final xnb xnbVar = this.J;
                final Context context = this.K;
                iArr[0] = connectionsManager.sendRequestTyped(createbot, hcVar, new zec() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String r2;
                        String a0;
                        TLRPC.User user2 = (TLRPC.User) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        if (!zArr[0]) {
                            iArr[0] = -1;
                            d51 d51Var2 = d51Var;
                            d51Var2.setLoading(false);
                            d51Var2.setEnabled(true);
                            ju3Var.d.setEnabled(true);
                            ju3Var2.d.setEnabled(true);
                            int i3 = i2;
                            nx0 nx0Var2 = nx0Var;
                            if (user2 != null) {
                                zArr2[0] = true;
                                ce7.s1(i3).i4(user2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(user2);
                                rg7.a0(i3).n1(arrayList, null, false, false);
                                gfcVar.a(user2);
                                nx0Var2.dismiss();
                            } else if (tL_error != null) {
                                String str2 = createbot.username;
                                String str3 = tL_error.text;
                                TreeSet treeSet2 = treeSet;
                                yd ydVar2 = ydVar;
                                kqb kqbVar2 = kqbVar;
                                CharSequence d = c13.d(i3, str2, treeSet2, str3, ydVar2, kqbVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    d51Var2.setEnabled(false);
                                    xnb xnbVar2 = xnbVar;
                                    xnbVar2.setText(d);
                                    nrb.X(xnbVar2.getTextView(), pqb.q7, kqbVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    gl.B3(i4, xnbVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                                    gr grVar = ce7.s1(i3).l4;
                                    boolean p = pdc.h(i3).p();
                                    e31 e31Var = new e31(nx0Var2.F, kqbVar2);
                                    String M0 = sc6.M0(2131751692, null);
                                    if (p) {
                                        a0 = sc6.a0(null, null, 2131751695, Integer.valueOf(grVar.X.f()));
                                    } else {
                                        a0 = sc6.a0(null, null, 2131751694, Integer.valueOf(grVar.X.f()), Integer.valueOf(grVar.W.f()));
                                    }
                                    SpannableStringBuilder L2 = gl.L2(a0, pqb.v0(pqb.xj, kqbVar2), new ax0(nx0Var2, (byte) 3));
                                    kv2 kv2Var = new kv2(nx0Var2, context, (byte) 8);
                                    int t = gl.t(L2, "@BotFather");
                                    if (t >= 0) {
                                        L2.setSpan(new r1((Object) kqbVar2, (Runnable) kv2Var, (byte) 6), t, t + 10, 33);
                                    }
                                    w21 I = e31Var.I(2131624012, M0, L2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = tL_error.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new e31(nx0Var2.F, kqbVar2).I(2131624012, sc6.M0(2131751692, null), sc6.a0(null, null, 2131751693, sc6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.User user3 = user;
                                        if (!TextUtils.isEmpty(cec.p(user3))) {
                                            r2 = "@" + cec.p(user3);
                                        } else {
                                            r2 = cec.r(user3);
                                        }
                                        new e31(nx0Var2.F, kqbVar2).Q(2131624012, 36, gl.M2(pqb.v0(pqb.xj, kqbVar2), sc6.a0(null, null, 2131751687, r2))).j();
                                    } else {
                                        km8.u(nx0Var2.F, kqbVar2, tL_error, false);
                                    }
                                }
                                gl.u1(nx0Var2.getCurrentFocus());
                            }
                        }
                    }
                }, 1024);
            }
        }
    }
}
