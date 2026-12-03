package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class ym2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public ym2(Object obj, int i, int i2, int i3, byte b) {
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
                an2 an2Var = (an2) ((zm2) obj).b;
                vdb vdbVar = an2Var.n;
                if (vdbVar != null) {
                    if (vdbVar.k0 != i3 || vdbVar.l0 != i2 || vdbVar.Q != i) {
                        vdbVar.k0 = i3;
                        vdbVar.l0 = i2;
                        vdbVar.Q = i;
                        TextureView textureView = an2Var.e;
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
                oj7 oj7Var = (oj7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = oj7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        oj7Var.p(e, true);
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
                xn9 xn9Var = (xn9) obj;
                View J4 = xn9Var.J4(i3);
                if (J4 instanceof xrb) {
                    xn9Var.v3.a0(i2, i, (xrb) J4);
                    return;
                }
                return;
            default:
                ((nn9) obj).b.F4(i3, i2, i);
                return;
        }
    }
}
