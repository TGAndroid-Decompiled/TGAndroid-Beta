package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class z2e extends rp9 {
    public final dj0 a;

    public z2e(dj0 dj0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = dj0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        cwd cwdVar;
        dj0 dj0Var = this.a;
        int i = dj0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (cwdVar = (cwd) message.obj) != null) {
                cwdVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || dj0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                dj0Var.z = new tx2(message.arg2, null, null);
                if (!dj0Var.A) {
                    TextUtils.isEmpty(dj0Var.l());
                }
                tx2 tx2Var = dj0Var.z;
                if (tx2Var == null) {
                    tx2Var = new tx2(8, null, null);
                }
                dj0Var.o.a(tx2Var);
                dj0Var.s(tx2Var);
            } else if (i4 == 5) {
                tx2 tx2Var2 = dj0Var.z;
                if (tx2Var2 == null) {
                    tx2Var2 = new tx2(8, null, null);
                }
                dj0Var.o.a(tx2Var2);
                dj0Var.s(tx2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                tx2 tx2Var3 = new tx2(message.arg2, pendingIntent2, null);
                dj0Var.o.a(tx2Var3);
                dj0Var.s(tx2Var3);
            } else if (i4 == 6) {
                dj0Var.A(5, null);
                mkd mkdVar = dj0Var.t;
                if (mkdVar != null) {
                    ((bc5) mkdVar.b).onConnectionSuspended(message.arg2);
                }
                dj0Var.t(message.arg2);
                dj0Var.y(5, 1, null);
            } else if (i4 == 2 && !dj0Var.q()) {
                cwd cwdVar2 = (cwd) message.obj;
                if (cwdVar2 != null) {
                    cwdVar2.c();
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
                cwd cwdVar3 = (cwd) message.obj;
                synchronized (cwdVar3) {
                    bool = cwdVar3.a;
                    if (cwdVar3.b) {
                        String obj2 = cwdVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    dj0 dj0Var2 = cwdVar3.f;
                    int i6 = cwdVar3.d;
                    if (i6 == 0) {
                        if (!cwdVar3.a()) {
                            dj0Var2.A(1, null);
                            cwdVar3.b(new tx2(8, null, null));
                        }
                    } else {
                        dj0Var2.A(1, null);
                        Bundle bundle = cwdVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        cwdVar3.b(new tx2(i6, pendingIntent, null));
                    }
                }
                synchronized (cwdVar3) {
                    cwdVar3.b = true;
                }
                cwdVar3.c();
            }
        } else {
            cwd cwdVar4 = (cwd) message.obj;
            if (cwdVar4 != null) {
                cwdVar4.c();
            }
        }
    }
}
