package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.widget.TextView;
import com.google.android.gms.vision.clearcut.DynamiteClearcutLogger;
import java.util.ArrayList;
public final class wq implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public wq(sw6 sw6Var, ArrayList arrayList, int i) {
        this.a = (byte) 3;
        this.d = sw6Var;
        this.c = arrayList;
        this.b = i;
    }

    @Override
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                ((TextView) this.c).setTypeface((Typeface) this.d, this.b);
                return;
            case 1:
                as2 as2Var = (as2) this.d;
                int i2 = this.b;
                Object obj = ((ng9) this.c).b;
                String str = (String) as2Var.a.get(Integer.valueOf(i2));
                if (str != null) {
                    w9 w9Var = (w9) as2Var.e.get(str);
                    if (w9Var != null) {
                        s9 s9Var = w9Var.a;
                        if (as2Var.d.remove(str)) {
                            s9Var.k(obj);
                            return;
                        }
                        return;
                    }
                    as2Var.g.remove(str);
                    as2Var.f.put(str, obj);
                    return;
                }
                return;
            case 2:
                ((as2) this.d).a(this.b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.c));
                return;
            case 3:
                ArrayList arrayList = (ArrayList) this.c;
                while (i < arrayList.size()) {
                    ((dg2) arrayList.get(i)).a.m(this.b);
                    i++;
                }
                pl.e3(new kq6(this, arrayList, (byte) 12));
                return;
            case 4:
                ArrayList arrayList2 = (ArrayList) this.c;
                while (i < arrayList2.size()) {
                    if (!((String) this.d).equals(((e97) arrayList2.get(i)).T0())) {
                        arrayList2.remove(i);
                        i--;
                    }
                    i++;
                }
                if (arrayList2.size() > 0) {
                    ze4.H(this.b).m(arrayList2);
                    return;
                }
                return;
            case 5:
                DynamiteClearcutLogger.zza((DynamiteClearcutLogger) this.d).zza(this.b, (vee) this.c);
                return;
            default:
                qpd qpdVar = (qpd) this.c;
                l07 l07Var = (l07) this.d;
                int i3 = this.b;
                synchronized (qpdVar.d) {
                    qpdVar.U(l07Var, i3);
                }
                return;
        }
    }

    public wq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public wq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }
}
