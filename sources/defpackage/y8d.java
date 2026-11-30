package defpackage;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.ReentrantLock;
public final class y8d extends jb9 {
    public final byte a;
    public final Object b;

    public y8d(Object obj, Looper looper, byte b) {
        super(looper, (byte) 1);
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                a9d a9dVar = (a9d) this.b;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("Unknown message id: ");
                        sb.append(i);
                        Log.w("GoogleApiClientImpl", sb.toString());
                        return;
                    }
                    a9dVar.g();
                    return;
                }
                ReentrantLock reentrantLock = a9dVar.b;
                reentrantLock.lock();
                try {
                    if (a9dVar.e()) {
                        a9dVar.i();
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            default:
                int i2 = message.what;
                if (i2 != 1) {
                    if (i2 != 2) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 20);
                        sb2.append("Unknown message id: ");
                        sb2.append(i2);
                        Log.w("GACStateManager", sb2.toString());
                        return;
                    }
                    throw ((RuntimeException) message.obj);
                }
                e9d e9dVar = (e9d) message.obj;
                f9d f9dVar = (f9d) this.b;
                e9dVar.getClass();
                f9dVar.a.lock();
                try {
                    if (f9dVar.m == e9dVar.a) {
                        e9dVar.a();
                    }
                    return;
                } finally {
                    f9dVar.a.unlock();
                }
        }
    }
}
