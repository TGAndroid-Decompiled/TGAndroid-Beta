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
import org.telegram.tlgen.TLMethod_channels_toggleAutotranslation;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;
public final class yh implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public yh(Object obj, Object obj2, long j, byte b) {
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
                ((ef[]) obj2)[0].dismiss();
                ((tk3) obj).run(-j);
                return;
            case 1:
                ((ef[]) obj2)[0].dismiss();
                ((tk3) obj).run(-j);
                return;
            case 2:
                final id2 id2Var = (id2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final ef efVar = new ef(3, null, id2Var.getParentActivity());
                    efVar.r(400L);
                    zArr[0] = true;
                    final boolean z = !id2Var.R.d();
                    if (id2Var.R.getCheckBox().J == null) {
                        id2Var.R.setChecked(z);
                    }
                    zj1 I0 = id2Var.getMessagesController().I0();
                    final long j2 = this.c;
                    I0.a(j2, new cxc() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj3;
                            id2 id2Var2 = id2.this;
                            TLRPC.Chat chat = id2Var2.B0;
                            int i2 = chat.level;
                            int i3 = tL_premium_boostsStatus.level;
                            if (i2 != i3) {
                                chat.level = i3;
                                id2Var2.getMessagesController().g4(id2Var2.B0, false);
                            }
                            Switch checkBox = id2Var2.R.getCheckBox();
                            if (tL_premium_boostsStatus.level < id2Var2.getMessagesController().r4.j2.f()) {
                                i = 2131232544;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            ef efVar2 = efVar;
                            if (z2 && tL_premium_boostsStatus.level < id2Var2.getMessagesController().r4.j2.f()) {
                                id2Var2.R.setChecked(false);
                                zArr2[0] = false;
                                zj1 I02 = id2Var2.getMessagesController().I0();
                                long j3 = j2;
                                I02.b(j3, tL_premium_boostsStatus, new ooc(id2Var2, efVar2, tL_premium_boostsStatus, j3, (byte) 1));
                                return;
                            }
                            TLMethod_channels_toggleAutotranslation tLMethod_channels_toggleAutotranslation = new TLMethod_channels_toggleAutotranslation();
                            id2Var2.getMessagesController();
                            tLMethod_channels_toggleAutotranslation.channel = cq7.k1(id2Var2.B0);
                            tLMethod_channels_toggleAutotranslation.enabled = z2;
                            id2Var2.R.setChecked(z2);
                            zArr2[0] = false;
                            efVar2.dismiss();
                            id2Var2.getConnectionsManager().sendRequest(tLMethod_channels_toggleAutotranslation, new tb1((byte) 2, id2Var2, z2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                eq3 eq3Var = (eq3) obj2;
                boolean hasUnread = ((am3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    eq3Var.G4(j3);
                } else {
                    eq3Var.getMessagesController().x3(j3, null, 0L);
                }
                eq3Var.finishPreviewFragment();
                return;
            case 4:
                h66 h66Var = (h66) obj2;
                Context context = (Context) obj;
                jv6 jv6Var = h66Var.Y1;
                if ((h66Var.f2 != null || !jv6Var.i()) && (X = cn.X(context)) != null) {
                    if (h66Var.f2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < jv6Var.m(); i++) {
                            arrayList.add(Long.valueOf(jv6Var.j(i)));
                        }
                        m14 m14Var = (m14) h66Var.f2.b;
                        ArrayList arrayList2 = m14Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        m14Var.l0();
                        l14 l14Var = m14Var.f;
                        if (l14Var != null) {
                            l14Var.a();
                        }
                        h66Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                    String G = uo6.G(jv6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    ef efVar2 = alertDialog$Builder.a;
                    efVar2.V = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < jv6Var.m(); i2++) {
                        TLRPC.User b2 = cq7.w1(h66Var.a).b2(Long.valueOf(jv6Var.j(i2)));
                        if (b2 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(h03.m(0, b2.first_name, b2.last_name));
                            sb.append("**");
                        }
                    }
                    TLRPC.Chat O0 = cq7.w1(h66Var.a).O0(Long.valueOf(j));
                    if (jv6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.W2(uo6.G(jv6Var.m(), "AddManyMembersAlertNamesText", O0.title)));
                        String format = String.format("%d", Integer.valueOf(jv6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new vrc(cn.o()), indexOf, format.length() + indexOf, 33);
                        }
                        efVar2.X = spannableStringBuilder;
                    } else {
                        efVar2.X = cn.W2(uo6.a0("AddMembersAlertNamesText", null, 2131754392, sb, O0.title));
                    }
                    alertDialog$Builder.j(uo6.M0(2131754479, null), new w55(h66Var, (byte) 18));
                    alertDialog$Builder.g(uo6.M0(2131752532, null), null);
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
                    pVar.f[0].setText(uo6.D0().q(this.c, false, true, true, pVar.G0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                ndb ndbVar = (ndb) obj2;
                String str = (String) obj;
                e R = LaunchActivity.R();
                if (R != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    zt9 zt9Var = new zt9(ndbVar.R1, str, this.c, ndbVar.K0);
                    zt9Var.f = new x9b(ndbVar, (byte) 1);
                    R.showAsSheet(zt9Var, obj3);
                    return;
                }
                return;
        }
    }
}
