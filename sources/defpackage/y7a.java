package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y7a extends d6 {
    public final f8a a;

    public y7a(f8a f8aVar) {
        this.a = f8aVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final f8a f8aVar = this.a;
        dh2 dh2Var = f8aVar.c;
        f8aVar.j();
        if (i == -1) {
            f8aVar.onBackPressed();
        } else if (i == 1) {
            j8a.f(f8aVar.a);
        } else if (i == 9) {
            f8aVar.f();
        } else if (i == 10) {
            AlertDialog$Builder c = f8aVar.c();
            ef efVar = c.a;
            if (fh2.W(f8aVar.d)) {
                i5 = 2131742898;
            } else {
                i5 = 2131742765;
            }
            efVar.V = uo6.M0(i5, null);
            TLRPC.Chat chat = f8aVar.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = f8aVar.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(dh2Var.b.title)) {
                d.setText(dh2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(uo6.M0(2131745508, null), new we() {
                @Override
                public final void y(ef efVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    f8a f8aVar2 = f8aVar;
                    switch (b) {
                        case 0:
                            cn.x1(editTextBoldCursor);
                            f8aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            f8aVar2.M.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            cn.x1(editTextBoldCursor);
                            f8aVar2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(uo6.M0(2131752532, null), new um4(d, (byte) 4));
            efVar.setOnShowListener(new wm4(d, (byte) 2));
            d.setOnEditorActionListener(new t7a(efVar, (byte) 0));
            f8a.o(efVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = f8aVar.c();
            ef efVar2 = c2.a;
            if (dh2Var.w) {
                boolean z = dh2Var.b.record_video_active;
                efVar2.V = uo6.M0(2131742766, null);
                if (fh2.W(f8aVar.d)) {
                    i4 = 2131742899;
                } else {
                    i4 = 2131742767;
                }
                efVar2.X = uo6.M0(i4, null);
                c2.j(uo6.M0(2131744294, null), new r71((byte) 13, f8aVar, z));
                c2.g(uo6.M0(2131752532, null), null);
                f8a.o(efVar2);
                return;
            }
            efVar2.V = uo6.M0(2131742771, null);
            efVar2.X = uo6.M0(2131742773, null);
            final EditTextBoldCursor d2 = f8aVar.d(c2, uo6.M0(2131742788, null));
            c2.j(uo6.M0(2131744368, null), new we() {
                @Override
                public final void y(ef efVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    f8a f8aVar2 = f8aVar;
                    switch (b) {
                        case 0:
                            cn.x1(editTextBoldCursor);
                            f8aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            f8aVar2.M.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            cn.x1(editTextBoldCursor);
                            f8aVar2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(uo6.M0(2131752532, null), new um4(d2, (byte) 3));
            efVar2.setOnShowListener(new wm4(d2, (byte) 2));
            d2.setOnEditorActionListener(new t7a(efVar2, (byte) 0));
            f8a.o(efVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = f8aVar.c();
            ef efVar3 = c3.a;
            boolean W = fh2.W(f8aVar.d);
            if (W) {
                i2 = 2131742927;
            } else {
                i2 = 2131742826;
            }
            efVar3.V = uo6.M0(i2, null);
            if (W) {
                i3 = 2131742928;
            } else {
                i3 = 2131742827;
            }
            efVar3.X = uo6.M0(i3, null);
            c3.j(uo6.M0(2131742828, null), new s7a(f8aVar));
            c3.g(uo6.M0(2131752532, null), null);
            f8a.o(efVar3);
            View d3 = efVar3.d(-1);
            if (d3 instanceof TextView) {
                ((TextView) d3).setTextColor(d7c.v0(null, d7c.eh, false));
            }
        }
    }
}
