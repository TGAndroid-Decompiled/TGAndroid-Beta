package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class zkf implements Handler.Callback {
    public final byte a;
    public final Object b;

    public zkf(Object obj, byte b) {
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
        fnf fnfVar = (fnf) this.b;
        synchronized (fnfVar) {
            SparseArray sparseArray = fnfVar.e;
            yqf yqfVar = (yqf) sparseArray.get(i);
            if (yqfVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            fnfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                yqfVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (yqfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        yqfVar.b(null);
                        return true;
                    }
                    yqfVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    yqfVar.b(bundle);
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
                    dpf dpfVar = (dpf) this.b;
                    synchronized (dpfVar.a) {
                        rif rifVar = (rif) message.obj;
                        blf blfVar = (blf) dpfVar.a.get(rifVar);
                        if (blfVar != null && blfVar.b == 3) {
                            String valueOf = String.valueOf(rifVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = blfVar.f;
                            if (componentName == null) {
                                rifVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = rifVar.b;
                                n7f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            blfVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    dpf dpfVar2 = (dpf) this.b;
                    synchronized (dpfVar2.a) {
                        rif rifVar2 = (rif) message.obj;
                        blf blfVar2 = (blf) dpfVar2.a.get(rifVar2);
                        if (blfVar2 != null && blfVar2.a.isEmpty()) {
                            if (blfVar2.c) {
                                rif rifVar3 = blfVar2.e;
                                dpf dpfVar3 = blfVar2.h;
                                dpfVar3.c.removeMessages(1, rifVar3);
                                dpfVar3.d.X(dpfVar3.b, blfVar2);
                                blfVar2.c = false;
                                blfVar2.b = (byte) 2;
                            }
                            dpfVar2.a.remove(rifVar2);
                        }
                    }
                }
                return true;
        }
    }
}
