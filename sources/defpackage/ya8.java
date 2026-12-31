package defpackage;

import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class ya8 implements j57 {
    public final xb8 a;

    public ya8(xb8 xb8Var) {
        this.a = xb8Var;
    }

    @Override
    public final Paint.FontMetricsInt G() {
        return this.a.F1.getEditField().getPaint().getFontMetricsInt();
    }

    @Override
    public final void L(TLRPC.TL_document tL_document, String str, Object obj) {
        xb8 xb8Var = this.a;
        sk.X(xb8Var.g2, xb8Var.f1, 1, new qv0(this, tL_document, str, obj, (byte) 14));
    }

    @Override
    public final void S(pmb pmbVar, boolean z, int i) {
        xb8 xb8Var = this.a;
        sk.X(xb8Var.g2, xb8Var.f1, 1, new k32(this, pmbVar, z, i, (byte) 1));
    }

    @Override
    public final void X(int i, int i2, CharSequence charSequence, boolean z) {
        this.a.F1.F1(i, i2, charSequence, z);
    }

    @Override
    public final void c0(String str) {
        wa8 wa8Var = this.a.F1;
        wa8Var.b0();
        wa8Var.Y0.d(str);
    }
}
