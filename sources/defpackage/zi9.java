package defpackage;

import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;
public final class zi9 implements y14 {
    public final gj9 a;

    public zi9(gj9 gj9Var) {
        this.a = gj9Var;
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
    public final boolean c() {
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
        mi9 focusedEditTextOrNull;
        boolean z = false;
        gj9 gj9Var = this.a;
        if (i != 0 && (focusedEditTextOrNull = gj9Var.Q.getFocusedEditTextOrNull()) != null) {
            gj9Var.S0 = focusedEditTextOrNull;
            gj9Var.T0 = Math.max(0, focusedEditTextOrNull.getSelectionEnd());
        }
        if (i != 0) {
            z = true;
        }
        gj9Var.D0 = z;
        gj9Var.Z(z);
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        mi9 r0 = this.a.r0();
        if (r0 == null || r0.length() == 0) {
            return false;
        }
        r0.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        gj9 gj9Var = this.a;
        mi9 r0 = gj9Var.r0();
        if (r0 != null) {
            int s0 = gj9Var.s0(r0);
            try {
                CharSequence m = yv3.m(str, r0.getPaint().getFontMetricsInt(), false, null, 0);
                r0.setText(r0.getText().insert(s0, m));
                int length = s0 + m.length();
                r0.setSelection(length, length);
                if (r0 == gj9Var.S0) {
                    gj9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final float o() {
        return 0.0f;
    }

    @Override
    public final void s(ArrayList arrayList) {
        this.a.presentFragment(new StickersActivity(5, arrayList));
    }

    @Override
    public final void v() {
        this.a.presentFragment(new StickersActivity(0, null));
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        gm gmVar;
        gj9 gj9Var = this.a;
        mi9 r0 = gj9Var.r0();
        if (r0 != null) {
            int s0 = gj9Var.s0(r0);
            try {
                if (str == null) {
                    str = "😀";
                }
                SpannableString spannableString = new SpannableString(str);
                if (document != null) {
                    gmVar = new gm(document, r0.getPaint().getFontMetricsInt());
                } else {
                    gmVar = new gm(j, r0.getPaint().getFontMetricsInt());
                }
                gmVar.cacheType = vl.f();
                spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
                r0.setText(r0.getText().insert(s0, spannableString));
                int length = s0 + spannableString.length();
                r0.setSelection(length, length);
                if (r0 == gj9Var.S0) {
                    gj9Var.T0 = length;
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override
    public final boolean z() {
        return this.a.D0;
    }

    @Override
    public final void n() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void g(t8c t8cVar) {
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
    public final void y(long j) {
    }

    @Override
    public final void e(Object obj, Object obj2) {
    }

    @Override
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, u57 u57Var, boolean z, int i) {
    }
}
