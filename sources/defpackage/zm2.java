package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class zm2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public zm2(Object obj, int i, int i2, int i3, byte b) {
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
                bn2 bn2Var = (bn2) ((an2) obj).b;
                wdb wdbVar = bn2Var.n;
                if (wdbVar != null) {
                    if (wdbVar.k0 != i3 || wdbVar.l0 != i2 || wdbVar.Q != i) {
                        wdbVar.k0 = i3;
                        wdbVar.l0 = i2;
                        wdbVar.Q = i;
                        TextureView textureView = bn2Var.e;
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
                pj7 pj7Var = (pj7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = pj7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        pj7Var.p(e, true);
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
                if (J4 instanceof yrb) {
                    xn9Var.v3.a0(i2, i, (yrb) J4);
                    return;
                }
                return;
            default:
                ((nn9) obj).b.F4(i3, i2, i);
                return;
        }
    }
}
