package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class vud extends yj9 {
    public final rh0 a;

    public vud(rh0 rh0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = rh0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        rnd rndVar;
        rh0 rh0Var = this.a;
        int i = rh0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (rndVar = (rnd) message.obj) != null) {
                rndVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || rh0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                rh0Var.z = new kv2(message.arg2, null, null);
                if (!rh0Var.A) {
                    TextUtils.isEmpty(rh0Var.l());
                }
                kv2 kv2Var = rh0Var.z;
                if (kv2Var == null) {
                    kv2Var = new kv2(8, null, null);
                }
                rh0Var.o.a(kv2Var);
                rh0Var.s(kv2Var);
            } else if (i4 == 5) {
                kv2 kv2Var2 = rh0Var.z;
                if (kv2Var2 == null) {
                    kv2Var2 = new kv2(8, null, null);
                }
                rh0Var.o.a(kv2Var2);
                rh0Var.s(kv2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                kv2 kv2Var3 = new kv2(message.arg2, pendingIntent2, null);
                rh0Var.o.a(kv2Var3);
                rh0Var.s(kv2Var3);
            } else if (i4 == 6) {
                rh0Var.A(5, null);
                k59 k59Var = rh0Var.t;
                if (k59Var != null) {
                    ((q65) k59Var.b).onConnectionSuspended(message.arg2);
                }
                rh0Var.t(message.arg2);
                rh0Var.y(5, 1, null);
            } else if (i4 == 2 && !rh0Var.q()) {
                rnd rndVar2 = (rnd) message.obj;
                if (rndVar2 != null) {
                    rndVar2.c();
                }
            } else {
                int i5 = message.what;
                if (i5 != 2 && i5 != 1 && i5 != 7) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 34);
                    sb.append("Don't know how to handle message: ");
                    sb.append(i5);
                    Log.wtf("GmsClient", sb.toString(), new Exception());
                    return;
                }
                rnd rndVar3 = (rnd) message.obj;
                synchronized (rndVar3) {
                    bool = rndVar3.a;
                    if (rndVar3.b) {
                        String obj2 = rndVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    rh0 rh0Var2 = rndVar3.f;
                    int i6 = rndVar3.d;
                    if (i6 == 0) {
                        if (!rndVar3.a()) {
                            rh0Var2.A(1, null);
                            rndVar3.b(new kv2(8, null, null));
                        }
                    } else {
                        rh0Var2.A(1, null);
                        Bundle bundle = rndVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        rndVar3.b(new kv2(i6, pendingIntent, null));
                    }
                }
                synchronized (rndVar3) {
                    rndVar3.b = true;
                }
                rndVar3.c();
            }
        } else {
            rnd rndVar4 = (rnd) message.obj;
            if (rndVar4 != null) {
                rndVar4.c();
            }
        }
    }
}
