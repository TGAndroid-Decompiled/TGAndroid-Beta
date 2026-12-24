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
                ((vk3) obj).run(-j);
                return;
            case 1:
                ((ef[]) obj2)[0].dismiss();
                ((vk3) obj).run(-j);
                return;
            case 2:
                final jd2 jd2Var = (jd2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final ef efVar = new ef(3, null, jd2Var.getParentActivity());
                    efVar.r(400L);
                    zArr[0] = true;
                    final boolean z = !jd2Var.R.d();
                    if (jd2Var.R.getCheckBox().J == null) {
                        jd2Var.R.setChecked(z);
                    }
                    bk1 H0 = jd2Var.getMessagesController().H0();
                    final long j2 = this.c;
                    H0.a(j2, new kyc() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj3;
                            jd2 jd2Var2 = jd2.this;
                            TLRPC.Chat chat = jd2Var2.B0;
                            int i2 = chat.level;
                            int i3 = tL_premium_boostsStatus.level;
                            if (i2 != i3) {
                                chat.level = i3;
                                jd2Var2.getMessagesController().f4(jd2Var2.B0, false);
                            }
                            Switch checkBox = jd2Var2.R.getCheckBox();
                            if (tL_premium_boostsStatus.level < jd2Var2.getMessagesController().r4.j2.f()) {
                                i = 2131232544;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            ef efVar2 = efVar;
                            if (z2 && tL_premium_boostsStatus.level < jd2Var2.getMessagesController().r4.j2.f()) {
                                jd2Var2.R.setChecked(false);
                                zArr2[0] = false;
                                bk1 H02 = jd2Var2.getMessagesController().H0();
                                long j3 = j2;
                                H02.b(j3, tL_premium_boostsStatus, new xpc(jd2Var2, efVar2, tL_premium_boostsStatus, j3, (byte) 1));
                                return;
                            }
                            TLMethod_channels_toggleAutotranslation tLMethod_channels_toggleAutotranslation = new TLMethod_channels_toggleAutotranslation();
                            jd2Var2.getMessagesController();
                            tLMethod_channels_toggleAutotranslation.channel = pq7.j1(jd2Var2.B0);
                            tLMethod_channels_toggleAutotranslation.enabled = z2;
                            jd2Var2.R.setChecked(z2);
                            zArr2[0] = false;
                            efVar2.dismiss();
                            jd2Var2.getConnectionsManager().sendRequest(tLMethod_channels_toggleAutotranslation, new vb1((byte) 2, jd2Var2, z2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                gq3 gq3Var = (gq3) obj2;
                boolean hasUnread = ((cm3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    gq3Var.G4(j3);
                } else {
                    gq3Var.getMessagesController().w3(j3, null, 0L);
                }
                gq3Var.finishPreviewFragment();
                return;
            case 4:
                k66 k66Var = (k66) obj2;
                Context context = (Context) obj;
                mv6 mv6Var = k66Var.Y1;
                if ((k66Var.f2 != null || !mv6Var.i()) && (X = cn.X(context)) != null) {
                    if (k66Var.f2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < mv6Var.m(); i++) {
                            arrayList.add(Long.valueOf(mv6Var.j(i)));
                        }
                        o14 o14Var = (o14) k66Var.f2.b;
                        ArrayList arrayList2 = o14Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        o14Var.l0();
                        n14 n14Var = o14Var.f;
                        if (n14Var != null) {
                            n14Var.a();
                        }
                        k66Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                    String G = xo6.G(mv6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    ef efVar2 = alertDialog$Builder.a;
                    efVar2.V = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < mv6Var.m(); i2++) {
                        TLRPC.User a2 = pq7.v1(k66Var.a).a2(Long.valueOf(mv6Var.j(i2)));
                        if (a2 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(j03.m(0, a2.first_name, a2.last_name));
                            sb.append("**");
                        }
                    }
                    TLRPC.Chat N0 = pq7.v1(k66Var.a).N0(Long.valueOf(j));
                    if (mv6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.W2(xo6.G(mv6Var.m(), "AddManyMembersAlertNamesText", N0.title)));
                        String format = String.format("%d", Integer.valueOf(mv6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new etc(cn.o()), indexOf, format.length() + indexOf, 33);
                        }
                        efVar2.X = spannableStringBuilder;
                    } else {
                        efVar2.X = cn.W2(xo6.a0("AddMembersAlertNamesText", null, 2131754392, sb, N0.title));
                    }
                    alertDialog$Builder.j(xo6.M0(2131754479, null), new g75(k66Var, (byte) 17));
                    alertDialog$Builder.g(xo6.M0(2131752532, null), null);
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
                    pVar.f[0].setText(xo6.D0().q(this.c, false, true, true, pVar.G0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                meb mebVar = (meb) obj2;
                String str = (String) obj;
                e R = LaunchActivity.R();
                if (R != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    zu9 zu9Var = new zu9(mebVar.R1, str, this.c, mebVar.K0);
                    zu9Var.f = new wab(mebVar, (byte) 1);
                    R.showAsSheet(zu9Var, obj3);
                    return;
                }
                return;
        }
    }
}
