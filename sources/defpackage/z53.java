package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class z53 extends ContentObserver {
    public final byte a;
    public final Object b;

    public z53(fkb fkbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = fkbVar;
    }

    @Override
    public final boolean deliverSelfNotifications() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override
    public final void onChange(boolean z) {
        Cursor cursor;
        switch (this.a) {
            case 0:
                fkb fkbVar = (fkb) this.b;
                if (fkbVar.b && (cursor = fkbVar.c) != null && !cursor.isClosed()) {
                    fkbVar.a = fkbVar.c.requery();
                    return;
                }
                return;
            case 1:
                gl.d3(new lj4(this, (byte) 14));
                return;
            default:
                xfd xfdVar = (xfd) this.b;
                synchronized (xfdVar.d) {
                    xfdVar.e = null;
                }
                ((xfd) this.b).b();
                return;
        }
    }

    public z53(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
