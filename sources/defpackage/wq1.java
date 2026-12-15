package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class wq1 extends t97 {
    public final gw1 f;

    public wq1(gw1 gw1Var, Context context, int i, db7 db7Var) {
        super(context);
        this.f = gw1Var;
        this.a = null;
        if (!db7Var.i4()) {
            db7Var.R4();
        }
        ro4 ro4Var = new ro4(context, null);
        this.c = ro4Var;
        ro4Var.e(gyb.A8, gyb.c6, -1);
        ro4Var.setViewType(13);
        ro4Var.setIsSingleCell(false);
        addView(ro4Var, l3f.c(-1.0f, -2));
        id6 id6Var = new id6(context, null);
        this.b = id6Var;
        id6Var.setTextSize(1, 14.0f);
        id6Var.setGravity(19);
        izb.X(id6Var, gyb.y8, null);
        izb.G(id6Var, gyb.Rc, null);
        id6Var.setEllipsize(TextUtils.TruncateAt.END);
        id6Var.setSingleLine();
        id6Var.setLines(1);
        id6Var.setMaxLines(1);
        addView(id6Var, l3f.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = oj7.s1(i).h1(-db7.B0(db7Var.k));
        tL_channels_getMessageAuthor.id = db7Var.f1();
        id6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new o32(this, i, (byte) 3));
        setBackground(gyb.V(gyb.v0(null, gyb.C5, false), 6, 0));
        setEnabled(false);
    }
}
