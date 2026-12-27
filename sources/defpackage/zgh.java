package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class zgh implements Handler.Callback {
    public final byte a;
    public final Object b;

    public zgh(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(Message message) {
        int i = message.arg1;
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 30);
            sb.append("Received response to request: ");
            sb.append(i);
            Log.d("MessengerIpcClient", sb.toString());
        }
        ejh ejhVar = (ejh) this.b;
        synchronized (ejhVar) {
            SparseArray sparseArray = ejhVar.e;
            wmh wmhVar = (wmh) sparseArray.get(i);
            if (wmhVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            ejhVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                wmhVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (wmhVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        wmhVar.b(null);
                        return true;
                    }
                    wmhVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    wmhVar.b(bundle);
                    return true;
            }
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                return a(message);
            default:
                int i = message.what;
                if (i != 0) {
                    if (i != 1) {
                        return false;
                    }
                    clh clhVar = (clh) this.b;
                    synchronized (clhVar.a) {
                        reh rehVar = (reh) message.obj;
                        bhh bhhVar = (bhh) clhVar.a.get(rehVar);
                        if (bhhVar != null && bhhVar.b == 3) {
                            String valueOf = String.valueOf(rehVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = bhhVar.f;
                            if (componentName == null) {
                                rehVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = rehVar.b;
                                g4h.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            bhhVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    clh clhVar2 = (clh) this.b;
                    synchronized (clhVar2.a) {
                        reh rehVar2 = (reh) message.obj;
                        bhh bhhVar2 = (bhh) clhVar2.a.get(rehVar2);
                        if (bhhVar2 != null && bhhVar2.a.isEmpty()) {
                            if (bhhVar2.c) {
                                reh rehVar3 = bhhVar2.e;
                                clh clhVar3 = bhhVar2.h;
                                clhVar3.c.removeMessages(1, rehVar3);
                                clhVar3.d.W0(clhVar3.b, bhhVar2);
                                bhhVar2.c = false;
                                bhhVar2.b = (byte) 2;
                            }
                            clhVar2.a.remove(rehVar2);
                        }
                    }
                }
                return true;
        }
    }
}
