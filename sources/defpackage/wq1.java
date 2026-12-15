package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class wq1 extends q97 {
    public final gw1 f;

    public wq1(gw1 gw1Var, Context context, int i, ab7 ab7Var) {
        super(context);
        this.f = gw1Var;
        this.a = null;
        if (!ab7Var.i4()) {
            ab7Var.R4();
        }
        qo4 qo4Var = new qo4(context, null);
        this.c = qo4Var;
        qo4Var.e(cyb.A8, cyb.c6, -1);
        qo4Var.setViewType(13);
        qo4Var.setIsSingleCell(false);
        addView(qo4Var, h3f.c(-1.0f, -2));
        fd6 fd6Var = new fd6(context, null);
        this.b = fd6Var;
        fd6Var.setTextSize(1, 14.0f);
        fd6Var.setGravity(19);
        ezb.X(fd6Var, cyb.y8, null);
        ezb.G(fd6Var, cyb.Rc, null);
        fd6Var.setEllipsize(TextUtils.TruncateAt.END);
        fd6Var.setSingleLine();
        fd6Var.setLines(1);
        fd6Var.setMaxLines(1);
        addView(fd6Var, h3f.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = lj7.s1(i).h1(-ab7.B0(ab7Var.k));
        tL_channels_getMessageAuthor.id = ab7Var.f1();
        fd6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new o32(this, i, (byte) 3));
        setBackground(cyb.V(cyb.v0(null, cyb.C5, false), 6, 0));
        setEnabled(false);
    }
}
