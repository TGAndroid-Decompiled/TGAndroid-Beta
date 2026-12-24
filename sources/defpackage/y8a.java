package defpackage;

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y8a extends d6 {
    public final f9a a;

    public y8a(f9a f9aVar) {
        this.a = f9aVar;
    }

    @Override
    public final void b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        final f9a f9aVar = this.a;
        fh2 fh2Var = f9aVar.c;
        f9aVar.j();
        if (i == -1) {
            f9aVar.onBackPressed();
        } else if (i == 1) {
            j9a.f(f9aVar.a);
        } else if (i == 9) {
            f9aVar.f();
        } else if (i == 10) {
            AlertDialog$Builder c = f9aVar.c();
            ef efVar = c.a;
            if (hh2.W(f9aVar.d)) {
                i5 = 2131742895;
            } else {
                i5 = 2131742762;
            }
            efVar.V = xo6.M0(i5, null);
            TLRPC.Chat chat = f9aVar.d;
            if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            final EditTextBoldCursor d = f9aVar.d(c, str);
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(fh2Var.b.title)) {
                d.setText(fh2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(xo6.M0(2131745505, null), new we() {
                @Override
                public final void y(ef efVar2, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d;
                    f9a f9aVar2 = f9aVar;
                    switch (b) {
                        case 0:
                            cn.x1(editTextBoldCursor);
                            f9aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            f9aVar2.M.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            cn.x1(editTextBoldCursor);
                            f9aVar2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c.g(xo6.M0(2131752532, null), new wm4(d, (byte) 4));
            efVar.setOnShowListener(new ym4(d, (byte) 2));
            d.setOnEditorActionListener(new t8a(efVar, (byte) 0));
            f9a.o(efVar);
        } else if (i == 11) {
            AlertDialog$Builder c2 = f9aVar.c();
            ef efVar2 = c2.a;
            if (fh2Var.w) {
                boolean z = fh2Var.b.record_video_active;
                efVar2.V = xo6.M0(2131742763, null);
                if (hh2.W(f9aVar.d)) {
                    i4 = 2131742896;
                } else {
                    i4 = 2131742764;
                }
                efVar2.X = xo6.M0(i4, null);
                c2.j(xo6.M0(2131744291, null), new t71((byte) 13, f9aVar, z));
                c2.g(xo6.M0(2131752532, null), null);
                f9a.o(efVar2);
                return;
            }
            efVar2.V = xo6.M0(2131742768, null);
            efVar2.X = xo6.M0(2131742770, null);
            final EditTextBoldCursor d2 = f9aVar.d(c2, xo6.M0(2131742785, null));
            c2.j(xo6.M0(2131744365, null), new we() {
                @Override
                public final void y(ef efVar22, int i6) {
                    byte b = r3;
                    EditTextBoldCursor editTextBoldCursor = d2;
                    f9a f9aVar2 = f9aVar;
                    switch (b) {
                        case 0:
                            cn.x1(editTextBoldCursor);
                            f9aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            f9aVar2.M.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                return;
                            }
                            return;
                        default:
                            cn.x1(editTextBoldCursor);
                            f9aVar2.c.z(editTextBoldCursor.getText().toString());
                            return;
                    }
                }
            });
            c2.g(xo6.M0(2131752532, null), new wm4(d2, (byte) 3));
            efVar2.setOnShowListener(new ym4(d2, (byte) 2));
            d2.setOnEditorActionListener(new t8a(efVar2, (byte) 0));
            f9a.o(efVar2);
        } else if (i == 12) {
            AlertDialog$Builder c3 = f9aVar.c();
            ef efVar3 = c3.a;
            boolean W = hh2.W(f9aVar.d);
            if (W) {
                i2 = 2131742924;
            } else {
                i2 = 2131742823;
            }
            efVar3.V = xo6.M0(i2, null);
            if (W) {
                i3 = 2131742925;
            } else {
                i3 = 2131742824;
            }
            efVar3.X = xo6.M0(i3, null);
            c3.j(xo6.M0(2131742825, null), new s8a(f9aVar));
            c3.g(xo6.M0(2131752532, null), null);
            f9a.o(efVar3);
            View d3 = efVar3.d(-1);
            if (d3 instanceof TextView) {
                ((TextView) d3).setTextColor(l8c.v0(null, l8c.eh, false));
            }
        }
    }
}
