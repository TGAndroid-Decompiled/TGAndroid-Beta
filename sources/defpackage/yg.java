package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class yg implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public yg(Object obj, Object obj2, long j, byte b) {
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
                ((ee[]) obj2)[0].dismiss();
                ((rj3) obj).run(-j);
                return;
            case 1:
                ((ee[]) obj2)[0].dismiss();
                ((rj3) obj).run(-j);
                return;
            case 2:
                final ic2 ic2Var = (ic2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final ee eeVar = new ee(3, null, ic2Var.getParentActivity());
                    eeVar.r(400L);
                    zArr[0] = true;
                    final boolean z = !ic2Var.Q.d();
                    if (ic2Var.Q.getCheckBox().J == null) {
                        ic2Var.Q.setChecked(z);
                    }
                    dj1 G0 = ic2Var.getMessagesController().G0();
                    final long j2 = this.c;
                    G0.a(j2, new yvc() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj3;
                            ic2 ic2Var2 = ic2.this;
                            TLRPC.Chat chat = ic2Var2.A0;
                            int i2 = chat.level;
                            int i3 = tL_premium_boostsStatus.level;
                            if (i2 != i3) {
                                chat.level = i3;
                                ic2Var2.getMessagesController().b4(ic2Var2.A0, false);
                            }
                            Switch checkBox = ic2Var2.Q.getCheckBox();
                            if (tL_premium_boostsStatus.level < ic2Var2.getMessagesController().q4.e2.f()) {
                                i = 2131232543;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            ee eeVar2 = eeVar;
                            if (z2 && tL_premium_boostsStatus.level < ic2Var2.getMessagesController().q4.e2.f()) {
                                ic2Var2.Q.setChecked(false);
                                zArr2[0] = false;
                                dj1 G02 = ic2Var2.getMessagesController().G0();
                                long j3 = j2;
                                G02.b(j3, tL_premium_boostsStatus, new rnc(ic2Var2, eeVar2, tL_premium_boostsStatus, j3, (byte) 1));
                                return;
                            }
                            TLRPC.TL_channels_toggleAutotranslation tL_channels_toggleAutotranslation = new TLRPC.TL_channels_toggleAutotranslation();
                            ic2Var2.getMessagesController();
                            tL_channels_toggleAutotranslation.channel = ep7.i1(ic2Var2.A0);
                            tL_channels_toggleAutotranslation.enabled = z2;
                            ic2Var2.Q.setChecked(z2);
                            zArr2[0] = false;
                            eeVar2.dismiss();
                            ic2Var2.getConnectionsManager().sendRequest(tL_channels_toggleAutotranslation, new wa1((byte) 2, ic2Var2, z2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                bp3 bp3Var = (bp3) obj2;
                boolean hasUnread = ((yk3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    bp3Var.G4(j3);
                } else {
                    bp3Var.getMessagesController().s3(j3, null, 0L);
                }
                bp3Var.finishPreviewFragment();
                return;
            case 4:
                c56 c56Var = (c56) obj2;
                Context context = (Context) obj;
                cu6 cu6Var = c56Var.Y1;
                if ((c56Var.f2 != null || !cu6Var.i()) && (X = cm.X(context)) != null) {
                    if (c56Var.f2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < cu6Var.m(); i++) {
                            arrayList.add(Long.valueOf(cu6Var.j(i)));
                        }
                        h04 h04Var = (h04) c56Var.f2.b;
                        ArrayList arrayList2 = h04Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        h04Var.l0();
                        g04 g04Var = h04Var.f;
                        if (g04Var != null) {
                            g04Var.a();
                        }
                        c56Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                    String G = on6.G(cu6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    ee eeVar2 = alertDialog$Builder.a;
                    eeVar2.V = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < cu6Var.m(); i2++) {
                        TLRPC.User X1 = ep7.s1(c56Var.a).X1(Long.valueOf(cu6Var.j(i2)));
                        if (X1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(gz2.m(0, X1.first_name, X1.last_name));
                            sb.append("**");
                        }
                    }
                    TLRPC.Chat M0 = ep7.s1(c56Var.a).M0(Long.valueOf(j));
                    if (cu6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cm.V2(on6.G(cu6Var.m(), "AddManyMembersAlertNamesText", M0.title)));
                        String format = String.format("%d", Integer.valueOf(cu6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new wqc(cm.o()), indexOf, format.length() + indexOf, 33);
                        }
                        eeVar2.X = spannableStringBuilder;
                    } else {
                        eeVar2.X = cm.V2(on6.a0("AddMembersAlertNamesText", null, 2131754392, sb, M0.title));
                    }
                    alertDialog$Builder.j(on6.M0(2131754479, null), new qa5(c56Var, (byte) 14));
                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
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
                    pVar.f[0].setText(on6.D0().q(this.c, false, true, true, pVar.G0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                pcb pcbVar = (pcb) obj2;
                String str = (String) obj;
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    it9 it9Var = new it9(pcbVar.R1, str, this.c, pcbVar.K0);
                    it9Var.f = new z8b(pcbVar, (byte) 1);
                    Q.showAsSheet(it9Var, obj3);
                    return;
                }
                return;
        }
    }
}
