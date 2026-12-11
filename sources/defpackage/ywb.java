package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
public final class ywb extends f {
    public final byte s3 = 1;
    public final Object t3;

    public ywb(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.t3 = f0Var;
    }

    @Override
    public final void J1(iwb iwbVar) {
        boolean z;
        String M0;
        String str;
        String str2;
        CharSequence[] charSequenceArr;
        boolean z2;
        int[] iArr;
        switch (this.s3) {
            case 0:
                f0 f0Var = ((f0) this.t3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((iwbVar.G == null || iwbVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (iwbVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, jh6.M0(2131750817, "ExportTheme")};
                            iArr = new int[]{0, 2131232375};
                            z2 = false;
                        } else {
                            TLRPC.TL_theme tL_theme = iwbVar.G;
                            if (tL_theme != null && tL_theme.isDefault) {
                                z = false;
                            } else {
                                z = true;
                            }
                            String M02 = jh6.M0(2131745109, "ShareFile");
                            String M03 = jh6.M0(2131750817, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = iwbVar.G;
                            if (tL_theme2 != null && (tL_theme2.isDefault || !tL_theme2.creator)) {
                                M0 = null;
                            } else {
                                M0 = jh6.M0(2131751294, "Edit");
                            }
                            TLRPC.TL_theme tL_theme3 = iwbVar.G;
                            if (tL_theme3 != null && tL_theme3.creator) {
                                str = jh6.M0(2131743717, "ThemeSetUrl");
                            } else {
                                str = null;
                            }
                            if (z) {
                                str2 = jh6.M0(2131751557, "Delete");
                            } else {
                                str2 = null;
                            }
                            boolean z3 = z;
                            charSequenceArr = new CharSequence[]{M02, M03, M0, str, str2};
                            z2 = z3;
                            iArr = new int[]{2131232373, 2131232375, 2131232126, 2131232213, 2131232118};
                        }
                        hi hiVar = new hi(f0Var, iwbVar, (byte) 14);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.Q = charSequenceArr;
                        ceVar.R = iArr;
                        ceVar.N = hiVar;
                        themeActivity.showDialog(ceVar);
                        if (z2) {
                            ceVar.m(ceVar.L0.size() - 1, jwb.x0(null, jwb.q7, false), jwb.x0(null, jwb.p7, false));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void K1() {
        byte b = this.s3;
        Object obj = this.t3;
        switch (b) {
            case 0:
                ((f0) obj).e.G0(false);
                return;
            default:
                ((vy0) ((xhd) obj).a).w0.run();
                return;
        }
    }

    public ywb(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, xhd xhdVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.t3 = xhdVar;
    }
}
