package defpackage;

import android.text.SpannableStringBuilder;
import org.telegram.messenger.camera.CameraController;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public abstract class xh0 extends ns4 {
    public int P = -1;

    public final boolean w(int i, String[] strArr, int[] iArr) {
        boolean z;
        String M0;
        if (iArr == null) {
            iArr = new int[0];
        }
        if (strArr == null) {
            strArr = new String[0];
        }
        if (iArr.length > 0 && iArr[0] == 0) {
            z = true;
        } else {
            z = false;
        }
        if (i == 104) {
            if (z) {
                td5 td5Var = td5.o5;
                if (td5Var != null) {
                    td5Var.n1.callOnClick();
                    return true;
                }
            } else {
                y(2131624120, fg6.M0(2131742879, null));
                return true;
            }
        } else if (i != 4 && i != 151) {
            if (i == 5) {
                if (!z) {
                    y(2131624121, fg6.M0(2131746981, null));
                    return false;
                }
                nx2.r(this.P).l();
                return true;
            } else if (i != 3 && i != 150) {
                if (i != 18 && i != 19 && i != 20 && i != 22) {
                    int i2 = yt7.B4;
                    int i3 = yt7.A4;
                    if (i == 2) {
                        yt7 e = yt7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e.k(i2, new Object[0]);
                        return true;
                    } else if (i == 211) {
                        yt7 e2 = yt7.e();
                        if (z) {
                            i2 = i3;
                        }
                        e2.k(i2, 1);
                        return true;
                    }
                } else if (!z) {
                    y(2131624120, fg6.M0(2131746983, null));
                }
            } else {
                int min = Math.min(strArr.length, iArr.length);
                boolean z2 = true;
                boolean z3 = true;
                for (int i4 = 0; i4 < min; i4++) {
                    if ("android.permission.RECORD_AUDIO".equals(strArr[i4])) {
                        if (iArr[i4] == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else if ("android.permission.CAMERA".equals(strArr[i4])) {
                        if (iArr[i4] == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    }
                }
                if (i == 150 && (!z2 || !z3)) {
                    y(2131624120, fg6.M0(2131746984, null));
                    return true;
                } else if (!z2) {
                    y(2131624124, fg6.M0(2131746986, null));
                    return true;
                } else if (!z3) {
                    y(2131624120, fg6.M0(2131746983, null));
                    return true;
                } else {
                    if (fma.u0) {
                        CameraController.getInstance().initCamera(null);
                    }
                    return false;
                }
            }
        } else if (!z) {
            if (i == 151) {
                M0 = fg6.M0(2131746976, null);
            } else {
                M0 = fg6.M0(2131746974, null);
            }
            y(2131624122, M0);
            return true;
        } else {
            rr5.z().e(null);
            return true;
        }
        return true;
    }

    public final wd x(int i, String str) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this);
        int i2 = svb.L5;
        alertDialog$Builder.l(i, 72, svb.x0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        SpannableStringBuilder U2 = ul.U2(str);
        wd wdVar = alertDialog$Builder.a;
        wdVar.U = U2;
        alertDialog$Builder.j(fg6.M0(2131746975, null), new wh0(this, (byte) 0));
        alertDialog$Builder.g(fg6.M0(2131751730, null), null);
        return wdVar;
    }

    public final void y(int i, String str) {
        x(i, str).show();
    }
}
