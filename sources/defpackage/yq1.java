package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class yq1 extends s87 {
    public final hw1 f;

    public yq1(hw1 hw1Var, Context context, int i, ca7 ca7Var) {
        super(context);
        this.f = hw1Var;
        this.a = null;
        if (!ca7Var.h4()) {
            ca7Var.P4();
        }
        ao4 ao4Var = new ao4(context, null);
        this.c = ao4Var;
        ao4Var.e(jwb.G8, jwb.i6, -1);
        ao4Var.setViewType(13);
        ao4Var.setIsSingleCell(false);
        addView(ao4Var, b1f.c(-1.0f, -2));
        hc6 hc6Var = new hc6(context, null);
        this.b = hc6Var;
        hc6Var.setTextSize(1, 14.0f);
        hc6Var.setGravity(19);
        hxb.X(hc6Var, jwb.E8, null);
        hxb.G(hc6Var, jwb.Xc, null);
        hc6Var.setEllipsize(TextUtils.TruncateAt.END);
        hc6Var.setSingleLine();
        hc6Var.setLines(1);
        hc6Var.setMaxLines(1);
        addView(hc6Var, b1f.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = li7.s1(i).h1(-ca7.B0(ca7Var.k));
        tL_channels_getMessageAuthor.id = ca7Var.f1();
        hc6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new o32(this, i, (byte) 3));
        setBackground(jwb.Y(jwb.x0(null, jwb.I5, false), 6, 0));
        setEnabled(false);
    }
}
