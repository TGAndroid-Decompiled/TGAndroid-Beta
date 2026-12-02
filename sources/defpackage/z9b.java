package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;
public abstract class z9b {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, atb atbVar) {
        int i = dgc.t0;
        Context context = eVar.getContext();
        iy3 iy3Var = new iy3(atbVar, context, true, false);
        iy3Var.u1 = new af(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            iy3Var.show();
        } else {
            eVar.showDialog(iy3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, atb atbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
            String M0 = ue6.M0(2131744503, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ue6.M0(2131744504, null);
            alertDialog$Builder.j(ue6.M0(2131751555, null), new u1a(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            hdVar.show();
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                cub.X(textView, etb.q7, atbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, atb atbVar, Context context, ohc ohcVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, context);
        if (stickerSet != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131751179;
        } else {
            i = 2131748005;
        }
        String M0 = ue6.M0(i, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131744508, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(24.0f), 0, gl.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = etb.j5;
        cub.X(editTextBoldCursor, i4, atbVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        cub.X(editTextBoldCursor, i4, atbVar);
        cub.l(editTextBoldCursor, 36, etb.mg, atbVar);
        cub.l(editTextBoldCursor, 35, etb.L6, atbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new t42(editTextBoldCursor, (byte) 2)});
        cub.F(editTextBoldCursor, etb.k6, etb.l6, etb.p7, atbVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (ue6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = gl.M(f);
        if (!ue6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, gl.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(etb.w0(null, etb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        if (ue6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, vxe.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new y9b(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        hdVar.H = (byte) 4;
        if (z) {
            i3 = 2131751311;
        } else {
            i3 = 2131751710;
        }
        alertDialog$Builder.j(ue6.M0(i3, null), new zf(editTextBoldCursor, ohcVar, context, z));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new ioa(editTextBoldCursor, (byte) 16));
        hd o = alertDialog$Builder.o();
        o.k0 = false;
        editTextBoldCursor.setOnEditorActionListener(new mv9(o, (byte) 1));
    }
}
