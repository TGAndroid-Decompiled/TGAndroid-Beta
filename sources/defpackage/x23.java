package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class x23 implements Runnable {
    public final boolean[] E;
    public final glc F;
    public final vy0 G;
    public final v23 H;
    public final iwb I;
    public final wtb J;
    public final Context K;
    public final boolean[] a;
    public final int[] b;
    public final lw3 c;
    public final TreeSet d;
    public final String[] e;
    public final w23 f;
    public final lw3 h;
    public final int[] n;
    public final av6 r;
    public final l61 s;
    public final boolean w;
    public final int x;
    public final TLRPC.User y;

    public x23(boolean[] zArr, int[] iArr, lw3 lw3Var, TreeSet treeSet, String[] strArr, w23 w23Var, lw3 lw3Var2, int[] iArr2, av6 av6Var, l61 l61Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, glc glcVar, vy0 vy0Var, v23 v23Var, iwb iwbVar, wtb wtbVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = lw3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = w23Var;
        this.h = lw3Var2;
        this.n = iArr2;
        this.r = av6Var;
        this.s = l61Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.E = zArr2;
        this.F = glcVar;
        this.G = vy0Var;
        this.H = v23Var;
        this.I = iwbVar;
        this.J = wtbVar;
        this.K = context;
    }

    @Override
    public final void run() {
        final lw3 lw3Var = this.h;
        kw3 kw3Var = lw3Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final lw3 lw3Var2 = this.c;
                String charSequence = lw3Var2.getText().toString();
                StringBuilder r = bh4.r(charSequence);
                String str = "bot";
                boolean a = a33.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                r.append((a || a33.c(charSequence, treeSet) != null) ? "" : "");
                String sb = r.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = kw3Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    bm.D3(i, lw3Var, null);
                    return;
                }
                this.r.run();
                final l61 l61Var = this.s;
                l61Var.setLoading(true);
                l61Var.setEnabled(false);
                kw3Var.setEnabled(false);
                lw3Var2.d.setEnabled(false);
                final TL_bots.createBot createbot = new TL_bots.createBot();
                createbot.via_deeplink = this.w;
                createbot.username = strArr[0];
                createbot.name = trim;
                final int i2 = this.x;
                xi7 s1 = xi7.s1(i2);
                final TLRPC.User user = this.y;
                createbot.manager_id = s1.q1(user);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                tc tcVar = new tc((byte) 0);
                final boolean[] zArr2 = this.E;
                final glc glcVar = this.F;
                final vy0 vy0Var = this.G;
                final v23 v23Var = this.H;
                final iwb iwbVar = this.I;
                final wtb wtbVar = this.J;
                final Context context = this.K;
                iArr[0] = connectionsManager.sendRequestTyped(createbot, tcVar, new zkc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String r2;
                        String a0;
                        TLRPC.User user2 = (TLRPC.User) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        if (!zArr[0]) {
                            iArr[0] = -1;
                            l61 l61Var2 = l61Var;
                            l61Var2.setLoading(false);
                            l61Var2.setEnabled(true);
                            lw3Var.d.setEnabled(true);
                            lw3Var2.d.setEnabled(true);
                            int i3 = i2;
                            vy0 vy0Var2 = vy0Var;
                            if (user2 != null) {
                                zArr2[0] = true;
                                xi7.s1(i3).j4(user2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(user2);
                                ml7.a0(i3).o1(arrayList, null, false, false);
                                glcVar.a(user2);
                                vy0Var2.dismiss();
                            } else if (tL_error != null) {
                                String str2 = createbot.username;
                                String str3 = tL_error.text;
                                TreeSet treeSet2 = treeSet;
                                v23 v23Var2 = v23Var;
                                iwb iwbVar2 = iwbVar;
                                CharSequence d = a33.d(i3, str2, treeSet2, str3, v23Var2, iwbVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    l61Var2.setEnabled(false);
                                    wtb wtbVar2 = wtbVar;
                                    wtbVar2.setText(d);
                                    lxb.X(wtbVar2.getTextView(), nwb.q7, iwbVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    bm.D3(i4, wtbVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                                    fs fsVar = xi7.s1(i3).n4;
                                    boolean p = njc.h(i3).p();
                                    m41 m41Var = new m41(vy0Var2.E, iwbVar2);
                                    String M0 = kh6.M0(2131751693, null);
                                    if (p) {
                                        a0 = kh6.a0(null, null, 2131751696, Integer.valueOf(fsVar.Z.f()));
                                    } else {
                                        a0 = kh6.a0(null, null, 2131751695, Integer.valueOf(fsVar.Z.f()), Integer.valueOf(fsVar.Y.f()));
                                    }
                                    SpannableStringBuilder N2 = bm.N2(a0, nwb.w0(nwb.vj, iwbVar2), new iy0(vy0Var2, (byte) 3));
                                    ix2 ix2Var = new ix2(vy0Var2, context, (byte) 8);
                                    int t = bm.t(N2, "@BotFather");
                                    if (t >= 0) {
                                        N2.setSpan(new r1((Object) iwbVar2, (Runnable) ix2Var, (byte) 6), t, t + 10, 33);
                                    }
                                    e41 I = m41Var.I(2131624012, M0, N2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = tL_error.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new m41(vy0Var2.E, iwbVar2).I(2131624012, kh6.M0(2131751693, null), kh6.a0(null, null, 2131751694, kh6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.User user3 = user;
                                        if (!TextUtils.isEmpty(bkc.p(user3))) {
                                            r2 = "@" + bkc.p(user3);
                                        } else {
                                            r2 = bkc.r(user3);
                                        }
                                        new m41(vy0Var2.E, iwbVar2).Q(2131624012, 36, bm.O2(nwb.w0(nwb.vj, iwbVar2), kh6.a0(null, null, 2131751688, r2))).j();
                                    } else {
                                        js8.u(vy0Var2.E, iwbVar2, tL_error, false);
                                    }
                                }
                                bm.w1(vy0Var2.getCurrentFocus());
                            }
                        }
                    }
                }, 1024);
            }
        }
    }
}
