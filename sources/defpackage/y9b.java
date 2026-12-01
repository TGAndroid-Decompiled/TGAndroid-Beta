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
public abstract class y9b {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, ysb ysbVar) {
        int i = bgc.t0;
        Context context = eVar.getContext();
        jy3 jy3Var = new jy3(ysbVar, context, true, false);
        jy3Var.u1 = new af(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            jy3Var.show();
        } else {
            eVar.showDialog(jy3Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, ysb ysbVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
            String M0 = ve6.M0(2131744508, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ve6.M0(2131744509, null);
            alertDialog$Builder.j(ve6.M0(2131751555, null), new t1a(runnable, stickerSet, (byte) 6));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            hdVar.show();
            TextView textView = (TextView) hdVar.c(-1);
            if (textView != null) {
                aub.X(textView, ctb.q7, ysbVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, ysb ysbVar, Context context, lhc lhcVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
        if (stickerSet != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131751179;
        } else {
            i = 2131748008;
        }
        String M0 = ve6.M0(i, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131744513, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(24.0f), 0, gl.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = ctb.j5;
        aub.X(editTextBoldCursor, i4, ysbVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        aub.X(editTextBoldCursor, i4, ysbVar);
        aub.l(editTextBoldCursor, 36, ctb.mg, ysbVar);
        aub.l(editTextBoldCursor, 35, ctb.L6, ysbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new t42(editTextBoldCursor, (byte) 2)});
        aub.F(editTextBoldCursor, ctb.k6, ctb.l6, ctb.p7, ysbVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (ve6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = gl.M(f);
        if (!ve6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, gl.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(ctb.w0(null, ctb.B6, false));
        numberTextView.setImportantForAccessibility(2);
        if (ve6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, uxe.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new x9b(numberTextView, editTextBoldCursor));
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
        alertDialog$Builder.j(ve6.M0(i3, null), new zf(editTextBoldCursor, lhcVar, context, z));
        alertDialog$Builder.g(ve6.M0(2131752562, null), new cla(editTextBoldCursor, (byte) 17));
        hd o = alertDialog$Builder.o();
        o.k0 = false;
        editTextBoldCursor.setOnEditorActionListener(new lv9(o, (byte) 1));
    }
}
