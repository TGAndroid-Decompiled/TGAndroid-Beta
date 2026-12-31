package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
public final class x03 implements Runnable {
    public final int H;
    public final w03 I;
    public final sy0 J;
    public final boolean[] a;
    public final int[] b;
    public final jt6 c;
    public final String[] d;
    public final k61 e;
    public final zv3 f;
    public final TreeSet h;
    public final ov2 n;
    public final hse r;
    public final wue s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public x03(boolean[] zArr, int[] iArr, jt6 jt6Var, String[] strArr, k61 k61Var, zv3 zv3Var, TreeSet treeSet, ov2 ov2Var, hse hseVar, wue wueVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, w03 w03Var, sy0 sy0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = jt6Var;
        this.d = strArr;
        this.e = k61Var;
        this.f = zv3Var;
        this.h = treeSet;
        this.n = ov2Var;
        this.r = hseVar;
        this.s = wueVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.H = i;
        this.I = w03Var;
        this.J = sy0Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final k61 k61Var = this.e;
            k61Var.setLoading(false);
            k61Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder t = of4.t(charSequence);
            String str = "bot";
            boolean a = b13.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            t.append((a || b13.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = t.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final ov2 ov2Var = this.n;
            if (isEmpty) {
                ov2Var.run();
                return;
            }
            int length = sb.length();
            final hse hseVar = this.r;
            final wue wueVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                hseVar.setText(rf6.M0(2131743079, null));
                bwe.X(hseVar.getTextView(), ave.v6, wueVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.H;
                final w03 w03Var = this.I;
                final sy0 sy0Var = this.J;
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
                                ?? tLMethod = new TLMethod();
                                final String str2 = sb;
                                tLMethod.username = str2;
                                final int i6 = i3;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                                mc mcVar = new mc((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final k61 k61Var2 = k61Var;
                                final ov2 ov2Var2 = ov2Var;
                                final TreeSet treeSet2 = treeSet;
                                final w03 w03Var2 = w03Var;
                                final wue wueVar2 = wueVar;
                                final hse hseVar2 = hseVar;
                                final sy0 sy0Var2 = sy0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(tLMethod, mcVar, new rjf() {
                                    @Override
                                    public final void a(Object obj, Object obj2) {
                                        String str3;
                                        CharSequence M0;
                                        TLEnumObject tLEnumObject = (TLEnumObject) obj;
                                        jxb jxbVar = (jxb) obj2;
                                        if (!zArr2[0]) {
                                            if (i5 == iArr3[0]) {
                                                iArr4[0] = -1;
                                                boolean d = loa.d(flb.boolTrue, tLEnumObject);
                                                String str4 = str2;
                                                k61 k61Var3 = k61Var2;
                                                if (d) {
                                                    strArr2[0] = str4;
                                                    k61Var3.setEnabled(true);
                                                    ov2Var2.run();
                                                    return;
                                                }
                                                if (jxbVar == null) {
                                                    str3 = "USERNAME_OCCUPIED";
                                                } else {
                                                    str3 = jxbVar.text;
                                                }
                                                String str5 = str3;
                                                int i7 = i6;
                                                TreeSet treeSet3 = treeSet2;
                                                w03 w03Var3 = w03Var2;
                                                wue wueVar3 = wueVar2;
                                                CharSequence d2 = b13.d(i7, str4, treeSet3, str5, w03Var3, wueVar3);
                                                if (d2 != null) {
                                                    M0 = d2;
                                                } else {
                                                    M0 = rf6.M0(2131751650, null);
                                                }
                                                hse hseVar3 = hseVar2;
                                                hseVar3.setText(M0);
                                                bwe.X(hseVar3.getTextView(), ave.k7, wueVar3);
                                                if (d2 == null && jxbVar != null) {
                                                    k61Var3.setEnabled(true);
                                                    qp8.v(sy0Var2.H, wueVar3, jxbVar, false);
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
                pm.i3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743067;
            } else {
                i = 2131743068;
            }
            hseVar.setText(rf6.M0(i, null));
            bwe.X(hseVar.getTextView(), ave.k7, wueVar);
        }
    }
}
