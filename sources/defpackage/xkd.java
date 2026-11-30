package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
public final class xkd extends qc9 {
    public final hg0 a;

    public xkd(hg0 hg0Var, Looper looper) {
        super(looper, (byte) 4);
        this.a = hg0Var;
    }

    @Override
    public final void handleMessage(Message message) {
        Boolean bool;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        udd uddVar;
        hg0 hg0Var = this.a;
        int i = hg0Var.C.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (uddVar = (udd) message.obj) != null) {
                uddVar.c();
            }
        } else if ((i3 != 1 && i3 != 7 && i3 != 4 && i3 != 5) || hg0Var.r()) {
            int i4 = message.what;
            if (i4 == 4) {
                hg0Var.z = new gt2(message.arg2, null, null);
                if (!hg0Var.A) {
                    TextUtils.isEmpty(hg0Var.l());
                }
                gt2 gt2Var = hg0Var.z;
                if (gt2Var == null) {
                    gt2Var = new gt2(8, null, null);
                }
                hg0Var.o.a(gt2Var);
                hg0Var.s(gt2Var);
            } else if (i4 == 5) {
                gt2 gt2Var2 = hg0Var.z;
                if (gt2Var2 == null) {
                    gt2Var2 = new gt2(8, null, null);
                }
                hg0Var.o.a(gt2Var2);
                hg0Var.s(gt2Var2);
            } else if (i4 == 3) {
                Object obj = message.obj;
                if (obj instanceof PendingIntent) {
                    pendingIntent2 = (PendingIntent) obj;
                } else {
                    pendingIntent2 = null;
                }
                gt2 gt2Var3 = new gt2(message.arg2, pendingIntent2, null);
                hg0Var.o.a(gt2Var3);
                hg0Var.s(gt2Var3);
            } else if (i4 == 6) {
                hg0Var.A(5, null);
                eb9 eb9Var = hg0Var.t;
                if (eb9Var != null) {
                    ((b25) eb9Var.b).onConnectionSuspended(message.arg2);
                }
                hg0Var.t(message.arg2);
                hg0Var.y(5, 1, null);
            } else if (i4 == 2 && !hg0Var.q()) {
                udd uddVar2 = (udd) message.obj;
                if (uddVar2 != null) {
                    uddVar2.c();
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
                udd uddVar3 = (udd) message.obj;
                synchronized (uddVar3) {
                    bool = uddVar3.a;
                    if (uddVar3.b) {
                        String obj2 = uddVar3.toString();
                        StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                        sb2.append("Callback proxy ");
                        sb2.append(obj2);
                        sb2.append(" being reused. This is not safe.");
                        Log.w("GmsClient", sb2.toString());
                    }
                }
                if (bool != null) {
                    hg0 hg0Var2 = uddVar3.f;
                    int i6 = uddVar3.d;
                    if (i6 == 0) {
                        if (!uddVar3.a()) {
                            hg0Var2.A(1, null);
                            uddVar3.b(new gt2(8, null, null));
                        }
                    } else {
                        hg0Var2.A(1, null);
                        Bundle bundle = uddVar3.e;
                        if (bundle != null) {
                            pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
                        } else {
                            pendingIntent = null;
                        }
                        uddVar3.b(new gt2(i6, pendingIntent, null));
                    }
                }
                synchronized (uddVar3) {
                    uddVar3.b = true;
                }
                uddVar3.c();
            }
        } else {
            udd uddVar4 = (udd) message.obj;
            if (uddVar4 != null) {
                uddVar4.c();
            }
        }
    }
}
