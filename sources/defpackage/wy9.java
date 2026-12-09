package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wy9 extends d6 {
    public final dz9 a;

    public wy9(dz9 dz9Var) {
        this.a = dz9Var;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final dz9 dz9Var = this.a;
        ue2 ue2Var = dz9Var.c;
        dz9Var.j();
        if (i == -1) {
            dz9Var.onBackPressed();
        } else if (i == 1) {
            hz9.e(dz9Var.a);
        } else if (i == 9) {
            dz9Var.f();
        } else if (i == 10) {
            AlertDialog$Builder c = dz9Var.c();
            de deVar = c.a;
            if (we2.W(dz9Var.d)) {
                i5 = 2131743038;
            } else {
                i5 = 2131742905;
            }
            deVar.S = kh6.M0(i5, null);
            TLRPC.Chat chat = dz9Var.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = dz9Var.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(ue2Var.b.title)) {
                d.setText(ue2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(kh6.M0(2131745610, null), new vd() {
                @Override
                public final void m(de deVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    dz9 dz9Var2 = dz9Var;
                    switch (b) {
                        case 0:
                            bm.w1(editTextBoldCursor);
                            dz9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            dz9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            bm.w1(editTextBoldCursor);
                            dz9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(kh6.M0(2131752563, null), new oh4(d, (byte) 4));
            deVar.setOnShowListener(new qh4(d, (byte) 2));
            d.setOnEditorActionListener(new ry9(deVar, (byte) 0));
            dz9.o(deVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = dz9Var.c();
            de deVar2 = c2.a;
            if (ue2Var.w) {
                boolean z = ue2Var.b.record_video_active;
                deVar2.S = kh6.M0(2131742906, null);
                if (we2.W(dz9Var.d)) {
                    i4 = 2131743039;
                } else {
                    i4 = 2131742907;
                }
                deVar2.U = kh6.M0(i4, null);
                c2.j(kh6.M0(2131744431, null), new c61((byte) 13, dz9Var, z));
                c2.g(kh6.M0(2131752563, null), null);
                dz9.o(deVar2);
                return;
            }
            deVar2.S = kh6.M0(2131742911, null);
            deVar2.U = kh6.M0(2131742913, null);
            final EditTextBoldCursor d2 = dz9Var.d(c2, kh6.M0(2131742928, null));
            c2.j(kh6.M0(2131744505, null), new vd() {
                @Override
                public final void m(de deVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    dz9 dz9Var2 = dz9Var;
                    switch (b) {
                        case 0:
                            bm.w1(editTextBoldCursor);
                            dz9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            dz9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            bm.w1(editTextBoldCursor);
                            dz9Var2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(kh6.M0(2131752563, null), new oh4(d2, (byte) 3));
            deVar2.setOnShowListener(new qh4(d2, (byte) 2));
            d2.setOnEditorActionListener(new ry9(deVar2, (byte) 0));
            dz9.o(deVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = dz9Var.c();
            de deVar3 = c3.a;
            boolean W = we2.W(dz9Var.d);
            if (W) {
                i2 = 2131743067;
            } else {
                i2 = 2131742966;
            }
            deVar3.S = kh6.M0(i2, null);
            if (W) {
                i3 = 2131743068;
            } else {
                i3 = 2131742967;
            }
            deVar3.U = kh6.M0(i3, null);
            c3.j(kh6.M0(2131742968, null), new qy9(dz9Var));
            c3.g(kh6.M0(2131752563, null), null);
            dz9.o(deVar3);
            View d3 = deVar3.d(-1);
            if (d3 instanceof TextView) {
                ((TextView) d3).setTextColor(nwb.x0(null, nwb.kh, false));
            }
        }
    }
}
