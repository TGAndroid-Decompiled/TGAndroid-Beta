package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicLong;
public class y7g implements OnCompleteListener, xh9 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public y7g(String str, byte b) {
        this.a = b;
        switch (b) {
            case 7:
                y7g y7gVar = new y7g((byte) 6);
                this.b = y7gVar;
                this.d = y7gVar;
                this.c = str;
                return;
            case 11:
                y7g y7gVar2 = new y7g((byte) 8);
                this.b = y7gVar2;
                this.d = y7gVar2;
                this.c = str;
                return;
            case 16:
                y7g y7gVar3 = new y7g((byte) 10);
                this.b = y7gVar3;
                this.d = y7gVar3;
                this.c = str;
                return;
            default:
                ck9 ck9Var = new ck9((byte) 22, false);
                this.b = ck9Var;
                this.d = ck9Var;
                this.c = str;
                return;
        }
    }

    public final void a(l85 l85Var) {
        try {
            lyh lyhVar = (lyh) this.c;
            d7g d7gVar = new d7g(l85Var);
            Parcel R = lyhVar.R();
            yig.c(R, d7gVar);
            lyhVar.V(R, 9);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z;
        ghg ghgVar = (ghg) this.b;
        String str = (String) this.c;
        a96 a96Var = (a96) this.d;
        lji ljiVar = (lji) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (ghgVar.G == 2) {
            z = true;
        } else {
            z = false;
        }
        dvh.j("Not connected to device", z);
        g9g g9gVar = (g9g) ljiVar.k();
        Parcel R = g9gVar.R();
        R.writeString(str);
        pig.c(R, a96Var);
        g9gVar.W(R, 13);
        synchronized (ghgVar.s) {
            if (ghgVar.p != null) {
                ghgVar.i(2477);
            }
            ghgVar.p = taskCompletionSource;
        }
    }

    public final void b(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final void c(Object obj, String str) {
        y7g y7gVar = new y7g((byte) 6);
        ((y7g) this.d).d = y7gVar;
        this.d = y7gVar;
        y7gVar.b = obj;
        y7gVar.c = str;
    }

    @Override
    public final void onComplete(Task task) {
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        wta wtaVar = ((gy9) this.b).a;
        synchronized (wtaVar) {
            wtaVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 4:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.c);
                sb.append('{');
                ck9 ck9Var = (ck9) this.b;
                while (true) {
                    ck9Var = (ck9) ck9Var.c;
                    if (ck9Var != null) {
                        Object obj = ck9Var.b;
                        sb.append(str);
                        if (obj != null && obj.getClass().isArray()) {
                            String deepToString = Arrays.deepToString(new Object[]{obj});
                            sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                        } else {
                            sb.append(obj);
                        }
                        str = ", ";
                    } else {
                        sb.append('}');
                        return sb.toString();
                    }
                }
                break;
            case 7:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.c);
                sb2.append('{');
                y7g y7gVar = (y7g) ((y7g) this.b).d;
                while (y7gVar != null) {
                    Object obj2 = y7gVar.b;
                    sb2.append(str);
                    String str2 = (String) y7gVar.c;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj2 != null && obj2.getClass().isArray()) {
                        String deepToString2 = Arrays.deepToString(new Object[]{obj2});
                        sb2.append((CharSequence) deepToString2, 1, deepToString2.length() - 1);
                    } else {
                        sb2.append(obj2);
                    }
                    y7gVar = (y7g) y7gVar.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            case 11:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                y7g y7gVar2 = (y7g) ((y7g) this.b).d;
                while (y7gVar2 != null) {
                    Object obj3 = y7gVar2.b;
                    sb3.append(str);
                    String str3 = (String) y7gVar2.c;
                    if (str3 != null) {
                        sb3.append(str3);
                        sb3.append('=');
                    }
                    if (obj3 != null && obj3.getClass().isArray()) {
                        String deepToString3 = Arrays.deepToString(new Object[]{obj3});
                        sb3.append((CharSequence) deepToString3, 1, deepToString3.length() - 1);
                    } else {
                        sb3.append(obj3);
                    }
                    y7gVar2 = (y7g) y7gVar2.d;
                    str = ", ";
                }
                sb3.append('}');
                return sb3.toString();
            case 16:
                StringBuilder sb4 = new StringBuilder(32);
                sb4.append((String) this.c);
                sb4.append('{');
                y7g y7gVar3 = (y7g) ((y7g) this.b).d;
                while (y7gVar3 != null) {
                    Object obj4 = y7gVar3.b;
                    sb4.append(str);
                    String str4 = (String) y7gVar3.c;
                    if (str4 != null) {
                        sb4.append(str4);
                        sb4.append('=');
                    }
                    if (obj4 != null && obj4.getClass().isArray()) {
                        String deepToString4 = Arrays.deepToString(new Object[]{obj4});
                        sb4.append((CharSequence) deepToString4, 1, deepToString4.length() - 1);
                    } else {
                        sb4.append(obj4);
                    }
                    y7gVar3 = (y7g) y7gVar3.d;
                    str = ", ";
                }
                sb4.append('}');
                return sb4.toString();
            default:
                return super.toString();
        }
    }

    public y7g(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.d = obj2;
    }

    public y7g() {
        this.a = (byte) 9;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public y7g(ai9 ai9Var) {
        this.a = (byte) 5;
        this.d = ai9Var;
        this.c = new AtomicLong((gf1.b.nextLong() & 65535) * 10000);
    }

    public y7g(u6a u6aVar, lyh lyhVar) {
        this.a = (byte) 1;
        this.c = lyhVar;
        dvh.h(u6aVar);
        this.b = u6aVar;
    }

    public y7g(byte b) {
        this.a = b;
    }
}
