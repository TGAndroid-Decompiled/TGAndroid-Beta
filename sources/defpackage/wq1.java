package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class wq1 extends r97 {
    public final gw1 f;

    public wq1(gw1 gw1Var, Context context, int i, bb7 bb7Var) {
        super(context);
        this.f = gw1Var;
        this.a = null;
        if (!bb7Var.i4()) {
            bb7Var.R4();
        }
        ro4 ro4Var = new ro4(context, null);
        this.c = ro4Var;
        ro4Var.e(eyb.A8, eyb.c6, -1);
        ro4Var.setViewType(13);
        ro4Var.setIsSingleCell(false);
        addView(ro4Var, j3f.c(-1.0f, -2));
        gd6 gd6Var = new gd6(context, null);
        this.b = gd6Var;
        gd6Var.setTextSize(1, 14.0f);
        gd6Var.setGravity(19);
        gzb.X(gd6Var, eyb.y8, null);
        gzb.G(gd6Var, eyb.Rc, null);
        gd6Var.setEllipsize(TextUtils.TruncateAt.END);
        gd6Var.setSingleLine();
        gd6Var.setLines(1);
        gd6Var.setMaxLines(1);
        addView(gd6Var, j3f.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = mj7.s1(i).h1(-bb7.B0(bb7Var.k));
        tL_channels_getMessageAuthor.id = bb7Var.f1();
        gd6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new o32(this, i, (byte) 3));
        setBackground(eyb.V(eyb.v0(null, eyb.C5, false), 6, 0));
        setEnabled(false);
    }
}
