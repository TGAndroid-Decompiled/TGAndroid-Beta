package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class z03 implements Runnable {
    public final int E;
    public final zd F;
    public final nx0 G;
    public final boolean[] a;
    public final int[] b;
    public final nr6 c;
    public final String[] d;
    public final d51 e;
    public final nu3 f;
    public final TreeSet h;
    public final nv2 n;
    public final fpb r;
    public final trb s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public z03(boolean[] zArr, int[] iArr, nr6 nr6Var, String[] strArr, d51 d51Var, nu3 nu3Var, TreeSet treeSet, nv2 nv2Var, fpb fpbVar, trb trbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, zd zdVar, nx0 nx0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = nr6Var;
        this.d = strArr;
        this.e = d51Var;
        this.f = nu3Var;
        this.h = treeSet;
        this.n = nv2Var;
        this.r = fpbVar;
        this.s = trbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = zdVar;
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
            StringBuilder s = se4.s(charSequence);
            String str = "bot";
            boolean a = d13.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            s.append((a || d13.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = s.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final nv2 nv2Var = this.n;
            if (isEmpty) {
                nv2Var.run();
                return;
            }
            int length = sb.length();
            final fpb fpbVar = this.r;
            final trb trbVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                fpbVar.setText(xd6.M0(2131743313, null));
                vsb.X(fpbVar.getTextView(), xrb.B6, trbVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.E;
                final zd zdVar = this.F;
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
                                ic icVar = new ic((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final d51 d51Var2 = d51Var;
                                final nv2 nv2Var2 = nv2Var;
                                final TreeSet treeSet2 = treeSet;
                                final zd zdVar2 = zdVar;
                                final trb trbVar2 = trbVar;
                                final fpb fpbVar2 = fpbVar;
                                final nx0 nx0Var2 = nx0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(checkusername, icVar, new ggc() {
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
                                                    nv2Var2.run();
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
                                                zd zdVar3 = zdVar2;
                                                trb trbVar3 = trbVar2;
                                                CharSequence d = d13.d(i7, str4, treeSet3, str5, zdVar3, trbVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = xd6.M0(2131751684, null);
                                                }
                                                fpb fpbVar3 = fpbVar2;
                                                fpbVar3.setText(M0);
                                                vsb.X(fpbVar3.getTextView(), xrb.q7, trbVar3);
                                                if (d == null && tL_error != null) {
                                                    d51Var3.setEnabled(true);
                                                    tn8.u(nx0Var2.F, trbVar3, tL_error, false);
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
                hl.e3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743301;
            } else {
                i = 2131743302;
            }
            fpbVar.setText(xd6.M0(i, null));
            vsb.X(fpbVar.getTextView(), xrb.q7, trbVar);
        }
    }
}
