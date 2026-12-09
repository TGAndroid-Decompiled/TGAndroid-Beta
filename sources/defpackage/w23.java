package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class w23 implements Runnable {
    public final int E;
    public final v23 F;
    public final vy0 G;
    public final boolean[] a;
    public final int[] b;
    public final av6 c;
    public final String[] d;
    public final l61 e;
    public final lw3 f;
    public final TreeSet h;
    public final nx2 n;
    public final wtb r;
    public final iwb s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public w23(boolean[] zArr, int[] iArr, av6 av6Var, String[] strArr, l61 l61Var, lw3 lw3Var, TreeSet treeSet, nx2 nx2Var, wtb wtbVar, iwb iwbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, v23 v23Var, vy0 vy0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = av6Var;
        this.d = strArr;
        this.e = l61Var;
        this.f = lw3Var;
        this.h = treeSet;
        this.n = nx2Var;
        this.r = wtbVar;
        this.s = iwbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = v23Var;
        this.G = vy0Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final l61 l61Var = this.e;
            l61Var.setLoading(false);
            l61Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder r = bh4.r(charSequence);
            String str = "bot";
            boolean a = a33.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            r.append((a || a33.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = r.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final nx2 nx2Var = this.n;
            if (isEmpty) {
                nx2Var.run();
                return;
            }
            int length = sb.length();
            final wtb wtbVar = this.r;
            final iwb iwbVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                wtbVar.setText(kh6.M0(2131743254, null));
                lxb.X(wtbVar.getTextView(), nwb.B6, iwbVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.E;
                final v23 v23Var = this.F;
                final vy0 vy0Var = this.G;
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
                                tc tcVar = new tc((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final l61 l61Var2 = l61Var;
                                final nx2 nx2Var2 = nx2Var;
                                final TreeSet treeSet2 = treeSet;
                                final v23 v23Var2 = v23Var;
                                final iwb iwbVar2 = iwbVar;
                                final wtb wtbVar2 = wtbVar;
                                final vy0 vy0Var2 = vy0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(checkusername, tcVar, new zkc() {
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
                                                l61 l61Var3 = l61Var2;
                                                if (z) {
                                                    strArr2[0] = str4;
                                                    l61Var3.setEnabled(true);
                                                    nx2Var2.run();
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
                                                v23 v23Var3 = v23Var2;
                                                iwb iwbVar3 = iwbVar2;
                                                CharSequence d = a33.d(i7, str4, treeSet3, str5, v23Var3, iwbVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = kh6.M0(2131751685, null);
                                                }
                                                wtb wtbVar3 = wtbVar2;
                                                wtbVar3.setText(M0);
                                                lxb.X(wtbVar3.getTextView(), nwb.q7, iwbVar3);
                                                if (d == null && tL_error != null) {
                                                    l61Var3.setEnabled(true);
                                                    js8.u(vy0Var2.E, iwbVar3, tL_error, false);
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
                bm.g3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743242;
            } else {
                i = 2131743243;
            }
            wtbVar.setText(kh6.M0(i, null));
            lxb.X(wtbVar.getTextView(), nwb.q7, iwbVar);
        }
    }
}
