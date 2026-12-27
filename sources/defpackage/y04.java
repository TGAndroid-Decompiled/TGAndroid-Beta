package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class y04 implements k84 {
    public final b14 a;

    public y04(b14 b14Var) {
        this.a = b14Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final int f() {
        return 0;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final void j(int i) {
        boolean z;
        b14 b14Var = this.a;
        if (b14Var.b()) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            b14Var.y = z;
            b14Var.C();
            b6b b6bVar = b14Var.f;
            if (b6bVar != null) {
                b6bVar.K();
            }
        }
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        v04 v04Var = this.a.a;
        if (v04Var.length() == 0) {
            return false;
        }
        v04Var.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        v04 v04Var = this.a.a;
        int selectionEnd = v04Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            CharSequence m = p24.m(str, v04Var.getPaint().getFontMetricsInt(), false, null, 0);
            v04Var.setText(v04Var.getText().insert(selectionEnd, m));
            int length = selectionEnd + m.length();
            v04Var.setSelection(length, length);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void n() {
        b14 b14Var = this.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b14Var.P, b14Var.getContext());
        String M0 = qo6.M0(2131751991, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131751992, null);
        alertDialog$Builder.j(qo6.M0(2131752022, null), new ux3(this, (byte) 2));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        e eVar = b14Var.h;
        if (eVar != null) {
            eVar.showDialog(dfVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override
    public final float o() {
        return 0.0f;
    }

    @Override
    public final void p() {
        e eVar = this.a.h;
        if (eVar == null) {
            new w19((e) new hx0(this, (byte) 2), 11, false).show();
        } else {
            eVar.showDialog(new w19(eVar, 11, false));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ao aoVar;
        b14 b14Var = this.a;
        v04 v04Var = b14Var.a;
        int selectionEnd = v04Var.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            SpannableString spannableString = new SpannableString(str);
            if (document != null) {
                aoVar = new ao(document, v04Var.getPaint().getFontMetricsInt());
            } else {
                aoVar = new ao(j, v04Var.getPaint().getFontMetricsInt());
            }
            aoVar.cacheType = b14Var.d.c;
            spannableString.setSpan(aoVar, 0, spannableString.length(), 33);
            v04Var.setText(v04Var.getText().insert(selectionEnd, spannableString));
            int length = selectionEnd + spannableString.length();
            v04Var.setSelection(length, length);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return this.a.y;
    }

    @Override
    public final void t() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void g(nae naeVar) {
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
    }

    @Override
    public final void r(int i) {
    }

    @Override
    public final void s(ArrayList arrayList) {
    }

    @Override
    public final void y(long j) {
    }

    @Override
    public final void e(Object obj, Object obj2) {
    }

    @Override
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, rh7 rh7Var, boolean z, int i) {
    }
}
