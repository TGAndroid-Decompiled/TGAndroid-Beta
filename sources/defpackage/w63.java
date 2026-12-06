package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class w63 extends ContentObserver {
    public final byte a;
    public final Object b;

    public w63(xmb xmbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = xmbVar;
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
                xmb xmbVar = (xmb) this.b;
                if (xmbVar.b && (cursor = xmbVar.c) != null && !cursor.isClosed()) {
                    xmbVar.a = xmbVar.c.requery();
                    return;
                }
                return;
            case 1:
                ul.e3(new sk4(this, (byte) 14));
                return;
            default:
                uid uidVar = (uid) this.b;
                synchronized (uidVar.d) {
                    uidVar.e = null;
                }
                ((uid) this.b).b();
                return;
        }
    }

    public w63(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
