package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class wo2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public wo2(Object obj, int i, int i2, int i3, byte b) {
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
                yo2 yo2Var = (yo2) ((xo2) obj).b;
                aqb aqbVar = yo2Var.n;
                if (aqbVar != null) {
                    if (aqbVar.k0 != i3 || aqbVar.l0 != i2 || aqbVar.Q != i) {
                        aqbVar.k0 = i3;
                        aqbVar.l0 = i2;
                        aqbVar.Q = i;
                        TextureView textureView = yo2Var.e;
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
                sr7 sr7Var = (sr7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = sr7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        sr7Var.p(e, true);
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
                ky9 ky9Var = (ky9) obj;
                View J4 = ky9Var.J4(i3);
                if (J4 instanceof j4c) {
                    ky9Var.z3.a0(i2, i, (j4c) J4);
                    return;
                }
                return;
            default:
                ((zx9) obj).b.F4(i3, i2, i);
                return;
        }
    }
}
