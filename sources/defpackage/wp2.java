package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class wp2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public wp2(Object obj, int i, int i2, int i3, byte b) {
        this.a = b;
        this.e = obj;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.e;
        switch (b) {
            case 0:
                yp2 yp2Var = (yp2) ((xp2) obj).b;
                crb crbVar = yp2Var.n;
                if (crbVar != null) {
                    if (crbVar.k0 != i3 || crbVar.l0 != i2 || crbVar.Q != i) {
                        crbVar.k0 = i3;
                        crbVar.l0 = i2;
                        crbVar.Q = i;
                        TextureView textureView = yp2Var.e;
                        if (textureView != null) {
                            textureView.requestLayout();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                qs7 qs7Var = (qs7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = qs7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        qs7Var.p(e, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    return;
                } catch (Throwable th) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 2:
                az9 az9Var = (az9) obj;
                View L4 = az9Var.L4(i3);
                if (L4 instanceof e5c) {
                    az9Var.y3.a0(i2, i, (e5c) L4);
                    return;
                }
                return;
            default:
                ((py9) obj).b.H4(i3, i2, i);
                return;
        }
    }
}
