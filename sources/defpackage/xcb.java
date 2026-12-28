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
public abstract class xcb {
    public static void a(TLRPC.TL_messages_stickerSet tL_messages_stickerSet, e eVar, wie wieVar) {
        int i = b6f.w0;
        Context context = eVar.getContext();
        v04 v04Var = new v04(wieVar, context, true, false);
        v04Var.x1 = new tg(i, context, tL_messages_stickerSet);
        if (eVar.visibleDialog != null) {
            v04Var.show();
        } else {
            eVar.showDialog(v04Var);
        }
    }

    public static void b(TLRPC.StickerSet stickerSet, wie wieVar, Context context, Runnable runnable) {
        if (stickerSet != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
            String M0 = ki6.M0(2131744312, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131744313, null);
            alertDialog$Builder.j(ki6.M0(2131751521, null), new dx9(runnable, stickerSet, (byte) 10));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            zeVar.show();
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, wieVar);
            }
        }
    }

    public static void c(TLRPC.StickerSet stickerSet, wie wieVar, Context context, w7f w7fVar) {
        boolean z;
        int i;
        float f;
        int i2;
        int i3;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
        if (stickerSet != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131751145;
        } else {
            i = 2131747896;
        }
        String M0 = ki6.M0(i, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131744317, null);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(nm.M(24.0f), 0, nm.M(20.0f), 0);
        ?? editTextBoldCursor = new EditTextBoldCursor(context);
        int i4 = aje.d5;
        cke.X(editTextBoldCursor, i4, wieVar);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setTextSize(1, 16.0f);
        cke.X(editTextBoldCursor, i4, wieVar);
        cke.l(editTextBoldCursor, 36, aje.gg, wieVar);
        cke.l(editTextBoldCursor, 35, aje.F6, wieVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50), new e52(editTextBoldCursor, (byte) 2)});
        cke.F(editTextBoldCursor, aje.e6, aje.f6, aje.j7, wieVar);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.requestFocus();
        float f2 = 0.0f;
        if (ki6.a0) {
            f = 28.0f;
        } else {
            f = 0.0f;
        }
        int M = nm.M(f);
        if (!ki6.a0) {
            f2 = 28.0f;
        }
        editTextBoldCursor.setPadding(M, 0, nm.M(f2), 0);
        frameLayout.addView(editTextBoldCursor);
        NumberTextView numberTextView = new NumberTextView(context);
        numberTextView.setCenterAlign(true);
        numberTextView.setTextSize(15);
        numberTextView.a(50, false);
        numberTextView.setTextColor(aje.v0(null, aje.v6, false));
        numberTextView.setImportantForAccessibility(2);
        if (ki6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        frameLayout.addView(numberTextView, nqh.d(26, 20.0f, i2 | 16, 0.0f, 2.0f, 4.0f, 0.0f));
        editTextBoldCursor.addTextChangedListener(new wcb(numberTextView, editTextBoldCursor));
        if (z) {
            editTextBoldCursor.setText(stickerSet.title);
            editTextBoldCursor.setSelection(stickerSet.title.length());
        }
        alertDialog$Builder.n(frameLayout);
        zeVar.K = (byte) 4;
        if (z) {
            i3 = 2131751277;
        } else {
            i3 = 2131751676;
        }
        alertDialog$Builder.j(ki6.M0(i3, null), new rh(editTextBoldCursor, w7fVar, context, z));
        alertDialog$Builder.g(ki6.M0(2131752532, null), new saa(editTextBoldCursor, (byte) 22));
        ze o = alertDialog$Builder.o();
        o.n0 = false;
        editTextBoldCursor.setOnEditorActionListener(new bz9(o, (byte) 1));
    }
}
