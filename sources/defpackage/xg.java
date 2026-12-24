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
public final class xg implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public xg(Object obj, Object obj2, long j, byte b) {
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
                ((de[]) obj2)[0].dismiss();
                ((zg3) obj).run(-j);
                return;
            case 1:
                ((de[]) obj2)[0].dismiss();
                ((zg3) obj).run(-j);
                return;
            case 2:
                final eb2 eb2Var = (eb2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final de deVar = new de(3, null, eb2Var.getParentActivity());
                    deVar.r(400L);
                    zArr[0] = true;
                    final boolean z = !eb2Var.O.d();
                    if (eb2Var.O.getCheckBox().G == null) {
                        eb2Var.O.setChecked(z);
                    }
                    gi1 G0 = eb2Var.getMessagesController().G0();
                    final long j2 = this.c;
                    G0.a(j2, new cqc() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj3;
                            eb2 eb2Var2 = eb2.this;
                            TLRPC.Chat chat = eb2Var2.y0;
                            int i2 = chat.level;
                            int i3 = tL_premium_boostsStatus.level;
                            if (i2 != i3) {
                                chat.level = i3;
                                eb2Var2.getMessagesController().d4(eb2Var2.y0, false);
                            }
                            Switch checkBox = eb2Var2.O.getCheckBox();
                            if (tL_premium_boostsStatus.level < eb2Var2.getMessagesController().n4.j2.f()) {
                                i = 2131232543;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            de deVar2 = deVar;
                            if (z2 && tL_premium_boostsStatus.level < eb2Var2.getMessagesController().n4.j2.f()) {
                                eb2Var2.O.setChecked(false);
                                zArr2[0] = false;
                                gi1 G02 = eb2Var2.getMessagesController().G0();
                                long j3 = j2;
                                G02.b(j3, tL_premium_boostsStatus, new qhc(eb2Var2, deVar2, tL_premium_boostsStatus, j3, (byte) 1));
                                return;
                            }
                            TLMethod_channels_toggleAutotranslation tLMethod_channels_toggleAutotranslation = new TLMethod_channels_toggleAutotranslation();
                            eb2Var2.getMessagesController();
                            tLMethod_channels_toggleAutotranslation.channel = pk7.i1(eb2Var2.y0);
                            tLMethod_channels_toggleAutotranslation.enabled = z2;
                            eb2Var2.O.setChecked(z2);
                            zArr2[0] = false;
                            deVar2.dismiss();
                            eb2Var2.getConnectionsManager().sendRequest(tLMethod_channels_toggleAutotranslation, new ca1((byte) 2, eb2Var2, z2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                om3 om3Var = (om3) obj2;
                boolean hasUnread = ((ii3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    om3Var.z4(j3);
                } else {
                    om3Var.getMessagesController().u3(j3, null, 0L);
                }
                om3Var.finishPreviewFragment();
                return;
            case 4:
                k06 k06Var = (k06) obj2;
                Context context = (Context) obj;
                kp6 kp6Var = k06Var.V1;
                if ((k06Var.c2 != null || !kp6Var.i()) && (X = bm.X(context)) != null) {
                    if (k06Var.c2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < kp6Var.m(); i++) {
                            arrayList.add(Long.valueOf(kp6Var.j(i)));
                        }
                        vx3 vx3Var = (vx3) k06Var.c2.b;
                        ArrayList arrayList2 = vx3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        vx3Var.e0();
                        ux3 ux3Var = vx3Var.f;
                        if (ux3Var != null) {
                            ux3Var.a();
                        }
                        k06Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                    String G = wi6.G(kp6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < kp6Var.m(); i2++) {
                        TLRPC.User Z1 = pk7.u1(k06Var.a).Z1(Long.valueOf(kp6Var.j(i2)));
                        if (Z1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(yx2.m(0, Z1.first_name, Z1.last_name));
                            sb.append("**");
                        }
                    }
                    TLRPC.Chat M0 = pk7.u1(k06Var.a).M0(Long.valueOf(j));
                    if (kp6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.W2(wi6.G(kp6Var.m(), "AddManyMembersAlertNamesText", M0.title)));
                        String format = String.format("%d", Integer.valueOf(kp6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new vkc(bm.o()), indexOf, format.length() + indexOf, 33);
                        }
                        deVar2.U = spannableStringBuilder;
                    } else {
                        deVar2.U = bm.W2(wi6.a0("AddMembersAlertNamesText", null, 2131754392, sb, M0.title));
                    }
                    alertDialog$Builder.j(wi6.M0(2131754479, null), new c45(k06Var, (byte) 15));
                    alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                    alertDialog$Builder.o();
                    return;
                }
                return;
            case 5:
                p pVar = (p) obj2;
                long longValue = ((Long) ((TextView) obj).getTag()).longValue();
                Long l = pVar.I0;
                if (l != null && longValue == l.longValue()) {
                    pVar.n0 = true;
                    pVar.f[0].setText("");
                    pVar.n0 = false;
                    pVar.I0 = 0L;
                    pVar.S0();
                } else {
                    pVar.f[0].setText(wi6.D0().q(this.c, false, true, true, pVar.D0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                o6b o6bVar = (o6b) obj2;
                String str = (String) obj;
                e R = LaunchActivity.R();
                if (R != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    ho9 ho9Var = new ho9(o6bVar.O1, str, this.c, o6bVar.H0);
                    ho9Var.f = new b3b(o6bVar, (byte) 1);
                    R.showAsSheet(ho9Var, obj3);
                    return;
                }
                return;
        }
    }
}
