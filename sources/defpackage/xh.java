package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class xh implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public xh(Object obj, Object obj2, long j, byte b) {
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
                ((df[]) obj2)[0].dismiss();
                ((nk3) obj).run(-j);
                return;
            case 1:
                ((df[]) obj2)[0].dismiss();
                ((nk3) obj).run(-j);
                return;
            case 2:
                final cd2 cd2Var = (cd2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final df dfVar = new df(3, null, cd2Var.getParentActivity());
                    dfVar.r(400L);
                    zArr[0] = true;
                    final boolean z = !cd2Var.R.d();
                    if (cd2Var.R.getCheckBox().J == null) {
                        cd2Var.R.setChecked(z);
                    }
                    vj1 I0 = cd2Var.getMessagesController().I0();
                    final long j2 = this.c;
                    I0.a(j2, new qhe() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            opc opcVar = (opc) obj3;
                            cd2 cd2Var2 = cd2.this;
                            TLRPC.Chat chat = cd2Var2.B0;
                            int i2 = chat.level;
                            int i3 = opcVar.level;
                            if (i2 != i3) {
                                chat.level = i3;
                                cd2Var2.getMessagesController().h4(cd2Var2.B0, false);
                            }
                            Switch checkBox = cd2Var2.R.getCheckBox();
                            if (opcVar.level < cd2Var2.getMessagesController().r4.l2.f()) {
                                i = 2131232544;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            df dfVar2 = dfVar;
                            if (z2 && opcVar.level < cd2Var2.getMessagesController().r4.l2.f()) {
                                cd2Var2.R.setChecked(false);
                                zArr2[0] = false;
                                vj1 I02 = cd2Var2.getMessagesController().I0();
                                long j3 = j2;
                                I02.b(j3, opcVar, new b9e(cd2Var2, dfVar2, opcVar, j3, (byte) 1));
                                return;
                            }
                            ?? tLMethod = new TLMethod();
                            cd2Var2.getMessagesController();
                            tLMethod.channel = kq7.k1(cd2Var2.B0);
                            tLMethod.enabled = z2;
                            cd2Var2.R.setChecked(z2);
                            zArr2[0] = false;
                            dfVar2.dismiss();
                            cd2Var2.getConnectionsManager().sendRequest(tLMethod, new pb1((byte) 2, cd2Var2, z2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                zp3 zp3Var = (zp3) obj2;
                boolean hasUnread = ((vl3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    zp3Var.G4(j3);
                } else {
                    zp3Var.getMessagesController().x3(j3, null, 0L);
                }
                zp3Var.finishPreviewFragment();
                return;
            case 4:
                c66 c66Var = (c66) obj2;
                Context context = (Context) obj;
                fv6 fv6Var = c66Var.Y1;
                if ((c66Var.f2 != null || !fv6Var.i()) && (X = an.X(context)) != null) {
                    if (c66Var.f2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < fv6Var.m(); i++) {
                            arrayList.add(Long.valueOf(fv6Var.j(i)));
                        }
                        j14 j14Var = (j14) c66Var.f2.b;
                        ArrayList arrayList2 = j14Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        j14Var.m0();
                        i14 i14Var = j14Var.f;
                        if (i14Var != null) {
                            i14Var.a();
                        }
                        c66Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                    String G = qo6.G(fv6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    df dfVar2 = alertDialog$Builder.a;
                    dfVar2.V = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < fv6Var.m(); i2++) {
                        TLRPC.User b2 = kq7.w1(c66Var.a).b2(Long.valueOf(fv6Var.j(i2)));
                        if (b2 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(b03.m(0, b2.first_name, b2.last_name));
                            sb.append("**");
                        }
                    }
                    TLRPC.Chat O0 = kq7.w1(c66Var.a).O0(Long.valueOf(j));
                    if (fv6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(an.X2(qo6.G(fv6Var.m(), "AddManyMembersAlertNamesText", O0.title)));
                        String format = String.format("%d", Integer.valueOf(fv6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new ice(an.o()), indexOf, format.length() + indexOf, 33);
                        }
                        dfVar2.X = spannableStringBuilder;
                    } else {
                        dfVar2.X = an.X2(qo6.a0("AddMembersAlertNamesText", null, 2131754392, sb, O0.title));
                    }
                    alertDialog$Builder.j(qo6.M0(2131754479, null), new t55(c66Var, (byte) 18));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                    alertDialog$Builder.o();
                    return;
                }
                return;
            case 5:
                p pVar = (p) obj2;
                long longValue = ((Long) ((TextView) obj).getTag()).longValue();
                Long l = pVar.L0;
                if (l != null && longValue == l.longValue()) {
                    pVar.q0 = true;
                    pVar.f[0].setText("");
                    pVar.q0 = false;
                    pVar.L0 = 0L;
                    pVar.Z0();
                } else {
                    pVar.f[0].setText(qo6.D0().q(this.c, false, true, true, pVar.G0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                geb gebVar = (geb) obj2;
                String str = (String) obj;
                e R = LaunchActivity.R();
                if (R != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    uu9 uu9Var = new uu9(gebVar.R1, str, this.c, gebVar.K0);
                    uu9Var.f = new pab(gebVar, (byte) 1);
                    R.showAsSheet(uu9Var, obj3);
                    return;
                }
                return;
        }
    }
}
