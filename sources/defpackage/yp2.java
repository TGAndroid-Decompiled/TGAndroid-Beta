package defpackage;

import android.view.TextureView;
import android.view.View;
import org.telegram.SQLite.SQLitePreparedStatement;
public final class yp2 implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public yp2(Object obj, int i, int i2, int i3, byte b) {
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
                aq2 aq2Var = (aq2) ((zp2) obj).b;
                bsb bsbVar = aq2Var.n;
                if (bsbVar != null) {
                    if (bsbVar.k0 != i3 || bsbVar.l0 != i2 || bsbVar.Q != i) {
                        bsbVar.k0 = i3;
                        bsbVar.l0 = i2;
                        bsbVar.Q = i;
                        TextureView textureView = aq2Var.e;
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
                et7 et7Var = (et7) obj;
                SQLitePreparedStatement sQLitePreparedStatement = null;
                try {
                    try {
                        sQLitePreparedStatement = et7Var.b.executeFast("REPLACE INTO messages_seq VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, i3);
                        sQLitePreparedStatement.bindInteger(2, i2);
                        sQLitePreparedStatement.bindInteger(3, i);
                        sQLitePreparedStatement.step();
                    } catch (Exception e) {
                        et7Var.p(e, true);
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
                b0a b0aVar = (b0a) obj;
                View K4 = b0aVar.K4(i3);
                if (K4 instanceof l6c) {
                    b0aVar.y3.a0(i2, i, (l6c) K4);
                    return;
                }
                return;
            default:
                ((rz9) obj).b.G4(i3, i2, i);
                return;
        }
    }
}
