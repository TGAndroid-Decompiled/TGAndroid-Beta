package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
public final class xkf implements Handler.Callback {
    public final byte a;
    public final Object b;

    public xkf(Object obj, byte b) {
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
        dnf dnfVar = (dnf) this.b;
        synchronized (dnfVar) {
            SparseArray sparseArray = dnfVar.e;
            wqf wqfVar = (wqf) sparseArray.get(i);
            if (wqfVar == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 39);
                sb2.append("Received response for unknown request: ");
                sb2.append(i);
                Log.w("MessengerIpcClient", sb2.toString());
                return true;
            }
            sparseArray.remove(i);
            dnfVar.d();
            Bundle data = message.getData();
            if (data.getBoolean("unsupported", false)) {
                wqfVar.c(new Exception("Not supported by GmsCore", null));
                return true;
            }
            switch (wqfVar.e) {
                case 0:
                    if (data.getBoolean("ack", false)) {
                        wqfVar.b(null);
                        return true;
                    }
                    wqfVar.c(new Exception("Invalid response to one way request", null));
                    return true;
                default:
                    Bundle bundle = data.getBundle("data");
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    wqfVar.b(bundle);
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
                    bpf bpfVar = (bpf) this.b;
                    synchronized (bpfVar.a) {
                        pif pifVar = (pif) message.obj;
                        zkf zkfVar = (zkf) bpfVar.a.get(pifVar);
                        if (zkfVar != null && zkfVar.b == 3) {
                            String valueOf = String.valueOf(pifVar);
                            StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                            sb.append("Timeout waiting for ServiceConnection callback ");
                            sb.append(valueOf);
                            Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                            ComponentName componentName = zkfVar.f;
                            if (componentName == null) {
                                pifVar.getClass();
                                componentName = null;
                            }
                            if (componentName == null) {
                                String str = pifVar.b;
                                l7f.h(str);
                                componentName = new ComponentName(str, "unknown");
                            }
                            zkfVar.onServiceDisconnected(componentName);
                        }
                    }
                } else {
                    bpf bpfVar2 = (bpf) this.b;
                    synchronized (bpfVar2.a) {
                        pif pifVar2 = (pif) message.obj;
                        zkf zkfVar2 = (zkf) bpfVar2.a.get(pifVar2);
                        if (zkfVar2 != null && zkfVar2.a.isEmpty()) {
                            if (zkfVar2.c) {
                                pif pifVar3 = zkfVar2.e;
                                bpf bpfVar3 = zkfVar2.h;
                                bpfVar3.c.removeMessages(1, pifVar3);
                                bpfVar3.d.X(bpfVar3.b, zkfVar2);
                                zkfVar2.c = false;
                                zkfVar2.b = (byte) 2;
                            }
                            bpfVar2.a.remove(pifVar2);
                        }
                    }
                }
                return true;
        }
    }
}
