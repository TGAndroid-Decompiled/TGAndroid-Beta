package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wz9 extends d6 {
    public final d0a a;

    public wz9(d0a d0aVar) {
        this.a = d0aVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final d0a d0aVar = this.a;
        ze2 ze2Var = d0aVar.c;
        d0aVar.j();
        if (i == -1) {
            d0aVar.onBackPressed();
        } else if (i == 1) {
            h0a.d(d0aVar.a);
        } else if (i == 9) {
            d0aVar.f();
        } else if (i == 10) {
            AlertDialog$Builder c = d0aVar.c();
            de deVar = c.a;
            if (bf2.W(d0aVar.d)) {
                i5 = 2131743007;
            } else {
                i5 = 2131742874;
            }
            deVar.S = ii6.M0(i5, null);
            TLRPC.Chat chat = d0aVar.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = d0aVar.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(ze2Var.b.title)) {
                d.setText(ze2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(ii6.M0(2131745586, null), new vd() {
                @Override
                public final void o(de deVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    d0a d0aVar2 = d0aVar;
                    switch (b) {
                        case 0:
                            bm.w1(editTextBoldCursor);
                            d0aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            d0aVar2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            bm.w1(editTextBoldCursor);
                            d0aVar2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(ii6.M0(2131752564, null), new di4(d, (byte) 4));
            deVar.setOnShowListener(new fi4(d, (byte) 2));
            d.setOnEditorActionListener(new rz9(deVar, (byte) 0));
            d0a.o(deVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = d0aVar.c();
            de deVar2 = c2.a;
            if (ze2Var.w) {
                boolean z = ze2Var.b.record_video_active;
                deVar2.S = ii6.M0(2131742875, null);
                if (bf2.W(d0aVar.d)) {
                    i4 = 2131743008;
                } else {
                    i4 = 2131742876;
                }
                deVar2.U = ii6.M0(i4, null);
                c2.j(ii6.M0(2131744401, null), new c61((byte) 13, d0aVar, z));
                c2.g(ii6.M0(2131752564, null), null);
                d0a.o(deVar2);
                return;
            }
            deVar2.S = ii6.M0(2131742880, null);
            deVar2.U = ii6.M0(2131742882, null);
            final EditTextBoldCursor d2 = d0aVar.d(c2, ii6.M0(2131742897, null));
            c2.j(ii6.M0(2131744475, null), new vd() {
                @Override
                public final void o(de deVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    d0a d0aVar2 = d0aVar;
                    switch (b) {
                        case 0:
                            bm.w1(editTextBoldCursor);
                            d0aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            d0aVar2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            bm.w1(editTextBoldCursor);
                            d0aVar2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(ii6.M0(2131752564, null), new di4(d2, (byte) 3));
            deVar2.setOnShowListener(new fi4(d2, (byte) 2));
            d2.setOnEditorActionListener(new rz9(deVar2, (byte) 0));
            d0a.o(deVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = d0aVar.c();
            de deVar3 = c3.a;
            boolean W = bf2.W(d0aVar.d);
            if (W) {
                i2 = 2131743036;
            } else {
                i2 = 2131742935;
            }
            deVar3.S = ii6.M0(i2, null);
            if (W) {
                i3 = 2131743037;
            } else {
                i3 = 2131742936;
            }
            deVar3.U = ii6.M0(i3, null);
            c3.j(ii6.M0(2131742937, null), new qz9(d0aVar));
            c3.g(ii6.M0(2131752564, null), null);
            d0a.o(deVar3);
            View d3 = deVar3.d(-1);
            if (d3 instanceof TextView) {
                ((TextView) d3).setTextColor(eyb.v0(null, eyb.eh, false));
            }
        }
    }
}
