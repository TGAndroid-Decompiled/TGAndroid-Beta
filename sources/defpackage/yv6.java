package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;
public final class yv6 extends LinearLayout implements r18 {
    public final xf0 a;
    public final int b;

    public yv6(Context context) {
        super(context);
        this.b = ztc.w0;
        setPadding(0, cm.M(12.0f), 0, cm.M(12.0f));
        setOrientation(1);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        addView(xf0Var, zdf.t(104, 104, 49, 0, 2, 0, 0));
    }

    public final void a() {
        boolean z;
        int i = this.b;
        TLRPC.TL_messages_stickerSet q0 = l47.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = l47.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 4) {
            TLRPC.Document document = tL_messages_stickerSet.documents.get(3);
            this.a.o(qy5.b(document), "104_104", "tgs", av3.f(document, j6c.U6, 1.0f, null), tL_messages_stickerSet);
            return;
        }
        l47 d0 = l47.d0(i);
        if (tL_messages_stickerSet == null) {
            z = true;
        } else {
            z = false;
        }
        d0.e1("tg_placeholders_android", false, z);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        v18.f(this.b).b(this, v18.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.b).n(this, v18.A0);
    }
}
