package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
public final class wh implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public wh(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }

    @Override
    public final void onClick(View view) {
        Activity X;
        byte b = this.a;
        long j = this.c;
        Object obj = this.d;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((bf[]) obj2)[0].dismiss();
                ((bg3) obj).run(-j);
                return;
            case 1:
                ((bf[]) obj2)[0].dismiss();
                ((bg3) obj).run(-j);
                return;
            case 2:
                final u92 u92Var = (u92) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final bf bfVar = new bf(3, null, u92Var.getParentActivity());
                    bfVar.r(400L);
                    zArr[0] = true;
                    final boolean z = !u92Var.R.d();
                    if (u92Var.R.getCheckBox().J == null) {
                        u92Var.R.setChecked(z);
                    }
                    e17 I0 = u92Var.getMessagesController().I0();
                    final long j2 = this.c;
                    I0.j(j2, new yjf() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            osd osdVar = (osd) obj3;
                            u92 u92Var2 = u92.this;
                            iqb iqbVar = u92Var2.B0;
                            int i2 = iqbVar.level;
                            int i3 = osdVar.level;
                            if (i2 != i3) {
                                iqbVar.level = i3;
                                u92Var2.getMessagesController().f4(false, u92Var2.B0);
                            }
                            Switch checkBox = u92Var2.R.getCheckBox();
                            if (osdVar.level < u92Var2.getMessagesController().r4.m2.f()) {
                                i = 2131232544;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            bf bfVar2 = bfVar;
                            if (z2 && osdVar.level < u92Var2.getMessagesController().r4.m2.f()) {
                                u92Var2.R.setChecked(false);
                                zArr2[0] = false;
                                e17 I02 = u92Var2.getMessagesController().I0();
                                long j3 = j2;
                                I02.G(j3, osdVar, new sbf(u92Var2, bfVar2, osdVar, j3, (byte) 1));
                                return;
                            }
                            ?? tLMethod = new TLMethod();
                            u92Var2.getMessagesController();
                            tLMethod.channel = gg7.k1(u92Var2.B0);
                            tLMethod.enabled = z2;
                            u92Var2.R.setChecked(z2);
                            zArr2[0] = false;
                            bfVar2.dismiss();
                            u92Var2.getConnectionsManager().sendRequest(tLMethod, new x91(u92Var2, z2, (byte) 2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                jl3 jl3Var = (jl3) obj2;
                boolean hasUnread = ((hh3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    jl3Var.G4(j3);
                } else {
                    jl3Var.getMessagesController().v3(j3, null, 0L);
                }
                jl3Var.finishPreviewFragment();
                return;
            case 4:
                zw5 zw5Var = (zw5) obj2;
                Context context = (Context) obj;
                bm6 bm6Var = zw5Var.Y1;
                if ((zw5Var.f2 != null || !bm6Var.i()) && (X = pm.X(context)) != null) {
                    if (zw5Var.f2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < bm6Var.m(); i++) {
                            arrayList.add(Long.valueOf(bm6Var.j(i)));
                        }
                        rw3 rw3Var = (rw3) zw5Var.f2.b;
                        ArrayList arrayList2 = rw3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        rw3Var.l0();
                        qw3 qw3Var = rw3Var.f;
                        if (qw3Var != null) {
                            qw3Var.a();
                        }
                        zw5Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                    String G = rf6.G(bm6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    bf bfVar2 = alertDialog$Builder.a;
                    bfVar2.V = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < bm6Var.m(); i2++) {
                        s8d b2 = gg7.w1(zw5Var.a).b2(Long.valueOf(bm6Var.j(i2)));
                        if (b2 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(uv2.m(0, b2.first_name, b2.last_name));
                            sb.append("**");
                        }
                    }
                    iqb O0 = gg7.w1(zw5Var.a).O0(Long.valueOf(j));
                    if (bm6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.X2(rf6.G(bm6Var.m(), "AddManyMembersAlertNamesText", O0.title)));
                        String format = String.format("%d", Integer.valueOf(bm6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new xef(pm.o()), indexOf, format.length() + indexOf, 33);
                        }
                        bfVar2.X = spannableStringBuilder;
                    } else {
                        bfVar2.X = pm.X2(rf6.a0("AddMembersAlertNamesText", null, 2131754392, sb, O0.title));
                    }
                    alertDialog$Builder.j(rf6.M0(2131754479, null), new dz4(zw5Var, (byte) 18));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                    alertDialog$Builder.o();
                    return;
                }
                return;
            case 5:
                m mVar = (m) obj2;
                long longValue = ((Long) ((TextView) obj).getTag()).longValue();
                Long l = mVar.L0;
                if (l != null && longValue == l.longValue()) {
                    mVar.q0 = true;
                    mVar.f[0].setText("");
                    mVar.q0 = false;
                    mVar.L0 = 0L;
                    mVar.Z0();
                } else {
                    mVar.f[0].setText(rf6.D0().q(this.c, false, true, true, mVar.G0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = mVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                zxa zxaVar = (zxa) obj2;
                String str = (String) obj;
                e R = LaunchActivity.R();
                if (R != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    uh9 uh9Var = new uh9(zxaVar.R1, str, this.c, zxaVar.K0);
                    uh9Var.f = new uua(zxaVar, (byte) 1);
                    R.showAsSheet(uh9Var, obj3);
                    return;
                }
                return;
        }
    }
}
