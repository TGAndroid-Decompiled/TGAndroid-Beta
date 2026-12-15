package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class yz9 extends d6 {
    public final f0a a;

    public yz9(f0a f0aVar) {
        this.a = f0aVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final f0a f0aVar = this.a;
        ze2 ze2Var = f0aVar.c;
        f0aVar.j();
        if (i == -1) {
            f0aVar.onBackPressed();
        } else if (i == 1) {
            j0a.d(f0aVar.a);
        } else if (i == 9) {
            f0aVar.f();
        } else if (i == 10) {
            AlertDialog$Builder c = f0aVar.c();
            de deVar = c.a;
            if (bf2.W(f0aVar.d)) {
                i5 = 2131743007;
            } else {
                i5 = 2131742874;
            }
            deVar.S = ki6.M0(i5, null);
            TLRPC.Chat chat = f0aVar.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = f0aVar.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(ze2Var.b.title)) {
                d.setText(ze2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(ki6.M0(2131745586, null), new vd() {
                @Override
                public final void o(de deVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    f0a f0aVar2 = f0aVar;
                    switch (b) {
                        case 0:
                            bm.w1(editTextBoldCursor);
                            f0aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            f0aVar2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            bm.w1(editTextBoldCursor);
                            f0aVar2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(ki6.M0(2131752564, null), new di4(d, (byte) 4));
            deVar.setOnShowListener(new fi4(d, (byte) 2));
            d.setOnEditorActionListener(new tz9(deVar, (byte) 0));
            f0a.o(deVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = f0aVar.c();
            de deVar2 = c2.a;
            if (ze2Var.w) {
                boolean z = ze2Var.b.record_video_active;
                deVar2.S = ki6.M0(2131742875, null);
                if (bf2.W(f0aVar.d)) {
                    i4 = 2131743008;
                } else {
                    i4 = 2131742876;
                }
                deVar2.U = ki6.M0(i4, null);
                c2.j(ki6.M0(2131744401, null), new c61((byte) 13, f0aVar, z));
                c2.g(ki6.M0(2131752564, null), null);
                f0a.o(deVar2);
                return;
            }
            deVar2.S = ki6.M0(2131742880, null);
            deVar2.U = ki6.M0(2131742882, null);
            final EditTextBoldCursor d2 = f0aVar.d(c2, ki6.M0(2131742897, null));
            c2.j(ki6.M0(2131744475, null), new vd() {
                @Override
                public final void o(de deVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    f0a f0aVar2 = f0aVar;
                    switch (b) {
                        case 0:
                            bm.w1(editTextBoldCursor);
                            f0aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            f0aVar2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            bm.w1(editTextBoldCursor);
                            f0aVar2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(ki6.M0(2131752564, null), new di4(d2, (byte) 3));
            deVar2.setOnShowListener(new fi4(d2, (byte) 2));
            d2.setOnEditorActionListener(new tz9(deVar2, (byte) 0));
            f0a.o(deVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = f0aVar.c();
            de deVar3 = c3.a;
            boolean W = bf2.W(f0aVar.d);
            if (W) {
                i2 = 2131743036;
            } else {
                i2 = 2131742935;
            }
            deVar3.S = ki6.M0(i2, null);
            if (W) {
                i3 = 2131743037;
            } else {
                i3 = 2131742936;
            }
            deVar3.U = ki6.M0(i3, null);
            c3.j(ki6.M0(2131742937, null), new sz9(f0aVar));
            c3.g(ki6.M0(2131752564, null), null);
            f0a.o(deVar3);
            View d3 = deVar3.d(-1);
            if (d3 instanceof TextView) {
                ((TextView) d3).setTextColor(gyb.v0(null, gyb.eh, false));
            }
        }
    }
}
