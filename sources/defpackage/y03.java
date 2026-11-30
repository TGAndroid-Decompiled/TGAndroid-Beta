package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class y03 implements Runnable {
    public final int E;
    public final yd F;
    public final nx0 G;
    public final boolean[] a;
    public final int[] b;
    public final kq6 c;
    public final String[] d;
    public final d51 e;
    public final ju3 f;
    public final TreeSet h;
    public final lv2 n;
    public final xnb r;
    public final kqb s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public y03(boolean[] zArr, int[] iArr, kq6 kq6Var, String[] strArr, d51 d51Var, ju3 ju3Var, TreeSet treeSet, lv2 lv2Var, xnb xnbVar, kqb kqbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, yd ydVar, nx0 nx0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = kq6Var;
        this.d = strArr;
        this.e = d51Var;
        this.f = ju3Var;
        this.h = treeSet;
        this.n = lv2Var;
        this.r = xnbVar;
        this.s = kqbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = ydVar;
        this.G = nx0Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final d51 d51Var = this.e;
            d51Var.setLoading(false);
            d51Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder r = me4.r(charSequence);
            String str = "bot";
            boolean a = c13.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            r.append((a || c13.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = r.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final lv2 lv2Var = this.n;
            if (isEmpty) {
                lv2Var.run();
                return;
            }
            int length = sb.length();
            final xnb xnbVar = this.r;
            final kqb kqbVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                xnbVar.setText(sc6.M0(2131743313, null));
                nrb.X(xnbVar.getTextView(), pqb.B6, kqbVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.E;
                final yd ydVar = this.F;
                final nx0 nx0Var = this.G;
                Runnable runnable = new Runnable() {
                    @Override
                    public final void run() {
                        runnableArr[0] = null;
                        final boolean[] zArr2 = zArr;
                        if (!zArr2[0]) {
                            final int[] iArr3 = iArr;
                            int i4 = iArr3[0];
                            final int i5 = i2;
                            if (i5 == i4) {
                                TL_bots.checkUsername checkusername = new TL_bots.checkUsername();
                                final String str2 = sb;
                                checkusername.username = str2;
                                final int i6 = i3;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                                hc hcVar = new hc((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final d51 d51Var2 = d51Var;
                                final lv2 lv2Var2 = lv2Var;
                                final TreeSet treeSet2 = treeSet;
                                final yd ydVar2 = ydVar;
                                final kqb kqbVar2 = kqbVar;
                                final xnb xnbVar2 = xnbVar;
                                final nx0 nx0Var2 = nx0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(checkusername, hcVar, new zec() {
                                    @Override
                                    public final void a(Object obj, Object obj2) {
                                        String str3;
                                        CharSequence M0;
                                        TLRPC.Bool bool = (TLRPC.Bool) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (!zArr2[0]) {
                                            if (i5 == iArr3[0]) {
                                                iArr4[0] = -1;
                                                boolean z = bool instanceof TLRPC.TL_boolTrue;
                                                String str4 = str2;
                                                d51 d51Var3 = d51Var2;
                                                if (z) {
                                                    strArr2[0] = str4;
                                                    d51Var3.setEnabled(true);
                                                    lv2Var2.run();
                                                    return;
                                                }
                                                if (tL_error == null) {
                                                    str3 = "USERNAME_OCCUPIED";
                                                } else {
                                                    str3 = tL_error.text;
                                                }
                                                String str5 = str3;
                                                int i7 = i6;
                                                TreeSet treeSet3 = treeSet2;
                                                yd ydVar3 = ydVar2;
                                                kqb kqbVar3 = kqbVar2;
                                                CharSequence d = c13.d(i7, str4, treeSet3, str5, ydVar3, kqbVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = sc6.M0(2131751684, null);
                                                }
                                                xnb xnbVar3 = xnbVar2;
                                                xnbVar3.setText(M0);
                                                nrb.X(xnbVar3.getTextView(), pqb.q7, kqbVar3);
                                                if (d == null && tL_error != null) {
                                                    d51Var3.setEnabled(true);
                                                    km8.u(nx0Var2.F, kqbVar3, tL_error, false);
                                                }
                                            }
                                        }
                                    }
                                });
                            }
                        }
                    }
                };
                runnableArr[0] = runnable;
                gl.e3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743301;
            } else {
                i = 2131743302;
            }
            xnbVar.setText(sc6.M0(i, null));
            nrb.X(xnbVar.getTextView(), pqb.q7, kqbVar);
        }
    }
}
