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
public final class vze implements Runnable {
    public final byte a;
    public final okf b;

    public vze(okf okfVar, byte b) {
        this.a = b;
        this.b = okfVar;
    }

    private final void a() {
        while (true) {
            okf okfVar = this.b;
            synchronized (okfVar) {
                if (okfVar.a == 2) {
                    ArrayDeque arrayDeque = okfVar.d;
                    if (arrayDeque.isEmpty()) {
                        okfVar.d();
                        return;
                    }
                    gof gofVar = (gof) arrayDeque.poll();
                    SparseArray sparseArray = okfVar.e;
                    int i = gofVar.a;
                    sparseArray.put(i, gofVar);
                    ((ScheduledExecutorService) okfVar.f.c).schedule(new dw4(okfVar, gofVar, (byte) 22), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(gofVar)));
                    }
                    ktf ktfVar = okfVar.f;
                    Messenger messenger = okfVar.b;
                    byte b = gofVar.c;
                    Message obtain = Message.obtain();
                    obtain.what = b;
                    obtain.arg1 = i;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", gofVar.a());
                    bundle.putString("pkg", ((Context) ktfVar.b).getPackageName());
                    bundle.putBundle("data", gofVar.d);
                    obtain.setData(bundle);
                    try {
                        bec becVar = okfVar.c;
                        Messenger messenger2 = (Messenger) becVar.b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            l0e l0eVar = (l0e) becVar.c;
                            if (l0eVar != null) {
                                l0eVar.a.send(obtain);
                            } else {
                                throw new IllegalStateException("Both messengers are null");
                                break;
                            }
                        }
                    } catch (RemoteException e) {
                        okfVar.b(e.getMessage());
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
                okf okfVar = this.b;
                synchronized (okfVar) {
                    if (okfVar.a == 1) {
                        okfVar.b("Timed out while binding");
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
