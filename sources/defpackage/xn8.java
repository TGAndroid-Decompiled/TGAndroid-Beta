package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;
public final class xn8 implements Handler.Callback {
    public final x27 a;
    public final xhd b;
    public g83 f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final TreeMap e = new TreeMap();
    public final Handler d = nkc.q(this);
    public final ps c = new ps((byte) 1);

    public xn8(g83 g83Var, xhd xhdVar, x27 x27Var) {
        this.f = g83Var;
        this.b = xhdVar;
        this.a = x27Var;
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (!this.r) {
            if (message.what != 1) {
                return false;
            }
            vn8 vn8Var = (vn8) message.obj;
            long j = vn8Var.a;
            long j2 = vn8Var.b;
            Long valueOf = Long.valueOf(j2);
            TreeMap treeMap = this.e;
            Long l = (Long) treeMap.get(valueOf);
            if (l == null) {
                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
                return true;
            } else if (l.longValue() > j) {
                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
            }
        }
        return true;
    }
}
