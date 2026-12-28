package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wn9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        xa7 xa7Var;
        v67 v67Var;
        xn9 xn9Var = (xn9) view;
        nm0 nm0Var = (nm0) d3fVar.H;
        xn9Var.a = nm0Var;
        xn9Var.W = (hq9) d3fVar.I;
        xn9Var.Q = ki6.a0;
        xn9Var.c(nm0Var);
        xn9Var.J.b();
        TLRPC.Document i = xn9Var.i();
        if (xn9Var.b0 != i) {
            xn9Var.b0 = i;
            if (i == null) {
                xa7Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(i.id).hashCode();
                tL_message.peer_id = new TLObject();
                ?? tLObject = new TLObject();
                tL_message.from_id = tLObject;
                cic cicVar = tL_message.peer_id;
                int i2 = xn9Var.n;
                long e = b6f.h(i2).e();
                cicVar.user_id = e;
                tLObject.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = i;
                tL_message.flags |= 768;
                nm0 nm0Var2 = xn9Var.a;
                if (nm0Var2 != null && (v67Var = nm0Var2.g) != null && !TextUtils.isEmpty(v67Var.e)) {
                    tL_message.attachPath = xn9Var.a.g.e;
                }
                xa7Var = new xa7(i2, tL_message, false, true);
            }
            xn9Var.a0 = xa7Var;
        }
        xn9Var.g(i);
        xn9Var.l();
        if (xn9Var.R) {
            xn9Var.m(false);
        }
        xn9Var.requestLayout();
        xn9Var.invalidate();
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        xn9 xn9Var = new xn9(i, wieVar, context);
        xn9Var.setBackground(new uo9(aje.u0(aje.X5, wieVar)));
        xn9Var.d0 = true;
        return xn9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
