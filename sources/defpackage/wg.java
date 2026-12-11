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
public final class wg implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;

    public wg(Object obj, Object obj2, long j, byte b) {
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
                ((ce[]) obj2)[0].dismiss();
                ((qg3) obj).run(-j);
                return;
            case 1:
                ((ce[]) obj2)[0].dismiss();
                ((qg3) obj).run(-j);
                return;
            case 2:
                final cb2 cb2Var = (cb2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final ce ceVar = new ce(3, null, cb2Var.getParentActivity());
                    ceVar.r(400L);
                    zArr[0] = true;
                    final boolean z = !cb2Var.N.d();
                    if (cb2Var.N.getCheckBox().G == null) {
                        cb2Var.N.setChecked(z);
                    }
                    gi1 G0 = cb2Var.getMessagesController().G0();
                    final long j2 = this.c;
                    G0.a(j2, new xkc() {
                        @Override
                        public final void a(Object obj3) {
                            int i;
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj3;
                            cb2 cb2Var2 = cb2.this;
                            TLRPC.Chat chat = cb2Var2.x0;
                            int i2 = chat.level;
                            int i3 = tL_premium_boostsStatus.level;
                            if (i2 != i3) {
                                chat.level = i3;
                                cb2Var2.getMessagesController().b4(cb2Var2.x0, false);
                            }
                            Switch checkBox = cb2Var2.N.getCheckBox();
                            if (tL_premium_boostsStatus.level < cb2Var2.getMessagesController().n4.e2.f()) {
                                i = 2131232539;
                            } else {
                                i = 0;
                            }
                            checkBox.setIcon(i);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            ce ceVar2 = ceVar;
                            if (z2 && tL_premium_boostsStatus.level < cb2Var2.getMessagesController().n4.e2.f()) {
                                cb2Var2.N.setChecked(false);
                                zArr2[0] = false;
                                gi1 G02 = cb2Var2.getMessagesController().G0();
                                long j3 = j2;
                                G02.b(j3, tL_premium_boostsStatus, new xcc(cb2Var2, ceVar2, tL_premium_boostsStatus, j3, (byte) 1));
                                return;
                            }
                            TLRPC.TL_channels_toggleAutotranslation tL_channels_toggleAutotranslation = new TLRPC.TL_channels_toggleAutotranslation();
                            cb2Var2.getMessagesController();
                            tL_channels_toggleAutotranslation.channel = li7.i1(cb2Var2.x0);
                            tL_channels_toggleAutotranslation.enabled = z2;
                            cb2Var2.N.setChecked(z2);
                            zArr2[0] = false;
                            ceVar2.dismiss();
                            cb2Var2.getConnectionsManager().sendRequest(tL_channels_toggleAutotranslation, new ca1((byte) 2, cb2Var2, z2), 64);
                        }
                    });
                    return;
                }
                return;
            case 3:
                am3 am3Var = (am3) obj2;
                boolean hasUnread = ((xh3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    am3Var.z4(j3);
                } else {
                    am3Var.getMessagesController().s3(j3, null, 0L);
                }
                am3Var.finishPreviewFragment();
                return;
            case 4:
                yy5 yy5Var = (yy5) obj2;
                Context context = (Context) obj;
                vn6 vn6Var = yy5Var.V1;
                if ((yy5Var.c2 != null || !vn6Var.i()) && (X = am.X(context)) != null) {
                    if (yy5Var.c2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < vn6Var.m(); i++) {
                            arrayList.add(Long.valueOf(vn6Var.j(i)));
                        }
                        dx3 dx3Var = (dx3) yy5Var.c2.b;
                        ArrayList arrayList2 = dx3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        dx3Var.f0();
                        cx3 cx3Var = dx3Var.f;
                        if (cx3Var != null) {
                            cx3Var.a();
                        }
                        yy5Var.dismiss();
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                    String G = jh6.G(vn6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                    ce ceVar2 = alertDialog$Builder.a;
                    ceVar2.S = G;
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < vn6Var.m(); i2++) {
                        TLRPC.User X1 = li7.s1(yy5Var.a).X1(Long.valueOf(vn6Var.j(i2)));
                        if (X1 != null) {
                            if (sb.length() > 0) {
                                sb.append(", ");
                            }
                            sb.append("**");
                            sb.append(px2.m(0, X1.first_name, X1.last_name));
                            sb.append("**");
                        }
                    }
                    TLRPC.Chat M0 = li7.s1(yy5Var.a).M0(Long.valueOf(j));
                    if (vn6Var.m() > 5) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(am.V2(jh6.G(vn6Var.m(), "AddManyMembersAlertNamesText", M0.title)));
                        String format = String.format("%d", Integer.valueOf(vn6Var.m()));
                        int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                        if (indexOf >= 0) {
                            spannableStringBuilder.setSpan(new dgc(am.o()), indexOf, format.length() + indexOf, 33);
                        }
                        ceVar2.U = spannableStringBuilder;
                    } else {
                        ceVar2.U = am.V2(jh6.a0("AddMembersAlertNamesText", null, 2131754392, sb, M0.title));
                    }
                    alertDialog$Builder.j(jh6.M0(2131754479, null), new c35(yy5Var, (byte) 15));
                    alertDialog$Builder.g(jh6.M0(2131752564, null), null);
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
                    pVar.f[0].setText(jh6.D0().q(this.c, false, true, true, pVar.D0.invoice.currency));
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                return;
            default:
                d3b d3bVar = (d3b) obj2;
                String str = (String) obj;
                e Q = LaunchActivity.Q();
                if (Q != 0) {
                    ?? obj3 = new Object();
                    obj3.a = true;
                    bl9 bl9Var = new bl9(d3bVar.O1, str, this.c, d3bVar.H0);
                    bl9Var.f = new qza(d3bVar, (byte) 1);
                    Q.showAsSheet(bl9Var, obj3);
                    return;
                }
                return;
        }
    }
}
