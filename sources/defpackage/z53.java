package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
public final class z53 extends ContentObserver {
    public final byte a;
    public final Object b;

    public z53(ikb ikbVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = ikbVar;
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
                ikb ikbVar = (ikb) this.b;
                if (ikbVar.b && (cursor = ikbVar.c) != null && !cursor.isClosed()) {
                    ikbVar.a = ikbVar.c.requery();
                    return;
                }
                return;
            case 1:
                gl.d3(new ql4(this, (byte) 12));
                return;
            default:
                agd agdVar = (agd) this.b;
                synchronized (agdVar.d) {
                    agdVar.e = null;
                }
                ((agd) this.b).b();
                return;
        }
    }

    public z53(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
