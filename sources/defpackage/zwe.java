package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
public final class zwe implements Runnable {
    public final byte a;
    public final qhf b;

    public zwe(qhf qhfVar, byte b) {
        this.a = b;
        this.b = qhfVar;
    }

    private final void a() {
        while (true) {
            qhf qhfVar = this.b;
            synchronized (qhfVar) {
                if (qhfVar.a == 2) {
                    ArrayDeque arrayDeque = qhfVar.d;
                    if (arrayDeque.isEmpty()) {
                        qhfVar.d();
                        return;
                    }
                    ilf ilfVar = (ilf) arrayDeque.poll();
                    SparseArray sparseArray = qhfVar.e;
                    int i = ilfVar.a;
                    sparseArray.put(i, ilfVar);
                    ((ScheduledExecutorService) qhfVar.f.c).schedule(new vu4(qhfVar, ilfVar, (byte) 22), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(ilfVar)));
                    }
                    mqf mqfVar = qhfVar.f;
                    Messenger messenger = qhfVar.b;
                    byte b = ilfVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", ilfVar.a());
                    bundle.putString("pkg", ((Context) mqfVar.b).getPackageName());
                    bundle.putBundle("data", ilfVar.d);
                    obtain.setData(bundle);
                    try {
                        mob mobVar = qhfVar.c;
                        Messenger messenger2 = (Messenger) mobVar.b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            oxd oxdVar = (oxd) mobVar.c;
                            if (oxdVar != null) {
                                oxdVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        qhfVar.b(e.getMessage());
                    }
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                qhf qhfVar = this.b;
                synchronized (qhfVar) {
                    if (qhfVar.a == 1) {
                        qhfVar.b("Timed out while binding");
                    }
                }
                return;
            case 1:
                a();
                return;
            default:
                this.b.b("Service disconnected");
                return;
        }
    }
}
